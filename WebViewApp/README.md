# WebViewApp

An Android app built in Java demonstrating `WebView` and `WebViewClient` for rendering both static local HTML (`StaticActivity`) and remote web pages (`RemoteActivity`).

## Tech Stack & Config

- **Language:** Java
- **Build System:** Gradle (Groovy DSL — `build.gradle`)
- **Application ID:** `com.captainrex.webviewapp`
- **Min SDK:** 25 | **Target SDK:** 37
- **Permissions:** `android.permission.INTERNET`

## Key Files

- `app/src/main/java/com/captainrex/webviewapp/MainActivity.java` — Navigation hub
- `app/src/main/java/com/captainrex/webviewapp/StaticActivity.java` — Loads static HTML content in `WebView`
- `app/src/main/java/com/captainrex/webviewapp/RemoteActivity.java` — Loads remote URLs in `WebView`

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`
- Internet access on the device/emulator for `RemoteActivity`

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `WebViewApp/` directory (do not open the parent monorepo root as a single Gradle project).
3. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
4. Connect an Android device (with USB debugging enabled) or start an Android Emulator (API 25+).
5. Click **Run** (`Shift+F10`) or build from the terminal inside `WebViewApp/`:

   ```bash
   ./gradlew assembleDebug
   ```
