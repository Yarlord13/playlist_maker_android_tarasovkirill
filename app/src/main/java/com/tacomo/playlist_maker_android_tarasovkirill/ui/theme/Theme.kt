package com.tacomo.playlist_maker_android_tarasovkirill.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = YpBlue,
    onPrimary = YpWhite,
    secondary = YpGray,
    onSecondary = YpWhite,
    background = YpWhite,
    onBackground = YpDark,
    surface = YpWhite,
    onSurface = YpDark,
    surfaceVariant = YpLightGray,
    onSurfaceVariant = YpDark,
)

@Composable
fun PlaylistTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = true
                isAppearanceLightNavigationBars = true
            }
        }
    }

    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = PlaylistTypography,
        content = content,
    )
}
