package com.oxygen.weather.timeline.data.scenepack

import java.io.ByteArrayOutputStream
import java.io.DataOutputStream
import java.io.File
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.security.MessageDigest
import java.util.zip.CRC32
import java.util.zip.DeflaterOutputStream
import java.util.zip.ZipFile
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.node.ArrayNode
import com.fasterxml.jackson.databind.node.ObjectNode
import com.oxygen.weather.timeline.ui.WorldPackDefinitionAdmission
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class ScenePackInstallerTest {
    @Rule
    @JvmField
    val temporaryFolder = TemporaryFolder()

    @Test
    fun urbanParkIsTheBundledFreeDefaultAndLivingUrbanParkRemainsSelectable() {
        val catalog = InstalledThemeCatalog.query(
            InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA,
            emptyList(),
        )

        val bundledFree = catalog.single { it.id == InstalledThemeCatalog.BUNDLED_FREE_THEME_ID }
        assertEquals("urban-park", bundledFree.id.value)
        assertEquals("Urban Park", bundledFree.displayName)
        assertEquals(InstalledThemeOrigin.BUNDLED_FREE, bundledFree.origin)
        assertEquals("urban-park-content-v1", bundledFree.version?.value)

        val selectable = catalog.single { it.id == InstalledThemeCatalog.BUNDLED_SELECTABLE_THEME_ID }
        assertEquals("living-urban-park", selectable.id.value)
        assertEquals("Living Urban Park", selectable.displayName)
        assertEquals(InstalledThemeOrigin.BUNDLED_SELECTABLE, selectable.origin)
        assertEquals("living-urban-park-content-v1", selectable.version?.value)
    }

    @Test
    fun commitsAcceptedBytesAndComposesTheAppOwnedCompatibleEntry() {
        val appFiles = temporaryFolder.newFolder("app-files")
        val archive = writePack("pack-atomic", smallPng())
        val installer = ScenePackInstaller(appFiles)

        val result = installer.install(archive, "OX-57 local test data", "ox57-installed-test-v1")

        assertEquals("$result", ScenePackInstallOutcome.INSTALLED, result.outcome)
        assertEquals("pack-atomic", result.packId)
        assertEquals("ox57-installed-test-v1", result.currentRegistration?.version?.value)
        val bundledFixture = BundledFreeThemeMetadata(
            displayName = "Debug bundled-free fixture",
            version = InstalledThemeVersion("ox57-debug-fixture-v1"),
        )
        val catalog = installer.queryCatalog(bundledFixture)
        val bundled = catalog.single { it.id == InstalledThemeCatalog.BUNDLED_FREE_THEME_ID }
        val installed = catalog.single { it.id == InstalledThemeId("pack-atomic") }
        assertEquals("Debug bundled-free fixture", bundled.displayName)
        assertEquals("ox57-debug-fixture-v1", bundled.version?.value)
        assertEquals(InstalledThemeOrigin.APP_OWNED, installed.origin)
        assertEquals(InstalledThemeValidity.COMPATIBLE, installed.validity)
        assertEquals("OX-57 local test data", installed.displayName)
        assertEquals("ox57-installed-test-v1", installed.version?.value)
        assertNoBundledFixtureValuesInStorage(appFiles)

        val resource = File(appFiles, "installed-scene-packs/pack-atomic/generations")
            .walkTopDown().single { it.isFile && it.name.endsWith(".png") }
        assertArrayEquals(smallPng(), Files.readAllBytes(resource.toPath()))
    }

    @Test
    fun interruptedReplacementKeepsTheCommittedGenerationAndHidesTheCandidate() {
        val appFiles = temporaryFolder.newFolder("app-files")
        val firstBytes = smallPng("first")
        val replacementBytes = smallPng("replacement")
        val firstArchive = writePack("pack-atomic", firstBytes)
        val replacementArchive = writePack("pack-atomic", replacementBytes)
        val installer = ScenePackInstaller(appFiles)

        val first = installer.install(firstArchive, "First local test data", "ox57-first-test-v1")
        assertEquals("$first", ScenePackInstallOutcome.INSTALLED, first.outcome)
        val firstIdentity = first.contentIdentity
        val failedReplacement = installer.install(
            archiveFile = replacementArchive,
            displayName = "Replacement local test data",
            version = "ox57-replacement-test-v1",
            interruptAfterFirstResourceWrite = true,
        )

        assertEquals(ScenePackInstallOutcome.INTERRUPTED, failedReplacement.outcome)
        assertTrue(firstIdentity != failedReplacement.contentIdentity)
        assertEquals("ox57-first-test-v1", failedReplacement.currentRegistration?.version?.value)
        val catalog = installer.queryCatalog(
            BundledFreeThemeMetadata("Debug bundled-free fixture", InstalledThemeVersion("ox57-debug-fixture-v1")),
        )
        val installed = catalog.single { it.id == InstalledThemeId("pack-atomic") }
        assertEquals("ox57-first-test-v1", installed.version?.value)
        assertEquals(InstalledThemeValidity.COMPATIBLE, installed.validity)
        assertFalse(catalog.any { it.id == InstalledThemeId("pack-atomic") && it.version?.value == "ox57-replacement-test-v1" })

        val packRoot = File(appFiles, "installed-scene-packs/pack-atomic")
        assertFalse(File(packRoot, "staging").exists())
        assertEquals(1, File(packRoot, "generations").listFiles()!!.size)
        val currentResource = File(packRoot, "generations").walkTopDown()
            .single { it.isFile && it.name.endsWith(".png") }
        assertArrayEquals(firstBytes, Files.readAllBytes(currentResource.toPath()))
    }

    @Test
    fun installsRealV3FixtureAsAnExactGenerationAndFreshInstallerResolvesIt() {
        val archive = v3FixtureArchive()
        val appFiles = temporaryFolder.newFolder("v3-app-files")
        val installer = ScenePackInstaller(appFiles)

        val installed = installer.install(archive, "Registered Park fixture", "run1-v3-test")

        assertEquals("$installed", ScenePackInstallOutcome.INSTALLED, installed.outcome)
        assertEquals("registered-park-fixture-v3", installed.packId)
        assertEquals("sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e", installed.contentIdentity)
        val packRoot = File(appFiles, "installed-scene-packs/registered-park-fixture-v3")
        val pointerBytes = Files.readAllBytes(File(packRoot, "current-generation").toPath())
        val generation = File(packRoot, "generations").listFiles()!!.single()
        val recordFile = generation.listFiles()!!.single { it.name.matches(Regex("install-[a-f0-9]{32}\\.bin")) }
        val recordBytes = Files.readAllBytes(recordFile.toPath())
        val persisted = ScenePackInstallRecordCodec.decode(recordBytes) as? PersistedScenePackRecordV3
            ?: throw AssertionError("Expected a schema 2 v3 install record")
        assertEquals(2, java.io.DataInputStream(recordBytes.inputStream()).use { it.readInt(); it.readInt() })
        assertTrue(recordFile.length() <= ScenePackInstallLimits.MAX_V3_RECORD_BYTES)
        assertEquals(3_916_742L, persisted.resourceReferences.sumOf { reference ->
            File(generation, reference.path).length()
        })
        assertEquals(persisted.manifest.assetReferences, persisted.resourceReferences)
        assertEquals(installed.contentIdentity, persisted.contentIdentity)

        val expectedManifestBytes: ByteArray
        val expectedResources = LinkedHashMap<String, ByteArray>()
        ZipFile(archive).use { zip ->
            expectedManifestBytes = zip.getInputStream(zip.getEntry("manifest.json")).use { it.readBytes() }
            persisted.resourceReferences.forEach { reference ->
                expectedResources[reference.path] = zip.getInputStream(zip.getEntry(reference.path)).use { it.readBytes() }
            }
        }
        assertArrayEquals(expectedManifestBytes, persisted.manifestBytes)
        val actualFiles = generation.walkTopDown().filter { it.isFile }.map { it.relativeTo(generation).invariantSeparatorsPath }.toSet()
        assertEquals(persisted.resourceReferences.map { it.path }.toSet() + recordFile.name, actualFiles)
        val actualNodes = generation.walkTopDown().count().toLong()
        assertEquals(ScenePackInstallLimits.materializedNodeCount(persisted.resourceReferences.map { it.path }), actualNodes)

        val freshInstaller = ScenePackInstaller(appFiles)
        val catalog = freshInstaller.restoreCatalog(testBundledMetadata())
        val entry = catalog.single { it.id == InstalledThemeId("registered-park-fixture-v3") }
        assertEquals(InstalledThemeValidity.COMPATIBLE, entry.validity)
        assertEquals("run1-v3-test", entry.version?.value)
        val resolved = freshInstaller.resolveCurrentGenerationV3(entry)
            ?: throw AssertionError("Fresh installer did not resolve the complete v3 generation")
        assertEquals(installed.contentIdentity, resolved.contentIdentity)
        assertEquals(persisted.manifest, resolved.manifest)
        assertArrayEquals(expectedManifestBytes, resolved.manifestBytes)
        assertEquals(expectedResources.keys, resolved.resourcesByPath.keys)
        expectedResources.forEach { (path, bytes) -> assertArrayEquals(bytes, resolved.resourcesByPath[path]) }

        val exposedManifest = resolved.manifestBytes
        exposedManifest.fill(0)
        val exposedResources = resolved.resourcesByPath
        exposedResources.values.first().fill(0)
        @Suppress("UNCHECKED_CAST")
        (exposedResources as MutableMap<String, ByteArray>).clear()
        assertArrayEquals(expectedManifestBytes, resolved.manifestBytes)
        expectedResources.forEach { (path, bytes) -> assertArrayEquals(bytes, resolved.resourcesByPath[path]) }
        assertArrayEquals(pointerBytes, Files.readAllBytes(File(packRoot, "current-generation").toPath()))

        val installedResourceBytes = persisted.resourceReferences.sumOf { reference ->
            File(generation, reference.path).length()
        }
        val resourceInventory = persisted.resourceReferences.joinToString("\n                ") { reference ->
            val stored = Files.readAllBytes(File(generation, reference.path).toPath())
            "- `${reference.path}`: ${stored.size} bytes; SHA-256 `${sha256(stored)}`"
        }
        val recordLength = recordFile.length()
        val generationLength = installedResourceBytes + recordLength
        val repositoryRoot = archive.absoluteFile.parentFile?.parentFile?.parentFile?.parentFile
            ?: throw AssertionError("Could not locate the repository root from the fixture path")
        val outputRoot = File(repositoryRoot, ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install")
        assertTrue(outputRoot.mkdirs() || outputRoot.isDirectory)
        File(outputRoot, "install-verification.md").writeText(
            """
                # OX-RUN.1 installed v3 generation evidence

                - Fixture: `${archive.name}`
                - Pack ID: `${persisted.packId}`
                - OX-54 identity: `${persisted.contentIdentity}`
                - App-managed registration: `${persisted.registration.displayName}` / `${persisted.registration.version.value}` / `${persisted.registration.compatibility}`
                - Pointer bytes: ${pointerBytes.size} (existing schema 1 format)
                - Install record: `${recordFile.name}`, schema 2, ${recordLength} bytes
                - Exact manifest bytes: ${persisted.manifestBytes.size}
                - Resource total: ${installedResourceBytes} bytes
                - Expanded generation: ${generationLength} bytes
                - Candidate plus two pointer copies: ${generationLength + 2 * ScenePackInstallLimits.MAX_POINTER_BYTES} bytes
                - Replacement peak for this fresh install (old generation 0): ${generationLength + 2 * ScenePackInstallLimits.MAX_POINTER_BYTES} bytes
                - Installer-owned working data estimate: ${installedResourceBytes + recordLength + ScenePackInstallLimits.WRITE_BUFFER_BYTES} bytes
                - Materialized nodes: ${actualNodes} (preflight ${ScenePackInstallLimits.materializedNodeCount(persisted.resourceReferences.map { it.path })})

                ## Stored resources

                $resourceInventory

                ## Result

                The selected JUnit test installed the four declared files and one record under one generation, resolved the same typed set with a fresh installer, and verified defensive copies. Resource and identity digests were checked from the installed files. This evidence comes from the test's temporary app-private filesystem; it is not device evidence and does not claim a decoded bitmap or scene activation.
            """.trimIndent() + "\n",
        )
    }

    @Test
    fun installsAndRestoresExactV6FixtureFieldSubsetAfterGenerationReload() {
        val archive = v6FixtureArchive()
        val appFiles = temporaryFolder.newFolder("v6-app-files")
        val installer = ScenePackInstaller(appFiles)
        val installed = installer.install(archive, "Registered Park data fixture", "fix3-v6-test")

        assertEquals("$installed", ScenePackInstallOutcome.INSTALLED, installed.outcome)
        assertEquals("registered-park-data-fixture-v6", installed.packId)
        val recordFile = File(appFiles, "installed-scene-packs/${installed.packId}/generations")
            .walkTopDown().single { it.isFile && it.name.startsWith("install-") }
        val persisted = ScenePackInstallRecordCodec.decode(Files.readAllBytes(recordFile.toPath()))
            as? PersistedScenePackRecordV3
            ?: throw AssertionError("Expected a schema 2 v6 multi-plane install record")
        val typedPersistedManifest = persisted.manifest as? ScenePackManifestV6
            ?: throw AssertionError("Persisted generation decoder did not retain the v6 manifest")
        assertEquals(
            listOf(ScenePackDataFixtureField.PRECIPITATION_PROBABILITY, ScenePackDataFixtureField.RAIN_AMOUNT),
            typedPersistedManifest.dataFixtureFields,
        )

        val freshInstaller = ScenePackInstaller(appFiles)
        val entry = freshInstaller.restoreCatalog(testBundledMetadata())
            .single { it.id == InstalledThemeId(requireNotNull(installed.packId)) }
        val resolved = freshInstaller.resolveCurrentGenerationMultiPlane(entry)
            ?: throw AssertionError("Fresh installer did not resolve the complete v6 generation")
        val restored = resolved.manifest as? ScenePackManifestV6
            ?: throw AssertionError("Generation reload dropped the v6 manifest")
        assertEquals(6, restored.manifestVersion)
        assertEquals(5, restored.rendererPolicyVersion)
        assertEquals(7, restored.assetReferences.size)
        assertEquals(typedPersistedManifest.dataFixtureFields, restored.dataFixtureFields)
        assertEquals(installed.contentIdentity, resolved.contentIdentity)
        val runtimeDefinition = WorldPackDefinitionAdmission.snapshot(
            entry = entry,
            registration = resolved.registration,
            manifest = resolved.manifest,
            contentIdentity = resolved.contentIdentity,
        )
        assertNotNull(runtimeDefinition)
        assertEquals(typedPersistedManifest.dataFixtureFields, runtimeDefinition!!.dataFixtureFields)
        ZipFile(archive).use { zip ->
            val originalManifest = zip.getInputStream(zip.getEntry("manifest.json")).use { it.readBytes() }
            assertArrayEquals(originalManifest, persisted.manifestBytes)
            assertArrayEquals(originalManifest, resolved.manifestBytes)
        }
    }

    @Test
    fun missingOrCorruptV3ResourceMakesQueryRestoreAndTypedResolverUnavailable() {
        val archive = v3FixtureArchive()
        listOf("missing", "corrupt", "symlink").forEach { damage ->
            val appFiles = temporaryFolder.newFolder("${damage}-v3")
            val installer = ScenePackInstaller(appFiles)
            val result = installer.install(archive, "Registered Park fixture", "run1-v3-test")
            assertEquals(ScenePackInstallOutcome.INSTALLED, result.outcome)
            val entry = installer.queryCatalog(testBundledMetadata())
                .single { it.id == InstalledThemeId("registered-park-fixture-v3") }
            val generation = File(appFiles, "installed-scene-packs/registered-park-fixture-v3/generations")
                .listFiles()!!.single()
            val recordFile = generation.listFiles()!!.single { it.name.startsWith("install-") }
            val record = ScenePackInstallRecordCodec.decode(Files.readAllBytes(recordFile.toPath())) as PersistedScenePackRecordV3
            val resource = File(generation, record.resourceReferences.first().path)
            when (damage) {
                "missing" -> assertTrue(resource.delete())
                "corrupt" -> Files.write(resource.toPath(), byteArrayOf(0, 1, 2))
                "symlink" -> {
                    val target = File(appFiles, "outside-resource.png")
                    Files.write(target.toPath(), byteArrayOf(0, 1, 2))
                    assertTrue(resource.delete())
                    Files.createSymbolicLink(resource.toPath(), target.toPath())
                }
            }

            assertNull(installer.resolveCurrentGenerationV3(entry))
            assertFalse(installer.queryCatalog(testBundledMetadata()).any { it.id == entry.id })
            val freshInstaller = ScenePackInstaller(appFiles)
            assertFalse(freshInstaller.restoreCatalog(testBundledMetadata()).any { it.id == entry.id })
            assertNull(freshInstaller.resolveCurrentGenerationV3(entry))
        }
    }

    @Test
    fun bothStagingFailureSeamsKeepV2AndV3CurrentAcrossReplacementDirections() {
        val packId = "registered-park-fixture-v3"
        val v3Archive = v3FixtureArchive()
        val v2Archive = writePack(packId, smallPng("legacy replacement"))

        listOf(false, true).forEach { oldIsV3 ->
            val appFiles = temporaryFolder.newFolder(if (oldIsV3) "old-v3" else "old-v2")
            val installer = ScenePackInstaller(appFiles)
            val oldVersion = if (oldIsV3) "old-v3-current" else "old-v2-current"
            val oldArchive = if (oldIsV3) v3Archive else writePack(packId, smallPng("legacy current"))
            val oldInstall = installer.install(oldArchive, "Current generation", oldVersion)
            assertEquals(ScenePackInstallOutcome.INSTALLED, oldInstall.outcome)
            val packRoot = File(appFiles, "installed-scene-packs/$packId")

            listOf(false, true).forEach { failBeforePointer ->
                val pointerBefore = Files.readAllBytes(File(packRoot, "current-generation").toPath())
                val candidateArchive = if (oldIsV3) v2Archive else v3Archive
                val candidateVersion = if (oldIsV3) "candidate-v2" else "candidate-v3"
                val failed = installer.install(
                    archiveFile = candidateArchive,
                    displayName = "Candidate generation",
                    version = candidateVersion,
                    interruptAfterFirstResourceWrite = !failBeforePointer,
                    failBeforeCurrentPointerReplacement = failBeforePointer,
                )
                assertEquals("$failed", ScenePackInstallOutcome.INTERRUPTED, failed.outcome)
                assertEquals(oldVersion, failed.currentRegistration?.version?.value)
                assertArrayEquals(pointerBefore, Files.readAllBytes(File(packRoot, "current-generation").toPath()))
                val current = installer.queryCatalog(testBundledMetadata()).single { it.id == InstalledThemeId(packId) }
                assertEquals(oldVersion, current.version?.value)
                val freshInstaller = ScenePackInstaller(appFiles)
                val restored = freshInstaller.restoreCatalog(testBundledMetadata()).single { it.id == InstalledThemeId(packId) }
                assertEquals(oldVersion, restored.version?.value)
                if (oldIsV3) assertNotNull(freshInstaller.resolveCurrentGenerationV3(restored))
                else assertNotNull(freshInstaller.resolveCurrentGeneration(restored))
            }
        }
    }

    @Test
    fun rejectedEscapedAndOversizedArchivesDoNotAllocateAppOwnedStorage() {
        val appFiles = temporaryFolder.newFolder("app-files")
        val installer = ScenePackInstaller(appFiles)
        val escaped = writePack("pack-escaped", smallPng(), resourcePath = "assets/../outside.png")
        val oversized = writePack(
            "pack-oversized",
            pngOfSize(ScenePackResourceValidator.MAX_RESOURCE_BYTES + 1),
        )

        assertEquals(ScenePackInstallOutcome.REJECTED, installer.install(escaped, "test", "escaped-v1").outcome)
        assertEquals(ScenePackInstallOutcome.REJECTED, installer.install(oversized, "test", "oversized-v1").outcome)
        assertFalse(File(appFiles, "installed-scene-packs").exists())
    }

    @Test
    fun confinesCanonicalNestedPathsAndRejectsEscapes() {
        val root = temporaryFolder.newFolder("stage")
        val nested = ScenePackInstallPaths.resolveConfinedOutput(root, "assets/scenes/one.png")
        assertNotNull(nested)
        assertTrue(ScenePackInstallPaths.isConfined(root, nested!!))
        assertNull(ScenePackInstallPaths.resolveConfinedOutput(root, "../outside.png"))
        assertNull(ScenePackInstallPaths.resolveConfinedOutput(root, "assets/../../outside.png"))
    }

    @Test
    fun checksInclusiveAndOneOverFilesystemAndByteBudgets() {
        val exactNodePath = (0 until 61).map { "d$it" }.plus("asset.png").joinToString("/")
        val oneOverNodePath = (0 until 62).map { "d$it" }.plus("asset.png").joinToString("/")
        assertEquals(ScenePackInstallLimits.MAX_GENERATION_NODES, ScenePackInstallLimits.materializedNodeCount(exactNodePath))
        assertEquals(ScenePackInstallLimits.MAX_GENERATION_NODES + 1, ScenePackInstallLimits.materializedNodeCount(oneOverNodePath))

        val inclusive = ScenePackInstallLimits.estimate(
            materializedNodes = ScenePackInstallLimits.MAX_GENERATION_NODES,
            resourceBytes = ScenePackInstallLimits.MAX_RESOURCE_BYTES,
            recordBytes = ScenePackInstallLimits.MAX_RECORD_BYTES,
            oldGenerationBytes = ScenePackInstallLimits.MAX_GENERATION_BYTES,
        )
        assertEquals(ScenePackInstallLimits.MAX_GENERATION_BYTES, inclusive.generationBytes)
        assertEquals(ScenePackInstallLimits.MAX_CANDIDATE_AND_COMMIT_BYTES, inclusive.candidateAndCommitBytes)
        assertEquals(ScenePackInstallLimits.MAX_REPLACEMENT_PEAK_BYTES, inclusive.replacementPeakBytes)
        assertEquals(ScenePackInstallLimits.MAX_PACKAGE_WORKING_BYTES, inclusive.workingBytes)
        assertTrue(ScenePackInstallLimits.violations(inclusive).isEmpty())

        val nodeOver = inclusive.copy(materializedNodes = ScenePackInstallLimits.MAX_GENERATION_NODES + 1)
        assertTrue(ScenePackInstallLimits.violations(nodeOver).contains("materialized filesystem nodes"))
        val resourceOver = ScenePackInstallLimits.estimate(
            materializedNodes = 0,
            resourceBytes = ScenePackInstallLimits.MAX_RESOURCE_BYTES + 1,
            recordBytes = 0,
            oldGenerationBytes = 0,
        )
        assertTrue(ScenePackInstallLimits.violations(resourceOver).contains("accepted resource bytes"))
        val generationOver = ScenePackInstallLimits.estimate(
            materializedNodes = 0,
            resourceBytes = ScenePackInstallLimits.MAX_RESOURCE_BYTES,
            recordBytes = ScenePackInstallLimits.MAX_RECORD_BYTES + 1,
            oldGenerationBytes = 0,
        )
        assertTrue(ScenePackInstallLimits.violations(generationOver).contains("expanded generation bytes"))
        val replacementOver = ScenePackInstallLimits.estimate(
            materializedNodes = 0,
            resourceBytes = ScenePackInstallLimits.MAX_RESOURCE_BYTES,
            recordBytes = ScenePackInstallLimits.MAX_RECORD_BYTES,
            oldGenerationBytes = ScenePackInstallLimits.MAX_GENERATION_BYTES + 1,
        )
        assertTrue(ScenePackInstallLimits.violations(replacementOver).contains("same-pack replacement peak bytes"))
        val commitOver = ScenePackInstallLimits.estimate(
            materializedNodes = 0,
            resourceBytes = ScenePackInstallLimits.MAX_RESOURCE_BYTES,
            recordBytes = ScenePackInstallLimits.MAX_RECORD_BYTES + 1,
            oldGenerationBytes = 0,
        )
        assertTrue(ScenePackInstallLimits.violations(commitOver).contains("candidate plus commit bytes"))
        val workingOver = ScenePackInstallLimits.estimate(
            materializedNodes = 0,
            resourceBytes = ScenePackInstallLimits.MAX_RESOURCE_BYTES,
            recordBytes = ScenePackInstallLimits.MAX_RECORD_BYTES + 1,
            oldGenerationBytes = 0,
        )
        assertTrue(ScenePackInstallLimits.violations(workingOver).contains("package working bytes"))

        val v3Inclusive = ScenePackInstallLimits.estimateV3(
            materializedNodes = ScenePackInstallLimits.MAX_V3_GENERATION_NODES,
            resourceBytes = ScenePackInstallLimits.MAX_V3_RESOURCE_BYTES,
            recordBytes = ScenePackInstallLimits.MAX_V3_RECORD_BYTES,
            oldGenerationBytes = 0,
        )
        assertEquals(ScenePackInstallLimits.MAX_V3_GENERATION_BYTES, v3Inclusive.generationBytes)
        assertEquals(ScenePackInstallLimits.MAX_V3_CANDIDATE_AND_COMMIT_BYTES, v3Inclusive.candidateAndCommitBytes)
        assertEquals(ScenePackInstallLimits.MAX_V3_PACKAGE_WORKING_BYTES, v3Inclusive.workingBytes)
        assertTrue(ScenePackInstallLimits.v3Violations(v3Inclusive).isEmpty())
        assertEquals(3_244_032L, ScenePackInstallLimits.replacementLimitBytes(1, 1))
        assertEquals(16_875_520L, ScenePackInstallLimits.replacementLimitBytes(1, 2))
        assertEquals(16_875_520L, ScenePackInstallLimits.replacementLimitBytes(2, 1))
    }

    @Test
    fun measuresTheInstallRecordAtItsInclusiveCapAndRejectsOneOver() {
        val manifest = ScenePackManifest(
            packId = "pack-record",
            manifestVersion = 2,
            worldDefinitionRef = "first-city",
            engineCompatibility = 1,
            rendererPolicyVersion = 1,
            requiredCapabilities = listOf("first-city.canopy.image-png"),
            assetReference = ScenePackAssetReference("asset", "assets/scene.png", "image/png", "a".repeat(64)),
        )
        val emptyNameRecord = PersistedScenePackRecordV2(
            manifest = manifest,
            contentIdentity = "b".repeat(64),
            registration = AppOwnedThemeRegistration(
                packId = manifest.packId,
                version = InstalledThemeVersion("v1"),
                displayName = "",
                compatibility = AppOwnedThemeCompatibility.COMPATIBLE,
            ),
        )
        val emptyNameSize = ScenePackInstallRecordCodec.encodedSize(emptyNameRecord)
        assertNotNull(emptyNameSize)
        val displayNameLength = (ScenePackInstallLimits.MAX_RECORD_BYTES - emptyNameSize!!).toInt()
        val exactRecord = emptyNameRecord.copy(
            registration = emptyNameRecord.registration.copy(displayName = "x".repeat(displayNameLength)),
        )
        val exactSize = ScenePackInstallRecordCodec.encodedSize(exactRecord)
        assertEquals(ScenePackInstallLimits.MAX_RECORD_BYTES, exactSize)
        val encoded = ByteArrayOutputStream().also { bytes ->
            DataOutputStream(bytes).use { ScenePackInstallRecordCodec.write(it, exactRecord) }
        }.toByteArray()
        assertEquals(ScenePackInstallLimits.MAX_RECORD_BYTES.toInt(), encoded.size)

        val oneOverRecord = exactRecord.copy(
            registration = exactRecord.registration.copy(displayName = "x".repeat(displayNameLength + 1)),
        )
        assertNull(ScenePackInstallRecordCodec.encodedSize(oneOverRecord))
    }

    private fun writePack(
        packId: String,
        resource: ByteArray,
        resourcePath: String = "assets/scene.png",
    ): File {
        val archive = temporaryFolder.newFile("${packId}-${temporaryFolder.root.listFiles()!!.size}.ox30pack")
        val entries = listOf(
            ZipFixtureEntry("manifest.json", manifestBytes(packId, resourcePath, resource)),
            ZipFixtureEntry(resourcePath, resource),
        )
        Files.write(archive.toPath(), writeStoredUnixZip(entries))
        return archive
    }

    private fun writeStoredUnixZip(entries: List<ZipFixtureEntry>): ByteArray {
        val local = ByteArrayOutputStream()
        val central = ByteArrayOutputStream()
        val layouts = entries.map { entry ->
            val name = entry.name.toByteArray(StandardCharsets.UTF_8)
            val crc = CRC32().apply { update(entry.bytes) }.value
            val offset = local.size().toLong()
            local.writeLe32(0x04034b50L)
            local.writeLe16(20)
            local.writeLe16(0)
            local.writeLe16(0)
            local.writeLe16(0)
            local.writeLe16(0)
            local.writeLe32(crc)
            local.writeLe32(entry.bytes.size.toLong())
            local.writeLe32(entry.bytes.size.toLong())
            local.writeLe16(name.size)
            local.writeLe16(0)
            local.write(name)
            local.write(entry.bytes)
            Triple(entry, name, offset to crc)
        }
        val centralOffset = local.size().toLong()
        layouts.forEach { (entry, name, offsetAndCrc) ->
            val (offset, crc) = offsetAndCrc
            central.writeLe32(0x02014b50L)
            central.writeLe16((3 shl 8) or 20)
            central.writeLe16(20)
            central.writeLe16(0)
            central.writeLe16(0)
            central.writeLe16(0)
            central.writeLe16(0)
            central.writeLe32(crc)
            central.writeLe32(entry.bytes.size.toLong())
            central.writeLe32(entry.bytes.size.toLong())
            central.writeLe16(name.size)
            central.writeLe16(0)
            central.writeLe16(0)
            central.writeLe16(0)
            central.writeLe16(0)
            central.writeLe32((0x81a4L) shl 16)
            central.writeLe32(offset)
            central.write(name)
        }
        val centralBytes = central.toByteArray()
        return ByteArrayOutputStream().also { output ->
            output.write(local.toByteArray())
            output.write(centralBytes)
            output.writeLe32(0x06054b50L)
            output.writeLe16(0)
            output.writeLe16(0)
            output.writeLe16(entries.size)
            output.writeLe16(entries.size)
            output.writeLe32(centralBytes.size.toLong())
            output.writeLe32(centralOffset)
            output.writeLe16(0)
        }.toByteArray()
    }

    private fun manifestBytes(packId: String, path: String, resource: ByteArray): ByteArray {
        val digest = sha256(resource)
        return """
            {"packId":"$packId","manifestVersion":2,"worldDefinitionRef":"first-city","engineCompatibility":1,"rendererPolicyVersion":1,"requiredCapabilities":["first-city.canopy.image-png"],"assetReferences":[{"refId":"asset","path":"$path","mediaType":"image/png","sha256":"$digest"}]}
        """.trimIndent().toByteArray(StandardCharsets.UTF_8)
    }

    private fun assertNoBundledFixtureValuesInStorage(root: File) {
        root.walkTopDown().filter { it.isFile }.forEach { file ->
            val stored = String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8)
            assertFalse(stored.contains("Debug bundled-free fixture"))
            assertFalse(stored.contains("ox57-debug-fixture-v1"))
        }
    }

    private fun v3FixtureArchive(): File {
        val path = System.getenv("OX_PACK3_ARCHIVE")?.takeIf { it.isNotBlank() }
            ?: throw AssertionError("Required v3 fixture environment variable OX_PACK3_ARCHIVE is not set")
        return File(path).also { assertTrue("Required v3 fixture archive is unavailable: $it", it.isFile) }
    }

    private fun v6FixtureArchive(): File {
        val fixtureArchive = File(
            "..",
            ".codex/test-artifacts/250-ox-obj2-bounded-wind-debris/registered-park-wind-debris-v5.zip",
        )
        assertTrue("Required v5 fixture archive is unavailable: $fixtureArchive", fixtureArchive.isFile)
        val (manifest, resources) = ZipFile(fixtureArchive).use { zip ->
            val root = JSON.readTree(zip.getInputStream(zip.getEntry("manifest.json"))) as ObjectNode
            val entries = root["assetReferences"].map { it["path"].asText() }.associateWith { path ->
                zip.getInputStream(zip.getEntry(path)).use { it.readBytes() }
            }
            root to entries
        }
        manifest.put("packId", "registered-park-data-fixture-v6")
        manifest.put("manifestVersion", 6)
        manifest.put("rendererPolicyVersion", 5)
        val capabilities = manifest["optionalCapabilities"] as ArrayNode
        capabilities.add("world.data-fixtures.hourly")
        manifest.set<ArrayNode>(
            "dataFixtureFields",
            JSON.createArrayNode().add("weather.precipitation-probability").add("weather.rain-amount"),
        )
        val archive = temporaryFolder.newFile("registered-park-data-fixture-v6.ox30pack")
        val entries = listOf(ZipFixtureEntry("manifest.json", JSON.writeValueAsBytes(manifest))) +
            manifest["assetReferences"].map { reference ->
                val path = reference["path"].asText()
                ZipFixtureEntry(path, resources.getValue(path))
            }
        Files.write(archive.toPath(), writeStoredUnixZip(entries))
        return archive
    }

    private fun testBundledMetadata() = BundledFreeThemeMetadata(
        displayName = "Debug bundled-free fixture",
        version = InstalledThemeVersion("ox57-debug-fixture-v1"),
    )

    private fun smallPng(label: String? = null): ByteArray {
        val chunks = mutableListOf("IHDR" to ihdr())
        if (label != null) chunks += "tEXt" to "Comment\u0000$label".toByteArray(StandardCharsets.US_ASCII)
        chunks += "IDAT" to compressedPixel()
        chunks += "IEND" to byteArrayOf()
        return png(chunks)
    }

    private fun pngOfSize(size: Int): ByteArray {
        val dataSize = size - PNG_SIGNATURE.size - (12 + 13) - 12 - 12
        require(dataSize >= 0)
        return png(listOf("IHDR" to ihdr(), "IDAT" to ByteArray(dataSize), "IEND" to byteArrayOf()))
    }

    private fun ihdr(): ByteArray = ByteArray(13).also { bytes ->
        bytes.writeBe32(0, 1)
        bytes.writeBe32(4, 1)
        bytes[8] = 8
        bytes[9] = 6
    }

    private fun compressedPixel(): ByteArray = ByteArrayOutputStream().use { output ->
        DeflaterOutputStream(output).use { it.write(byteArrayOf(0, 0, 0, 0, 0)) }
        output.toByteArray()
    }

    private fun png(chunks: List<Pair<String, ByteArray>>): ByteArray = ByteArrayOutputStream().also { output ->
        output.write(PNG_SIGNATURE)
        chunks.forEach { (name, data) ->
            val type = name.toByteArray(StandardCharsets.US_ASCII)
            output.writeBe32(data.size)
            output.write(type)
            output.write(data)
            val crc = CRC32().apply { update(type); update(data) }.value
            output.writeBe32(crc.toInt())
        }
    }.toByteArray()

    private fun sha256(bytes: ByteArray): String = MessageDigest.getInstance("SHA-256")
        .digest(bytes).joinToString("") { "%02x".format(it.toInt() and 0xff) }

    private fun ByteArray.writeBe32(offset: Int, value: Int) {
        for (index in 0..3) this[offset + index] = (value ushr (24 - index * 8)).toByte()
    }

    private fun ByteArrayOutputStream.writeBe32(value: Int) {
        write(value ushr 24 and 0xff)
        write(value ushr 16 and 0xff)
        write(value ushr 8 and 0xff)
        write(value and 0xff)
    }

    private fun ByteArrayOutputStream.writeLe16(value: Int) {
        write(value and 0xff)
        write(value ushr 8 and 0xff)
    }

    private fun ByteArrayOutputStream.writeLe32(value: Long) {
        writeLe16((value and 0xffff).toInt())
        writeLe16((value ushr 16 and 0xffff).toInt())
    }

    private data class ZipFixtureEntry(val name: String, val bytes: ByteArray)

    companion object {
        private val JSON = ObjectMapper()
        private val PNG_SIGNATURE = byteArrayOf(
            0x89.toByte(), 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a,
        )
    }
}
