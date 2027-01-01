package com.oxygen.weather.timeline.data.scenepack

import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.security.MessageDigest
import java.util.zip.CRC32
import java.util.zip.DeflaterOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.node.ArrayNode
import com.fasterxml.jackson.databind.node.ObjectNode
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class ScenePackResourceValidatorTest {
    @Rule
    @JvmField
    val temporaryFolder = TemporaryFolder()

    @Test
    fun acceptsBaselineAndOliveBuilderArtifactsAndMatchesBuilderIdentity() {
        val baselineFile = File(requireEnvironment(ARTIFACT_BASELINE_ENV))
        val oliveFile = File(requireEnvironment(ARTIFACT_OLIVE_ENV))
        val baseline = accepted(ScenePackResourceValidator.validate(baselineFile))
        val olive = accepted(ScenePackResourceValidator.validate(oliveFile))

        assertEquals("first-city-canopy-baseline", baseline.manifest.packId)
        assertEquals("first-city-canopy-olive", olive.manifest.packId)
        assertArrayEquals(
            Files.readAllBytes(File("..", BASELINE_SOURCE_ASSET).toPath()),
            baseline.assetsByPath[baseline.manifest.assetReference.path],
        )
        assertArrayEquals(
            Files.readAllBytes(File("..", OLIVE_SOURCE_ASSET).toPath()),
            olive.assetsByPath[olive.manifest.assetReference.path],
        )
        assertEquals(readBuilderIdentity("builder-baseline.txt"), baseline.contentIdentity)
        assertEquals(readBuilderIdentity("builder-olive.txt"), olive.contentIdentity)
    }

    @Test
    fun rejectsAnEscapingManifestPathThroughTheDecoderHandoff() {
        val bytes = smallPng()
        val path = "assets/../outside.png"
        val result = validate(entriesFor(path, bytes))

        rejected(result, ScenePackResourceRejection.MANIFEST_REJECTED)
    }

    @Test
    fun acceptsTheRealV3FixtureAsAnImmutableCompleteResourceSet() {
        val archiveFile = File(requireEnvironment(V3_ARCHIVE_ENV))
        assertTrue("Required v3 fixture archive is unavailable: $archiveFile", archiveFile.isFile)
        val accepted = acceptedV3(ScenePackResourceValidator.validate(archiveFile))

        assertEquals("registered-park-fixture-v3", accepted.manifest.packId)
        assertEquals(ScenePackCanvas(887, 1774), accepted.manifest.canvas)
        assertEquals(V3_RESOURCE_PATHS.toSet(), accepted.assetsByPath.keys)
        val archiveMembers = mutableSetOf<String>()
        val expectedManifestBytes: ByteArray
        ZipFile(archiveFile).use { zipFile ->
            val entries = zipFile.entries()
            while (entries.hasMoreElements()) archiveMembers += entries.nextElement().name
            expectedManifestBytes = zipFile.getInputStream(zipFile.getEntry(ROOT_MANIFEST)).use { it.readBytes() }
            assertArrayEquals(expectedManifestBytes, accepted.manifestBytes)
            V3_RESOURCE_PATHS.forEach { path ->
                val reference = accepted.manifest.assetReferences.single { it.path == path }
                val archiveBytes = zipFile.getInputStream(zipFile.getEntry(path)).use { it.readBytes() }
                assertArrayEquals(archiveBytes, accepted.assetsByPath[path])
                assertEquals(reference.sha256, sha256(archiveBytes))
            }
        }
        assertEquals(setOf(ROOT_MANIFEST) + V3_RESOURCE_PATHS, archiveMembers)

        val expectedIdentity = "sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e"
        assertEquals(expectedIdentity, accepted.contentIdentity)
        accepted.manifestBytes.fill(0)
        assertArrayEquals(expectedManifestBytes, accepted.manifestBytes)
        val returnedMap = accepted.assetsByPath
        returnedMap.getValue(V3_RESOURCE_PATHS.first()).fill(0)
        @Suppress("UNCHECKED_CAST")
        (returnedMap as MutableMap<String, ByteArray>).clear()
        assertEquals(expectedIdentity, accepted.contentIdentity)
        V3_RESOURCE_PATHS.forEach { path ->
            val reference = accepted.manifest.assetReferences.single { it.path == path }
            assertEquals(reference.sha256, sha256(accepted.assetsByPath.getValue(path)))
        }
    }

    @Test
    fun acceptsTheExactV5FixtureWithSevenBoundedResourcesAndTransparentSprites() {
        val archiveFile = File("..", V5_ARCHIVE_PATH)
        assertTrue("Required v5 fixture archive is unavailable: $archiveFile", archiveFile.isFile)
        val accepted = acceptedV5(ScenePackResourceValidator.validate(archiveFile))
        assertEquals("registered-park-wind-debris-v5", accepted.manifest.packId)
        assertEquals(5, accepted.manifest.manifestVersion)
        assertEquals(4, accepted.manifest.rendererPolicyVersion)
        assertEquals(7, accepted.manifest.assetReferences.size)
        assertEquals(7, accepted.assetsByPath.size)
        assertEquals(
            "sha256:31010d924d3457a83de488fd9a8c3072e2c94a0bb6d1da6db9d316e725b93203",
            accepted.contentIdentity,
        )
        val spriteDimensions = mapOf(
            "wind-debris-leaf-single" to (112 to 92),
            "wind-debris-leaf-cluster" to (148 to 112),
            "wind-debris-dust-wisp" to (180 to 88),
        )
        accepted.manifest.windDebrisSprites.forEach { sprite ->
            val reference = accepted.manifest.assetReferences.single { it.refId == sprite.assetRef }
            val bytes = accepted.assetsByPath.getValue(reference.path)
            val (width, height) = spriteDimensions.getValue(sprite.assetRef)
            assertEquals(width, readBe32(bytes, 16))
            assertEquals(height, readBe32(bytes, 20))
            assertEquals(8, bytes[24].toInt() and 0xff)
            assertEquals(6, bytes[25].toInt() and 0xff) // RGBA, with alpha-bearing pixels checked by the validator.
            assertEquals(0, bytes[28].toInt() and 0xff)
        }
        val encodedBytes = accepted.assetsByPath.values.sumOf { it.size.toLong() }
        val decodedBytes = accepted.manifest.assetReferences.sumOf { reference ->
            val dimensions = spriteDimensions[reference.refId]
            val width = dimensions?.first ?: accepted.manifest.canvas.width
            val height = dimensions?.second ?: accepted.manifest.canvas.height
            width.toLong() * height.toLong() * 4L
        }
        assertEquals(3_965_412L, encodedBytes)
        assertEquals(25_347_488L, decodedBytes)
        assertTrue(encodedBytes <= ScenePackResourceValidator.MAX_V3_RESOURCE_BYTES_AGGREGATE)
        assertTrue(decodedBytes <= 33_554_432L)
    }

    @Test
    fun rejectsAV3CandidateWithoutPublishingPartialResourcesWhenALaterReadFails() {
        val archiveFile = File(requireEnvironment(V3_ARCHIVE_ENV))
        assertTrue("Required v3 fixture archive is unavailable: $archiveFile", archiveFile.isFile)
        val memberReads = mutableListOf<String>()
        val probe = ScenePackResourceValidationProbe()
        val failedPath = V3_RESOURCE_PATHS.last()
        val result = ScenePackResourceValidator.validate(archiveFile, probe) { zipFile, entry ->
            memberReads += entry.name
            if (entry.name == failedPath) {
                object : InputStream() {
                    override fun read(): Int = throw IOException("simulated later v3 resource read failure")
                }
            } else {
                zipFile.getInputStream(entry)
            }
        }

        rejected(result, ScenePackResourceRejection.READ_FAILURE)
        assertEquals(listOf(ROOT_MANIFEST) + V3_RESOURCE_PATHS, memberReads)
        assertEquals(5, probe.memberReads)
    }

    @Test
    fun rejectsUnsupportedDeclaredMediaThroughTheDecoderHandoff() {
        val bytes = smallPng()
        val path = "assets/image.png"
        val manifest = manifestBytes(path, bytes, mediaType = "image/jpeg")
        rejected(validate(listOf(FixtureEntry(ROOT_MANIFEST, manifest), FixtureEntry(path, bytes))),
            ScenePackResourceRejection.MANIFEST_REJECTED)
    }

    @Test
    fun rejectsSymlinkDuplicateAndUndeclaredMembersAsWholeArchives() {
        val path = "assets/image.png"
        val png = smallPng()
        val manifest = manifestBytes(path, png)

        rejected(
            validate(
                listOf(
                    FixtureEntry(ROOT_MANIFEST, manifest),
                    FixtureEntry(path, png, unixMode = S_IFLNK or 0x1ff),
                ),
            ),
            ScenePackResourceRejection.ARCHIVE_REJECTED,
        )
        rejected(
            validate(
                listOf(
                    FixtureEntry(ROOT_MANIFEST, manifest),
                    FixtureEntry(path, png),
                    FixtureEntry(path, png.copyOf()),
                ),
            ),
            ScenePackResourceRejection.ARCHIVE_REJECTED,
        )
        rejected(
            validate(
                listOf(
                    FixtureEntry(ROOT_MANIFEST, manifest),
                    FixtureEntry(path, png),
                    FixtureEntry("notes.txt", byteArrayOf(1, 2, 3)),
                ),
            ),
            ScenePackResourceRejection.ARCHIVE_REJECTED,
        )
    }

    @Test
    fun rejectsADeclaredResourceThatIsMissing() {
        val path = "assets/missing.png"
        val manifest = manifestBytes(path, smallPng())

        rejected(validate(listOf(FixtureEntry(ROOT_MANIFEST, manifest))), ScenePackResourceRejection.ARCHIVE_REJECTED)
    }

    @Test
    fun rejectsDeclaredDigestMismatchWithoutPublishingAnAcceptedValue() {
        val path = "assets/image.png"
        val png = smallPng()
        val manifest = manifestBytes(path, png, digestOverride = "0".repeat(64))

        rejected(
            validate(listOf(FixtureEntry(ROOT_MANIFEST, manifest), FixtureEntry(path, png))),
            ScenePackResourceRejection.DIGEST_MISMATCH,
        )
    }

    @Test
    fun validatesV3ExactMembershipSafeDirectoriesAndFileAncestorConflicts() {
        val resources = v3Resources()
        val entries = v3Entries(resources)
        val safeDirectories = entries + listOf(
            FixtureEntry("assets/", byteArrayOf(), isDirectory = true),
            FixtureEntry("assets/world/", byteArrayOf(), isDirectory = true),
        )
        assertEquals(V3_RESOURCE_PATHS.toSet(), acceptedV3(validate(safeDirectories)).assetsByPath.keys)

        rejected(validate(entries.dropLast(1)), ScenePackResourceRejection.ARCHIVE_REJECTED)
        rejected(
            validate(entries + FixtureEntry("notes.txt", byteArrayOf(1, 2, 3))),
            ScenePackResourceRejection.ARCHIVE_REJECTED,
        )

        val conflictingPaths = listOf(
            "assets/a.png",
            "assets/a.png/b.png",
            "assets/c.png",
            "assets/d.png",
        )
        rejected(
            validate(v3Entries(v3Resources(conflictingPaths))),
            ScenePackResourceRejection.ARCHIVE_REJECTED,
        )

        val manifestDescendantPaths = listOf(
            "manifest.json/child.png",
            V3_RESOURCE_PATHS[1],
            V3_RESOURCE_PATHS[2],
            V3_RESOURCE_PATHS[3],
        )
        rejected(
            validate(v3Entries(v3Resources(manifestDescendantPaths))),
            ScenePackResourceRejection.ARCHIVE_REJECTED,
        )
    }

    @Test
    fun rejectsV3OptionalZipMetadataAndReportsDigestAndCanvasFailuresPrecisely() {
        val baseEntries = v3Entries(v3Resources())
        val emptyExtra = extraField(byteArrayOf())
        val invalidProfiles = listOf(
            baseEntries.mapIndexed { index, entry ->
                if (index == 1) entry.copy(localExtra = emptyExtra) else entry
            },
            baseEntries.mapIndexed { index, entry ->
                if (index == 1) entry.copy(centralExtra = emptyExtra) else entry
            },
            baseEntries.mapIndexed { index, entry ->
                if (index == 1) entry.copy(centralComment = byteArrayOf(0x41)) else entry
            },
        )
        invalidProfiles.forEach { entries ->
            rejected(validate(entries), ScenePackResourceRejection.ARCHIVE_REJECTED)
        }
        rejected(
            validateBytes(writeArchive(baseEntries, archiveComment = byteArrayOf(0x41))),
            ScenePackResourceRejection.ARCHIVE_REJECTED,
        )

        val digestMismatchManifest = v3ManifestBytes(
            resources = v3Resources(),
            digestOverrides = mapOf(V3_RESOURCE_PATHS.first() to "0".repeat(64)),
        )
        rejected(
            validate(listOf(FixtureEntry(ROOT_MANIFEST, digestMismatchManifest)) + v3Resources().map { (path, bytes) ->
                FixtureEntry(path, bytes)
            }),
            ScenePackResourceRejection.DIGEST_MISMATCH,
        )

        val malformedResources = v3Resources().toMutableMap().apply {
            this[V3_RESOURCE_PATHS.first()] = smallPng().also { it[0] = 0 }
        }
        rejected(
            validate(v3Entries(malformedResources)),
            ScenePackResourceRejection.UNSUPPORTED_RESOURCE,
        )

        rejected(
            validate(v3Entries(v3Resources(), canvasWidth = 2, canvasHeight = 1)),
            ScenePackResourceRejection.UNSUPPORTED_RESOURCE,
        )
    }

    @Test
    fun enforcesV3ResourceAndAggregateByteBoundariesFromActualReads() {
        val exactResource = pngOfSize(ScenePackResourceValidator.MAX_V3_RESOURCE_BYTES)
        val exactResources = V3_RESOURCE_PATHS.associateWith { exactResource }
        val exact = acceptedV3(validate(v3Entries(exactResources)))
        assertEquals(
            ScenePackResourceValidator.MAX_V3_RESOURCE_BYTES_AGGREGATE,
            exact.assetsByPath.values.sumOf { it.size.toLong() },
        )

        val overResources = exactResources.toMutableMap().apply {
            this[V3_RESOURCE_PATHS.first()] = pngOfSize(ScenePackResourceValidator.MAX_V3_RESOURCE_BYTES + 1)
        }
        rejected(
            validate(v3Entries(overResources)),
            ScenePackResourceRejection.LIMIT_EXCEEDED,
        )
    }

    @Test
    fun enforcesV3InventoryAndCentralDirectoryLimitsAfterOnlyReadingTheManifest() {
        val entries = v3Entries(v3Resources())
        val overEntryCount = entries + (0 until 12).map { index ->
            FixtureEntry("padding-$index/", byteArrayOf(), isDirectory = true)
        }
        assertEquals(ScenePackResourceValidator.MAX_V3_ARCHIVE_ENTRIES + 1, overEntryCount.size)
        assertV3LimitWinsAfterManifestRead(overEntryCount)

        val baseDirectorySize = centralDirectorySize(entries)
        val commentLength = ScenePackResourceValidator.MAX_V3_CENTRAL_DIRECTORY_BYTES.toInt() + 1 - baseDirectorySize
        val overDirectorySize = entries.toMutableList().apply {
            this[0] = this[0].copy(centralComment = ByteArray(commentLength))
        }
        assertEquals(
            ScenePackResourceValidator.MAX_V3_CENTRAL_DIRECTORY_BYTES + 1,
            centralDirectorySize(overDirectorySize).toLong(),
        )
        assertV3LimitWinsAfterManifestRead(overDirectorySize)
    }

    @Test
    fun enforcesV3TotalArchiveBytesBeforeProfileChecksOrResourceReads() {
        val entries = v3Entries(
            V3_RESOURCE_PATHS.associateWith {
                pngOfSize(ScenePackResourceValidator.MAX_V3_RESOURCE_BYTES)
            },
        )
        val withoutComment = writeArchive(entries)
        val commentLength = (ScenePackResourceValidator.MAX_V3_ARCHIVE_BYTES + 1 - withoutComment.size).toInt()
        assertTrue("The total-byte probe must fit in a classic ZIP comment", commentLength in 1..MAX_ZIP_COMMENT_BYTES)
        val overLimit = writeArchive(entries, archiveComment = ByteArray(commentLength))
        assertEquals(ScenePackResourceValidator.MAX_V3_ARCHIVE_BYTES + 1, overLimit.size.toLong())
        assertTrue(centralDirectorySize(entries).toLong() <= ScenePackResourceValidator.MAX_V3_CENTRAL_DIRECTORY_BYTES)
        assertEquals(5, entries.size)
        assertV3LimitWinsAfterManifestRead(entries, archiveComment = ByteArray(commentLength))
    }

    @Test
    fun rejectsPngSignatureFramingHeaderOrderCrcAndTerminationFailures() {
        val valid = smallPng()
        val badSignature = valid.copyOf().also { it[1] = 0 }
        val truncatedChunk = valid.copyOfRange(0, valid.size - 1)
        val invalidOrder = pngWithChunks(
            "IDAT" to byteArrayOf(1),
            "IHDR" to ihdrData(),
            "IEND" to byteArrayOf(),
        )
        val invalidHeader = ihdrData().also { data -> data.fill(0, 0, 4) }
        val badHeaderFields = pngWithChunks("IHDR" to invalidHeader, "IDAT" to byteArrayOf(1), "IEND" to byteArrayOf())
        val badCrc = valid.copyOf().also { it[29] = (it[29].toInt() xor 1).toByte() }
        val missingEnd = valid.copyOfRange(0, valid.size - 12)
        val trailingBytes = valid + byteArrayOf(0x55)
        val missingImageData = pngWithChunks("IHDR" to ihdrData(), "IEND" to byteArrayOf())

        listOf(
            badSignature,
            truncatedChunk,
            invalidOrder,
            badHeaderFields,
            badCrc,
            missingEnd,
            trailingBytes,
            missingImageData,
        ).forEach { png ->
            val path = "assets/image.png"
            rejected(
                validate(entriesFor(path, png)),
                ScenePackResourceRejection.UNSUPPORTED_RESOURCE,
            )
        }
    }

    @Test
    fun v6FixtureCapabilityDoesNotChangeFourOrSevenResourceShapes() {
        for (withWindDebris in listOf(false, true)) {
            for (withDataFixtures in listOf(false, true)) {
                val accepted = acceptedV6(validate(v6FixtureEntries(withWindDebris, withDataFixtures)))
                assertEquals(if (withWindDebris) 7 else 4, accepted.manifest.assetReferences.size)
                assertEquals(accepted.manifest.assetReferences.map { it.path }.toSet(), accepted.assetsByPath.keys)
                assertEquals(
                    if (withDataFixtures) listOf(ScenePackDataFixtureField.RAIN_AMOUNT)
                    else emptyList(),
                    accepted.manifest.dataFixtureFields,
                )
            }
        }
    }

    @Test
    fun acceptsAncillaryPngChunksWhenTheirFramingAndCrcAreValid() {
        val png = pngWithChunks(
            "IHDR" to ihdrData(),
            "tEXt" to "Comment\u0000fixture".toByteArray(StandardCharsets.US_ASCII),
            "IDAT" to compressedOnePixelRgba(),
            "IEND" to byteArrayOf(),
        )
        val path = "assets/image.png"

        val result = accepted(validate(entriesFor(path, png)))

        assertArrayEquals(png, result.assetsByPath[path])
    }

    @Test
    fun acceptsTheInclusiveResourceLimitAndRejectsOneByteOver() {
        val path = "assets/large.png"
        val exact = pngOfSize(ScenePackResourceValidator.MAX_RESOURCE_BYTES)
        val exactResult = accepted(validate(entriesFor(path, exact)))
        assertEquals(ScenePackResourceValidator.MAX_RESOURCE_BYTES, exactResult.assetsByPath[path]?.size)

        val over = pngOfSize(ScenePackResourceValidator.MAX_RESOURCE_BYTES + 1)
        rejected(validate(entriesFor(path, over)), ScenePackResourceRejection.LIMIT_EXCEEDED)
    }

    @Test
    fun acceptsTheInclusive64EntryInventoryLimitAndRejects65BeforeAnyRecordScan() {
        val fixture = deepPathFixture()
        assertEquals(64, fixture.entries.size)
        accepted(validate(fixture.entries))

        val probe = ScenePackResourceValidationProbe()
        val overLimit = fixture.entries + FixtureEntry("unused/", byteArrayOf(), isDirectory = true)
        rejected(validate(overLimit, probe), ScenePackResourceRejection.LIMIT_EXCEEDED)
        assertEquals(0, probe.centralRecordsScanned)
        assertEquals(0, probe.centralEntriesCreated)
        assertEquals(0, probe.zipFilesOpened)
    }

    @Test
    fun acceptsTheInclusiveCentralDirectoryByteLimitAndRejectsOneByteOverBeforeScan() {
        val path = "assets/image.png"
        val base = entriesFor(path, smallPng())
        val baseDirectorySize = base.sumOf { CENTRAL_RECORD_FIXED_BYTES + it.name.toByteArray(UTF8).size }
        val exactRemainder = ScenePackResourceValidator.MAX_CENTRAL_DIRECTORY_BYTES - baseDirectorySize
        val exactExtraDataLength = exactRemainder - 5 // extra-field header plus one comment byte
        val exactField = extraField(ByteArray(exactExtraDataLength))
        val exactEntries = base.toMutableList().apply {
            this[0] = this[0].copy(centralExtra = exactField, centralComment = byteArrayOf(0x7f))
        }
        assertEquals(
            ScenePackResourceValidator.MAX_CENTRAL_DIRECTORY_BYTES,
            centralDirectorySize(exactEntries),
        )
        accepted(validate(exactEntries))

        val overExtraDataLength = exactExtraDataLength + 1
        val overEntries = base.toMutableList().apply {
            this[0] = this[0].copy(
                centralExtra = extraField(ByteArray(overExtraDataLength)),
                centralComment = byteArrayOf(0x7f),
            )
        }
        assertEquals(ScenePackResourceValidator.MAX_CENTRAL_DIRECTORY_BYTES + 1, centralDirectorySize(overEntries))
        val probe = ScenePackResourceValidationProbe()
        rejected(validate(overEntries, probe), ScenePackResourceRejection.LIMIT_EXCEEDED)
        assertEquals(0, probe.centralRecordsScanned)
        assertEquals(0, probe.centralEntriesCreated)
        assertEquals(0, probe.zipFilesOpened)
    }

    @Test
    fun reportsAReadFailureWithoutReturningPartialAssets() {
        val path = "assets/image.png"
        val png = smallPng()
        val archive = writeArchive(entriesFor(path, png))
        val file = writeArchiveFile(archive)

        val result = ScenePackResourceValidator.validate(file, memberStreamReader = { zipFile, entry ->
            if (entry.name == path) {
                object : InputStream() {
                    override fun read(): Int = throw IOException("simulated member read failure")
                }
            } else {
                zipFile.getInputStream(entry)
            }
        })

        rejected(result, ScenePackResourceRejection.READ_FAILURE)
    }

    @Test
    fun rejectsMalformedAndUnsupportedArchivesWithABoundedReason() {
        rejected(validateBytes(byteArrayOf(1, 2, 3, 4)), ScenePackResourceRejection.ARCHIVE_REJECTED)

        val valid = writeArchive(entriesFor("assets/image.png", smallPng()))
        val corruptedEndRecord = valid.copyOf().also { it[it.lastIndex - 21] = 0 }
        rejected(validateBytes(corruptedEndRecord), ScenePackResourceRejection.ARCHIVE_REJECTED)
    }

    private fun validate(entries: List<FixtureEntry>, probe: ScenePackResourceValidationProbe? = null): ScenePackResourceValidationResult =
        validateBytes(writeArchive(entries), probe)

    private fun validateBytes(
        bytes: ByteArray,
        probe: ScenePackResourceValidationProbe? = null,
    ): ScenePackResourceValidationResult = ScenePackResourceValidator.validate(writeArchiveFile(bytes), probe)

    private fun validateAndRecordMembers(
        packFile: File,
        probe: ScenePackResourceValidationProbe,
        memberReads: MutableList<String>,
    ): ScenePackResourceValidationResult = ScenePackResourceValidator.validate(packFile, probe) { zipFile, entry ->
        memberReads += entry.name
        zipFile.getInputStream(entry)
    }

    private fun assertV3LimitWinsAfterManifestRead(
        entries: List<FixtureEntry>,
        archiveComment: ByteArray = byteArrayOf(),
    ) {
        val memberReads = mutableListOf<String>()
        val probe = ScenePackResourceValidationProbe()
        rejected(
            validateAndRecordMembers(
                writeArchiveFile(writeArchive(entries, archiveComment)),
                probe,
                memberReads,
            ),
            ScenePackResourceRejection.LIMIT_EXCEEDED,
        )
        assertEquals(listOf(ROOT_MANIFEST), memberReads)
        assertEquals(1, probe.memberReads)
    }

    private fun writeArchiveFile(bytes: ByteArray): File = temporaryFolder.newFile().also { file ->
        Files.write(file.toPath(), bytes)
    }

    private fun writeArchive(
        entries: List<FixtureEntry>,
        archiveComment: ByteArray = byteArrayOf(),
    ): ByteArray {
        require(archiveComment.size <= MAX_ZIP_COMMENT_BYTES)
        val local = ByteArrayOutputStream()
        val central = ByteArrayOutputStream()
        val layouts = entries.map { entry ->
            val nameBytes = entry.name.toByteArray(UTF8)
            val flags = if (nameBytes.any { (it.toInt() and 0xff) > 0x7f }) FLAG_UTF8 else 0
            val crc = CRC32().apply { update(entry.bytes) }.value
            val localOffset = local.size().toLong()

            local.writeLe32(LOCAL_SIGNATURE)
            local.writeLe16(VERSION_20)
            local.writeLe16(flags)
            local.writeLe16(STORED)
            local.writeLe16(0)
            local.writeLe16(0)
            local.writeLe32(crc)
            local.writeLe32(entry.bytes.size.toLong())
            local.writeLe32(entry.bytes.size.toLong())
            local.writeLe16(nameBytes.size)
            local.writeLe16(entry.localExtra.size)
            local.write(nameBytes)
            local.write(entry.localExtra)
            local.write(entry.bytes)

            ZipLayout(entry, nameBytes, flags, crc, localOffset)
        }

        val centralOffset = local.size().toLong()
        layouts.forEach { layout ->
            val entry = layout.entry
            val nameBytes = layout.nameBytes
            central.writeLe32(CENTRAL_SIGNATURE)
            central.writeLe16((UNIX_CREATOR shl 8) or VERSION_20)
            central.writeLe16(VERSION_20)
            central.writeLe16(layout.flags)
            central.writeLe16(STORED)
            central.writeLe16(0)
            central.writeLe16(0)
            central.writeLe32(layout.crc)
            central.writeLe32(entry.bytes.size.toLong())
            central.writeLe32(entry.bytes.size.toLong())
            central.writeLe16(nameBytes.size)
            central.writeLe16(entry.centralExtra.size)
            central.writeLe16(entry.centralComment.size)
            central.writeLe16(0)
            central.writeLe16(0)
            central.writeLe32((entry.unixMode.toLong() and 0xffff) shl 16)
            central.writeLe32(layout.localOffset)
            central.write(nameBytes)
            central.write(entry.centralExtra)
            central.write(entry.centralComment)
        }

        val centralBytes = central.toByteArray()
        val output = ByteArrayOutputStream()
        output.write(local.toByteArray())
        output.write(centralBytes)
        output.writeLe32(EOCD_SIGNATURE)
        output.writeLe16(0)
        output.writeLe16(0)
        output.writeLe16(entries.size)
        output.writeLe16(entries.size)
        output.writeLe32(centralBytes.size.toLong())
        output.writeLe32(centralOffset)
        output.writeLe16(archiveComment.size)
        output.write(archiveComment)
        return output.toByteArray()
    }

    private fun entriesFor(path: String, resource: ByteArray): List<FixtureEntry> = listOf(
        FixtureEntry(ROOT_MANIFEST, manifestBytes(path, resource)),
        FixtureEntry(path, resource),
    )

    private fun deepPathFixture(): DeepPathFixture {
        val directories = (0 until 62).map { "d${it.toString().padStart(2, '0')}" }
        val segments = directories + "asset.png"
        val path = segments.joinToString("/")
        val png = smallPng()
        val manifest = FixtureEntry(ROOT_MANIFEST, manifestBytes(path, png))
        val directoryEntries = (1 until segments.size).map { count ->
            FixtureEntry(segments.take(count).joinToString("/", postfix = "/"), byteArrayOf(), isDirectory = true)
        }
        return DeepPathFixture(listOf(manifest) + directoryEntries + FixtureEntry(path, png), path)
    }

    private fun manifestBytes(
        path: String,
        resource: ByteArray,
        digestOverride: String? = null,
        mediaType: String = "image/png",
    ): ByteArray {
        val digest = digestOverride ?: sha256(resource)
        return """
            {"packId":"synthetic-pack","manifestVersion":2,"worldDefinitionRef":"first-city","engineCompatibility":1,"rendererPolicyVersion":1,"requiredCapabilities":["first-city.canopy.image-png"],"assetReferences":[{"refId":"asset","path":"$path","mediaType":"$mediaType","sha256":"$digest"}]}
        """.trimIndent().toByteArray(UTF8)
    }

    private fun v3Resources(
        paths: List<String> = V3_RESOURCE_PATHS,
        resource: ByteArray = smallPng(),
    ): Map<String, ByteArray> = paths.associateWith { resource }

    private fun v3Entries(
        resources: Map<String, ByteArray>,
        canvasWidth: Int = 1,
        canvasHeight: Int = 1,
        digestOverrides: Map<String, String> = emptyMap(),
    ): List<FixtureEntry> = listOf(
        FixtureEntry(
            ROOT_MANIFEST,
            v3ManifestBytes(resources, canvasWidth, canvasHeight, digestOverrides),
        ),
    ) + resources.map { (path, bytes) -> FixtureEntry(path, bytes) }

    private fun v3ManifestBytes(
        resources: Map<String, ByteArray>,
        canvasWidth: Int = 1,
        canvasHeight: Int = 1,
        digestOverrides: Map<String, String> = emptyMap(),
    ): ByteArray {
        val paths = resources.keys.toList()
        require(paths.size == 4)
        val referenceIds = listOf("plane-background", "plane-middleground", "plane-foreground", "receiver-mask")
        val references = paths.mapIndexed { index, path ->
            val digest = digestOverrides[path] ?: sha256(resources.getValue(path))
            "{\"refId\":\"${referenceIds[index]}\",\"path\":\"$path\",\"mediaType\":\"image/png\",\"sha256\":\"$digest\"}"
        }.joinToString(",")
        return """
            {"packId":"synthetic-multiresource","manifestVersion":3,"worldDefinitionRef":"registered-multi-plane","engineCompatibility":1,"rendererPolicyVersion":2,"requiredCapabilities":["world.planes.image-png","world.receiver.mask-png"],"optionalCapabilities":[],"assetReferences":[$references],"canvas":{"width":$canvasWidth,"height":$canvasHeight},"planes":[{"role":"Background","assetRef":"plane-background"},{"role":"Middleground","assetRef":"plane-middleground"},{"role":"Foreground","assetRef":"plane-foreground"}],"receiver":{"assetRef":"receiver-mask","planeRole":"Foreground","bounds":{"left":0,"top":0,"right":$canvasWidth,"bottom":$canvasHeight}}}
        """.trimIndent().toByteArray(UTF8)
    }

    private fun accepted(result: ScenePackResourceValidationResult): ScenePackResourceValidationResult.Accepted =
        result as? ScenePackResourceValidationResult.Accepted
            ?: throw AssertionError("Expected accepted result, got $result")

    private fun acceptedV3(result: ScenePackResourceValidationResult): ScenePackResourceValidationResult.AcceptedV3 =
        result as? ScenePackResourceValidationResult.AcceptedV3
            ?: throw AssertionError("Expected accepted v3 result, got $result")

    private fun acceptedV5(result: ScenePackResourceValidationResult): ScenePackResourceValidationResult.AcceptedV5 =
        result as? ScenePackResourceValidationResult.AcceptedV5
            ?: throw AssertionError("Expected accepted v5 result, got $result")

    private fun acceptedV6(result: ScenePackResourceValidationResult): ScenePackResourceValidationResult.AcceptedV6 =
        result as? ScenePackResourceValidationResult.AcceptedV6
            ?: throw AssertionError("Expected accepted v6 result, got $result")

    private fun v6FixtureEntries(withWindDebris: Boolean, withDataFixtures: Boolean): List<FixtureEntry> {
        val archive = File("..", V5_ARCHIVE_PATH)
        require(archive.isFile) { "Required v5 fixture archive is unavailable: $archive" }
        val (sourceManifest, sourceResources) = ZipFile(archive).use { zipFile ->
            val manifest = MAPPER.readTree(zipFile.getInputStream(zipFile.getEntry(ROOT_MANIFEST))) as ObjectNode
            val resources = manifest["assetReferences"].map { it["path"].asText() }.associateWith { path ->
                zipFile.getInputStream(zipFile.getEntry(path)).use { it.readBytes() }
            }
            manifest to resources
        }
        sourceManifest.put("manifestVersion", 6)
        sourceManifest.put("rendererPolicyVersion", 5)
        val optional = sourceManifest["optionalCapabilities"] as ArrayNode
        val retainedCapabilities = optional.map { it.asText() }
            .filterNot { it == "world.wind-debris.sprites-png" }
            .toMutableList()
        if (withWindDebris) retainedCapabilities += "world.wind-debris.sprites-png"
        if (withDataFixtures) retainedCapabilities += "world.data-fixtures.hourly"
        val replacementCapabilities = MAPPER.createArrayNode()
        retainedCapabilities.forEach(replacementCapabilities::add)
        sourceManifest.set<ArrayNode>("optionalCapabilities", replacementCapabilities)
        if (withWindDebris) {
            sourceManifest.set<ArrayNode>("windDebrisSprites", sourceManifest["windDebrisSprites"] as ArrayNode)
        } else {
            sourceManifest.remove("windDebrisSprites")
        }
        if (withDataFixtures) {
            sourceManifest.set<ArrayNode>(
                "dataFixtureFields",
                MAPPER.createArrayNode().add(ScenePackDataFixtureField.RAIN_AMOUNT.wireId),
            )
        } else {
            sourceManifest.remove("dataFixtureFields")
        }
        if (!withWindDebris) {
            val references = sourceManifest["assetReferences"] as ArrayNode
            while (references.size() > 4) references.remove(references.size() - 1)
        }
        val paths = sourceManifest["assetReferences"].map { it["path"].asText() }
        return listOf(FixtureEntry(ROOT_MANIFEST, MAPPER.writeValueAsBytes(sourceManifest))) +
            paths.map { path -> FixtureEntry(path, sourceResources.getValue(path)) }
    }

    private fun readBe32(bytes: ByteArray, offset: Int): Int =
        ((bytes[offset].toInt() and 0xff) shl 24) or
            ((bytes[offset + 1].toInt() and 0xff) shl 16) or
            ((bytes[offset + 2].toInt() and 0xff) shl 8) or
            (bytes[offset + 3].toInt() and 0xff)

    private fun rejected(
        result: ScenePackResourceValidationResult,
        expected: ScenePackResourceRejection,
    ) {
        assertTrue("Expected rejection $expected, got $result", result is ScenePackResourceValidationResult.Rejected)
        assertEquals(expected, (result as ScenePackResourceValidationResult.Rejected).reason)
    }

    private fun readBuilderIdentity(fileName: String): String {
        val output = File(File("..", EVIDENCE_DIRECTORY), fileName).readText()
        val match = BUILDER_IDENTITY.find(output)
        assertNotNull("Builder output must report a content identity", match)
        return match!!.groupValues[1]
    }

    private fun requireEnvironment(name: String): String =
        System.getenv(name)?.takeIf { it.isNotBlank() }
            ?: throw AssertionError("Required environment variable $name is not set")

    private fun centralDirectorySize(entries: List<FixtureEntry>): Int = entries.sumOf { entry ->
        CENTRAL_RECORD_FIXED_BYTES + entry.name.toByteArray(UTF8).size + entry.centralExtra.size + entry.centralComment.size
    }

    private fun extraField(data: ByteArray): ByteArray = ByteArrayOutputStream().apply {
        writeLe16(0xcafe)
        writeLe16(data.size)
        write(data)
    }.toByteArray()

    private fun smallPng(width: Int = 1, height: Int = 1): ByteArray = pngWithChunks(
        "IHDR" to ihdrData(width, height),
        "IDAT" to compressedOnePixelRgba(),
        "IEND" to byteArrayOf(),
    )

    private fun pngOfSize(totalSize: Int, width: Int = 1, height: Int = 1): ByteArray {
        val idatLength = totalSize - PNG_SIGNATURE.size - (12 + PNG_IHDR_SIZE) - 12 - 12
        require(idatLength >= 0)
        return pngWithChunks(
            "IHDR" to ihdrData(width, height),
            "IDAT" to ByteArray(idatLength),
            "IEND" to byteArrayOf(),
        )
    }

    private fun ihdrData(width: Int = 1, height: Int = 1): ByteArray = ByteArray(PNG_IHDR_SIZE).also { data ->
        data.writeBe32(0, width)
        data.writeBe32(4, height)
        data[8] = 8
        data[9] = 6
        data[10] = 0
        data[11] = 0
        data[12] = 0
    }

    private fun compressedOnePixelRgba(): ByteArray = ByteArrayOutputStream().use { output ->
        DeflaterOutputStream(output).use { it.write(byteArrayOf(0, 0, 0, 0, 0)) }
        output.toByteArray()
    }

    private fun pngWithChunks(vararg chunks: Pair<String, ByteArray>): ByteArray = ByteArrayOutputStream().apply {
        write(PNG_SIGNATURE)
        chunks.forEach { (type, data) ->
            val typeBytes = type.toByteArray(StandardCharsets.US_ASCII)
            writeBe32(data.size.toLong())
            write(typeBytes)
            write(data)
            val crc = CRC32().apply {
                update(typeBytes)
                update(data)
            }.value
            writeBe32(crc)
        }
    }.toByteArray()

    private fun sha256(bytes: ByteArray): String = MessageDigest.getInstance("SHA-256")
        .digest(bytes)
        .joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }

    private fun ByteArray.writeBe32(offset: Int, value: Int) {
        for (index in 0..3) this[offset + index] = (value ushr (24 - index * 8)).toByte()
    }

    private fun ByteArrayOutputStream.writeLe16(value: Int) {
        write(value and 0xff)
        write((value ushr 8) and 0xff)
    }

    private fun ByteArrayOutputStream.writeLe32(value: Long) {
        for (index in 0..3) write(((value ushr (index * 8)) and 0xff).toInt())
    }

    private fun ByteArrayOutputStream.writeBe32(value: Long) {
        for (index in 0..3) write(((value ushr (24 - index * 8)) and 0xff).toInt())
    }

    private data class FixtureEntry(
        val name: String,
        val bytes: ByteArray,
        val isDirectory: Boolean = name.endsWith('/'),
        val unixMode: Int = if (isDirectory) S_IFDIR or 0x1ed else S_IFREG or 0x1a4,
        val localExtra: ByteArray = byteArrayOf(),
        val centralExtra: ByteArray = byteArrayOf(),
        val centralComment: ByteArray = byteArrayOf(),
    )

    private data class ZipLayout(
        val entry: FixtureEntry,
        val nameBytes: ByteArray,
        val flags: Int,
        val crc: Long,
        val localOffset: Long,
    )

    private data class DeepPathFixture(val entries: List<FixtureEntry>, val assetPath: String)

    companion object {
        private const val ROOT_MANIFEST = "manifest.json"
        private const val BASELINE_SOURCE_ASSET =
            "docs/scene-pack-examples/first-city-canopy-baseline/assets/first-city/canopy/baseline.png"
        private const val OLIVE_SOURCE_ASSET =
            "docs/scene-pack-examples/first-city-canopy-olive/assets/first-city/canopy/olive.png"
        private const val ARTIFACT_BASELINE_ENV = "OX91_PACK_BASELINE_ARTIFACT"
        private const val ARTIFACT_OLIVE_ENV = "OX91_PACK_OLIVE_ARTIFACT"
        private const val EVIDENCE_DIRECTORY = ".codex/test-artifacts/163-ox91-pack-resource-validation"
        private const val V3_ARCHIVE_ENV = "OX_PACK3_ARCHIVE"
        private const val V5_ARCHIVE_PATH =
            ".codex/test-artifacts/250-ox-obj2-bounded-wind-debris/registered-park-wind-debris-v5.zip"
        private val MAPPER = ObjectMapper()
        private const val MAX_ZIP_COMMENT_BYTES = 65_535
        private val V3_RESOURCE_PATHS = listOf(
            "assets/world/background.png",
            "assets/world/middleground.png",
            "assets/world/foreground.png",
            "assets/world/walkway-mask.png",
        )
        private const val FLAG_UTF8 = 1 shl 11
        private const val VERSION_20 = 20
        private const val UNIX_CREATOR = 3
        private const val STORED = 0
        private const val LOCAL_SIGNATURE = 0x04034b50L
        private const val CENTRAL_SIGNATURE = 0x02014b50L
        private const val EOCD_SIGNATURE = 0x06054b50L
        private const val CENTRAL_RECORD_FIXED_BYTES = 46
        private const val PNG_IHDR_SIZE = 13
        private const val S_IFREG = 0x8000
        private const val S_IFDIR = 0x4000
        private const val S_IFLNK = 0xa000
        private val PNG_SIGNATURE = byteArrayOf(
            0x89.toByte(), 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a,
        )
        private val UTF8 = StandardCharsets.UTF_8
        private val BUILDER_IDENTITY = Regex("contentIdentity=(sha256:[0-9a-f]{64})")
    }
}
