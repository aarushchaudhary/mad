# OpenCamera

An Android app built in Java that launches the device camera using an implicit `MediaStore` `Intent` (`ACTION_IMAGE_CAPTURE`).

## Tech Stack & Config

- **Language:** Java
- **Build System:** Gradle (Groovy DSL — `build.gradle`)
- **Application ID:** `com.captainrex.opencamera`
- **Min SDK:** 25 | **Target SDK:** 37

## Key Files

- `app/src/main/java/com/captainrex/opencamera/MainActivity.java` — Camera `Intent` launch and result handling

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`
- A physical Android device or an emulator configured with a virtual camera

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `OpenCamera/` directory (do not open the parent monorepo root as a single Gradle project).
3. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
4. Connect an Android device (with USB debugging enabled) or start an Android Emulator (API 25+) with camera support enabled.
5. Click **Run** (`Shift+F10`) or build from the terminal inside `OpenCamera/`:

   ```bash
   ./gradlew assembleDebug
   ```
