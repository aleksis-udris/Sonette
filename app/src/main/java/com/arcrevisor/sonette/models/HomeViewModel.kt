package com.arcrevisor.sonette.models

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arcrevisor.sonette.data.AlbumItem
import com.arcrevisor.sonette.data.SongItem
import com.arcrevisor.sonette.data.SubtitleArtist
import com.arcrevisor.sonette.data.UiState
import com.arcrevisor.sonette.data.buildImageUrl
import com.arcrevisor.sonette.data.buildStreamUrl
import com.arcrevisor.sonette.playback.PlaybackController
import com.arcrevisor.sonette.repositories.MusicRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val musicRepo: MusicRepo,
    private val playbackController: PlaybackController
) : ViewModel() {

    private val _songsState = MutableStateFlow<UiState<List<SongItem>>>(UiState.Loading)
    val songsState: StateFlow<UiState<List<SongItem>>> = _songsState.asStateFlow()

    private val _albumsState = MutableStateFlow<UiState<List<AlbumItem>>>(UiState.Loading)
    val albumsState: StateFlow<UiState<List<AlbumItem>>> = _albumsState.asStateFlow()

    init {
        loadSongs()
        loadAlbums()
    }

    fun loadSongs() {

        viewModelScope.launch {
            _songsState.value = UiState.Loading

            musicRepo.songs()
                .onSuccess { songs ->
                    try {
                        val songItems = songs.mapIndexed { index, song ->
                            val coverUrl = buildImageUrl(
                                "/album/cover/file",
                                song.imageBucket,
                                song.imageStorageKey
                            )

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
                                trackNumber = null,
                                durationMs = null,
                                explicit = song.explicit
                            )
                        }

                        _songsState.value = UiState.Success(songItems)
                        Log.d("SonetteDebug", "State updated to UiState.Success with ${songItems.size} items")
                        Log.d("SonetteDebug", "1st item of array: ${songItems[0]}")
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

    fun loadAlbums() {
        viewModelScope.launch {
            _albumsState.value = UiState.Loading

            musicRepo.albums()
                .onSuccess { albums ->
                    try {
                        val albumItems = albums.mapIndexed { index, album ->
                            val coverUrl = buildImageUrl(
                                "/album/cover/file",
                                album.imageBucket,
                                album.imageStorageKey
                            )

                            AlbumItem(
                                id = album.albumId,
                                imageUri = coverUrl,
                                title = album.title,
                                subtitleArtists = album.artists.map {
                                        artist ->
                                    SubtitleArtist(
                                        id = artist.artistId,
                                        name = artist.name
                                    )
                                },
                                type = album.type,
                                totalTracks = album.totalTracks
                            )
                        }

                        _albumsState.value = UiState.Success(albumItems)
                    }
                    catch (e: Exception) {
                        Log.e("SonetteDebug", "Crash while mapping songs to AlbumItem", e)
                        _albumsState.value = UiState.Error(e.localizedMessage ?: "Mapping error")
                    }
                }
                .onFailure { exception ->
                    Log.e("SonetteDebug", "musicRepo.albums() failed", exception)
                    _albumsState.value = UiState.Error(
                        exception.localizedMessage ?: "Failed to load albums"
                    )
                }
        }
    }

    fun playSong(songItem: SongItem) {
        playbackController.playSong(songItem)
    }
}