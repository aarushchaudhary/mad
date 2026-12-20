# todolist

An Android To-Do List app built in Java using `RecyclerView`, `AlertDialog`, and local `SQLiteDatabase` persistence via `SQLiteOpenHelper`.

## Tech Stack & Config

- **Language:** Java
- **Database:** SQLite (`DatabaseHelper` extending `SQLiteOpenHelper`)
- **Build System:** Gradle (Groovy DSL — `build.gradle`)
- **Application ID:** `com.captainrex.todolist`
- **Min SDK:** 25 | **Target SDK:** 36

## Key Files

- `app/src/main/java/com/captainrex/todolist/MainActivity.java` — Main task list UI and `AlertDialog` interactions
- `app/src/main/java/com/captainrex/todolist/Task.java` — Task model
- `app/src/main/java/com/captainrex/todolist/TaskAdapter.java` — `RecyclerView` adapter for tasks
- `app/src/main/java/com/captainrex/todolist/DatabaseHelper.java` — SQLite schema and CRUD helper

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `todolist/` directory (do not open the parent monorepo root as a single Gradle project).
3. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
4. Connect an Android device (with USB debugging enabled) or start an Android Emulator (API 25+).
5. Click **Run** (`Shift+F10`) or build from the terminal inside `todolist/`:

   ```bash
   ./gradlew assembleDebug
   ```
