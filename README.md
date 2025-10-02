# Astronaut Daily Schedule Organizer
Console-based Java implementation fulfilling the exercise requirements:
- Singleton `ScheduleManager`
- `TaskFactory` to create tasks
- Observer pattern via `ScheduleObserver` and `ConflictNotifier` to notify conflicts and updates

## Build & Run
Requires JDK 11+.

From project root:
```
javac -d out src/com/astronaut/schedule/*.java
java -cp out com.astronaut.schedule.Main
```

Example usage:
`add MorningExercise 07:00 08:00 high`
`view`
`add TeamMeeting 09:00 10:00 medium`
`add Training 09:30 10:30 high` -> will show conflict

