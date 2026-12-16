package com.tacomo.playlist_maker_android_tarasovkirill.data.network

import kotlinx.coroutines.delay
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.Response
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TracksSearchRequest
import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TracksSearchResponse

/**
 * Пока имитирует обращение к серверу: отвечает из [Storage] с небольшой задержкой,
 * чтобы экран успевал показать состояние загрузки.
 */
class RetrofitNetworkClient(
    private val storage: Storage,
    private val requestDelayMillis: Long = REQUEST_DELAY_MILLIS,
) : NetworkClient {
    override suspend fun doRequest(dto: Any): Response {
        delay(requestDelayMillis)
        return when (dto) {
            is TracksSearchRequest -> TracksSearchResponse(storage.search(dto.expression)).apply {
                resultCode = SUCCESS_CODE
            }
            else -> Response().apply { resultCode = BAD_REQUEST_CODE }
        }
    }

    companion object {
        const val SUCCESS_CODE = 200
        const val BAD_REQUEST_CODE = 400
        private const val REQUEST_DELAY_MILLIS = 1000L
    }
}
