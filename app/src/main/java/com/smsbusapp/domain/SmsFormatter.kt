package com.smsbusapp.domain

object SmsFormatter {
    fun formatBusTicket(lineNumber: String): String {
        return "${SmsConfig.keyword} $lineNumber".lowercase()
    }
}
