package com.arcrevisor.sonette.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arcrevisor.sonette.data.SongItem
import com.arcrevisor.sonette.playback.PlaybackController
import com.arcrevisor.sonette.repositories.MusicRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject


@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val musicRepo: MusicRepo,
    private val playbackController: PlaybackController
) : ViewModel() {

    val isPlaying: StateFlow<Boolean> = playbackController.isPlaying
    val currentSong: StateFlow<SongItem?> = playbackController.currentSong

    val progress: StateFlow<Float> = flow {
        while (true) {
            emit(playbackController.currentProgress)
            delay(200)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0f)

    fun togglePlayback() {
        playbackController.togglePlayback()
    }

    fun seekTo(fraction: Float) = playbackController.seekToFraction(fraction)

}