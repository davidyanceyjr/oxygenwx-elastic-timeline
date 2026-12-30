package com.oxygen.weather.timeline.data.debug

import android.content.Intent
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.oxygen.weather.timeline.ActivityVariantDelegate
import com.oxygen.weather.timeline.SELECTED_THEME_PACK_ID
import com.oxygen.weather.timeline.SELECTED_THEME_PREFERENCES
import com.oxygen.weather.timeline.data.catalog.ActiveCatalogSelection
import com.oxygen.weather.timeline.presentation.CatalogDiagnosticPresentation
import com.oxygen.weather.timeline.presentation.CatalogTimelineScenePresentation
import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolIcon
import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolId
import com.oxygen.weather.timeline.data.catalog.CatalogActivationCoordinator
import com.oxygen.weather.timeline.data.catalog.CatalogActivationRequest
import com.oxygen.weather.timeline.data.catalog.CacheOnlyLiveCatalogIdentity
import com.oxygen.weather.timeline.data.catalog.CatalogActivationState
import com.oxygen.weather.timeline.data.catalog.CatalogOrigin
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.DebugActivationResult
import com.oxygen.weather.timeline.data.catalog.LocationId
import com.oxygen.weather.timeline.data.catalog.PlaceSearcher
import com.oxygen.weather.timeline.data.catalog.SavedLocationResult
import com.oxygen.weather.timeline.data.catalog.CatalogRecording
import com.oxygen.weather.timeline.data.catalog.CatalogLocation
import com.oxygen.weather.timeline.data.scenepack.BundledFreeThemeMetadata
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeAvailability
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeCompatibility
import com.oxygen.weather.timeline.data.scenepack.AppOwnedThemeRegistration
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalog
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeOrigin
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeValidity
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeVersion
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGeneration
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationMultiPlane
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationV3
import com.oxygen.weather.timeline.data.scenepack.ScenePackInstallOutcome
import com.oxygen.weather.timeline.data.scenepack.ScenePackInstaller
import com.oxygen.weather.timeline.ui.FirstCityCanopyCandidateLoader
import com.oxygen.weather.timeline.ui.WorldPackCompositionAdapter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import java.time.Duration
import java.time.Instant
import java.security.MessageDigest

internal enum class DiagnosticGroup {
    CATALOG, SELECTION, MISSING;

    fun label() = when (this) {
        CATALOG -> "Catalog and delivery state"
        SELECTION -> "Selected time and sample support"
        MISSING -> "Unavailable fields"
    }
}

internal object DiagnosticPresetCodec {
    fun encode(groups: Set<DiagnosticGroup>) = groups.sortedBy { it.ordinal }.joinToString(",") { it.name }
    fun decode(value: String) = value.split(',').mapNotNull { name ->
        DiagnosticGroup.entries.firstOrNull { it.name == name }
    }.toSet()
}

/** Debug-build request decoder. MainActivity remains the sole activation owner. */
class CatalogPickerDelegate : ActivityVariantDelegate {
    private var scenePackInstaller: ScenePackInstaller? = null
    private var worldPackProofInstaller: ScenePackInstaller? = null
    private var installedWorldPackProofEntry: InstalledThemeCatalogEntry? = null
    private var requestError: String? = null
    private var previewFailureShownInLibrary = false
    private var entryJob: Job? = null
    private var entryGeneration = 0L
    private var sessionGeneration = 0L
    private var sessionCheckpoint: CatalogActivationCoordinator.Checkpoint? = null
    private val sessionRequestJobs = linkedSetOf<Job>()
    private var overlayVisible by mutableStateOf(false)
    private var showSg11SkySymbolReviewCard by mutableStateOf(true)
    private var selectedGroups by mutableStateOf(DiagnosticGroup.entries.toSet())
    private var configurePresets by mutableStateOf(false)
    private var presetName by mutableStateOf("")
    private var selectedPreset by mutableStateOf<String?>(null)

    override fun onMainActivityCreated(host: ActivityVariantDelegate.Host, intent: Intent): Boolean {
        restoreInstalledThemeChoices(host, intent)
        if (!hasCatalogRequest(intent)) return false
        startCatalogColdLaunch(host.activationCoordinator) { participant ->
            handleRequest(host, intent, participant)
        }
        return true
    }

    override fun onMainActivityNewIntent(host: ActivityVariantDelegate.Host, intent: Intent): Boolean {
        if (intent.action == ACTION_INSTALL_SCENE_PACK) {
            handleScenePackInstallRequest(host, intent)
            return true
        }
        if (!hasCatalogRequest(intent)) return false
        handleRequest(host, intent, null)
        return true
    }

    private fun handleScenePackInstallRequest(host: ActivityVariantDelegate.Host, request: Intent) {
        val before = OX57WeatherSnapshot.capture(host.activationCoordinator.state.value)
        val requestVersion = request.getIntExtra(EXTRA_SCENE_PACK_REQUEST_VERSION, -1)
        val archivePath = request.getStringExtra(EXTRA_SCENE_PACK_ARCHIVE_PATH)
        val displayName = request.getStringExtra(EXTRA_SCENE_PACK_DISPLAY_NAME)
        val appVersion = request.getStringExtra(EXTRA_SCENE_PACK_APP_VERSION)
        val interruptAfterFirstResourceWrite = request.getBooleanExtra(
            EXTRA_SCENE_PACK_INTERRUPT_AFTER_FIRST_RESOURCE,
            false,
        )
        val installer = installerFor(host)
        host.activityScope.launch {
            try {
                require(requestVersion == SCENE_PACK_REQUEST_VERSION) {
                    "Unsupported OX-57 debug request version"
                }
                require(!archivePath.isNullOrBlank()) { "Missing OX-57 local artifact path" }
                require(!displayName.isNullOrEmpty()) { "Missing OX-57 app-owned display name" }
                require(!appVersion.isNullOrEmpty()) { "Missing OX-57 app-owned version" }
                val suppliedPath = java.io.File(archivePath)
                val archiveFile = if (suppliedPath.isAbsolute) suppliedPath else {
                    java.io.File(host.activity.filesDir, suppliedPath.path)
                }

                val installAndCatalog = withContext(Dispatchers.IO) {
                    val result = installer.install(
                        archiveFile = archiveFile,
                        displayName = displayName,
                        version = appVersion,
                        interruptAfterFirstResourceWrite = interruptAfterFirstResourceWrite,
                    )
                    Triple(
                        result,
                        installer.queryCatalog(OX57_BUNDLED_FREE_METADATA_FIXTURE),
                        installer.queryCatalog(InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA),
                    )
                }
                val result = installAndCatalog.first
                val entries = installAndCatalog.second
                host.publishThemeCatalog(installAndCatalog.third)
                val matchingPackEntries = result.packId?.let { packId ->
                    entries.filter { it.id.value == packId && it.origin == InstalledThemeOrigin.APP_OWNED }
                }.orEmpty()
                val currentEntry = matchingPackEntries.singleOrNull()
                val expectedCurrent = result.currentRegistration
                val composerAssertionPassed = when {
                    expectedCurrent == null -> matchingPackEntries.isEmpty()
                    else -> matchingPackEntries.size == 1 && matchingPackEntries.single().let { entry ->
                        entry.displayName == expectedCurrent.displayName &&
                            entry.version == expectedCurrent.version &&
                            entry.validity == InstalledThemeValidity.COMPATIBLE
                    }
                }
                val candidateVisible = result.packId != null && matchingPackEntries.any {
                    it.version?.value == result.candidateVersion
                }
                val expectationSatisfied = composerAssertionPassed && when (result.outcome) {
                    ScenePackInstallOutcome.INSTALLED -> candidateVisible
                    ScenePackInstallOutcome.INTERRUPTED -> !candidateVisible
                    else -> true
                }
                val after = OX57WeatherSnapshot.capture(host.activationCoordinator.state.value)
                val weatherAndTimeUnchanged = before == after
                val log = org.json.JSONObject()
                    .put("event", "OX57Install")
                    .put("requestVersion", requestVersion)
                    .put("outcome", result.outcome.name)
                    .put("packId", result.packId)
                    .put("contentIdentity", result.contentIdentity)
                    .put("candidateVersion", result.candidateVersion)
                    .put("currentDisplayName", expectedCurrent?.displayName)
                    .put("currentVersion", expectedCurrent?.version?.value)
                    .put("compatibility", expectedCurrent?.compatibility?.name)
                    .put("catalogOrigin", currentEntry?.origin?.name)
                    .put("catalogValidity", currentEntry?.validity?.name)
                    .put("candidateVisible", candidateVisible)
                    .put("composerAssertionPassed", composerAssertionPassed)
                    .put("bundledFreeMetadataFixtureOnly", true)
                    .put("bundledFreeFixtureDisplayName", OX57_BUNDLED_FREE_METADATA_FIXTURE.displayName)
                    .put("bundledFreeFixtureVersion", OX57_BUNDLED_FREE_METADATA_FIXTURE.version?.value)
                    .put("interruptAfterFirstResourceWrite", interruptAfterFirstResourceWrite)
                    .put("weatherBefore", before.toLogJson())
                    .put("weatherAfter", after.toLogJson())
                    .put("weatherAndSelectedTimeUnchanged", weatherAndTimeUnchanged)
                    .put("supersededGenerationCleanupFailed", result.supersededGenerationCleanupFailed)
                    .put("reason", result.reason)
                    .put("expectationSatisfied", expectationSatisfied)
                Log.i(OX57_TAG, log.toString())
                check(expectationSatisfied) { "OX-57 committed catalog observation did not match its installer result" }
                check(weatherAndTimeUnchanged) { "OX-57 import changed the active weather facts or selected time" }
            } catch (error: Exception) {
                Log.e(OX57_TAG, "event=OX57Install requestAccepted=false reason=${error.message}", error)
            }
        }
    }

