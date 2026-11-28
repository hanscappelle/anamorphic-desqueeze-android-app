package be.hcpl.android.photofilters

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class SocialCropTest {
    @Test
    fun landscapeCropsAreCenteredForEachPreset() {
        assertEquals(CropBounds(656, 0, 607, 1080), calculateCropBounds(1920, 1080, SocialCropPreset.PORTRAIT_9_16))
        assertEquals(CropBounds(528, 0, 864, 1080), calculateCropBounds(1920, 1080, SocialCropPreset.PORTRAIT_4_5))
        assertEquals(CropBounds(600, 0, 720, 1080), calculateCropBounds(1920, 1080, SocialCropPreset.PORTRAIT_2_3))
        assertEquals(CropBounds(420, 0, 1080, 1080), calculateCropBounds(1920, 1080, SocialCropPreset.SQUARE_1_1))
        assertEquals(CropBounds(240, 0, 1440, 1080), calculateCropBounds(1920, 1080, SocialCropPreset.LANDSCAPE_4_3))
        assertEquals(CropBounds(150, 0, 1620, 1080), calculateCropBounds(1920, 1080, SocialCropPreset.LANDSCAPE_3_2))
        assertEquals(CropBounds(0, 0, 1920, 1080), calculateCropBounds(1920, 1080, SocialCropPreset.LANDSCAPE_16_9))
    }

    @Test
    fun portraitCropsHeightWhenSourceIsNarrowerThanTarget() {
        assertEquals(CropBounds(0, 285, 1080, 1350), calculateCropBounds(1080, 1920, SocialCropPreset.PORTRAIT_4_5))
        assertEquals(CropBounds(0, 150, 1080, 1620), calculateCropBounds(1080, 1920, SocialCropPreset.PORTRAIT_2_3))
        assertEquals(CropBounds(0, 420, 1080, 1080), calculateCropBounds(1080, 1920, SocialCropPreset.SQUARE_1_1))
        assertEquals(CropBounds(0, 0, 1080, 1920), calculateCropBounds(1080, 1920, SocialCropPreset.PORTRAIT_9_16))
        assertEquals(CropBounds(0, 555, 1080, 810), calculateCropBounds(1080, 1920, SocialCropPreset.LANDSCAPE_4_3))
        assertEquals(CropBounds(0, 600, 1080, 720), calculateCropBounds(1080, 1920, SocialCropPreset.LANDSCAPE_3_2))
        assertEquals(CropBounds(0, 656, 1080, 607), calculateCropBounds(1080, 1920, SocialCropPreset.LANDSCAPE_16_9))
    }

    @Test
    fun handlesOddAndVerySmallDimensions() {
        assertEquals(CropBounds(2, 0, 5, 9), calculateCropBounds(10, 9, SocialCropPreset.PORTRAIT_9_16))
        assertEquals(CropBounds(0, 0, 1, 1), calculateCropBounds(1, 1, SocialCropPreset.PORTRAIT_9_16))
        assertThrows(IllegalArgumentException::class.java) {
            calculateCropBounds(0, 10, SocialCropPreset.SQUARE_1_1)
        }
    }
}
