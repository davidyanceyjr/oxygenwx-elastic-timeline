package com.oxygen.weather.timeline.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import android.util.LruCache
import com.oxygen.weather.timeline.BuildConfig
import com.oxygen.weather.timeline.R
import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import kotlin.coroutines.coroutineContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext

/** Cancellable CPU-light rendering for the shared First City and Urban Park Moon cue. */
internal class LunarPhaseBitmapRenderer(
    context: Context,
    private val urbanParkMaster: Boolean = false,
) {
    private val appContext = context.applicationContext
    private var bitmapCache: LruCache<LunarPhaseRenderKey, Bitmap>? = null
    private var master: Bitmap? = null
    private var urbanParkLitMaster: Bitmap? = null
    private var rasterizer: LunarPhaseCpuRasterizer? = null
    private var outputPixels: IntArray? = null
    private var displayedBitmap: Bitmap? = null
    private var peakRetainedBitmapBytes = 0L

    suspend fun render(state: LunarAstronomicalState): Bitmap = withContext(Dispatchers.Default) {
        val workerContext = coroutineContext
        synchronized(this@LunarPhaseBitmapRenderer) {
            workerContext.ensureActive()
            ensureInitialized()
            val key = LunarPhaseRenderKey.from(state)
            bitmapCache?.get(key)?.let { return@synchronized it }

            val output = requireNotNull(outputPixels)
            requireNotNull(rasterizer).render(state, output, workerContext)
            workerContext.ensureActive()
            val bitmap = Bitmap.createBitmap(RENDER_SIZE, RENDER_SIZE, Bitmap.Config.ARGB_8888)
            try {
                recordPeak(retainedBitmapBytes() + bitmap.allocationByteCount)
                bitmap.setPixels(output, 0, RENDER_SIZE, 0, 0, RENDER_SIZE, RENDER_SIZE)
                workerContext.ensureActive()
                requireNotNull(bitmapCache).put(key, bitmap)
                recordPeak(retainedBitmapBytes())
                bitmap
            } catch (failure: Throwable) {
                if (!isCached(bitmap) && !bitmap.isRecycled) bitmap.recycle()
                throw failure
            }
        }
    }

    /** The current Compose image may outlive its LRU entry until the replacement is drawn. */
    @Synchronized
    fun markDisplayed(bitmap: Bitmap) {
        val previous = displayedBitmap
        displayedBitmap = bitmap
        if (previous != null && previous !== bitmap && !isCached(previous) && !previous.isRecycled) {
            previous.recycle()
        }
        recordPeak(retainedBitmapBytes())
    }

    @Synchronized
    fun clearDisplayed() {
        val previous = displayedBitmap ?: return
        displayedBitmap = null
        if (!isCached(previous) && !previous.isRecycled) previous.recycle()
    }

    @Synchronized
    fun retainedBitmapBytes(): Long {
        val cachedBytes = (bitmapCache?.size() ?: 0).toLong()
        val masterBytes = ((master?.allocationByteCount ?: 0) +
            (urbanParkLitMaster?.allocationByteCount ?: 0)).toLong()
        val displayedBytes = displayedBitmap?.takeIf { !isCached(it) }
            ?.let { it.allocationByteCount.toLong() } ?: 0L
        return cachedBytes + masterBytes + displayedBytes
    }

    @Synchronized
    fun peakRetainedBitmapBytes(): Long = peakRetainedBitmapBytes

    @Synchronized
    fun release() {
        if (BuildConfig.DEBUG) {
            Log.d(TAG, "release peak_retained_bitmap_bytes=$peakRetainedBitmapBytes")
        }
        bitmapCache?.evictAll()
        bitmapCache = null
        val displayed = displayedBitmap
        displayedBitmap = null
        if (displayed != null && !displayed.isRecycled) displayed.recycle()
        master?.takeIf { it !== displayed }?.let { if (!it.isRecycled) it.recycle() }
        urbanParkLitMaster?.takeIf { it !== displayed && it !== master }
            ?.let { if (!it.isRecycled) it.recycle() }
        master = null
        urbanParkLitMaster = null
        rasterizer = null
        outputPixels = null
        peakRetainedBitmapBytes = 0L
    }

    private fun ensureInitialized() {
        if (bitmapCache != null) return
        val decoded = decodeMaster(
            R.drawable.moon_surface_neutral,
            "OX-LUN.3 neutral Moon master",
        )
        val litDecoded = if (urbanParkMaster) {
            decodeMaster(
                R.drawable.moon_surface_urban_park,
                "OX-LUN.10 Urban Park Moon master",
            )
        } else {
            decoded
        }
        val scaledMaster = Bitmap.createScaledBitmap(decoded, RENDER_SIZE, RENDER_SIZE, true)
        val scaledLitMaster = if (litDecoded === decoded) {
            scaledMaster
        } else {
            Bitmap.createScaledBitmap(litDecoded, RENDER_SIZE, RENDER_SIZE, true)
        }
        val pixels = IntArray(RENDER_SIZE * RENDER_SIZE)
        val litPixels = IntArray(RENDER_SIZE * RENDER_SIZE)
        scaledMaster.getPixels(pixels, 0, RENDER_SIZE, 0, 0, RENDER_SIZE, RENDER_SIZE)
        scaledLitMaster.getPixels(litPixels, 0, RENDER_SIZE, 0, 0, RENDER_SIZE, RENDER_SIZE)
        if (scaledMaster !== decoded) scaledMaster.recycle()
        if (scaledLitMaster !== litDecoded && scaledLitMaster !== scaledMaster) scaledLitMaster.recycle()
        master = decoded
        urbanParkLitMaster = litDecoded.takeIf { it !== decoded }
        outputPixels = IntArray(pixels.size)
        rasterizer = LunarPhaseCpuRasterizer(RENDER_SIZE, RENDER_SIZE, pixels, litPixels)
        bitmapCache = object : LruCache<LunarPhaseRenderKey, Bitmap>(CACHE_BYTES) {
            override fun sizeOf(key: LunarPhaseRenderKey, value: Bitmap): Int = value.allocationByteCount

            override fun entryRemoved(
                evicted: Boolean,
                key: LunarPhaseRenderKey,
                oldValue: Bitmap,
                newValue: Bitmap?,
            ) {
                if (oldValue !== newValue && oldValue !== displayedBitmap && !oldValue.isRecycled) {
                    oldValue.recycle()
                }
            }
        }
        recordPeak(retainedBitmapBytes())
    }

    private fun decodeMaster(resourceId: Int, description: String): Bitmap {
        val decoded = appContext.resources.openRawResource(resourceId).use { input ->
            BitmapFactory.decodeStream(
                input,
                null,
                BitmapFactory.Options().apply {
                    inPreferredConfig = Bitmap.Config.ARGB_8888
                    inScaled = false
                },
            )
        } ?: error("Could not decode the $description")
        require(decoded.width == MASTER_SIZE && decoded.height == MASTER_SIZE) {
            "Expected the ${MASTER_SIZE}x${MASTER_SIZE} $description, got ${decoded.width}x${decoded.height}"
        }
        return decoded
    }

    private fun isCached(bitmap: Bitmap): Boolean =
        bitmapCache?.snapshot()?.values?.any { it === bitmap } == true

    private fun recordPeak(bytes: Long) {
        val previousPeak = peakRetainedBitmapBytes
        peakRetainedBitmapBytes = maxOf(peakRetainedBitmapBytes, bytes)
        check(peakRetainedBitmapBytes <= MAX_RETAINED_BITMAP_BYTES) {
            "Lunar renderer exceeded its approved 8 MiB retained-bitmap budget: $peakRetainedBitmapBytes"
        }
        if (BuildConfig.DEBUG && peakRetainedBitmapBytes > previousPeak) {
            Log.d(TAG, "peak_retained_bitmap_bytes=$peakRetainedBitmapBytes")
        }
    }

    private companion object {
        const val TAG = "LunarPhaseRenderer"
        const val MASTER_SIZE = 512
        const val RENDER_SIZE = 256
        const val CACHE_BYTES = 5 * 1024 * 1024
        const val MAX_RETAINED_BITMAP_BYTES = 8L * 1024L * 1024L
    }
}
