package com.arcrevisor.sonette.models

import android.util.Log
import androidx.lifecycle.ViewModel
import com.arcrevisor.sonette.data.AlbumItemDetailed
import com.arcrevisor.sonette.data.UiState
import com.arcrevisor.sonette.playback.PlaybackController
import com.arcrevisor.sonette.repositories.MusicRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class ArtistViewModel @Inject constructor(
    private val musicRepo: MusicRepo,
    private val playbackController: PlaybackController
) : ViewModel() {

    private val _detailedAlbumState = MutableStateFlow<UiState<AlbumItemDetailed>>(UiState.Loading)
    val detailedAlbumState: StateFlow<UiState<AlbumItemDetailed>> = _detailedAlbumState.asStateFlow()

    init {
        Log.d("SonetteDebug", "ArtistViewModel initialized")
    }
}