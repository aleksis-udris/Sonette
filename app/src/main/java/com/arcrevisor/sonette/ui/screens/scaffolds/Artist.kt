package com.arcrevisor.sonette.ui.screens.scaffolds

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.arcrevisor.sonette.models.ArtistViewModel

@Composable
fun ArtistScaffold(
    modifier: Modifier = Modifier,
    artistViewModel: ArtistViewModel,
    bottomContentPadding: Dp,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Artist") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(top = 0.dp, start= innerPadding.calculateLeftPadding(layoutDirection = LayoutDirection.Ltr), end = innerPadding.calculateRightPadding(layoutDirection = LayoutDirection.Ltr), bottom = innerPadding.calculateBottomPadding())
        ) {

            Text("This is artist")
        }
    }
}