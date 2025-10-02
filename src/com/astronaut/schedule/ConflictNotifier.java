package com.astronaut.schedule;

import java.util.logging.Logger;

public class ConflictNotifier implements ScheduleObserver {
    private static final Logger logger = Logger.getLogger(ConflictNotifier.class.getName());

    @Override
    public void onConflict(Task existing, Task incoming) {
        logger.warning(String.format("Conflict detected: incoming task '%s' conflicts with existing task '%s'.",
                incoming.getTitle(), existing.getTitle()));
        System.out.println(String.format("ERROR: Task '%s' conflicts with existing task '%s'.",
                incoming.getTitle(), existing.getTitle()));
    }

    @Override
    public void onTaskAdded(Task task) {
        logger.info("Task added: " + task.getTitle());
    }

    @Override
    public void onTaskRemoved(Task task) {
        logger.info("Task removed: " + task.getTitle());
    }
}
