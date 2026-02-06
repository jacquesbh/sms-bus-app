# SMS Bus App

This project is a simple Android application that helps users buy bus tickets by sending pre-formatted SMS messages to a short code (example: 35700). The user selects a bus line, chooses the number of tickets, and the app sends the required SMS messages. Incoming SMS replies are captured and shown as tickets inside the app for quick display to the driver.

Scope:
- Local, on-device SMS sending using the phone's SMS system.
- Hardcoded bus line data (number, color, destinations) stored in code.
- Favorites list for quick access.
- Ticket inbox showing SMS replies.
- Built with Kotlin and Jetpack Compose.
- Full-screen ticket viewer with swipe between tickets.
- Ticket notification with Next/Previous actions.
- Favorites home screen widget.
- In-app FAQ and legal pages.
- Multi-language UI selector.

Non-goals:
- No payment processing or billing logic.
- No backend server.
- No user accounts.

Primary user flow:
1. Open app.
2. Pick a bus line (favorites first).
3. Choose destination and ticket quantity.
4. Tap Send to issue the SMS messages.
5. See incoming ticket replies in the app.
