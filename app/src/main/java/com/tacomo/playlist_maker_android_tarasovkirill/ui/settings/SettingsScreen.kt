package com.tacomo.playlist_maker_android_tarasovkirill.ui.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.tacomo.playlist_maker_android_tarasovkirill.R
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.PlaylistTopBar
import com.tacomo.playlist_maker_android_tarasovkirill.ui.common.ScreenScaffold

@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ScreenScaffold(modifier = modifier) {
        PlaylistTopBar(title = stringResource(R.string.settings), onBackClick = onBackClick)
        SettingsActionItem(
            title = stringResource(R.string.share_app),
            iconRes = R.drawable.ic_share,
            onClick = {},
        )
        SettingsActionItem(
            title = stringResource(R.string.write_to_developers),
            iconRes = R.drawable.ic_support,
            onClick = {},
        )
        SettingsActionItem(
            title = stringResource(R.string.user_agreement),
            iconRes = R.drawable.ic_chevron_right,
            onClick = {},
        )
    }
}
