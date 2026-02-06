package com.smsbusapp.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.smsbusapp.SmsBusApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TicketNotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val app = context.applicationContext as? SmsBusApplication ?: return
        val manager = app.container.ticketNotificationManager
        manager.ensureChannel()

        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            when (intent.action) {
                TicketNotificationManager.ACTION_NEXT -> manager.showNext()
                TicketNotificationManager.ACTION_PREV -> manager.showPrev()
            }
            pendingResult.finish()
        }
    }
}
