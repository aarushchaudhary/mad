# GroceryApp

An Android grocery list and order summary app built in Java using `ListView`, a custom `GroceryAdapter`, `DatePickerDialog`, and `Intent` navigation to `SummaryActivity`.

## Tech Stack & Config

- **Language:** Java
- **Build System:** Gradle (Groovy DSL — `build.gradle`)
- **Application ID:** `com.captainrex.groceryapp`
- **Min SDK:** 25 | **Target SDK:** 37

## Key Files

- `app/src/main/java/com/captainrex/groceryapp/MainActivity.java` — Main grocery selection and date picker flow
- `app/src/main/java/com/captainrex/groceryapp/GroceryItem.java` — Grocery item model
- `app/src/main/java/com/captainrex/groceryapp/GroceryAdapter.java` — Custom `ListView` adapter
- `app/src/main/java/com/captainrex/groceryapp/SummaryActivity.java` — Displays the selected items summary

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- JDK 11 or higher (bundled with Android Studio)
- Android SDK matching the project's `compileSdk` / `targetSdk`

## Setup & Run

1. Open **Android Studio** and select **File > Open...**.
2. Choose the `GroceryApp/` directory (do not open the parent monorepo root as a single Gradle project).
3. Wait for Gradle sync to finish. Android Studio will automatically generate `local.properties` with your local Android SDK path.
4. Connect an Android device (with USB debugging enabled) or start an Android Emulator (API 25+).
5. Click **Run** (`Shift+F10`) or build from the terminal inside `GroceryApp/`:

   ```bash
   ./gradlew assembleDebug
   ```
