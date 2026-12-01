package com.arcrevisor.sonette.ui.theme

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import coil3.imageLoader
import coil3.request.ImageRequest
import coil3.request.SuccessResult
import coil3.request.allowHardware
import coil3.toBitmap
import com.materialkolor.DynamicMaterialTheme
import com.materialkolor.PaletteStyle
import com.materialkolor.ktx.rememberThemeColor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun loadImageBitmapFromUrl(
    context: Context,
    imageUrl: String?
): ImageBitmap? = withContext(Dispatchers.IO) {
    if (imageUrl.isNullOrBlank()) return@withContext null

    try {
        val request = ImageRequest.Builder(context)
            .data(imageUrl)
            .size(128) // Small size makes theme generation instant
            .allowHardware(false) // Required so SonetteTheme can read pixels
            .build()

        val result = context.imageLoader.execute(request)
        (result as? SuccessResult)?.image?.toBitmap()?.asImageBitmap()
    } catch (e: Exception) {
        throw RuntimeException("Failed to load image from URL: $imageUrl", e)
    }
}

@Composable
fun SonetteTheme(
    image: ImageBitmap,
    content: @Composable () -> Unit,
    overrideDarkTheme: Boolean? = null,
    typo: Typography = MaterialTheme.typography,
    style: PaletteStyle = PaletteStyle.Neutral,
    ) {
    val seedColor = rememberThemeColor(image, fallback = Color.Red)

    val darkTheme = isSystemInDarkTheme()

    DynamicMaterialTheme(
        seedColor = seedColor,
        typography = typo,
        useDarkTheme = overrideDarkTheme ?: darkTheme,
        animate = true,
        content = content,
        style = style,
    )
}