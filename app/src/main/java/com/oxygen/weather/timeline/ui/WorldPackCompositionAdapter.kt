package com.oxygen.weather.timeline.ui

import android.graphics.Bitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.IntRect
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.timeline.data.scenepack.ScenePackAnchorPoint
import com.oxygen.weather.timeline.data.scenepack.ScenePackEmitterAnchor
import com.oxygen.weather.timeline.data.scenepack.ScenePackBounds
import com.oxygen.weather.timeline.data.scenepack.ScenePackPlaneRole
import com.oxygen.weather.timeline.data.scenepack.ScenePackSkyProfile
import com.oxygen.weather.timeline.presentation.scene.RegisteredSceneReceiver
import com.oxygen.weather.timeline.presentation.scene.RegisteredWorldPlanes
import com.oxygen.weather.timeline.presentation.scene.SelectedTimeSkyPalette
import com.oxygen.weather.timeline.presentation.scene.CatalogWorld3FixtureDeclaration

/** A decoded candidate owner whose resources remain valid until its draw node is detached. */
internal interface WorldPackCandidateOwner : AutoCloseable {
    val isOpen: Boolean
}

internal data class WorldPackRegisteredComposition(
    val planes: RegisteredWorldPlanes,
    val walkwayReceiver: RegisteredSceneReceiver,
    val packId: String,
    val version: String,
    val contentIdentity: String,
    val referenceIds: Map<ScenePackPlaneRole, String>,
    val receiverReferenceId: String,
    val skyDisposition: WorldPackSkyDisposition,
    val skyPalette: SelectedTimeSkyPalette?,
    val emitterAnchors: List<ScenePackEmitterAnchor> = emptyList(),
    val windDebrisSprites: List<WorldPackRegisteredWindDebrisSprite> = emptyList(),
)

internal data class WorldPackRegisteredWindDebrisSprite(
    val id: String,
    val image: ImageBitmap,
)

internal enum class WorldPackCompositionRejection {
    CLOSED_OWNER,
    IDENTITY_MISMATCH,
    RESOURCE_GRID_MISMATCH,
    PLANE_REGISTRATION_FAILED,
    RECEIVER_REGISTRATION_FAILED,
}

internal sealed interface WorldPackCompositionRegistration {
    data class Accepted(val composition: WorldPackRegisteredComposition) : WorldPackCompositionRegistration
    data class Rejected(val reason: WorldPackCompositionRejection) : WorldPackCompositionRegistration
}

/** Converts only the loader-admitted RUN.2 facts into existing trusted world operations. */
internal object WorldPackCompositionAdapter {
    const val FIXTURE_PACK_ID = "registered-park-fixture-v3"
    const val FIXTURE_CONTENT_IDENTITY =
        "sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e"
    const val FIXTURE_V4_PACK_ID = "registered-park-sconce-anchor-v4"
    const val FIXTURE_V4_CONTENT_IDENTITY =
        "sha256:b307a66597a3551ce13f1ded37b153f7ed11dfd195f9fb4ce34ca4bd76e48e2e"
    const val FIXTURE_V5_PACK_ID = "registered-park-wind-debris-v5"
    const val FIXTURE_V5_CONTENT_IDENTITY =
        "sha256:31010d924d3457a83de488fd9a8c3072e2c94a0bb6d1da6db9d316e725b93203"
    private val expectedSconceAnchor = ScenePackEmitterAnchor(
        id = "wall-sconce-west",
        anchor = ScenePackAnchorPoint(211, 870),
    )

    private val planeReferences = linkedMapOf(
        ScenePackPlaneRole.Background to "plane-background",
        ScenePackPlaneRole.Middleground to "plane-middleground",
        ScenePackPlaneRole.Foreground to "plane-foreground",
    )
    private const val WALKWAY_REFERENCE = "receiver-walkway"
    private const val LEAF_SINGLE_REFERENCE = "wind-debris-leaf-single"
    private const val LEAF_CLUSTER_REFERENCE = "wind-debris-leaf-cluster"
    private const val DUST_WISP_REFERENCE = "wind-debris-dust-wisp"
    private val expectedBounds = ScenePackBounds(298, 1208, 698, 1773)

