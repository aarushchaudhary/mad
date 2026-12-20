# 10SecondTimer

An Android countdown timer app built in Java that runs a 10-second timer using `CountDownTimer` and dispatches a custom `BroadcastReceiver` (`MyReceiver`) when the timer finishes.

## Tech Stack & Config

- **Language:** Java
- **Build System:** Gradle (Groovy DSL — `build.gradle`)
- **Application ID:** `com.captainrex.a10secondtimer`
- **Min SDK:** 25 | **Target SDK:** 37

## Key Files

- `app/src/main/java/com/captainrex/a10secondtimer/MainActivity.java` — Main UI and `CountDownTimer` logic
- `app/src/main/java/com/captainrex/a10secondtimer/MyReceiver.java` — `BroadcastReceiver` handling `com.captainrex.a10secondtimer.TIMER_FINISHED`

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `10SecondTimer/` directory (do not open the parent monorepo root as a single Gradle project).
3. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
4. Connect an Android device (with USB debugging enabled) or start an Android Emulator (API 25+).
5. Click **Run** (`Shift+F10`) or run from the terminal inside `10SecondTimer/`:

   ```bash
   ./gradlew assembleDebug
   ```
