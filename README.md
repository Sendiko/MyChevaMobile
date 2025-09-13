# MyChevaMobile

A Kotlin Multiplatform (KMP) mobile application targeting Android and iOS, built with Compose Multiplatform for shared UI, Ktor for networking, and Koin for dependency injection. The shared business logic and UI live in the composeApp module; platform-specific entry points exist for Android and iOS.

## Overview
- Targets: Android and iOS
- UI: JetBrains Compose Multiplatform (Material 3)
- DI: Koin
- Networking: Ktor client (OkHttp on Android, Darwin on iOS)
- Persistence: AndroidX DataStore
- Images: Coil 3 (Ktor network)
- Camera/Scanning:
  - Android: CameraX + ML Kit Barcode Scanning
  - iOS: CameraK + QR scanner plugin

Common feature packages in the shared module include: auth, dashboard, meeting, profile, roadmap, attendance, and splashscreen (see composeApp/src/commonMain/kotlin/org/chevalierlab/my).

## Tech Stack and Tooling
- Language: Kotlin 2.2.20 (multiplatform)
- UI Framework: Compose Multiplatform 1.8.2
- Build system & package manager: Gradle 8.14.3 (Kotlin DSL, Version Catalog)
- Android Gradle Plugin: 8.11.0
- Android SDK: compileSdk 36, targetSdk 36, minSdk 24
- iOS: iosArm64 and iosSimulatorArm64 targets

## Requirements
- JDK 11 (the project targets JVM 11)
- Gradle wrapper (included) — no need to install Gradle separately
- Android Studio or IntelliJ IDEA with Kotlin Multiplatform and Android support
- Android SDK and device/emulator (API 24+)
- macOS with Xcode for building/running the iOS app
  - Swift toolchain + CocoaPods not required (framework is generated directly)

## Project Structure
- composeApp — shared KMP module
  - src/commonMain — shared Kotlin and Compose UI
  - src/androidMain — Android-specific code (Manifest, MainActivity, resources)
  - src/iosMain — iOS-specific code (Compose UIViewController wrapper)
- iosApp — SwiftUI container app for iOS
- gradle — Gradle version catalog and wrapper config
- build.gradle.kts, settings.gradle.kts — root Gradle config

Relevant entry points:
- Android
  - Application: composeApp/src/androidMain/kotlin/org/chevalierlab/my/MyChevaMobileApp.kt
  - Activity: composeApp/src/androidMain/kotlin/org/chevalierlab/my/MainActivity.kt
  - Manifest: composeApp/src/androidMain/AndroidManifest.xml
- iOS
  - SwiftUI app: iosApp/iosApp/iOSApp.swift
  - SwiftUI root view: iosApp/iosApp/ContentView.swift (bridges to KMP via MainViewController)
  - KMP bridge: composeApp/src/iosMain/kotlin/org/chevalierlab/my/MainViewController.kt
- Shared UI root: composeApp/src/commonMain/kotlin/org/chevalierlab/my/core/App.kt

## Setup
1. Clone the repository
2. Open the project in Android Studio or IntelliJ IDEA (KMP support recommended)
3. Let the IDE sync Gradle and download dependencies
4. Android: ensure an emulator or device is available (API 24+)
5. iOS: open iosApp/iosApp.xcodeproj (or the iosApp workspace) in Xcode on macOS

## Build & Run
- Android (from IDE): Run the "composeApp" Android run configuration or MainActivity.
- Android (terminal):
  - macOS/Linux: ./gradlew :composeApp:assembleDebug
  - Windows: .\gradlew.bat :composeApp:assembleDebug
  - Optional install to connected device: ./gradlew :composeApp:installDebug

- iOS (from Xcode): Open iosApp in Xcode and run the iOS scheme to the simulator or device. The UI is provided by the shared KMP module via MainViewController.

Notes:
- The Android app requests Camera and Internet permissions (see AndroidManifest.xml) for scanning functionality.

## Scripts and Common Gradle Tasks
- Build Android debug: ./gradlew :composeApp:assembleDebug
- Build Android release: ./gradlew :composeApp:assembleRelease
- Install Android debug: ./gradlew :composeApp:installDebug
- Run tests: ./gradlew :composeApp:allTests or ./gradlew :composeApp:check
- Clean: ./gradlew clean

## Environment Variables and Configuration
No required environment variables are defined in the repository at this time.
- TODO: If the app integrates with remote APIs, document configurable endpoints (e.g., base URL) and how to set them per build type or via environment/Gradle properties.

## Tests
- Location: composeApp/src/commonTest/kotlin
- Example test: ComposeAppCommonTest
- Run from IDE: Use the Gradle tool window (Tasks > verification > check) or run tests within the source set
- Run from terminal: ./gradlew :composeApp:allTests

## Useful Paths
- Shared theme: composeApp/src/commonMain/kotlin/org/chevalierlab/my/core/ui/theme
- DI setup: composeApp/src/commonMain/kotlin/org/chevalierlab/my/core/di
- Features: composeApp/src/commonMain/kotlin/org/chevalierlab/my/<feature>

## License
No license file is present in the repository.
- TODO: Add a LICENSE file (e.g., MIT/Apache-2.0) and update this section accordingly.

## Acknowledgements
- Kotlin Multiplatform and Compose Multiplatform by JetBrains
- Libraries: Ktor, Koin, DataStore, Coil, CameraX, ML Kit, CameraK