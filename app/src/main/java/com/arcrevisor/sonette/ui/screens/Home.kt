package com.arcrevisor.sonette.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.GridTrackSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.arcrevisor.sonette.R
import com.arcrevisor.sonette.chosenImage
import com.arcrevisor.sonette.ui.components.GridImageItem
import com.arcrevisor.sonette.ui.components.ListItem

data class CarouselItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
    val subtitle: String
)

@OptIn(ExperimentalGridApi::class, ExperimentalMaterial3Api::class)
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
                GridImageItem(
                    modifier = Modifier
                        .padding(4.dp)
                        .fillMaxSize(),
                    imageId = R.drawable.hyperyouth,
                    name = "HYPERYOUTH",
                    artistName = "Joey Valance & Brae",
                    onClick = {
                        chosenImage = R.drawable.hyperyouth
                    }
                )
            }
            GridImageItem(
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxWidth(),
                imageId = R.drawable.sctw,
                name = "So Close To What (Deluxe)",
                artistName = "Tate McRae",
                onClick = {
                    chosenImage = R.drawable.sctw
                }
            )
            GridImageItem(
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxSize(),
                imageId = R.drawable.you_seem,
                name = "you seem pretty sad for a girl so in love",
                artistName = "Olivia Rodrigo",
                onClick = {
                    chosenImage = R.drawable.you_seem
                }
            )
            GridImageItem(
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxSize(),
                imageId = R.drawable.antidote,
                name = "Antidote",
                artistName = "FLETCHER",
                onClick = {
                    chosenImage = R.drawable.antidote
                }
            )
            GridImageItem(
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxSize(),
                imageId = R.drawable.locket,
                name = "locket",
                artistName = "Madison Beer",
                onClick = {
                    chosenImage = R.drawable.locket
                }
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
        ) {
            Column {
                ListItem(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp, start = 8.dp, end = 8.dp, bottom = 4.dp),
                    imageId = R.drawable.sctw,
                    name = "TIT FOR TAT",
                    artistName = "Tate McRae",
                    onClick = {
                        chosenImage = R.drawable.sctw
                    }
                )
                ListItem(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp, horizontal = 8.dp),
                    imageId = R.drawable.you_seem,
                    name = "maggots for brains",
                    artistName = "Olivia Rodrigo",
                    onClick = {
                        chosenImage = R.drawable.you_seem
                    }
                )
                ListItem(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                    imageId = R.drawable.hyperyouth,
                    name = "SEE U DANCE",
                    artistName = "Joey Valance & Brae, Rebecca Black",
                    onClick = {
                        chosenImage = R.drawable.hyperyouth
                    }
                )
                ListItem(
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp, start = 8.dp, end = 8.dp, bottom = 8.dp),
                    imageId = R.drawable.antidote,
                    name = "Maybe I Am",
                    artistName = "FLETCHER",
                    onClick = {
                        chosenImage = R.drawable.antidote
                    }
                )
            }
        }

        val items = remember {
            listOf(
                CarouselItem(0, R.drawable.sctw, "So Close To What (Deluxe)", "Tate McRae"),
                CarouselItem(1, R.drawable.hyperyouth, "HYPERYOUTH", "Joey Valance & Brae"),
                CarouselItem(2, R.drawable.antidote, "Antidote", "FLETCHER"),
                CarouselItem(3, R.drawable.locket, "locket", "Madison Beer"),
                CarouselItem(4, R.drawable.you_seem, "you seem pretty sad for a girl so in love", "Olivia Rodrigo"),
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

            GridImageItem(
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
    }
}