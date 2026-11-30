package eu.kanade.tachiyomi.ui.reader.viewer.webgpu

import androidx.webgpu.BackendType
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class WebGpuAvailabilityTest {

    @Test
    fun `null backend is not usable`() {
        assertFalse(isUsableAdapter(BackendType.Null, "Null backend"))
    }

    @Test
    fun `real adapters are usable`() {
        assertTrue(isUsableAdapter(BackendType.Vulkan, "PowerVR"))
        assertTrue(isUsableAdapter(BackendType.OpenGL, "SwiftShader"))
    }
}
