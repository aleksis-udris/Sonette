package com.arcrevisor.sonette.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.carousel.HorizontalCenteredHeroCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.dp
import com.arcrevisor.sonette.data.ArtistItem
import com.arcrevisor.sonette.data.AlbumItem
import com.arcrevisor.sonette.data.SongItem
import kotlin.collections.chunked
import kotlin.collections.forEachIndexed
import kotlin.collections.lastIndex

@Composable
fun HorizontalScrollableGrid(
    items: List<SongItem>,
    onItemClick: (SongItem) -> Unit
) {
    val columnWidth = LocalWindowInfo.current.containerDpSize.width - 32.dp
    val chunkedItems = remember(items) { items.chunked(4) }

    val listRowState = rememberLazyListState()
    val listRowSnapFlingBehavior = rememberSnapFlingBehavior(lazyListState = listRowState)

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
            state = listRowState,
            flingBehavior = listRowSnapFlingBehavior,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp)),
        ) {
            items(chunkedItems.size) { chunkIndex ->
                val chunk = chunkedItems[chunkIndex]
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
                            item = item,
                            onClick = onItemClick
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MaterialCarouselList(
    items: List<AlbumItem>,
    onAlbumClick: (String) -> Unit
) {
    val carouselState = rememberCarouselState { items.count() }

    HorizontalCenteredHeroCarousel(
        state = carouselState,
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(top = 16.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
        itemSpacing = 8.dp
    ) { i -> val item = items[i]
        SquareGridImageItem(
            modifier = Modifier
                .fillMaxWidth()
                .maskClip(RoundedCornerShape(12.dp)),
            imageRef = item.imageUri,
            name = item.title,
            artistName = item.subtitleArtists.joinToString(", ") { it.name },
            onClick = {
                onAlbumClick(item.id)
            },
            focused = carouselState.currentItem == i
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun HorizontalCookieScrollableList(
    items: List<ArtistItem>,
    onArtistClick: (String) -> Unit
) {
    val rowState = rememberLazyListState()
    val rowSnapFlingBehavior = rememberSnapFlingBehavior(lazyListState = rowState)

    LazyRow(
        state = rowState,
        flingBehavior = rowSnapFlingBehavior,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 4.dp)
    ) {
        items(items.size)
        {
                i -> val item = items[i]

            GridImageItem(
                modifier = Modifier
                    .padding(horizontal = 4.dp, vertical = 8.dp)
                    .fillMaxSize(),
                imageId = item.imageUri,
                title = item.name,
                artistId = item.id,
                onArtistClick = onArtistClick,
                shape = MaterialShapes.Cookie9Sided.toShape()
            )
        }
    }
}