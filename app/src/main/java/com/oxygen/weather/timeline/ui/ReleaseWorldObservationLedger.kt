package com.oxygen.weather.timeline.ui

import java.util.concurrent.atomic.AtomicLong

internal data class ReleaseWorldObservation(
    val event: String,
    val requestId: Long? = null,
    val requestedPackId: String? = null,
    val pendingPackId: String? = null,
    val packId: String? = null,
    val contentIdentity: String? = null,
    val committedPackId: String? = null,
    val sceneSelectedInstant: String? = null,
    val windPairActive: Boolean? = null,
    val windPairStart: String? = null,
    val windPairEnd: String? = null,
    val windSpeedKph: Double? = null,
    val windFromDegrees: Double? = null,
    val windDisplacementXViewportLengths: Double? = null,
    val windDisplacementYViewportLengths: Double? = null,
    val sceneViewportWidthPx: Int? = null,
    val sceneViewportHeightPx: Int? = null,
    val windSpriteAssetCount: Int? = null,
    val windSpriteInstanceCount: Int? = null,
)

/** A ledger survives observer recreation and is replaced only when the process starts again. */
internal open class ReleaseWorldObservationCounter {
    private val eventSequence = AtomicLong()
    private val requestSequence = AtomicLong()
    private val sourceLoadCalls = AtomicLong()
    private val catalogStorageSaveAttempts = AtomicLong()

    fun nextEventId(): Long = eventSequence.incrementAndGet()
    fun nextRequestId(): Long = requestSequence.incrementAndGet()
    fun currentRequestSequence(): Long = requestSequence.get()
    fun currentEventSequence(): Long = eventSequence.get()
    fun recordSourceLoadAttempt() { sourceLoadCalls.incrementAndGet() }
    fun recordCatalogStorageSaveAttempt() { catalogStorageSaveAttempts.incrementAndGet() }
    fun sourceLoadCalls(): Long = sourceLoadCalls.get()
    fun catalogStorageSaveAttempts(): Long = catalogStorageSaveAttempts.get()
}

/** Process-scoped counters and sequence numbers; reset naturally at process death. */
internal object ReleaseWorldObservationLedger : ReleaseWorldObservationCounter()
