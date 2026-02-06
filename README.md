# SMS Bus App

Simple Android app to buy bus tickets by sending a pre-formatted SMS to a short code (example: 35700). Users pick a bus line, choose quantity, and the app sends the SMS messages. Incoming replies are stored and shown as tickets.

## Features
- Hardcoded bus catalog with colors and destinations
- Favorites pinned to the top
- One-tap purchase flow with quantity stepper
- Ticket inbox for SMS replies
- Favorites widget for quick access
- Multi-language UI with in-app selector
- In-app FAQ and legal pages
- Ticket notifications with next/previous actions

## Tech
- Kotlin + Jetpack Compose
- DataStore for favorites and tickets
- Local SMS sender + receiver

## Requirements
- Android Studio (recommended)
- JDK 17
- Android SDK (set `ANDROID_HOME` or `sdk.dir` in `local.properties`)

## Run
1. Open the project in Android Studio.
2. Sync Gradle.
3. Run on a device with SMS support.

## CLI
Generate Gradle wrapper if needed:
```
gradle wrapper
```

Run unit tests:
```
./gradlew test
```

Makefile shortcuts:
```
make test
make assemble
```

## Configuration
- Short code: `app/src/main/java/com/smsbusapp/domain/SmsConfig.kt`
- Bus data: `app/src/main/java/com/smsbusapp/domain/BusCatalog.kt`

## Permissions
- SEND_SMS and RECEIVE_SMS are required.

## Docs
See `docs/` for architecture, UX, SMS behavior, and testing notes.
