# Testing

Unit tests:
- SMS format builder (ensures "bus {line}" format).
- Favorites repository behavior (toggle, persist, order).
- Ticket storage serialization round-trip.
- Bus list ordering with favorites.

Test files:
- `app/src/test/java/com/smsbusapp/SmsFormatterTest.kt`
- `app/src/test/java/com/smsbusapp/FavoritesRepositoryTest.kt`
- `app/src/test/java/com/smsbusapp/TicketRepositoryTest.kt`
- `app/src/test/java/com/smsbusapp/BusOrderingTest.kt`

Instrumentation:
- Optional: Compose UI tests for list rendering.

Notes:
- SMS sending and receiving require device/emulator with telephony support.
- Unit tests avoid device dependencies by isolating logic.
