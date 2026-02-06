package com.smsbusapp

import com.smsbusapp.data.FavoritesRepository
import java.io.File
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class FavoritesRepositoryTest {
    @get:Rule
    val tempFolder = TemporaryFolder()

    @Test
    fun toggleFavoriteAddsAndRemoves() = runTest {
        val file = File(tempFolder.newFolder(), "favorites.preferences_pb")
        val dataStore = createTestDataStore(backgroundScope, file)
        val repository = FavoritesRepository(dataStore)

        repository.toggleFavorite("126")
        assertEquals(setOf("126"), repository.favorites.first())

        repository.toggleFavorite("126")
        assertEquals(emptySet<String>(), repository.favorites.first())
    }
}
