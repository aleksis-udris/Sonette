package com.arcrevisor.sonette.ui.utils

import android.graphics.Bitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toPixelMap

fun ImageBitmap.isPredominantlyWhiteSafe(
    whiteLuminanceThreshold: Float = 0.7f,
    requiredWhiteRatio: Float = 0.6f,
    step: Int = 8
): Boolean {
    // Convert hardware bitmaps to software ARGB_8888 so pixel reading never fails on first load
    val androidBitmap = this.asAndroidBitmap()
    val readableBitmap = if (androidBitmap.config == Bitmap.Config.HARDWARE) {
        androidBitmap.copy(Bitmap.Config.ARGB_8888, false).asImageBitmap()
    } else {
        this
    }

    val pixelMap = readableBitmap.toPixelMap()
    var whitePixels = 0
    var totalSampled = 0

    for (x in 0 until pixelMap.width step step) {
        for (y in 0 until pixelMap.height step step) {
            if (pixelMap[x, y].luminance() >= whiteLuminanceThreshold) {
                whitePixels++
            }
            totalSampled++
        }
    }

    if (totalSampled == 0) return false
    return (whitePixels.toFloat() / totalSampled) >= requiredWhiteRatio
}