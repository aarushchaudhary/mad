# SimpleCalculator

An Android calculator app built in Java for basic arithmetic operations.

## Tech Stack & Config

- **Language:** Java
- **Build System:** Gradle (Kotlin DSL — `build.gradle.kts`)
- **Application ID:** `com.captainrex.simplecalculator`
- **Min SDK:** 24 | **Target SDK:** 36

## Key Files

- `app/src/main/java/com/captainrex/simplecalculator/MainActivity.java` — Main calculator UI and arithmetic logic

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `SimpleCalculator/` directory (do not open the parent monorepo root as a single Gradle project).
3. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
4. Connect an Android device (with USB debugging enabled) or start an Android Emulator (API 24+).
5. Click **Run** (`Shift+F10`) or build from the terminal inside `SimpleCalculator/`:

   ```bash
   ./gradlew assembleDebug
   ```
