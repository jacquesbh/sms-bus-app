package com.smsbusapp

import com.smsbusapp.data.TicketRepository
import com.smsbusapp.domain.TicketMessage
import java.io.File
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class TicketRepositoryTest {
    @get:Rule
    val tempFolder = TemporaryFolder()

    @Test
    fun addTicketPersists() = runTest {
        val file = File(tempFolder.newFolder(), "tickets.preferences_pb")
        val dataStore = createTestDataStore(backgroundScope, file)
        val repository = TicketRepository(dataStore)

        val ticket = TicketMessage(
            id = "id-1",
            sender = "35700",
            body = "Ticket valide",
            receivedAt = 123456L
        )
        repository.addTicket(ticket)

        val stored = repository.tickets.first()
        assertEquals(1, stored.size)
        assertEquals(ticket, stored.first())
    }
}
