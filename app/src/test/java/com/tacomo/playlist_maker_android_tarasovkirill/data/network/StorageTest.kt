package com.tacomo.playlist_maker_android_tarasovkirill.data.network

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class StorageTest {
    private val storage = Storage()

    @Test
    fun search_ignoresCase() {
        val result = storage.search("tHe bEaTlEs")

        assertEquals(8, result.size)
        assertTrue(result.all { it.artistName == "The Beatles" })
    }

    @Test
    fun search_findsByTrackTitle() {
        val result = storage.search("rigby")

        assertTrue(result.any { it.trackName == "Eleanor Rigby" })
    }

    @Test
    fun search_findsByArtist() {
        val result = storage.search("nirvana")

        assertEquals(listOf("Smells Like Teen Spirit"), result.map { it.trackName })
    }

    @Test
    fun search_returnsEmptyList_whenNothingFound() {
        assertTrue(storage.search("qwerty").isEmpty())
    }

    @Test
    fun search_returnsEmptyList_forBlankQuery() {
        assertTrue(storage.search("   ").isEmpty())
    }
}
