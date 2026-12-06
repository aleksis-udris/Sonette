package com.arcrevisor.sonette

import android.util.Log
import android.net.Uri
import com.arcrevisor.sonette.data.AlbumItem
import com.arcrevisor.sonette.data.ArtistItem
import com.arcrevisor.sonette.data.SongItem
import com.arcrevisor.sonette.data.UiState
import com.arcrevisor.sonette.models.HomeViewModel
import com.arcrevisor.sonette.playback.PlaybackController
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var fakeMusicRepo: FakeMusicRepo
    private val playbackController: PlaybackController = mockk(relaxed = true)

    @Before
    fun setup() {
        fakeMusicRepo = FakeMusicRepo()
    }

    @Test
    fun init_loadSurfaceAlbumsDataSuccessfully() {
        val homeViewModel = HomeViewModel(
            fakeMusicRepo,
            playbackController
        )

        val state = homeViewModel.albumsState.value
        assertTrue("Expected UiState.Success but was $state", state is UiState.Success)

        val albums = (state as UiState.Success<List<AlbumItem>>).data
        val albumItem = albums.single()

        assertEquals("Goofy The Album", albumItem.title)
        assertEquals("Goofy", albumItem.subtitleArtists.joinToString(", ") { it.name })
        assertEquals("https://wetunemusic.dpdns.org/album/cover/file?bucket=artists&key=%2FGoofy%2FGoofy%20The%20Album%2Fcover.jpg", albumItem.imageUri.toString())

        println("SUCCESS: Loaded and mapped album correctly")
    }

    @Test
    fun init_loadSurfaceSongsDataSuccessfully() {
        val homeViewModel = HomeViewModel(
            fakeMusicRepo,
            playbackController
        )

        val state = homeViewModel.songsState.value
        assertTrue("Expected UiState.Success but was $state", state is UiState.Success)

        val songs = (state as UiState.Success<List<SongItem>>).data
        val songItem = songs.single()

        assertEquals("goofy", songItem.title)
        assertEquals("Goofy", songItem.subtitleArtists.joinToString(", ") { it.name })
        assertTrue(songItem.explicit == false)
        assertEquals("https://wetunemusic.dpdns.org/album/cover/file?bucket=artists&key=%2FGoofy%2FGoofy%20The%20Album%2Fcover.jpg", songItem.imageUri)
        assertEquals("https://wetunemusic.dpdns.org/song/uuid-ossp/stream/lossless", songItem.streamUrl)
        println("SUCCESS: Loaded and mapped song correctly")
    }

    @Test
    fun init_loadSurfaceArtistsDataSuccessfully() {
        val homeViewModel = HomeViewModel(
            fakeMusicRepo,
            playbackController
        )

        val state = homeViewModel.artistsState.value
        assertTrue("Expected UiState.Success but was $state", state is UiState.Success)

        val artists = (state as UiState.Success<List<ArtistItem>>).data
        val artistItem = artists.single()

        assertEquals("Goofy", artistItem.name)
        assertEquals("uuid", artistItem.id)
        assertTrue(artistItem.verified == true)
        assertEquals("https://wetunemusic.dpdns.org/artist/picture/file?bucket=artists&key=Goofy%2Fartist_picture.jpg", artistItem.imageUri)

        println("SUCCESS: Loaded and mapped artist correctly")
    }
}