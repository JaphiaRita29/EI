# Astronaut Daily Schedule Organizer (Java)

Console-based application to help astronauts organize daily schedules.
Implements Singleton, Factory, and Observer patterns. Provides CRUD operations on tasks,
validates overlaps, handles errors, and logs activity to a file.

## How to build & run (using command-line)
Requires Java 8+ and `javac` & `java` on PATH.

1. Extract the ZIP to a folder.
2. Compile (from project root):
   ```bash
   javac -d out src/com/astronaut/scheduler/*.java src/com/astronaut/scheduler/exceptions/*.java src/com/astronaut/scheduler/utils/*.java
   ```
3. Run:
   ```bash
   java -cp out com.astronaut.scheduler.Main
   ```

## Notes
- Each class is in its own file in `src/com/astronaut/scheduler` (and subpackages).
- Logs are written to `logs/app.log`.
- The console UI uses `Scanner` and keeps running until you choose Exit.

