package com.arcrevisor.sonette.repositories

import com.arcrevisor.sonette.data.AlbumDetailedDTO
import com.arcrevisor.sonette.data.AlbumSurfaceDTO
import com.arcrevisor.sonette.data.ArtistDetailedDTO
import com.arcrevisor.sonette.data.ArtistSurfaceDTO
import com.arcrevisor.sonette.data.SongDetailedDTO
import com.arcrevisor.sonette.data.SongSurfaceDTO

interface MusicRepo {
    suspend fun album(id: String): Result<AlbumDetailedDTO>
    suspend fun song(id: String): Result<SongDetailedDTO>

    suspend fun artist(id: String): Result<ArtistDetailedDTO>

    suspend fun albums(): Result<List<AlbumSurfaceDTO>>

    suspend fun songs(): Result<List<SongSurfaceDTO>>

    suspend fun artists(): Result<List<ArtistSurfaceDTO>>
}