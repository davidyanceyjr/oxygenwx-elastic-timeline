package com.oxygen.weather.timeline.ui

import android.animation.ValueAnimator
import android.graphics.Paint
import android.graphics.Rect
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oxygen.weather.timeline.presentation.CatalogTimelineView
import com.oxygen.weather.timeline.presentation.CatalogTimelineScenePresentation
import com.oxygen.weather.timeline.presentation.SelectedTemperatureBinding
import com.oxygen.weather.timeline.presentation.CompassDirection
import com.oxygen.weather.timeline.presentation.InstantTimeAxis
import com.oxygen.weather.timeline.presentation.CatalogHourlyEntryNotice
import com.oxygen.weather.timeline.presentation.CatalogHourlyEntrySelection
import com.oxygen.weather.timeline.presentation.FixedLocalDayAxis
import com.oxygen.weather.timeline.presentation.TimelineModeTransition
import com.oxygen.weather.timeline.presentation.resolveCatalogHourlyEntry
import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolId
import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolIcon
import com.oxygen.weather.timeline.presentation.symbol.drawWeatherSymbol
import com.oxygen.weather.timeline.presentation.scene.FirstCityComposition
import com.oxygen.weather.timeline.presentation.scene.FirstCityTheme
import com.oxygen.weather.timeline.presentation.scene.LivingUrbanParkTheme
import com.oxygen.weather.timeline.presentation.scene.MinimalOpenLandscapeTheme
import com.oxygen.weather.timeline.presentation.scene.SceneReading
import com.oxygen.weather.timeline.presentation.scene.UrbanParkComposition
import com.oxygen.weather.timeline.presentation.scene.UrbanParkFixturePlacements
import com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSign
import com.oxygen.weather.timeline.presentation.scene.UrbanParkWallReader
import com.oxygen.weather.timeline.presentation.scene.SceneWeatherDecision
import com.oxygen.weather.timeline.presentation.scene.SelectedTimeSkyPalette
import com.oxygen.weather.timeline.LocalAppClock
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalog
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeOrigin
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeValidity
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGeneration
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationMultiPlane
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationV3
import com.oxygen.weather.timeline.data.scenepack.APPROVED_RELEASE_FIXTURES
import com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleaseGateway
import com.oxygen.weather.timeline.BuildConfig
import com.oxygen.weather.timeline.R
import androidx.compose.ui.graphics.ImageBitmap
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.withContext
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import java.time.Instant
import kotlinx.coroutines.Job
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

@Composable
fun CatalogTimeLabScreen(
    view: CatalogTimelineView,
    onSelectInstant: (Instant, Long) -> Unit,
    onReturnToNow: () -> Unit,
    onBrowseCatalogs: (() -> Unit)? = null,
    onChooseLocation: (() -> Unit)? = null,
    onRefresh: (() -> Unit)? = null,
    hourlyMode: Boolean? = null,
    onHourlyModeChange: ((Boolean) -> Unit)? = null,
) = CatalogTimeLabScreenContent(
    view, null, null, onSelectInstant, onReturnToNow, onBrowseCatalogs, onChooseLocation, onRefresh, null,
    hourlyMode = hourlyMode,
    onHourlyModeChange = onHourlyModeChange,
)

@Composable
internal fun CatalogTimeLabScreen(
    presentation: CatalogTimelineScenePresentation,
    onSelectInstant: (Instant, Long) -> Unit,
    onReturnToNow: () -> Unit,
    onBrowseCatalogs: (() -> Unit)? = null,
    onChooseLocation: (() -> Unit)? = null,
    onRefresh: (() -> Unit)? = null,
    onSearchForLocation: (() -> Unit)? = null,
    omitOptionalCityLayers: Boolean = false,
    diagnosticOverlay: (@Composable () -> Unit)? = null,
    onWorldObservation: ((String) -> Unit)? = null,
    worldControlBelowDebugBanner: Boolean = false,
    themeCatalogEntries: List<InstalledThemeCatalogEntry> = emptyList(),
    resolveInstalledScenePack: ((InstalledThemeCatalogEntry) -> ScenePackCurrentGeneration?)? = null,
    worldPackCandidateEntry: InstalledThemeCatalogEntry? = null,
    resolveWorldPackCandidate: ((InstalledThemeCatalogEntry) -> ScenePackCurrentGenerationV3?)? = null,
    resolveWorldPackCandidateMultiPlane: ((InstalledThemeCatalogEntry) -> ScenePackCurrentGenerationMultiPlane?)? = null,
    selectedInstalledThemeId: String? = null,
    onInstalledThemeSelectionChanged: ((String?) -> Unit)? = null,
    debugRun3WorldProofMode: String? = null,
    hourlyMode: Boolean? = null,
    onHourlyModeChange: ((Boolean) -> Unit)? = null,
    releaseCatalogReady: Boolean = false,
    releaseImportInProgress: Boolean = false,
    releaseImportStatus: String? = null,
    onRequestApprovedWorldImport: (() -> Unit)? = null,
    onReleaseObservation: ((ReleaseWorldObservation) -> Unit)? = null,
    approvedWorldReleaseGateway: ApprovedWorldReleaseGateway? = null,
) = CatalogTimeLabScreenContent(
    presentation.timeline,
    presentation.reading,
    presentation.composition.takeIf { !it.hasWeatherState || presentation.timeline.scene != null },
    onSelectInstant, onReturnToNow, onBrowseCatalogs, onChooseLocation, onRefresh, onSearchForLocation,
    omitOptionalCityLayers,
    diagnosticOverlay,
    onWorldObservation,
    worldControlBelowDebugBanner,
    themeCatalogEntries,
    resolveInstalledScenePack,
    worldPackCandidateEntry,
    resolveWorldPackCandidate,
    resolveWorldPackCandidateMultiPlane,
    selectedInstalledThemeId,
    onInstalledThemeSelectionChanged,
    hourlyMode,
    onHourlyModeChange,
    debugRun3WorldProofMode,
    releaseCatalogReady,
    releaseImportInProgress,
    releaseImportStatus,
    onRequestApprovedWorldImport,
    onReleaseObservation,
    approvedWorldReleaseGateway,
)

