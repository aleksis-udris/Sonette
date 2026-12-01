package com.arcrevisor.sonette.data

import androidx.annotation.DrawableRes
import kotlin.time.Duration.Companion.milliseconds

data class SongItem(
    val id: String,
    val imageUri: String?,
    val title: String,
    val subtitle: String,
    val streamUrl: String?
)

data class ArtistItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
)

data class ReleaseItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
    val subtitle: String,
)

fun Long.toMinutesAndSeconds(padMinutes: Boolean = false): String {
    val safeMillis = coerceAtLeast(0L)
    val duration = safeMillis.milliseconds
    val totalSeconds = duration.inWholeSeconds
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60

    val minutePart = if (padMinutes) {
        minutes.toString().padStart(2, '0')
    } else {
        minutes.toString()
    }
    val secondPart = seconds.toString().padStart(2, '0')

    return "$minutePart:$secondPart"
}