package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeAvailability
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeCompatibility
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeRegistration
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeId
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeOrigin
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeValidity
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeVersion
import com.oxygen.weather.timeline.data.scenepack.ScenePackAssetReference
import com.oxygen.weather.timeline.data.scenepack.ScenePackBounds
import com.oxygen.weather.timeline.data.scenepack.ScenePackCanvas
import com.oxygen.weather.timeline.data.scenepack.ScenePackManifestV3
import com.oxygen.weather.timeline.data.scenepack.ScenePackPlaneBinding
import com.oxygen.weather.timeline.data.scenepack.ScenePackPlaneRole
import com.oxygen.weather.timeline.data.scenepack.ScenePackReceiver
import com.oxygen.weather.timeline.data.scenepack.ScenePackSkyProfile
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationV3
import java.util.ArrayDeque
import java.util.concurrent.atomic.AtomicInteger
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WorldPackCandidateTest {
    private val registration = AppOwnedThemeRegistration(
        packId = "registered-park-v3",
        version = InstalledThemeVersion("opaque-rev-7"),
        displayName = "Registered Park",
        compatibility = AppOwnedThemeCompatibility.COMPATIBLE,
        availability = AppOwnedThemeAvailability.ENABLED,
    )
    private val entry = InstalledThemeCatalogEntry(
        id = InstalledThemeId(registration.packId),
        version = registration.version,
        displayName = registration.displayName,
        origin = InstalledThemeOrigin.APP_OWNED,
        validity = InstalledThemeValidity.COMPATIBLE,
    )

    @Test
    fun fixtureAndMaximumAccountingUseCheckedLongArithmetic() {
        val paths = listOf("background.png", "middle.png", "foreground.png", "receiver.png")
        val fixtureSizes = mapOf(
            paths[0] to 1_000_000L,
            paths[1] to 1_000_000L,
            paths[2] to 1_000_000L,
            paths[3] to 916_742L,
        )
        val fixtureDimensions = paths.associateWith { 887 to 1774 }
        val fixture = WorldPackMemoryPolicy.estimate(
            oldRetainedDecodedBytes = 25_176_608L,
            encodedSizesByPath = fixtureSizes,
            dimensionsByPath = fixtureDimensions,
        )
        assertNotNull(fixture)
        assertEquals(3_916_742L, fixture!!.encodedBytesTotal)
        assertEquals(25_176_608L, fixture.estimatedDecodedBytesTotal)
        assertEquals(6_294_152L, fixture.decodeScratchReserveBytes)
        assertEquals(65_529_428L, fixture.accountedPeakBytes)

        val maxSizes = paths.associateWith { WorldPackMemoryPolicy.MAX_ENCODED_RESOURCE_BYTES }
        val maxDimensions = paths.associateWith { 2048 to 1024 }
        val maximum = WorldPackMemoryPolicy.estimate(
            oldRetainedDecodedBytes = WorldPackMemoryPolicy.MAX_DECODED_CANDIDATE_BYTES,
            encodedSizesByPath = maxSizes,
            dimensionsByPath = maxDimensions,
        )
        assertNotNull(maximum)
        assertEquals(93_323_264L, maximum!!.accountedPeakBytes)
        assertEquals(59_768_832L, WorldPackMemoryPolicy.maximumLedger())
        assertNull(WorldPackMemoryPolicy.checkedAdd(Long.MAX_VALUE, 1L))
        assertNull(WorldPackMemoryPolicy.checkedMultiply(Long.MAX_VALUE, 4L))
        assertNull(WorldPackMemoryPolicy.checkedAdd(-1L, 4L))
    }

    @Test
    fun resolverSizeMetadataIsReadOnlyAndDoesNotReplaceTheSingleByteCopy() {
        val encoded = references().associate { it.path to ByteArray(16) { 7 } }
        val generation = ScenePackCurrentGenerationV3(
            registration = registration,
            manifest = manifest(),
            manifestBytes = byteArrayOf(1, 2, 3),
            contentIdentity = identity(),
            resourcesByPath = encoded,
        )
        val sizes = generation.resourceByteCountsByPath
        assertEquals(mapOf("world/background.png" to 16L, "world/middle.png" to 16L,
            "world/foreground.png" to 16L, "world/receiver.png" to 16L), sizes)
        try {
            @Suppress("UNCHECKED_CAST")
            (sizes as MutableMap<String, Long>)["world/background.png"] = 99L
            throw AssertionError("Size metadata unexpectedly allowed mutation")
        } catch (_: UnsupportedOperationException) {
            // The resolver publishes only immutable metadata.
        }

        val firstCopy = generation.resourcesByPath
        firstCopy.getValue("world/background.png")[0] = 99
        assertEquals(7.toByte(), generation.resourcesByPath.getValue("world/background.png")[0])
        assertEquals(16L, generation.resourceByteCountsByPath.getValue("world/background.png"))
    }

    @Test
    fun rejectsMismatchedAndOversizedEncodedOrDecodedResourceSets() {
        val paths = listOf("background.png", "middle.png", "foreground.png", "receiver.png")
        val dimensions = paths.associateWith { 887 to 1774 }
        assertNull(
            WorldPackMemoryPolicy.estimate(
                oldRetainedDecodedBytes = 0L,
                encodedSizesByPath = paths.associateWith { WorldPackMemoryPolicy.MAX_ENCODED_RESOURCE_BYTES + 1L },
                dimensionsByPath = dimensions,
            ),
        )
        assertNull(
            WorldPackMemoryPolicy.estimate(
                oldRetainedDecodedBytes = 0L,
                encodedSizesByPath = paths.associateWith { 100L },
                dimensionsByPath = dimensions + (paths.last() to (2049 to 1)),
            ),
        )
        assertNull(
            WorldPackMemoryPolicy.estimate(
                oldRetainedDecodedBytes = -1L,
                encodedSizesByPath = paths.associateWith { 100L },
                dimensionsByPath = dimensions,
            ),
        )
        assertNull(
            WorldPackMemoryPolicy.actualPeak(
                oldRetainedDecodedBytes = 0L,
                encodedBytesTotal = 400L,
                actualDecodedBytesByPath = paths.associateWith {
                    WorldPackMemoryPolicy.MAX_DECODED_RESOURCE_BYTES + 1L
                },
            ),
        )
        assertNull(
            WorldPackMemoryPolicy.actualPeak(
                oldRetainedDecodedBytes = 0L,
                encodedBytesTotal = 400L,
                actualDecodedBytesByPath = (paths + "fifth.png").associateWith { 100L },
            ),
        )
        assertNull(
            WorldPackMemoryPolicy.estimate(
                oldRetainedDecodedBytes = 0L,
                encodedSizesByPath = paths.dropLast(1).associateWith { 100L },
                dimensionsByPath = dimensions,
            ),
        )
    }

    @Test
    fun snapshotsExactRegistrationAndOptionalSkyDisposition() {
        val mutableReferences = references().toMutableList()
        val mutablePlanes = planeBindings().toMutableList()
        val manifest = manifest(
            assetReferences = mutableReferences,
            planes = mutablePlanes,
            optionalCapabilities = mutableListOf(WORLD_SKY_CAPABILITY),
            skyProfile = ScenePackSkyProfile(-0x1, -0x2),
        )
        val accepted = WorldPackDefinitionAdmission.snapshot(entry, registration, manifest, identity())
        assertNotNull(accepted)
        assertEquals(WorldPackSkyDisposition.PRESENT, accepted!!.skyDisposition)
        mutableReferences.clear()
        mutablePlanes.clear()
        assertEquals(4, accepted.resources.size)
        assertEquals(3, accepted.planesByRole.size)

        assertNull(
            WorldPackDefinitionAdmission.snapshot(
                entry.copy(validity = InstalledThemeValidity.DISABLED), registration, manifest, identity(),
            ),
        )
        assertNull(
            WorldPackDefinitionAdmission.snapshot(
                entry,
                registration.copy(availability = AppOwnedThemeAvailability.DISABLED),
                manifest,
                identity(),
            ),
        )
        assertNull(
            WorldPackDefinitionAdmission.snapshot(
                entry,
                registration,
                manifest.copy(optionalCapabilities = listOf(WORLD_SKY_CAPABILITY), skyProfile = null),
                identity(),
            ),
        )
        val noSky = WorldPackDefinitionAdmission.snapshot(
            entry,
            registration,
            manifest(optionalCapabilities = emptyList(), skyProfile = null),
            identity(),
        )
        assertNotNull(noSky)
        assertEquals(WorldPackSkyDisposition.ABSENT, noSky!!.skyDisposition)
    }

    @Test
    fun permitsOpaquePlanesButRequiresAnAlphaCapableReceiverAndBoundedAllocation() {
        val expected = WorldPackMemoryPolicy.decodedEstimate(887, 1774)!!
        fun properties(
            alpha: Boolean,
            mutable: Boolean = false,
            argb: Boolean = true,
            premultiplied: Boolean = true,
            allocation: Long = expected,
            width: Int = 887,
            height: Int = 1774,
        ) = WorldPackDecodedProperties(width, height, argb, alpha, mutable, premultiplied, allocation)

        assertTrue(WorldPackDecodedAdmission.accepted(properties(alpha = false), 887, 1774, isReceiver = false))
        assertTrue(WorldPackDecodedAdmission.accepted(properties(alpha = true), 887, 1774, isReceiver = false))
        assertTrue(WorldPackDecodedAdmission.accepted(properties(alpha = true), 887, 1774, isReceiver = true))
        assertFalse(WorldPackDecodedAdmission.accepted(properties(alpha = false), 887, 1774, isReceiver = true))
        assertFalse(
            WorldPackDecodedAdmission.accepted(
                properties(alpha = true, premultiplied = false), 887, 1774, isReceiver = true,
            ),
        )
        assertFalse(
            WorldPackDecodedAdmission.accepted(
                properties(alpha = true, allocation = WorldPackMemoryPolicy.MAX_DECODED_RESOURCE_BYTES + 1L),
                887,
                1774,
                isReceiver = false,
            ),
        )
        assertFalse(
            WorldPackDecodedAdmission.accepted(
                properties(alpha = true, allocation = expected - 1L), 887, 1774, isReceiver = false,
            ),
        )
        assertFalse(
            WorldPackDecodedAdmission.accepted(
                properties(alpha = true, mutable = true), 887, 1774, isReceiver = false,
            ),
        )
        assertFalse(
            WorldPackDecodedAdmission.accepted(
                properties(alpha = true, argb = false), 887, 1774, isReceiver = false,
            ),
        )
        assertFalse(
            WorldPackDecodedAdmission.accepted(
                properties(alpha = true, width = 886), 887, 1774, isReceiver = false,
            ),
        )
    }

    @Test
    fun admissionAllowsTwoOwnersAndRejectsAThirdSlot() {
        val controller = WorldPackAdmissionController()
        val first = controller.reserve()
        assertNotNull(first)
        assertNull(controller.reserve()) // One decode is already in flight.
        assertTrue(first!!.complete(10L, 100L))

        val second = controller.reserve()
        assertNotNull(second)
        assertEquals(2, controller.snapshot().liveCandidateSlots)
        assertNull(controller.reserve())
        assertTrue(second!!.complete(20L, 200L))
        assertNull(controller.reserve())
        assertEquals(30L, controller.snapshot().retainedDecodedBytes)

        second.close()
        assertEquals(10L, controller.snapshot().retainedDecodedBytes)
        first.close()
        assertEquals(0, controller.snapshot().liveCandidateSlots)
        assertEquals(0L, controller.snapshot().retainedDecodedBytes)
    }

    @Test
    fun partialFailureReleasesOnlyNewResourcesAndCloseIsIdempotent() {
        val controller = WorldPackAdmissionController()
        val released = mutableListOf<String>()
        val oldReservation = controller.reserve()!!
        val oldAcquisition = WorldPackResourceAcquisition<String> { released += it }
        oldAcquisition.register("old", "old-resource")
        assertTrue(oldReservation.complete(10L, 100L))
        val oldOwner = oldAcquisition.transfer { oldReservation.close() }

        val replacementReservation = controller.reserve()!!
        val partial = WorldPackResourceAcquisition<String> { released += it }
        partial.register("new-one", "new-one")
        partial.register("new-two", "new-two")
        partial.close()
        replacementReservation.close()

        assertEquals(listOf("new-one", "new-two"), released)
        assertEquals("old-resource", oldOwner.get("old"))
        assertTrue(oldOwner.isOpen)
        oldOwner.close()
        oldOwner.close()
        assertEquals(listOf("new-one", "new-two", "old-resource"), released)
        assertFalse(oldOwner.isOpen)
        assertEquals(0, controller.snapshot().liveCandidateSlots)
    }

    @Test
    fun cancellationAfterTwoAcquisitionsReleasesThemAndPreservesOldOwner() {
        val controller = WorldPackAdmissionController()
        val released = mutableListOf<String>()
        val oldReservation = controller.reserve()!!
        val oldAcquisition = WorldPackResourceAcquisition<String> { released += it }
        oldAcquisition.register("old", "old-resource")
        assertTrue(oldReservation.complete(10L, 100L))
        val oldOwner = oldAcquisition.transfer { oldReservation.close() }

        val attemptReservation = controller.reserve()!!
        val partial = WorldPackResourceAcquisition<String> { released += it }
        var cancellationPropagated = false
        try {
            partial.register("temporary-one", "temporary-one")
            partial.register("temporary-two", "temporary-two")
            throw kotlinx.coroutines.CancellationException("cancel after second acquired resource")
        } catch (_: kotlinx.coroutines.CancellationException) {
            cancellationPropagated = true
        } finally {
            partial.close()
            attemptReservation.close()
        }

        assertTrue(cancellationPropagated)
        assertEquals(listOf("temporary-one", "temporary-two"), released)
        assertEquals("old-resource", oldOwner.get("old"))
        assertEquals(1, controller.snapshot().liveCandidateSlots)
        oldOwner.close()
        assertEquals(0, controller.snapshot().liveCandidateSlots)
    }

    @Test
    fun cancelledWorkerToCallerHandoffClosesUndeliveredOwner() {
        val dispatcher = ManualDispatcher()
        val releaseCount = AtomicInteger()
        val closeCount = AtomicInteger()
        val owner = WorldPackResourceOwner(
            mapOf("temporary" to "bitmap"),
            releaseResource = { releaseCount.incrementAndGet() },
            onClosed = { closeCount.incrementAndGet() },
        )
        val scope = CoroutineScope(SupervisorJob())
        var delivered = false
        val parent = scope.launch(dispatcher) {
            dispatchOwnedResult(dispatcher) { owner }
            delivered = true
        }

        dispatcher.runNext() // Suspend the caller and queue its worker.
        dispatcher.runNext() // Complete the worker and queue the caller handoff.
        parent.cancel()
        dispatcher.drain()
        scope.cancel()

        assertFalse(delivered)
        assertFalse(owner.isOpen)
        assertEquals(1, releaseCount.get())
        assertEquals(1, closeCount.get())
    }

    private fun references() = listOf(
        ScenePackAssetReference("background", "world/background.png", "image/png", "0".repeat(64)),
        ScenePackAssetReference("middle", "world/middle.png", "image/png", "1".repeat(64)),
        ScenePackAssetReference("foreground", "world/foreground.png", "image/png", "2".repeat(64)),
        ScenePackAssetReference("receiver", "world/receiver.png", "image/png", "3".repeat(64)),
    )

    private fun planeBindings() = listOf(
        ScenePackPlaneBinding(ScenePackPlaneRole.Background, "background"),
        ScenePackPlaneBinding(ScenePackPlaneRole.Middleground, "middle"),
        ScenePackPlaneBinding(ScenePackPlaneRole.Foreground, "foreground"),
    )

    private fun manifest(
        assetReferences: List<ScenePackAssetReference> = references(),
        planes: List<ScenePackPlaneBinding> = planeBindings(),
        optionalCapabilities: List<String> = emptyList(),
        skyProfile: ScenePackSkyProfile? = null,
    ) = ScenePackManifestV3(
        packId = registration.packId,
        manifestVersion = 3,
        worldDefinitionRef = "registered-multi-plane",
        engineCompatibility = 1,
        rendererPolicyVersion = 2,
        requiredCapabilities = listOf(WORLD_PLANES_CAPABILITY, WORLD_RECEIVER_CAPABILITY),
        optionalCapabilities = optionalCapabilities,
        assetReferences = assetReferences,
        canvas = ScenePackCanvas(887, 1774),
        planes = planes,
        receiver = ScenePackReceiver(
            assetRef = "receiver",
            planeRole = ScenePackPlaneRole.Foreground,
            bounds = ScenePackBounds(298, 1208, 698, 1773),
        ),
        skyProfile = skyProfile,
    )

    private fun identity() = "sha256:" + "a".repeat(64)

    private class ManualDispatcher : CoroutineDispatcher() {
        private val queued = ArrayDeque<Runnable>()

        override fun dispatch(context: CoroutineContext, block: Runnable) {
            queued.addLast(block)
        }

        fun runNext() {
            check(queued.isNotEmpty()) { "No queued coroutine to run" }
            queued.removeFirst().run()
        }

        fun drain() {
            while (queued.isNotEmpty()) queued.removeFirst().run()
        }
    }
}
