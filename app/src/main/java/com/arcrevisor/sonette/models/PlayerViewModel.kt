package com.arcrevisor.sonette.models

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.arcrevisor.sonette.data.SongItem
import com.arcrevisor.sonette.data.SongSurfaceDTO
import com.arcrevisor.sonette.repositories.MusicRepo
import com.arcrevisor.sonette.services.MusicService
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}


@HiltViewModel
class PlayerViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val musicRepo: MusicRepo
) : ViewModel() {

    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var mediaController: MediaController? = null

    companion object {
        private const val BASE_URL = "https://wetunemusic.dpdns.org/"
    }

    private var pendingMediaItem: MediaItem? = null

    // Example 1: List of albums
    private val _songsState = MutableStateFlow<UiState<List<SongItem>>>(UiState.Loading)
    val songsState: StateFlow<UiState<List<SongItem>>> = _songsState.asStateFlow()

    fun loadSongs() {
        Log.d("SonetteDebug", "loadSongs() called")

        viewModelScope.launch {
            _songsState.value = UiState.Loading
            Log.d("SonetteDebug", "State set to UiState.Loading. Calling musicRepo.songs()...")

            musicRepo.songs()
                .onSuccess { songs ->
                    Log.d("SonetteDebug", "musicRepo.songs() succeeded. Raw count: ${songs.size}")

                    try {
                        val songItems = songs.mapIndexed { index, song ->
                            val coverUrl = buildCoverUrl(
                                BASE_URL,
                                "/album/cover/file",
                                song.imageBucket,
                                song.imageStorageKey
                            )

                            // Log the first item in detail to verify URL formatting & fields
                            if (index == 0) {
                                Log.d(
                                    "SonetteDebug",
                                    "Sample Song[0]: id=${song.songId}, title=${song.title}, coverUrl=$coverUrl"
                                )
                            }

                            SongItem(
                                id = song.songId,
                                imageUri = coverUrl,
                                title = song.title,
                                subtitle = song.artists.joinToString(", ") { it.name }
                                    .ifEmpty { "Unknown Artist" },
                                onClick = { null }
                            )
                        }

                        _songsState.value = UiState.Success(songItems)
                        Log.d("SonetteDebug", "State updated to UiState.Success with ${songItems.size} items")
                        Log.d("SonetteDebug", "1st item of array: ${songItems.get(0)}")
                    } catch (e: Exception) {
                        Log.e("SonetteDebug", "Crash while mapping songs to SongItem", e)
                        _songsState.value = UiState.Error(e.localizedMessage ?: "Mapping error")
                    }
                }
                .onFailure { exception ->
                    Log.e("SonetteDebug", "musicRepo.songs() failed", exception)
                    _songsState.value = UiState.Error(
                        exception.localizedMessage ?: "Failed to load albums"
                    )
                }
        }
    }

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    init {
        val sessionToken = SessionToken(
            context,
            ComponentName(context, MusicService::class.java)
        )

        controllerFuture = MediaController.Builder(context, sessionToken).buildAsync()
        controllerFuture?.addListener(
            {
                mediaController = controllerFuture?.get()
                // Player is now connected and ready to receive MediaItems
            },
            MoreExecutors.directExecutor()
        )

        loadSongs()
    }

    fun playAudio(
        uri: Uri,
        title: String? = null,
        artists: List<String>? = null,
        coverId: Int? = null
    ) {
        val serviceIntent = Intent(context, MusicService::class.java)
        ContextCompat.startForegroundService(context, serviceIntent)

        val displayTitle = title ?: uri.lastPathSegment ?: "Playing Track"

        val mediaItem = MediaItem.Builder()
            .setUri(uri)
            .setMediaMetadata(
                MediaMetadata.Builder()
                    .setTitle(displayTitle)
                    .build()
            )
            .build()

        val controller = mediaController
        if (controller != null) {
            controller.setMediaItem(mediaItem)
            controller.prepare()
            controller.play()
        } else {
            pendingMediaItem = mediaItem
        }
    }

    fun togglePlayback() {
        mediaController?.let { controller ->
            if (controller.isPlaying) controller.pause() else controller.play()
        }
    }

    override fun onCleared() {
        super.onCleared()
        controllerFuture?.let { MediaController.releaseFuture(it) }
    }

    private fun buildCoverUrl(
        baseUrl: String,
        endpointPath: String,
        bucket: String?,
        storageKey: String?
    ): String? {
        if (bucket.isNullOrBlank() || storageKey.isNullOrBlank()) return null

        val normalizedKey = storageKey.replace("\\", "/")

        return baseUrl.toUri()
            .buildUpon()
            .appendEncodedPath(endpointPath.trimStart('/'))
            .appendQueryParameter("bucket", bucket)
            .appendQueryParameter("key", normalizedKey)
            .build()
            .toString()
    }
}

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