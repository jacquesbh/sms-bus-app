package com.smsbusapp

import com.smsbusapp.domain.SmsFormatter
import org.junit.Assert.assertEquals
import org.junit.Test

class SmsFormatterTest {
    @Test
    fun formatsBusTicketLowercase() {
        val result = SmsFormatter.formatBusTicket("126")
        assertEquals("bus 126", result)
    }
}
