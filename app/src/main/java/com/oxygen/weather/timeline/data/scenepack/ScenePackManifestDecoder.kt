package com.oxygen.weather.timeline.data.scenepack

import com.fasterxml.jackson.core.JsonFactory
import com.fasterxml.jackson.core.StreamReadConstraints
import com.fasterxml.jackson.core.StreamReadFeature
import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.core.exc.StreamConstraintsException
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.math.BigInteger
import java.nio.ByteBuffer
import java.nio.charset.CharacterCodingException
import java.nio.charset.CodingErrorAction
import java.nio.charset.StandardCharsets
import java.util.Collections

data class ScenePackAssetReference(
    val refId: String,
    val path: String,
    val mediaType: String,
    val sha256: String,
)

data class ScenePackManifest(
    val packId: String,
    val manifestVersion: Int,
    val worldDefinitionRef: String,
    val engineCompatibility: Int,
    val rendererPolicyVersion: Int,
    val requiredCapabilities: List<String>,
    val assetReference: ScenePackAssetReference,
)

interface ScenePackMultiPlaneManifest {
    val packId: String
    val manifestVersion: Int
    val worldDefinitionRef: String
    val engineCompatibility: Int
    val rendererPolicyVersion: Int
    val requiredCapabilities: List<String>
    val optionalCapabilities: List<String>
    val assetReferences: List<ScenePackAssetReference>
    val canvas: ScenePackCanvas
    val planes: List<ScenePackPlaneBinding>
    val receiver: ScenePackReceiver
    val skyProfile: ScenePackSkyProfile?
    val emitterAnchors: List<ScenePackEmitterAnchor>
    val windDebrisSprites: List<ScenePackWindDebrisSprite> get() = emptyList()
    val dataFixtureFields: List<ScenePackDataFixtureField> get() = emptyList()
}

data class ScenePackManifestV3(
    override val packId: String,
    override val manifestVersion: Int,
    override val worldDefinitionRef: String,
    override val engineCompatibility: Int,
    override val rendererPolicyVersion: Int,
    override val requiredCapabilities: List<String>,
    override val optionalCapabilities: List<String>,
    override val assetReferences: List<ScenePackAssetReference>,
    override val canvas: ScenePackCanvas,
    override val planes: List<ScenePackPlaneBinding>,
    override val receiver: ScenePackReceiver,
    override val skyProfile: ScenePackSkyProfile?,
) : ScenePackMultiPlaneManifest {
    override val emitterAnchors: List<ScenePackEmitterAnchor> get() = emptyList()
}

data class ScenePackManifestV4(
    override val packId: String,
    override val manifestVersion: Int,
    override val worldDefinitionRef: String,
    override val engineCompatibility: Int,
    override val rendererPolicyVersion: Int,
    override val requiredCapabilities: List<String>,
    override val optionalCapabilities: List<String>,
    override val assetReferences: List<ScenePackAssetReference>,
    override val canvas: ScenePackCanvas,
    override val planes: List<ScenePackPlaneBinding>,
    override val receiver: ScenePackReceiver,
    override val skyProfile: ScenePackSkyProfile?,
    override val emitterAnchors: List<ScenePackEmitterAnchor>,
) : ScenePackMultiPlaneManifest

data class ScenePackManifestV5(
    override val packId: String,
    override val manifestVersion: Int,
    override val worldDefinitionRef: String,
    override val engineCompatibility: Int,
    override val rendererPolicyVersion: Int,
    override val requiredCapabilities: List<String>,
    override val optionalCapabilities: List<String>,
    override val assetReferences: List<ScenePackAssetReference>,
    override val canvas: ScenePackCanvas,
    override val planes: List<ScenePackPlaneBinding>,
    override val receiver: ScenePackReceiver,
    override val skyProfile: ScenePackSkyProfile?,
    override val emitterAnchors: List<ScenePackEmitterAnchor>,
    override val windDebrisSprites: List<ScenePackWindDebrisSprite>,
) : ScenePackMultiPlaneManifest

enum class ScenePackDataFixtureField(val wireId: String) {
    PRECIPITATION_PROBABILITY("weather.precipitation-probability"),
    RAIN_AMOUNT("weather.rain-amount"),
    ;

    companion object {
        fun fromWireId(value: String): ScenePackDataFixtureField? = entries.firstOrNull { it.wireId == value }
    }
}

data class ScenePackManifestV6(
    override val packId: String,
    override val manifestVersion: Int,
    override val worldDefinitionRef: String,
    override val engineCompatibility: Int,
    override val rendererPolicyVersion: Int,
    override val requiredCapabilities: List<String>,
    override val optionalCapabilities: List<String>,
    override val assetReferences: List<ScenePackAssetReference>,
    override val canvas: ScenePackCanvas,
    override val planes: List<ScenePackPlaneBinding>,
    override val receiver: ScenePackReceiver,
    override val skyProfile: ScenePackSkyProfile?,
    override val emitterAnchors: List<ScenePackEmitterAnchor>,
    override val windDebrisSprites: List<ScenePackWindDebrisSprite>,
    override val dataFixtureFields: List<ScenePackDataFixtureField>,
) : ScenePackMultiPlaneManifest

data class ScenePackCanvas(val width: Int, val height: Int)

enum class ScenePackPlaneRole {
    Background,
    Middleground,
    Foreground,
}

data class ScenePackPlaneBinding(val role: ScenePackPlaneRole, val assetRef: String)

data class ScenePackBounds(val left: Int, val top: Int, val right: Int, val bottom: Int)

