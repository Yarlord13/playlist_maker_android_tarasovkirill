package com.tacomo.playlist_maker_android_tarasovkirill

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import com.tacomo.playlist_maker_android_tarasovkirill.ui.main.MainScreen
import com.tacomo.playlist_maker_android_tarasovkirill.ui.theme.PlaylistTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistTheme {
                MainScreen(
                    onSearchClick = { showButtonToast(R.string.search) },
                    onPlaylistsClick = { showButtonToast(R.string.playlists) },
                    onFavoritesClick = { showButtonToast(R.string.favorites) },
                    onSettingsClick = { showButtonToast(R.string.settings) },
                )
            }
        }
    }

    private fun showButtonToast(@StringRes titleRes: Int) {
        Toast.makeText(
            this,
            getString(R.string.toast_button_pressed, getString(titleRes)),
            Toast.LENGTH_SHORT,
        ).show()
    }
}
