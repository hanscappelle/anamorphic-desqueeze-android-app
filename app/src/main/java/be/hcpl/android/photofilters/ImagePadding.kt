package be.hcpl.android.photofilters

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import kotlin.math.ceil

enum class PaddingColor { BLACK, WHITE }

internal data class PaddingBounds(val left: Int, val top: Int, val width: Int, val height: Int)

internal fun calculatePaddingBounds(width: Int, height: Int, ratio: Double): PaddingBounds {
    require(width > 0 && height > 0 && ratio.isFinite() && ratio > 0.0)
    if (width.toDouble() / height == ratio) return PaddingBounds(0, 0, width, height)
    val targetWidth: Double
    val targetHeight: Double
    if (width.toDouble() / height < ratio) {
        targetWidth = ceil(height.toDouble() * ratio)
        targetHeight = height.toDouble()
    } else {
        targetWidth = width.toDouble()
        targetHeight = ceil(width.toDouble() / ratio)
    }
    require(targetWidth <= Int.MAX_VALUE && targetHeight <= Int.MAX_VALUE)
    val outputWidth = targetWidth.toInt()
    val outputHeight = targetHeight.toInt()
    return PaddingBounds((outputWidth - width) / 2, (outputHeight - height) / 2, outputWidth, outputHeight)
}

internal fun padImage(bitmap: Bitmap, ratio: Double, color: PaddingColor): Bitmap {
    val bounds = calculatePaddingBounds(bitmap.width, bitmap.height, ratio)
    val output = Bitmap.createBitmap(bounds.width, bounds.height, Bitmap.Config.ARGB_8888)
    Canvas(output).apply {
        drawColor(if (color == PaddingColor.BLACK) Color.BLACK else Color.WHITE)
        drawBitmap(bitmap, bounds.left.toFloat(), bounds.top.toFloat(), null)
    }
    return output
}