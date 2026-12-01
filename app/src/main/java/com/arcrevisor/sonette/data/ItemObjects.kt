package com.arcrevisor.sonette.data

import androidx.annotation.DrawableRes
import com.arcrevisor.sonette.chosenImage

data class SongItem(
    val id: String,
    val imageUri: String?,
    val title: String,
    val subtitle: String,
    val onClick: () -> Unit
)

data class ArtistItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
    val onClick: () -> Unit = { chosenImage = imageResId }
)

data class ReleaseItem(
    val id: Int,
    @param:DrawableRes val imageResId: Int,
    val title: String,
    val subtitle: String,
    val onClick: () -> Unit = { chosenImage = imageResId }
)