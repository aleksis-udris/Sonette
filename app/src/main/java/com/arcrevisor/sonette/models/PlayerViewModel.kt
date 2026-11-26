package com.arcrevisor.sonette.models

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.arcrevisor.sonette.R
import com.arcrevisor.sonette.data.SongMetadataRepo
import com.arcrevisor.sonette.services.MusicService
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val songMetadataRepo: SongMetadataRepo
) : ViewModel() {

    private var mediaController: MediaController? = null
    private var pendingMediaItem: MediaItem? = null

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    val currentTrackTitle: StateFlow<String?> = songMetadataRepo.lastPlayedTitle
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val currentTrackArtists: StateFlow<String?> = songMetadataRepo.lastPlayedArtists
        .map { artists ->
            if (artists.isEmpty()) null else artists.joinToString(", ")
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val currentTrackCover: StateFlow<Int?> = songMetadataRepo.lastPlayedCover
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = R.drawable.no_cover_dark
        )

    init {
        val serviceIntent = Intent(context, MusicService::class.java)
        ContextCompat.startForegroundService(context, serviceIntent)

        val sessionToken = SessionToken(context, ComponentName(context, MusicService::class.java))
        val controllerFuture = MediaController.Builder(context, sessionToken).buildAsync()

        controllerFuture.addListener({
            if (controllerFuture.isDone && !controllerFuture.isCancelled) {
                val controller = controllerFuture.get()
                mediaController = controller

                _isPlaying.value = controller.isPlaying

                pendingMediaItem?.let { item ->
                    controller.setMediaItem(item)
                    controller.prepare()
                    controller.play()
                    pendingMediaItem = null
                }

                controller.addListener(object : Player.Listener {
                    override fun onIsPlayingChanged(isPlaying: Boolean) {
                        _isPlaying.value = isPlaying
                    }
                })
            }
        }, ContextCompat.getMainExecutor(context))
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

        saveSongData(
            artists = artists ?: listOf("Unknown"),
            title = displayTitle,
            coverId = coverId ?: R.drawable.no_cover_dark
        )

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

    fun saveSongData(
        artists: List<String> = listOf("Unknown"),
        title: String = "Unknown",
        coverId: Int = R.drawable.no_cover_dark
    ) {
        Log.println(Log.INFO, "PlayerViewModel", "$artists $title $coverId")
        viewModelScope.launch {
            songMetadataRepo.saveLastPlayedSong(
                artists,
                title,
                coverId,
                mediaController?.currentPosition ?: 0
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        mediaController?.release()
        mediaController = null
    }
}