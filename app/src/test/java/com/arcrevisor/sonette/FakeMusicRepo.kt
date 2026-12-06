package com.arcrevisor.sonette

import com.arcrevisor.sonette.data.AlbumDetailedDTO
import com.arcrevisor.sonette.data.AlbumSurfaceDTO
import com.arcrevisor.sonette.data.ArtistDetailedDTO
import com.arcrevisor.sonette.data.ArtistReference
import com.arcrevisor.sonette.data.ArtistSurfaceDTO
import com.arcrevisor.sonette.data.GenreDTO
import com.arcrevisor.sonette.data.LyricsDTO
import com.arcrevisor.sonette.data.MoodDTO
import com.arcrevisor.sonette.data.SongDetailedDTO
import com.arcrevisor.sonette.data.SongSurfaceDTO
import com.arcrevisor.sonette.repositories.MusicRepo
import kotlin.collections.listOf

class FakeMusicRepo : MusicRepo {
    val albumResult = Result.success(
        AlbumDetailedDTO(
            albumId = "someId",
            title = "Goofy The Album",
            type = "album",
            label = "null",
            imageBucket = "artists",
            imageStorageKey = "/Goofy/Goofy The Album/cover.jpg",
            totalTracks = 1,
            releaseDate = "12-06-2022",
            artists = listOf(ArtistReference(
                artistId = "uuid",
                name = "Goofy"
            )),
            durationMs = 186000,
            albumSongs = mapOf(
                pair = Pair<String, SongSurfaceDTO>("String", SongSurfaceDTO(
                    songId = "uuid-ossp",
                    title = "goofy",
                    trackNumber = 1,
                    durationMs = 186000,
                    explicit = false,
                    imageBucket = "artists",
                    imageStorageKey = "/Goofy/Goofy The Album/cover.jpg",
                    artists = listOf(ArtistReference(
                        artistId = "uuid",
                        name = "Goofy"
                    ))
                ))
            )
        )
    )

    val songResult = Result.success(
        SongDetailedDTO(
            songId = "uuid-ossp",
            title = "goofy",
            trackNumber = 1,
            durationMs = 186000,
            explicit = false,
            imageBucket = "artists",
            imageStorageKey = "/Goofy/Goofy The Album/cover.jpg",
            artists = listOf(
                ArtistReference(
                    artistId = "uuid",
                    name = "Goofy"
                )
            ),
            moods = listOf(MoodDTO(
                moodId = "uuid",
                name = "fun",
                color = "#YELLOW"
            )),
            genres = listOf(
                GenreDTO(
                    genreId = "uuid",
                    name = "dillydally pop",
                    description = "Features bouncy compositions, gentle lyrics and major keys"
                )
            ),
            lyrics = listOf(
                LyricsDTO(
                    lyricId = "lyric_uuid",
                    bucket = "artists",
                    storageKey = "/Goofy/Goofy The Album/goofy.lrc",
                    format = "LRC"
                )
            )
        )
    )

    val artistResult = Result.success(
        ArtistDetailedDTO(
            artistId = "uuid",
            name = "Goofy",
            biography = "This is Goofy from Mickey Mouse House",
            monthlyListeners = 3,
            verifiedAt = "2024-12-06T13:54:34.256",
            imageBucket = "artists",
            imageStorageKey = "Goofy/artist_picture.jpg",
            topSongs = listOf(
                SongSurfaceDTO(
                    songId = "uuid_ossp",
                    title = "goofy",
                    trackNumber = 1,
                    durationMs = 186000,
                    explicit = false,
                    imageBucket = "artists",
                    imageStorageKey = "/Goofy/Goofy The Album/cover.jpg",
                    artists = listOf(
                        ArtistReference(
                            artistId = "uuid",
                            name = "Goofy"
                        )
                    )
                )
            ),
            allAlbums = listOf(
                AlbumSurfaceDTO(
                    albumId = "uuid",
                    title = "Goofy The Album",
                    type = "album",
                    imageBucket = "artists",
                    imageStorageKey = "/Goofy/Goofy The Album/cover.jpg",
                    artists = listOf(
                        ArtistReference(
                            artistId = "uuid",
                            name = "Goofy"
                        )
                    ),
                    totalTracks = 1
                )
            )
        )
    )

    val albumsResult = Result.success(
        listOf(
            AlbumSurfaceDTO(
                albumId = "uuid",
                title = "Goofy The Album",
                type = "album",
                imageBucket = "artists",
                imageStorageKey = "/Goofy/Goofy The Album/cover.jpg",
                artists = listOf(
                    ArtistReference(
                        artistId = "uuid",
                        name = "Goofy"
                    )
                ),
                totalTracks = 1
            )
        )
    )

    val songsResult = Result.success(
        listOf(
            SongSurfaceDTO(
                songId = "uuid-ossp",
                title = "goofy",
                trackNumber = 1,
                durationMs = 186000,
                explicit = false,
                imageBucket = "artists",
                imageStorageKey = "/Goofy/Goofy The Album/cover.jpg",
                artists = listOf(
                    ArtistReference(
                        artistId = "uuid",
                        name = "Goofy"
                    )
                )
            )
        )
    )

    val artistsResult = Result.success(
        listOf(
            ArtistSurfaceDTO(
                artistId = "uuid",
                name = "Goofy",
                imageBucket = "artists",
                imageStorageKey = "Goofy/artist_picture.jpg",
                verifiedAt = "2024-12-06T13:54:34.256"
            )
        )
    )


    override suspend fun album(id: String): Result<AlbumDetailedDTO> {
        return albumResult
    }

    override suspend fun song(id: String): Result<SongDetailedDTO> {
        return songResult
    }

    override suspend fun artist(id: String): Result<ArtistDetailedDTO> {
        return artistResult
    }

    override suspend fun albums(): Result<List<AlbumSurfaceDTO>> {
        return albumsResult
    }

    override suspend fun songs(): Result<List<SongSurfaceDTO>> {
        return songsResult
    }

    override suspend fun artists(): Result<List<ArtistSurfaceDTO>> {
        return artistsResult
    }

}