    fun internalReference(declaration: CatalogWorld3FixtureDeclaration): WorldPackRegisteredComposition =
        WorldPackRegisteredComposition(
            planes = declaration.planes,
            walkwayReceiver = declaration.walkwayReceiver,
            packId = "catalog-world3-internal-reference",
            version = "bundled-debug-fixture",
            contentIdentity = "app-resources:urban-park-three-plane-fixture",
            referenceIds = mapOf(
                ScenePackPlaneRole.Background to "drawable:urban_park_background",
                ScenePackPlaneRole.Middleground to "drawable:urban_park_middleground",
                ScenePackPlaneRole.Foreground to "drawable:urban_park_foreground_matte",
            ),
            receiverReferenceId = "drawable:urban_park_walkway_solar_mask",
            skyDisposition = WorldPackSkyDisposition.PRESENT,
            skyPalette = declaration.skyPalette,
            emitterAnchors = emptyList(),
        )

    fun register(candidate: WorldPackCandidate): WorldPackCompositionRegistration {
        if (!candidate.isOpen) {
            return WorldPackCompositionRegistration.Rejected(WorldPackCompositionRejection.CLOSED_OWNER)
        }
        if (identityRejection(candidate) != null) {
            return WorldPackCompositionRegistration.Rejected(WorldPackCompositionRejection.IDENTITY_MISMATCH)
        }

        return try {
            val planeBitmaps = planeReferences.keys.associateWith(candidate::plane)
            val mask = candidate.receiverMask
            val width = candidate.canvasWidth
            val height = candidate.canvasHeight
            if (planeBitmaps.values.any { it.isRecycled || it.width != width || it.height != height } ||
                mask.isRecycled || mask.width != width || mask.height != height
            ) {
                return WorldPackCompositionRegistration.Rejected(
                    WorldPackCompositionRejection.RESOURCE_GRID_MISMATCH,
                )
            }

            val images = planeBitmaps.mapValues { (_, bitmap) -> bitmap.asImageBitmap() }
            val registeredPlanes = RegisteredWorldPlanes.register(
                background = images.getValue(ScenePackPlaneRole.Background),
                middleground = images.getValue(ScenePackPlaneRole.Middleground),
                foreground = images.getValue(ScenePackPlaneRole.Foreground),
            ) ?: return WorldPackCompositionRegistration.Rejected(
                WorldPackCompositionRejection.PLANE_REGISTRATION_FAILED,
            )
            val receiverBounds = candidate.receiverBounds
            val receiver = RegisteredSceneReceiver.register(
                planes = registeredPlanes,
                plane = ScenePlane.FOREGROUND,
                mask = mask.asImageBitmap(),
                bounds = IntRect(
                    receiverBounds.left,
                    receiverBounds.top,
                    receiverBounds.right,
                    receiverBounds.bottom,
                ),
            ) ?: return WorldPackCompositionRegistration.Rejected(
                WorldPackCompositionRejection.RECEIVER_REGISTRATION_FAILED,
            )
            val palette = candidate.skyProfile?.let(::selectedTimePalette)
            val windDebrisSprites = if (candidate.packId == FIXTURE_V5_PACK_ID) {
                candidate.windDebrisSprites.map { registeredWindDebrisSprite(candidate, it.id) }
            } else emptyList()
            WorldPackCompositionRegistration.Accepted(
                WorldPackRegisteredComposition(
                    planes = registeredPlanes,
                    walkwayReceiver = receiver,
                    packId = candidate.packId,
                    version = candidate.contentVersion,
                    contentIdentity = candidate.contentIdentity,
                    referenceIds = candidate.planeReferenceIds,
                    receiverReferenceId = candidate.receiverReferenceId,
                    skyDisposition = candidate.skyDisposition,
                    skyPalette = palette,
                    emitterAnchors = candidate.emitterAnchors,
                    windDebrisSprites = windDebrisSprites,
                ),
            )
        } catch (_: IllegalStateException) {
            WorldPackCompositionRegistration.Rejected(
                if (candidate.isOpen) WorldPackCompositionRejection.PLANE_REGISTRATION_FAILED
                else WorldPackCompositionRejection.CLOSED_OWNER,
            )
        } catch (_: NoSuchElementException) {
            WorldPackCompositionRegistration.Rejected(WorldPackCompositionRejection.IDENTITY_MISMATCH)
        }
    }

