# Bus Data

Bus lines are stored in code and include:
- Line number (string).
- Color (hex).
- Two destinations (forward and reverse).

Location:
- `app/src/main/java/com/smsbusapp/domain/BusCatalog.kt`

Short code:
- Defined once in configuration (example: 35700).

Limits:
- Max tickets per send: 6 (SmsConfig.maxTickets).

Favorites:
- Stored as a set of bus numbers in DataStore.
