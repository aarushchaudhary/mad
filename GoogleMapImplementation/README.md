# GoogleMapImplementation

An Android app built in Java demonstrating Google Maps integration using `SupportMapFragment`, `OnMapReadyCallback`, `LatLng`, `MarkerOptions`, and `CameraUpdateFactory`.

## Tech Stack & Config

- **Language:** Java
- **Build System:** Gradle (Groovy DSL — `build.gradle`)
- **Application ID:** `com.captainrex.googlemapimplementation`
- **Min SDK:** 25 | **Target SDK:** 37
- **Permissions:** `android.permission.INTERNET`

## Key Files

- `app/src/main/java/com/captainrex/googlemapimplementation/MainActivity.java` — Map initialization and marker/camera setup
- `app/src/main/AndroidManifest.xml` — Declares `INTERNET` permission and `com.google.android.geo.API_KEY` metadata

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`
- A device or emulator with **Google Play Services** installed
- A valid **Google Maps SDK for Android** API key

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `GoogleMapImplementation/` directory (do not open the parent monorepo root as a single Gradle project).
3. In `app/src/main/AndroidManifest.xml`, verify or replace the `com.google.android.geo.API_KEY` value with your own restricted Google Maps API key before publishing.
4. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
5. Connect an Android device or start an Android Emulator (API 25+) with Google Play Services.
6. Click **Run** (`Shift+F10`) or build from the terminal inside `GoogleMapImplementation/`:

   ```bash
   ./gradlew assembleDebug
   ```
