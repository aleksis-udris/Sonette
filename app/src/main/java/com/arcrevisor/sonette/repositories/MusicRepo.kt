package com.arcrevisor.sonette.repositories

import com.arcrevisor.sonette.data.*
import com.arcrevisor.sonette.services.ApiService
import com.arcrevisor.sonette.utils.safeApiCall
import jakarta.inject.Inject
import jakarta.inject.Singleton

@Singleton
class MusicRepo @Inject constructor(
    private val api: ApiService,
) {
    suspend fun album(id: String): Result<AlbumDetailedDTO> = safeApiCall {
        api.detailedAlbum(id).album
    }
    suspend fun song(id: String): Result<SongDetailedDTO> = safeApiCall {
        api.detailedSong(id)
    }
    suspend fun artist(id: String): Result<ArtistDetailedDTO> = safeApiCall {
        api.detailedArtist(id)
    }
    suspend fun albums(): Result<List<AlbumSurfaceDTO>> = safeApiCall {
        api.allAlbums().albums.values.toList()
    }
    suspend fun songs(): Result<List<SongSurfaceDTO>> = safeApiCall {
        api.allSongs().songs.values.toList()
    }
    suspend fun artists(): Result<List<ArtistSurfaceDTO>> = safeApiCall {
        api.allArtists().artists.values.toList()
    }
}