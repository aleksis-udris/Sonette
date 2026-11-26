package com.arcrevisor.sonette.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.arcrevisor.sonette.R
import com.arcrevisor.sonette.models.PlayerViewModel

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MiniPlayer(
    viewModel: PlayerViewModel,
    onMiniPlayerClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val currentTrackTitle by viewModel.currentTrackTitle.collectAsState()
    val currentTrackArtists by viewModel.currentTrackArtists.collectAsState()
    val currentTrackCover by viewModel.currentTrackCover.collectAsState()
    val isPlaying by viewModel.isPlaying.collectAsState()

    // Only display the miniplayer if a track is actually loaded
    if (currentTrackTitle != null) {
        Surface(
            modifier = modifier
                .fillMaxWidth()
                .height(96.dp),
            shape = RoundedCornerShape(12.dp),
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
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(currentTrackCover ?: R.drawable.no_cover_dark)
                        .size(width = 300, height = 300)
                        .build(),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxHeight()
                        .aspectRatio(1f)
                        .clip(MaterialShapes.Cookie12Sided.toShape())
                )
                // Track Info
                Column(modifier = Modifier.padding(horizontal = 8.dp).weight(1f)) {
                    Text(
                        text = currentTrackTitle ?: "Unknown",
                        color = MaterialTheme.colorScheme.onPrimary,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    Text(
                        text = currentTrackArtists ?: "Unknown",
                        color = MaterialTheme.colorScheme.onPrimaryFixedVariant,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1
                    )
                }

                // Play/Pause Action
                IconButton(onClick = { viewModel.togglePlayback() }) {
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