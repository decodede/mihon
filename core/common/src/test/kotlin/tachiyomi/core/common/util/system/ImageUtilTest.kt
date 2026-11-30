package tachiyomi.core.common.util.system

import okio.Buffer
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ImageUtilTest {

    @Test
    fun `detects avif header`() {
        assertTrue(ImageUtil.isAvif(Buffer().write(byteArrayOf(0, 0, 0, 24) + "ftypavis".toByteArray())))
        assertTrue(ImageUtil.isAvif(Buffer().write(byteArrayOf(0, 0, 0, 24) + "ftypavif".toByteArray())))
    }

    @Test
    fun `rejects other headers`() {
        assertFalse(ImageUtil.isAvif(Buffer().write(byteArrayOf(0, 0, 0, 24) + "ftypjpeg".toByteArray())))
    }
}
