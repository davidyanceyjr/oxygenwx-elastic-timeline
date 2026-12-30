package com.oxygen.weather.timeline.ui

import android.graphics.Bitmap
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeAvailability
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeCompatibility
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeRegistration
import com.oxygen.weather.timeline.data.scenepack.ScenePackAssetReference
import com.oxygen.weather.timeline.data.scenepack.ScenePackBounds
import com.oxygen.weather.timeline.data.scenepack.ScenePackCanvas
import com.oxygen.weather.timeline.data.scenepack.ScenePackPlaneRole
import com.oxygen.weather.timeline.data.scenepack.ScenePackSkyProfile
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeVersion
import com.oxygen.weather.timeline.presentation.scene.SelectedTimeSkyPalette
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class WorldPackCompositionTest {
    @Test
    fun roleOrderComesFromWeatherEligibilityAndDoesNotIncludeManifestOrder() {
        assertEquals(
            listOf(
                TrustedWorldCompositionRole.BACKGROUND,
                TrustedWorldCompositionRole.WEATHER_SKY,
                TrustedWorldCompositionRole.FOG_HAZE,
                TrustedWorldCompositionRole.STARS,
                TrustedWorldCompositionRole.SUN,
                TrustedWorldCompositionRole.MIDDLEGROUND,
                TrustedWorldCompositionRole.FOREGROUND,
                TrustedWorldCompositionRole.WALKWAY_RESPONSE,
            ),
            trustedWorldCompositionRoleOrder(
                fogEligible = true,
                sunVisible = true,
                moonVisible = false,
                walkwayResponseEligible = true,
            ),
        )
        assertEquals(
            listOf(
                TrustedWorldCompositionRole.BACKGROUND,
                TrustedWorldCompositionRole.WEATHER_SKY,
                TrustedWorldCompositionRole.STARS,
                TrustedWorldCompositionRole.MOON,
                TrustedWorldCompositionRole.MIDDLEGROUND,
                TrustedWorldCompositionRole.FOREGROUND,
            ),
            trustedWorldCompositionRoleOrder(
                fogEligible = false,
                sunVisible = false,
                moonVisible = true,
                walkwayResponseEligible = false,
            ),
        )
    }

    @Test
    fun fixedSkyOverlayRequiresPresentSkyDataAndSelectedTimeFrame() {
        val palette = SelectedTimeSkyPalette(0x663D638E, 0x66C28368)
        assertSame(
            palette,
            trustedWorldSkyPaletteOverlay(
                skyPresent = true,
                skyDataAvailable = true,
                selectedTimeFrameAvailable = true,
                palette = palette,
            ),
        )
        assertNull(trustedWorldSkyPaletteOverlay(false, true, true, palette))
        assertNull(trustedWorldSkyPaletteOverlay(true, false, true, palette))
        assertNull(trustedWorldSkyPaletteOverlay(true, true, false, palette))
        assertNull(trustedWorldSkyPaletteOverlay(true, true, true, null))
    }

    @Test
    fun windDebrisUsesThreeAppOwnedDepthBandsAroundTheScenePlanes() {
        val order = trustedWorldCompositionRoleOrder(
            fogEligible = false,
            sunVisible = false,
            moonVisible = false,
            walkwayResponseEligible = true,
            fixtureEmitterEligible = true,
            windDebrisEligible = true,
        )
        assertTrue(order.indexOf(TrustedWorldCompositionRole.WIND_DEBRIS_BEHIND_MIDDLEGROUND) < order.indexOf(TrustedWorldCompositionRole.MIDDLEGROUND))
        assertTrue(order.indexOf(TrustedWorldCompositionRole.MIDDLEGROUND) < order.indexOf(TrustedWorldCompositionRole.WIND_DEBRIS_BETWEEN_PLANES))
        assertTrue(order.indexOf(TrustedWorldCompositionRole.WIND_DEBRIS_BETWEEN_PLANES) < order.indexOf(TrustedWorldCompositionRole.FOREGROUND))
        assertTrue(order.indexOf(TrustedWorldCompositionRole.FOREGROUND) < order.indexOf(TrustedWorldCompositionRole.EMITTER_AIR_GLOW))
        assertTrue(order.indexOf(TrustedWorldCompositionRole.EMITTER_POOLS) < order.indexOf(TrustedWorldCompositionRole.WALKWAY_RESPONSE))
        assertTrue(order.indexOf(TrustedWorldCompositionRole.WALKWAY_RESPONSE) < order.indexOf(TrustedWorldCompositionRole.WIND_DEBRIS_IN_FRONT))
    }

    @Test
    fun registrationFactsAreMappedByRoleAndRemainIndependentOfResourceArrayOrder() {
        val candidate = candidate(reverseArrays = true)
        assertNull(WorldPackCompositionAdapter.identityRejection(candidate))
        candidate.close()
        assertFalse(candidate.isOpen)
    }

    @Test
    fun adapterRejectsWrongIdentityAndClosedOwnerWithTypedResults() {
        val wrongIdentity = candidate(packId = "unexpected-pack")
        assertEquals(
            WorldPackCompositionRejection.IDENTITY_MISMATCH,
            (WorldPackCompositionAdapter.register(wrongIdentity) as WorldPackCompositionRegistration.Rejected).reason,
        )
        assertTrue(wrongIdentity.isOpen)
        wrongIdentity.close()

        val closed = candidate().apply { close() }
        assertEquals(
            WorldPackCompositionRejection.CLOSED_OWNER,
            (WorldPackCompositionAdapter.register(closed) as WorldPackCompositionRegistration.Rejected).reason,
        )
        assertFalse(closed.isOpen)
    }

    @Test
    fun supersededCandidateIsClosedAndTheVisibleCandidateSurvives() {
        val events = mutableListOf<String>()
        val owner = WorldPackHostOwnership<String>(events::add)
        val visible = FakeOwner()
        val requestA = owner.beginRequest()!!
        assertTrue(owner.publish(requestA, visible, "scene-a", "pack-a", "identity-a"))
        val visibleOwnerId = owner.visible!!.ownerId

        val requestB = owner.beginRequest()!!
        owner.invalidatePending("selected-reference")
        val superseded = FakeOwner()
        assertFalse(owner.publish(requestB, superseded, "scene-b", "pack-b", "identity-b"))

        assertSame(visible, owner.visible?.candidate)
        assertTrue(visible.isOpen)
        assertFalse(superseded.isOpen)
        assertEquals(1, superseded.closeCalls)
        assertTrue(events.any { it.contains("prepared-rejected:$requestB:superseded") })
        assertTrue(events.none { it.startsWith("published:$requestB:") })
        assertTrue(events.any { it.contains("hostVisible=$visibleOwnerId:true") })
        assertTrue(events.any { it.contains("hostRetained=1 loaderSlots=0") })

        owner.retireVisible("select-reference")
        owner.drawNodeDetached(visibleOwnerId)
        assertFalse(visible.isOpen)
        assertEquals(0, owner.retainedCandidateCount)
    }

    @Test
    fun replacementWaitsForOldDrawNodeDetachBeforeClosingOrAdmittingAnotherCandidate() {
        val events = mutableListOf<String>()
        val owner = WorldPackHostOwnership<String>(events::add)
        val first = FakeOwner()
        val requestA = owner.beginRequest()!!
        assertTrue(owner.publish(requestA, first, "scene-a", "pack-a", "identity-a"))
        val firstId = owner.visible!!.ownerId
        owner.recordDraw(firstId)

        val second = FakeOwner()
        val requestB = owner.beginRequest()!!
        assertTrue(owner.publish(requestB, second, "scene-b", "pack-b", "identity-b"))
        val secondId = owner.visible!!.ownerId
        assertTrue(first.isOpen)
        assertSame(firstId, owner.retiringOwnerId)
        assertNull(owner.beginRequest())
        assertTrue(events.any { it.startsWith("published:$secondId ") })
        assertFalse(events.any { it.startsWith("detached:$firstId ") })

        owner.recordDraw(secondId)
        owner.drawNodeDetached(firstId)
        assertFalse(first.isOpen)
        assertTrue(second.isOpen)
        assertTrue(
            events.indexOfFirst { it.startsWith("detached:$firstId ") } <
                events.indexOfFirst { it.startsWith("closed:detached:$firstId ") },
        )
        assertEquals(1, owner.retainedCandidateCount)

        owner.hostLeaving()
        owner.drawNodeDetached(secondId)
        assertFalse(second.isOpen)
        assertEquals(0, owner.retainedCandidateCount)
        assertTrue(
            events.indexOfFirst { it.startsWith("detached:$secondId ") } <
                events.indexOfFirst { it.startsWith("closed:detached:$secondId ") },
        )
        assertFalse(events.any { it.startsWith("draw-after-close:") })
    }

    private fun candidate(
        packId: String = WorldPackCompositionAdapter.FIXTURE_PACK_ID,
        contentIdentity: String = WorldPackCompositionAdapter.FIXTURE_CONTENT_IDENTITY,
        reverseArrays: Boolean = false,
    ): WorldPackCandidate {
        val registration = AppOwnedThemeRegistration(
            packId = packId,
            version = InstalledThemeVersion("run3-test-v1"),
            displayName = "Registered Park Fixture v3",
            compatibility = AppOwnedThemeCompatibility.COMPATIBLE,
            availability = AppOwnedThemeAvailability.ENABLED,
        )
        val referenceByRole = linkedMapOf(
            ScenePackPlaneRole.Background to "plane-background",
            ScenePackPlaneRole.Middleground to "plane-middleground",
            ScenePackPlaneRole.Foreground to "plane-foreground",
        )
        val declarations = referenceByRole.map { (role, referenceId) ->
            WorldPackResourceDeclaration(
                reference = ScenePackAssetReference(
                    refId = referenceId,
                    path = "assets/world/${role.name.lowercase()}.png",
                    mediaType = "image/png",
                    sha256 = "0".repeat(64),
                ),
                planeRole = role,
                isReceiver = false,
            )
        } + WorldPackResourceDeclaration(
            reference = ScenePackAssetReference(
                refId = "receiver-walkway",
                path = "assets/world/walkway-mask.png",
                mediaType = "image/png",
                sha256 = "1".repeat(64),
            ),
            planeRole = null,
            isReceiver = true,
        )
        val resources = declarations.map { declaration ->
            WorldPackCandidateResource(
                referenceId = declaration.reference.refId,
                path = declaration.reference.path,
                planeRole = declaration.planeRole,
                isReceiver = declaration.isReceiver,
                encodedBytes = 100L,
                decodedAllocationBytes = 100L,
            )
        }
        val orderedDeclarations = if (reverseArrays) declarations.reversed() else declarations
        val orderedResources = if (reverseArrays) resources.reversed() else resources
        val orderedPlaneMap = if (reverseArrays) referenceByRole.entries.reversed().associate { it.toPair() }
            else referenceByRole
        val definition = WorldPackDefinitionSnapshot(
            registration = registration,
            contentIdentity = contentIdentity,
            canvas = ScenePackCanvas(887, 1774),
            resources = orderedDeclarations,
            planesByRole = orderedPlaneMap,
            receiverReferenceId = "receiver-walkway",
            receiverBounds = ScenePackBounds(298, 1208, 698, 1773),
            skyDisposition = WorldPackSkyDisposition.PRESENT,
            skyProfile = ScenePackSkyProfile(1715299214, 1724023656),
        )
        val resourceOwner = WorldPackResourceOwner<Bitmap>(emptyMap(), releaseResource = {}, onClosed = {})
        return WorldPackCandidate(
            definition = definition,
            resources = orderedResources,
            resourceOwner = resourceOwner,
            encodedBytesTotal = 400L,
            decodedAllocationBytesTotal = 400L,
            reservedWorstCaseBytes = 400L,
            refinedPeakBytes = 400L,
            accountedPeakBytes = 400L,
        )
    }

    private class FakeOwner : WorldPackCandidateOwner {
        override var isOpen: Boolean = true
            private set
        var closeCalls = 0
            private set

        override fun close() {
            if (!isOpen) return
            closeCalls += 1
            isOpen = false
        }
    }
}
