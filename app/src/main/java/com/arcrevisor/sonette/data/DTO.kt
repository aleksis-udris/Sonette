package com.arcrevisor.sonette.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class LyricsDTO (
    @SerialName("lyric_id") val lyricId: String,
    @SerialName("bucket") val bucket: String,
    @SerialName("storage_key") val storageKey: String,
    @SerialName("format") val format: String = "plain_text"
)

@Serializable
data class MoodDTO (
    @SerialName("mood_id") val moodId: String,
    @SerialName("name") val name: String,
    @SerialName("color_hex") val color: String
)

@Serializable
data class GenreDTO (
    @SerialName("genre_id") val genreId: String,
    @SerialName("name") val name: String,
    @SerialName("description") val description: String
)

@Serializable
data class AlbumDetailedResponseDTO (
    @SerialName("album") val album: AlbumDetailedDTO
)

@Serializable
data class AlbumDetailedDTO (
    @SerialName("album_id") val albumId: String,
    @SerialName("title") val title: String,
    @SerialName("type") val type: String = "album",
    @SerialName("label") val label: String? = null,
    @SerialName("img_bucket") val imageBucket: String? = null,
    @SerialName("img_storage_key") val imageStorageKey: String,
    @SerialName("total_tracks") val totalTracks: Int,
    @SerialName("release_date") val releaseDate: String,
    @SerialName("artists") val artists: List<ArtistReference> = emptyList(),
    @SerialName("duration_ms") val durationMs: Long,
    @SerialName("album_songs") val albumSongs: Map<String, SongSurfaceDTO>
)

@Serializable
data class AlbumSurfaceDTO (
    @SerialName("album_id") val albumId: String,
    @SerialName("title") val title: String,
    @SerialName("type") val type: String = "album",
    @SerialName("img_bucket") val imageBucket: String? = null,
    @SerialName("img_storage_key") val imageStorageKey: String? = null,
    @SerialName("artists") val artists: List<ArtistReference> = emptyList(),
    @SerialName("total_tracks") val totalTracks: Int
)

@Serializable
data class SongSurfaceDTO (
    @SerialName("song_id") val songId: String,
    @SerialName("title") val title: String,
    @SerialName("track_num") val trackNumber: Int? = null,
    @SerialName("duration_ms") val durationMs: Long,
    @SerialName("explicit") val explicit: Boolean? = null,
    @SerialName("img_bucket") val imageBucket: String? = null,
    @SerialName("img_storage_key") val imageStorageKey: String? = null,
    @SerialName("artists") val artists: List<ArtistReference> = emptyList()
)

@Serializable
data class SongDetailedDTO (
    @SerialName("song_id") val songId: String,
    @SerialName("title") val title: String,
    @SerialName("track_num") val trackNumber: Int? = null,
    @SerialName("duration_ms") val durationMs: Long,
    @SerialName("explicit") val explicit: Boolean = false,
    @SerialName("img_bucket") val imageBucket: String? = null,
    @SerialName("img_storage_key") val imageStorageKey: String? = null,
    @SerialName("artists") val artists: List<ArtistReference> = emptyList(),
    @SerialName("moods") val moods: List<MoodDTO> = emptyList(),
    @SerialName("genres") val genres: List<GenreDTO> = emptyList(),
    @SerialName("lyrics") val lyrics: List<LyricsDTO> = emptyList()
)

@Serializable
data class ArtistDetailedDTO (
    @SerialName("artist_id") val artistId: String,
    @SerialName("name") val name: String,
    @SerialName("biography") val biography: String? = null,
    @SerialName("monthly_listeners") val monthlyListeners: Int? = null,
    @SerialName("verified_at") val verifiedAt: String? = null,
    @SerialName("img_bucket") val imageBucket: String? = null,
    @SerialName("img_storage_key") val imageStorageKey: String? = null,
    @SerialName("top_songs") val topSongs: List<SongSurfaceDTO> = emptyList(),
    @SerialName("all_albums") val allAlbums: List<AlbumSurfaceDTO> = emptyList()
)

@Serializable
data class ArtistReference (
    @SerialName("artist_id") val artistId: String,
    @SerialName("name") val name: String,
)

@Serializable
data class ArtistSurfaceDTO (
    @SerialName("artist_id") val artistId: String,
    @SerialName("name") val name: String,
    @SerialName("img_bucket") val imageBucket: String? = null,
    @SerialName("img_storage_key") val imageStorageKey: String? = null,
    @SerialName("verified_at") val verifiedAt: String? = null,
)

@Serializable
data class ArtistsResponseDTO(
    @SerialName("artists") val artists: Map<String, ArtistSurfaceDTO>
)

@Serializable
data class AlbumsResponseDTO(
    @SerialName("albums") val albums: Map<String, AlbumSurfaceDTO>
)

@Serializable
data class SongsResponseDTO(
    @SerialName("songs") val songs: Map<String, SongSurfaceDTO>
)