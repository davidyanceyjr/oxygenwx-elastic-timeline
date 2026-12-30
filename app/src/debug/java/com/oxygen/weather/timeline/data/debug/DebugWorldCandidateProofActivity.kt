package com.oxygen.weather.timeline.data.debug

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.fasterxml.jackson.databind.ObjectMapper
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalog
import com.oxygen.weather.timeline.data.scenepack.ScenePackInstallOutcome
import com.oxygen.weather.timeline.data.scenepack.ScenePackInstaller
import com.oxygen.weather.timeline.data.scenepack.ScenePackPlaneRole
import com.oxygen.weather.timeline.ui.WorldPackCandidate
import com.oxygen.weather.timeline.ui.WorldPackCandidateLoader
import com.oxygen.weather.timeline.ui.WorldPackCandidateResource
import com.oxygen.weather.timeline.ui.WorldPackDecodeProgress
import com.oxygen.weather.timeline.ui.WorldPackLoadResult
import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest
import java.util.Collections
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.async
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Debug-only real-install, decode, ownership, and deterministic cancellation proof. */
class DebugWorldCandidateProofActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                runProof()
            } finally {
                withContext(NonCancellable + Dispatchers.Main) { finish() }
            }
        }
    }

    private suspend fun runProof() {
        val proofRoot = File(filesDir, PROOF_DIRECTORY)
        val fixture = File(proofRoot, FIXTURE_NAME)
        val reportFile = File(proofRoot, REPORT_NAME)
        val report = linkedMapOf<String, Any?>(
            "cycleId" to "245-ox-run2-bounded-world-candidate",
            "fixtureSha256Expected" to EXPECTED_FIXTURE_SHA256,
            "fixturePath" to "files/$PROOF_DIRECTORY/$FIXTURE_NAME",
            "deviceModel" to android.os.Build.MODEL,
        )
        var first: WorldPackCandidate? = null
        var second: WorldPackCandidate? = null
        val firstBorrowed = mutableListOf<android.graphics.Bitmap>()
        val secondBorrowed = mutableListOf<android.graphics.Bitmap>()
        val cancelledBorrowed = Collections.synchronizedList(mutableListOf<android.graphics.Bitmap>())
        val workerThreads = Collections.synchronizedList(mutableListOf<String>())
        var cancelledAttemptObserved = false

        try {
            check(fixture.isFile) { "Fixed app-private fixture is missing" }
            val fixtureDigest = sha256(fixture)
            check(fixtureDigest == EXPECTED_FIXTURE_SHA256) { "Fixture SHA-256 mismatch" }
            report["fixtureSha256Actual"] = fixtureDigest
            report["fixtureBytes"] = fixture.length()

            val installer = ScenePackInstaller(File(proofRoot, INSTALL_DIRECTORY))
            val installed = installer.install(fixture, FIXTURE_DISPLAY_NAME, FIXTURE_VERSION)
            check(installed.outcome == ScenePackInstallOutcome.INSTALLED) {
                "Fixture install failed: ${installed.outcome} ${installed.reason.orEmpty()}"
            }
            val entry = installer.queryCatalog(InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA)
                .single { it.id.value == installed.packId }
            val resolver: (com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry) ->
                com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationMultiPlane? =
                installer::resolveCurrentGenerationMultiPlane

            val a = WorldPackCandidateLoader.loadMultiPlane(entry, resolver) {
                workerThreads += Thread.currentThread().name
            }.requireCandidate()
            first = a
            firstBorrowed += borrowBitmaps(a)
            check(a.resources.size == 4)
            check(a.contentIdentity == installed.contentIdentity)
            val afterA = WorldPackCandidateLoader.admissionSnapshot()
            report["candidateA"] = candidateRecord(a)
            report["admissionAfterA"] = admissionRecord(afterA.liveCandidateSlots,
                afterA.retainedDecodedBytes, afterA.decodeInFlight)

            val b = WorldPackCandidateLoader.loadMultiPlane(entry, resolver) {
                workerThreads += Thread.currentThread().name
            }
                .requireCandidate()
            second = b
            secondBorrowed += borrowBitmaps(b)
            check(b.resources.size == 4)
            check(b.contentIdentity == a.contentIdentity)
            val afterB = WorldPackCandidateLoader.admissionSnapshot()
            check(afterB.liveCandidateSlots == 2)
            report["candidateB"] = candidateRecord(b)
            report["decodeWorkerThreads"] = workerThreads.distinct()
            report["admissionAfterB"] = admissionRecord(afterB.liveCandidateSlots,
                afterB.retainedDecodedBytes, afterB.decodeInFlight)

            b.close()
            val afterBClosed = WorldPackCandidateLoader.admissionSnapshot()
            val secondRecycled = secondBorrowed.all { it.isRecycled }
            val firstSurvivedB = firstBorrowed.none { it.isRecycled } && a.plane(ScenePackPlaneRole.Background).isRecycled.not()
            check(secondRecycled) { "Closing candidate B did not recycle all four images" }
            check(firstSurvivedB) { "Closing candidate B affected candidate A" }
            check(afterBClosed.liveCandidateSlots == 1 && afterBClosed.retainedDecodedBytes == a.decodedAllocationBytesTotal)
            report["afterBClosed"] = mapOf(
                "allFourRecycled" to secondRecycled,
                "candidateARemainsValid" to firstSurvivedB,
                "admission" to admissionRecord(afterBClosed.liveCandidateSlots,
                    afterBClosed.retainedDecodedBytes, afterBClosed.decodeInFlight),
            )

            val cancellationAttempt = kotlinx.coroutines.coroutineScope {
                val attempt = async {
                    val attemptJob = currentCoroutineContext()[Job]
                        ?: error("Cancellation proof has no attempt job")
                    WorldPackCandidateLoader.loadMultiPlane(entry, resolver) { progress ->
                        workerThreads += Thread.currentThread().name
                        cancelledBorrowed += progress.bitmap
                        if (progress.index == 2) {
                            attemptJob.cancel(CancellationException("RUN.2 deterministic cancellation after two resources"))
                        }
                    }
                }
                try {
                    attempt.await()
                    false
                } catch (_: CancellationException) {
                    true
                }
            }
            cancelledAttemptObserved = cancellationAttempt
            val afterCancellation = WorldPackCandidateLoader.admissionSnapshot()
            val cancellationRecycled = cancelledBorrowed.size == 2 && cancelledBorrowed.all { it.isRecycled }
            val firstSurvivedCancellation = firstBorrowed.none { it.isRecycled } &&
                a.receiverMask.isRecycled.not()
            check(cancelledAttemptObserved) { "Cancellation attempt unexpectedly returned" }
            check(cancellationRecycled) { "Cancellation did not recycle both temporary images" }
            check(firstSurvivedCancellation) { "Cancellation affected candidate A" }
            check(afterCancellation.liveCandidateSlots == 1 && !afterCancellation.decodeInFlight)
            report["cancellation"] = mapOf(
                "afterResourceCount" to cancelledBorrowed.size,
                "attemptCancelled" to cancelledAttemptObserved,
                "bothTemporaryImagesRecycled" to cancellationRecycled,
                "candidateARemainsValid" to firstSurvivedCancellation,
                "admission" to admissionRecord(afterCancellation.liveCandidateSlots,
                    afterCancellation.retainedDecodedBytes, afterCancellation.decodeInFlight),
            )

            a.close()
            val afterFirstClose = WorldPackCandidateLoader.admissionSnapshot()
            val firstRecycledAfterFirstClose = firstBorrowed.all { it.isRecycled }
            a.close()
            val afterRepeatedClose = WorldPackCandidateLoader.admissionSnapshot()
            check(firstRecycledAfterFirstClose && afterRepeatedClose.liveCandidateSlots == 0 &&
                afterRepeatedClose.retainedDecodedBytes == 0L
            ) { "Closing candidate A did not release every image and reservation" }
            report["candidateARelease"] = mapOf(
                "recycledAfterFirstClose" to firstRecycledAfterFirstClose,
                "closeCalls" to 2,
                "admissionAfterFirstClose" to admissionRecord(afterFirstClose.liveCandidateSlots,
                    afterFirstClose.retainedDecodedBytes, afterFirstClose.decodeInFlight),
                "admissionAfterRepeatedClose" to admissionRecord(afterRepeatedClose.liveCandidateSlots,
                    afterRepeatedClose.retainedDecodedBytes, afterRepeatedClose.decodeInFlight),
            )
            report["passed"] = true
        } catch (cancelled: CancellationException) {
            report["passed"] = false
            report["failure"] = "Proof activity cancelled: ${cancelled.message.orEmpty()}"
            throw cancelled
        } catch (failure: Throwable) {
            report["passed"] = false
            report["failure"] = "${failure::class.java.simpleName}: ${failure.message.orEmpty()}"
        } finally {
            second?.let { candidate -> if (candidate.isOpen) candidate.close() }
            first?.let { candidate ->
                if (candidate.isOpen) {
                    candidate.close()
                    candidate.close()
                }
            }
            val finalAdmission = WorldPackCandidateLoader.admissionSnapshot()
            report["finalAdmission"] = admissionRecord(finalAdmission.liveCandidateSlots,
                finalAdmission.retainedDecodedBytes, finalAdmission.decodeInFlight)
            report["candidateAImagesRecycled"] = firstBorrowed.all { it.isRecycled }
            report["candidateBImagesRecycled"] = secondBorrowed.all { it.isRecycled }
            report["cancelledTemporaryImagesRecycled"] =
                cancelledBorrowed.size == 2 && cancelledBorrowed.all { it.isRecycled }
            proofRoot.mkdirs()
            ObjectMapper().writeValue(reportFile, report)
        }
    }

    private fun WorldPackLoadResult.requireCandidate(): WorldPackCandidate = when (this) {
        is WorldPackLoadResult.Success -> candidate
        is WorldPackLoadResult.Failure -> error("Candidate load failed: $reason")
    }

    private fun borrowBitmaps(candidate: WorldPackCandidate): List<android.graphics.Bitmap> =
        candidate.resources.map { resource -> bitmapFor(candidate, resource) }

    private fun bitmapFor(
        candidate: WorldPackCandidate,
        resource: WorldPackCandidateResource,
    ): android.graphics.Bitmap = if (resource.isReceiver) {
        candidate.receiverMask
    } else {
        candidate.plane(requireNotNull(resource.planeRole))
    }

    private fun candidateRecord(candidate: WorldPackCandidate): Map<String, Any?> = mapOf(
        "identity" to candidate.contentIdentity,
        "packId" to candidate.packId,
        "version" to candidate.contentVersion,
        "planeRoles" to candidate.planeRoles.map { it.name },
        "optionalSkyDisposition" to candidate.skyDisposition.name,
        "skyProfile" to candidate.skyProfile?.let {
            mapOf("skyTintArgb" to it.skyTintArgb, "horizonTintArgb" to it.horizonTintArgb)
        },
        "resources" to candidate.resources.map { resource ->
            val bitmap = bitmapFor(candidate, resource)
            mapOf(
                "referenceId" to resource.referenceId,
                "role" to resource.planeRole?.name,
                "receiver" to resource.isReceiver,
                "width" to bitmap.width,
                "height" to bitmap.height,
                "config" to bitmap.config?.name,
                "hasAlpha" to bitmap.hasAlpha(),
                "mutable" to bitmap.isMutable,
                "premultiplied" to bitmap.isPremultiplied,
                "encodedBytes" to resource.encodedBytes,
                "allocationBytes" to resource.decodedAllocationBytes,
            )
        },
        "encodedBytesTotal" to candidate.encodedBytesTotal,
        "decodedAllocationBytesTotal" to candidate.decodedAllocationBytesTotal,
        "reservedWorstCaseBytes" to candidate.reservedWorstCaseBytes,
        "refinedPeakBytes" to candidate.refinedPeakBytes,
        "accountedPeakBytes" to candidate.accountedPeakBytes,
    )

    private fun admissionRecord(slots: Int, retained: Long, decoding: Boolean) =
        mapOf("liveCandidateSlots" to slots, "retainedDecodedBytes" to retained, "decodeInFlight" to decoding)

    private suspend fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val buffer = ByteArray(16 * 1024)
        FileInputStream(file).use { input ->
            while (true) {
                currentCoroutineContext().ensureActive()
                val read = input.read(buffer)
                if (read < 0) break
                digest.update(buffer, 0, read)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    companion object {
        private const val PROOF_DIRECTORY = "ox-run2-proof"
        private const val FIXTURE_NAME = "fixture.zip"
        private const val REPORT_NAME = "report.json"
        private const val INSTALL_DIRECTORY = "installed"
        private const val FIXTURE_DISPLAY_NAME = "Registered Park proof"
        private const val FIXTURE_VERSION = "run2-device-proof-v1"
        private const val EXPECTED_FIXTURE_SHA256 =
            "e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075"
    }
}
