package com.astronaut.schedule;

import java.time.LocalTime;

public class Task {
    private final String title;
    private LocalTime start;
    private LocalTime end;
    private final Priority priority;
    private boolean completed;

    public enum Priority { LOW, MEDIUM, HIGH }

    public Task(String title, LocalTime start, LocalTime end, Priority priority) {
        this.title = title;
        this.start = start;
        this.end = end;
        this.priority = priority;
        this.completed = false;
    }

    public String getTitle() { return title; }
    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }
    public Priority getPriority() { return priority; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean c) { this.completed = c; }

    public void setStart(LocalTime s) { this.start = s; }
    public void setEnd(LocalTime e) { this.end = e; }

    public boolean overlaps(Task other) {
        // overlap if start < other.end && other.start < end
        return this.start.isBefore(other.end) && other.start.isBefore(this.end);
    }

    @Override
    public String toString() {
        return String.format("%s - %s: %s [%s]%s",
                start, end, title, priority, completed ? " (Completed)" : "");
    }
}
