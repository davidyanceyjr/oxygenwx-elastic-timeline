package com.oxygen.weather.timeline.data.scenepack

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.node.ObjectNode
import java.io.ByteArrayInputStream
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.nio.charset.StandardCharsets
import java.util.zip.ZipFile
import org.junit.Assume.assumeTrue
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ScenePackManifestDecoderTest {
    @Test
    fun decodesTheSupportedManifestDeclaration() {
        val manifest = accepted(validManifest().toByteArray())

        assertEquals("first-city-canopy-baseline", manifest.packId)
        assertEquals(2, manifest.manifestVersion)
        assertEquals("first-city", manifest.worldDefinitionRef)
        assertEquals(1, manifest.engineCompatibility)
        assertEquals(1, manifest.rendererPolicyVersion)
        assertEquals(listOf("first-city.canopy.image-png"), manifest.requiredCapabilities)
        assertEquals("first-city-canopy-baseline", manifest.assetReference.refId)
        assertEquals("assets/first-city/canopy/baseline.png", manifest.assetReference.path)
        assertEquals("image/png", manifest.assetReference.mediaType)
        assertEquals("480dd857a7aa4ed7d3da62c991cf04056a364fbf04554027d9f6af6628791c89", manifest.assetReference.sha256)
    }

    @Test
    fun decodesTheApprovedV3FixtureIntoExactTypedDeclarations() {
        val manifest = acceptedV3(v3Manifest().toByteArray(StandardCharsets.UTF_8))

        assertEquals("registered-park-fixture-v3", manifest.packId)
        assertEquals(3, manifest.manifestVersion)
        assertEquals("registered-multi-plane", manifest.worldDefinitionRef)
        assertEquals(1, manifest.engineCompatibility)
        assertEquals(2, manifest.rendererPolicyVersion)
        assertEquals(
            setOf("world.planes.image-png", "world.receiver.mask-png"),
            manifest.requiredCapabilities.toSet(),
        )
        assertEquals(listOf("world.sky.fixed-tint"), manifest.optionalCapabilities)
        assertEquals(
            listOf("plane-background", "plane-middleground", "plane-foreground", "receiver-walkway"),
            manifest.assetReferences.map { it.refId },
        )
        assertEquals(
            listOf(
                "assets/world/background.png",
                "assets/world/middleground.png",
                "assets/world/foreground.png",
                "assets/world/walkway-mask.png",
            ),
            manifest.assetReferences.map { it.path },
        )
        assertEquals(
            listOf(
                "518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85",
                "335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd",
                "793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183",
                "1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed",
            ),
            manifest.assetReferences.map { it.sha256 },
        )
        assertTrue(manifest.assetReferences.all { it.mediaType == "image/png" })
        assertEquals(ScenePackCanvas(887, 1774), manifest.canvas)
        assertEquals(
            listOf(
                ScenePackPlaneBinding(ScenePackPlaneRole.Background, "plane-background"),
                ScenePackPlaneBinding(ScenePackPlaneRole.Middleground, "plane-middleground"),
                ScenePackPlaneBinding(ScenePackPlaneRole.Foreground, "plane-foreground"),
            ),
            manifest.planes,
        )
        assertEquals(
            ScenePackReceiver(
                "receiver-walkway",
                ScenePackPlaneRole.Foreground,
                ScenePackBounds(298, 1208, 698, 1773),
            ),
            manifest.receiver,
        )
        assertEquals(ScenePackSkyProfile(1_715_299_214, 1_724_023_656), manifest.skyProfile)

        val reorderedCapabilities = validV3Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "requiredCapabilities",
                mapper.createArrayNode().add("world.receiver.mask-png").add("world.planes.image-png"),
            )
        }
        assertEquals(
            manifest.requiredCapabilities.toSet(),
            acceptedV3(json(reorderedCapabilities)).requiredCapabilities.toSet(),
        )

        val immutable = manifest.assetReferences as MutableList<ScenePackAssetReference>
        var rejectedMutation = false
        try {
            immutable.clear()
        } catch (_: UnsupportedOperationException) {
            rejectedMutation = true
        }
        assertTrue("Accepted v3 collections must be unmodifiable", rejectedMutation)
    }

    @Test
    fun acceptsTheOneDefinedV3OptionalSkyOmission() {
        val root = validV3Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>("optionalCapabilities", mapper.createArrayNode())
            remove("skyProfile")
        }

        val manifest = acceptedV3(json(root))

        assertTrue(manifest.optionalCapabilities.isEmpty())
        assertEquals(null, manifest.skyProfile)
    }

    @Test
    fun decodesTheExactV5WindDebrisFixtureAndItsFourResourceOmissionShape() {
        val manifest = acceptedV5(v5Manifest().toByteArray(StandardCharsets.UTF_8))
        assertEquals("registered-park-wind-debris-v5", manifest.packId)
        assertEquals(5, manifest.manifestVersion)
        assertEquals(4, manifest.rendererPolicyVersion)
        assertEquals(7, manifest.assetReferences.size)
        assertEquals(
            listOf("park-wind-leaf-single", "park-wind-leaf-cluster", "park-wind-dust-wisp"),
            manifest.windDebrisSprites.map { it.id },
        )
        assertEquals(
            listOf("wind-debris-leaf-single", "wind-debris-leaf-cluster", "wind-debris-dust-wisp"),
            manifest.windDebrisSprites.map { it.assetRef },
        )

        val omission = validV5Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "optionalCapabilities",
                mapper.createArrayNode().add("world.sky.fixed-tint").add("world.fixture.emitter-anchor"),
            )
            remove("windDebrisSprites")
            set<com.fasterxml.jackson.databind.JsonNode>(
                "assetReferences",
                mapper.createArrayNode().add(this["assetReferences"][0]).add(this["assetReferences"][1])
                    .add(this["assetReferences"][2]).add(this["assetReferences"][3]),
            )
        }
        val omitted = acceptedV5(json(omission))
        assertEquals(4, omitted.assetReferences.size)
        assertTrue(omitted.windDebrisSprites.isEmpty())
        assertFalse(omitted.optionalCapabilities.contains("world.wind-debris.sprites-png"))
    }

    @Test
    fun decodesV6FixtureFieldSubsetsWithoutChangingTheFourOrSevenResourceContract() {
        val manifest = acceptedV6(json(validV6Root()))
        assertEquals(6, manifest.manifestVersion)
        assertEquals(5, manifest.rendererPolicyVersion)
        assertEquals(7, manifest.assetReferences.size)
        assertEquals(
            listOf(
                ScenePackDataFixtureField.PRECIPITATION_PROBABILITY,
                ScenePackDataFixtureField.RAIN_AMOUNT,
            ),
            manifest.dataFixtureFields,
        )

        val probabilityOnly = validV6Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "dataFixtureFields",
                mapper.createArrayNode().add(ScenePackDataFixtureField.PRECIPITATION_PROBABILITY.wireId),
            )
        }
        assertEquals(
            listOf(ScenePackDataFixtureField.PRECIPITATION_PROBABILITY),
            acceptedV6(json(probabilityOnly)).dataFixtureFields,
        )

        val rainOnly = validV6Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "dataFixtureFields",
                mapper.createArrayNode().add(ScenePackDataFixtureField.RAIN_AMOUNT.wireId),
            )
        }
        assertEquals(
            listOf(ScenePackDataFixtureField.RAIN_AMOUNT),
            acceptedV6(json(rainOnly)).dataFixtureFields,
        )

        val noCapability = validV6Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>("optionalCapabilities", mapper.createArrayNode())
            remove("dataFixtureFields")
            remove("skyProfile")
            remove("emitterAnchors")
            remove("windDebrisSprites")
            set<com.fasterxml.jackson.databind.JsonNode>(
                "assetReferences",
                mapper.createArrayNode().add(this["assetReferences"][0]).add(this["assetReferences"][1])
                    .add(this["assetReferences"][2]).add(this["assetReferences"][3]),
            )
        }
        assertTrue(acceptedV6(json(noCapability)).dataFixtureFields.isEmpty())
    }

    @Test
    fun rejectsIncompleteMalformedDuplicateAndUnknownV6FixtureDeclarations() {
        val omittedOptionalCapabilities = validV6Root().apply { remove("optionalCapabilities") }
        reject(json(omittedOptionalCapabilities), ScenePackManifestRejection.INVALID_MANIFEST)

        val malformedOptionalCapabilities = validV6Root().apply { put("optionalCapabilities", "world.data-fixtures.hourly") }
        reject(json(malformedOptionalCapabilities), ScenePackManifestRejection.INVALID_MANIFEST)

        val emptyFields = validV6Root().apply { set<com.fasterxml.jackson.databind.JsonNode>("dataFixtureFields", mapper.createArrayNode()) }
        reject(json(emptyFields), ScenePackManifestRejection.INVALID_MANIFEST)

        val duplicateFields = validV6Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "dataFixtureFields",
                mapper.createArrayNode().add(ScenePackDataFixtureField.RAIN_AMOUNT.wireId)
                    .add(ScenePackDataFixtureField.RAIN_AMOUNT.wireId),
            )
        }
        reject(json(duplicateFields), ScenePackManifestRejection.INVALID_MANIFEST)

        val unknownField = validV6Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>("dataFixtureFields", mapper.createArrayNode().add("weather.temperature"))
        }
        reject(json(unknownField), ScenePackManifestRejection.UNSUPPORTED_CAPABILITY)

        val malformedFields = validV6Root().apply { set<com.fasterxml.jackson.databind.JsonNode>("dataFixtureFields", mapper.createArrayNode().add(4)) }
        reject(json(malformedFields), ScenePackManifestRejection.INVALID_MANIFEST)

        val wrongFieldsType = validV6Root().apply { put("dataFixtureFields", "weather.rain-amount") }
        reject(json(wrongFieldsType), ScenePackManifestRejection.INVALID_MANIFEST)

        val capabilityWithoutFields = validV6Root().apply { remove("dataFixtureFields") }
        reject(json(capabilityWithoutFields), ScenePackManifestRejection.INVALID_MANIFEST)

        val fieldsWithoutCapability = validV6Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>("optionalCapabilities", mapper.createArrayNode())
            remove("skyProfile")
            remove("emitterAnchors")
            remove("windDebrisSprites")
            set<com.fasterxml.jackson.databind.JsonNode>(
                "assetReferences",
                mapper.createArrayNode().add(this["assetReferences"][0]).add(this["assetReferences"][1])
                    .add(this["assetReferences"][2]).add(this["assetReferences"][3]),
            )
        }
        reject(json(fieldsWithoutCapability), ScenePackManifestRejection.INVALID_MANIFEST)

        val unsupportedCapability = validV6Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "optionalCapabilities",
                mapper.createArrayNode().add("world.unknown"),
            )
        }
        reject(json(unsupportedCapability), ScenePackManifestRejection.UNSUPPORTED_CAPABILITY)
    }

    @Test
    fun rejectsV5PartialDuplicateUnknownAndInvalidWindDebrisDeclarations() {
        val incomplete = validV5Root().apply {
            val sprites = mapper.createArrayNode().add(this["windDebrisSprites"][0])
            set<com.fasterxml.jackson.databind.JsonNode>("windDebrisSprites", sprites)
        }
        reject(json(incomplete), ScenePackManifestRejection.INVALID_MANIFEST)

        val duplicateId = validV5Root().apply {
            (this["windDebrisSprites"][1] as ObjectNode).put("id", "park-wind-leaf-single")
        }
        reject(json(duplicateId), ScenePackManifestRejection.INVALID_MANIFEST)

        val extraField = validV5Root().apply {
            (this["windDebrisSprites"][0] as ObjectNode).put("band", "behind-middleground")
        }
        reject(json(extraField), ScenePackManifestRejection.INVALID_MANIFEST)

        val wrongAssetReference = validV5Root().apply {
            (this["windDebrisSprites"][0] as ObjectNode).put("assetRef", "unregistered-sprite")
        }
        reject(json(wrongAssetReference), ScenePackManifestRejection.INVALID_MANIFEST)

        val unpairedCapability = validV5Root().apply {
            remove("windDebrisSprites")
        }
        reject(json(unpairedCapability), ScenePackManifestRejection.INVALID_MANIFEST)
    }

    @Test
    fun dispatchesVersionPairsAndKeepsV2SignatureRejections() {
        val v2ManifestVersionMismatch = validRoot().apply { put("manifestVersion", 3) }
        reject(json(v2ManifestVersionMismatch), ScenePackManifestRejection.UNSUPPORTED_VERSION)

        val v2PolicyMismatch = validRoot().apply { put("rendererPolicyVersion", 2) }
        reject(json(v2PolicyMismatch), ScenePackManifestRejection.UNSUPPORTED_VERSION)

        val v2RendererSignatureMismatch = validRoot().apply {
            put("manifestVersion", 3)
            put("rendererPolicyVersion", 1)
        }
        reject(json(v2RendererSignatureMismatch), ScenePackManifestRejection.UNSUPPORTED_VERSION)

        val v2ShapeWithV3Pair = validRoot().apply {
            put("manifestVersion", 3)
            put("rendererPolicyVersion", 2)
        }
        reject(json(v2ShapeWithV3Pair), ScenePackManifestRejection.INVALID_MANIFEST)

        val unsupportedPair = validV3Root().apply {
            put("manifestVersion", 4)
            put("rendererPolicyVersion", 2)
        }
        reject(json(unsupportedPair), ScenePackManifestRejection.UNSUPPORTED_VERSION)

        val missingManifestVersion = validV3Root().apply { remove("manifestVersion") }
        reject(json(missingManifestVersion), ScenePackManifestRejection.INVALID_MANIFEST)

        val wrongManifestVersionType = validV3Root().apply { put("manifestVersion", "3") }
        reject(json(wrongManifestVersionType), ScenePackManifestRejection.INVALID_MANIFEST)

        val missingPolicyVersion = validV3Root().apply { remove("rendererPolicyVersion") }
        reject(json(missingPolicyVersion), ScenePackManifestRejection.INVALID_MANIFEST)

        val decimalPolicyVersion = validV3Root().apply { put("rendererPolicyVersion", 2.0) }
        reject(json(decimalPolicyVersion), ScenePackManifestRejection.INVALID_MANIFEST)
    }

    @Test
    fun mapsV3EngineCompatibilityTypesAndValuesPrecisely() {
        assertEquals(1, acceptedV3(v3Manifest().toByteArray()).engineCompatibility)

        val unsupported = validV3Root().apply { put("engineCompatibility", 2) }
        reject(json(unsupported), ScenePackManifestRejection.UNSUPPORTED_VERSION)

        val wrongType = validV3Root().apply { put("engineCompatibility", "1") }
        reject(json(wrongType), ScenePackManifestRejection.INVALID_MANIFEST)

        val missing = validV3Root().apply { remove("engineCompatibility") }
        reject(json(missing), ScenePackManifestRejection.INVALID_MANIFEST)
    }

    @Test
    fun rejectsUnknownV3CapabilitiesAndInvalidCapabilityShape() {
        val unknownRequired = validV3Root().apply {
            val capabilities = mapper.createArrayNode().add("world.planes.image-png").add("unknown.required")
            set<com.fasterxml.jackson.databind.JsonNode>("requiredCapabilities", capabilities)
        }
        reject(json(unknownRequired), ScenePackManifestRejection.UNSUPPORTED_CAPABILITY)

        val unknownOptional = validV3Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "optionalCapabilities",
                mapper.createArrayNode().add("unknown.optional"),
            )
        }
        reject(json(unknownOptional), ScenePackManifestRejection.UNSUPPORTED_CAPABILITY)

        val duplicateRequired = validV3Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "requiredCapabilities",
                mapper.createArrayNode().add("world.planes.image-png").add("world.planes.image-png"),
            )
        }
        reject(json(duplicateRequired), ScenePackManifestRejection.INVALID_MANIFEST)

        val wrongOptionalItemType = validV3Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>("optionalCapabilities", mapper.createArrayNode().add(3))
        }
        reject(json(wrongOptionalItemType), ScenePackManifestRejection.INVALID_MANIFEST)
    }

    @Test
    fun rejectsMalformedV3ReferencesRolesGeometryAndSkyValues() {
        val duplicatePath = validV3Root().apply {
            (this["assetReferences"][1] as ObjectNode).put("path", "assets/world/background.png")
        }
        reject(json(duplicatePath), ScenePackManifestRejection.INVALID_MANIFEST)

        val unresolvedPlaneReference = validV3Root().apply {
            (this["planes"][0] as ObjectNode).put("assetRef", "not-declared")
        }
        reject(json(unresolvedPlaneReference), ScenePackManifestRejection.INVALID_MANIFEST)

        val duplicatePlaneRole = validV3Root().apply {
            (this["planes"][1] as ObjectNode).put("role", "Background")
        }
        reject(json(duplicatePlaneRole), ScenePackManifestRejection.INVALID_MANIFEST)

        val outOfCanvasBounds = validV3Root().apply {
            ((this["receiver"] as ObjectNode)["bounds"] as ObjectNode).put("right", 888)
        }
        reject(json(outOfCanvasBounds), ScenePackManifestRejection.INVALID_MANIFEST)

        val unknownSkyValue = validV3Root().apply {
            (this["skyProfile"] as ObjectNode).put("skyTintArgb", 1)
        }
        reject(json(unknownSkyValue), ScenePackManifestRejection.INVALID_MANIFEST)

        val skyCapabilityWithoutProfile = validV3Root().apply { remove("skyProfile") }
        reject(json(skyCapabilityWithoutProfile), ScenePackManifestRejection.INVALID_MANIFEST)

        val profileWithoutSkyCapability = validV3Root().apply {
            set<com.fasterxml.jackson.databind.JsonNode>("optionalCapabilities", mapper.createArrayNode())
        }
        reject(json(profileWithoutSkyCapability), ScenePackManifestRejection.INVALID_MANIFEST)
    }

    @Test
    fun rejectsInvalidUtf8OnV3ButPreservesV2ParserEncodingBehavior() {
        val v2Utf16 = validManifest().toByteArray(StandardCharsets.UTF_16)
        assertEquals("first-city-canopy-baseline", accepted(v2Utf16).packId)

        val v3Utf16 = v3Manifest().toByteArray(StandardCharsets.UTF_16)
        reject(v3Utf16, ScenePackManifestRejection.MALFORMED_JSON)

        val invalidUtf8 = v3Manifest().toByteArray(StandardCharsets.UTF_8).also { bytes ->
            val marker = "registered-park-fixture-v3".toByteArray(StandardCharsets.UTF_8)
            val offset = bytes.indexOfSubsequence(marker)
            assertTrue(offset >= 0)
            bytes[offset + marker.size - 2] = 0xc3.toByte()
        }
        reject(invalidUtf8, ScenePackManifestRejection.MALFORMED_JSON)
    }

    @Test
    fun decodesManifestFromTheGeneratedPackWhenArtifactIsProvided() {
        val artifactPath = System.getenv(ARTIFACT_ENV)
        assumeTrue("Set $ARTIFACT_ENV to run the artifact-backed acceptance case", !artifactPath.isNullOrBlank())

        ZipFile(artifactPath!!).use { zip ->
            val entry = zip.getEntry("manifest.json")
            assertTrue("The generated pack must contain a root manifest.json", entry != null)
            zip.getInputStream(entry).use { input ->
                val manifest = accepted(input)
                assertEquals("first-city-canopy-baseline", manifest.packId)
                assertEquals("assets/first-city/canopy/baseline.png", manifest.assetReference.path)
            }
        }
    }

    @Test
    fun rejectsMalformedDuplicateAndTrailingJson() {
        reject("{".toByteArray(), ScenePackManifestRejection.MALFORMED_JSON)
        reject(
            validManifest().replaceFirst("\"packId\":", "\"packId\":\"duplicate\",\"packId\":").toByteArray(),
            ScenePackManifestRejection.MALFORMED_JSON,
        )
        reject(
            validManifest().replaceFirst("\"refId\":", "\"refId\":\"duplicate\",\"refId\":").toByteArray(),
            ScenePackManifestRejection.MALFORMED_JSON,
        )
        reject((validManifest() + " {} ").toByteArray(), ScenePackManifestRejection.MALFORMED_JSON)
        reject(
            v3Manifest().replaceFirst("\"packId\":", "\"packId\":\"duplicate\",\"packId\":").toByteArray(),
            ScenePackManifestRejection.MALFORMED_JSON,
        )
        reject((v3Manifest() + " {} ").toByteArray(), ScenePackManifestRejection.MALFORMED_JSON)
    }

    @Test
    fun rejectsWrongRootShapeAndMissingExtraOrWrongTypeFields() {
        reject("[]".toByteArray(), ScenePackManifestRejection.INVALID_MANIFEST)

        val missing = validRoot().apply { remove("packId") }
        reject(json(missing), ScenePackManifestRejection.INVALID_MANIFEST)

        val extra = validRoot().apply { put("unexpected", "value") }
        reject(json(extra), ScenePackManifestRejection.INVALID_MANIFEST)

        val wrongPackIdType = validRoot().apply { put("packId", 9) }
        reject(json(wrongPackIdType), ScenePackManifestRejection.INVALID_MANIFEST)

        val wrongVersionType = validRoot().apply { put("manifestVersion", "2") }
        reject(json(wrongVersionType), ScenePackManifestRejection.INVALID_MANIFEST)

        val missingAssetField = validRoot().apply { assetObject().remove("sha256") }
        reject(json(missingAssetField), ScenePackManifestRejection.INVALID_MANIFEST)

        val extraAssetField = validRoot().apply { assetObject().put("unexpected", "value") }
        reject(json(extraAssetField), ScenePackManifestRejection.INVALID_MANIFEST)

        val wrongAssetFieldType = validRoot().apply { assetObject().put("path", 3) }
        reject(json(wrongAssetFieldType), ScenePackManifestRejection.INVALID_MANIFEST)
    }

    @Test
    fun rejectsInvalidPackIdentityAndWorldReference() {
        val invalidPackId = validRoot().apply { put("packId", "First_City") }
        reject(json(invalidPackId), ScenePackManifestRejection.INVALID_MANIFEST)

        val unsupportedWorld = validRoot().apply { put("worldDefinitionRef", "minimal-open-landscape") }
        reject(json(unsupportedWorld), ScenePackManifestRejection.INVALID_MANIFEST)
    }

    @Test
    fun distinguishesUnsupportedVersionsFromWrongJsonTypes() {
        listOf(
            "manifestVersion" to 3,
            "engineCompatibility" to 2,
            "rendererPolicyVersion" to 2,
        ).forEach { (field, value) ->
            val changed = validRoot().apply { put(field, value) }
            reject(json(changed), ScenePackManifestRejection.UNSUPPORTED_VERSION, field)
        }
    }

    @Test
    fun distinguishesUnsupportedCapabilitiesFromInvalidCapabilityShape() {
        val unsupported = validRoot().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "requiredCapabilities",
                mapper.createArrayNode().add("unknown.capability"),
            )
        }
        reject(json(unsupported), ScenePackManifestRejection.UNSUPPORTED_CAPABILITY)

        val multiple = validRoot().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "requiredCapabilities",
                mapper.createArrayNode().add("first-city.canopy.image-png").add("unknown.capability"),
            )
        }
        reject(json(multiple), ScenePackManifestRejection.INVALID_MANIFEST)

        val wrongItemType = validRoot().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "requiredCapabilities",
                mapper.createArrayNode().add(5),
            )
        }
        reject(json(wrongItemType), ScenePackManifestRejection.INVALID_MANIFEST)
    }

    @Test
    fun rejectsInvalidAssetReferenceValues() {
        val emptyRefId = validRoot().apply { assetObject().put("refId", "") }
        reject(json(emptyRefId), ScenePackManifestRejection.INVALID_MANIFEST)

        val unsupportedMediaType = validRoot().apply { assetObject().put("mediaType", "image/jpeg") }
        reject(json(unsupportedMediaType), ScenePackManifestRejection.INVALID_MANIFEST)

        val uppercaseSha = validRoot().apply {
            assetObject().put("sha256", "A".repeat(64))
        }
        reject(json(uppercaseSha), ScenePackManifestRejection.INVALID_MANIFEST)
    }

    @Test
    fun rejectsEveryNoncanonicalAssetPathFormAsInvalidManifest() {
        val invalidPaths = listOf(
            "",
            "/assets/first-city/canopy/baseline.png",
            "C:/assets/first-city/canopy/baseline.png",
            "https://example.test/baseline.png",
            "assets\\first-city\\canopy\\baseline.png",
            "assets//baseline.png",
            "assets/first-city/canopy/baseline.png/",
            "assets/./baseline.png",
            "assets/../baseline.png",
        )

        invalidPaths.forEach { path ->
            val changed = validRoot().apply { assetObject().put("path", path) }
            reject(json(changed), ScenePackManifestRejection.INVALID_MANIFEST, "path=$path")
        }
    }

    @Test
    fun rejectsManifestByteNestingAndTokenLimitOverruns() {
        val oversized = validManifest().toByteArray() + ByteArray(
            ScenePackManifestDecoder.MAX_MANIFEST_BYTES + 1,
        ) { ' '.code.toByte() }
        reject(oversized, ScenePackManifestRejection.LIMIT_EXCEEDED)

        reject(
            "{\"x\":[[[[[]]]]]}".toByteArray(),
            ScenePackManifestRejection.LIMIT_EXCEEDED,
        )

        val v2TooManyTokens = validRoot().apply {
            set<com.fasterxml.jackson.databind.JsonNode>(
                "requiredCapabilities",
                mapper.createArrayNode().also { array -> repeat(130) { array.add("capability-$it") } },
            )
        }
        reject(json(v2TooManyTokens), ScenePackManifestRejection.LIMIT_EXCEEDED)

        val v3TooManyTokens = mapper.writeValueAsBytes(List(260) { 0 })
        reject(v3TooManyTokens, ScenePackManifestRejection.LIMIT_EXCEEDED)

        val syntaxAfterV2Threshold = mapper.writeValueAsString(List(130) { 0 }) + " {}"
        reject(syntaxAfterV2Threshold.toByteArray(), ScenePackManifestRejection.LIMIT_EXCEEDED)
    }

    @Test
    fun reportsStreamReadFailureWithoutParsingPartialBytes() {
        val input = FailingAfterPrefixInputStream(validManifest().toByteArray())
        val result = ScenePackManifestDecoder.decode(input)

        assertEquals(
            ScenePackManifestRejection.INPUT_READ_FAILURE,
            (result as ScenePackManifestDecodeResult.Rejected).reason,
        )
    }

    @Test
    fun leavesTheCallerOwnedInputStreamOpen() {
        val input = CloseTrackingInputStream(validManifest().toByteArray())

        accepted(input)

        assertFalse(input.wasClosed)
    }

    private fun accepted(bytes: ByteArray): ScenePackManifest =
        accepted(ByteArrayInputStream(bytes))

    private fun accepted(input: InputStream): ScenePackManifest =
        when (val result = ScenePackManifestDecoder.decode(input)) {
            is ScenePackManifestDecodeResult.Accepted -> result.manifest
            is ScenePackManifestDecodeResult.AcceptedV3 -> error("Expected a v2 manifest, got v3")
            is ScenePackManifestDecodeResult.AcceptedV4 -> error("Expected a v2 manifest, got v4")
            is ScenePackManifestDecodeResult.AcceptedV5 -> error("Expected a v2 manifest, got v5")
            is ScenePackManifestDecodeResult.AcceptedV6 -> error("Expected a v2 manifest, got v6")
            is ScenePackManifestDecodeResult.Rejected -> error("Expected accepted manifest, got ${result.reason}")
        }

    private fun acceptedV3(bytes: ByteArray): ScenePackManifestV3 =
        when (val result = ScenePackManifestDecoder.decode(ByteArrayInputStream(bytes))) {
            is ScenePackManifestDecodeResult.AcceptedV3 -> result.manifest
            is ScenePackManifestDecodeResult.Accepted -> error("Expected a v3 manifest, got v2")
            is ScenePackManifestDecodeResult.AcceptedV4 -> error("Expected a v3 manifest, got v4")
            is ScenePackManifestDecodeResult.AcceptedV5 -> error("Expected a v3 manifest, got v5")
            is ScenePackManifestDecodeResult.AcceptedV6 -> error("Expected a v3 manifest, got v6")
            is ScenePackManifestDecodeResult.Rejected -> error("Expected accepted v3 manifest, got ${result.reason}")
        }

    private fun acceptedV5(bytes: ByteArray): ScenePackManifestV5 =
        when (val result = ScenePackManifestDecoder.decode(ByteArrayInputStream(bytes))) {
            is ScenePackManifestDecodeResult.AcceptedV5 -> result.manifest
            is ScenePackManifestDecodeResult.Rejected -> error("Expected accepted v5 manifest, got ${result.reason}")
            else -> error("Expected a v5 manifest, got $result")
        }

    private fun acceptedV6(bytes: ByteArray): ScenePackManifestV6 =
        when (val result = ScenePackManifestDecoder.decode(ByteArrayInputStream(bytes))) {
            is ScenePackManifestDecodeResult.AcceptedV6 -> result.manifest
            is ScenePackManifestDecodeResult.Rejected -> error("Expected accepted v6 manifest, got ${result.reason}")
            else -> error("Expected a v6 manifest, got $result")
        }

    private fun reject(bytes: ByteArray, reason: ScenePackManifestRejection, message: String = "") {
        val result = ScenePackManifestDecoder.decode(ByteArrayInputStream(bytes))
        assertTrue("Expected rejection $reason $message, got $result", result is ScenePackManifestDecodeResult.Rejected)
        assertEquals(message, reason, (result as ScenePackManifestDecodeResult.Rejected).reason)
    }

    private fun validRoot(): ObjectNode = mapper.readTree(validManifest()) as ObjectNode

    private fun validV3Root(): ObjectNode = mapper.readTree(v3Manifest()) as ObjectNode

    private fun validV5Root(): ObjectNode = mapper.readTree(v5Manifest()) as ObjectNode

    private fun validV6Root(): ObjectNode = (mapper.readTree(v5Manifest()) as ObjectNode).apply {
        put("packId", "registered-park-data-fixture-v6")
        put("manifestVersion", 6)
        put("rendererPolicyVersion", 5)
        set<com.fasterxml.jackson.databind.JsonNode>(
            "optionalCapabilities",
            mapper.createArrayNode().add("world.sky.fixed-tint").add("world.fixture.emitter-anchor")
                .add("world.wind-debris.sprites-png").add("world.data-fixtures.hourly"),
        )
        set<com.fasterxml.jackson.databind.JsonNode>(
            "dataFixtureFields",
            mapper.createArrayNode().add(ScenePackDataFixtureField.PRECIPITATION_PROBABILITY.wireId)
                .add(ScenePackDataFixtureField.RAIN_AMOUNT.wireId),
        )
    }

    private fun ObjectNode.assetObject(): ObjectNode = this["assetReferences"][0] as ObjectNode

    private fun json(root: ObjectNode): ByteArray = mapper.writeValueAsBytes(root)

    private fun v3Manifest(): String =
        File("..", V3_FIXTURE_MANIFEST).readText(StandardCharsets.UTF_8)

    private fun v5Manifest(): String =
        File("..", V5_FIXTURE_MANIFEST).readText(StandardCharsets.UTF_8)

    private fun validManifest(): String =
        """
        {
          "packId": "first-city-canopy-baseline",
          "manifestVersion": 2,
          "worldDefinitionRef": "first-city",
          "engineCompatibility": 1,
          "rendererPolicyVersion": 1,
          "requiredCapabilities": ["first-city.canopy.image-png"],
          "assetReferences": [{
            "refId": "first-city-canopy-baseline",
            "path": "assets/first-city/canopy/baseline.png",
            "mediaType": "image/png",
            "sha256": "480dd857a7aa4ed7d3da62c991cf04056a364fbf04554027d9f6af6628791c89"
          }]
        }
        """.trimIndent()

    private class FailingAfterPrefixInputStream(private val prefix: ByteArray) : InputStream() {
        private var prefixReturned = false

        override fun read(): Int = throw IOException("simulated stream read failure")

        override fun read(buffer: ByteArray, offset: Int, length: Int): Int {
            if (prefixReturned) throw IOException("simulated stream read failure")
            prefixReturned = true
            val count = minOf(prefix.size, length)
            System.arraycopy(prefix, 0, buffer, offset, count)
            return count
        }
    }

    private class CloseTrackingInputStream(bytes: ByteArray) : ByteArrayInputStream(bytes) {
        var wasClosed = false
            private set

        override fun close() {
            wasClosed = true
            super.close()
        }
    }

    private fun ByteArray.indexOfSubsequence(subsequence: ByteArray): Int {
        if (subsequence.isEmpty() || subsequence.size > size) return -1
        return (0..(size - subsequence.size)).firstOrNull { start ->
            subsequence.indices.all { index -> this[start + index] == subsequence[index] }
        } ?: -1
    }

    companion object {
        private const val ARTIFACT_ENV = "OX26_PACK_ARTIFACT"
        private const val V3_FIXTURE_MANIFEST = "docs/scene-pack-examples/multi-plane-fixture-v3/manifest.json"
        private const val V5_FIXTURE_MANIFEST = "docs/scene-pack-examples/multi-plane-fixture-v5/manifest.json"
        private val mapper = ObjectMapper()
    }
}
