package be.hcpl.android.photofilters

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class ImagePaddingTest {
    @Test
    fun padsEitherAxisWithoutCropping() {
        assertEquals(PaddingBounds(420, 0, 1920, 1920), calculatePaddingBounds(1080, 1920, 1.0))
        assertEquals(PaddingBounds(0, 420, 1920, 1920), calculatePaddingBounds(1920, 1080, 1.0))
        assertEquals(PaddingBounds(0, 0, 1920, 1080), calculatePaddingBounds(1920, 1080, 16.0 / 9.0))
    }

    @Test
    fun handlesOddDimensionsAndInvalidInputs() {
        assertEquals(PaddingBounds(0, 2, 10, 10), calculatePaddingBounds(10, 5, 1.0))
        assertThrows(IllegalArgumentException::class.java) { calculatePaddingBounds(0, 10, 1.0) }
        assertThrows(IllegalArgumentException::class.java) { calculatePaddingBounds(10, 10, Double.NaN) }
        assertThrows(IllegalArgumentException::class.java) { calculatePaddingBounds(10, 10, Double.MIN_VALUE) }
    }
}