data class ScenePackReceiver(
    val assetRef: String,
    val planeRole: ScenePackPlaneRole,
    val bounds: ScenePackBounds,
)

data class ScenePackSkyProfile(val skyTintArgb: Int, val horizonTintArgb: Int)

data class ScenePackAnchorPoint(val x: Int, val y: Int)

data class ScenePackWindDebrisSprite(
    val id: String,
    val assetRef: String,
)

data class ScenePackEmitterAnchor(val id: String, val anchor: ScenePackAnchorPoint)

enum class ScenePackManifestRejection {
    MALFORMED_JSON,
    INVALID_MANIFEST,
    UNSUPPORTED_VERSION,
    UNSUPPORTED_CAPABILITY,
    LIMIT_EXCEEDED,
    INPUT_READ_FAILURE,
}

sealed interface ScenePackManifestDecodeResult {
    data class Accepted(val manifest: ScenePackManifest) : ScenePackManifestDecodeResult
    data class AcceptedV3(val manifest: ScenePackManifestV3) : ScenePackManifestDecodeResult
    data class AcceptedV4(val manifest: ScenePackManifestV4) : ScenePackManifestDecodeResult
    data class AcceptedV5(val manifest: ScenePackManifestV5) : ScenePackManifestDecodeResult
    data class AcceptedV6(val manifest: ScenePackManifestV6) : ScenePackManifestDecodeResult
    data class Rejected(val reason: ScenePackManifestRejection) : ScenePackManifestDecodeResult
}

/** Bounded, side-effect-free decoder for the closed scene-pack manifest v2, v3, and v4 envelopes. */
object ScenePackManifestDecoder {
    const val MAX_MANIFEST_BYTES = 16 * 1024
    private const val MAX_NESTING_DEPTH = 4
    private const val MAX_V2_JSON_TOKENS = 128
    private const val MAX_V3_JSON_TOKENS = 256
    private const val V2_MANIFEST_VERSION = 2
    private const val V2_RENDERER_POLICY_VERSION = 1
    private const val V3_MANIFEST_VERSION = 3
    private const val V3_RENDERER_POLICY_VERSION = 2
    private const val V4_MANIFEST_VERSION = 4
    private const val V4_RENDERER_POLICY_VERSION = 3
    private const val V5_MANIFEST_VERSION = 5
    private const val V5_RENDERER_POLICY_VERSION = 4
    private const val V6_MANIFEST_VERSION = 6
    private const val V6_RENDERER_POLICY_VERSION = 5
    private const val ENGINE_COMPATIBILITY = 1
    private const val V3_WORLD_DEFINITION_REF = "registered-multi-plane"
    private const val V3_PLANES_CAPABILITY = "world.planes.image-png"
    private const val V3_RECEIVER_CAPABILITY = "world.receiver.mask-png"
    private const val V3_SKY_CAPABILITY = "world.sky.fixed-tint"
    private const val V4_EMITTER_ANCHOR_CAPABILITY = "world.fixture.emitter-anchor"
    private const val V5_WIND_DEBRIS_CAPABILITY = "world.wind-debris.sprites-png"
    private const val V6_DATA_FIXTURE_CAPABILITY = "world.data-fixtures.hourly"
    private const val V5_LEAF_SINGLE_ID = "park-wind-leaf-single"
    private const val V5_LEAF_CLUSTER_ID = "park-wind-leaf-cluster"
    private const val V5_DUST_WISP_ID = "park-wind-dust-wisp"
    private const val V3_SKY_TINT_ARGB = 1_715_299_214
    private const val V3_HORIZON_TINT_ARGB = 1_724_023_656
    private const val V3_MAX_CANVAS_AXIS = 2_048
    private const val V3_MAX_CANVAS_PIXELS = 2_097_152L

    private val rootFields = setOf(
        "packId",
        "manifestVersion",
        "worldDefinitionRef",
        "engineCompatibility",
        "rendererPolicyVersion",
        "requiredCapabilities",
        "assetReferences",
    )
    private val assetReferenceFields = setOf("refId", "path", "mediaType", "sha256")
    private val packIdPattern = Regex("[a-z0-9](?:[a-z0-9.-]*[a-z0-9])?")
    private val v3ReferenceIdPattern = Regex("[a-z0-9](?:[a-z0-9._-]*[a-z0-9])?")
    private val v3PathSegmentPattern = Regex("[A-Za-z0-9._-]{1,64}")
    private val sha256Pattern = Regex("[0-9a-f]{64}")
    private val drivePathPrefix = Regex("^[A-Za-z]:")
    private val uriSchemePrefix = Regex("^[A-Za-z][A-Za-z0-9+.-]*:")

    private val v2JsonFactory = createJsonFactory(MAX_V2_JSON_TOKENS)
    private val preflightJsonFactory = createJsonFactory(MAX_V3_JSON_TOKENS)
    private val v3JsonFactory = createJsonFactory(MAX_V3_JSON_TOKENS)
    private val v2ObjectMapper = ObjectMapper(v2JsonFactory)
    private val v3ObjectMapper = ObjectMapper(v3JsonFactory)