    override fun resolveInstalledScenePack(
        host: ActivityVariantDelegate.Host,
        entry: InstalledThemeCatalogEntry,
    ): ScenePackCurrentGeneration? {
        if (entry.id.value != FirstCityCanopyCandidateLoader.INSTALLED_BASELINE_PACK_ID ||
            entry.origin != InstalledThemeOrigin.APP_OWNED ||
            entry.validity != InstalledThemeValidity.COMPATIBLE
        ) return null
        val installer = synchronized(this) { scenePackInstaller } ?: return null
        return installer.resolveCurrentGeneration(entry)
    }

    override fun worldPackCandidateEntry(host: ActivityVariantDelegate.Host): InstalledThemeCatalogEntry? =
        installedWorldPackProofEntry

    override fun resolveWorldPackCandidate(
        host: ActivityVariantDelegate.Host,
        entry: InstalledThemeCatalogEntry,
    ): ScenePackCurrentGenerationV3? {
        if (entry.id.value != WorldPackCompositionAdapter.FIXTURE_PACK_ID ||
            entry.origin != InstalledThemeOrigin.APP_OWNED ||
            entry.validity != InstalledThemeValidity.COMPATIBLE
        ) return null
        val installer = synchronized(this) { worldPackProofInstaller } ?: return null
        return installer.resolveCurrentGenerationV3(entry)
    }

    override fun resolveWorldPackCandidateMultiPlane(
        host: ActivityVariantDelegate.Host,
        entry: InstalledThemeCatalogEntry,
    ): ScenePackCurrentGenerationMultiPlane? {
        if (entry.id.value != WorldPackCompositionAdapter.FIXTURE_PACK_ID ||
            entry.origin != InstalledThemeOrigin.APP_OWNED ||
            entry.validity != InstalledThemeValidity.COMPATIBLE
        ) return null
        val installer = synchronized(this) { worldPackProofInstaller } ?: return null
        return installer.resolveCurrentGenerationMultiPlane(entry)
    }

    private fun worldPackProofInstallerFor(host: ActivityVariantDelegate.Host): ScenePackInstaller = synchronized(this) {
        worldPackProofInstaller ?: ScenePackInstaller(
            java.io.File(java.io.File(host.activity.filesDir, RUN3_PROOF_DIRECTORY), RUN3_INSTALL_DIRECTORY),
        ).also { worldPackProofInstaller = it }
    }

    private fun restoreWorldPackProofEntry(host: ActivityVariantDelegate.Host): InstalledThemeCatalogEntry? {
        val proofRoot = java.io.File(host.activity.filesDir, RUN3_PROOF_DIRECTORY)
        val archive = java.io.File(proofRoot, RUN3_FIXTURE_NAME)
        val installer = worldPackProofInstallerFor(host)
        fun currentEntry(): InstalledThemeCatalogEntry? = installer.restoreCatalog(
            InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA,
        ).singleOrNull { entry ->
            entry.id.value == WorldPackCompositionAdapter.FIXTURE_PACK_ID &&
                entry.origin == InstalledThemeOrigin.APP_OWNED &&
                entry.validity == InstalledThemeValidity.COMPATIBLE
        }

        var entry = currentEntry()
        val resolvedIdentity = entry?.let { installer.resolveCurrentGenerationV3(it)?.contentIdentity }
        if (resolvedIdentity != WorldPackCompositionAdapter.FIXTURE_CONTENT_IDENTITY && archive.isFile &&
            sha256(archive) == RUN3_FIXTURE_SHA256
        ) {
            val installed = installer.install(archive, RUN3_FIXTURE_DISPLAY_NAME, RUN3_FIXTURE_VERSION)
            if (installed.outcome == ScenePackInstallOutcome.INSTALLED) entry = currentEntry()
            Log.i(
                OX_RUN3_TAG,
                "event=fixture-install outcome=${installed.outcome} packId=${installed.packId} " +
                    "contentIdentity=${installed.contentIdentity} archiveSha256=$RUN3_FIXTURE_SHA256",
            )
        }
        val verifiedIdentity = entry?.let { installer.resolveCurrentGenerationV3(it)?.contentIdentity }
        if (verifiedIdentity != WorldPackCompositionAdapter.FIXTURE_CONTENT_IDENTITY) {
            Log.w(
                OX_RUN3_TAG,
                "event=fixture-unavailable path=files/$RUN3_PROOF_DIRECTORY/$RUN3_FIXTURE_NAME",
            )
            return null
        }
        Log.i(
            OX_RUN3_TAG,
            "event=fixture-ready packId=${entry.id.value} version=${entry.version?.value} " +
                "contentIdentity=$verifiedIdentity archiveSha256=$RUN3_FIXTURE_SHA256",
        )
        return entry
    }

    private fun sha256(file: java.io.File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { input ->
            val buffer = ByteArray(32 * 1024)
            while (true) {
                val read = input.read(buffer)
                if (read < 0) break
                digest.update(buffer, 0, read)
            }
        }
        return digest.digest().joinToString("") { byte -> "%02x".format(byte) }
    }

    override fun onCatalogActivationState(host: ActivityVariantDelegate.Host, state: CatalogActivationState) {
        publishRelay(state)
    }

    override fun catalogScenePresentation(
        host: ActivityVariantDelegate.Host,
        active: ActiveCatalogSelection,
        presentation: CatalogTimelineScenePresentation,
    ): CatalogTimelineScenePresentation = DebugOx05AstronomySidecar.apply(
        active.datasetId,
        active.origin,
        active.location.timeZone,
        presentation,
    )

    private fun publishRelay(state: CatalogActivationState) {
        val activation = if (previewFailureShownInLibrary) state.copy(lastError = null) else state
        DebugCatalogRelay.publish(activation, if (previewFailureShownInLibrary) null else requestError)
    }

    override fun createFixturePlaceSearcher(host: ActivityVariantDelegate.Host): PlaceSearcher =
        DebugLocationSearchFactory.create()

    override fun openCatalogPicker(host: ActivityVariantDelegate.Host): Boolean {
        if (sessionCheckpoint == null) return false
        showPicker(host)
        return true
    }

    override fun onSearchSubmission(host: ActivityVariantDelegate.Host, query: String): Boolean = when (query) {
        "#DEBUG" -> {
            if (sessionCheckpoint != null) {
                host.closeLocationSelector()
                host.setDebugSessionMenuVisible(true)
            } else beginSessionEntry(host)
            true
        }
        "#PICKER" -> if (sessionCheckpoint != null) {
            host.closeLocationSelector()
            showPicker(host)
            true
        } else false
        else -> false
    }

