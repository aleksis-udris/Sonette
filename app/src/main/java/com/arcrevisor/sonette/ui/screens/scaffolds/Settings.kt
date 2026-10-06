package com.arcrevisor.sonette.ui.screens.scaffolds

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lyrics
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.arcrevisor.sonette.ui.components.IconTextItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    modifier: Modifier,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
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
                .padding(innerPadding)
                .padding(vertical = 16.dp)
        ) {
            IconTextItem(
                modifier = Modifier.fillMaxWidth().height(72.dp),
                iconImage = Icons.Filled.FormatPaint,
                contentDescription = "Theme Icon",
                title = "Appearance",
                subtitle = "Customize the look and feel of the app",
                onClick = {
                    FunctionGoesHere()
                }
            )
            IconTextItem(
                modifier = Modifier.fillMaxWidth().height(72.dp),
                iconImage = Icons.Filled.Lyrics,
                contentDescription = "Lyrics Icon",
                title = "Lyric Behaviour",
                subtitle = "Adjust how & where lyrics are displayed, synchronized",
                onClick = {
                    FunctionGoesHere()
                }
            )
            IconTextItem(
                modifier = Modifier.fillMaxWidth().height(72.dp),
                iconImage = Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = "Sound Icon",
                title = "Playback",
                subtitle = "Change sound settings, bluetooth behaviour and playback behaviour",
                onClick = {
                    FunctionGoesHere()
                }
            )
            IconTextItem(
                modifier = Modifier.fillMaxWidth().height(72.dp),
                iconImage = Icons.Filled.Cloud,
                contentDescription = "Cloud Icon",
                title = "Network",
                subtitle = "Change network settings, download behaviour etc.",
                onClick = {
                    FunctionGoesHere()
                }
            )
            IconTextItem(
                modifier = Modifier.fillMaxWidth().height(72.dp),
                iconImage = Icons.Filled.Info,
                contentDescription = "Information Icon",
                title = "About",
                subtitle = "Information about the app, version, licenses etc.",
                onClick = {
                    FunctionGoesHere()
                }
            )
        }
    }
}

fun FunctionGoesHere() {
    //
}