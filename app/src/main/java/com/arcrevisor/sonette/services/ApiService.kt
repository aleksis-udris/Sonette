package com.arcrevisor.sonette.services

import retrofit2.http.GET
import retrofit2.http.Path
import com.arcrevisor.sonette.data.*

interface ApiService {

    @GET("/album/{album_id}/detailed")
    suspend fun detailedAlbum(@Path("album_id") albumId: String): AlbumDetailedResponseDTO

    @GET("/song/{song_id}/detailed")
    suspend fun detailedSong(@Path("song_id") songId: String): SongDetailedDTO

    @GET("/artist/{artist_id}/detailed")
    suspend fun detailedArtist(@Path("artist_id") artistId: String): ArtistDetailedDTO

    // Might be redundant (keep for now) vv

        @GET("/album/{album_id}")
        suspend fun surfaceAlbum(@Path("album_id") albumId: String): AlbumSurfaceDTO

        @GET("/song/{song_id}")
        suspend fun surfaceSong(@Path("song_id") songId: String): SongSurfaceDTO

        @GET("/artist/{artist_id}")
        suspend fun surfaceArtist(@Path("artist_id") artistId: String): ArtistSurfaceDTO

    // ^^

    @GET("/songs")
    suspend fun allSongs(): AllSongsResponseDTO

    @GET("/albums")
    suspend fun allAlbums(): AllAlbumsResponseDTO

    @GET("/artists")
    suspend fun allArtists(): List<ArtistSurfaceDTO>

}