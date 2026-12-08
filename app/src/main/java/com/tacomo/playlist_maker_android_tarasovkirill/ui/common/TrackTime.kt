package com.tacomo.playlist_maker_android_tarasovkirill.ui.common

import java.util.Locale

fun formatTrackTime(trackTimeMillis: Long): String {
    val totalSeconds = trackTimeMillis.coerceAtLeast(0L) / 1000L
    val minutes = totalSeconds / 60L
    val seconds = totalSeconds % 60L
    return String.format(Locale.ROOT, "%02d:%02d", minutes, seconds)
}
