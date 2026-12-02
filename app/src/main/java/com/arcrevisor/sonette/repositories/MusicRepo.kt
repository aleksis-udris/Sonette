package com.arcrevisor.sonette.repositories

import com.arcrevisor.sonette.data.*
import com.arcrevisor.sonette.services.ApiService
import jakarta.inject.Inject
import jakarta.inject.Singleton

@Singleton
class MusicRepo @Inject constructor(
    private val api: ApiService,
) {
    suspend fun album(id: String): Result<AlbumDetailedDTO> = runCatching { api.detailedAlbum(id) }
    suspend fun song(id: String): Result<SongDetailedDTO> = runCatching { api.detailedSong(id) }
    suspend fun artist(id: String): Result<ArtistDetailedDTO> = runCatching { api.detailedArtist(id) }
    suspend fun albums(): Result<List<AlbumSurfaceDTO>> = runCatching { api.allAlbums().albums.values.toList() }
    suspend fun songs(): Result<List<SongSurfaceDTO>> = runCatching {
        api.allSongs().songs.values.toList()
    }
    suspend fun artists(): Result<List<ArtistSurfaceDTO>> = runCatching { api.allArtists() }
}