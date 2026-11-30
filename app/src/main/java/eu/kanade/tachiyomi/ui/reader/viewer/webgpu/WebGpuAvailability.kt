package eu.kanade.tachiyomi.ui.reader.viewer.webgpu

import androidx.webgpu.BackendType
import ca.mpreg.webgpuviewer.renderer.WebGpuRenderer

/**
 * WebGPU may hand out a no-op "Null" adapter when no real GPU is usable. It passes the
 * renderer's initialization but cannot configure a surface, leaving every frame blank.
 */
internal fun isWebGpuRendererAvailable(): Boolean =
    WebGpuRenderer.isAvailable &&
        runCatching {
            WebGpuRenderer.adapter.getInfo().let { info ->
                isUsableAdapter(info.backendType, info.description)
            }
        }.getOrDefault(false)

fun isUsableAdapter(backendType: Int, description: String): Boolean =
    backendType != BackendType.Null &&
        !description.contains("null backend", ignoreCase = true)
