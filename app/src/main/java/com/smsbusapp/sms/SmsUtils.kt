package com.smsbusapp.sms

object SmsUtils {
    fun isFromShortCode(sender: String?, shortCode: String): Boolean {
        if (sender.isNullOrBlank()) return false
        val senderDigits = sender.filter { it.isDigit() }
        val shortDigits = shortCode.filter { it.isDigit() }
        return senderDigits == shortDigits || senderDigits.endsWith(shortDigits)
    }
}
