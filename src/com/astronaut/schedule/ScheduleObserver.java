package com.astronaut.schedule;

public interface ScheduleObserver {
    void onConflict(Task existing, Task incoming);
    void onTaskAdded(Task task);
    void onTaskRemoved(Task task);
}
