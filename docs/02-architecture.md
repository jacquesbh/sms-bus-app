# Architecture

Stack:
- Kotlin, Android SDK 34.
- Jetpack Compose + Material 3 for UI.
- DataStore (Preferences) for local persistence.
- Kotlinx Serialization for storing ticket payloads.

Layers:
- domain: immutable models and formatting rules.
- data: repositories and persistence.
- sms: SMS sender + receiver glue.
- ui: Compose screens and ViewModel.

Composition:
- SmsBusApplication holds AppContainer (repositories + SMS sender).
- MainViewModel uses AppContainer to build UI state.
- SmsReceiver writes ticket replies into TicketRepository.
- MainScreen hosts a drawer and a ticket viewer dialog.
- TicketNotificationManager manages a single expandable notification with paging actions.
- FavoritesWidgetProvider exposes favorites as a home screen widget.
- AppScreen controls in-app navigation between home and info pages.

Data flow:
- Bus catalog is an in-code list.
- Favorites stored as a set of bus numbers in DataStore.
- Ticket replies stored as a JSON list in DataStore.
- ViewModel combines flows into a single UI state.

Key decisions:
- No backend to keep the app private and lightweight.
- Favorites and tickets persist across restarts.
- SMS reply collection uses SMS_RECEIVED broadcast.
