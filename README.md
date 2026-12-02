# FindIt — AI Lost & Found Android App

**FindIt** is a native Android application built with Kotlin and Jetpack Compose that helps campus and community users report found items, search for lost belongings using AI-assisted matching, and coordinate safe handovers.

---

## Features

- **Report Found & Search Lost Items**: Upload or capture item photos with category, color, brand, and description details for AI-powered matching.
- **GPS Location Picker**: One-tap current location detection using Google Play Services **Fused Location Provider** and Android **Geocoder** reverse geocoding.
- **Offline-First Caching**: Local persistence powered by **Room Database** (`FindItDatabase`) with reactive `Flow` updates and stale-while-revalidate sync.
- **In-App Messaging**: Real-time polling 1-to-1 chat (`ChatScreen`) and inbox (`MessagesScreen`) so finders and owners can communicate without exposing personal phone numbers.
- **Admin Claim & Privacy Controls**:
  - Always-active **Claim Item (Admin)** verification workflow where users submit ownership proof for admin approval/rejection.
  - Admin toggle switches to enable/disable **Direct Contact (Phone / Email)** and **Direct In-App Chat** across all item detail cards.
- **Authentication & Notifications**: Email/password login, Google Sign-In (Credential Manager), personal item tracking (`MyItemsScreen`), and match notifications.

---

## Tech Stack

- **Language & UI**: Kotlin, Jetpack Compose, Material 3, Navigation Compose
- **Architecture**: MVVM (`FindItViewModel` + `StateFlow`), Repository pattern
- **Networking**: Retrofit 2, OkHttp, Gson
- **Local Storage**: Room (`2.6.1`), SharedPreferences (session storage)
- **Location & Media**: `play-services-location`, Coil
- **Backend API**: Flask + SQLAlchemy (`lost-and-found-app`)

---

## Project Structure

```text
app/src/main/java/com/vanshtyagi/findit/
├── data/
│   ├── local/        # Room database, DAO, entities, type converters, session cache
│   ├── remote/       # Retrofit API service, client, DTO models
│   ├── repository/   # FindItRepository
│   └── util/         # Image compression & GPS LocationUtils
├── ui/
│   ├── components/   # Shared UI components (LocationPickerField, etc.)
│   ├── screens/      # Home, Browse, ReportFound, SearchLost, Messages, Chat, Admin, Auth, MyItems, Notifications
│   ├── theme/        # Material 3 theme & FindItColors
│   └── viewmodel/    # FindItViewModel & FindItUiState
└── MainActivity.kt   # NavHost & bottom navigation wiring
```

---

## Getting Started

### Prerequisites
- Android Studio (Ladybug or newer recommended)
- JDK 17
- Android SDK 35 (`minSdk = 26`, `targetSdk = 35`)

### Build & Run
1. Clone the repository:
   ```bash
   git clone https://github.com/vanshtyagi001/FindIt-android.git
   cd FindIt-android
   ```
2. Open the project in Android Studio and let Gradle sync.
3. Build the debug APK from the terminal:
   ```powershell
   .\gradlew.bat assembleDebug
   ```
4. Run on an emulator or physical Android device (`Android 8.0+`).
