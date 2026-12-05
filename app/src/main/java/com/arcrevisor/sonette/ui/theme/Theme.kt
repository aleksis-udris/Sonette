package com.arcrevisor.sonette.ui.theme

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.scale
import coil3.imageLoader
import coil3.request.ImageRequest
import coil3.request.SuccessResult
import coil3.request.allowHardware
import coil3.toBitmap
import com.materialkolor.DynamicMaterialTheme
import com.materialkolor.PaletteStyle
import com.materialkolor.ktx.themeColor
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
            .size(128)
            .precision(coil3.size.Precision.EXACT)
            .allowHardware(false)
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
    var seedColor by remember { mutableStateOf(Color.Gray) }

    LaunchedEffect(image) {
        seedColor = withContext(Dispatchers.Default) {
            val smallImage = if (image.width > 128 || image.height > 128) {
                image.asAndroidBitmap().scale(128, 128).asImageBitmap()
            } else {
                image
            }
            smallImage.themeColor(fallback = Color.Red)
        }
    }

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

