package com.arcrevisor.sonette.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.GridTrackSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.arcrevisor.sonette.R
import com.arcrevisor.sonette.chosenImage
import com.arcrevisor.sonette.ui.components.GridImageItem
import com.arcrevisor.sonette.ui.components.GridImageItemWithText
import com.arcrevisor.sonette.ui.components.SquareGridImageItem
import com.arcrevisor.sonette.ui.components.ListItem

data class ReleaseItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
    val subtitle: String
)

data class ArtistItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
)

@OptIn(ExperimentalGridApi::class, ExperimentalMaterial3Api::class,
    ExperimentalMaterial3ExpressiveApi::class
)
@Composable
fun HomeScreen(modifier: Modifier) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.fillMaxWidth().verticalScroll(scrollState),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Grid(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).fillMaxWidth(),
            config = {
                column(GridTrackSize.MinMax(0.dp, 1.fr))
                column(GridTrackSize.MinMax(0.dp, 1.fr))
                column(GridTrackSize.MinMax(0.dp, 1.fr))

                row(GridTrackSize.Auto)
            }
        ) {
            repeat(5) {
                GridImageItemWithText(
                    modifier = Modifier
                        .padding(4.dp)
                        .fillMaxSize(),
                    imageId = R.drawable.hyperyouth,
                    title = "HYPERYOUTH",
                    subtitle = "Joey Valance & Brae",
                    onClick = {
                        chosenImage = R.drawable.hyperyouth
                    },
                    shape = RoundedCornerShape(8.dp)
                )
            }
            GridImageItemWithText(
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxWidth(),
                imageId = R.drawable.sctw,
                title = "So Close To What (Deluxe)",
                subtitle = "Tate McRae",
                onClick = {
                    chosenImage = R.drawable.sctw
                },
                shape = RoundedCornerShape(8.dp)
            )
            GridImageItemWithText(
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxSize(),
                imageId = R.drawable.you_seem,
                title = "you seem pretty sad for a girl so in love",
                subtitle = "Olivia Rodrigo",
                onClick = {
                    chosenImage = R.drawable.you_seem
                },
                shape = RoundedCornerShape(8.dp)
            )
            GridImageItemWithText(
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxSize(),
                imageId = R.drawable.antidote,
                title = "Antidote",
                subtitle = "FLETCHER",
                onClick = {
                    chosenImage = R.drawable.antidote
                },
                shape = RoundedCornerShape(8.dp)
            )
            GridImageItemWithText(
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxSize(),
                imageId = R.drawable.locket,
                title = "locket",
                subtitle = "Madison Beer",
                onClick = {
                    chosenImage = R.drawable.locket
                },
                shape = RoundedCornerShape(8.dp)
            )
        }

        val songitems = remember {
            listOf(
                ReleaseItem(0, R.drawable.sctw, "Revolving Door", "Tate McRae"),
                ReleaseItem(1, R.drawable.hyperyouth, "BUST DOWN", "Joey Valance & Brae, TiaCorine"),
                ReleaseItem(2, R.drawable.antidote, "Maybe I am", "FLETCHER"),
                ReleaseItem(3, R.drawable.locket, "foor the night", "Madison Beer"),
                ReleaseItem(4, R.drawable.you_seem, "purple", "Olivia Rodrigo"),
                ReleaseItem(5, R.drawable.sctw, "Nostalgia", "Tate McRae"),
                ReleaseItem(6, R.drawable.hyperyouth, "HYPERYOUTH", "Joey Valance & Brae"),
                ReleaseItem(7, R.drawable.antidote, "Crush Me", "FLETCHER"),
                ReleaseItem(8, R.drawable.locket, "yes baby", "Madison Beer"),
                ReleaseItem(9, R.drawable.you_seem, "what's wrong with me?", "Olivia Rodrigo"),
                ReleaseItem(10, R.drawable.sctw, "2 hands", "Tate McRae"),
                ReleaseItem(11, R.drawable.hyperyouth, "THE PARTY SONG", "Joey Valance & Brae"),
            )
        }
        val configuration = LocalConfiguration.current
        val columnWidth = configuration.screenWidthDp.dp - 32.dp
        val chuckedSongs = remember { songitems.chunked(4) }

        val songRowState = rememberLazyListState()
        val songRowSnapFlingBehavior = rememberSnapFlingBehavior(lazyListState = songRowState)

        Box(
            modifier = Modifier
                .padding(16.dp)
                .width(columnWidth)
                .background(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(12.dp)
                )
        ) {
            LazyRow(
                state = songRowState,
                flingBehavior = songRowSnapFlingBehavior,
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)),
            ) {
                items(chuckedSongs.size) { chunkIndex ->
                    val chunk = chuckedSongs[chunkIndex]
                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(columnWidth)
                            .clip(RoundedCornerShape(12.dp)),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        chunk.forEachIndexed { itemIndex, item ->
                            val topPadding = if (itemIndex == 0) 8.dp else 4.dp
                            val bottomPadding = if (itemIndex == chunk.lastIndex) 8.dp else 4.dp

                            ListItem(
                                modifier = Modifier
                                    .padding(
                                    start = 8.dp,
                                    end = 8.dp,
                                    top = topPadding,
                                    bottom = bottomPadding
                                )
                                    .width(columnWidth),
                                imageId = item.imageResId,
                                title = item.title,
                                subtitle = item.subtitle,
                                onClick = {
                                    chosenImage = item.imageResId
                                }
                            )
                        }
                    }
                }
            }
        }

        val items = remember {
            listOf(
                ReleaseItem(0, R.drawable.sctw, "So Close To What (Deluxe)", "Tate McRae"),
                ReleaseItem(1, R.drawable.hyperyouth, "HYPERYOUTH", "Joey Valance & Brae"),
                ReleaseItem(2, R.drawable.antidote, "Antidote", "FLETCHER"),
                ReleaseItem(3, R.drawable.locket, "locket", "Madison Beer"),
                ReleaseItem(4, R.drawable.you_seem, "you seem pretty sad for a girl so in love", "Olivia Rodrigo"),
            )
        }

        val carouselState = rememberCarouselState { items.count() }

        HorizontalMultiBrowseCarousel(
            state = carouselState,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = 16.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
            preferredItemWidth = 300.dp,
            itemSpacing = 8.dp
        ) {
            i -> val item = items[i]

            SquareGridImageItem(
                modifier = Modifier.fillMaxWidth().maskClip(RoundedCornerShape(12.dp)),
                imageId = item.imageResId,
                name = item.title,
                artistName = item.subtitle,
                onClick = {
                    chosenImage = item.imageResId
                },
                focused = carouselState.currentItem == i
            )
        }
        val artists = remember {
            listOf(
                ArtistItem(0, R.drawable.hyperyouth, "Joey Valance & Brae"),
                ArtistItem(1, R.drawable.sctw, "Tate McRae"),
                ArtistItem(2, R.drawable.antidote, "FLETCHER"),
                ArtistItem(3, R.drawable.locket, "Madison Beer"),
                ArtistItem(4, R.drawable.you_seem, "Olivia Rodrigo"),
            )
        }
        val rowState = rememberLazyListState()
        val rowSnapFlingBehavior = rememberSnapFlingBehavior(lazyListState = rowState)

        LazyRow(
            state = rowState,
            flingBehavior = rowSnapFlingBehavior,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        ) {
            items(artists.size)
            {
                    i -> val artist = artists[i]

                GridImageItem(
                    modifier = Modifier
                        .padding(4.dp)
                        .fillMaxSize(),
                    imageId = artist.imageResId,
                    title = artist.title,
                    onClick = {
                        chosenImage = artist.imageResId
                    },
                    shape = MaterialShapes.Cookie9Sided.toShape()
                )
            }
        }
    }
}