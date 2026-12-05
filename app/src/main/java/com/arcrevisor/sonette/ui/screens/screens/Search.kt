package com.arcrevisor.sonette.ui.screens.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.arcrevisor.sonette.models.PlayerViewModel
import com.arcrevisor.sonette.ui.components.SearchField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    innerPadding: PaddingValues,
    modifier: Modifier,
    playerViewModel: PlayerViewModel,
    bottomContentPadding: Dp
) {
    Column(modifier = modifier.fillMaxWidth().padding(top = innerPadding.calculateTopPadding()).padding(bottom = bottomContentPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var query by remember { mutableStateOf("") }
        val focusRequester = remember { FocusRequester() }

        LaunchedEffect(Unit) { focusRequester.requestFocus() }

        SearchField(
            query = query,
            onQueryChange = { query = it },
            onSearch = { /* run search */ },
            focusRequester = focusRequester,
            modifier = modifier.padding(horizontal = 16.dp),
        )
    }
}