package com.tacomo.playlist_maker_android_tarasovkirill.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tacomo.playlist_maker_android_tarasovkirill.domain.api.TracksRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel(
    private val tracksRepository: TracksRepository,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
) : ViewModel() {
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState: StateFlow<SearchState> = _searchScreenState.asStateFlow()

    private var searchJob: Job? = null

    fun search(query: String) {
        val expression = query.trim()
        if (expression.isEmpty()) {
            clearSearch()
            return
        }
        searchJob?.cancel()
        searchJob = viewModelScope.launch(ioDispatcher) {
            _searchScreenState.value = SearchState.Searching
            try {
                val tracks = tracksRepository.searchTracks(expression)
                _searchScreenState.value = SearchState.Success(tracks)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _searchScreenState.value = SearchState.Fail(e.message.orEmpty())
            }
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        searchJob = null
        _searchScreenState.value = SearchState.Initial
    }
}
