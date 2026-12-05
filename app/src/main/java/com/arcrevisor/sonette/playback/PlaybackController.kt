package com.arcrevisor.sonette.playback

import android.content.ComponentName
import android.content.Context
import android.util.Log
import androidx.core.net.toUri
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.arcrevisor.sonette.data.SongItem
import com.arcrevisor.sonette.services.MusicService
import com.google.common.util.concurrent.MoreExecutors
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Singleton
class PlaybackController @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    private var mediaController: MediaController? = null

    private val _currentSong = MutableStateFlow<SongItem?>(null)
    val currentSong: StateFlow<SongItem?> = _currentSong.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _currentMediaId = MutableStateFlow<String?>(null)
    val currentMediaId: StateFlow<String?> = _currentMediaId.asStateFlow()

    init {
        val sessionToken = SessionToken(
            context,
            ComponentName(context, MusicService::class.java)
        )

        val controllerFuture = MediaController.Builder(context, sessionToken).buildAsync()
        controllerFuture.addListener({
            val controller = controllerFuture.get()
            mediaController = controller

            _isPlaying.value = controller.isPlaying

            controller.addListener(object : Player.Listener {
                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    _isPlaying.value = isPlaying
                }
            })
        }, MoreExecutors.directExecutor())
    }

    fun playSong(song: SongItem) {
        val controller = mediaController
        val url = song.streamUrl

        if (controller == null || song.streamUrl == null) {
            Log.w("Sonette", "Cannot play ${song.title}: controller=$controller url=$url")
            return
        }

        _currentSong.value = song

        val mediaItem = MediaItem.Builder()
            .setMediaId(song.id)
            .setUri(url.toUri())
            .setMediaMetadata(
                MediaMetadata.Builder()
                    .setTitle(song.title)
                    .setArtist(song.subtitleArtists.joinToString(", ") { it.name })
                    .setDurationMs(song.durationMs)
                    .build()
            )
            .build()

        controller.apply {
            setMediaItem(mediaItem)
            prepare()
            play()
        }

    }

    fun togglePlayback() {
        mediaController?.let { controller ->
            if (controller.isPlaying) {
                controller.pause()
            } else {
                controller.play()
            }
        }
    }

    fun seekToFraction(fraction: Float) {
        val controller = mediaController ?: return
        val duration = controller.duration
        if (duration == C.TIME_UNSET || duration <= 0) return
        controller.seekTo((duration * fraction.coerceIn(0f, 1f)).toLong())
    }

    fun stopPlayback() {
        mediaController?.stop()
    }

    fun onCleared() {
        mediaController?.release()
        mediaController = null
    }

    val currentProgress: Float
        get() {
            val controller = mediaController ?: return 0f
            val duration = controller.duration
            if (duration == C.TIME_UNSET || duration <= 0) return 0f
            return (controller.currentPosition.toFloat() / duration).coerceIn(0f, 1f)
        }
}