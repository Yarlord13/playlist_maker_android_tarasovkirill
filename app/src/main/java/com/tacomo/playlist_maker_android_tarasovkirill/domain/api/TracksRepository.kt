package com.tacomo.playlist_maker_android_tarasovkirill.domain.api

import com.tacomo.playlist_maker_android_tarasovkirill.domain.model.Track

interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
}
