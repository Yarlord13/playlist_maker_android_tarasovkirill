package com.tacomo.playlist_maker_android_tarasovkirill.ui.search

import com.tacomo.playlist_maker_android_tarasovkirill.domain.model.Track

sealed class SearchState {
    data object Initial : SearchState()
    data object Searching : SearchState()
    data class Success(val tracks: List<Track>) : SearchState()
    data class Fail(val error: String) : SearchState()
}
