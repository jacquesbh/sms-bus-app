# SMS Behavior

Short code:
- Example: 35700 (configured in code).
- Config: `app/src/main/java/com/smsbusapp/domain/SmsConfig.kt`

Outgoing content:
- Format: "bus {lineNumber}" (lowercase, single space).
- One SMS per ticket.
- Quantity > 1 triggers multiple identical SMS messages.

Permissions:
- SEND_SMS for sending.
- RECEIVE_SMS for reading replies.
- READ_SMS for marking read (only if app is default SMS app).

Receiving:
- The app listens to SMS_RECEIVED.
- It filters by the configured short code.
- Replies are stored and shown as tickets in the app.
- The app posts its own ticket notification with full content.
- It attempts to mark the SMS as read only when it is the default SMS app.

Notifications:
- A single notification is updated with Next/Previous actions when multiple tickets exist.
- The expanded notification shows the full ticket text.
- The notification opens the app when tapped.

Implementation:
- Sender: `app/src/main/java/com/smsbusapp/sms/SmsSender.kt`
- Receiver: `app/src/main/java/com/smsbusapp/sms/SmsReceiver.kt`

Limitations:
- Device must support SMS and have a SIM with SMS enabled.
- Some OEMs may restrict SMS receivers; users may need to grant permissions manually.
- This app does not charge or process payments.
- On some devices, SMS delivery to non-default apps can be delayed.
- Deleting a ticket only removes it from the app list, not from the SMS inbox.
