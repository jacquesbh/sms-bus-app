package com.smsbusapp.sms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.telephony.SmsMessage
import com.smsbusapp.SmsBusApplication
import com.smsbusapp.domain.SmsConfig
import com.smsbusapp.domain.TicketMessage
import com.smsbusapp.notifications.TicketNotificationManager
import java.util.UUID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return

        val messages = extractMessages(intent)
        if (messages.isEmpty()) return

        val sender = messages.firstOrNull()?.originatingAddress ?: return
        if (!SmsUtils.isFromShortCode(sender, SmsConfig.shortCode)) return

        val body = messages.joinToString(separator = "") { it.messageBody ?: "" }
        if (body.isBlank()) return
        val receivedAt = messages.minOfOrNull { it.timestampMillis } ?: System.currentTimeMillis()

        val pendingResult = goAsync()
        val ticket = TicketMessage(
            id = UUID.randomUUID().toString(),
            sender = sender,
            body = body,
            receivedAt = receivedAt
        )

        val app = context.applicationContext as? SmsBusApplication
        val repository = app?.container?.ticketRepository
        val notificationManager = app?.container?.ticketNotificationManager
        if (repository == null || notificationManager == null) {
            pendingResult.finish()
            return
        }

        CoroutineScope(Dispatchers.IO).launch {
            SmsReadMarker.markRead(context, sender, receivedAt)
            repository.addTicket(ticket)
            notificationManager.ensureChannel()
            notificationManager.showLatest()
            pendingResult.finish()
        }
    }

    private fun extractMessages(intent: Intent): List<SmsMessage> {
        val bundle = intent.extras ?: return emptyList()
        val pdus = bundle.get("pdus") as? Array<*> ?: return emptyList()
        val format = bundle.getString("format")
        return pdus.mapNotNull { pdu ->
            val bytes = pdu as? ByteArray ?: return@mapNotNull null
            if (format == null) {
                @Suppress("DEPRECATION")
                SmsMessage.createFromPdu(bytes)
            } else {
                SmsMessage.createFromPdu(bytes, format)
            }
        }
    }
}
