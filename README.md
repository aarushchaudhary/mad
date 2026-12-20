# 📱 Mobile Application Development

A collection of Android (Java) and Flutter (Dart) apps built for Mobile App Development.

---

## 📚 Contents

### Native Android Projects (Java / Gradle)

| Project | Description | Setup Guide |
| :--- | :--- | :--- |
| **10SecondTimer** | 10-second `CountDownTimer` that triggers a custom `BroadcastReceiver` (`MyReceiver`) on completion | [README](./10SecondTimer/README.md) |
| **AgeCalc** | Age calculator application | [README](./AgeCalc/README.md) |
| **BookRecommendationApp** | Book recommendation app using `Spinner` selection | [README](./BookRecommendationApp/README.md) |
| **CRUDSQLite** | Local database CRUD (Create, Read, Update, Delete) app using `SQLiteOpenHelper` | [README](./CRUDSQLite/README.md) |
| **DateandTimePicker** | Date and `TimePicker` input form passing data to `SubmissionActivity` via `Intent` | [README](./DateandTimePicker/README.md) |
| **FactEvenOdd** | Computes factorial and checks whether a number is even or odd | [README](./FactEvenOdd/README.md) |
| **GoogleMapImplementation** | Interactive map using `SupportMapFragment`, `LatLng`, and `MarkerOptions` | [README](./GoogleMapImplementation/README.md) |
| **GreetingApp** | Multi-screen greeting app passing user input to `WelcomeActivity` via `Intent` | [README](./GreetingApp/README.md) |
| **GroceryApp** | Grocery list with `ListView`, custom `GroceryAdapter`, `DatePickerDialog`, and `SummaryActivity` | [README](./GroceryApp/README.md) |
| **myapp** | Simple button-click counter app | [README](./myapp/README.md) |
| **OpenCamera** | Launches the device camera using an implicit `MediaStore` `Intent` | [README](./OpenCamera/README.md) |
| **SimpleCalculator** | Basic arithmetic calculator | [README](./SimpleCalculator/README.md) |
| **StudentProfile** | Student profile form passing data to `ReadDataActivity` via `Intent` | [README](./StudentProfile/README.md) |
| **SumofSeries** | Calculates the sum of a series and displays the result in `ResultActivity` | [README](./SumofSeries/README.md) |
| **todolist** | Task manager using `RecyclerView`, `AlertDialog`, and `SQLiteDatabase` | [README](./todolist/README.md) |
| **VisitorApp** | Visitor registration and logging app | [README](./VisitorApp/README.md) |
| **WebViewApp** | Renders both static HTML (`StaticActivity`) and remote web pages (`RemoteActivity`) in `WebView` | [README](./WebViewApp/README.md) |

### Flutter Project (Dart)

| Project | Description | Setup Guide |
| :--- | :--- | :--- |
| **first_flutter_app** | Starter Flutter Material counter application (`lib/main.dart`) | [README](./first_flutter_app/README.md) |

---

## ⚠️ Notes for Running Projects

- **Open Individual Folders in Android Studio:** Each Android app is a standalone Gradle project. Open the specific app folder (e.g., `CRUDSQLite/`) via **File > Open...** rather than opening this monorepo root.
- **Google Maps API Key:** `GoogleMapImplementation/app/src/main/AndroidManifest.xml` includes a `com.google.android.geo.API_KEY` entry. Replace or restrict it with your own Google Maps SDK for Android key before deploying or sharing publicly, and run on a device/emulator with Google Play Services.
- **Flutter Setup:** For `first_flutter_app`, ensure the Flutter SDK (`Dart ^3.13.5`) is installed, then run `flutter pub get` and `flutter run` inside `first_flutter_app/`.

---

## 🚀 Technologies Used

- **Android SDK** & **Android Studio**
- **Java** & **Gradle** (Groovy & Kotlin DSL)
- **SQLite** (`SQLiteOpenHelper`)
- **Google Maps SDK for Android**
- **Flutter** & **Dart**