@Composable
private fun CatalogTimeLabScreenContent(
    view: CatalogTimelineView,
    sceneReading: SceneReading?,
    composition: FirstCityComposition?,
    onSelectInstant: (Instant, Long) -> Unit,
    onReturnToNow: () -> Unit,
    onBrowseCatalogs: (() -> Unit)?,
    onChooseLocation: (() -> Unit)?,
    onRefresh: (() -> Unit)?,
    onSearchForLocation: (() -> Unit)?,
    omitOptionalCityLayers: Boolean = false,
    diagnosticOverlay: (@Composable () -> Unit)? = null,
    onWorldObservation: ((String) -> Unit)? = null,
    worldControlBelowDebugBanner: Boolean = false,
    themeCatalogEntries: List<InstalledThemeCatalogEntry> = emptyList(),
    resolveInstalledScenePack: ((InstalledThemeCatalogEntry) -> ScenePackCurrentGeneration?)? = null,
    worldPackCandidateEntry: InstalledThemeCatalogEntry? = null,
    resolveWorldPackCandidate: ((InstalledThemeCatalogEntry) -> ScenePackCurrentGenerationV3?)? = null,
    resolveWorldPackCandidateMultiPlane: ((InstalledThemeCatalogEntry) -> ScenePackCurrentGenerationMultiPlane?)? = null,
    selectedInstalledThemeId: String? = null,
    onInstalledThemeSelectionChanged: ((String?) -> Unit)? = null,
    hourlyMode: Boolean? = null,
    onHourlyModeChange: ((Boolean) -> Unit)? = null,
    debugRun3WorldProofMode: String? = null,
    releaseCatalogReady: Boolean = false,
    releaseImportInProgress: Boolean = false,
    releaseImportStatus: String? = null,
    onRequestApprovedWorldImport: (() -> Unit)? = null,
    onReleaseObservation: ((ReleaseWorldObservation) -> Unit)? = null,
    approvedWorldReleaseGateway: ApprovedWorldReleaseGateway? = null,
) {
    var localPrecision by remember { mutableStateOf(false) }
    val precision = hourlyMode ?: localPrecision
    fun setPrecision(value: Boolean) {
        if (onHourlyModeChange != null) onHourlyModeChange(value) else localPrecision = value
    }
    var hourlyEntryNotice by remember(view.generation) { mutableStateOf<Pair<Instant, String>?>(null) }
    var alternateParkSkyActive by remember { mutableStateOf(false) }
    var browserOpen by remember { mutableStateOf(false) }
    var settingsOpen by remember { mutableStateOf(false) }
    BackHandler(enabled = settingsOpen) { settingsOpen = false }
    val worldChoice = remember { CatalogWorldChoice<FirstCityCanopyCandidate>() }
    val committedWorld = worldChoice.committed
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val currentWorldObserver = rememberUpdatedState(onWorldObservation)
    val releaseObserver = rememberUpdatedState(onReleaseObservation)
    val releaseRequests = remember { ReleaseWorldSelectionRequests() }
    val releaseHostLease = remember {
        if (BuildConfig.DEBUG) null else ReleaseWorldSelectionProcess.hostRegistry.registerHost()
    }
    val worldPackHost = remember(releaseHostLease) {
        WorldPackHostOwnership<WorldPackRegisteredComposition>(
            observe = { event ->
            if (BuildConfig.DEBUG) {
                currentWorldObserver.value?.invoke("run3-owner:$event")
            } else {
                val request = releaseRequests.latest.value
                val installed = request?.action as? ReleaseWorldSelectionAction.Installed
                val ownerMatch = Regex("(?:^|:)([0-9]+):([^:]+):(sha256:[0-9a-f]{64})(?:$|:)")
                    .find(event)
                val eventPackId = ownerMatch?.groupValues?.getOrNull(2)
                val eventIdentity = ownerMatch?.groupValues?.getOrNull(3)
                releaseObserver.value?.invoke(
                    ReleaseWorldObservation(
                        event = "owner:$event",
                        requestId = request?.requestId,
                        requestedPackId = installed?.entry?.id?.value ?: eventPackId,
                        pendingPackId = installed?.entry?.id?.value,
                        packId = eventPackId,
                        contentIdentity = eventIdentity,
                        committedPackId = worldChoice.committed.installedTheme?.id?.value,
                    ),
                )
            }
            },
            onRetainedCandidateCountChanged = { count -> releaseHostLease?.setRetainedDrawOwnerCount(count) },
        )
    }
    var worldPackLoadJob by remember { mutableStateOf<Job?>(null) }
    val latestWorldPackLoadJob = rememberUpdatedState(worldPackLoadJob)
    DisposableEffect(worldPackHost) {
        onDispose {
            latestWorldPackLoadJob.value?.cancel()
            worldPackHost.hostLeaving()
            if (!BuildConfig.DEBUG) {
                releaseRequests.invalidate()
                releaseHostLease?.markLeaving()
            }
        }
    }
    val needsWorld3Reference = worldChoice.selected == CatalogWorld.WORLD3_COMPOSITION_PROOF ||
        worldChoice.selected == CatalogWorld.RUN3_INTERNAL_REFERENCE
    val world3FixtureDeclaration = if (
        BuildConfig.DEBUG && needsWorld3Reference
    ) rememberCatalogWorld3FixtureDeclaration() else null
    val resolvedWorld = if (
        needsWorld3Reference && world3FixtureDeclaration == null
    ) CatalogWorld.FIRST_CITY else worldChoice.selected
    val run3InternalReference = if (worldChoice.selected == CatalogWorld.RUN3_INTERNAL_REFERENCE) {
        world3FixtureDeclaration?.let(WorldPackCompositionAdapter::internalReference)
    } else null
    val visibleWorldPack = worldPackHost.visible
    val selectedCanopyImage = when (committedWorld.world) {
        CatalogWorld.BASELINE_PROOF -> ImageBitmap.imageResource(R.drawable.sg2_city_canopy)
        CatalogWorld.OLIVE_PACK, CatalogWorld.INSTALLED_PACK -> committedWorld.candidate?.image
        else -> null
    }
    val selectableInstalledThemes = if (BuildConfig.DEBUG) {
        themeCatalogEntries.filter { entry ->
            entry.id.value == FirstCityCanopyCandidateLoader.INSTALLED_BASELINE_PACK_ID &&
                entry.origin == InstalledThemeOrigin.APP_OWNED &&
                entry.validity == InstalledThemeValidity.COMPATIBLE
        }
    } else {
        themeCatalogEntries.filter { entry ->
            APPROVED_RELEASE_FIXTURES.any { fixture -> entry.id.value == fixture.packId &&
                entry.displayName == fixture.displayName && entry.version?.value == fixture.version } &&
                entry.origin == InstalledThemeOrigin.APP_OWNED &&
                entry.validity == InstalledThemeValidity.COMPATIBLE
        }
    }
    var restoredInstalledThemeId by remember { mutableStateOf<String?>(null) }
    val onInstalledThemeCommitted: (InstalledThemeCatalogEntry) -> Unit = { entry ->
        restoredInstalledThemeId = entry.id.value
        onInstalledThemeSelectionChanged?.invoke(entry.id.value)
    }
    fun leaveWorldPackWorld(reason: String) {
        worldPackLoadJob?.cancel()
        worldPackLoadJob = null
        worldPackHost.retireVisible(reason)
    }
    fun loadWorldPackCandidate(injectClosedOwner: Boolean) {
        val entry = worldPackCandidateEntry
        val resolverV3 = resolveWorldPackCandidate
        val resolverMultiPlane = resolveWorldPackCandidateMultiPlane
        if (!BuildConfig.DEBUG || entry == null || (resolverV3 == null && resolverMultiPlane == null)) {
            onWorldObservation?.invoke("run3-candidate-source-unavailable")
            settingsOpen = false
            return
        }
        worldPackLoadJob?.cancel()
        val requestId = worldPackHost.beginRequest() ?: return
        settingsOpen = false
        lateinit var requestJob: Job
        requestJob = scope.launch {
            try {
                val loaded = if (resolverMultiPlane != null) {
                    WorldPackCandidateLoader.loadMultiPlane(entry, resolverMultiPlane)
                } else {
                    WorldPackCandidateLoader.load(entry, requireNotNull(resolverV3))
                }
                when (loaded) {
                    is WorldPackLoadResult.Failure -> {
                        worldPackHost.reject(requestId, null, loaded.reason.name)
                    }
                    is WorldPackLoadResult.Success -> {
                        val candidate = loaded.candidate
                        if (!worldPackHost.isCurrentRequest(requestId)) {
                            worldPackHost.reject(requestId, candidate, "superseded-before-adapter")
                            return@launch
                        }
                        if (injectClosedOwner) {
                            candidate.close()
                            onWorldObservation?.invoke(
                                "run3-injected-owner-close-before-adapter:${candidate.contentIdentity}",
                            )
                        }
                        when (val registered = WorldPackCompositionAdapter.register(candidate)) {
                            is WorldPackCompositionRegistration.Rejected -> {
                                worldPackHost.reject(requestId, candidate, registered.reason.name)
                            }
                            is WorldPackCompositionRegistration.Accepted -> {
                                val published = worldPackHost.publish(
                                    requestId = requestId,
                                    candidate = candidate,
                                    composition = registered.composition,
                                    packId = entry.id.value,
                                    contentIdentity = candidate.contentIdentity,
                                )
                                if (published) {
                                    worldChoice.choose(CatalogWorld.RUN3_INSTALLED_CANDIDATE)
                                    onWorldObservation?.invoke(
                                        "run3-candidate-selected:${entry.id.value}:${candidate.contentVersion}:" +
                                            candidate.contentIdentity,
                                    )
                                }
                            }
                        }
                    }
                }
            } catch (cancelled: CancellationException) {
                if (worldPackHost.isCurrentRequest(requestId)) {
                    onWorldObservation?.invoke("run3-candidate-cancelled:$requestId")
                }
            } catch (failure: Exception) {
                worldPackHost.reject(requestId, null, "loader-exception:${failure::class.java.simpleName}")
            } finally {
                if (worldPackLoadJob === requestJob) worldPackLoadJob = null
            }
        }
        worldPackLoadJob = requestJob
    }
    fun submitReleaseSelection(action: ReleaseWorldSelectionAction) {
        val request = releaseRequests.submit(action)
        val installed = action as? ReleaseWorldSelectionAction.Installed
        val packId = installed?.entry?.id?.value
        val committedPackId = worldChoice.committed.installedTheme?.id?.value
        releaseObserver.value?.invoke(
            ReleaseWorldObservation(
                event = "selection-request:${action.source.name.lowercase(Locale.ROOT)}",
                requestId = request.requestId,
                requestedPackId = packId,
                pendingPackId = packId,
                packId = packId,
                committedPackId = committedPackId,
            ),
        )
        releaseObserver.value?.invoke(
            ReleaseWorldObservation(
                event = "theme-action-before",
                requestId = request.requestId,
                requestedPackId = packId,
                pendingPackId = packId,
                packId = packId,
                committedPackId = committedPackId,
            ),
        )
    }

    suspend fun processReleaseSelection(request: ReleaseWorldSelectionRequest) {
        val hostLease = releaseHostLease ?: return
        val work = hostLease.beginWork()
        try {
            ReleaseWorldSelectionProcess.selectionGate.withExclusiveRequest {
                hostLease.let { ReleaseWorldSelectionProcess.hostRegistry.awaitOtherHosts(it) }
                if (!releaseRequests.isCurrent(request.requestId)) return@withExclusiveRequest
                val installedAction = request.action as? ReleaseWorldSelectionAction.Installed
                val requestedPackId = installedAction?.entry?.id?.value
                var completedEvent = "selection-rejected"
                var contentIdentity: String? = null
                try {
                    when (val action = request.action) {
                        is ReleaseWorldSelectionAction.Installed -> {
                            var hostRequestId: Long? = worldPackHost.beginRequest()
                            while (hostRequestId == null && releaseRequests.isCurrent(request.requestId) &&
                                worldPackHost.retiringOwnerId != null
                            ) {
                                worldPackHost.awaitRetiringOwnerDetached()
                                hostRequestId = worldPackHost.beginRequest()
                            }
                            if (!releaseRequests.isCurrent(request.requestId)) return@withExclusiveRequest
                            val ownerRequestId = hostRequestId ?: return@withExclusiveRequest
                            var ownedCandidate: WorldPackCandidate? = null
                            val generationGate = requireNotNull(approvedWorldReleaseGateway) {
                                "Release world selection requires the approved release gateway"
                            }
                            generationGate.withEligibleMultiPlaneTransaction(action.entry) { generation ->
                                currentCoroutineContext().ensureActive()
                                if (!releaseRequests.isCurrent(request.requestId)) {
                                    worldPackHost.reject(ownerRequestId, null, "superseded-before-resolve")
                                    return@withEligibleMultiPlaneTransaction
                                }
                                if (generation == null) {
                                    worldPackHost.reject(ownerRequestId, null, "approved-generation-unavailable")
                                    completedEvent = "selection-rejected:approved-generation-unavailable"
                                    return@withEligibleMultiPlaneTransaction
                                }
                                contentIdentity = generation.contentIdentity
                                try {
                                    when (val loaded = WorldPackCandidateLoader.loadMultiPlane(
                                        entry = action.entry,
                                        resolve = { selected -> generation.takeIf { selected.id == action.entry.id } },
                                    )) {
                                        is WorldPackLoadResult.Failure -> {
                                            worldPackHost.reject(ownerRequestId, null, loaded.reason.name)
                                            completedEvent = "selection-rejected:${loaded.reason.name}"
                                        }
                                        is WorldPackLoadResult.Success -> {
                                            val candidate = loaded.candidate
                                            ownedCandidate = candidate
                                            contentIdentity = candidate.contentIdentity
                                            currentCoroutineContext().ensureActive()
                                            if (!releaseRequests.isCurrent(request.requestId)) {
                                                worldPackHost.reject(ownerRequestId, candidate, "superseded-before-registration")
                                                completedEvent = "selection-rejected:superseded-before-registration"
                                                return@withEligibleMultiPlaneTransaction
                                            }
                                            when (val registered = WorldPackCompositionAdapter.register(candidate)) {
                                                is WorldPackCompositionRegistration.Rejected -> {
                                                    worldPackHost.reject(ownerRequestId, candidate, registered.reason.name)
                                                    completedEvent = "selection-rejected:${registered.reason.name}"
                                                }
                                                is WorldPackCompositionRegistration.Accepted -> {
                                                    currentCoroutineContext().ensureActive()
                                                    if (!releaseRequests.isCurrent(request.requestId)) {
                                                        worldPackHost.reject(ownerRequestId, candidate, "superseded-before-publication")
                                                        completedEvent = "selection-rejected:superseded-before-publication"
                                                    } else {
                                                        val published = commitReleaseInstalledSelection(
                                                            entry = action.entry,
                                                            worldChoice = worldChoice,
                                                            publish = {
                                                                worldPackHost.publish(
                                                                    requestId = ownerRequestId,
                                                                    candidate = candidate,
                                                                    composition = registered.composition,
                                                                    packId = action.entry.id.value,
                                                                    contentIdentity = candidate.contentIdentity,
                                                                )
                                                            },
                                                            persist = onInstalledThemeCommitted,
                                                        )
                                                        if (published) {
                                                            // Publication, committed world state, then preference write share one Main handoff.
                                                            ownedCandidate = null
                                                            settingsOpen = false
                                                            completedEvent = "selection-published"
                                                        } else {
                                                            completedEvent = "selection-rejected:stale-owner-request"
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                    ownedCandidate?.takeIf { it.isOpen }?.close()
                                    ownedCandidate = null
                                }
                            }
                        }
                        is ReleaseWorldSelectionAction.Bundled -> {
                            if (!releaseRequests.isCurrent(request.requestId)) return@withExclusiveRequest
                            commitReleaseBundledSelection(
                                world = action.world,
                                worldChoice = worldChoice,
                                clearSavedPackId = { onInstalledThemeSelectionChanged?.invoke(null) },
                                retireVisibleOwner = {
                                    if (worldPackHost.visible != null) {
                                        worldPackHost.retireVisible(
                                            "release-select-bundled-${action.world.name.lowercase(Locale.ROOT)}",
                                        )
                                    }
                                },
                            )
                            settingsOpen = false
                            completedEvent = "selection-published"
                        }
                    }
                } catch (cancelled: CancellationException) {
                    completedEvent = "selection-cancelled"
                    throw cancelled
                } catch (failure: Exception) {
                    completedEvent = "selection-rejected:${failure::class.java.simpleName}"
                } finally {
                    withContext(NonCancellable) { worldPackHost.awaitRetiringOwnerDetached() }
                    releaseObserver.value?.invoke(
                        ReleaseWorldObservation(
                            event = completedEvent,
                            requestId = request.requestId,
                            requestedPackId = requestedPackId,
                            pendingPackId = null,
                            packId = requestedPackId,
                            contentIdentity = contentIdentity,
                            committedPackId = worldChoice.committed.installedTheme?.id?.value,
                        ),
                    )
                    releaseObserver.value?.invoke(
                        ReleaseWorldObservation(
                            event = "theme-action-after",
                            requestId = request.requestId,
                            requestedPackId = requestedPackId,
                            pendingPackId = null,
                            packId = requestedPackId,
                            contentIdentity = contentIdentity,
                            committedPackId = worldChoice.committed.installedTheme?.id?.value,
                        ),
                    )
                }
            }
        } finally {
            work.close()
        }
    }

    LaunchedEffect(releaseRequests) {
        if (BuildConfig.DEBUG) return@LaunchedEffect
        releaseRequests.latest.collectLatest { request ->
            if (request != null) processReleaseSelection(request)
        }
    }

    val releaseRestoreGate = remember { ReleaseStartupRestoreGate() }
    LaunchedEffect(releaseCatalogReady, selectedInstalledThemeId, selectableInstalledThemes) {
        if (BuildConfig.DEBUG || !releaseCatalogReady) return@LaunchedEffect
        val savedId = selectedInstalledThemeId
        val entry = releaseRestoreGate.chooseOnce(savedId, selectableInstalledThemes)
        if (entry == null) {
            releaseObserver.value?.invoke(
                ReleaseWorldObservation(
                    event = if (savedId == null) "startup-restore:no-saved-world" else "startup-restore:unavailable-id-fallback",
                    requestedPackId = savedId,
                    pendingPackId = null,
                    packId = savedId,
                    committedPackId = null,
                ),
            )
        } else {
            submitReleaseSelection(
                ReleaseWorldSelectionAction.Installed(entry, ReleaseSelectionSource.RESTORE),
            )
        }
    }
    val selectCatalogTheme: (InstalledThemeCatalogEntry) -> Unit = { entry ->
        when (entry.origin) {
            InstalledThemeOrigin.BUNDLED_FREE -> {
                if (entry.validity == InstalledThemeValidity.ALWAYS_AVAILABLE) {
                    if (BuildConfig.DEBUG) {
                        leaveWorldPackWorld("select-bundled-free")
                        worldChoice.choose(CatalogWorld.URBAN_PARK)
                        onInstalledThemeSelectionChanged?.invoke(null)
                        onWorldObservation?.invoke("selected:${worldChoice.committed.observationId}")
                        settingsOpen = false
                    } else submitReleaseSelection(ReleaseWorldSelectionAction.Bundled(CatalogWorld.URBAN_PARK))
                }
            }
            InstalledThemeOrigin.BUNDLED_SELECTABLE -> {
                if (entry.id == InstalledThemeCatalog.BUNDLED_SELECTABLE_THEME_ID &&
                    entry.validity == InstalledThemeValidity.ALWAYS_AVAILABLE
                ) {
                    if (BuildConfig.DEBUG) {
                        leaveWorldPackWorld("select-bundled-selectable")
                        worldChoice.choose(CatalogWorld.LIVING_URBAN_PARK)
                        onInstalledThemeSelectionChanged?.invoke(null)
                        onWorldObservation?.invoke("selected:${worldChoice.committed.observationId}")
                        settingsOpen = false
                    } else submitReleaseSelection(ReleaseWorldSelectionAction.Bundled(CatalogWorld.LIVING_URBAN_PARK))
                }
            }
            InstalledThemeOrigin.APP_OWNED -> {
                if (selectableInstalledThemes.any { it.id == entry.id }) {
                    if (BuildConfig.DEBUG) {
                        leaveWorldPackWorld("select-installed-theme")
                        scope.launch {
                            val committed = worldChoice.chooseInstalled(
                                entry,
                                { selected ->
                                    FirstCityCanopyCandidateLoader.loadInstalledBaseline(selected) { candidateEntry ->
                                        resolveInstalledScenePack?.invoke(candidateEntry)
                                    }
                                },
                                FirstCityCanopyCandidateLoader::withinBudget,
                                onCommitted = onInstalledThemeCommitted,
                            )
                            if (committed) onWorldObservation?.invoke(
                                "selected:${worldChoice.committed.observationId}:${worldChoice.committed.candidate?.contentIdentity}",
                            )
                            if (committed) settingsOpen = false
                        }
                    } else {
                        submitReleaseSelection(
                            ReleaseWorldSelectionAction.Installed(entry, ReleaseSelectionSource.SETTINGS),
                        )
                    }
                }
            }
        }
    }
    fun applyBuiltInWorldSelection(world: CatalogWorld, updateSavedInstalledTheme: Boolean) {
        if (!BuildConfig.DEBUG) {
            if (world == CatalogWorld.FIRST_CITY || world == CatalogWorld.OPEN_LANDSCAPE) {
                submitReleaseSelection(ReleaseWorldSelectionAction.Bundled(world))
            }
            return
        }
        when (world) {
            CatalogWorld.RUN3_INSTALLED_CANDIDATE -> loadWorldPackCandidate(injectClosedOwner = false)
            CatalogWorld.RUN3_REJECTION_PROBE -> loadWorldPackCandidate(injectClosedOwner = true)
            CatalogWorld.RUN3_INTERNAL_REFERENCE -> {
                leaveWorldPackWorld("select-internal-reference")
                worldChoice.choose(world)
                if (updateSavedInstalledTheme) onInstalledThemeSelectionChanged?.invoke(null)
                onWorldObservation?.invoke("selected:${worldChoice.committed.observationId}")
                settingsOpen = false
            }
            CatalogWorld.OLIVE_PACK -> {
                leaveWorldPackWorld("select-olive-pack")
                scope.launch {
                    val committed = worldChoice.chooseLoaded(
                        world,
                        { FirstCityCanopyCandidateLoader.loadBundledOlive(context) },
                        FirstCityCanopyCandidateLoader::withinBudget,
                    )
                    if (committed) {
                        if (updateSavedInstalledTheme) onInstalledThemeSelectionChanged?.invoke(null)
                        onWorldObservation?.invoke("selected:${worldChoice.committed.observationId}")
                        settingsOpen = false
                    }
                }
            }
            else -> {
                leaveWorldPackWorld("select-world-${world.name}")
                worldChoice.choose(world)
                if (updateSavedInstalledTheme) onInstalledThemeSelectionChanged?.invoke(null)
                onWorldObservation?.invoke("selected:${worldChoice.committed.observationId}")
                settingsOpen = false
            }
        }
    }
    val selectBuiltInWorld: (CatalogWorld) -> Unit = { world ->
        applyBuiltInWorldSelection(world, updateSavedInstalledTheme = true)
    }
    LaunchedEffect(debugRun3WorldProofMode) {
        if (!BuildConfig.DEBUG) return@LaunchedEffect
        val proofWorld = when (debugRun3WorldProofMode) {
            "internal_reference" -> CatalogWorld.RUN3_INTERNAL_REFERENCE
            "installed_candidate" -> CatalogWorld.RUN3_INSTALLED_CANDIDATE
            null -> return@LaunchedEffect
            else -> {
                onWorldObservation?.invoke("run3-proof-invalid-mode:$debugRun3WorldProofMode")
                return@LaunchedEffect
            }
        }
        onWorldObservation?.invoke("run3-proof-entry:$debugRun3WorldProofMode")
        applyBuiltInWorldSelection(proofWorld, updateSavedInstalledTheme = false)
    }
    LaunchedEffect(selectedInstalledThemeId, selectableInstalledThemes) {
        val savedId = selectedInstalledThemeId ?: return@LaunchedEffect
        if (restoredInstalledThemeId == savedId) return@LaunchedEffect
        val entry = selectableInstalledThemes.firstOrNull { it.id.value == savedId }
            ?: return@LaunchedEffect
        val restored = worldChoice.chooseInstalled(
            entry,
            { selected ->
                FirstCityCanopyCandidateLoader.loadInstalledBaseline(selected) { candidateEntry ->
                    resolveInstalledScenePack?.invoke(candidateEntry)
                }
            },
            FirstCityCanopyCandidateLoader::withinBudget,
            onCommitted = onInstalledThemeCommitted,
        )
        if (restored) onWorldObservation?.invoke(
            "restored:${worldChoice.committed.observationId}:${worldChoice.committed.candidate?.contentIdentity}",
        )
    }
    val compact = with(LocalDensity.current) { fontScale >= 1.3f }
    val latestSelected by rememberUpdatedState(view.selectedInstant)
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val readoutGestures = Modifier
        .pointerInput(view.generation, view.zone, view.interval) {
            var totalDrag = 0f
            detectHorizontalDragGestures(
                onHorizontalDrag = { change, distance ->
                    totalDrag += distance
                    change.consume()
                },
                onDragEnd = {
                    if (abs(totalDrag) > 48.dp.toPx()) {
                        val dayDelta = if ((totalDrag < 0f) != isRtl) 1L else -1L
                        onSelectInstant(
                            InstantTimeAxis.shiftLocalDay(
                                latestSelected, dayDelta, view.zone, view.interval,
                            ), view.generation,
                        )
                    }
                    totalDrag = 0f
                },
                onDragCancel = { totalDrag = 0f },
            )
        }
            .pointerInput(view.generation) {
            detectTapGestures(
                onTap = { setPrecision(false); hourlyEntryNotice = null },
                onDoubleTap = { onReturnToNow() },
            )
        }
    LaunchedEffect(view.selectedInstant) {
        if (hourlyEntryNotice?.first != view.selectedInstant) hourlyEntryNotice = null
    }
    val readoutShadow = with(LocalDensity.current) {
        Shadow(
            color = Color.Black.copy(alpha = 0.32f),
            offset = Offset(0f, 1.dp.toPx()),
            blurRadius = 2.dp.toPx(),
        )
    }
    BoxWithConstraints(Modifier.fillMaxSize().background(Color(0xFF11263D))) {
        val compactLayout = compact || maxWidth < 400.dp || maxHeight < 400.dp
        val isUrbanPark = sceneReading != null && resolvedWorld == CatalogWorld.URBAN_PARK
        val isWorld3Fixture = sceneReading != null &&
            resolvedWorld == CatalogWorld.WORLD3_COMPOSITION_PROOF && world3FixtureDeclaration != null
        val isParkFactsHost = isUrbanPark || isWorld3Fixture
        // Keep foreground typography and pictograms proportional to the available
        // width. The atmospheric canvas already scales independently to fill it.
        val responsiveScale = (maxWidth.value / 411f).coerceIn(.75f, 1f)
        val hourlyMainAreaTap = if (precision && isParkFactsHost) {
            Modifier.pointerInput(Unit) {
                detectTapGestures(onTap = { setPrecision(false); hourlyEntryNotice = null })
            }
        } else Modifier
        Box(Modifier.fillMaxSize().then(hourlyMainAreaTap)) {
            if (sceneReading != null && resolvedWorld == CatalogWorld.URBAN_PARK) {
                CatalogUrbanParkScene(
                    composition = UrbanParkComposition(
                        firstCity = composition ?: FirstCityTheme.compose(sceneReading, view.zone),
                        selectedWeatherSymbolId = view.weatherSymbolId,
                        wallReader = UrbanParkWallReader(
                            selectedInstant = view.selectedInstant,
                            weatherSymbolId = view.weatherSymbolId,
                            description = view.weatherSymbolName ?: view.condition,
                            currentTemperature = view.temperature,
                            feelsLikeTemperature = view.apparentTemperature,
                        ),
                        fixturePlacement = UrbanParkFixturePlacements.catalog,
                    ),
                    selectedLocationName = view.selectedLocationName,
                    selectedLocationDisplayLabel = view.selectedLocationDisplayLabel,
                    selectedLocationPopulation = view.selectedLocationPopulation,
                    precipitationChancePercent = view.precipitationChancePercent,
                    locationTimeZone = view.zone,
                    windReading = UrbanParkWindBannerReading.from(
                        speedLabel = view.wind,
                        directionDegrees = view.windDirectionDegrees,
                    ),
                    onChooseLocation = onSearchForLocation ?: onChooseLocation,
                    alternateSkyPalette = if (BuildConfig.DEBUG && alternateParkSkyActive) {
                        SelectedTimeSkyPalette(skyTint = 0x663D638E, horizonTint = 0x66C28368)
                    } else null,
                )
            } else if (sceneReading != null && resolvedWorld == CatalogWorld.WORLD3_COMPOSITION_PROOF &&
                world3FixtureDeclaration != null
            ) {
                CatalogWorld3FixtureScene(
                    declaration = world3FixtureDeclaration,
                    composition = UrbanParkComposition(
                        firstCity = composition ?: FirstCityTheme.compose(sceneReading, view.zone),
                        selectedWeatherSymbolId = view.weatherSymbolId,
                        wallReader = UrbanParkWallReader(
                            selectedInstant = view.selectedInstant,
                            weatherSymbolId = view.weatherSymbolId,
                            description = view.weatherSymbolName ?: view.condition,
                            currentTemperature = view.temperature,
                            feelsLikeTemperature = view.apparentTemperature,
                        ),
                    ),
                    selectedLocationName = view.selectedLocationName,
                    selectedLocationDisplayLabel = view.selectedLocationDisplayLabel,
                    selectedLocationPopulation = view.selectedLocationPopulation,
                    precipitationChancePercent = view.precipitationChancePercent,
                    locationTimeZone = view.zone,
                    windReading = UrbanParkWindBannerReading.from(
                        speedLabel = view.wind,
                        directionDegrees = view.windDirectionDegrees,
                    ),
                    onChooseLocation = onSearchForLocation ?: onChooseLocation,
                )
            } else if (sceneReading != null && resolvedWorld == CatalogWorld.RUN3_INTERNAL_REFERENCE &&
                run3InternalReference != null
            ) {
                CatalogTrustedWorldCompositionScene(
                    firstCity = composition ?: FirstCityTheme.compose(sceneReading, view.zone),
                    registered = run3InternalReference,
                    selectedLocationName = view.selectedLocationName,
                    selectedLocationDisplayLabel = view.selectedLocationDisplayLabel,
                    proofLabel = "OX-RUN.3 · internal reference",
                    onWorldObservation = onWorldObservation,
                )
            } else if (sceneReading != null && resolvedWorld == CatalogWorld.RUN3_INSTALLED_CANDIDATE &&
                visibleWorldPack != null
            ) {
                CatalogTrustedWorldCompositionScene(
                    firstCity = composition ?: FirstCityTheme.compose(sceneReading, view.zone),
                    registered = visibleWorldPack.composition,
                    selectedLocationName = view.selectedLocationName,
                    selectedLocationDisplayLabel = view.selectedLocationDisplayLabel,
                    owner = worldPackHost,
                    ownerId = visibleWorldPack.ownerId,
                    proofLabel = "OX-RUN.3 · installed candidate",
                    onWorldObservation = onWorldObservation,
                )
            } else if (sceneReading != null && resolvedWorld == CatalogWorld.INSTALLED_PACK &&
                visibleWorldPack != null
            ) {
                CatalogTrustedWorldCompositionScene(
                    firstCity = composition ?: FirstCityTheme.compose(sceneReading, view.zone),
                    registered = visibleWorldPack.composition,
                    selectedLocationName = view.selectedLocationName,
                    selectedLocationDisplayLabel = view.selectedLocationDisplayLabel,
                    owner = worldPackHost,
                    ownerId = visibleWorldPack.ownerId,
                    proofLabel = committedWorld.label,
                    onWorldObservation = onWorldObservation,
                    onReleaseObservation = onReleaseObservation,
                )
            } else if (sceneReading != null && resolvedWorld == CatalogWorld.LIVING_URBAN_PARK) {
                CatalogLivingUrbanParkScene(
                    composition = LivingUrbanParkTheme.compose(SceneWeatherDecision.resolve(sceneReading, view.zone)),
                    temperatureBinding = requireNotNull(view.selectedTemperatureBinding),
                    locationTimeZone = view.zone,
                )
            } else if (sceneReading != null && resolvedWorld == CatalogWorld.OPEN_LANDSCAPE) {
                CatalogOpenLandscapeScene(
                    MinimalOpenLandscapeTheme.compose(SceneWeatherDecision.resolve(sceneReading, view.zone)),
                )
            } else if (composition != null) {
                CatalogAtmosphericScene(
                    composition = composition,
                    omitOptionalCityLayers = omitOptionalCityLayers,
                    canopyOverride = selectedCanopyImage,
                )
            } else if (sceneReading != null) {
                CatalogAtmosphericScene(
                    composition = FirstCityTheme.compose(sceneReading, view.zone),
                    omitOptionalCityLayers = omitOptionalCityLayers,
                    canopyOverride = selectedCanopyImage,
                )
            } else if (view.scene != null) {
                CatalogAtmosphericScene(
                    state = view.scene,
                    localHour = view.localHour,
                    phaseHours = InstantTimeAxis.elapsedSecondsBetween(
                        view.interval.startInclusive, view.selectedInstant,
                    ) / 3600.0,
                )
            }
            if (BuildConfig.DEBUG && isUrbanPark) {
                TextButton(
                    onClick = { alternateParkSkyActive = !alternateParkSkyActive },
                    modifier = Modifier.align(Alignment.TopStart).statusBarsPadding().padding(8.dp)
                        .testTag("parkSkyProfileControl"),
                ) {
                    Text(
                        if (alternateParkSkyActive) "Park sky: alternate" else "Park sky: default",
                        color = Color.White,
                    )
                }
            }
        }
        diagnosticOverlay?.let { content ->
            Box(Modifier.fillMaxWidth().align(Alignment.TopCenter).statusBarsPadding().padding(top = 56.dp)) {
                content()
            }
        }
        if (sceneReading != null) {
            IconButton(
                onClick = {
                    onWorldObservation?.invoke("open:${committedWorld.observationId}")
                    settingsOpen = true
                },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(top = if (worldControlBelowDebugBanner) 90.dp else 30.dp, end = 16.dp)
                    .size(48.dp)
                    .background(Color(0xDD173044), RoundedCornerShape(18.dp))
                    .border(1.dp, Color(0xFF9ECBD8), RoundedCornerShape(18.dp))
                    .clearAndSetSemantics {
                        contentDescription = "Settings"
                        role = Role.Button
                        onClick(label = "Open Settings") {
                            onWorldObservation?.invoke("open:${committedWorld.observationId}")
                            settingsOpen = true
                            true
                        }
                    }
                    .testTag("catalogSettingsControl"),
            ) {
                Text("⚙", color = Color.White, fontSize = 21.sp)
            }
        }
        Column(
            Modifier.fillMaxWidth().align(Alignment.Center)
                .offset(y = (if (compactLayout) -36 else -48).dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier.fillMaxWidth()
                    .height((if (compactLayout) 56.dp else 72.dp) * responsiveScale)
                    .then(if (isParkFactsHost) Modifier else readoutGestures),
                contentAlignment = Alignment.Center,
            ) {
                if (!isParkFactsHost) {
                    WeatherSymbolIcon(
                        symbol = view.weatherSymbolId ?: WeatherSymbolId.CONDITION_UNAVAILABLE,
                        modifier = Modifier.size((if (compactLayout) 56.dp else 72.dp) * responsiveScale),
                        contentDescription = view.weatherSymbolId?.let { view.weatherSymbolName ?: it.label }
                            ?: WeatherSymbolId.CONDITION_UNAVAILABLE.label,
                    )
                }
            }
            Spacer(Modifier.height(7.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp * responsiveScale),
            ) {
                Text(
                    view.selectedLocationName ?: "Selected location",
                    // Keep the presentation value in the accessibility tree; Urban Park paints
                    // its visible copy into the tower face.
                    color = if (isParkFactsHost) {
                        Color.Transparent
                    } else {
                        Color.White
                    },
                    fontSize = (if (compactLayout) 21.sp else 24.sp) * responsiveScale,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = if (isParkFactsHost) {
                        TextStyle()
                    } else {
                        TextStyle(shadow = readoutShadow)
                    },
                    modifier = Modifier.testTag("catalogSelectedLocation")
                        .then(
                            if (isParkFactsHost && onChooseLocation != null) {
                                Modifier.semantics { hideFromAccessibility() }
                            } else {
                                Modifier
                            },
                        ),
                )
                if (onChooseLocation != null && !isParkFactsHost) {
                    CatalogLocationPickerControl(onChooseLocation, responsiveScale)
                }
            }
            Spacer(Modifier.height(7.dp))
            Column(
                Modifier.fillMaxWidth()
                    .then(if (isParkFactsHost) Modifier else readoutGestures),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                if (!isParkFactsHost) {
                    Text(view.condition ?: "Condition unavailable", color = Color(0xFFECF3F8),
                        fontSize = 18.sp * responsiveScale, fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center,
                        style = TextStyle(shadow = readoutShadow),
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp * responsiveScale)
                            .testTag("catalogSelectedCondition"))
                }
                view.conditionSourceDisclosure?.let { disclosure ->
                    Text(disclosure, color = Color(0xFFECF3F8),
                        fontSize = 12.sp * responsiveScale, textAlign = TextAlign.Center,
                        style = TextStyle(shadow = readoutShadow),
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp * responsiveScale)
                            .testTag("catalogConditionSourceDisclosure"))
                }
                Spacer(Modifier.height(7.dp))
                if (!isParkFactsHost) {
                    Row(horizontalArrangement = Arrangement.Center) {
                        Text(view.temperature ?: "—", color = Color.White,
                            fontSize = (if (compactLayout) 78.sp else 102.sp) * responsiveScale,
                            fontWeight = FontWeight.Light,
                            style = TextStyle(shadow = readoutShadow),
                            modifier = Modifier.alignByBaseline().testTag("forecastTemperature"))
                        Spacer(Modifier.width(18.dp * responsiveScale))
                        Text("≈", color = Color(0xFF59DCEF),
                            fontSize = (if (compactLayout) 34.sp else 42.sp) * responsiveScale,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.alignByBaseline())
                        Spacer(Modifier.width(6.dp * responsiveScale))
                        Text(view.apparentTemperature ?: "—", color = Color.White,
                            fontSize = (if (compactLayout) 29.sp else 35.sp) * responsiveScale,
                            modifier = Modifier.alignByBaseline().testTag("catalogApparentTemperature")
                                .semantics { contentDescription = "Apparent temperature ${view.apparentTemperature ?: "unavailable"}" })
                    }
                }
            }
            if (!isParkFactsHost) {
                Spacer(Modifier.height(20.dp))
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 16.dp * responsiveScale),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.weight(1f).semantics(mergeDescendants = true) {
                                val direction = CompassDirection.fromBearing(view.windDirectionDegrees)
                                contentDescription = buildString {
                                    append("Wind speed ${view.wind ?: "unavailable"}")
                                    direction?.let { append(", from ${it.spokenName}") }
                                }
                            },
                        ) {
                            Box(Modifier.size(32.dp * responsiveScale), contentAlignment = Alignment.Center) {
                                CatalogWindDirectionIcon(view.windDirectionDegrees, responsiveScale)
                            }
                            Spacer(Modifier.height(7.dp))
                            Text("Wind", color = Color(0xFFECF3F8), fontSize = 13.sp * responsiveScale)
                            Text(view.wind ?: "—", color = Color.White,
                                fontSize = 20.sp * responsiveScale, fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.testTag("catalogWind"))
                        }
                    }
                }
            }
        }
        Column(Modifier.fillMaxWidth().align(Alignment.BottomCenter).navigationBarsPadding()) {
            Spacer(Modifier.height(19.dp * responsiveScale))
            CatalogForecastTimeline(
                view = view,
                precision = precision,
                entryNotice = hourlyEntryNotice?.takeIf { it.first == view.selectedInstant }?.second,
                onSelect = {
                    hourlyEntryNotice = null
                    onSelectInstant(it, view.generation)
                },
                onSetPrecision = {
                    hourlyEntryNotice = null
                    setPrecision(it)
                },
                onDailyDoubleTap = {
                    onSelectInstant(it.instant, view.generation)
                    hourlyEntryNotice = hourlyEntryNoticeText(it, view.zone)?.let { notice -> it.instant to notice }
                    setPrecision(true)
                },
                onBrowse = { browserOpen = true },
            )
        }
        if (browserOpen) {
            CatalogForecastBrowser(
                view = view,
                precision = precision,
                onSelect = { onSelectInstant(it, view.generation) },
                onSetPrecision = { setPrecision(it) },
                onDismiss = { browserOpen = false },
            )
        }
        if (settingsOpen) {
            CatalogSettingsScreen(
                catalogEntries = themeCatalogEntries,
                activeThemeId = when {
                    resolvedWorld == CatalogWorld.LIVING_URBAN_PARK ->
                        InstalledThemeCatalog.BUNDLED_SELECTABLE_THEME_ID.value
                    else -> committedWorld.installedTheme?.id?.value
                },
                bundledFreeThemeActive = resolvedWorld == CatalogWorld.URBAN_PARK &&
                    committedWorld.installedTheme == null,
                selectedWorld = resolvedWorld,
                debugWorldChoices = if (BuildConfig.DEBUG) {
                    listOf(
                        CatalogWorld.OLIVE_PACK,
                        CatalogWorld.BASELINE_PROOF,
                        CatalogWorld.WORLD3_COMPOSITION_PROOF,
                        CatalogWorld.RUN3_INTERNAL_REFERENCE,
                        CatalogWorld.RUN3_INSTALLED_CANDIDATE,
                        CatalogWorld.RUN3_REJECTION_PROBE,
                    )
                } else emptyList(),
                onBack = { settingsOpen = false },
                onSelectTheme = selectCatalogTheme,
                onSelectWorld = selectBuiltInWorld,
                onRequestApprovedWorldImport = onRequestApprovedWorldImport,
                approvedWorldImportInProgress = releaseImportInProgress,
                approvedWorldImportStatus = releaseImportStatus,
            )
        }
    }
}

