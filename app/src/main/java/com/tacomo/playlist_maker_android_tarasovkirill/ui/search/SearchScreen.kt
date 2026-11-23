package com.tacomo.playlist_maker_android_tarasovkirill.ui.search

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.tacomo.playlist_maker_android_tarasovkirill.R
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.PlaylistTopBar
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.ScreenScaffold

@Composable
fun SearchScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var query by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    ScreenScaffold(modifier = modifier) {
        PlaylistTopBar(title = stringResource(R.string.search), onBackClick = onBackClick)
        SearchField(
            query = query,
            onQueryChange = { query = it },
            onSearchClick = {
                focusManager.clearFocus()
            },
            onClearClick = {
                query = ""
                focusManager.clearFocus()
            },
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
        )
    }
}
