package com.arcrevisor.sonette.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.arcrevisor.sonette.models.PlayerViewModel
import com.arcrevisor.sonette.models.UiState

@Composable
fun SongsSection(
    viewModel: PlayerViewModel = viewModel(),
    onNavigateToSong: (String) -> Unit
) {
    val state by viewModel.songsState.collectAsStateWithLifecycle()

    when (val current = state) {
        is UiState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        is UiState.Success -> {
            // Re-bind onClick to trigger navigation cleanly from the UI layer
            val itemsWithNavigation = remember(current.data) {
                current.data.map { item ->
                    item.copy(onClick = { /* trigger onNavigateToSong */ })
                }
            }
            HorizontalScrollableGrid(items = itemsWithNavigation)
        }
        is UiState.Error -> {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = current.message)
                Button(onClick = { viewModel.loadSongs() }) {
                    Text("Retry")
                }
            }
        }
    }
}