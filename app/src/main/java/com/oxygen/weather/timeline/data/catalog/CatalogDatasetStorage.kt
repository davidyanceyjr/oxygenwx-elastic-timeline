package com.oxygen.weather.timeline.data.catalog

import java.security.MessageDigest
import java.time.Instant
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Storage purpose is separate from the source origin captured inside the recording. */
enum class CatalogStorageNamespace { LIVE, SIMULATED, REPLAY }

sealed interface StoredCatalogResult {
    data class Found(
        val recording: CatalogRecording,
        val storedAt: Instant?,
        val payloadSha256: String,
        val invalidCandidates: List<String> = emptyList(),
    ) : StoredCatalogResult
    data object Missing : StoredCatalogResult
    data class Invalid(val reasons: List<String>) : StoredCatalogResult
}

enum class CatalogPersistResult { PERSISTED, SUPERSEDED }

/** Validates the entire recording envelope and keeps retrieval metadata outside its payload. */
class CatalogDatasetStorage(private val dao: CatalogDatasetDao) {
    /** Optional debug instrumentation for save attempts; cache reads never invoke it. */
    internal var onSaveAttempt: (() -> Unit)? = null

    suspend fun save(namespace: CatalogStorageNamespace, recording: CatalogRecording, storedAt: Instant? = null, liveSnapshotLimit: Int = 2): CatalogPersistResult {
        onSaveAttempt?.invoke()
        val row = withContext(Dispatchers.Default) { encodeRow(namespace, recording, storedAt) }
        if (namespace == CatalogStorageNamespace.LIVE) {
            require(liveSnapshotLimit >= 1)
            return if (dao.persistLive(row, liveSnapshotLimit)) CatalogPersistResult.PERSISTED else CatalogPersistResult.SUPERSEDED
        }
        dao.replaceDataset(row)
        return CatalogPersistResult.PERSISTED
    }

    private fun encodeRow(namespace: CatalogStorageNamespace, recording: CatalogRecording, storedAt: Instant?): CatalogDatasetRow {
        require(namespace != CatalogStorageNamespace.LIVE || storedAt != null) {
            "New LIVE snapshots require a retrieval timestamp"
        }
        val catalog = recording.catalog
        require(namespace == CatalogStorageNamespace.REPLAY || namespace.name == catalog.provenance.origin.name) {
            "Storage namespace does not match captured origin"
        }
        val bytes = RecordedCatalogCodec.encode(recording)
        val version = RecordedCatalogCodec.storedSchemaVersion(bytes)
        return CatalogDatasetRow(
            locationId = catalog.location.id.value,
            storageNamespace = namespace.name,
            datasetId = catalog.datasetId.value,
            asOf = catalog.asOf.toString(),
            asOfEpochSecond = catalog.asOf.epochSecond,
            asOfNano = catalog.asOf.nano,
            storedAtEpochSecond = storedAt?.epochSecond,
            storedAtNano = storedAt?.nano,
            capturedOrigin = catalog.provenance.origin.name,
            payloadFormatVersion = version,
            payload = bytes,
        )
    }

    suspend fun load(
        location: CatalogLocation,
        namespace: CatalogStorageNamespace,
        datasetId: DatasetId,
    ): StoredCatalogResult {
        val rows = dao.findCandidates(location.id.value, namespace.name, datasetId.value)
        if (rows.isEmpty()) return StoredCatalogResult.Missing
        return withContext(Dispatchers.Default) {
            val invalid = mutableListOf<String>()
            for (row in rows) {
                val recording = validateRow(row, location, namespace, datasetId, invalid) ?: continue
                val storedAt = if (row.storedAtEpochSecond == null && row.storedAtNano == null) null
                    else if (row.storedAtEpochSecond != null && row.storedAtNano != null && row.storedAtNano in 0..999_999_999)
                        Instant.ofEpochSecond(row.storedAtEpochSecond, row.storedAtNano.toLong())
                    else {
                        invalid += "Invalid retrieval timestamp metadata"
                        continue
                    }
                return@withContext StoredCatalogResult.Found(
                    recording,
                    storedAt,
                    sha256(row.payload),
                    invalid.toList(),
                )
            }
            StoredCatalogResult.Invalid(invalid.ifEmpty { listOf("No compatible catalog candidate") })
        }
    }

