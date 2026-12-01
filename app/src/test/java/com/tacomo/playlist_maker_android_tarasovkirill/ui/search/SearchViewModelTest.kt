package com.tacomo.playlist_maker_android_tarasovkirill.ui.search

import com.tacomo.playlist_maker_android_tarasovkirill.domain.api.TracksRepository
import com.tacomo.playlist_maker_android_tarasovkirill.domain.model.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private val track = Track(1L, "Yesterday", "The Beatles", 175000L, null)

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_isInitial() {
        val viewModel = SearchViewModel(FakeTracksRepository(), testDispatcher)

        assertEquals(SearchState.Initial, viewModel.searchScreenState.value)
    }

    @Test
    fun search_setsSearching_andThenSuccess() = runTest(testDispatcher) {
        val repository = FakeTracksRepository(
            delayMillis = 1_000L,
            result = { listOf(track) },
        )
        val viewModel = SearchViewModel(repository, testDispatcher)

        viewModel.search("  beatles  ")
        runCurrent()

        assertEquals(SearchState.Searching, viewModel.searchScreenState.value)

        advanceUntilIdle()

        assertEquals(SearchState.Success(listOf(track)), viewModel.searchScreenState.value)
        assertEquals("beatles", repository.lastExpression)
    }

    @Test
    fun search_returnsSuccessWithEmptyList_whenRepositoryFindsNothing() = runTest(testDispatcher) {
        val repository = FakeTracksRepository(result = { emptyList() })
        val viewModel = SearchViewModel(repository, testDispatcher)

        viewModel.search("qwerty")
        advanceUntilIdle()

        assertEquals(SearchState.Success(emptyList()), viewModel.searchScreenState.value)
    }

    @Test
    fun search_setsFail_whenRepositoryThrows() = runTest(testDispatcher) {
        val repository = FakeTracksRepository(result = { throw IOException("Network error") })
        val viewModel = SearchViewModel(repository, testDispatcher)

        viewModel.search("beatles")
        advanceUntilIdle()

        val state = viewModel.searchScreenState.value
        assertTrue(state is SearchState.Fail)
        assertEquals("Network error", (state as SearchState.Fail).error)
    }

    @Test
    fun search_withBlankQuery_doesNotCallRepository() = runTest(testDispatcher) {
        val repository = FakeTracksRepository()
        val viewModel = SearchViewModel(repository, testDispatcher)

        viewModel.search("   ")
        runCurrent()

        assertEquals(SearchState.Initial, viewModel.searchScreenState.value)
        assertEquals(0, repository.callCount)
    }

    @Test
    fun clearSearch_cancelsRunningSearch_andResetsToInitial() = runTest(testDispatcher) {
        val repository = FakeTracksRepository(
            delayMillis = 5_000L,
            result = { listOf(track) },
        )
        val viewModel = SearchViewModel(repository, testDispatcher)
        viewModel.search("beatles")
        runCurrent()
        assertEquals(SearchState.Searching, viewModel.searchScreenState.value)

        viewModel.clearSearch()
        advanceUntilIdle()

        assertEquals(SearchState.Initial, viewModel.searchScreenState.value)
    }

    @Test
    fun repeatedSearch_returnsResultOfLastQuery() = runTest(testDispatcher) {
        val repository = FakeTracksRepository(
            delayMillis = 1_000L,
            result = { expression -> listOf(track.copy(trackName = expression)) },
        )
        val viewModel = SearchViewModel(repository, testDispatcher)

        viewModel.search("first")
        runCurrent()
        viewModel.search("second")
        advanceUntilIdle()

        assertEquals(
            SearchState.Success(listOf(track.copy(trackName = "second"))),
            viewModel.searchScreenState.value,
        )
    }

    private class FakeTracksRepository(
        private val delayMillis: Long = 0L,
        private val result: (String) -> List<Track> = { emptyList() },
    ) : TracksRepository {
        var lastExpression: String? = null
            private set
        var callCount: Int = 0
            private set

        override suspend fun searchTracks(expression: String): List<Track> {
            lastExpression = expression
            callCount++
            if (delayMillis > 0L) delay(delayMillis)
            return result(expression)
        }
    }
}