internal enum class CatalogWorld(val label: String, val chooserLabel: String) {
    LIVING_URBAN_PARK("Living Urban Park", "Living Urban Park"),
    URBAN_PARK("Urban Park", "Urban Park"),
    FIRST_CITY("First City", "First City"),
    OPEN_LANDSCAPE("Open Landscape", "Minimal Open Landscape"),
    OLIVE_PACK("First City · Olive pack", "First City · Olive pack"),
    BASELINE_PROOF("First City · Baseline proof", "First City · Baseline proof"),
    WORLD3_COMPOSITION_PROOF("World composition proof", "World composition proof"),
    RUN3_INTERNAL_REFERENCE("World composition · internal reference", "RUN.3 internal reference"),
    RUN3_INSTALLED_CANDIDATE("World composition · installed candidate", "RUN.3 installed candidate"),
    RUN3_REJECTION_PROBE("Candidate rejection proof", "RUN.3 rejection probe"),
    INSTALLED_PACK("Installed pack", "Installed pack"),
}

internal data class CatalogWorldCommittedSelection<T>(
    val world: CatalogWorld,
    val installedTheme: InstalledThemeCatalogEntry? = null,
    val candidate: T? = null,
) {
    val label: String get() = installedTheme?.displayName ?: world.label
    val observationId: String get() = installedTheme?.let { "${world.name}:${it.id.value}" } ?: world.name

    fun detailFor(option: CatalogWorld): String? = when {
        option == CatalogWorld.URBAN_PARK -> "Bundled free · selected default"
        option == CatalogWorld.FIRST_CITY -> "Bundled free"
        else -> null
    }
}

