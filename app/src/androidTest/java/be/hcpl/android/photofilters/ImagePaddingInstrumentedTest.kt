package be.hcpl.android.photofilters

import android.graphics.Bitmap
import android.graphics.Color
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ImagePaddingInstrumentedTest {
    @Test
    fun addsBlackSideBarsWithoutChangingImage() {
        val source = Bitmap.createBitmap(2, 4, Bitmap.Config.ARGB_8888)
        source.eraseColor(Color.RED)
        val output = padImage(source, 1.0, PaddingColor.BLACK)
        try {
            assertEquals(4, output.width)
            assertEquals(4, output.height)
            assertEquals(Color.BLACK, output.getPixel(0, 2))
            assertEquals(Color.RED, output.getPixel(1, 2))
            assertEquals(Color.RED, output.getPixel(2, 2))
            assertEquals(Color.BLACK, output.getPixel(3, 2))
        } finally {
            output.recycle()
            source.recycle()
        }
    }

    @Test
    fun addsWhiteTopAndBottomBarsWithoutChangingImage() {
        val source = Bitmap.createBitmap(4, 2, Bitmap.Config.ARGB_8888)
        source.eraseColor(Color.BLUE)
        val output = padImage(source, 1.0, PaddingColor.WHITE)
        try {
            assertEquals(4, output.width)
            assertEquals(4, output.height)
            assertEquals(Color.WHITE, output.getPixel(2, 0))
            assertEquals(Color.BLUE, output.getPixel(2, 1))
            assertEquals(Color.BLUE, output.getPixel(2, 2))
            assertEquals(Color.WHITE, output.getPixel(2, 3))
        } finally {
            output.recycle()
            source.recycle()
        }
    }
}