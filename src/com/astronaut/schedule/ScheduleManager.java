package com.astronaut.schedule;

import java.util.*;
import java.util.logging.Logger;

public class ScheduleManager {
    private static final Logger logger = Logger.getLogger(ScheduleManager.class.getName());
    private static ScheduleManager instance;
    private final List<Task> tasks;
    private final List<ScheduleObserver> observers;

    private ScheduleManager() {
        tasks = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public static synchronized ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }

    public void addObserver(ScheduleObserver o) {
        observers.add(o);
    }

    public void removeObserver(ScheduleObserver o) {
        observers.remove(o);
    }

    public synchronized void addTask(Task t) throws IllegalArgumentException {
        // check overlaps
        for (Task ex : tasks) {
            if (t.overlaps(ex)) {
                // notify observers about conflict
                for (ScheduleObserver o : observers) o.onConflict(ex, t);
                throw new IllegalArgumentException("Task conflicts with existing task: " + ex.getTitle());
            }
        }
        tasks.add(t);
        tasks.sort(Comparator.comparing(Task::getStart));
        for (ScheduleObserver o : observers) o.onTaskAdded(t);
        logger.info("Task added: " + t.getTitle());
    }

    public synchronized boolean removeTask(String title) {
        Optional<Task> found = tasks.stream().filter(x -> x.getTitle().equalsIgnoreCase(title)).findFirst();
        if (found.isPresent()) {
            Task t = found.get();
            tasks.remove(t);
            for (ScheduleObserver o : observers) o.onTaskRemoved(t);
            logger.info("Task removed: " + t.getTitle());
            return true;
        } else {
            return false;
        }
    }

    public synchronized List<Task> listTasks() {
        return Collections.unmodifiableList(tasks);
    }

    public synchronized void markCompleted(String title) {
        tasks.stream().filter(x -> x.getTitle().equalsIgnoreCase(title)).findFirst().ifPresent(t -> t.setCompleted(true));
    }
}
