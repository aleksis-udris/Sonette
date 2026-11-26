package com.arcrevisor.sonette.ui.screens.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.GridTrackSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.arcrevisor.sonette.R
import com.arcrevisor.sonette.chosenImage
import com.arcrevisor.sonette.models.PlayerViewModel
import com.arcrevisor.sonette.ui.components.GridImageItemWithText
import com.arcrevisor.sonette.ui.components.HorizontalCookieScrollableList
import com.arcrevisor.sonette.ui.components.HorizontalScrollableGrid
import com.arcrevisor.sonette.ui.components.MaterialCarouselList
import com.arcrevisor.sonette.ui.components.MiniPlayerSpacer
import kotlinx.coroutines.coroutineScope
import kotlin.coroutines.coroutineContext

data class ReleaseItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
    val subtitle: String,
    val onClick: () -> Unit = { chosenImage = imageResId }
)

data class ArtistItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
    val onClick: () -> Unit = { chosenImage = imageResId }
)

@OptIn(ExperimentalGridApi::class, ExperimentalMaterial3Api::class,
    ExperimentalMaterial3ExpressiveApi::class
)
@Composable
fun HomeScreen(
    modifier: Modifier,
    playerViewModel: PlayerViewModel
    ) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.fillMaxWidth().verticalScroll(scrollState),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val recentItems = remember {
            listOf(
                ReleaseItem(0, R.drawable.sctw, "So Close To What (Deluxe)", "Tate McRae"),
                ReleaseItem(1, R.drawable.hyperyouth, "HYPERYOUTH", "Joey Valance & Brae"),
                ReleaseItem(2, R.drawable.antidote, "In Search Of The Antidote", "FLETCHER"),
                ReleaseItem(3, R.drawable.locket, "locket", "Madison Beer"),
                ReleaseItem(4, R.drawable.you_seem, "you seem pretty sad for a girl so in love", "Olivia Rodrigo"),
                ReleaseItem(5, R.drawable.hyperyouth, "HYPERYOUTH", "Joey Valance & Brae"),
                ReleaseItem(6, R.drawable.antidote, "In Search Of The Antidote", "FLETCHER"),
                ReleaseItem(7, R.drawable.locket, "locket", "Madison Beer"),
                ReleaseItem(8, R.drawable.you_seem, "you seem pretty sad for a girl so in love", "Olivia Rodrigo")
            )
        }

        Text(
            text = "Recently Played",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 8.dp)
                .align(Alignment.Start)
                .padding(horizontal = 16.dp)
        )
        // This is one time element at the top of the screen, it will not be repeated anywhere
        Grid(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).fillMaxWidth(),
            config = {
                column(GridTrackSize.MinMax(0.dp, 1.fr))
                column(GridTrackSize.MinMax(0.dp, 1.fr))
                column(GridTrackSize.MinMax(0.dp, 1.fr))

                row(GridTrackSize.Auto)
            }
        ) {
            recentItems.forEach {
                item ->

                GridImageItemWithText(
                    modifier = Modifier.padding(4.dp).fillMaxSize(),
                    imageId = item.imageResId,
                    title = item.title,
                    subtitle = item.subtitle,
                    onClick = item.onClick,
                )
            }
        }

        // Suggested Songs section
        Text(
            text = "Suggested Songs",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 8.dp)
                .align(Alignment.Start)
                .padding(horizontal = 16.dp)
        )

        val items = remember {
            listOf(
                ReleaseItem(0, R.drawable.sctw, "Revolving Door", "Tate McRae"),
                ReleaseItem(1, R.drawable.hyperyouth, "HYPERYOUTH", "Joey Valance & Brae"),
                ReleaseItem(2, R.drawable.antidote, "Doing Better", "FLETCHER"),
                ReleaseItem(3, R.drawable.locket, "complexity", "Madison Beer"),
                ReleaseItem(4, R.drawable.you_seem, "stupid song", "Olivia Rodrigo"),
                ReleaseItem(5, R.drawable.sctw, "Greenlight", "Tate McRae"),
                ReleaseItem(6, R.drawable.hyperyouth, "SEE U DANCE", "Joey Valance & Brae, Rebecca Black", {
                    playerViewModel.saveSongData(artists = listOf("Joey Valance & Brae", "Rebecca Black"), title = "SEE U DANCE", coverId = R.drawable.hyperyouth)
                    playerViewModel.playAudio("asset:///track/see_u_dance.flac".toUri())
                }),
                ReleaseItem(7, R.drawable.antidote, "Eras Of Us", "FLETCHER"),
                ReleaseItem(8, R.drawable.locket, "for the night", "Madison Beer"),
                ReleaseItem(9, R.drawable.you_seem, "less", "Olivia Rodrigo"),
                ReleaseItem(10, R.drawable.sctw, "Purple lace bra", "Tate McRae"),
                ReleaseItem(11, R.drawable.hyperyouth, "HAVE TO CRY", "Joey Valance & Brae"),
            )
        }

        HorizontalScrollableGrid(items = items)

        // Albums section
        Text(
            text = "Check Out These Albums",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 8.dp)
                .align(Alignment.Start)
                .padding(horizontal = 16.dp)
        )

        val albums = remember {
            listOf(
                ReleaseItem(0, R.drawable.hyperyouth, "HYPERYOUTH", "Joey Valance & Brae"),
                ReleaseItem(1, R.drawable.sctw, "So Close To What (DELUXE)", "Tate McRae"),
                ReleaseItem(2, R.drawable.antidote, "In Search Of The Antidote", "FLETCHER"),
                ReleaseItem(3, R.drawable.locket, "locket","Madison Beer"),
                ReleaseItem(4, R.drawable.you_seem, "you seem pretty sad for a girl so in love","Olivia Rodrigo"),
            )
        }

        MaterialCarouselList(albums)

        // Artists section
        val artists = remember {
            listOf(
                ArtistItem(0, R.drawable.hyperyouth, "Joey Valance & Brae"),
                ArtistItem(1, R.drawable.sctw, "Tate McRae"),
                ArtistItem(2, R.drawable.antidote, "FLETCHER"),
                ArtistItem(3, R.drawable.locket, "Madison Beer"),
                ArtistItem(4, R.drawable.you_seem, "Olivia Rodrigo"),
            )
        }

        Text(
            text = "You Might Like These Artists",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 8.dp)
                .align(Alignment.Start)
                .padding(horizontal = 16.dp)
        )

        HorizontalCookieScrollableList(items = artists)

        MiniPlayerSpacer(playerViewModel)
    }
}