package com.tacomo.playlist_maker_android_tarasovkirill.data.network

import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.Response
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TracksSearchRequest
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TracksSearchResponse
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RetrofitNetworkClientTest {
    private val networkClient = RetrofitNetworkClient(Storage())

    @Test
    fun doRequest_returnsFoundTracks_forSearchRequest() = runTest {
        val response = networkClient.doRequest(TracksSearchRequest("nirvana"))

        assertTrue(response is TracksSearchResponse)
        assertEquals(200, response.resultCode)
        val tracks = (response as TracksSearchResponse).results
        assertEquals(listOf("Smells Like Teen Spirit"), tracks.map { it.trackName })
    }

    @Test
    fun doRequest_returnsBadRequest_forUnknownRequest() = runTest {
        val response = networkClient.doRequest("unknown")

        assertEquals(400, response.resultCode)
        assertTrue(response !is TracksSearchResponse)
    }
}
