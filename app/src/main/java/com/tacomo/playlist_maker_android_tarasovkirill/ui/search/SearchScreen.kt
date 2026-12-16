package com.tacomo.playlist_maker_android_tarasovkirill.ui.search

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tacomo.playlist_maker_android_tarasovkirill.R
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.PlaylistTopBar
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.ScreenScaffold
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.TrackListItem

@Composable
fun SearchScreen(
    onBackClick: () -> Unit,
    viewModel: SearchViewModel,
    modifier: Modifier = Modifier,
) {
    val screenState by viewModel.searchScreenState.collectAsStateWithLifecycle()
    var query by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    ScreenScaffold(modifier = modifier) {
        PlaylistTopBar(title = stringResource(R.string.search), onBackClick = onBackClick)
        SearchField(
            query = query,
            onQueryChange = { query = it },
            onSearchClick = {
                focusManager.clearFocus()
                viewModel.search(query)
            },
            onClearClick = {
                query = ""
                focusManager.clearFocus()
                viewModel.clearSearch()
            },
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            when (val state = screenState) {
                SearchState.Initial -> Unit
                SearchState.Searching -> CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.primary,
                )
                is SearchState.Success -> {
                    if (state.tracks.isEmpty()) {
                        CenterMessage(
                            illustrationRes = R.drawable.ic_no_results,
                            title = stringResource(R.string.nothing_found),
                        )
                    } else {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(items = state.tracks, key = { it.id }) { track ->
                                TrackListItem(track = track, onClick = {})
                            }
                        }
                    }
                }
                is SearchState.Fail -> CenterMessage(
                    illustrationRes = R.drawable.ic_connection_error,
                    title = stringResource(R.string.connection_error_title),
                    subtitle = stringResource(R.string.connection_error_message),
                )
            }
        }
    }
}

@Composable
private fun CenterMessage(
    @DrawableRes illustrationRes: Int,
    title: String,
    subtitle: String? = null,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(illustrationRes),
            contentDescription = null,
            modifier = Modifier.size(140.dp),
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
        )
        if (subtitle != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
            )
        }
    }
}
