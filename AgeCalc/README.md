# AgeCalc

An Android age calculator app built in Java.

## Tech Stack & Config

- **Language:** Java
- **Build System:** Gradle (Groovy DSL — `build.gradle`)
- **Application ID:** `com.captainrex.agecalc`
- **Min SDK:** 24 | **Target SDK:** 36

## Key Files

- `app/src/main/java/com/captainrex/agecalc/MainActivity.java` — Main activity and age calculation logic

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `AgeCalc/` directory (do not open the parent monorepo root as a single Gradle project).
3. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
4. Connect an Android device (with USB debugging enabled) or start an Android Emulator (API 24+).
5. Click **Run** (`Shift+F10`) or build from the terminal inside `AgeCalc/`:

   ```bash
   ./gradlew assembleDebug
   ```