/** Owns one committed world and rejects completions superseded by a later World choice. */
internal class CatalogWorldChoice<T>(initialWorld: CatalogWorld = CatalogWorld.URBAN_PARK) {
    var committed by mutableStateOf(CatalogWorldCommittedSelection<T>(initialWorld))
        private set

    val selected: CatalogWorld get() = committed.world
    private var request = 0

    fun choose(world: CatalogWorld) {
        require(world != CatalogWorld.INSTALLED_PACK) { "Installed packs require a loaded candidate" }
        request += 1
        committed = CatalogWorldCommittedSelection(world)
    }

    fun commitInstalledEntry(entry: InstalledThemeCatalogEntry) {
        request += 1
        committed = CatalogWorldCommittedSelection(CatalogWorld.INSTALLED_PACK, installedTheme = entry)
    }

    suspend fun chooseLoaded(
        world: CatalogWorld,
        load: suspend () -> T?,
        admissible: (T) -> Boolean,
    ): Boolean {
        require(world != CatalogWorld.INSTALLED_PACK) { "Installed packs require an installed catalog entry" }
        val requestId = ++request
        val candidate = load() ?: return false
        if (!admissible(candidate) || requestId != request) return false
        committed = CatalogWorldCommittedSelection(world, candidate = candidate)
        return true
    }

