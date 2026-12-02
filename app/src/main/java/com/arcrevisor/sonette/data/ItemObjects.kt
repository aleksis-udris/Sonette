package com.arcrevisor.sonette.data

import androidx.annotation.DrawableRes
import kotlin.time.Duration.Companion.milliseconds

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

data class SongItem(
    val id: String,
    val imageUri: String?,
    val title: String,
    val subtitle: String,
    val streamUrl: String?,
    val trackNumber: Int?,
    val durationMs: Int?,
    val explicit: Boolean?
)

data class ArtistItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
)

data class ReleaseItem(
    val id: String,
    val imageUri: String?,
    val title: String,
    val subtitle: String,
    val type: String,
    val totalTracks: Int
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