package com.smsbusapp.sms

import android.content.ContentValues
import android.content.Context
import android.provider.Telephony

object SmsReadMarker {
    fun markRead(context: Context, sender: String, timestampMillis: Long) {
        val defaultPackage = Telephony.Sms.getDefaultSmsPackage(context)
        if (defaultPackage != context.packageName) return

        val minTime = timestampMillis - 60_000
        val maxTime = timestampMillis + 60_000
        val selection = "${Telephony.Sms.ADDRESS}=? AND ${Telephony.Sms.DATE}>=? AND ${Telephony.Sms.DATE}<=?"
        val args = arrayOf(sender, minTime.toString(), maxTime.toString())

        val values = ContentValues().apply {
            put(Telephony.Sms.READ, 1)
            put(Telephony.Sms.SEEN, 1)
        }

        runCatching {
            context.contentResolver.update(
                Telephony.Sms.Inbox.CONTENT_URI,
                values,
                selection,
                args
            )
        }
    }
}
