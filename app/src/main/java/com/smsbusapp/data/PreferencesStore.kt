package com.smsbusapp.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

val Context.smsBusDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "sms_bus_store"
)
