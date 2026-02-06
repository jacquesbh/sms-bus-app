# Setup

This repository contains a single Android app module.

Requirements:
- Android Studio (recommended) with SDK 34.
- JDK 17.
- Android SDK location configured via ANDROID_HOME or local.properties.

Build and run:
- Open the project in Android Studio.
- Let Android Studio sync Gradle.
- Run the app on a device or emulator with telephony support.

Permissions:
- Accept SMS permissions on first launch for sending and receiving.
- Marking SMS as read only works if the app is the default SMS app.

Testing:
- Unit tests: run from Android Studio or `./gradlew test` if Gradle wrapper is configured.
- Instrumented tests: run on a device/emulator.

Makefile:
- `make test` runs unit tests.
- `make assemble` builds a debug APK.

Notes:
- Gradle wrapper is included; use `./gradlew` for CLI builds.