    override fun isDebugSessionActive(host: ActivityVariantDelegate.Host) = sessionCheckpoint != null

    @Composable
    override fun MainScreenOverlay(host: ActivityVariantDelegate.Host, diagnostics: CatalogDiagnosticPresentation) {
        val active = host.activationCoordinator.state.value.active
        val activeDatasetId = active?.datasetId?.value
        val ox05Review = active?.origin == CatalogOrigin.SIMULATED &&
            activeDatasetId == DebugOx05DepthOrderingFixture.DATASET_ID
        val sourceDetail = when {
            ox05Review -> DebugOx05AstronomySidecar.LABEL.removePrefix("DEMO DATA · ")
            active?.origin == CatalogOrigin.SIMULATED -> "SIMULATED source"
            active?.origin == CatalogOrigin.REPLAY -> "REPLAY · captured from SIMULATED"
            else -> null
        }
        val symbolReview = activeDatasetId in setOf(
            DebugCatalogActivity.SG11_SKY_REPLAY_ID,
            DebugCatalogActivity.SG11_RAIN_ICE_REPLAY_ID,
            DebugCatalogActivity.SG11_SNOW_MIXED_REPLAY_ID,
            DebugCatalogActivity.SG11_VISIBILITY_WIND_REPLAY_ID,
            DebugCatalogActivity.SG11_STORM_FALLBACK_REPLAY_ID,
            DebugCatalogActivity.OX01F_UNAVAILABLE_REPLAY_ID,
            DebugCatalogActivity.SG11_ADDITIONAL_EVENTS_REPLAY_ID,
        )
        val showSymbolReview = symbolReview &&
            (activeDatasetId != DebugCatalogActivity.SG11_SKY_REPLAY_ID || showSg11SkySymbolReviewCard)
        if (sourceDetail == null && !overlayVisible && !showSymbolReview) return
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (sourceDetail != null) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xF2F2F6F5),
                    shape = RoundedCornerShape(14.dp),
                    tonalElevation = 3.dp,
                ) {
                    if (ox05Review) {
                        Text(
                            DebugOx05AstronomySidecar.LABEL,
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp)
                                .testTag("ox05AstronomyDemoLabel"),
                            color = Color(0xFF166F7B),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelSmall,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                        )
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Surface(
                                color = Color(0xFFFFF4D8),
                                shape = RoundedCornerShape(50),
                            ) {
                                Text(
                                    "DEMO DATA",
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                    color = Color(0xFF166F7B),
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                )
                            }
                            Text(
                                sourceDetail,
                                modifier = Modifier.weight(1f).padding(start = 10.dp),
                                color = Color(0xFF4C687A),
                                style = MaterialTheme.typography.labelSmall,
                                textAlign = TextAlign.End,
                                maxLines = 2,
                            )
                        }
                    }
                }
            }
            if (showSymbolReview) {
                val symbol = diagnostics.symbolId ?: WeatherSymbolId.CONDITION_UNAVAILABLE
                val selectedFact = host.activationCoordinator.state.value.active?.let { active ->
                    active.recording.catalog.facts.firstOrNull { it.validTime == diagnostics.eventSourceTime }
                }
                val selectedEvent = selectedFact?.let {
                    com.oxygen.weather.timeline.data.catalog.WeatherEventPriority.select(it.events, it.primaryEventIndex)
                }
                Surface(color = Color(0xED102030), shape = RoundedCornerShape(14.dp)) {
                    Row(Modifier.fillMaxWidth().padding(8.dp).testTag("sg11SymbolReview"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        WeatherSymbolIcon(symbol, Modifier.size(52.dp), contentDescription = diagnostics.symbolName ?: "Condition unavailable")
                        Column {
                            Text("${symbol.name} · ${diagnostics.symbolName ?: "Condition unavailable"}", color = Color.White)
                            val assignment = when {
                                selectedEvent == null -> "No supplied weather event"
                                diagnostics.sourceCode != null && selectedEvent.documentedCodeDescription != null ->
                                    "Source code ${diagnostics.sourceCode} · ${selectedEvent.documentedCodeDescription}"
                                diagnostics.sourceCode != null -> "Source code ${diagnostics.sourceCode}"
                                else -> "No approved Open-Meteo assignment"
                            }
                            Text(assignment, color = Color(0xFFB8D7DC), style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
            if (overlayVisible) {
                val anyGroup = selectedGroups.isNotEmpty()
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xE6102030), shape = RoundedCornerShape(14.dp), tonalElevation = 3.dp,
                ) {
                    Column(Modifier.padding(10.dp)) {
                        Text("DIAGNOSTICS · LIVE VIEW", color = Color(0xFF9FE5D7), fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelSmall)
                        if (DiagnosticGroup.CATALOG in selectedGroups) Text(
                            "Catalog diagnostics · ${diagnostics.catalog.joinToString(" · ")}",
                            color = Color.White, style = MaterialTheme.typography.labelSmall,
                        )
                        if (DiagnosticGroup.SELECTION in selectedGroups) {
                            Text("Time diagnostics · ${diagnostics.selection.firstOrNull() ?: "unavailable"}", color = Color.White,
                                style = MaterialTheme.typography.labelSmall)
                            diagnostics.selection.drop(1).forEach {
                                Text(it, color = Color.White, style = MaterialTheme.typography.labelSmall)
                            }
                        }
                        if (DiagnosticGroup.MISSING in selectedGroups) Text(
                            "Missing-field diagnostics · ${diagnostics.missingFields.joinToString()}",
                            color = Color.White, style = MaterialTheme.typography.labelSmall,
                        )
                        if (!anyGroup) Text("No diagnostic groups selected", color = Color.White, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }

    override suspend fun beforeOrdinaryAction(host: ActivityVariantDelegate.Host) {
        cancelPendingEntry()
        restoreAndEndSession(host)
    }

    @Composable
    override fun DebugSessionMenu(host: ActivityVariantDelegate.Host) {
        Dialog(
            onDismissRequest = { host.setDebugSessionMenuVisible(false) },
            properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = true),
        ) {
            Box(Modifier.fillMaxSize()) {
                Box(Modifier.matchParentSize().clickable { host.setDebugSessionMenuVisible(false) })
                MaterialTheme(colorScheme = debugMenuColors()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter)
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 8.dp,
                    ) {
                        Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                Spacer(Modifier.size(width = 48.dp, height = 5.dp)
                                    .background(MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(3.dp)))
                            }
                            Spacer(Modifier.height(16.dp))
                            Text("Debug menu", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(4.dp))
                            Text("SESSION ACTIVE · DEBUG BUILD", style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.height(18.dp))
                            OutlinedButton(
                                onClick = {
                                    host.setDebugSessionMenuVisible(false)
                                    host.closeLocationSelector()
                                    openCatalogPicker(host)
                                },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text("Open catalog picker     #PICKER")
                            }
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Text("Diagnostic overlay", color = Color.White)
                                androidx.compose.foundation.layout.Spacer(Modifier.weight(1f))
                                androidx.compose.material3.Switch(checked = overlayVisible, onCheckedChange = { overlayVisible = it })
                            }
                            if (host.activationCoordinator.state.value.active?.datasetId?.value ==
                                DebugCatalogActivity.SG11_SKY_REPLAY_ID
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Text("SG11 sky symbol review card", color = Color.White)
                                    androidx.compose.foundation.layout.Spacer(Modifier.weight(1f))
                                    androidx.compose.material3.Switch(
                                        checked = showSg11SkySymbolReviewCard,
                                        onCheckedChange = { showSg11SkySymbolReviewCard = it },
                                    )
                                }
                            }
                            Text("Saved display presets", style = MaterialTheme.typography.labelMedium, color = Color(0xFF9FE5D7))
                            savedPresets(host).forEach { (name, groups) ->
                                TextButton(onClick = { selectedGroups = groups; selectedPreset = name }) {
                                    Text(if (selectedPreset == name) "$name · selected" else name, color = Color.White)
                                }
                            }
                            TextButton(onClick = { configurePresets = true }) { Text("Configure and save preset", color = Color.White) }
                            Spacer(Modifier.height(10.dp))
                            Spacer(Modifier.height(12.dp))
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                TextButton(onClick = { host.setDebugSessionMenuVisible(false) }) { Text("Continue") }
                                Spacer(Modifier.weight(1f))
                                Button(onClick = { restoreAndEndSession(host) }) { Text("Exit debug") }
                            }
                        }
                    }
                }
            }
        }
        if (configurePresets) {
            AlertDialog(
                onDismissRequest = { configurePresets = false },
                title = { Text("Diagnostic display groups") },
                text = {
                    androidx.compose.foundation.layout.Column {
                        DiagnosticGroup.entries.forEach { group ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = group in selectedGroups, onCheckedChange = { checked ->
                                    selectedGroups = if (checked) selectedGroups + group else selectedGroups - group
                                })
                                Text(group.label())
                            }
                        }
                        OutlinedTextField(value = presetName, onValueChange = { presetName = it.take(32) }, label = { Text("Preset name") })
                        savedPresets(host).forEach { (name, groups) ->
                            TextButton(onClick = { presetName = name; selectedGroups = groups; selectedPreset = name }) { Text("Update $name") }
                        }
                    }
                },
                confirmButton = { TextButton(
                    enabled = presetName.isNotBlank(),
                    onClick = { savePreset(host, presetName, selectedGroups); selectedPreset = presetName.trim(); configurePresets = false },
                ) { Text("Save") } },
                dismissButton = { TextButton(onClick = { configurePresets = false }) { Text("Cancel") } },
            )
        }
    }

    @Composable
    private fun debugMenuColors() = darkColorScheme(
        primary = Color(0xFF82D8C9),
        onPrimary = Color(0xFF062F32),
        surface = Color(0xFF102B3D),
        onSurface = Color(0xFFF1F6F8),
        onSurfaceVariant = Color(0xFF9AB1BE),
        outline = Color(0xFF355467),
        outlineVariant = Color(0xFF355467),
    )

    private fun hasCatalogRequest(intent: Intent): Boolean =
        intent.action == ACTION_ACTIVATE_CATALOG || intent.action == ACTION_SELECT_CATALOG_INSTANT ||
            intent.action == ACTION_ACTIVATE_OX05_DEPTH_REVIEW || intent.hasExtra(EXTRA_VERSION) ||
            intent.hasExtra(EXTRA_LOCATION_ID) || intent.hasExtra(EXTRA_ORIGIN) ||
            intent.hasExtra(EXTRA_DATASET_ID) || intent.hasExtra(EXTRA_REPLAY_ID) ||
            intent.hasExtra(EXTRA_RUN3_WORLD_PROOF)

    private fun handleRequest(host: ActivityVariantDelegate.Host, request: Intent, participant: Long?) {
        val coldLaunch = participant != null
        val cacheOnlyLive = request.getBooleanExtra(EXTRA_CACHE_ONLY_LIVE, false)
        val hasRun3WorldProofMode = request.hasExtra(EXTRA_RUN3_WORLD_PROOF)
        val requestedRun3WorldProofMode = runCatching {
            request.getStringExtra(EXTRA_RUN3_WORLD_PROOF)
        }.getOrNull()
        val coldExactSelection = coldLaunch && request.action == ACTION_SELECT_CATALOG_INSTANT
        val requestSessionGeneration = sessionGeneration
        val requestBelongsToSession = sessionCheckpoint != null
        val isCurrentSessionRequest = {
            !requestBelongsToSession || (sessionCheckpoint != null && sessionGeneration == requestSessionGeneration)
        }
        requestError = null
        previewFailureShownInLibrary = false
        Log.i("OX19WorldProbe", org.json.JSONObject()
            .put("event", "debugCatalogActivationRequest")
            .put("action", request.action)
            .put("cacheOnlyLive", cacheOnlyLive)
            .put("locationId", request.getStringExtra(EXTRA_LOCATION_ID))
            .put("origin", request.getStringExtra(EXTRA_ORIGIN))
            .put("datasetId", request.getStringExtra(EXTRA_DATASET_ID))
            .put("selectedInstant", request.getStringExtra(EXTRA_SELECTED_INSTANT))
            .put("cacheAsOf", request.getStringExtra(EXTRA_CACHE_AS_OF))
            .put("cachePayloadSha256", request.getStringExtra(EXTRA_CACHE_PAYLOAD_SHA256))
            .put("run3WorldProofMode", requestedRun3WorldProofMode)
            .put("storageWriteAttempts", host.debugStorageWriteAttempts)
            .toString())
        if (hasRun3WorldProofMode) host.setDebugRun3WorldProofMode(null)
        val readCatalogRequest: suspend () -> CatalogIntentValues = {
            CatalogIntentValues(
                request.action,
                request.getIntExtra(EXTRA_VERSION, -1),
                request.getStringExtra(EXTRA_LOCATION_ID),
                request.getStringExtra(EXTRA_ORIGIN),
                request.getStringExtra(EXTRA_DATASET_ID),
                request.getStringExtra(EXTRA_REPLAY_ID),
                request.getBooleanExtra(EXTRA_FORCE_REFRESH, false),
                request.getStringExtra(EXTRA_SELECTED_INSTANT),
                request.getBooleanExtra(EXTRA_SAVED_PREVIEW, false),
                request.getBooleanExtra(EXTRA_CACHE_ONLY_LIVE, false),
                request.getStringExtra(EXTRA_CACHE_AS_OF),
                request.getStringExtra(EXTRA_CACHE_PAYLOAD_SHA256),
                if (hasRun3WorldProofMode) {
                    requestedRun3WorldProofMode
                        ?: throw IllegalArgumentException("RUN.3 proof mode must be a string")
                } else null,
            )
        }
        val requestJob = host.activityScope.launch(start = CoroutineStart.LAZY) {
            runCatalogRequestLifecycle(
                work = work@{
                    if (request.hasExtra(EXTRA_RUN3_WORLD_PROOF)) {
                        require(request.action == ACTION_SELECT_CATALOG_INSTANT && cacheOnlyLive) {
                            "RUN.3 proof mode requires exact-time cache-only LIVE activation"
                        }
                    }
                    if (request.action == ACTION_SELECT_CATALOG_INSTANT) {
                        if (cacheOnlyLive) {
                            return@work processCatalogActivationRequest(
                                coordinator = host.activationCoordinator,
                                participant = participant,
                                readRequest = readCatalogRequest,
                                findLocation = { host.savedLocations.find(it) },
                                stillCurrent = isCurrentSessionRequest,
                                onRun3WorldProofModeApplied = { mode ->
                                    host.setDebugRun3WorldProofMode(mode)
                                },
                            )
                        }
                        require(!coldLaunch) { "Exact-time selection requires an active debug session" }
                        require(sessionCheckpoint != null) { "Exact-time selection requires an active debug session" }
                        require(request.getIntExtra(EXTRA_VERSION, -1) == CONTRACT_VERSION) {
                            "Unsupported debug selection request version"
                        }
                        val dataset = request.getStringExtra(EXTRA_DATASET_ID)
                        require(dataset == DebugCatalogActivity.LIVE_DATASET_ID) {
                            "Solar-time selection is only available for the LIVE forecast catalog"
                        }
                        val instant = Instant.parse(request.getStringExtra(EXTRA_SELECTED_INSTANT)
                            ?: error("Missing selected instant"))
                        currentCoroutineContext().ensureActive()
                        check(isCurrentSessionRequest()) { "Debug session ended before the selection was applied" }
                        val active = host.activationCoordinator.state.value.active
                            ?: error("There is no active catalog to inspect")
                        require(active.origin == CatalogOrigin.LIVE && active.datasetId.value == dataset) {
                            "The LIVE forecast catalog is not active"
                        }
                        val solarEvents = active.recording.catalog.dailySummaries.flatMap { summary ->
                            listOfNotNull(summary.sunriseInstant, summary.sunsetInstant)
                        }
                        require(solarEvents.any { Duration.between(it, instant).abs() <= Duration.ofMinutes(45) }) {
                            "Selected instant is outside the active catalog's solar inspection windows"
                        }
                        host.activationCoordinator.selectInstant(instant, active.viewGeneration)
                        publishRelay(host.activationCoordinator.state.value)
                        return@work false
                    }
                    if (request.action == ACTION_ACTIVATE_OX05_DEPTH_REVIEW) {
                        require(request.getIntExtra(EXTRA_VERSION, -1) == CONTRACT_VERSION) {
                            "Unsupported OX-05 review fixture request version"
                        }
                        require(request.getStringExtra(EXTRA_DATASET_ID) == DebugOx05DepthOrderingFixture.DATASET_ID) {
                            "Unsupported OX-05 review fixture dataset"
                        }
                        val selectedInstant = Instant.parse(request.getStringExtra(EXTRA_SELECTED_INSTANT)
                            ?: error("Missing OX-05 review selection"))
                        require(selectedInstant == DebugOx05DepthOrderingFixture.celestialOverlapInstant) {
                            "The OX-05 fixture route must start at its approved celestial-overlap instant"
                        }
                        check(isCurrentSessionRequest()) { "Debug session ended before the OX-05 fixture was activated" }
                        val activated = activateCatalogForRequest(
                            coordinator = host.activationCoordinator,
                            participant = participant,
                            request = DebugOx05DepthOrderingFixture.activationRequest(),
                            selectedInstant = selectedInstant,
                            stillCurrent = isCurrentSessionRequest,
                        )
                        publishRelay(host.activationCoordinator.state.value)
                        return@work activated
                    }
                    processCatalogActivationRequest(
                        coordinator = host.activationCoordinator,
                        participant = participant,
                        readRequest = readCatalogRequest,
                        findLocation = { host.savedLocations.find(it) },
                        stillCurrent = isCurrentSessionRequest,
                        previewSaved = { activationRequest ->
                            val db = androidx.room.Room.databaseBuilder(host.activity.applicationContext,
                                com.oxygen.weather.timeline.data.catalog.CatalogStorageDatabase::class.java,
                                "oxygen-time-lab-catalog.db")
                                .addMigrations(
                                    com.oxygen.weather.timeline.data.catalog.CatalogStorageDatabase.MIGRATION_1_2,
                                    com.oxygen.weather.timeline.data.catalog.CatalogStorageDatabase.MIGRATION_2_3,
                                ).build()
                            try {
                                val repository = DebugAuthoredCatalogRepository(
                                    com.oxygen.weather.timeline.data.catalog.CatalogDatasetStorage(db.datasets()),
                                    DebugAuthoredCatalogMetadataStore(host.activity.getSharedPreferences(
                                        "debug_authored_catalogs", android.content.Context.MODE_PRIVATE)),
                                )
                                val completion = host.activationCoordinator.requestSavedCatalogPreview(activationRequest,
                                    repository.previewMetadataValidator(activationRequest.location, activationRequest.datasetId))
                                when (val result = completion.await()) {
                                    is DebugActivationResult.Success -> true
                                    is DebugActivationResult.Failure -> error(result.message)
                                    DebugActivationResult.Superseded -> false
                                }
                            } finally { db.close() }
                        },
                    )
                },
                coordinator = host.activationCoordinator,
                participant = participant,
                showPicker = {
                    if (request.getBooleanExtra(EXTRA_SAVED_PREVIEW, false)) {
                        showPicker(host, openAuthoredLibrary = true, previewError = requestError)
                    } else showPicker(host)
                },
                showPickerAfterSuccess = {
                    !request.getBooleanExtra(EXTRA_SAVED_PREVIEW, false) &&
                        request.action != ACTION_ACTIVATE_OX05_DEPTH_REVIEW &&
                        !request.hasExtra(EXTRA_RUN3_WORLD_PROOF)
                },
                stillCurrent = isCurrentSessionRequest,
                fallbackOnFailure = !cacheOnlyLive && !coldExactSelection &&
                    !request.hasExtra(EXTRA_RUN3_WORLD_PROOF),
                reportFailure = { error ->
                    requestError = error.message ?: "Debug activation request was rejected"
                    previewFailureShownInLibrary = request.getBooleanExtra(EXTRA_SAVED_PREVIEW, false)
                    publishRelay(host.activationCoordinator.state.value)
                },
            )
        }
        if (requestBelongsToSession) {
            sessionRequestJobs += requestJob
            requestJob.invokeOnCompletion { sessionRequestJobs.remove(requestJob) }
        }
        requestJob.start()
    }

    private fun installerFor(host: ActivityVariantDelegate.Host): ScenePackInstaller = synchronized(this) {
        scenePackInstaller ?: ScenePackInstaller(host.activity.filesDir).also { scenePackInstaller = it }
    }

    private fun restoreInstalledThemeChoices(host: ActivityVariantDelegate.Host, intent: Intent) {
        val catalog = installerFor(host).restoreCatalog(InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA)
        val fixtureCatalog = applyOx62AvailabilityFixture(host, intent, catalog)
        val catalogForChoices = fixtureCatalog?.entries ?: catalog
        host.publishThemeCatalog(catalogForChoices)
        installedWorldPackProofEntry = restoreWorldPackProofEntry(host)
        val entries = org.json.JSONArray().apply {
            catalog.forEach { entry ->
                put(org.json.JSONObject()
                    .put("id", entry.id.value)
                    .put("version", entry.version?.value ?: org.json.JSONObject.NULL)
                    .put("displayName", entry.displayName)
                    .put("origin", entry.origin.name)
                    .put("validity", entry.validity.name))
            }
        }
        Log.i(
            OX58_TAG,
            org.json.JSONObject()
                .put("event", "catalogRestoredAtMainActivityCreate")
                .put("processId", android.os.Process.myPid())
                .put("bundledFreeRoleRevisionAssigned", catalog.single { it.origin == InstalledThemeOrigin.BUNDLED_FREE }.version != null)
                .put("restoredAppOwnedCount", catalog.count { it.origin == InstalledThemeOrigin.APP_OWNED })
                .put("catalogEntries", entries)
                .toString(),
        )
        fixtureCatalog?.let { fixture ->
            Log.i(OX62_TAG, fixture.toLogJson().toString())
        }
    }

    /**
     * Applies an in-memory catalog-boundary fixture for OX-62 cold-launch acceptance.
     * It never edits the durable install record or the saved selection preference.
     */
    private fun applyOx62AvailabilityFixture(
        host: ActivityVariantDelegate.Host,
        intent: Intent,
        restoredCatalog: List<InstalledThemeCatalogEntry>,
    ): Ox62AvailabilityFixture? {
        val requestedState = intent.getStringExtra(EXTRA_OX62_AVAILABILITY_FIXTURE) ?: return null
        val state = Ox62UnavailableState.entries.firstOrNull { it.wireValue == requestedState }
            ?: error("Unknown OX-62 availability fixture: $requestedState")
        val preferences = host.activity.getSharedPreferences(
            SELECTED_THEME_PREFERENCES,
            android.content.Context.MODE_PRIVATE,
        )
        val savedPackId = preferences.getString(SELECTED_THEME_PACK_ID, null)
            ?: error("OX-62 availability fixture requires a saved installed-theme key")
        check(savedPackId == FirstCityCanopyCandidateLoader.INSTALLED_BASELINE_PACK_ID) {
            "OX-62 availability fixture expects the controlled baseline pack key"
        }
        val savedEntry = restoredCatalog.singleOrNull { entry ->
            entry.id.value == savedPackId &&
                entry.origin == InstalledThemeOrigin.APP_OWNED &&
                entry.validity == InstalledThemeValidity.COMPATIBLE
        } ?: error("OX-62 fixture setup requires the selected compatible pack in the restored catalog")

        val appOwnedRegistrations = restoredCatalog
            .filter { it.origin == InstalledThemeOrigin.APP_OWNED }
            .filterNot { entry -> state == Ox62UnavailableState.MISSING && entry.id.value == savedPackId }
            .map { entry ->
                val isSavedEntry = entry.id.value == savedPackId
                AppOwnedThemeRegistration(
                    packId = entry.id.value,
                    version = requireNotNull(entry.version) {
                        "OX-62 app-owned registrations require an app-managed version"
                    },
                    displayName = entry.displayName,
                    compatibility = when {
                        isSavedEntry && state == Ox62UnavailableState.INCOMPATIBLE ->
                            AppOwnedThemeCompatibility.INCOMPATIBLE
                        entry.validity == InstalledThemeValidity.INCOMPATIBLE ->
                            AppOwnedThemeCompatibility.INCOMPATIBLE
                        else -> AppOwnedThemeCompatibility.COMPATIBLE
                    },
                    availability = if (isSavedEntry && state == Ox62UnavailableState.DISABLED) {
                        AppOwnedThemeAvailability.DISABLED
                    } else AppOwnedThemeAvailability.ENABLED,
                )
            }
        val fixtureEntries = InstalledThemeCatalog.query(
            InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA,
            appOwnedRegistrations,
        )
        return Ox62AvailabilityFixture(
            state = state,
            savedPackId = savedPackId,
            sourceEntry = savedEntry,
            entries = fixtureEntries,
            savedKeyRetained = preferences.getString(SELECTED_THEME_PACK_ID, null) == savedPackId,
        )
    }

    private fun beginSessionEntry(host: ActivityVariantDelegate.Host) {
        cancelPendingEntry()
        val generation = entryGeneration
        entryJob = startPendingDebugEntry(
            scope = host.activityScope,
            coordinator = host.activationCoordinator,
            eligible = { generation == entryGeneration && sessionCheckpoint == null },
        ) { checkpoint ->
            enterDebugSession(host, checkpoint)
            if (generation == entryGeneration) entryJob = null
        }
    }

    internal fun enterDebugSession(host: ActivityVariantDelegate.Host, checkpoint: CatalogActivationCoordinator.Checkpoint) {
        sessionCheckpoint = checkpoint
        sessionGeneration++
        overlayVisible = false
        showSg11SkySymbolReviewCard = true
        selectedGroups = DiagnosticGroup.entries.toSet()
        selectedPreset = null
        host.closeLocationSelector()
        host.setDebugSessionMenuVisible(true)
    }

    private fun cancelPendingEntry() {
        entryGeneration++
        entryJob?.cancel()
        entryJob = null
    }

    private fun restoreAndEndSession(host: ActivityVariantDelegate.Host) {
        sessionGeneration++
        sessionRequestJobs.toList().forEach(Job::cancel)
        sessionRequestJobs.clear()
        overlayVisible = false
        showSg11SkySymbolReviewCard = true
        configurePresets = false
        requestError = null
        previewFailureShownInLibrary = false
        host.setDebugSessionMenuVisible(false)
        val checkpoint = sessionCheckpoint
        sessionCheckpoint = null
        if (checkpoint != null) host.activationCoordinator.restoreCheckpoint(checkpoint)
    }

    private fun preferences(host: ActivityVariantDelegate.Host) =
        host.activity.getSharedPreferences("debug_diagnostic_presets", android.content.Context.MODE_PRIVATE)

    private fun savedPresets(host: ActivityVariantDelegate.Host): List<Pair<String, Set<DiagnosticGroup>>> =
        preferences(host).all.entries.mapNotNull { (key, value) ->
            if (!key.startsWith("preset:") || value !is String) return@mapNotNull null
            val groups = DiagnosticPresetCodec.decode(value)
            key.removePrefix("preset:") to groups
        }.sortedBy { it.first }

    private fun savePreset(host: ActivityVariantDelegate.Host, rawName: String, groups: Set<DiagnosticGroup>) {
        val name = rawName.trim().take(32)
        if (name.isEmpty()) return
        preferences(host).edit().putString("preset:$name", DiagnosticPresetCodec.encode(groups)).apply()
    }

    private fun showPicker(
        host: ActivityVariantDelegate.Host,
        openAuthoredLibrary: Boolean = false,
        previewError: String? = null,
    ) {
        host.activity.startActivity(Intent(host.activity, DebugCatalogActivity::class.java)
            .putExtra(DebugCatalogActivity.EXTRA_DEBUG_SESSION, true)
            .putExtra(DebugCatalogActivity.EXTRA_OPEN_AUTHORED_LIBRARY, openAuthoredLibrary)
            .putExtra(DebugCatalogActivity.EXTRA_AUTHORED_PREVIEW_ERROR, previewError))
    }

    companion object {
        private const val OX57_TAG = "OX57Install"
        private const val OX58_TAG = "OX58CatalogRestore"
        private const val OX62_TAG = "OX62Availability"
        private const val OX_RUN3_TAG = "OXRun3Proof"
        private const val RUN3_PROOF_DIRECTORY = "ox-run2-proof"
        private const val RUN3_INSTALL_DIRECTORY = "installed"
        private const val RUN3_FIXTURE_NAME = "fixture.zip"
        private const val RUN3_FIXTURE_SHA256 =
            "e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075"
        private const val RUN3_FIXTURE_DISPLAY_NAME = "Registered Park Fixture v3"
        private const val RUN3_FIXTURE_VERSION = "run2-device-proof-v1"
        private const val SCENE_PACK_REQUEST_VERSION = 1
        private val OX57_BUNDLED_FREE_METADATA_FIXTURE = BundledFreeThemeMetadata(
            displayName = "Debug bundled-free fixture",
            version = InstalledThemeVersion("ox57-debug-fixture-v1"),
        )
        const val ACTION_INSTALL_SCENE_PACK = "com.oxygen.weather.timeline.DEBUG_INSTALL_SCENE_PACK"
        const val EXTRA_SCENE_PACK_REQUEST_VERSION = "ox57_request_version"
        const val EXTRA_SCENE_PACK_ARCHIVE_PATH = "ox57_archive_path"
        const val EXTRA_SCENE_PACK_DISPLAY_NAME = "ox57_display_name"
        const val EXTRA_SCENE_PACK_APP_VERSION = "ox57_app_version"
        const val EXTRA_SCENE_PACK_INTERRUPT_AFTER_FIRST_RESOURCE = "ox57_interrupt_after_first_resource"
        const val EXTRA_OX62_AVAILABILITY_FIXTURE = "ox62_availability_fixture"
        const val ACTION_ACTIVATE_CATALOG = "com.oxygen.weather.timeline.DEBUG_ACTIVATE_CATALOG"
        const val ACTION_SELECT_CATALOG_INSTANT = "com.oxygen.weather.timeline.DEBUG_SELECT_CATALOG_INSTANT"
        const val ACTION_ACTIVATE_OX05_DEPTH_REVIEW = "com.oxygen.weather.timeline.DEBUG_ACTIVATE_OX05_DEPTH_REVIEW"
        const val CONTRACT_VERSION = 1
        const val EXTRA_VERSION = "debug_catalog_version"
        const val EXTRA_LOCATION_ID = "debug_catalog_location_id"
        const val EXTRA_ORIGIN = "debug_catalog_origin"
        const val EXTRA_DATASET_ID = "debug_catalog_dataset_id"
        const val EXTRA_REPLAY_ID = "debug_catalog_replay_id"
        const val EXTRA_FORCE_REFRESH = "debug_catalog_force_refresh"
        const val EXTRA_SELECTED_INSTANT = "debug_catalog_selected_instant"
        const val EXTRA_SAVED_PREVIEW = "debug_catalog_saved_preview"
        const val EXTRA_CACHE_ONLY_LIVE = "debug_catalog_cache_only_live"
        const val EXTRA_CACHE_AS_OF = "debug_catalog_cache_as_of"
        const val EXTRA_CACHE_PAYLOAD_SHA256 = "debug_catalog_cache_payload_sha256"
        const val EXTRA_RUN3_WORLD_PROOF = "debug_catalog_run3_world_proof"
        const val RUN3_WORLD_PROOF_INTERNAL_REFERENCE = "internal_reference"
        const val RUN3_WORLD_PROOF_INSTALLED_CANDIDATE = "installed_candidate"
    }
}

