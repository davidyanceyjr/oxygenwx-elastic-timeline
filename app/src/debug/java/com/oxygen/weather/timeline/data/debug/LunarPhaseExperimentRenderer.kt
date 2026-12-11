package com.oxygen.weather.timeline.data.debug

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import com.oxygen.weather.timeline.R
import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import java.io.File
import java.util.zip.ZipFile
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.coroutineContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext

internal enum class LunarPhaseCandidate(val label: String, val frameCount: Int) {
    PNG_64("PNG 64", 64),
    PNG_128("PNG 128", 128),
    CPU("CPU light", 0),
}

internal data class LunarPhaseRender(
    val bitmap: Bitmap,
    val rotationDegrees: Float,
    val frameIndex: Int,
    val retainedBitmapBytes: Long,
    val peakRetainedBitmapBytes: Long,
)

/** Asset decoder and bounded bitmap cache. This class is only packaged in debug builds. */
internal class LunarPhaseExperimentRenderer(private val context: Context) {
    private var activeCandidate: LunarPhaseCandidate? = null
    private var archive: ZipFile? = null
    private var bitmapCache: LruCache<Int, Bitmap>? = null
    private var master: Bitmap? = null
    private var masterPixels: IntArray? = null
    private var normalZ: FloatArray? = null
    private var normalXByColumn: FloatArray? = null
    private var normalYByRow: FloatArray? = null
    private var outputPixels: IntArray? = null
    private var displayedBitmap: Bitmap? = null
    private var peakBytes = 0L

    suspend fun render(
        candidate: LunarPhaseCandidate,
        stateIndex: Int,
        state: LunarAstronomicalState,
    ): LunarPhaseRender = withContext(Dispatchers.Default) {
        val callerContext = coroutineContext
        synchronized(this@LunarPhaseExperimentRenderer) {
            select(candidate)
            val frameIndex: Int
            val bitmap = when (candidate) {
                LunarPhaseCandidate.PNG_64, LunarPhaseCandidate.PNG_128 -> {
                    frameIndex = LunarPhaseExperimentMath.sequenceFrameIndex(state.phaseCycleFraction, candidate.frameCount)
                    cachedBitmap(frameIndex) ?: decodePhase(candidate, frameIndex).also { cacheBitmap(frameIndex, it) }
                }
                LunarPhaseCandidate.CPU -> {
                    frameIndex = stateIndex
                    cachedBitmap(frameIndex) ?: renderCpu(state, callerContext).also { cacheBitmap(frameIndex, it) }
                }
            }
            val retained = retainedBytes()
            peakBytes = maxOf(peakBytes, retained)
            LunarPhaseRender(
                bitmap = bitmap,
                rotationDegrees = if (candidate == LunarPhaseCandidate.CPU) 0f
                else LunarPhaseExperimentMath.sequenceRotationDegrees(state),
                frameIndex = frameIndex,
                retainedBitmapBytes = retained,
                peakRetainedBitmapBytes = peakBytes,
            )
        }
    }

    @Synchronized
    fun release() {
        bitmapCache?.evictAll()
        bitmapCache = null
        archive?.close()
        archive = null
        master?.recycle()
        master = null
        masterPixels = null
        normalZ = null
        normalXByColumn = null
        normalYByRow = null
        outputPixels = null
        activeCandidate = null
        peakBytes = 0L
    }

    @Synchronized
    fun markDisplayed(bitmap: Bitmap) {
        displayedBitmap = bitmap
    }

    private fun select(candidate: LunarPhaseCandidate) {
        if (activeCandidate == candidate) return
        release()
        activeCandidate = candidate
        bitmapCache = object : LruCache<Int, Bitmap>(CACHE_BYTES) {
            override fun sizeOf(key: Int, value: Bitmap): Int = value.allocationByteCount

            override fun entryRemoved(evicted: Boolean, key: Int, oldValue: Bitmap, newValue: Bitmap?) {
                if (oldValue !== newValue && oldValue !== displayedBitmap && !oldValue.isRecycled) {
                    oldValue.recycle()
                }
            }
        }
        if (candidate == LunarPhaseCandidate.CPU) {
            master = context.resources.openRawResource(MOON_MASTER).use { input ->
                BitmapFactory.decodeStream(
                    input,
                    null,
                    BitmapFactory.Options().apply {
                        inPreferredConfig = Bitmap.Config.ARGB_8888
                        inScaled = false
                    },
                )
            } ?: error("Could not decode the OX-LUN.3 neutral Moon master")
            val source = requireNotNull(master)
            val size = source.width
            val pixels = IntArray(size * size)
            val depths = FloatArray(size * size)
            val horizontalNormals = FloatArray(size)
            val verticalNormals = FloatArray(size)
            val center = size / 2.0
            val radius = 236.0
            for (x in 0 until size) {
                horizontalNormals[x] = ((x + 0.5 - center) / radius).toFloat()
            }
            source.getPixels(pixels, 0, size, 0, 0, size, size)
            for (y in 0 until size) {
                val normalY = (center - (y + 0.5)) / radius
                verticalNormals[y] = normalY.toFloat()
                for (x in 0 until size) {
                    val normalX = horizontalNormals[x].toDouble()
                    depths[y * size + x] = kotlin.math.sqrt(
                        (1.0 - normalX * normalX - normalY * normalY).coerceAtLeast(0.0),
                    ).toFloat()
                }
            }
            masterPixels = pixels
            normalZ = depths
            normalXByColumn = horizontalNormals
            normalYByRow = verticalNormals
            outputPixels = IntArray(size * size)
        } else {
            archive = ZipFile(archiveFile(candidate))
        }
        peakBytes = retainedBytes()
    }

