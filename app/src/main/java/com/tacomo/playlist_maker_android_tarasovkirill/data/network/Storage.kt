package com.tacomo.playlist_maker_android_tarasovkirill.data.network

import com.tacomo.playlist_maker_android_tarasovkirill.data.dto.TrackDto

/**
 * Локальный эмулятор сервера: вместо настоящего сетевого запроса отдаёт треки из списка.
 */
class Storage {

    private val tracks = listOf(
        TrackDto(1L, "Yesterday (Remastered 2009)", "The Beatles", 175000L, null),
        TrackDto(2L, "Here Comes The Sun (Remastered 2009)", "The Beatles", 241000L, null),
        TrackDto(3L, "No Reply", "The Beatles", 312000L, null),
        TrackDto(4L, "Let It Be", "The Beatles", 361000L, null),
        TrackDto(5L, "Girl", "The Beatles", 251000L, null),
        TrackDto(6L, "Michelle", "The Beatles", 181000L, null),
        TrackDto(7L, "Eleanor Rigby", "The Beatles", 372000L, null),
        TrackDto(8L, "Come Together", "The Beatles", 249000L, null),
        TrackDto(9L, "Smells Like Teen Spirit", "Nirvana", 301000L, null),
        TrackDto(10L, "Billie Jean", "Michael Jackson", 275000L, null),
        TrackDto(11L, "Stayin' Alive", "Bee Gees", 250000L, null),
        TrackDto(12L, "Whole Lotta Love", "Led Zeppelin", 333000L, null),
        TrackDto(13L, "Sweet Child O'Mine", "Guns N' Roses", 303000L, null),
        TrackDto(14L, "Bohemian Rhapsody", "Queen", 355000L, null),
        TrackDto(15L, "Dancing Queen", "ABBA", 231000L, null),
        TrackDto(16L, "Mamma Mia", "ABBA", 212000L, null),
        TrackDto(17L, "Get Lucky", "Daft Punk", 248000L, null),
        TrackDto(18L, "Instant Crush", "Daft Punk", 337000L, null),
        TrackDto(19L, "Hotel California", "Eagles", 391000L, null),
        TrackDto(20L, "Imagine", "John Lennon", 183000L, null),
        TrackDto(21L, "Shape of You", "Ed Sheeran", 233000L, null),
        TrackDto(22L, "Blinding Lights", "The Weeknd", 200000L, null),
        TrackDto(23L, "Rolling in the Deep", "Adele", 228000L, null),
        TrackDto(24L, "Bad Guy", "Billie Eilish", 194000L, null),
        TrackDto(25L, "Yesterday Once More", "Carpenters", 236000L, null),
        TrackDto(26L, "Nothing Else Matters", "Metallica", 388000L, null),
    )

    fun search(expression: String): List<TrackDto> {
        val query = expression.trim()
        if (query.isEmpty()) return emptyList()
        return tracks.filter { track ->
            track.trackName.orEmpty().contains(query, ignoreCase = true) ||
                track.artistName.orEmpty().contains(query, ignoreCase = true)
        }
    }
}
