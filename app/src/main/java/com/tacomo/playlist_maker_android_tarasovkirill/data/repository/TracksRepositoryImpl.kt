package com.tacomo.playlist_maker_android_tarasovkirill.data.repository

import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TrackDto
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TracksSearchRequest
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TracksSearchResponse
import com.tacomo.playlist_maker_android_tarasovkirill.data.network.NetworkClient
import com.tacomo.playlist_maker_android_tarasovkirill.domain.api.TracksRepository
import com.tacomo.playlist_maker_android_tarasovkirill.domain.model.Track
import java.io.IOException

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
) : TracksRepository {
    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode != SUCCESS_CODE || response !is TracksSearchResponse) {
            throw IOException("Search request failed with code ${response.resultCode}")
        }
        return response.results.mapNotNull { it.toDomain() }
    }

    private fun TrackDto.toDomain(): Track? {
        val id = trackId ?: return null
        return Track(
            id = id,
            trackName = trackName.orEmpty(),
            artistName = artistName.orEmpty(),
            trackTimeMillis = trackTimeMillis ?: 0L,
            artworkUrl100 = artworkUrl100,
        )
    }

    private companion object {
        const val SUCCESS_CODE = 200
    }
}
