package com.tacomo.playlist_maker_android_tarasovkirill.domain.model

data class Track(
    val id: Long,
    val trackName: String,
    val artistName: String,
    val trackTimeMillis: Long,
    val artworkUrl100: String?,
)