    suspend fun chooseInstalled(
        entry: InstalledThemeCatalogEntry,
        load: suspend (InstalledThemeCatalogEntry) -> T?,
        admissible: (T) -> Boolean,
        onCommitted: ((InstalledThemeCatalogEntry) -> Unit)? = null,
    ): Boolean {
        val wasCommittedInstalledWorld = committed.world == CatalogWorld.INSTALLED_PACK &&
            committed.installedTheme == entry
        val requestId = ++request
        val candidate = load(entry)
        if (requestId != request) return false
        if (candidate != null && admissible(candidate)) {
            committed = CatalogWorldCommittedSelection(CatalogWorld.INSTALLED_PACK, entry, candidate)
            onCommitted?.invoke(entry)
            return true
        }
        if (wasCommittedInstalledWorld) {
            committed = CatalogWorldCommittedSelection(CatalogWorld.FIRST_CITY)
            return true
        }
        return false
    }
}

@Composable
private fun CatalogLocationPickerControl(
    onChooseLocation: () -> Unit,
    scale: Float,
) {
    Box(
        modifier = Modifier.size(48.dp)
            .semantics(mergeDescendants = true) {
                contentDescription = "Choose location"
            }
            .clickable(role = Role.Button) { onChooseLocation() },
        contentAlignment = Alignment.Center,
    ) {
        CatalogLocationPickerIcon(scale)
    }
}

@Composable
private fun CatalogLocationPickerIcon(scale: Float) {
    Canvas(Modifier.size(22.dp * scale)) {
        val color = Color.White.copy(alpha = 0.9f)
        val stroke = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        val pin = Path().apply {
            moveTo(size.width * .5f, size.height * .92f)
            cubicTo(size.width * .4f, size.height * .74f,
                size.width * .12f, size.height * .48f, size.width * .12f, size.height * .33f)
            cubicTo(size.width * .12f, size.height * .08f,
                size.width * .88f, size.height * .08f, size.width * .88f, size.height * .33f)
            cubicTo(size.width * .88f, size.height * .48f,
                size.width * .6f, size.height * .74f, size.width * .5f, size.height * .92f)
        }
        drawPath(pin, color, style = stroke)
        drawCircle(color, radius = size.minDimension * .12f, center = Offset(size.width / 2f, size.height * .33f), style = stroke)
    }
}

@Composable
private fun CatalogWindDirectionIcon(bearingDegrees: Double?, scale: Float) {
    if (bearingDegrees == null) {
        Text("≋", color = Color(0xFF59DCEF), fontSize = 28.sp * scale)
    } else {
        Canvas(Modifier.size(28.dp * scale)) {
            val center = Offset(size.width / 2f, size.height / 2f)
            rotate((bearingDegrees + 180.0).toFloat(), center) {
                val arrow = Path().apply {
                    moveTo(center.x, size.height * .08f)
                    lineTo(size.width * .79f, size.height * .42f)
                    lineTo(size.width * .59f, size.height * .42f)
                    lineTo(size.width * .59f, size.height * .92f)
                    lineTo(size.width * .41f, size.height * .92f)
                    lineTo(size.width * .41f, size.height * .42f)
                    lineTo(size.width * .21f, size.height * .42f)
                    close()
                }
                drawPath(arrow, Color(0xFF59DCEF))
            }
        }
    }
}

