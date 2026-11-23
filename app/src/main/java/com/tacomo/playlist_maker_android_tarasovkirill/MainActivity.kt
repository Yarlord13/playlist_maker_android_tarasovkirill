package com.tacomo.playlist_maker_android_tarasovkirill

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.tacomo.playlist_maker_android_tarasovkirill.ui.navigation.PlaylistHost
import com.tacomo.playlist_maker_android_tarasovkirill.ui.theme.PlaylistTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistTheme {
                PlaylistHost(navController = rememberNavController())
            }
        }
    }
}
