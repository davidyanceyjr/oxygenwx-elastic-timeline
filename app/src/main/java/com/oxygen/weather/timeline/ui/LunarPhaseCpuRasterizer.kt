package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.LunarPhaseLighting
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.ensureActive
import kotlin.math.sqrt

/** Android-free raster pass for the supersampled render copy of the OX-LUN.3 neutral Moon master. */
internal class LunarPhaseCpuRasterizer(
    private val width: Int,
    private val height: Int,
    private val sourcePixels: IntArray,
    private val litPixels: IntArray = sourcePixels,
) {
    private val normalZ: FloatArray
    private val normalXByColumn: FloatArray
    private val normalYByRow: FloatArray
    private val illuminationLookup = LunarPhaseLighting.makeLookup()

    init {
        require(width > 0 && height > 0 && width == height)
        require(sourcePixels.size == width * height)
        require(litPixels.size == sourcePixels.size)
        val center = width / 2.0
        val radius = width * MASTER_RADIUS_FRACTION
        normalXByColumn = FloatArray(width) { x -> ((x + 0.5 - center) / radius).toFloat() }
        normalYByRow = FloatArray(height) { y -> ((center - (y + 0.5)) / radius).toFloat() }
        normalZ = FloatArray(width * height)
        for (y in 0 until height) {
            val normalY = normalYByRow[y]
            for (x in 0 until width) {
                val normalX = normalXByColumn[x]
                normalZ[y * width + x] = sqrt(
                    (1.0 - normalX * normalX - normalY * normalY).coerceAtLeast(0.0),
                ).toFloat()
            }
        }
    }

    /** Writes one deterministic shaded frame into [outputPixels], retaining every source alpha. */
    fun render(
        state: LunarAstronomicalState,
        outputPixels: IntArray,
        workerContext: CoroutineContext,
    ) {
        require(outputPixels.size == sourcePixels.size)
        val direction = LunarPhaseLighting.direction(state)
        val sunX = direction.sunX.toFloat()
        val sunY = direction.sunY.toFloat()
        val sunZ = direction.sunZ.toFloat()
        for (y in 0 until height) {
            if (y and 7 == 0) workerContext.ensureActive()
            val normalY = normalYByRow[y]
            for (x in 0 until width) {
                val index = y * width + x
                val pixel = sourcePixels[index]
                val alpha = pixel ushr 24
                if (alpha == 0) {
                    outputPixels[index] = 0
                    continue
                }
                val normalX = normalXByColumn[x]
                val cosine = normalX * sunX + normalY * sunY + normalZ[index] * sunZ
                val lookupIndex = (((cosine.coerceIn(-1f, 1f) + 1f) * 0.5f *
                    (illuminationLookup.size - 1)) + 0.5f).toInt()
                val darkSurface = (pixel ushr 16 and 0xff).toFloat()
                val litSurface = (litPixels[index] ushr 16 and 0xff).toFloat()
                val illumination = illuminationLookup[lookupIndex]
                val directFraction = ((illumination - AMBIENT_DARK_FLOOR) /
                    (1f - AMBIENT_DARK_FLOOR)).coerceIn(0f, 1f)
                val value = (darkSurface * illumination +
                    (litSurface - darkSurface) * directFraction + 0.5f)
                    .toInt().coerceIn(0, 255)
                outputPixels[index] = (alpha shl 24) or (value shl 16) or (value shl 8) or value
            }
        }
        workerContext.ensureActive()
    }

    companion object {
        private const val MASTER_RADIUS_FRACTION = 236.0 / 512.0
        private const val AMBIENT_DARK_FLOOR = .055f
    }
}
