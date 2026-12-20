# StudentProfile

An Android student profile form app built in Java that collects student details in `MainActivity` and passes them via `Intent` to `ReadDataActivity`.

## Tech Stack & Config

- **Language:** Java
- **Build System:** Gradle (Groovy DSL — `build.gradle`)
- **Application ID:** `com.captainrex.studentprofile`
- **Min SDK:** 25 | **Target SDK:** 37

## Key Files

- `app/src/main/java/com/captainrex/studentprofile/MainActivity.java` — Student profile input form
- `app/src/main/java/com/captainrex/studentprofile/ReadDataActivity.java` — Displays submitted student profile data

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `StudentProfile/` directory (do not open the parent monorepo root as a single Gradle project).
3. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
4. Connect an Android device (with USB debugging enabled) or start an Android Emulator (API 25+).
5. Click **Run** (`Shift+F10`) or build from the terminal inside `StudentProfile/`:

   ```bash
   ./gradlew assembleDebug
   ```
