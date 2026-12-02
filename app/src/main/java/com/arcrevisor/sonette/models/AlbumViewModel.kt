package com.arcrevisor.sonette.models

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.arcrevisor.sonette.data.AlbumItemDetailed
import com.arcrevisor.sonette.data.SongItem
import com.arcrevisor.sonette.data.SubtitleArtist
import com.arcrevisor.sonette.data.UiState
import com.arcrevisor.sonette.data.buildImageUrl
import com.arcrevisor.sonette.data.buildStreamUrl
import com.arcrevisor.sonette.playback.PlaybackController
import com.arcrevisor.sonette.repositories.MusicRepo
import com.arcrevisor.sonette.ui.navigation.AlbumRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AlbumViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val musicRepo: MusicRepo,
    private val playbackController: PlaybackController
) : ViewModel() {

    private val albumId: String = savedStateHandle.toRoute<AlbumRoute>().albumId

    private val _detailedAlbumState = MutableStateFlow<UiState<AlbumItemDetailed>>(UiState.Loading)
    val detailedAlbumState: StateFlow<UiState<AlbumItemDetailed>> = _detailedAlbumState.asStateFlow()

    init {
        Log.d("SonetteDebug", "AlbumViewModel initialized")
        loadAlbumDetail(albumId)
    }

    fun loadAlbumDetail(albumId: String) {
        _detailedAlbumState.value = UiState.Loading

        Log.d("SonetteDebug", "Loading album detail for albumId: $albumId")

        viewModelScope.launch {
            Log.d("SonetteDebug", "Coroutine launched for album detail")
            musicRepo.album(albumId).onSuccess {
                Log.d("SonetteDebug", "Album detail loaded successfully: ${it.albumId}")
                try {
                    val albumDetail = AlbumItemDetailed(
                        id = it.albumId,
                        imageUri = buildImageUrl(
                            "/album/cover/file",
                            it.imageBucket,
                            it.imageStorageKey
                        ),
                        title = it.title,
                        subtitleArtists = it.artists.map { artist ->
                            SubtitleArtist(
                                id = artist.artistId,
                                name = artist.name
                            )
                        },
                        type = it.type,
                        totalTracks = it.totalTracks,
                        releaseDate = it.releaseDate,
                        durationMs = it.durationMs,
                        tracks = it.albumSongs.values.toList().mapIndexed { index, song ->

                            if (index == 0) {
                                Log.d("SonetteDebug", "First song: ${song.title}, ID: ${song.songId}")
                            }

                            SongItem(
                                id = song.songId,
                                imageUri = buildImageUrl(
                                    "/album/cover/file",
                                    song.imageBucket,
                                    song.imageStorageKey
                                ),
                                title = song.title,
                                subtitleArtists = song.artists.map {
                                        artist ->
                                    SubtitleArtist(
                                        id = artist.artistId,
                                        name = artist.name
                                    )
                                },
                                streamUrl = buildStreamUrl(
                                    "/song/${song.songId}/stream/lossless"
                                ),
                                trackNumber = song.trackNumber,
                                durationMs = song.durationMs,
                                explicit = song.explicit,
                            )
                        }
                    )
                    _detailedAlbumState.value = UiState.Success(albumDetail)
                } catch (e: Exception) {
                    Log.e("SonetteDebug", "Error loading album detail: ${e.message}")
                    _detailedAlbumState.value = UiState.Error(e.toString())
                }
            }
        }
    }

    fun playSong(song: SongItem) {
        playbackController.playSong(song)
    }
}