@Composable
private fun CatalogForecastTimeline(
    view: CatalogTimelineView,
    precision: Boolean,
    entryNotice: String?,
    onSelect: (Instant) -> Unit,
    onSetPrecision: (Boolean) -> Unit,
    onDailyDoubleTap: (CatalogHourlyEntrySelection) -> Unit,
    onBrowse: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val animation by animateFloatAsState(
        targetValue = if (precision) 1f else 0f,
        animationSpec = if (ValueAnimator.areAnimatorsEnabled()) {
            tween(durationMillis = TimelineModeTransition.DURATION_MILLIS)
        } else {
            snap()
        },
        label = "Catalog hourly scale",
    )
    val targetAnimation = if (precision) 1f else 0f
    val isTransitioning = abs(animation - targetAnimation) > 0.001f
    val hourlyOwnsTimeline = precision || animation > 0.001f
    val density = LocalDensity.current
    val compactDayPx = with(density) { 55.dp.toPx().toDouble() }
    val expandedHourPx = with(density) { 48.dp.toPx().toDouble() }
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val selected by rememberUpdatedState(view.selectedInstant)
    val latestPrecision by rememberUpdatedState(precision)
    val latestAnimation by rememberUpdatedState(animation)
    val latestSelect by rememberUpdatedState(onSelect)
    val latestSetPrecision by rememberUpdatedState(onSetPrecision)
    val latestDailyDoubleTap by rememberUpdatedState(onDailyDoubleTap)
    val latestBrowse by rememberUpdatedState(onBrowse)
    val clock = LocalAppClock.current
    val now by produceState(clock.instant(), clock) {
        while (true) {
            value = clock.instant()
            delay(1_000L)
        }
    }
    val latestNow by rememberUpdatedState(now)
    val motionScope = rememberCoroutineScope()
    var motionJob by remember { mutableStateOf<Job?>(null) }
    var motionSelection by remember { mutableStateOf<Instant?>(null) }
    LaunchedEffect(view.selectedInstant) {
        if (motionJob?.isActive != true) motionSelection = view.selectedInstant
    }
    val latestMotionJob by rememberUpdatedState(motionJob)
    val latestMotionSelection by rememberUpdatedState(motionSelection)
    val startTapMotion: (Instant) -> Unit = { target ->
        motionJob?.cancel()
        val start = motionSelection ?: selected
        motionSelection = start
        val distanceHours = kotlin.math.abs(
            java.time.Duration.between(start, target).toNanos().toDouble() / 3_600_000_000_000.0,
        )
        val durationMillis = TimelineTapMotion.durationMillis(distanceHours)
        motionJob = motionScope.launch {
            if (durationMillis == 0) {
                motionSelection = target
                latestSelect(target)
            } else {
                val fraction = Animatable(0f)
                fraction.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis, easing = LinearEasing),
                ) {
                    val frame = TimelineTapMotion.instantAtFraction(start, target, value)
                    motionSelection = frame
                    latestSelect(frame)
                }
                motionSelection = target
                latestSelect(target)
            }
            motionJob = null
        }
    }
    val latestStartTapMotion by rememberUpdatedState(startTapMotion)
    val pauseTapMotion: () -> Unit = {
        motionJob?.cancel()
        motionJob = null
    }
    val latestPauseTapMotion by rememberUpdatedState(pauseTapMotion)
    fun pixelsPerSecond(zoom: Float) =
        (compactDayPx / 24.0 + (expandedHourPx - compactDayPx / 24.0) * zoom) / 3600.0
    Box(
        modifier.fillMaxWidth().height(148.dp).testTag("catalogTimeline")
            .semantics {
                val factTimeDescription = when {
                    view.conditionSourceDisclosure != null && view.sourceTimeDisclosure != null ->
                        "${view.conditionSourceDisclosure}; ${view.sourceTimeDisclosure}"
                    view.conditionSourceDisclosure != null -> view.conditionSourceDisclosure
                    view.sourceTimeDisclosure != null -> view.sourceTimeDisclosure
                    view.factTimeLabel != null -> "Fact sample ${view.factTimeLabel}"
                    else -> "No hourly fact for selected hour"
                }
                contentDescription = "${if (hourlyOwnsTimeline) "${view.heading}. " else ""}" +
                    "${view.meaning} timeline. Selected ${view.selectedTimeLabel}. " +
                    "${view.temperature ?: "Temperature unavailable"}; ${view.condition ?: "condition unavailable"}. " +
                    "$factTimeDescription. ${entryNotice?.let { "$it. " } ?: ""}Activate to browse."
                role = Role.Button
                stateDescription = when {
                    isTransitioning && precision -> "Entering hourly scale"
                    isTransitioning -> "Returning to daily scale"
                    hourlyOwnsTimeline -> "Hourly scale"
                    else -> "Daily scale"
                }
                onClick(label = "Browse forecast values") { latestBrowse(); true }
                customActions = buildList {
                    if (!hourlyOwnsTimeline) add(CustomAccessibilityAction("Return to now") {
                        latestSelect(clock.instant())
                        true
                    })
                    add(CustomAccessibilityAction(
                        if (precision) "Show daily timeline" else "Show hourly timeline",
                    ) { latestSetPrecision(!latestPrecision); true })
                    add(CustomAccessibilityAction("Browse forecast values") { latestBrowse(); true })
                }
            }
            .pointerInput(view.generation, rtl, isTransitioning) {
                if (isTransitioning) {
                    awaitEachGesture {
                        awaitFirstDown(requireUnconsumed = false).consume()
                        while (true) {
                            val event = awaitPointerEvent()
                            event.changes.forEach { it.consume() }
                            if (event.changes.none { it.pressed }) break
                        }
                    }
                } else {
                val doubleTapDetector = TimelineDoubleTapDetector()
                var pendingSingle: (() -> Unit)? = null
                var pendingSingleJob: kotlinx.coroutines.Job? = null
                coroutineScope {
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        var previousX = down.position.x
                        val wasTapMotionActive = latestMotionJob?.isActive == true
                        if (wasTapMotionActive) {
                            latestPauseTapMotion()
                        }
                        var gestureSelection = latestMotionSelection ?: selected
                        var dragging = false
                        var hourly = latestPrecision
                        if (wasTapMotionActive) doubleTapDetector.clear()
                        while (true) {
                            val event = awaitPointerEvent()
                            val change = event.changes.firstOrNull { it.id == down.id }
                            if (change == null) {
                                doubleTapDetector.clear()
                                break
                            } else if (!change.pressed) {
                                if (!dragging) {
                                    if (wasTapMotionActive) {
                                        doubleTapDetector.clear()
                                        pendingSingleJob?.cancel()
                                        pendingSingleJob = null
                                        pendingSingle = null
                                        break
                                    }
                                    val held = change.uptimeMillis - down.uptimeMillis >=
                                        viewConfiguration.longPressTimeoutMillis
                                    if (held) {
                                        doubleTapDetector.clear()
                                        pendingSingleJob?.cancel()
                                        pendingSingleJob = null
                                        pendingSingle = null
                                    } else if (doubleTapDetector.registerTap(
                                            down.position.x, change.uptimeMillis, viewConfiguration.touchSlop,
                                        )) {
                                        pendingSingleJob?.cancel()
                                        pendingSingleJob = null
                                        pendingSingle = null
                                        if (latestPrecision) {
                                            latestSetPrecision(false)
                                        } else {
                                            val logicalX = if (rtl) size.width - down.position.x
                                                else down.position.x
                                            val touched = InstantTimeAxis.instantAtXUnbounded(
                                                logicalX.toDouble(), selected, size.width / 2.0,
                                                pixelsPerSecond(latestAnimation),
                                            )
                                            val touchedDate = touched.atZone(view.zone).toLocalDate()
                                            latestDailyDoubleTap(resolveCatalogHourlyEntry(
                                                touchedDate, latestNow, view.zone,
                                                view.days.map { it.date }, view.interval,
                                            ))
                                        }
                                    } else {
                                        pendingSingle?.invoke()
                                        pendingSingleJob?.cancel()
                                        val logicalX = if (rtl) size.width - down.position.x
                                            else down.position.x
                                        val nowBounds = dailyNowBounds(
                                            latestNow, view, gestureSelection, size.width.toDouble(),
                                            pixelsPerSecond(latestAnimation), rtl,
                                        )
                                        val action: () -> Unit = when {
                                            latestPrecision -> ({})
                                            latestAnimation < .01f && nowBounds != null &&
                                                down.position.x in nowBounds.first..nowBounds.second ->
                                                ({
                                                    val now = clock.instant()
                                                    motionSelection = now
                                                    latestSelect(now)
                                                })
                                            else -> {
                                                val tappedInstant = InstantTimeAxis.instantAtX(
                                                    logicalX.toDouble(), gestureSelection,
                                                    size.width / 2.0,
                                                    pixelsPerSecond(latestAnimation), view.interval,
                                                )
                                                ({ latestStartTapMotion(tappedInstant) })
                                            }
                                        }
                                        pendingSingle = action
                                        pendingSingleJob = launch {
                                            delay(TIMELINE_DOUBLE_TAP_TIMEOUT_MILLIS)
                                            if (pendingSingle === action) {
                                                pendingSingle = null
                                                pendingSingleJob = null
                                                doubleTapDetector.clear()
                                                action()
                                            }
                                        }
                                    }
                                } else {
                                    doubleTapDetector.clear()
                                }
                                break
                            }
                            val x = change.position.x
                            val dx = x - previousX
                            previousX = x
                            if (abs(x - down.position.x) > viewConfiguration.touchSlop) {
                                dragging = true
                                doubleTapDetector.clear()
                            }
                            if (dragging && dx != 0f) {
                                val logicalDelta = if (rtl) -dx.toDouble() else dx.toDouble()
                                gestureSelection = if (hourly) {
                                    val date = gestureSelection.atZone(view.zone).toLocalDate()
                                    val bounds = InstantTimeAxis.localDayBounds(date, view.zone)
                                    val currentX = FixedLocalDayAxis.xForInstant(
                                        gestureSelection, bounds, size.width.toDouble(),
                                    )
                                    FixedLocalDayAxis.instantAtX(
                                        currentX + logicalDelta, bounds, size.width.toDouble(), view.interval,
                                    )
                                } else {
                                    InstantTimeAxis.scrub(
                                        gestureSelection, logicalDelta,
                                        pixelsPerSecond(latestAnimation), view.interval,
                                    )
                                }
                                motionSelection = gestureSelection
                                latestSelect(gestureSelection)
                            }
                            change.consume()
                        }
                    }
                }
                }
            },
    ) {
        Canvas(
            Modifier.matchParentSize().graphicsLayer {
                val viewportWidth = size.width.toDouble()
                val date = view.selectedInstant.atZone(view.zone).toLocalDate()
                val bounds = InstantTimeAxis.localDayBounds(date, view.zone)
                val duration = java.time.Duration.between(bounds.startInclusive, bounds.endExclusive)
                val dailyPixelsPerSecond = compactDayPx / 24.0 / 3600.0
                val dayWidth = duration.seconds.toDouble() * dailyPixelsPerSecond
                val dayMidpoint = bounds.startInclusive.plusNanos(duration.toNanos() / 2L)
                val dayCenterLogical = viewportWidth / 2.0 +
                    InstantTimeAxis.elapsedSecondsBetween(view.selectedInstant, dayMidpoint) * dailyPixelsPerSecond
                val dayCenter = if (rtl) viewportWidth - dayCenterLogical else dayCenterLogical
                val transform = TimelineModeTransition.expandTouchedDay(
                    animation.toDouble(), viewportWidth, dayWidth, dayCenter,
                )
                alpha = 1f - animation
                scaleX = transform.scaleX.toFloat()
                translationX = transform.translationX.toFloat()
            },
        ) {
        val animation = 0f
        val w = size.width
        val h = size.height
        val playhead = w / 2.0
        val dateY = 30.dp.toPx()
        val weekdayLabelProgress = (animation / .5f).coerceIn(0f, 1f)
        val weekdayLabelY = dateY - 12.dp.toPx() * weekdayLabelProgress
        val selectedLocalDate = view.selectedInstant.atZone(view.zone).toLocalDate()
        val hourlyWeekdayLabelVisible = animation > .5f
        val selectedWeekday = selectedLocalDate.dayOfWeek.name.take(3)
        val focusedWeekdayPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = 20.dp.toPx()
            isFakeBoldText = true
        }
        val focusedWeekdayWidth = focusedWeekdayPaint.measureText(selectedWeekday)
        val focusedWeekdayLeft = playhead.toFloat() - focusedWeekdayWidth / 2f
        val focusedWeekdayRight = playhead.toFloat() + focusedWeekdayWidth / 2f
        val dailyIconY = 53.dp.toPx()
        val railY = 73.dp.toPx()
        val scale = pixelsPerSecond(animation)
        val stroke = 1.dp.toPx()
        val hourLabelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = android.graphics.Color.argb((225 * animation).roundToInt(), 238, 247, 255)
            textSize = 18.dp.toPx()
            textAlign = Paint.Align.CENTER
        }
        val hourLabelBounds = Rect()
        val hourLabelTop = railY + 11.dp.toPx()
        drawRect(Brush.verticalGradient(0f to Color.Transparent, 1f to Color(0xB7081628)))
        val nowBounds = dailyNowBounds(
            now, view, view.selectedInstant, w.toDouble(), scale, rtl,
        )
        if (!hourlyOwnsTimeline && nowBounds != null) {
            drawRect(
                color = Color(0x553C9CF4),
                topLeft = Offset(nowBounds.first, 4.dp.toPx()),
                size = androidx.compose.ui.geometry.Size(
                    nowBounds.second - nowBounds.first,
                    railY + 42.dp.toPx(),
                ),
            )
        }
        drawLine(Color(0x33D7EBF7), Offset(0f, railY), Offset(w, railY), stroke)
        fun xFor(instant: Instant): Float {
            val x = InstantTimeAxis.xForInstant(instant, view.selectedInstant, playhead, scale, view.interval)
            return (if (rtl) w - x else x).toFloat()
        }
        view.days.forEach { day ->
            val start = day.date.atStartOfDay(view.zone).toInstant()
            val startX = xFor(start)
            val dayNoon = day.date.atTime(12, 0).atZone(view.zone).toInstant()
            val dayLabelX = xFor(dayNoon)
            val noonX = xFor(day.overviewInstant)
            if (startX in -8f..(w + 8f)) {
                drawLine(Color(0x4DD7EBF7), Offset(startX, dateY + 6.dp.toPx()),
                    Offset(startX, dateY + 18.dp.toPx()), stroke)
            }
            if (dayLabelX in -60f..(w + 60f)) {
                val selectedDay = selectedLocalDate == day.date
                val dayLabel = day.date.dayOfWeek.name.take(3)
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = android.graphics.Color.argb(if (selectedDay) 245 else 175, 244, 250, 255)
                    textAlign = Paint.Align.CENTER
                    textSize = (if (selectedDay) 20.dp else 12.dp).toPx()
                    isFakeBoldText = selectedDay
                }
                val labelWidth = paint.measureText(dayLabel)
                val labelLeft = dayLabelX - labelWidth / 2f
                val labelRight = dayLabelX + labelWidth / 2f
                val overlapsFocusedWeekday = hourlyWeekdayLabelVisible &&
                    labelLeft < focusedWeekdayRight && labelRight > focusedWeekdayLeft
                if (!(hourlyWeekdayLabelVisible && selectedDay) && !overlapsFocusedWeekday) {
                    drawIntoCanvas { canvas ->
                        canvas.nativeCanvas.drawText(dayLabel, dayLabelX, weekdayLabelY, paint)
                    }
                }
            }
            if (noonX in -60f..(w + 60f)) {
                val selectedDay = view.selectedInstant.atZone(view.zone).toLocalDate() == day.date
                if (animation < .5f) {
                    day.weatherSymbolId?.let { symbol ->
                        drawWeatherSymbol(symbol, Offset(noonX, dailyIconY), 31.dp.toPx())
                    }
                    val dateText = day.date.dayOfMonth.toString()
                    val datePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = if (selectedDay) android.graphics.Color.rgb(255, 210, 126)
                            else android.graphics.Color.rgb(244, 250, 255)
                        textAlign = Paint.Align.CENTER
                        textSize = 12.dp.toPx()
                    }
                    val dateMetrics = datePaint.fontMetrics
                    val dateBaseline = railY - (dateMetrics.ascent + dateMetrics.descent) / 2f
                    drawIntoCanvas { canvas ->
                        canvas.nativeCanvas.drawText(dateText, noonX, dateBaseline, datePaint)
                    }
                    val high = day.high ?: "—"
                    drawIntoCanvas { canvas ->
                        val native = canvas.nativeCanvas
                        val markerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                            color = android.graphics.Color.argb(if (selectedDay) 255 else 220, 244, 250, 255)
                            textAlign = Paint.Align.RIGHT
                            textSize = 9.dp.toPx()
                            isFakeBoldText = true
                        }
                        val highPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                            color = if (selectedDay) android.graphics.Color.rgb(255, 210, 126)
                                else android.graphics.Color.rgb(244, 250, 255)
                            textAlign = Paint.Align.LEFT
                            textSize = (if (selectedDay) 29.dp else 25.dp).toPx()
                            isFakeBoldText = true
                        }
                        val marker = "HI"
                        val markerWidth = markerPaint.measureText(marker)
                        val valueWidth = highPaint.measureText(high)
                        val gap = 3.dp.toPx()
                        val left = noonX - (markerWidth + gap + valueWidth) / 2f
                        val baseline = railY + 34.dp.toPx()
                        native.drawText(marker, left + markerWidth, baseline, markerPaint)
                        native.drawText(high, left + markerWidth + gap, baseline, highPaint)
                    }
                }
            }
        }
        // Keep the daily rail visible across the date glyphs, as if it crosses
        // through their center. Hourly ticks are drawn afterward during transition.
        drawLine(Color(0x33D7EBF7), Offset(0f, railY), Offset(w, railY), stroke)
        if (hourlyWeekdayLabelVisible) {
            drawIntoCanvas { canvas ->
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = android.graphics.Color.argb(245, 244, 250, 255)
                    textAlign = Paint.Align.CENTER
                    textSize = 20.dp.toPx()
                    isFakeBoldText = true
                }
                canvas.nativeCanvas.drawText(selectedWeekday, playhead.toFloat(), weekdayLabelY, paint)
            }
        }
        if (animation > .01f) {
            val selectedHour = view.selectedInstant.atZone(view.zone).withMinute(0).withSecond(0).withNano(0)
            for (offset in -18..18) {
                val tick = selectedHour.plusHours(offset.toLong()).toInstant()
                if (tick < view.interval.startInclusive || tick > view.interval.endInclusive) continue
                val x = xFor(tick)
                val localHour = tick.atZone(view.zone).hour
                val major = localHour % 3 == 0
                if (x in -30f..(w + 30f)) {
                    drawLine(Color.White.copy(alpha = animation * if (major) .82f else .48f),
                        Offset(x, railY - if (major) 9.dp.toPx() else 3.dp.toPx()),
                        Offset(x, railY + if (major) 10.dp.toPx() else 5.dp.toPx()), stroke)
                    if (major) {
                        val hourText = when (localHour) {
                            0 -> "12 AM"
                            12 -> "12 PM"
                            else -> (localHour % 12).toString()
                        }
                        hourLabelPaint.getTextBounds(hourText, 0, hourText.length, hourLabelBounds)
                        val labelWidth = hourLabelPaint.measureText(hourText)
                        val labelBaseline = hourLabelTop - hourLabelBounds.top
                        val labelBottom = labelBaseline + hourLabelBounds.bottom
                        val labelFits = x - stroke / 2f >= 0f && x + stroke / 2f <= w &&
                            x - labelWidth / 2f >= 0f && x + labelWidth / 2f <= w &&
                            hourLabelTop >= 0f && labelBottom <= h
                        if (labelFits) {
                            drawIntoCanvas { canvas ->
                                canvas.nativeCanvas.drawText(hourText, x, labelBaseline, hourLabelPaint)
                            }
                        }
                    }
                }
                val midpoint = tick.plusSeconds(1_800L)
                if (midpoint >= view.interval.startInclusive && midpoint <= view.interval.endInclusive) {
                    val midpointX = xFor(midpoint)
                    if (midpointX in -30f..(w + 30f)) {
                        drawLine(Color.White.copy(alpha = animation * .36f),
                            Offset(midpointX, railY),
                            Offset(midpointX, railY + 6.dp.toPx()), stroke)
                    }
                }
            }
            if (animation > .5f) {
                view.days.asSequence().flatMap { it.hours.asSequence() }.forEach { hour ->
                    val midpoint = hour.instant.plusSeconds(1_800L)
                    if (midpoint < view.interval.startInclusive || midpoint > view.interval.endInclusive) {
                        return@forEach
                    }
                    val midpointX = xFor(midpoint)
                    if (midpointX !in -6f..(w + 6f)) return@forEach
                    hour.weatherSymbolId?.let { symbol ->
                        drawWeatherSymbol(symbol, Offset(midpointX, railY - 20.dp.toPx()), 24.dp.toPx())
                    }
                }
            }
        }
        if (!isTransitioning) drawIntoCanvas { canvas ->
            val native = canvas.nativeCanvas
            val label = view.selectedInstant.atZone(view.zone).format(
                DateTimeFormatter.ofPattern("h:mm a", Locale.US),
            )
            val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.rgb(255, 240, 201)
                textAlign = Paint.Align.CENTER
                textSize = 12.dp.toPx()
                isFakeBoldText = true
            }
            val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.argb(224, 26, 42, 57)
            }
            val badgeWidth = 66.dp.toPx()
            val badgeHeight = 22.dp.toPx()
            val badgeTop = h - badgeHeight - 2.dp.toPx()
            native.drawRoundRect(
                playhead.toFloat() - badgeWidth / 2f, badgeTop,
                playhead.toFloat() + badgeWidth / 2f, badgeTop + badgeHeight,
                11.dp.toPx(), 11.dp.toPx(), badgePaint,
            )
            native.drawText(label, playhead.toFloat(), badgeTop + 15.dp.toPx(), textPaint)
        }
        }
        Canvas(Modifier.matchParentSize().graphicsLayer { alpha = animation }) {
            drawFixedCatalogHourlyTimeline(view, entryNotice, rtl, drawSelectedCue = !isTransitioning)
        }
        if (isTransitioning) {
            Canvas(Modifier.matchParentSize()) {
                val w = size.width
                val h = size.height
                val bounds = InstantTimeAxis.localDayBounds(
                    view.selectedInstant.atZone(view.zone).toLocalDate(), view.zone,
                )
                val fixedX = FixedLocalDayAxis.xForInstant(view.selectedInstant, bounds, w.toDouble())
                val fixedScreenX = fixedX.toFloat()
                val targetX = if (rtl) w - fixedScreenX else fixedScreenX
                val selectorX = w / 2f + (targetX - w / 2f) * animation
                val badgeWidth = 70.dp.toPx()
                val badgeHeight = 21.dp.toPx()
                val badgeLeft = (selectorX - badgeWidth / 2f).coerceIn(0f, (w - badgeWidth).coerceAtLeast(0f))
                val badgeTop = h - badgeHeight - 2.dp.toPx()
                drawLine(
                    Color(0xFFFFD27E), Offset(selectorX, 36.dp.toPx()),
                    Offset(selectorX, badgeTop - 2.dp.toPx()), 1.5.dp.toPx(),
                )
                drawIntoCanvas { canvas ->
                    val native = canvas.nativeCanvas
                    val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = android.graphics.Color.argb(232, 26, 42, 57)
                    }
                    val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = android.graphics.Color.rgb(255, 240, 201)
                        textAlign = Paint.Align.CENTER
                        textSize = 11.dp.toPx()
                        isFakeBoldText = true
                    }
                    native.drawRoundRect(
                        badgeLeft, badgeTop, badgeLeft + badgeWidth, badgeTop + badgeHeight,
                        10.dp.toPx(), 10.dp.toPx(), badgePaint,
                    )
                    val label = view.selectedInstant.atZone(view.zone).format(
                        DateTimeFormatter.ofPattern("h:mm a", Locale.US),
                    )
                    native.drawText(label, badgeLeft + badgeWidth / 2f, badgeTop + 14.dp.toPx(), textPaint)
                }
            }
        }
    }
}