private enum class Ox62UnavailableState(val wireValue: String) {
    MISSING("missing"),
    DISABLED("disabled"),
    INCOMPATIBLE("incompatible"),
}

private data class Ox62AvailabilityFixture(
    val state: Ox62UnavailableState,
    val savedPackId: String,
    val sourceEntry: InstalledThemeCatalogEntry,
    val entries: List<InstalledThemeCatalogEntry>,
    val savedKeyRetained: Boolean,
) {
    fun toLogJson() = org.json.JSONObject()
        .put("event", "controlledColdLaunchAvailabilityFixture")
        .put("fixture", state.wireValue)
        .put("savedPackId", savedPackId)
        .put("sourceCatalogValidity", sourceEntry.validity.name)
        .put("catalogContainsSavedEntry", entries.any { it.id.value == savedPackId })
        .put("catalogStatus", entries.singleOrNull { it.id.value == savedPackId }?.validity?.name ?: "MISSING")
        .put("savedKeyRetained", savedKeyRetained)
        .put("durableInstallStateChanged", false)
        .put("catalogEntries", org.json.JSONArray().apply {
            entries.forEach { entry ->
                put(org.json.JSONObject()
                    .put("id", entry.id.value)
                    .put("version", entry.version?.value ?: org.json.JSONObject.NULL)
                    .put("displayName", entry.displayName)
                    .put("origin", entry.origin.name)
                    .put("validity", entry.validity.name))
            }
        })
}