    /** Reads the complete supplied manifest within the byte cap; ownership of [input] stays with the caller. */
    fun decode(input: InputStream): ScenePackManifestDecodeResult {
        val bytes = try {
            readBounded(input)
        } catch (_: IOException) {
            return rejected(ScenePackManifestRejection.INPUT_READ_FAILURE)
        } ?: return rejected(ScenePackManifestRejection.LIMIT_EXCEEDED)

        return when (val dispatch = preflight(bytes)) {
            PreflightResult.V2Signature -> decodeV2(bytes)
            is PreflightResult.Failed -> rejected(dispatch.reason)
            is PreflightResult.Complete -> {
                if (!isWellFormedUtf8(bytes)) {
                    return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                }
                if (!dispatch.rootIsObject) return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
                val manifestVersion = dispatch.manifestVersion.integerValueOrNull()
                    ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
                val rendererPolicyVersion = dispatch.rendererPolicyVersion.integerValueOrNull()
                    ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)

                when {
                    manifestVersion == BigInteger.valueOf(V3_MANIFEST_VERSION.toLong()) &&
                        rendererPolicyVersion == BigInteger.valueOf(V3_RENDERER_POLICY_VERSION.toLong()) -> decodeV3(bytes)
                    manifestVersion == BigInteger.valueOf(V4_MANIFEST_VERSION.toLong()) &&
                        rendererPolicyVersion == BigInteger.valueOf(V4_RENDERER_POLICY_VERSION.toLong()) -> decodeV4(bytes)
                    manifestVersion == BigInteger.valueOf(V5_MANIFEST_VERSION.toLong()) &&
                        rendererPolicyVersion == BigInteger.valueOf(V5_RENDERER_POLICY_VERSION.toLong()) -> decodeV5(bytes)
                    manifestVersion == BigInteger.valueOf(V6_MANIFEST_VERSION.toLong()) &&
                        rendererPolicyVersion == BigInteger.valueOf(V6_RENDERER_POLICY_VERSION.toLong()) -> decodeV6(bytes)
                    else -> rejected(ScenePackManifestRejection.UNSUPPORTED_VERSION)
                }
            }
        }
    }

    private fun decodeV2(bytes: ByteArray): ScenePackManifestDecodeResult {
        val root = try {
            v2JsonFactory.createParser(bytes).use { parser ->
                val parsed = v2ObjectMapper.readTree<JsonNode>(parser)
                    ?: return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                if (parser.nextToken() != null) {
                    return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                }
                parsed
            }
        } catch (_: StreamConstraintsException) {
            return rejected(ScenePackManifestRejection.LIMIT_EXCEEDED)
        } catch (_: JsonProcessingException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        } catch (_: IOException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        }
        return validateV2(root)
    }

    private fun decodeV3(bytes: ByteArray): ScenePackManifestDecodeResult {
        val root = try {
            v3JsonFactory.createParser(bytes).use { parser ->
                val parsed = v3ObjectMapper.readTree<JsonNode>(parser)
                    ?: return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                if (parser.nextToken() != null) {
                    return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                }
                parsed
            }
        } catch (_: StreamConstraintsException) {
            return rejected(ScenePackManifestRejection.LIMIT_EXCEEDED)
        } catch (_: JsonProcessingException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        } catch (_: IOException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        }
        return validateV3(root)
    }

    private fun decodeV4(bytes: ByteArray): ScenePackManifestDecodeResult {
        val root = try {
            v3JsonFactory.createParser(bytes).use { parser ->
                val parsed = v3ObjectMapper.readTree<JsonNode>(parser)
                    ?: return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                if (parser.nextToken() != null) {
                    return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                }
                parsed
            }
        } catch (_: StreamConstraintsException) {
            return rejected(ScenePackManifestRejection.LIMIT_EXCEEDED)
        } catch (_: JsonProcessingException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        } catch (_: IOException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        }
        return validateV4(root)
    }

    private fun decodeV5(bytes: ByteArray): ScenePackManifestDecodeResult {
        val root = try {
            v3JsonFactory.createParser(bytes).use { parser ->
                val parsed = v3ObjectMapper.readTree<JsonNode>(parser)
                    ?: return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                if (parser.nextToken() != null) return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                parsed
            }
        } catch (_: StreamConstraintsException) {
            return rejected(ScenePackManifestRejection.LIMIT_EXCEEDED)
        } catch (_: JsonProcessingException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        } catch (_: IOException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        }
        return validateV5(root)
    }

    private fun decodeV6(bytes: ByteArray): ScenePackManifestDecodeResult {
        val root = try {
            v3JsonFactory.createParser(bytes).use { parser ->
                val parsed = v3ObjectMapper.readTree<JsonNode>(parser)
                    ?: return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                if (parser.nextToken() != null) return rejected(ScenePackManifestRejection.MALFORMED_JSON)
                parsed
            }
        } catch (_: StreamConstraintsException) {
            return rejected(ScenePackManifestRejection.LIMIT_EXCEEDED)
        } catch (_: JsonProcessingException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        } catch (_: IOException) {
            return rejected(ScenePackManifestRejection.MALFORMED_JSON)
        }
        return validateV6(root)
    }

    private fun validateV2(root: JsonNode): ScenePackManifestDecodeResult {
        if (!root.isObject || !hasExactFields(root, rootFields)) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        val packId = root["packId"].textValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        if (!packIdPattern.matches(packId)) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        val worldDefinitionRef = root["worldDefinitionRef"].textValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        if (worldDefinitionRef != SUPPORTED_WORLD_DEFINITION_REF) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        val versionFields = listOf(
            root["manifestVersion"] to V2_MANIFEST_VERSION,
            root["engineCompatibility"] to ENGINE_COMPATIBILITY,
            root["rendererPolicyVersion"] to V2_RENDERER_POLICY_VERSION,
        )
        for ((node, expectedVersion) in versionFields) {
            val versionRejection = node.requireVersion(expectedVersion)
            if (versionRejection != null) return rejected(versionRejection)
        }

        val requiredCapabilities = root["requiredCapabilities"]
        if (!requiredCapabilities.isArray || requiredCapabilities.size() != 1 ||
            !requiredCapabilities[0].isTextual
        ) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val capability = requiredCapabilities[0].textValue()
        if (capability != SUPPORTED_CAPABILITY) {
            return rejected(ScenePackManifestRejection.UNSUPPORTED_CAPABILITY)
        }

        val assetReferences = root["assetReferences"]
        if (!assetReferences.isArray || assetReferences.size() != 1) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val assetNode = assetReferences[0]
        if (!assetNode.isObject || !hasExactFields(assetNode, assetReferenceFields)) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        val refId = assetNode["refId"].textValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        val path = assetNode["path"].textValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        val mediaType = assetNode["mediaType"].textValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        val sha256 = assetNode["sha256"].textValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)

        if (refId.isEmpty() || !isCanonicalRelativePath(path) ||
            mediaType != SUPPORTED_MEDIA_TYPE || !sha256Pattern.matches(sha256)
        ) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        return ScenePackManifestDecodeResult.Accepted(
            ScenePackManifest(
                packId = packId,
                manifestVersion = V2_MANIFEST_VERSION,
                worldDefinitionRef = worldDefinitionRef,
                engineCompatibility = ENGINE_COMPATIBILITY,
                rendererPolicyVersion = V2_RENDERER_POLICY_VERSION,
                requiredCapabilities = listOf(capability),
                assetReference = ScenePackAssetReference(
                    refId = refId,
                    path = path,
                    mediaType = mediaType,
                    sha256 = sha256,
                ),
            ),
        )
    }

    private fun validateV3(root: JsonNode): ScenePackManifestDecodeResult =
        validateMultiPlane(root, V3_MANIFEST_VERSION, V3_RENDERER_POLICY_VERSION, supportsEmitterAnchor = false)

    private fun validateV4(root: JsonNode): ScenePackManifestDecodeResult =
        validateMultiPlane(root, V4_MANIFEST_VERSION, V4_RENDERER_POLICY_VERSION, supportsEmitterAnchor = true)

    private fun validateV5(root: JsonNode): ScenePackManifestDecodeResult =
        validateMultiPlane(
            root,
            V5_MANIFEST_VERSION,
            V5_RENDERER_POLICY_VERSION,
            supportsEmitterAnchor = true,
            supportsWindDebris = true,
        )

    private fun validateV6(root: JsonNode): ScenePackManifestDecodeResult =
        validateMultiPlane(
            root,
            V6_MANIFEST_VERSION,
            V6_RENDERER_POLICY_VERSION,
            supportsEmitterAnchor = true,
            supportsWindDebris = true,
            supportsDataFixtures = true,
        )

    private fun validateMultiPlane(
        root: JsonNode,
        manifestVersion: Int,
        rendererPolicyVersion: Int,
        supportsEmitterAnchor: Boolean,
        supportsWindDebris: Boolean = false,
        supportsDataFixtures: Boolean = false,
    ): ScenePackManifestDecodeResult {
        if (!root.isObject) return rejected(ScenePackManifestRejection.INVALID_MANIFEST)

        val requiredRootFields = setOf(
            "packId",
            "manifestVersion",
            "worldDefinitionRef",
            "engineCompatibility",
            "rendererPolicyVersion",
            "requiredCapabilities",
            "optionalCapabilities",
            "assetReferences",
            "canvas",
            "planes",
            "receiver",
        )
        val rootNames = fieldNames(root)
        val optionalRootFields = buildSet {
            add("skyProfile")
            if (supportsEmitterAnchor) add("emitterAnchors")
            if (supportsWindDebris) add("windDebrisSprites")
            if (supportsDataFixtures) add("dataFixtureFields")
        }
        if (!rootNames.containsAll(requiredRootFields) || rootNames.any { it !in requiredRootFields && it !in optionalRootFields }) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        val packId = root["packId"].textValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        if (packId.length !in 1..64 || !packId.all { it.code <= 0x7f } || !packIdPattern.matches(packId)) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val worldDefinitionRef = root["worldDefinitionRef"].textValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        if (worldDefinitionRef != V3_WORLD_DEFINITION_REF) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        if (!root["manifestVersion"].isExactInteger(manifestVersion)) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        if (!root["rendererPolicyVersion"].isExactInteger(rendererPolicyVersion)) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val engineCompatibilityNode = root["engineCompatibility"]
        if (!engineCompatibilityNode.isIntegralNumber) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        if (engineCompatibilityNode.bigIntegerValue() != BigInteger.valueOf(ENGINE_COMPATIBILITY.toLong())) {
            return rejected(ScenePackManifestRejection.UNSUPPORTED_VERSION)
        }
        val engineCompatibility = ENGINE_COMPATIBILITY

        val requiredCapabilities = root["requiredCapabilities"].stringArrayOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        if (requiredCapabilities.size != 2 || requiredCapabilities.toSet().size != requiredCapabilities.size) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val supportedRequiredCapabilities = setOf(V3_PLANES_CAPABILITY, V3_RECEIVER_CAPABILITY)
        if (requiredCapabilities.toSet() != supportedRequiredCapabilities) {
            return rejected(ScenePackManifestRejection.UNSUPPORTED_CAPABILITY)
        }

        val optionalCapabilities = root["optionalCapabilities"].stringArrayOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        val supportedOptionalCapabilities = if (supportsWindDebris) {
            buildSet {
                add(V3_SKY_CAPABILITY)
                add(V4_EMITTER_ANCHOR_CAPABILITY)
                add(V5_WIND_DEBRIS_CAPABILITY)
                if (supportsDataFixtures) add(V6_DATA_FIXTURE_CAPABILITY)
            }
        } else if (supportsEmitterAnchor) {
            setOf(V3_SKY_CAPABILITY, V4_EMITTER_ANCHOR_CAPABILITY)
        } else {
            setOf(V3_SKY_CAPABILITY)
        }
        if (optionalCapabilities.size > supportedOptionalCapabilities.size ||
            optionalCapabilities.toSet().size != optionalCapabilities.size
        ) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        if (optionalCapabilities.any { it !in supportedOptionalCapabilities }) {
            return rejected(ScenePackManifestRejection.UNSUPPORTED_CAPABILITY)
        }
        val hasSkyProfile = root.has("skyProfile")
        val hasSkyCapability = optionalCapabilities.contains(V3_SKY_CAPABILITY)
        if (hasSkyProfile != hasSkyCapability) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val hasEmitterAnchors = root.has("emitterAnchors")
        val hasEmitterAnchorCapability = optionalCapabilities.contains(V4_EMITTER_ANCHOR_CAPABILITY)
        if (hasEmitterAnchors != hasEmitterAnchorCapability || (!supportsEmitterAnchor && hasEmitterAnchors)) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val hasWindDebrisSprites = root.has("windDebrisSprites")
        val hasWindDebrisCapability = optionalCapabilities.contains(V5_WIND_DEBRIS_CAPABILITY)
        if (hasWindDebrisSprites != hasWindDebrisCapability || (!supportsWindDebris && hasWindDebrisSprites)) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val hasDataFixtureCapability = V6_DATA_FIXTURE_CAPABILITY in optionalCapabilities
        val hasDataFixtureFields = root.has("dataFixtureFields")
        if (hasDataFixtureFields != hasDataFixtureCapability || (!supportsDataFixtures && hasDataFixtureFields)) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val dataFixtureFields = if (hasDataFixtureFields) {
            val fieldIds = root["dataFixtureFields"].stringArrayOrNull()
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            if (fieldIds.isEmpty() || fieldIds.size > ScenePackDataFixtureField.entries.size ||
                fieldIds.toSet().size != fieldIds.size
            ) return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            val parsedFields = fieldIds.map { fieldId ->
                ScenePackDataFixtureField.fromWireId(fieldId)
                    ?: return rejected(ScenePackManifestRejection.UNSUPPORTED_CAPABILITY)
            }
            parsedFields
        } else {
            emptyList()
        }

        val assetReferencesNode = root["assetReferences"]
        val expectedAssetReferenceCount = if (hasWindDebrisCapability) 7 else 4
        if (!assetReferencesNode.isArray || assetReferencesNode.size() != expectedAssetReferenceCount) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val assetReferences = mutableListOf<ScenePackAssetReference>()
        val referenceIds = mutableSetOf<String>()
        val paths = mutableSetOf<String>()
        for (node in assetReferencesNode) {
            if (!node.isObject || !hasExactFields(node, assetReferenceFields)) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            val refId = node["refId"].textValueOrNull()
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            val path = node["path"].textValueOrNull()
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            val mediaType = node["mediaType"].textValueOrNull()
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            val sha256 = node["sha256"].textValueOrNull()
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            if (refId.length !in 1..64 || !refId.all { it.code <= 0x7f } ||
                !v3ReferenceIdPattern.matches(refId) || !isValidV3Path(path) ||
                mediaType != SUPPORTED_MEDIA_TYPE || !sha256Pattern.matches(sha256) ||
                !referenceIds.add(refId) || !paths.add(path)
            ) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            assetReferences += ScenePackAssetReference(refId, path, mediaType, sha256)
        }

        val canvasNode = root["canvas"]
        if (!canvasNode.isObject || !hasExactFields(canvasNode, setOf("width", "height"))) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val canvasWidth = canvasNode["width"].intValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        val canvasHeight = canvasNode["height"].intValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        if (canvasWidth !in 1..V3_MAX_CANVAS_AXIS || canvasHeight !in 1..V3_MAX_CANVAS_AXIS ||
            canvasWidth.toLong() * canvasHeight.toLong() > V3_MAX_CANVAS_PIXELS
        ) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        val emitterAnchors = if (hasEmitterAnchors) {
            val anchorsNode = root["emitterAnchors"]
            if (!anchorsNode.isArray || anchorsNode.size() != 1) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            val anchorNode = anchorsNode[0]
            if (!anchorNode.isObject || !hasExactFields(anchorNode, setOf("id", "anchor"))) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            val id = anchorNode["id"].textValueOrNull()
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            if (id.length !in 1..64 || !id.all { it.code <= 0x7f } || !v3ReferenceIdPattern.matches(id)) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            val pointNode = anchorNode["anchor"]
            if (!pointNode.isObject || !hasExactFields(pointNode, setOf("x", "y"))) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            val x = pointNode["x"].intValueOrNull()
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            val y = pointNode["y"].intValueOrNull()
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            if (x !in 0 until canvasWidth || y !in 0 until canvasHeight) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            listOf(ScenePackEmitterAnchor(id, ScenePackAnchorPoint(x, y)))
        } else {
            emptyList()
        }

        val planesNode = root["planes"]
        if (!planesNode.isArray || planesNode.size() != 3) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val planes = mutableListOf<ScenePackPlaneBinding>()
        val planeRoles = mutableSetOf<ScenePackPlaneRole>()
        val usedReferences = mutableSetOf<String>()
        for (node in planesNode) {
            if (!node.isObject || !hasExactFields(node, setOf("role", "assetRef"))) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            val role = node["role"].textValueOrNull()?.let(::parsePlaneRole)
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            val assetRef = node["assetRef"].textValueOrNull()
                ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            if (!referenceIds.contains(assetRef) || !planeRoles.add(role) || !usedReferences.add(assetRef)) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            planes += ScenePackPlaneBinding(role, assetRef)
        }
        if (planeRoles != ScenePackPlaneRole.entries.toSet()) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        val receiverNode = root["receiver"]
        if (!receiverNode.isObject || !hasExactFields(receiverNode, setOf("assetRef", "planeRole", "bounds"))) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val receiverAssetRef = receiverNode["assetRef"].textValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        val receiverPlaneRole = receiverNode["planeRole"].textValueOrNull()?.let(::parsePlaneRole)
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        if (receiverPlaneRole != ScenePackPlaneRole.Foreground || !referenceIds.contains(receiverAssetRef) ||
            !usedReferences.add(receiverAssetRef)
        ) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val boundsNode = receiverNode["bounds"]
        if (!boundsNode.isObject || !hasExactFields(boundsNode, setOf("left", "top", "right", "bottom"))) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }
        val left = boundsNode["left"].intValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        val top = boundsNode["top"].intValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        val right = boundsNode["right"].intValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        val bottom = boundsNode["bottom"].intValueOrNull()
            ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        if (left < 0 || left >= right || right > canvasWidth || top < 0 || top >= bottom || bottom > canvasHeight ||
            usedReferences.size != 4 || !referenceIds.containsAll(usedReferences)
        ) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        val windDebrisSprites = if (hasWindDebrisSprites) {
            val spritesNode = root["windDebrisSprites"]
            if (!spritesNode.isArray || spritesNode.size() != 3) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            val expected = listOf(
                V5_LEAF_SINGLE_ID to "wind-debris-leaf-single",
                V5_LEAF_CLUSTER_ID to "wind-debris-leaf-cluster",
                V5_DUST_WISP_ID to "wind-debris-dust-wisp",
            )
            val sprites = mutableListOf<ScenePackWindDebrisSprite>()
            val spriteIds = mutableSetOf<String>()
            val spriteReferences = mutableSetOf<String>()
            for (index in 0..2) {
                val node = spritesNode[index]
                if (!node.isObject || !hasExactFields(node, setOf("id", "assetRef"))) {
                    return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
                }
                val id = node["id"].textValueOrNull() ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
                val assetRef = node["assetRef"].textValueOrNull()
                    ?: return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
                val target = expected[index]
                if (id != target.first || assetRef != target.second ||
                    !referenceIds.contains(assetRef) || !spriteIds.add(id) || !spriteReferences.add(assetRef)
                ) return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
                sprites += ScenePackWindDebrisSprite(
                    id,
                    assetRef,
                )
            }
            sprites
        } else {
            emptyList()
        }
        if (usedReferences + windDebrisSprites.map { it.assetRef } != referenceIds) {
            return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
        }

        val skyProfile = if (hasSkyProfile) {
            val skyNode = root["skyProfile"]
            if (!skyNode.isObject || !hasExactFields(skyNode, setOf("skyTintArgb", "horizonTintArgb")) ||
                !skyNode["skyTintArgb"].isExactInteger(V3_SKY_TINT_ARGB) ||
                !skyNode["horizonTintArgb"].isExactInteger(V3_HORIZON_TINT_ARGB)
            ) {
                return rejected(ScenePackManifestRejection.INVALID_MANIFEST)
            }
            ScenePackSkyProfile(V3_SKY_TINT_ARGB, V3_HORIZON_TINT_ARGB)
        } else {
            null
        }

        val immutableReferences = immutableList(assetReferences)
        val canvas = ScenePackCanvas(canvasWidth, canvasHeight)
        val immutablePlanes = immutableList(planes)
        val receiver = ScenePackReceiver(
            assetRef = receiverAssetRef,
            planeRole = receiverPlaneRole,
            bounds = ScenePackBounds(left, top, right, bottom),
        )
        val immutableRequiredCapabilities = immutableList(requiredCapabilities)
        val immutableOptionalCapabilities = immutableList(optionalCapabilities)
        return if (supportsDataFixtures) {
            ScenePackManifestDecodeResult.AcceptedV6(
                ScenePackManifestV6(
                    packId = packId,
                    manifestVersion = manifestVersion,
                    worldDefinitionRef = worldDefinitionRef,
                    engineCompatibility = ENGINE_COMPATIBILITY,
                    rendererPolicyVersion = rendererPolicyVersion,
                    requiredCapabilities = immutableRequiredCapabilities,
                    optionalCapabilities = immutableOptionalCapabilities,
                    assetReferences = immutableReferences,
                    canvas = canvas,
                    planes = immutablePlanes,
                    receiver = receiver,
                    skyProfile = skyProfile,
                    emitterAnchors = immutableList(emitterAnchors),
                    windDebrisSprites = immutableList(windDebrisSprites),
                    dataFixtureFields = immutableList(dataFixtureFields),
                ),
            )
        } else if (supportsWindDebris) {
            ScenePackManifestDecodeResult.AcceptedV5(
                ScenePackManifestV5(
                    packId = packId,
                    manifestVersion = manifestVersion,
                    worldDefinitionRef = worldDefinitionRef,
                    engineCompatibility = ENGINE_COMPATIBILITY,
                    rendererPolicyVersion = rendererPolicyVersion,
                    requiredCapabilities = immutableRequiredCapabilities,
                    optionalCapabilities = immutableOptionalCapabilities,
                    assetReferences = immutableReferences,
                    canvas = canvas,
                    planes = immutablePlanes,
                    receiver = receiver,
                    skyProfile = skyProfile,
                    emitterAnchors = immutableList(emitterAnchors),
                    windDebrisSprites = immutableList(windDebrisSprites),
                ),
            )
        } else if (supportsEmitterAnchor) {
            ScenePackManifestDecodeResult.AcceptedV4(
                ScenePackManifestV4(
                    packId = packId,
                    manifestVersion = manifestVersion,
                    worldDefinitionRef = worldDefinitionRef,
                    engineCompatibility = ENGINE_COMPATIBILITY,
                    rendererPolicyVersion = rendererPolicyVersion,
                    requiredCapabilities = immutableRequiredCapabilities,
                    optionalCapabilities = immutableOptionalCapabilities,
                    assetReferences = immutableReferences,
                    canvas = canvas,
                    planes = immutablePlanes,
                    receiver = receiver,
                    skyProfile = skyProfile,
                    emitterAnchors = immutableList(emitterAnchors),
                ),
            )
        } else {
            ScenePackManifestDecodeResult.AcceptedV3(
                ScenePackManifestV3(
                    packId = packId,
                    manifestVersion = manifestVersion,
                    worldDefinitionRef = worldDefinitionRef,
                    engineCompatibility = ENGINE_COMPATIBILITY,
                    rendererPolicyVersion = rendererPolicyVersion,
                    requiredCapabilities = immutableRequiredCapabilities,
                    optionalCapabilities = immutableOptionalCapabilities,
                    assetReferences = immutableReferences,
                    canvas = canvas,
                    planes = immutablePlanes,
                    receiver = receiver,
                    skyProfile = skyProfile,
                ),
            )
        }
    }

    private fun preflight(bytes: ByteArray): PreflightResult {
        var tokenCount = 0
        var crossedV2TokenLimit = false
        var depth = 0
        var rootSeen = false
        var rootClosed = false
        var rootIsObject = false
        var pendingRootField: String? = null
        var manifestVersion: PreflightVersion? = null
        var rendererPolicyVersion: PreflightVersion? = null

        try {
            preflightJsonFactory.createParser(bytes).use { parser ->
                while (true) {
                    val token = parser.nextToken() ?: break
                    tokenCount += 1
                    if (tokenCount > MAX_V2_JSON_TOKENS) crossedV2TokenLimit = true
                    if (!rootSeen) {
                        rootSeen = true
                        rootIsObject = token == com.fasterxml.jackson.core.JsonToken.START_OBJECT
                        rootClosed = token != com.fasterxml.jackson.core.JsonToken.START_OBJECT &&
                            token != com.fasterxml.jackson.core.JsonToken.START_ARRAY
                    } else if (rootClosed) {
                        return PreflightResult.Failed(
                            if (crossedV2TokenLimit) ScenePackManifestRejection.LIMIT_EXCEEDED
                            else ScenePackManifestRejection.MALFORMED_JSON,
                        )
                    }

                    if (token == com.fasterxml.jackson.core.JsonToken.FIELD_NAME && depth == 1) {
                        pendingRootField = parser.currentName
                        continue
                    }

                    if (depth == 1 && pendingRootField != null && token != com.fasterxml.jackson.core.JsonToken.END_OBJECT) {
                        val field = pendingRootField
                        val value = if (token == com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT) {
                            PreflightVersion.Integer(parser.bigIntegerValue)
                        } else {
                            PreflightVersion.WrongType
                        }
                        when (field) {
                            "manifestVersion" -> manifestVersion = value
                            "rendererPolicyVersion" -> rendererPolicyVersion = value
                        }
                        pendingRootField = null
                        if ((field == "manifestVersion" && value.isInteger(V2_MANIFEST_VERSION)) ||
                            (field == "rendererPolicyVersion" && value.isInteger(V2_RENDERER_POLICY_VERSION))
                        ) {
                            return PreflightResult.V2Signature
                        }
                    }

                    when (token) {
                        com.fasterxml.jackson.core.JsonToken.START_OBJECT,
                        com.fasterxml.jackson.core.JsonToken.START_ARRAY,
                        -> depth += 1

                        com.fasterxml.jackson.core.JsonToken.END_OBJECT,
                        com.fasterxml.jackson.core.JsonToken.END_ARRAY,
                        -> {
                            depth -= 1
                            if (depth == 0) rootClosed = true
                        }

                        else -> Unit
                    }
                }
            }
        } catch (_: StreamConstraintsException) {
            return PreflightResult.Failed(ScenePackManifestRejection.LIMIT_EXCEEDED)
        } catch (_: JsonProcessingException) {
            return PreflightResult.Failed(
                if (crossedV2TokenLimit) ScenePackManifestRejection.LIMIT_EXCEEDED
                else ScenePackManifestRejection.MALFORMED_JSON,
            )
        } catch (_: IOException) {
            return PreflightResult.Failed(
                if (crossedV2TokenLimit) ScenePackManifestRejection.LIMIT_EXCEEDED
                else ScenePackManifestRejection.MALFORMED_JSON,
            )
        }

        if (!rootSeen || !rootClosed) return PreflightResult.Failed(ScenePackManifestRejection.MALFORMED_JSON)
        return PreflightResult.Complete(rootIsObject, manifestVersion, rendererPolicyVersion)
    }

    private fun createJsonFactory(maxTokens: Int): JsonFactory = JsonFactory.builder()
        .streamReadConstraints(
            StreamReadConstraints.builder()
                .maxNestingDepth(MAX_NESTING_DEPTH)
                .maxTokenCount(maxTokens.toLong())
                .build(),
        )
        .enable(StreamReadFeature.STRICT_DUPLICATE_DETECTION)
        .build()

    private fun PreflightVersion?.integerValueOrNull(): BigInteger? =
        (this as? PreflightVersion.Integer)?.value

    private fun PreflightVersion.isInteger(value: Int): Boolean =
        this is PreflightVersion.Integer && this.value == BigInteger.valueOf(value.toLong())

    private fun JsonNode.intValueOrNull(): Int? =
        if (isIntegralNumber && canConvertToInt()) intValue() else null

    private fun JsonNode.isExactInteger(value: Int): Boolean =
        isIntegralNumber && bigIntegerValue() == BigInteger.valueOf(value.toLong())

    private fun JsonNode.stringArrayOrNull(): List<String>? {
        if (!isArray) return null
        val result = mutableListOf<String>()
        for (value in this) result += value.textValueOrNull() ?: return null
        return result
    }

    private fun fieldNames(node: JsonNode): Set<String> = buildSet {
        val names = node.fieldNames()
        while (names.hasNext()) add(names.next())
    }

    private fun parsePlaneRole(role: String): ScenePackPlaneRole? =
        ScenePackPlaneRole.values().firstOrNull { it.name == role }

    private fun isValidV3Path(path: String): Boolean {
        if (path.length !in 1..194 || !path.all { it.code <= 0x7f } || path.startsWith('/') ||
            path.contains('\\') || drivePathPrefix.containsMatchIn(path) || uriSchemePrefix.containsMatchIn(path) ||
            path == "manifest.json"
        ) {
            return false
        }
        val segments = path.split('/')
        return segments.size in 1..3 && segments.all { segment ->
            segment != "." && segment != ".." && v3PathSegmentPattern.matches(segment)
        }
    }

    private fun <T> immutableList(values: Collection<T>): List<T> =
        Collections.unmodifiableList(ArrayList(values))

    private fun isWellFormedUtf8(bytes: ByteArray): Boolean = try {
        StandardCharsets.UTF_8.newDecoder()
            .onMalformedInput(CodingErrorAction.REPORT)
            .onUnmappableCharacter(CodingErrorAction.REPORT)
            .decode(ByteBuffer.wrap(bytes))
        true
    } catch (_: CharacterCodingException) {
        false
    }

    /** Returns null for a supported version, INVALID_MANIFEST for a wrong JSON type, or UNSUPPORTED_VERSION. */
    private fun JsonNode.requireVersion(expected: Int): ScenePackManifestRejection? = when {
        !isIntegralNumber -> ScenePackManifestRejection.INVALID_MANIFEST
        bigIntegerValue() != BigInteger.valueOf(expected.toLong()) -> ScenePackManifestRejection.UNSUPPORTED_VERSION
        else -> null
    }

    private fun hasExactFields(node: JsonNode, expected: Set<String>): Boolean {
        val actual = mutableSetOf<String>()
        val names = node.fieldNames()
        while (names.hasNext()) actual += names.next()
        return actual == expected
    }

    private fun JsonNode.textValueOrNull(): String? = if (isTextual) textValue() else null

    private fun isCanonicalRelativePath(path: String): Boolean {
        if (path.isEmpty() || path.startsWith('/') || path.contains('\\')) return false
        if (drivePathPrefix.containsMatchIn(path) || uriSchemePrefix.containsMatchIn(path)) return false

        var segmentStart = 0
        for (index in path.indices) {
            if (path[index] == '/') {
                if (isInvalidPathSegment(path.substring(segmentStart, index))) return false
                segmentStart = index + 1
            }
        }
        return !isInvalidPathSegment(path.substring(segmentStart))
    }

    private fun isInvalidPathSegment(segment: String): Boolean =
        segment.isEmpty() || segment == "." || segment == ".."

    /** Null means the caller stream exceeded [MAX_MANIFEST_BYTES]. */
    private fun readBounded(input: InputStream): ByteArray? {
        val output = ByteArrayOutputStream(MAX_MANIFEST_BYTES)
        val buffer = ByteArray(4 * 1024)
        while (true) {
            val remainingWithSentinel = MAX_MANIFEST_BYTES + 1 - output.size()
            val count = input.read(buffer, 0, minOf(buffer.size, remainingWithSentinel))
            if (count < 0) break
            if (count == 0) {
                val next = input.read()
                if (next < 0) break
                if (output.size() == MAX_MANIFEST_BYTES) return null
                output.write(next)
            } else {
                if (output.size() + count > MAX_MANIFEST_BYTES) return null
                output.write(buffer, 0, count)
            }
        }
        return output.toByteArray()
    }

    private fun rejected(reason: ScenePackManifestRejection) = ScenePackManifestDecodeResult.Rejected(reason)

    private const val SUPPORTED_WORLD_DEFINITION_REF = "first-city"
    private const val SUPPORTED_CAPABILITY = "first-city.canopy.image-png"
    private const val SUPPORTED_MEDIA_TYPE = "image/png"

    private sealed interface PreflightResult {
        data object V2Signature : PreflightResult
        data class Complete(
            val rootIsObject: Boolean,
            val manifestVersion: PreflightVersion?,
            val rendererPolicyVersion: PreflightVersion?,
        ) : PreflightResult
        data class Failed(val reason: ScenePackManifestRejection) : PreflightResult
    }

    private sealed interface PreflightVersion {
        data class Integer(val value: BigInteger) : PreflightVersion
        data object WrongType : PreflightVersion
    }
}
