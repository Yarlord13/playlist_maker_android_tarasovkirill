package com.tacomo.playlist_maker_android_tarasovkirill.ui.common

import org.junit.Assert.assertEquals
import org.junit.Test

class TrackTimeTest {
    @Test
    fun formatTrackTime_formatsMinutesAndSeconds() {
        assertEquals("02:55", formatTrackTime(175_000L))
        assertEquals("06:01", formatTrackTime(361_000L))
        assertEquals("06:12", formatTrackTime(372_000L))
    }

    @Test
    fun formatTrackTime_padsSingleDigitValues() {
        assertEquals("00:00", formatTrackTime(0L))
        assertEquals("00:59", formatTrackTime(59_000L))
        assertEquals("01:00", formatTrackTime(60_000L))
    }

    @Test
    fun formatTrackTime_supportsLongTracks() {
        assertEquals("59:59", formatTrackTime(3_599_000L))
        assertEquals("100:00", formatTrackTime(6_000_000L))
    }

    @Test
    fun formatTrackTime_treatsNegativeValueAsZero() {
        assertEquals("00:00", formatTrackTime(-1_000L))
    }
}