    private fun cachedBitmap(key: Int): Bitmap? = bitmapCache?.get(key)

    private fun cacheBitmap(key: Int, bitmap: Bitmap): Bitmap {
        bitmapCache?.put(key, bitmap)
        peakBytes = maxOf(peakBytes, retainedBytes())
        return bitmap
    }

    private fun decodePhase(candidate: LunarPhaseCandidate, frameIndex: Int): Bitmap {
        val zip = requireNotNull(archive)
        val entry = zip.getEntry("frame_${frameIndex.toString().padStart(3, '0')}.png")
            ?: error("Missing ${candidate.frameCount}-phase frame $frameIndex")
        return zip.getInputStream(entry).use { input ->
            BitmapFactory.decodeStream(
                input,
                null,
                BitmapFactory.Options().apply {
                    inPreferredConfig = Bitmap.Config.ARGB_8888
                    inScaled = false
                },
            ) ?: error("Could not decode ${candidate.label} frame $frameIndex")
        }
    }

    private fun renderCpu(state: LunarAstronomicalState, callerContext: CoroutineContext): Bitmap {
        val source = requireNotNull(master)
        val size = source.width
        val input = requireNotNull(masterPixels)
        val depths = requireNotNull(normalZ)
        val horizontalNormals = requireNotNull(normalXByColumn)
        val verticalNormals = requireNotNull(normalYByRow)
        val output = requireNotNull(outputPixels)
        val direction = LunarPhaseExperimentMath.illuminationDirection(state)
        val sunX = direction.sunX.toFloat()
        val sunY = direction.sunY.toFloat()
        val sunZ = direction.sunZ.toFloat()
        val lookup = ILLUMINATION_LOOKUP
        for (y in 0 until size) {
            if (y and 7 == 0) callerContext.ensureActive()
            val normalY = verticalNormals[y]
            for (x in 0 until size) {
                val index = y * size + x
                val pixel = input[index]
                val alpha = pixel ushr 24
                if (alpha == 0) {
                    output[index] = 0
                    continue
                }
                val normalX = horizontalNormals[x]
                val cosine = normalX * sunX + normalY * sunY + depths[index] * sunZ
                val lightIndex = (((cosine.coerceIn(-1f, 1f) + 1f) * 0.5f * (lookup.size - 1)) + 0.5f).toInt()
                val value = ((pixel ushr 16 and 0xff) * lookup[lightIndex] + 0.5f).toInt().coerceIn(0, 255)
                output[index] = (alpha shl 24) or (value shl 16) or (value shl 8) or value
            }
        }
        callerContext.ensureActive()
        return Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888).also {
            it.setPixels(output, 0, size, 0, 0, size, size)
        }
    }

    private fun retainedBytes(): Long =
        (bitmapCache?.size() ?: 0).toLong() + (master?.allocationByteCount ?: 0)

    private fun archiveFile(candidate: LunarPhaseCandidate): File {
        val assetName = when (candidate) {
            LunarPhaseCandidate.PNG_64 -> "lunar-phase-sequence-64.zip"
            LunarPhaseCandidate.PNG_128 -> "lunar-phase-sequence-128.zip"
            LunarPhaseCandidate.CPU -> error("CPU candidate has no PNG archive")
        }
        val file = File(context.cacheDir, assetName)
        if (!file.isFile || file.length() == 0L) {
            context.assets.open(assetName).use { input -> file.outputStream().use(input::copyTo) }
        }
        return file
    }

    companion object {
        private const val CACHE_BYTES = 5 * 1024 * 1024
        private val MOON_MASTER: Int = R.drawable.moon_surface_neutral
        private val ILLUMINATION_LOOKUP = LunarPhaseExperimentMath.makeIlluminationLookup()
    }
}
