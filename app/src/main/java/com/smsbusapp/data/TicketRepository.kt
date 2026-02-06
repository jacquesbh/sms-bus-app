package com.smsbusapp.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.smsbusapp.domain.TicketMessage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString

class TicketRepository(
    private val dataStore: DataStore<Preferences>
) {
    private val ticketsKey = stringPreferencesKey("tickets")
    private val json = Json { ignoreUnknownKeys = true }

    val tickets: Flow<List<TicketMessage>> = dataStore.data.map { prefs ->
        val payload = prefs[ticketsKey]
        if (payload.isNullOrBlank()) {
            emptyList()
        } else {
            runCatching { json.decodeFromString<List<TicketMessage>>(payload) }
                .getOrDefault(emptyList())
        }
    }

    suspend fun addTicket(ticket: TicketMessage) {
        dataStore.edit { prefs ->
            val payload = prefs[ticketsKey]
            val existing = if (payload.isNullOrBlank()) {
                emptyList()
            } else {
                runCatching { json.decodeFromString<List<TicketMessage>>(payload) }
                    .getOrDefault(emptyList())
            }
            val updated = listOf(ticket) + existing
            prefs[ticketsKey] = json.encodeToString(updated.take(50))
        }
    }

    suspend fun removeTicket(id: String) {
        dataStore.edit { prefs ->
            val payload = prefs[ticketsKey]
            val existing = if (payload.isNullOrBlank()) {
                emptyList()
            } else {
                runCatching { json.decodeFromString<List<TicketMessage>>(payload) }
                    .getOrDefault(emptyList())
            }
            val updated = existing.filterNot { it.id == id }
            prefs[ticketsKey] = json.encodeToString(updated)
        }
    }
}
