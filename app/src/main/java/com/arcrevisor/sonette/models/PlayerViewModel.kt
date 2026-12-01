package com.arcrevisor.sonette.models

import androidx.lifecycle.ViewModel
import com.arcrevisor.sonette.data.SongItem
import com.arcrevisor.sonette.playback.PlaybackController
import com.arcrevisor.sonette.repositories.MusicRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject


@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val musicRepo: MusicRepo,
    private val playbackController: PlaybackController
) : ViewModel() {

    val isPlaying: StateFlow<Boolean> = playbackController.isPlaying
    val currentSong: StateFlow<SongItem?> = playbackController.currentSong

    fun togglePlayback() {
        playbackController.togglePlayback()
    }
}