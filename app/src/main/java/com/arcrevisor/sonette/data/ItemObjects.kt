package com.arcrevisor.sonette.data

import androidx.annotation.DrawableRes
import androidx.core.net.toUri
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
    val subtitleArtists: List<SubtitleArtist>,
    val streamUrl: String?,
    val trackNumber: Int?,
    val durationMs: Long?,
    val explicit: Boolean?
)

data class ArtistItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
)

data class SubtitleArtist(
    val id: String,
    val name: String
)

data class AlbumItem(
    val id: String,
    val imageUri: String?,
    val title: String,
    val subtitleArtists: List<SubtitleArtist>,
    val type: String,
    val totalTracks: Int
)

data class AlbumItemDetailed(
    val id: String,
    val imageUri: String?,
    val title: String,
    val subtitleArtists: List<SubtitleArtist>,
    val type: String,
    val totalTracks: Int,
    val releaseDate: String,
    val durationMs: Long?,
    val tracks: List<SongItem>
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

fun buildImageUrl(
    endpointPath: String,
    bucket: String?,
    storageKey: String?
): String? {
    if (bucket.isNullOrBlank() || storageKey.isNullOrBlank()) return null

    val normalizedKey = storageKey.replace("\\", "/")

    return "https://wetunemusic.dpdns.org/".toUri()
        .buildUpon()
        .appendEncodedPath(endpointPath.trimStart('/'))
        .appendQueryParameter("bucket", bucket)
        .appendQueryParameter("key", normalizedKey)
        .build()
        .toString()
}

fun buildStreamUrl(
    endpointPath: String
): String {
    return "https://wetunemusic.dpdns.org/".toUri()
        .buildUpon()
        .appendEncodedPath(endpointPath.trimStart('/'))
        .build()
        .toString()
}