    internal fun identityRejection(candidate: WorldPackCandidate): WorldPackCompositionRejection? {
        if (!candidate.isOpen) return WorldPackCompositionRejection.CLOSED_OWNER
        val resources = candidate.resources
        val byReference = resources.associateBy { it.referenceId }
        val expectedIdentity = when (candidate.packId) {
            FIXTURE_PACK_ID -> FIXTURE_CONTENT_IDENTITY.takeIf {
                candidate.emitterAnchors.isEmpty() && candidate.windDebrisSprites.isEmpty()
            }
            FIXTURE_V4_PACK_ID -> FIXTURE_V4_CONTENT_IDENTITY.takeIf {
                candidate.emitterAnchors == listOf(expectedSconceAnchor) && candidate.windDebrisSprites.isEmpty()
            }
            FIXTURE_V5_PACK_ID -> FIXTURE_V5_CONTENT_IDENTITY.takeIf {
                candidate.emitterAnchors == listOf(expectedSconceAnchor) && candidate.windDebrisSprites.size == 3
            }
            else -> null
        }
        val expectedIds = planeReferences.values.toSet() + WALKWAY_REFERENCE +
            if (candidate.packId == FIXTURE_V5_PACK_ID) {
                setOf(LEAF_SINGLE_REFERENCE, LEAF_CLUSTER_REFERENCE, DUST_WISP_REFERENCE)
            } else emptySet()
        if (expectedIdentity == null || candidate.contentIdentity != expectedIdentity ||
            candidate.planeReferenceIds != planeReferences ||
            candidate.planeRoles != planeReferences.keys ||
            candidate.receiverReferenceId != WALKWAY_REFERENCE ||
            candidate.receiverBounds != expectedBounds ||
            candidate.canvasWidth <= 0 || candidate.canvasHeight <= 0 ||
            byReference.size != resources.size || byReference.keys != expectedIds ||
            resources.size != expectedIds.size ||
            resources.count { it.isReceiver } != 1
        ) return WorldPackCompositionRejection.IDENTITY_MISMATCH

        for ((role, referenceId) in planeReferences) {
            val resource = byReference[referenceId] ?: return WorldPackCompositionRejection.IDENTITY_MISMATCH
            if (resource.planeRole != role || resource.isReceiver) {
                return WorldPackCompositionRejection.IDENTITY_MISMATCH
            }
        }
        val mask = byReference[WALKWAY_REFERENCE] ?: return WorldPackCompositionRejection.IDENTITY_MISMATCH
        if (!mask.isReceiver || mask.planeRole != null) return WorldPackCompositionRejection.IDENTITY_MISMATCH
        if (candidate.packId == FIXTURE_V5_PACK_ID) {
            val expected = mapOf(
                "park-wind-leaf-single" to LEAF_SINGLE_REFERENCE,
                "park-wind-leaf-cluster" to LEAF_CLUSTER_REFERENCE,
                "park-wind-dust-wisp" to DUST_WISP_REFERENCE,
            )
            for (sprite in candidate.windDebrisSprites) {
                val expectedBinding = expected[sprite.id]
                    ?: return WorldPackCompositionRejection.IDENTITY_MISMATCH
                if (sprite.assetRef != expectedBinding) {
                    return WorldPackCompositionRejection.IDENTITY_MISMATCH
                }
                val resource = byReference[sprite.assetRef]
                    ?: return WorldPackCompositionRejection.IDENTITY_MISMATCH
                if (resource.planeRole != null || resource.isReceiver) {
                    return WorldPackCompositionRejection.IDENTITY_MISMATCH
                }
            }
        }
        if ((candidate.skyDisposition == WorldPackSkyDisposition.PRESENT) != (candidate.skyProfile != null)) {
            return WorldPackCompositionRejection.IDENTITY_MISMATCH
        }
        return null
    }

    private fun registeredWindDebrisSprite(
        candidate: WorldPackCandidate,
        id: String,
    ): WorldPackRegisteredWindDebrisSprite {
        val selected = candidate.windDebrisSprite(id)
        val sprite = selected.declaration
        check(!selected.bitmap.isRecycled)
        return WorldPackRegisteredWindDebrisSprite(
            id = sprite.id,
            image = selected.bitmap.asImageBitmap(),
        )
    }

    private fun selectedTimePalette(profile: ScenePackSkyProfile) = SelectedTimeSkyPalette(
        skyTint = profile.skyTintArgb,
        horizonTint = profile.horizonTintArgb,
    )
}
