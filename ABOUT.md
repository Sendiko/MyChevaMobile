# About MyChevaMobile

**MyChevaMobile** (**MyCheva**) is the official cross-platform mobile companion application for **Chevalier Lab** (`org.chevalierlab.my`). Built with **Kotlin Multiplatform (KMP)** and **Compose Multiplatform**, it delivers a unified experience across **Android** and **iOS** for lab members to manage daily community activities—including event attendance via QR scanning, meeting schedules, division learning roadmaps, announcements, discussion forums, and member profiles.

---

## Project Metadata

| Property | Value |
| --- | --- |
| **Application Name** | MyCheva / MyCheva Mobile |
| **Package / Application ID** | `org.chevalierlab.my` (iOS bundle: `org.chevalierlab.my.MyChevaMobile`) |
| **Current Version** | `1.0.0-rc02` (versionCode `10`) |
| **Release Tags** | `v1.0.0-rc01`, `v1.0.0-rc02` |
| **Target Platforms** | Android (API 24–36), iOS (`iosArm64`, `iosSimulatorArm64`) |
| **UI Language** | Indonesian (with English fallback error strings) |
| **Repository** | [github.com/Sendiko/MyChevaMobile](https://github.com/Sendiko/MyChevaMobile) |
| **License** | Not specified (no `LICENSE` file currently present in the repository) |

---

## Core Features

MyChevaMobile is organized around nine primary feature areas:

1. **Splash & Version Check (`splashscreen`)**
   - Displays the Chevalier Lab identity on launch, checks stored session credentials to route users directly to the main dashboard or login flow, and queries the backend for the latest application version.
2. **Authentication (`auth`)**
   - **Login**: Authenticates members with username and password, registers the device's Firebase Cloud Messaging (FCM) token, and persists session tokens and user IDs locally.
   - **Reset Password**: Supports email-based password recovery.
3. **Dashboard (`dashboard`)**
   - Greets members based on local time of day (*Selamat pagi / siang / malam*), highlights upcoming events (*Acara minggu ini*), and provides quick access to QR Attendance, Roadmap, Schedule, Forum, Announcements, and Profile with shared-element transitions.
4. **QR Attendance (`attendance`)**
   - Live camera preview with real-time QR code scanning and flashlight/torch toggle for checking in to Chevalier Lab events.
5. **Meetings & Schedule (`meeting`)**
   - Lists upcoming and past lab meetings with a horizontal date overview and search filtering, plus a detail screen displaying event name, date, time, meeting type, location, and description.
6. **Division Roadmap (`roadmap`)**
   - Displays a sequential learning and progression roadmap tailored to the member's division.
7. **Announcements & Offline Bookmarks (`announcement`)**
   - Fetches lab announcements (including image attachments), receives push notifications via the Android `announcement` FCM topic, and lets members bookmark announcements locally using Room + SQLite for persistent access.
8. **Discussion Forum (`forum`)**
   - Community feed where members can browse discussions, publish new posts, and view or reply to existing threads.
9. **Member Profile (`profile`)**
   - Displays member details (avatar, username, full name, student ID / NIM, email, faculty, major, and division), provides bottom-sheet flows to update username or password, and handles logout.

---

## Architecture

The shared code in `composeApp/src/commonMain` follows a **feature-first Clean Architecture** pattern paired with **Unidirectional Data Flow (UDF / MVI)**:

- **Presentation Layer**: Jetpack/Compose Multiplatform screens, reusable UI components, `State` data classes, `Event` sealed hierarchies, and `ViewModel`s exposing `StateFlow`.
- **Domain Layer**: Pure Kotlin domain models and repository contracts.
- **Data Layer**: Repository implementations, remote/local data sources, Ktor DTOs, Room entities/DAOs, and mappers.
- **Error Handling**: Typed `Result<D, E>` and `DataError` (`Remote` & `Local`) models translated into UI-ready messages via `UiText`.
- **Navigation**: Type-safe Compose Navigation (`AuthGraph` and `MainGraph`) wrapped in `SharedTransitionLayout` for smooth transitions between dashboard cards and feature screens.
- **Dependency Injection**: Koin wires shared repositories, data sources, HTTP client, and ViewModels in `sharedModules`, while `platformModules` supplies platform-specific bindings (DataStore path, Ktor engine, and Room database builder).

### Module Overview

- `composeApp/src/commonMain`: Shared business logic, Compose UI, resources (drawables, fonts, strings), DI, Room database schema, and networking.
- `composeApp/src/androidMain`: Android `Application`, `MainActivity` (Edge-to-Edge, notification permissions, FCM topic subscription), `PushNotificationService`, and Android platform DI bindings.
- `composeApp/src/iosMain`: `MainViewController` Compose bridge and iOS platform DI bindings.
- `iosApp`: SwiftUI host application (`iOSApp.swift`, `ContentView.swift`) embedding the generated static `ComposeApp` framework.

---

## Tech Stack

| Category | Technology / Library | Version |
| --- | --- | --- |
| **Language** | Kotlin Multiplatform | `2.2.21` |
| **UI Framework** | Compose Multiplatform (Material 3) | `1.9.3` |
| **Navigation** | JetBrains Navigation Compose (Type-Safe) | `2.9.1` |
| **Lifecycle / ViewModel** | JetBrains AndroidX Lifecycle | `2.9.6` |
| **Dependency Injection** | Koin (Core, Compose, ViewModel, Android) | `4.1.1` |
| **Networking** | Ktor Client (`OkHttp` on Android, `Darwin` on iOS) | `3.3.3` |
| **Serialization & Time** | `kotlinx-serialization-json` / `kotlinx-datetime` | `1.9.0` / `0.7.1` |
| **Local Database** | Room Multiplatform + Bundled SQLite + KSP | `2.8.4` / `2.6.2` |
| **Preferences Storage** | AndroidX DataStore Preferences | `1.2.0` |
| **Image Loading** | Coil 3 (`coil-compose`, `coil-network-ktor3`) | `3.3.0` |
| **Camera & QR Scanning** | CameraK + QR Scanner Plugin; Android CameraX & ML Kit | `0.0.12` / `0.0.8` |
| **Push Notifications** | Firebase Cloud Messaging (Android, BOM) | `34.6.0` |
| **Build Configuration** | Gradle `8.14.3`, AGP `8.12.3`, BuildConfig Plugin | `6.0.6` |

---

## Design & Branding

- **Theme**: Custom Material 3 light theme (`MyChevaTheme`) centered around Chevalier Lab's signature orange primary color (`#EF8619`, with shades from `#FEF9EE` to `#401A0A`), clean neutral surfaces (`#FFFFFF`–`#212121`), and semantic alert colors (Success, Info, Warning, Error).
- **Typography**: Bundled **Poppins** font family (`Normal`, `Medium`, `SemiBold`, `Bold`) applied across the full Material 3 typography scale.
- **Visual Assets**: Custom Chevalier Lab branding, division/tech icons, and dedicated illustration states for network errors (`bad_request`, `unauthorized`, `not_found`, `server_error`).

---

## Configuration & Environments

The build uses the Gradle BuildConfig plugin to generate compile-time constants (`APP_VERSION`, `APP_VERSION_CODE`, `BASE_URL`, `IS_PROD`) in `org.chevalierlab.my`:

- **Environment selection**: Controlled via Gradle property `-Penv=dev` (default) or `-Penv=prod`, resolving `<env>.baseUrl` from `local.properties`.
- **Android Release Signing**: Configured in `composeApp/build.gradle.kts` via `local.properties` (`store.file`, `store.password`, `key.alias`, `key.password`).
- **Database Schemas**: Room exports schema JSON files to `composeApp/schemas/`.

---

## Contributors

Based on the repository's Git history:

- **Sendiko** — Primary author and maintainer
- **Yasser Abdulah Ramadhan** — Contributor
