package com.arcrevisor.sonette.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSliderState
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.flowWithLifecycle
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.request.error
import com.arcrevisor.sonette.R
import com.arcrevisor.sonette.models.PlayerViewModel

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MiniPlayer(
    playerViewModel: PlayerViewModel,
    onMiniPlayerClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val currentSong by playerViewModel.currentSong.collectAsStateWithLifecycle()
    val isPlaying by playerViewModel.isPlaying.collectAsStateWithLifecycle()

    // Only show the miniplayer once a song has been selected
    currentSong?.let { song ->
        Surface(
            modifier = modifier
                .fillMaxWidth()
                .height(96.dp),
            shape = RoundedCornerShape(48.dp),
            color = MaterialTheme.colorScheme.primary,
            tonalElevation = 4.dp,
            shadowElevation = 4.dp,
            onClick = onMiniPlayerClick
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (song.imageUri != null) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(song.imageUri)
                            .crossfade(true)
                            .error(R.drawable.no_cover_dark)
                            .build(),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(80.dp)
                            .clip(MaterialShapes.Cookie12Sided.toShape())
                    )
                } else {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(R.drawable.no_cover_dark)
                            .size(width = 300, height = 300)
                            .build(),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxHeight()
                            .aspectRatio(1f)
                            .clip(MaterialShapes.Cookie12Sided.toShape())
                    )
                }
                // Track Info
                Column(modifier = Modifier.padding(horizontal = 8.dp).weight(1f)) {
                    Text(
                        text = song.title,
                        color = MaterialTheme.colorScheme.onPrimary,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )

                    Text(
                        text = song.subtitleArtists.joinToString(", ") {it.name},
                        color = MaterialTheme.colorScheme.onPrimaryFixedVariant,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1
                    )

                    MiniPlayerProgress(
                        playerViewModel = playerViewModel,
                        modifier = Modifier
                            .padding(vertical = 8.dp)
                    )
                }

                // Play/Pause Action
                IconButton(onClick = { playerViewModel.togglePlayback() }) {
                    Icon(
                        imageVector = if (isPlaying) {
                            Icons.Default.Pause
                        } else {
                            Icons.Default.PlayArrow
                        },
                        contentDescription = if (isPlaying) "Pause" else "Play"
                    )
                }
            }
        }
    }
}

@Composable
fun MiniPlayerProgress(playerViewModel: PlayerViewModel, modifier: Modifier = Modifier) {
    val sliderState = rememberSliderState()
    var isDragging by remember { mutableStateOf(false) }
    val lifecycle = LocalLifecycleOwner.current.lifecycle

    // rememberSliderState only uses the initial value, so sync playback updates
    LaunchedEffect(playerViewModel, lifecycle) {
        playerViewModel.progress.flowWithLifecycle(lifecycle).collect {
            if (!isDragging) sliderState.value = it
        }
    }

    Slider(
        state = sliderState,
        onValueChange = {
            isDragging = true
            sliderState.value = it
        },
        onValueChangeFinished = {
            playerViewModel.seekTo(sliderState.value)
            isDragging = false
        },
        colors = SliderDefaults.colors(
            thumbColor = MaterialTheme.colorScheme.onPrimary,
            activeTrackColor = MaterialTheme.colorScheme.onPrimary,
            inactiveTrackColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f)
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(5.dp)
    )
}