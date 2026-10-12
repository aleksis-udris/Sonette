package com.arcrevisor.sonette.models

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(
    val exoPlayer: ExoPlayer
) : ViewModel() {

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying = _isPlaying.asStateFlow()

    private val _currentTrackTitle = MutableStateFlow<String?>(null)
    val currentTrackTitle = _currentTrackTitle.asStateFlow()

    fun playAudio(uri: Uri) {
        val mediaItem = MediaItem.fromUri(uri)

        exoPlayer.setMediaItem(mediaItem)
        exoPlayer.prepare()
        exoPlayer.play()
    }

    fun togglePlayback() {
        if (exoPlayer.isPlaying) exoPlayer.pause() else exoPlayer.play()
    }

    init {
        exoPlayer.prepare()

        exoPlayer.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                _isPlaying.value = isPlaying
            }

            override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
                if (mediaItem != null) {
                    // Try metadata first -> then try standard URI path -> then use a fallback string
                    val detectedTitle = mediaItem.mediaMetadata.title?.toString()
                        ?: mediaItem.localConfiguration?.uri?.lastPathSegment
                        ?: "Local Asset Track"

                    _currentTrackTitle.value = detectedTitle
                } else {
                    _currentTrackTitle.value = null
                }
            }
        })
    }

    override fun onCleared() {
        exoPlayer.release()
    }
}