private data class OX57WeatherSnapshot(
    val selectedLocation: CatalogLocation?,
    val selectedLocationName: String?,
    val origin: CatalogOrigin?,
    val datasetId: DatasetId?,
    val recording: CatalogRecording?,
    val selectedInstant: Instant?,
) {
    fun toLogJson(): org.json.JSONObject {
        val catalog = recording?.catalog
        val factsDigest = catalog?.facts?.toString()?.toByteArray(Charsets.UTF_8)?.let { bytes ->
            MessageDigest.getInstance("SHA-256").digest(bytes)
                .joinToString("") { "%02x".format(it.toInt() and 0xff) }
        }
        return org.json.JSONObject()
            .put("selectedLocationId", selectedLocation?.id?.value)
            .put("selectedLocationName", selectedLocationName)
            .put("origin", origin?.name)
            .put("datasetId", datasetId?.value)
            .put("selectedInstant", selectedInstant?.toString())
            .put("catalogAsOf", catalog?.asOf?.toString())
            .put("weatherFactCount", catalog?.facts?.size)
            .put("weatherFactsSha256", factsDigest)
    }

    companion object {
        fun capture(state: CatalogActivationState): OX57WeatherSnapshot {
            val active = state.active
            return OX57WeatherSnapshot(
                selectedLocation = state.selectedLocation,
                selectedLocationName = state.selectedLocationName,
                origin = active?.origin,
                datasetId = active?.datasetId,
                recording = active?.recording,
                selectedInstant = active?.selectedInstant,
            )
        }
    }
}