    /** Loads one exact LIVE snapshot and verifies its stored payload before decoding it. */
    internal suspend fun loadExactLive(
        location: CatalogLocation,
        datasetId: DatasetId,
        asOf: Instant,
        expectedPayloadSha256: String,
    ): StoredCatalogResult {
        if (!PAYLOAD_SHA256_PATTERN.matches(expectedPayloadSha256)) {
            return StoredCatalogResult.Invalid(listOf("Expected LIVE payload SHA-256 is malformed"))
        }
        val rows = dao.findCandidates(location.id.value, CatalogStorageNamespace.LIVE.name, datasetId.value)
        val exactRows = rows.filter { it.asOfEpochSecond == asOf.epochSecond && it.asOfNano == asOf.nano }
        if (exactRows.isEmpty()) return StoredCatalogResult.Missing
        if (exactRows.size != 1) {
            return StoredCatalogResult.Invalid(listOf("More than one LIVE row matches the requested asOf"))
        }
        return withContext(Dispatchers.Default) {
            val row = exactRows.single()
            if (row.asOf != asOf.toString()) {
                return@withContext StoredCatalogResult.Invalid(
                    listOf("Stored LIVE asOf text does not match the requested asOf"),
                )
            }
            val actualPayloadSha256 = sha256(row.payload)
            if (actualPayloadSha256 != expectedPayloadSha256) {
                return@withContext StoredCatalogResult.Invalid(
                    listOf("Stored LIVE payload SHA-256 does not match the requested identity"),
                )
            }
            val invalid = mutableListOf<String>()
            val recording = validateRow(row, location, CatalogStorageNamespace.LIVE, datasetId, invalid)
                ?: return@withContext StoredCatalogResult.Invalid(invalid)
            val storedAt = if (row.storedAtEpochSecond == null && row.storedAtNano == null) null
                else if (row.storedAtEpochSecond != null && row.storedAtNano != null && row.storedAtNano in 0..999_999_999)
                    Instant.ofEpochSecond(row.storedAtEpochSecond, row.storedAtNano.toLong())
                else return@withContext StoredCatalogResult.Invalid(
                    listOf("Invalid retrieval timestamp metadata"),
                )
            StoredCatalogResult.Found(recording, storedAt, actualPayloadSha256)
        }
    }

    private fun validateRow(
        row: CatalogDatasetRow,
        location: CatalogLocation,
        namespace: CatalogStorageNamespace,
        datasetId: DatasetId,
        invalid: MutableList<String>,
    ): CatalogRecording? {
        fun bad(reason: String): CatalogRecording? { invalid += reason; return null }
        if (row.payloadFormatVersion !in 1..6) return bad("Unsupported payload format version")
        val decoded = RecordedCatalogCodec.decode(row.payload)
        if (decoded is RecordingDecodeResult.Failure) return bad("${decoded.kind}: ${decoded.detail}")
        val recording = (decoded as RecordingDecodeResult.Success).recording
        val catalog = recording.catalog
        val payloadVersion = try { RecordedCatalogCodec.storedSchemaVersion(row.payload) } catch (_: Exception) { -1 }
        if (payloadVersion != row.payloadFormatVersion ||
            catalog.location.id.value != row.locationId || catalog.location != location ||
            catalog.datasetId.value != row.datasetId || catalog.datasetId != datasetId ||
            catalog.asOf.toString() != row.asOf || catalog.asOf.epochSecond != row.asOfEpochSecond ||
            catalog.asOf.nano != row.asOfNano || catalog.provenance.origin.name != row.capturedOrigin ||
            (namespace != CatalogStorageNamespace.REPLAY && namespace.name != row.capturedOrigin)
        ) return bad("Row metadata does not match requested location or recording")
        return recording
    }

    private fun sha256(bytes: ByteArray): String = MessageDigest.getInstance("SHA-256")
        .digest(bytes)
        .joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }

    private companion object {
        val PAYLOAD_SHA256_PATTERN = Regex("[0-9a-f]{64}")
    }

    suspend fun history(locationId: LocationId, namespace: CatalogStorageNamespace): List<StoredDatasetIdentity> =
        dao.history(locationId.value, namespace.name).map { row ->
            StoredDatasetIdentity(row.locationId, namespace, row.datasetId, Instant.parse(row.asOf), row.capturedOrigin,
                row.payloadFormatVersion, row.storedAtEpochSecond?.let { sec -> row.storedAtNano?.let { Instant.ofEpochSecond(sec, it.toLong()) } })
        }

    suspend fun delete(locationId: LocationId, namespace: CatalogStorageNamespace, datasetId: DatasetId): Int =
        dao.deleteDataset(locationId.value, namespace.name, datasetId.value)

    suspend fun deleteLocation(locationId: LocationId): Int = dao.deleteLocation(locationId.value)
}

data class StoredDatasetIdentity(
    val locationId: String,
    val namespace: CatalogStorageNamespace,
    val datasetId: String,
    val asOf: Instant,
    val capturedOrigin: String,
    val payloadFormatVersion: Int,
    val storedAt: Instant?,
)
