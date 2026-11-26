package com.arcrevisor.sonette.ui.screens.scaffolds

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arcrevisor.sonette.models.PlayerViewModel

@Composable
fun PlayerScreen(
    playerViewModel: PlayerViewModel
) {
    Scaffold(
        topBar = {

        },
        bottomBar = {

        }
    ) {
        innerPadding ->

        Column(modifier = Modifier
            .padding(
                PaddingValues(
                    top = innerPadding.calculateTopPadding(),
                    bottom = innerPadding.calculateBottomPadding()
                )
            )
        ) {

        }
    }
}