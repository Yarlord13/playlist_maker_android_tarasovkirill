package com.tacomo.playlist_maker_android_tarasovkirill.data.repository

import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.Response
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TrackDto
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TracksSearchRequest
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TracksSearchResponse
import com.tacomo.playlist_maker_android_tarasovkirill.data.network.NetworkClient
import com.tacomo.playlist_maker_android_tarasovkirill.domain.model.Track
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

class TracksRepositoryImplTest {
    @Test
    fun searchTracks_returnsMappedTracks() = runTest {
        val response = TracksSearchResponse(
            listOf(
                TrackDto(1L, "Yesterday", "The Beatles", 175000L, null),
                TrackDto(2L, "No Reply", "The Beatles", 312000L, "https://example.com/cover.jpg"),
            ),
        ).apply { resultCode = 200 }
        val networkClient = FakeNetworkClient(response)
        val repository = TracksRepositoryImpl(networkClient)

        val tracks = repository.searchTracks("beatles")

        assertEquals(TracksSearchRequest("beatles"), networkClient.lastRequest)
        assertEquals(2, tracks.size)
        assertEquals(Track(1L, "Yesterday", "The Beatles", 175000L, null), tracks[0])
        assertEquals("https://example.com/cover.jpg", tracks[1].artworkUrl100)
    }

    @Test
    fun searchTracks_throwsIOException_whenServerReturnsError() = runTest {
        val networkClient = FakeNetworkClient(Response().apply { resultCode = 500 })
        val repository = TracksRepositoryImpl(networkClient)

        val result = runCatching { repository.searchTracks("beatles") }

        assertTrue(result.exceptionOrNull() is IOException)
    }

    @Test
    fun searchTracks_throwsIOException_whenResponseHasUnexpectedType() = runTest {
        val networkClient = FakeNetworkClient(Response().apply { resultCode = 200 })
        val repository = TracksRepositoryImpl(networkClient)

        val result = runCatching { repository.searchTracks("beatles") }

        assertTrue(result.exceptionOrNull() is IOException)
    }

    @Test
    fun searchTracks_skipsTracksWithoutId_andFillsDefaults() = runTest {
        val response = TracksSearchResponse(
            listOf(
                TrackDto(null, "Без идентификатора", "Автор", 1000L, null),
                TrackDto(7L, null, null, null, null),
            ),
        ).apply { resultCode = 200 }
        val repository = TracksRepositoryImpl(FakeNetworkClient(response))

        val tracks = repository.searchTracks("beatles")

        assertEquals(1, tracks.size)
        assertEquals(7L, tracks[0].id)
        assertEquals("", tracks[0].trackName)
        assertEquals("", tracks[0].artistName)
        assertEquals(0L, tracks[0].trackTimeMillis)
        assertNull(tracks[0].artworkUrl100)
    }

    private class FakeNetworkClient(private val response: Response) : NetworkClient {
        var lastRequest: Any? = null
            private set

        override suspend fun doRequest(dto: Any): Response {
            lastRequest = dto
            return response
        }
    }
}
