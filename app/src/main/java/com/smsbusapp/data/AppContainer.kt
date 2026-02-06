package com.smsbusapp.data

import android.content.Context
import com.smsbusapp.domain.BusCatalog
import com.smsbusapp.notifications.TicketNotificationManager
import com.smsbusapp.sms.SmsSender

class AppContainer(context: Context) {
    private val dataStore = context.smsBusDataStore

    val favoritesRepository = FavoritesRepository(dataStore)
    val ticketRepository = TicketRepository(dataStore)
    val notificationStateRepository = NotificationStateRepository(dataStore)
    val busCatalog = BusCatalog
    val smsSender = SmsSender(context)
    val ticketNotificationManager = TicketNotificationManager(
        context = context,
        ticketRepository = ticketRepository,
        notificationStateRepository = notificationStateRepository,
        busCatalog = busCatalog
    )
}