private fun hourlyEntryNoticeText(
    entry: CatalogHourlyEntrySelection,
    zone: java.time.ZoneId,
): String? {
    val selectedTime = entry.instant.atZone(zone)
        .format(DateTimeFormatter.ofPattern("h:mm a", Locale.US))
    val requestedTime = entry.requestedInstant.atZone(zone)
        .format(DateTimeFormatter.ofPattern("h:mm a", Locale.US))
    return when (entry.notice) {
        null -> null
        CatalogHourlyEntryNotice.COVERAGE_CLAMPED ->
            "$requestedTime outside coverage · showing $selectedTime"
        CatalogHourlyEntryNotice.OUT_OF_WINDOW_FALLBACK -> {
            val selectedDate = entry.instant.atZone(zone)
                .format(DateTimeFormatter.ofPattern("EEE, MMM d", Locale.US))
            "Outside coverage · showing $selectedDate, $selectedTime"
        }
        CatalogHourlyEntryNotice.NO_IN_CATALOG_TARGET_TIME ->
            "No in-window current-time match · showing earliest: $selectedTime"
    }
}

private fun DrawScope.drawFixedCatalogHourlyTimeline(
    view: CatalogTimelineView,
    entryNotice: String?,
    rtl: Boolean,
    drawSelectedCue: Boolean = true,
) {
    val w = size.width
    val h = size.height
    val date = view.selectedInstant.atZone(view.zone).toLocalDate()
    val bounds = InstantTimeAxis.localDayBounds(date, view.zone)
    val railY = 82.dp.toPx()
    val stroke = 1.dp.toPx()
    val selectedDay = view.days.firstOrNull { it.date == date }
    val ticks = FixedLocalDayAxis.hourlyTicks(date, view.zone)
    val ambiguousRows = ticks.filter { it.ambiguous }
        .groupBy { it.localDateTime }
        .values
        .flatMap { repeated -> repeated.sortedBy { it.instant }.mapIndexed { index, tick -> tick.instant to index } }
        .toMap()
    val screenX: (Double) -> Float = { logical -> (if (rtl) w - logical else logical).toFloat() }
    val axisX: (Instant) -> Float = { instant ->
        screenX(FixedLocalDayAxis.xForInstant(instant, bounds, w.toDouble()))
    }

    drawRect(Brush.verticalGradient(0f to Color.Transparent, 1f to Color(0xB7081628)))
    drawLine(Color(0x4DD7EBF7), Offset(0f, railY), Offset(w, railY), stroke)
    drawLine(Color(0x9AD7EBF7), Offset(screenX(0.0), railY - 12.dp.toPx()),
        Offset(screenX(0.0), railY + 12.dp.toPx()), stroke)
    drawLine(Color(0x9AD7EBF7), Offset(screenX(w.toDouble()), railY - 12.dp.toPx()),
        Offset(screenX(w.toDouble()), railY + 12.dp.toPx()), stroke)

    val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.rgb(244, 250, 255)
        textAlign = Paint.Align.CENTER
        textSize = 15.dp.toPx()
        isFakeBoldText = true
    }
    drawIntoCanvas { canvas ->
        val header = date.format(DateTimeFormatter.ofPattern("EEEE, MMM d", Locale.US)).uppercase(Locale.US)
        canvas.nativeCanvas.drawText(header, w / 2f, 18.dp.toPx(), headerPaint)
        entryNotice?.let { notice ->
            val noticePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.rgb(255, 220, 160)
                textAlign = Paint.Align.CENTER
                textSize = 10.dp.toPx()
            }
            canvas.nativeCanvas.drawText(notice, w / 2f, 32.dp.toPx(), noticePaint)
        }
    }

    val hourPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.argb(225, 238, 247, 255)
        textAlign = Paint.Align.CENTER
        textSize = 10.dp.toPx()
    }
    ticks.forEach { tick ->
        val x = axisX(tick.instant)
        val major = tick.localDateTime.hour % 3 == 0 || tick.ambiguous
        drawLine(
            Color.White.copy(alpha = if (major) .78f else .42f),
            Offset(x, railY - if (major) 9.dp.toPx() else 3.dp.toPx()),
            Offset(x, railY + if (major) 10.dp.toPx() else 5.dp.toPx()),
            stroke,
        )
        if (major) {
            val label = if (tick.ambiguous) {
                tick.instant.atZone(view.zone).format(DateTimeFormatter.ofPattern("h a z", Locale.US))
            } else {
                when (tick.localDateTime.hour) {
                    0 -> "12 AM"
                    12 -> "12 PM"
                    else -> "${tick.localDateTime.hour % 12} ${if (tick.localDateTime.hour < 12) "AM" else "PM"}"
                }
            }
            val row = ambiguousRows[tick.instant] ?: 0
            val baseline = (railY + (18 + row * 14).dp.toPx())
            val labelWidth = hourPaint.measureText(label)
            if (x - labelWidth / 2f >= 0f && x + labelWidth / 2f <= w) {
                drawIntoCanvas { canvas -> canvas.nativeCanvas.drawText(label, x, baseline, hourPaint) }
            }
        }
    }

    selectedDay?.hourlyEventMarkers?.forEachIndexed { index, marker ->
        val x = axisX(marker.time)
        val lane = index % 2
        val centerY = (49 + lane * 18).dp.toPx()
        drawFixedDayWeatherMarker(x, centerY, railY, marker.symbolId, 16.dp.toPx(), stroke)
    }

    if (drawSelectedCue) {
        val selectedX = axisX(view.selectedInstant)
        val badgeWidth = 70.dp.toPx()
        val badgeHeight = 21.dp.toPx()
        val badgeLeft = (selectedX - badgeWidth / 2f).coerceIn(0f, (w - badgeWidth).coerceAtLeast(0f))
        val badgeTop = h - badgeHeight - 2.dp.toPx()
        drawLine(Color(0xFFFFD27E), Offset(selectedX, 36.dp.toPx()), Offset(selectedX, badgeTop - 2.dp.toPx()), 1.5.dp.toPx())
        drawIntoCanvas { canvas ->
            val native = canvas.nativeCanvas
            val label = view.selectedInstant.atZone(view.zone).format(
                DateTimeFormatter.ofPattern("h:mm a", Locale.US),
            )
            val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.rgb(255, 240, 201)
                textAlign = Paint.Align.CENTER
                textSize = 11.dp.toPx()
                isFakeBoldText = true
            }
            val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.argb(232, 26, 42, 57)
            }
            native.drawRoundRect(
                badgeLeft, badgeTop, badgeLeft + badgeWidth, badgeTop + badgeHeight,
                10.dp.toPx(), 10.dp.toPx(), badgePaint,
            )
            native.drawText(label, badgeLeft + badgeWidth / 2f, badgeTop + 14.dp.toPx(), textPaint)
        }
    }
}

