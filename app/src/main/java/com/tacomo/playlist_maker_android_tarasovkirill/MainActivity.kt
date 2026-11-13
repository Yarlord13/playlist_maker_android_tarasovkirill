package com.tacomo.playlist_maker_android_tarasovkirill

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tacomo.playlist_maker_android_tarasovkirill.ui.main.MainScreen
import com.tacomo.playlist_maker_android_tarasovkirill.ui.search.SearchActivity
import com.tacomo.playlist_maker_android_tarasovkirill.ui.settings.SettingsActivity
import com.tacomo.playlist_maker_android_tarasovkirill.ui.theme.PlaylistTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistTheme {
                MainScreen(
                    onSearchClick = { startActivity(Intent(this, SearchActivity::class.java)) },
                    onPlaylistsClick = {},
                    onFavoritesClick = {},
                    onSettingsClick = { startActivity(Intent(this, SettingsActivity::class.java)) },
                )
            }
        }
    }
}
