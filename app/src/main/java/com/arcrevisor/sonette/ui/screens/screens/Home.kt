package com.arcrevisor.sonette.ui.screens.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.GridTrackSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.arcrevisor.sonette.data.AlbumItem
import com.arcrevisor.sonette.data.ArtistItem
import com.arcrevisor.sonette.data.SongItem
import com.arcrevisor.sonette.data.UiState
import com.arcrevisor.sonette.models.HomeViewModel
import com.arcrevisor.sonette.ui.components.HorizontalCookieScrollableList
import com.arcrevisor.sonette.ui.components.HorizontalScrollableGrid
import com.arcrevisor.sonette.ui.components.MaterialCarouselList

@OptIn(ExperimentalGridApi::class, ExperimentalMaterial3Api::class,
    ExperimentalMaterial3ExpressiveApi::class
)
@Composable
fun HomeScreen(
    innerPadding: PaddingValues,
    modifier: Modifier,
    bottomContentPadding: Dp,
    homeViewModel: HomeViewModel,
    onAlbumClick: (String) -> Unit,
    onArtistClick: (String) -> Unit
    ) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.fillMaxWidth().padding(top = innerPadding.calculateTopPadding()).verticalScroll(scrollState).padding(bottom = bottomContentPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        /* Text(
            text = "Recently Played",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 8.dp)
                .align(Alignment.Start)
                .padding(horizontal = 16.dp)
        )
        */

        Grid(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).fillMaxWidth(),
            config = {
                column(GridTrackSize.MinMax(0.dp, 1.fr))
                column(GridTrackSize.MinMax(0.dp, 1.fr))
                column(GridTrackSize.MinMax(0.dp, 1.fr))

                row(GridTrackSize.Auto)
            }
        ) {

        }

        Text(
            text = "Suggested Songs",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 8.dp)
                .align(Alignment.Start)
                .padding(horizontal = 16.dp)
        )

        val songState by homeViewModel.songsState.collectAsStateWithLifecycle()

        when (val currentState = songState) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Success<List<SongItem>> -> {
                HorizontalScrollableGrid(
                    items = currentState.data,
                    onItemClick = { songItem -> homeViewModel.playSong(songItem)})
            }
            is UiState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = currentState.message)
                    Button(onClick = { homeViewModel.loadSongs() }) {
                        Text("Retry")
                    }
                }
            }
        }

        Text(
            text = "Check Out These Albums",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 8.dp)
                .align(Alignment.Start)
                .padding(horizontal = 16.dp)
        )

        val albumState by homeViewModel.albumsState.collectAsStateWithLifecycle()

        when (val currentState = albumState) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Success<List<AlbumItem>> -> {
                MaterialCarouselList(
                    items = currentState.data,
                    onAlbumClick = onAlbumClick
                    )
            }
            is UiState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = currentState.message)
                    Button(onClick = { homeViewModel.loadAlbums() }) {
                        Text("Retry")
                    }
                }
            }
        }

        Text(
            text = "You Might Like These Artists",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 8.dp)
                .align(Alignment.Start)
                .padding(horizontal = 16.dp)
        )

        val artistState by homeViewModel.artistsState.collectAsStateWithLifecycle()

        when (val currentState = artistState) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Success<List<ArtistItem>> -> {
                HorizontalCookieScrollableList(
                    items = currentState.data,
                    onArtistClick = onArtistClick
                )
            }
            is UiState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = currentState.message)
                    Button(onClick = { homeViewModel.loadArtists() }) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}