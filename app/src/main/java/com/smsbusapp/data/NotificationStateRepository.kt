package com.smsbusapp.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.first

class NotificationStateRepository(
    private val dataStore: DataStore<Preferences>
) {
    private val indexKey = intPreferencesKey("ticket_notification_index")

    suspend fun getIndex(): Int {
        return dataStore.data.first()[indexKey] ?: 0
    }

    suspend fun setIndex(index: Int) {
        dataStore.edit { prefs ->
            prefs[indexKey] = index
        }
    }
}
