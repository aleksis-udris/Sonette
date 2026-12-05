package com.arcrevisor.sonette.ui.theme

import android.content.Context
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.AndroidFont
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontLoadingStrategy
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import android.graphics.Typeface
import androidx.compose.ui.unit.sp
import com.arcrevisor.sonette.R
import kotlin.collections.listOf
import kotlin.collections.map
import android.graphics.fonts.Font as PlatformFont
import android.graphics.fonts.FontFamily as PlatformFontFamily
import android.graphics.fonts.FontStyle as PlatformFontStyle

val CascadiaMonoFontFamily = FontFamily(
    listOf(FontWeight.Normal, FontWeight.Medium, FontWeight.Bold).map { w ->
        Font(
            R.font.cascadia_mono,
            weight = w,
            variationSettings = FontVariation.Settings(w, FontStyle.Normal)
        )
    }
)

private val supportedWeights = listOf(
    FontWeight.Normal,
    FontWeight.Medium,
    FontWeight.SemiBold,
    FontWeight.Bold
)

private class FlexWithCyrillicFont(
    override val weight: FontWeight
) : AndroidFont(
    loadingStrategy = FontLoadingStrategy.Blocking,
    typefaceLoader = FlexWithCyrillicLoader,
    variationSettings = FontVariation.Settings()
) {
    override val style = FontStyle.Normal
}

private object FlexWithCyrillicLoader : AndroidFont.TypefaceLoader {
    override fun loadBlocking(context: Context, font: AndroidFont): Typeface {
        val w = font.weight.weight

        fun family(resId: Int) = PlatformFontFamily.Builder(
            PlatformFont.Builder(context.resources, resId)
                .setWeight(w)
                .setSlant(PlatformFontStyle.FONT_SLANT_UPRIGHT)
                .setFontVariationSettings("'wght' $w")
                .build()
        ).build()

        return Typeface.CustomFallbackBuilder(family(R.font.google_sans_flex))
            .addCustomFallback(family(R.font.google_sans_regular))
            .setStyle(PlatformFontStyle(w, PlatformFontStyle.FONT_SLANT_UPRIGHT))
            .setSystemFallback("sans-serif")
            .build()
    }

    override suspend fun awaitLoad(context: Context, font: AndroidFont): Typeface =
        loadBlocking(context, font)
}

val GoogleSansFlexWithCyrillic = FontFamily(
    supportedWeights.map { FlexWithCyrillicFont(it) }
)

val AppTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Normal,
        fontSize = 57.sp
    ),
    displayMedium = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Normal,
        fontSize = 45.sp
    ),
    displaySmall = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp
    ),

    headlineLarge = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Normal,
        fontSize = 32.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Normal,
        fontSize = 28.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp
    ),

    titleLarge = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp
    ),
    titleMedium = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp
    ),
    titleSmall = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    ),

    bodyLarge = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    bodySmall = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp
    ),

    labelLarge = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    ),
    labelMedium = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp
    ),
    labelSmall = TextStyle(
        fontFamily = GoogleSansFlexWithCyrillic,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp
    )
)