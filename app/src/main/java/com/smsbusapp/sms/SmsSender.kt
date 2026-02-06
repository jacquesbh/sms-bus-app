package com.smsbusapp.sms

import android.content.Context
import android.telephony.SmsManager

class SmsSender(private val context: Context) {
    fun sendTickets(shortCode: String, message: String, quantity: Int) {
        val smsManager = context.getSystemService(SmsManager::class.java)
            ?: SmsManager.getDefault()
        repeat(quantity) {
            smsManager.sendTextMessage(shortCode, null, message, null, null)
        }
    }
}
