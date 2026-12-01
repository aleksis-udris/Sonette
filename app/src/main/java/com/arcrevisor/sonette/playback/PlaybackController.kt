package com.arcrevisor.sonette.playback

import android.content.ComponentName
import android.content.Context
import androidx.core.net.toUri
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

            // 2. Sync initial state (in case music was already playing)
            _isPlaying.value = controller.isPlaying

            // 3. Listen for every future play/pause/buffering change
            controller.addListener(object : Player.Listener {
                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    _isPlaying.value = isPlaying
                }
            })
        }, MoreExecutors.directExecutor())
    }

    fun playSong(song: SongItem) {
        if (song.streamUrl != null) {
            _currentSong.value = song

            val mediaItem = androidx.media3.common.MediaItem.Builder()
                .setMediaId(song.id)
                .setUri(song.streamUrl.toUri())
                .build()

            mediaController?.apply {
                setMediaItem(mediaItem)
                prepare()
                play()
            }
        }
        else {
            throw (IllegalArgumentException("Stream URL is null for song: ${song.title}")) as Throwable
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

    fun stopPlayback() {
        mediaController?.stop()
    }

    fun onCleared() {
        mediaController?.release()
        mediaController = null
    }
}