internal fun startPendingDebugEntry(
    scope: kotlinx.coroutines.CoroutineScope,
    coordinator: CatalogActivationCoordinator,
    eligible: () -> Boolean,
    onEntered: (CatalogActivationCoordinator.Checkpoint) -> Unit,
): Job = scope.launch {
    try {
        val checkpoint = coordinator.captureSettledCheckpoint()
        if (eligible()) onEntered(checkpoint)
    } catch (cancelled: CancellationException) {
        throw cancelled
    }
}

/** Runs the actual delegate handshake with cancellation kept distinct from failure. */
internal suspend fun runCatalogRequestLifecycle(
    work: suspend () -> Boolean,
    coordinator: CatalogActivationCoordinator,
    participant: Long?,
    showPicker: () -> Unit,
    reportFailure: (Exception) -> Unit,
    stillCurrent: () -> Boolean = { true },
    showPickerAfterSuccess: () -> Boolean = { true },
    fallbackOnFailure: Boolean = true,
) {
    try {
        if (work() && stillCurrent() && (participant == null || coordinator.finishAlternateStartup(participant)) &&
            showPickerAfterSuccess()) showPicker()
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (error: Exception) {
        if (!stillCurrent()) return
        val startupCompleted = participant == null || if (fallbackOnFailure) {
            coordinator.fallbackStartup(participant)
        } else {
            coordinator.finishAlternateStartup(participant)
        }
        if (startupCompleted) {
            reportFailure(error)
            showPicker()
        }
    }
}

/** The delegate's request completion and fixture-selection handshake. */
internal suspend fun activateCatalogForRequest(
    coordinator: CatalogActivationCoordinator,
    participant: Long?,
    request: CatalogActivationRequest,
    selectedInstant: Instant?,
    applySelection: suspend (Instant, Long) -> Unit = { instant, generation -> coordinator.selectInstant(instant, generation) },
    stillCurrent: () -> Boolean = { true },
    locationName: String? = null,
    locationDisplayLabel: String? = null,
    cacheOnlyLive: Boolean = false,
    cacheOnlyLiveIdentity: CacheOnlyLiveCatalogIdentity? = null,
    onActivatedSelection: (com.oxygen.weather.timeline.data.catalog.ActiveCatalogSelection) -> Unit = {},
    validateSelectedInstant: ((com.oxygen.weather.timeline.data.catalog.ActiveCatalogSelection, Instant) -> Unit)? = null,
): Boolean {
    currentCoroutineContext().ensureActive()
    if (!stillCurrent()) return false
    require(cacheOnlyLive == (cacheOnlyLiveIdentity != null)) {
        "Cache-only LIVE activation requires exactly one pinned cache identity"
    }
    val completion = when {
        cacheOnlyLive && participant != null -> coordinator.requestAlternateStartupCacheOnlyLiveCatalog(
            participant, request, requireNotNull(cacheOnlyLiveIdentity), locationName, locationDisplayLabel,
        ) ?: return false
        cacheOnlyLive -> coordinator.requestCacheOnlyLiveCatalog(
            request, requireNotNull(cacheOnlyLiveIdentity), locationName, locationDisplayLabel,
        )
        participant != null -> coordinator.requestAlternateStartupCatalog(
            participant, request, locationName, locationDisplayLabel,
        ) ?: return false
        else -> coordinator.requestDebugCatalog(request, locationName, locationDisplayLabel)
    }
    when (val result = completion.await()) {
        is DebugActivationResult.Success -> {
            if (selectedInstant != null) {
                currentCoroutineContext().ensureActive()
                if (stillCurrent()) {
                    validateSelectedInstant?.invoke(result.selection, selectedInstant)
                    applySelection(selectedInstant, result.selection.viewGeneration)
                    onActivatedSelection(result.selection)
                }
            } else if (stillCurrent()) onActivatedSelection(result.selection)
        }
        is DebugActivationResult.Failure -> error(result.message)
        DebugActivationResult.Superseded -> Unit
    }
    return true
}

/** Registers the startup participant before the host schedules request handling. */
internal fun startCatalogColdLaunch(coordinator: CatalogActivationCoordinator, launch: (Long) -> Unit) {
    val participant = coordinator.beginAlternateStartup()
    launch(participant)
}

internal data class CatalogIntentValues(
    val action: String?,
    val version: Int,
    val locationId: String?,
    val origin: String?,
    val datasetId: String?,
    val replayId: String?,
    val forceRefresh: Boolean,
    val selectedInstant: String?,
    val savedPreview: Boolean = false,
    val cacheOnlyLive: Boolean = false,
    val cacheAsOf: String? = null,
    val cachePayloadSha256: String? = null,
    val run3WorldProofMode: String? = null,
)

/** Shared startup request path; Android Intent access stays at the calling boundary. */
internal suspend fun processCatalogActivationRequest(
    coordinator: CatalogActivationCoordinator,
    participant: Long?,
    readRequest: suspend () -> CatalogIntentValues,
    findLocation: suspend (LocationId) -> SavedLocationResult,
    applySelection: suspend (Instant, Long) -> Unit = { instant, generation -> coordinator.selectInstant(instant, generation) },
    stillCurrent: () -> Boolean = { true },
    previewSaved: suspend (CatalogActivationRequest) -> Boolean = { request ->
        val result = coordinator.requestDebugCatalog(request).await()
        when (result) {
            is DebugActivationResult.Success -> true
            is DebugActivationResult.Failure -> error(result.message)
            DebugActivationResult.Superseded -> false
        }
    },
    onRun3WorldProofModeApplied: (String) -> Unit = {},
): Boolean {
    val values = readRequest()
    currentCoroutineContext().ensureActive()
    check(stillCurrent()) { "Debug session ended while decoding the catalog request" }
    val exactTimeAction = values.action == CatalogPickerDelegate.ACTION_SELECT_CATALOG_INSTANT
    require(values.action == CatalogPickerDelegate.ACTION_ACTIVATE_CATALOG ||
        exactTimeAction && values.cacheOnlyLive) { "Unknown debug activation action" }
    require(values.version == CatalogPickerDelegate.CONTRACT_VERSION) { "Unsupported debug activation request version" }
    val locationId = LocationId(values.locationId?.takeIf(String::isNotBlank) ?: error("Missing saved location ID"))
    val origin = values.origin?.takeIf(String::isNotBlank)?.let(CatalogOrigin::valueOf)
        ?: if (exactTimeAction && values.cacheOnlyLive) CatalogOrigin.LIVE
        else error("Missing catalog origin")
    val datasetId = DatasetId(values.datasetId?.takeIf(String::isNotBlank) ?: error("Missing dataset ID"))
    val replayId = values.replayId?.takeIf(String::isNotBlank)?.let(::DatasetId)
    require((origin == CatalogOrigin.REPLAY) == (replayId != null)) {
        "REPLAY requests require a recording ID; other origins must not carry one"
    }
    require(replayId == null || replayId == datasetId) { "Replay recording ID must match the dataset ID" }
    if (values.cacheOnlyLive) {
        require(origin == CatalogOrigin.LIVE && !values.forceRefresh && replayId == null && !values.savedPreview) {
            "Cache-only debug activation requires LIVE origin, no replay ID, no saved preview, and force refresh disabled"
        }
    } else {
        require(values.cacheAsOf == null && values.cachePayloadSha256 == null) {
            "Pinned cache identity is only valid for cache-only LIVE activation"
        }
    }
    val cacheOnlyIdentity = if (values.cacheOnlyLive) {
        val cacheAsOfText = values.cacheAsOf?.takeIf(String::isNotBlank)
            ?: throw IllegalArgumentException("Cache-only LIVE activation is missing its pinned asOf")
        val cacheAsOf = try {
            Instant.parse(cacheAsOfText)
        } catch (_: Exception) {
            throw IllegalArgumentException("Cache-only LIVE activation has a malformed pinned asOf")
        }
        require(cacheAsOf.toString() == cacheAsOfText) {
            "Cache-only LIVE activation pinned asOf must use canonical ISO-8601 form"
        }
        val payloadSha256 = values.cachePayloadSha256?.takeIf(String::isNotBlank)
            ?: throw IllegalArgumentException("Cache-only LIVE activation is missing its payload SHA-256")
        CacheOnlyLiveCatalogIdentity(cacheAsOf, payloadSha256)
    } else {
        require(values.forceRefresh == (origin == CatalogOrigin.LIVE)) { "Only LIVE requests may force a refresh" }
        null
    }
    val saved = findLocation(locationId)
    currentCoroutineContext().ensureActive()
    check(stillCurrent()) { "Debug session ended while looking up the saved location" }
    require(saved is SavedLocationResult.Selected && saved.location != null) { "Saved location is missing or malformed" }
    val selectedInstant = values.selectedInstant?.let(Instant::parse)
    if (values.cacheOnlyLive) {
        require(if (exactTimeAction) selectedInstant != null else selectedInstant == null) {
            "Cache-only LIVE activation requires a selected instant only for exact-time selection"
        }
    }
    val run3WorldProofMode = validateCatalogRun3WorldProofMode(
        values, origin, datasetId, replayId, selectedInstant,
    )
    val zone = saved.location.location.timeZone
    val simulatedWindowEndProbe = origin == CatalogOrigin.SIMULATED &&
        datasetId.value == DebugCatalogActivity.SIMULATED_DATASET_ID &&
        selectedInstant?.let { requested ->
            val earliestProbe = Instant.now().atZone(zone).toLocalDate().plusDays(15)
                .atStartOfDay(zone).toInstant()
            !requested.isBefore(earliestProbe)
        } == true
    val replayTimeInspection = origin == CatalogOrigin.REPLAY && datasetId.value in setOf(
            DebugCatalogActivity.SG4_GAP_REPLAY_ID, DebugCatalogActivity.SG11_SKY_REPLAY_ID,
            DebugCatalogActivity.SG11_RAIN_ICE_REPLAY_ID, DebugCatalogActivity.SG11_SNOW_MIXED_REPLAY_ID,
            DebugCatalogActivity.SG11_VISIBILITY_WIND_REPLAY_ID, DebugCatalogActivity.SG11_STORM_FALLBACK_REPLAY_ID,
            DebugCatalogActivity.OX01F_UNAVAILABLE_REPLAY_ID,
            DebugCatalogActivity.SG11_ADDITIONAL_EVENTS_REPLAY_ID,
        )
    require(values.cacheOnlyLive || selectedInstant == null || simulatedWindowEndProbe || replayTimeInspection) {
        "Exact-time selection is only available for approved debug replay and SIMULATED window-boundary scenarios"
    }
    val activationRequest = CatalogActivationRequest(saved.location.location, origin, datasetId, replayId, values.forceRefresh)
    if (values.savedPreview) {
        require(origin == CatalogOrigin.SIMULATED || origin == CatalogOrigin.REPLAY) { "Only synthetic records can be previewed" }
        require(selectedInstant == null) { "Saved preview cannot include a selected-time override" }
        return previewSaved(activationRequest)
    }
    return activateCatalogForRequest(
        coordinator = coordinator,
        participant = participant,
        request = activationRequest,
        selectedInstant = selectedInstant,
        applySelection = applySelection,
        stillCurrent = stillCurrent,
        locationName = saved.location.candidate.name,
        locationDisplayLabel = saved.location.candidate.sceneDisplayLabel,
        cacheOnlyLive = values.cacheOnlyLive,
        cacheOnlyLiveIdentity = cacheOnlyIdentity,
        onActivatedSelection = { if (run3WorldProofMode != null) onRun3WorldProofModeApplied(run3WorldProofMode) },
        validateSelectedInstant = if (values.cacheOnlyLive && selectedInstant != null) { active, instant ->
            val solarEvents = active.recording.catalog.dailySummaries.flatMap { summary ->
                listOfNotNull(summary.sunriseInstant, summary.sunsetInstant)
            }
            require(active.origin == CatalogOrigin.LIVE && active.datasetId == datasetId &&
                solarEvents.any { Duration.between(it, instant).abs() <= Duration.ofMinutes(45) }) {
                "Selected instant is outside the saved LIVE catalog's solar inspection windows"
            }
        } else null,
    )
}

internal fun validateCatalogRun3WorldProofMode(
    values: CatalogIntentValues,
    origin: CatalogOrigin,
    datasetId: DatasetId,
    replayId: DatasetId?,
    selectedInstant: Instant?,
): String? {
    val mode = values.run3WorldProofMode ?: return null
    require(mode == CatalogPickerDelegate.RUN3_WORLD_PROOF_INTERNAL_REFERENCE ||
        mode == CatalogPickerDelegate.RUN3_WORLD_PROOF_INSTALLED_CANDIDATE) {
        "Unknown RUN.3 proof mode"
    }
    require(values.action == CatalogPickerDelegate.ACTION_SELECT_CATALOG_INSTANT &&
        values.origin == CatalogOrigin.LIVE.name && origin == CatalogOrigin.LIVE &&
        datasetId.value == DebugCatalogActivity.LIVE_DATASET_ID && replayId == null &&
        !values.forceRefresh && values.cacheOnlyLive && !values.savedPreview &&
        selectedInstant != null && !values.cacheAsOf.isNullOrBlank() &&
        !values.cachePayloadSha256.isNullOrBlank()) {
        "RUN.3 proof mode requires pinned exact-time cache-only LIVE activation"
    }
    return mode
}
