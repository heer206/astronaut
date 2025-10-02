package com.astronaut.schedule;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.logging.Logger;

public class TaskFactory {
    private static final Logger logger = Logger.getLogger(TaskFactory.class.getName());

    public static Task create(String title, String startStr, String endStr, String priorityStr) throws IllegalArgumentException {
        try {
            LocalTime start = LocalTime.parse(startStr);
            LocalTime end = LocalTime.parse(endStr);
            if (!start.isBefore(end)) {
                throw new IllegalArgumentException("Start time must be before end time.");
            }
            Task.Priority priority = Task.Priority.valueOf(priorityStr.toUpperCase());
            return new Task(title, start, end, priority);
        } catch (DateTimeParseException e) {
            logger.severe("Invalid time format. Use HH:MM (24-hour).");
            throw new IllegalArgumentException("Invalid time format. Use HH:MM (24-hour).", e);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }
}