/** Keep an edge-time tether on its true axis coordinate while keeping the glyph fully visible. */
internal fun DrawScope.drawFixedDayWeatherMarker(
    markerX: Float,
    centerY: Float,
    railY: Float,
    symbolId: com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolId,
    symbolSizePx: Float,
    strokePx: Float,
) {
    val radius = symbolSizePx / 2f
    val iconCenterX = if (size.width >= symbolSizePx) {
        markerX.coerceIn(radius, size.width - radius)
    } else size.width / 2f
    val stemStartY = centerY + radius
    if (iconCenterX != markerX) {
        drawLine(Color(0x99FFD27E), Offset(markerX, stemStartY), Offset(iconCenterX, stemStartY), strokePx)
    }
    drawLine(Color(0x99FFD27E), Offset(markerX, stemStartY), Offset(markerX, railY - 2.dp.toPx()), strokePx)
    drawWeatherSymbol(symbolId, Offset(iconCenterX, centerY), symbolSizePx)
}

private fun dailyNowBounds(
    now: Instant,
    view: CatalogTimelineView,
    selected: Instant,
    viewportWidth: Double,
    pixelsPerSecond: Double,
    rtl: Boolean,
): Pair<Float, Float>? {
    if (viewportWidth <= 0.0 || pixelsPerSecond <= 0.0) return null
    val day = InstantTimeAxis.localDayBounds(now.atZone(view.zone).toLocalDate(), view.zone)
    val projectedStart = InstantTimeAxis.xForInstantUnbounded(
        day.startInclusive, selected, viewportWidth / 2.0, pixelsPerSecond,
    )
    val projectedEnd = InstantTimeAxis.xForInstantUnbounded(
        day.endExclusive, selected, viewportWidth / 2.0, pixelsPerSecond,
    )
    val pinned = InstantTimeAxis.pinIntervalToViewport(projectedStart, projectedEnd, viewportWidth)
    val left = if (rtl) viewportWidth - pinned.second else pinned.first
    val right = if (rtl) viewportWidth - pinned.first else pinned.second
    return left.toFloat() to right.toFloat()
}

private const val TIMELINE_DOUBLE_TAP_TIMEOUT_MILLIS = 300L

@Composable
private fun CatalogForecastBrowser(
    view: CatalogTimelineView,
    precision: Boolean,
    onSelect: (Instant) -> Unit,
    onSetPrecision: (Boolean) -> Unit,
    onDismiss: () -> Unit,
) {
    val day = view.selectedInstant.atZone(view.zone).toLocalDate()
    val selectedDay = view.days.indexOfFirst { it.date == day }.coerceAtLeast(0)
    val rows = if (precision) view.days[selectedDay].hours else emptyList()
    val selectedHour = rows.indexOfFirst { it.instant == view.selectedInstant }.coerceAtLeast(0)
    val listState = rememberLazyListState()
    LaunchedEffect(precision, selectedDay, selectedHour) {
        listState.scrollToItem(if (precision) selectedHour else selectedDay)
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (precision) "Hourly facts" else "Daily forecasts") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("${view.meaning} · ${view.product} · ${view.source} · ${view.status}")
                Text("Selected ${view.selectedTimeLabel}; fact sample ${view.factTimeLabel ?: "unavailable"}")
                view.error?.let { Text("Load or refresh error: $it") }
                TextButton(onClick = { onSetPrecision(!precision) }) {
                    Text(if (precision) "Browse dates" else "Browse fact times")
                }
                LazyColumn(Modifier.fillMaxWidth().heightIn(max = 440.dp), state = listState) {
                    if (precision) {
                        items(rows, key = { it.instant.toString() }) { row ->
                            Column(Modifier.fillMaxWidth().selectable(
                                selected = row.instant == view.selectedInstant,
                                role = Role.RadioButton,
                                onClick = { onSelect(row.instant) },
                            ).padding(vertical = 8.dp)) {
                                Text(row.label, fontWeight = FontWeight.Medium)
                                Text(row.details)
                            }
                        }
                        if (rows.isEmpty()) item { Text("No fact times for this date") }
                    } else {
                        items(view.days, key = { it.date.toString() }) { row ->
                            Column(Modifier.fillMaxWidth().selectable(
                                selected = row.date == day,
                                role = Role.RadioButton,
                                onClick = { onSelect(row.overviewInstant) },
                            ).padding(vertical = 8.dp)) {
                                Text(row.label, fontWeight = FontWeight.Medium)
                                Text(row.details)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Done") } },
    )
}
