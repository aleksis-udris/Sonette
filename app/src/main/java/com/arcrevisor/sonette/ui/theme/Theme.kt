package com.arcrevisor.sonette.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import com.materialkolor.DynamicMaterialTheme
import com.materialkolor.PaletteStyle
import com.materialkolor.ktx.rememberThemeColor

/*
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(

    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)
*/

@Composable
fun SonetteTheme(image: ImageBitmap,
                 content: @Composable () -> Unit,
                 overrideDarkTheme: Boolean? = null,
                 typo: Typography = MaterialTheme.typography,
                 style: PaletteStyle = PaletteStyle.Neutral, ) {
    val seedColor = rememberThemeColor(image, fallback = Color.Red)
    val darkTheme = isSystemInDarkTheme()

    DynamicMaterialTheme(
        seedColor = seedColor,
        typography = typo,
        useDarkTheme = overrideDarkTheme ?: darkTheme,
        content = content,
        style = style,
    )
}