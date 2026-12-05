package com.arcrevisor.sonette.ui.screens.scaffolds

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.arcrevisor.sonette.data.AlbumItemDetailed
import com.arcrevisor.sonette.data.UiState
import com.arcrevisor.sonette.models.AlbumViewModel
import com.arcrevisor.sonette.ui.components.PicturelessListItem

@Composable
fun AlbumScaffold(
    modifier: Modifier = Modifier,
    albumViewModel: AlbumViewModel,
    onBack: () -> Unit
) {
    val albumState by albumViewModel.detailedAlbumState.collectAsStateWithLifecycle()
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
        is UiState.Success<AlbumItemDetailed> -> {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { },
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(
                                    Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back"
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent,
                            scrolledContainerColor = Color.Transparent // Keeps it clear while scrolling
                        )
                    )
                }
            ) { innerPadding ->

                val screenWidthPx: Int = LocalWindowInfo.current.containerSize.width
                val scrollState = rememberScrollState()


                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(
                            top = 0.dp,
                            start = innerPadding.calculateLeftPadding(
                                layoutDirection = LayoutDirection.Ltr
                            ),
                            end = innerPadding.calculateRightPadding(
                                layoutDirection = LayoutDirection.Ltr
                            ),
                            bottom = innerPadding.calculateBottomPadding()
                        )
                        .verticalScroll(
                            state = scrollState
                        )
                ) {
                    Box {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(currentState.data.imageUri)
                                .size(width = screenWidthPx, height = screenWidthPx)
                                .build(),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .graphicsLayer {
                                    compositingStrategy = CompositingStrategy.Offscreen
                                }
                                .drawWithContent {
                                    drawContent()
                                    drawRect(
                                        brush = Brush.verticalGradient(
                                            0.0f to Color.Black,
                                            0.90f to Color.Black,
                                            1.0f to Color.Transparent
                                        ),
                                        blendMode = BlendMode.DstIn
                                    )
                                }
                        )

                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(currentState.data.imageUri)
                                .size(width = screenWidthPx, height = screenWidthPx)
                                .build(),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .graphicsLayer {
                                    clip = false
                                    compositingStrategy = CompositingStrategy.Offscreen

                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                                        renderEffect = RenderEffect.createBlurEffect(
                                            25f,
                                            25f,
                                            Shader.TileMode.DECAL
                                        ).asComposeRenderEffect()
                                    }
                                }
                                .drawWithContent {
                                    drawContent()

                                    val customGradientBrush = Brush.verticalGradient(
                                        0.7f to Color.Transparent,
                                        0.7f to Color.Black.copy(alpha = 0.5f),
                                        0.9f to Color.Black,
                                        startY = 0f,
                                        endY = size.height
                                    )

                                    drawRect(
                                        brush = customGradientBrush,
                                        blendMode = BlendMode.DstIn
                                    )
                                }
                        )

                        Column (
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                        ) {
                            Text(
                                text = currentState.data.title,
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .padding(bottom = 8.dp)
                            )
                            Text(
                                text = currentState.data.subtitleArtists.joinToString(", ") { it.name },
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.White,
                                modifier = Modifier
                                    .padding()
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    ) {
                        for (song in currentState.data.tracks) {
                            PicturelessListItem(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 4.dp),
                                title = song.title,
                                subtitle = song.subtitleArtists.joinToString(", ") { it.name },
                                onClick = { albumViewModel.playSong(song) }
                            )
                        }
                    }
                }

            }
        }
        is UiState.Error -> {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = currentState.message)
            }
        }
    }
}