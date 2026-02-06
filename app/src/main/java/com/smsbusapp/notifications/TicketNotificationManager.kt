package com.smsbusapp.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.smsbusapp.MainActivity
import com.smsbusapp.R
import com.smsbusapp.data.NotificationStateRepository
import com.smsbusapp.data.TicketRepository
import com.smsbusapp.domain.BusCatalog
import com.smsbusapp.domain.TicketMessage
import com.smsbusapp.ui.components.extractBusNumber
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.flow.first

class TicketNotificationManager(
    private val context: Context,
    private val ticketRepository: TicketRepository,
    private val notificationStateRepository: NotificationStateRepository,
    private val busCatalog: BusCatalog
) {
    fun ensureChannel() {
        val manager = context.getSystemService(NotificationManager::class.java) ?: return
        val channel = NotificationChannel(
            CHANNEL_ID,
            context.getString(R.string.tickets_title),
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = context.getString(R.string.ticket_viewer_title)
        }
        manager.createNotificationChannel(channel)
    }

    suspend fun showLatest() {
        val tickets = ticketRepository.tickets.first()
        if (tickets.isEmpty()) return
        notificationStateRepository.setIndex(0)
        showNotification(tickets, 0)
    }

    suspend fun showNext() {
        val tickets = ticketRepository.tickets.first()
        if (tickets.isEmpty()) return
        val current = notificationStateRepository.getIndex()
        val next = (current + 1) % tickets.size
        notificationStateRepository.setIndex(next)
        showNotification(tickets, next)
    }

    suspend fun showPrev() {
        val tickets = ticketRepository.tickets.first()
        if (tickets.isEmpty()) return
        val current = notificationStateRepository.getIndex()
        val prev = if (current - 1 < 0) tickets.lastIndex else current - 1
        notificationStateRepository.setIndex(prev)
        showNotification(tickets, prev)
    }

    private fun showNotification(tickets: List<TicketMessage>, index: Int) {
        val ticket = tickets[index]
        val busNumber = extractBusNumber(ticket.body)
        val title = busNumber?.let {
            context.getString(R.string.ticket_bus_label, it)
        } ?: context.getString(R.string.ticket_sms_fallback)

        val validUntil = ticket.receivedAt + VALIDITY_MS
        val timeFormatter = SimpleDateFormat("HH:mm", Locale.getDefault())
        val validTime = timeFormatter.format(Date(validUntil))
        val contentText = context.getString(R.string.notification_valid_until, validTime)

        val actionPrev = PendingIntent.getBroadcast(
            context,
            1,
            Intent(context, TicketNotificationReceiver::class.java).setAction(ACTION_PREV),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val actionNext = PendingIntent.getBroadcast(
            context,
            2,
            Intent(context, TicketNotificationReceiver::class.java).setAction(ACTION_NEXT),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val contentIntent = PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val busColor = busNumber?.let { number ->
            busCatalog.lines.firstOrNull { it.number == number }?.colorHex
        }

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_ticket)
            .setContentTitle(title)
            .setContentText(contentText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(ticket.body))
            .setContentIntent(contentIntent)
            .setOnlyAlertOnce(true)
            .setAutoCancel(false)
            .setOngoing(false)
            .setSubText("${index + 1}/${tickets.size}")
            .addAction(R.drawable.ic_ticket, context.getString(R.string.notification_prev), actionPrev)
            .addAction(R.drawable.ic_ticket, context.getString(R.string.notification_next), actionNext)

        if (!busColor.isNullOrBlank()) {
            runCatching {
                builder.setColor(android.graphics.Color.parseColor(busColor))
                builder.setColorized(true)
            }
        }

        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, builder.build())
    }

    companion object {
        const val CHANNEL_ID = "ticket_channel"
        const val NOTIFICATION_ID = 1201
        const val ACTION_NEXT = "com.smsbusapp.TICKET_NEXT"
        const val ACTION_PREV = "com.smsbusapp.TICKET_PREV"
        private const val VALIDITY_MS = 60 * 60 * 1000L
    }
}
