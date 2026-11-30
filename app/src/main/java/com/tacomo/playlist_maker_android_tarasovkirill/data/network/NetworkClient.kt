package com.tacomo.playlist_maker_android_tarasovkirill.data.network

import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.Response

interface NetworkClient {
    suspend fun doRequest(dto: Any): Response
}
