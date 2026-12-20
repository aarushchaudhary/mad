# DateandTimePicker

An Android app built in Java demonstrating `TimePicker` / date-time selection and passing the submitted values to a second screen (`SubmissionActivity`) via `Intent`.

## Tech Stack & Config

- **Language:** Java
- **Build System:** Gradle (Groovy DSL — `build.gradle`)
- **Application ID:** `com.captainrex.dateandtimepicker`
- **Min SDK:** 25 | **Target SDK:** 37

## Key Files

- `app/src/main/java/com/captainrex/dateandtimepicker/MainActivity.java` — Date/time input screen
- `app/src/main/java/com/captainrex/dateandtimepicker/SubmissionActivity.java` — Displays submitted date and time

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `DateandTimePicker/` directory (do not open the parent monorepo root as a single Gradle project).
3. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
4. Connect an Android device (with USB debugging enabled) or start an Android Emulator (API 25+).
5. Click **Run** (`Shift+F10`) or build from the terminal inside `DateandTimePicker/`:

   ```bash
   ./gradlew assembleDebug
   ```
