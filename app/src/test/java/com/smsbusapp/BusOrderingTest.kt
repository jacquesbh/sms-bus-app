package com.smsbusapp

import com.smsbusapp.domain.BusDestination
import com.smsbusapp.domain.BusLine
import com.smsbusapp.domain.BusOrdering
import org.junit.Assert.assertEquals
import org.junit.Test

class BusOrderingTest {
    @Test
    fun favoritesComeFirst() {
        val lines = listOf(
            BusLine("12", "#000000", listOf(sampleDestination())),
            BusLine("68", "#000000", listOf(sampleDestination())),
            BusLine("126", "#000000", listOf(sampleDestination()))
        )
        val ordered = BusOrdering.orderLines(lines, setOf("68"))

        assertEquals("68", ordered.first().number)
        assertEquals(listOf("68", "12", "126"), ordered.map { it.number })
    }

    private fun sampleDestination() = BusDestination("A", "Vers A")
}
