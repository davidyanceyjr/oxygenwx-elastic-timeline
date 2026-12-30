package com.oxygen.weather.timeline

import android.os.Bundle
import android.content.pm.ApplicationInfo
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.produceState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oxygen.weather.timeline.data.SkyCondition
import com.oxygen.weather.timeline.data.PrecipitationType
import com.oxygen.weather.timeline.data.SampleForecast
import com.oxygen.weather.timeline.presentation.ForecastProjection
import com.oxygen.weather.timeline.presentation.SkyFrame
import com.oxygen.weather.timeline.presentation.atmosphere.AtmosphereInput
import com.oxygen.weather.timeline.presentation.atmosphere.AtmospherePreview
import com.oxygen.weather.timeline.ui.AtmosphericScene
import com.oxygen.weather.timeline.ui.TimeLabScreen
import com.oxygen.weather.timeline.ui.CatalogTimeLabScreen
import com.oxygen.weather.timeline.ui.CatalogStartupSummary
import com.oxygen.weather.timeline.ui.LocationSelectorController
import com.oxygen.weather.timeline.ui.LocationSelectorPanel
import com.oxygen.weather.timeline.presentation.CatalogTimelinePresenter
import com.oxygen.weather.timeline.presentation.scene.FirstCityCanopyAsset
import com.oxygen.weather.timeline.presentation.SavedLocationRailTemperatureProjection
import com.oxygen.weather.timeline.data.catalog.CatalogStorageDatabase
import com.oxygen.weather.timeline.data.catalog.CatalogStorageNamespace
import com.oxygen.weather.timeline.data.catalog.StoredCatalogResult
import com.oxygen.weather.timeline.data.catalog.SavedLocationRepository
import com.oxygen.weather.timeline.data.catalog.PlaceSearcher
import com.oxygen.weather.timeline.ui.RepositoryLocationSelectorStore
import com.oxygen.weather.timeline.data.openmeteo.OpenMeteoPlaceSearcher
import androidx.room.Room
import androidx.lifecycle.lifecycleScope
import java.time.Clock
import com.oxygen.weather.timeline.data.catalog.CatalogActivationCoordinator
import com.oxygen.weather.timeline.data.catalog.ActiveCatalogSelection
import com.oxygen.weather.timeline.data.catalog.CatalogOrigin
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.LocationId
import com.oxygen.weather.timeline.data.catalog.SavedLocationListResult
import com.oxygen.weather.timeline.data.catalog.CatalogActivationState
import com.oxygen.weather.timeline.data.catalog.CatalogDatasetStorage
import com.oxygen.weather.timeline.data.catalog.RecordedCatalogCodec
import com.oxygen.weather.timeline.data.catalog.CatalogSourceRegistry
import com.oxygen.weather.timeline.data.catalog.SimulatedCatalogSource
import com.oxygen.weather.timeline.data.catalog.RecordedCatalogSource
import com.oxygen.weather.timeline.data.catalog.LiveCatalogRepository
import com.oxygen.weather.timeline.data.openmeteo.OpenMeteoCatalogSource
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalog
import com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleaseGateway
import com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleaseState
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.collect
import android.content.Intent
import java.util.concurrent.atomic.AtomicLong
import java.security.MessageDigest
import org.json.JSONObject
import com.oxygen.weather.timeline.ui.ReleaseWorldObservation
import com.oxygen.weather.timeline.ui.ReleaseWorldObservationLedger
import com.oxygen.weather.timeline.ui.WorldPackCandidateLoader

/** Successor OxygenWX activity; separate from the deprecated application's Home pager. */
class MainActivity : ComponentActivity(), ActivityVariantDelegate.Host {
    private lateinit var catalogDatabase: CatalogStorageDatabase
    override lateinit var savedLocations: SavedLocationRepository
        private set
    override lateinit var activationCoordinator: CatalogActivationCoordinator
        private set
    override val activity get() = this
    override val activityScope get() = lifecycleScope
    override val debugStorageWriteAttempts: Long? get() = debugStorageWriteCounter?.get()
    private var variantDelegate: ActivityVariantDelegate? = null
    private var sessionMenuVisible by mutableStateOf(false)
    private var closeLocationSelectorAction: (() -> Unit)? = null
    private var pendingForegroundUpdate: LocationId? = null
    private var pendingForegroundLoadingObserved = false
    private var pendingForegroundError by mutableStateOf<String?>(null)
    private var themeCatalogEntries by mutableStateOf(
        InstalledThemeCatalog.query(InstalledThemeCatalog.BUNDLED_FREE_ROLE_METADATA, emptyList()),
    )
    private var selectedInstalledThemeId by mutableStateOf<String?>(null)
    private var run3WorldProofMode by mutableStateOf<String?>(null)
    private var debugCoordinatorRequestCount: AtomicLong? = null
    private var debugSourceLoadCount: AtomicLong? = null
    private var debugStorageWriteCounter: AtomicLong? = null
    private var debugPayloadDigestGeneration: Long? = null
    private var debugPayloadDigest: String? = null
    private var approvedWorldReleaseGateway: ApprovedWorldReleaseGateway? = null
    private var approvedWorldReleaseState by mutableStateOf(ApprovedWorldReleaseState())
    private var approvedWorldDocumentPicker: ActivityResultLauncher<Array<String>>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        selectedInstalledThemeId = getSharedPreferences(
            SELECTED_THEME_PREFERENCES,
            android.content.Context.MODE_PRIVATE,
        ).getString(SELECTED_THEME_PACK_ID, null)
        val isDebuggable = applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0
        if (!isDebuggable) {
            val gateway = ApprovedWorldReleaseGateway.process(applicationContext)
            approvedWorldReleaseGateway = gateway
            approvedWorldReleaseState = gateway.state.value
            var lastImportSequence = gateway.state.value.importSequence
            gateway.restoreEligibleCatalog()
            lifecycleScope.launch {
                gateway.state.collect { releaseState ->
                    approvedWorldReleaseState = releaseState
                    themeCatalogEntries = releaseState.catalogEntries
                    if (releaseState.importSequence > lastImportSequence) {
                        lastImportSequence = releaseState.importSequence
                        recordReleaseWorldObservation(
                            ReleaseWorldObservation(
                                event = if (releaseState.importResult?.accepted == true) "import-complete:accepted"
                                    else "import-complete:rejected",
                                packId = releaseState.importResult?.packId,
                                contentIdentity = releaseState.importResult?.contentIdentity,
                                committedPackId = selectedInstalledThemeId,
                            ),
                        )
                    }
                }
            }
            approvedWorldDocumentPicker = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
                if (uri == null) {
                    recordReleaseWorldObservation(ReleaseWorldObservation(event = "import-picker-cancelled"))
                } else if (gateway.importApproved(uri)) {
                    recordReleaseWorldObservation(ReleaseWorldObservation(event = "import-requested"))
                } else {
                    recordReleaseWorldObservation(
                        ReleaseWorldObservation(event = "import-rejected:operation-already-active"),
                    )
                }
            }
        }
        debugCoordinatorRequestCount = if (isDebuggable) AtomicLong() else null
        debugSourceLoadCount = if (isDebuggable) AtomicLong() else null
        debugStorageWriteCounter = if (isDebuggable) DEBUG_STORAGE_WRITE_ATTEMPTS else null
        variantDelegate = ActivityVariantDelegate.load(classLoader)
        catalogDatabase = Room.databaseBuilder(
            applicationContext,
            CatalogStorageDatabase::class.java,
            "oxygen-time-lab-catalog.db",
        ).addMigrations(
            CatalogStorageDatabase.MIGRATION_1_2,
            CatalogStorageDatabase.MIGRATION_2_3,
            CatalogStorageDatabase.MIGRATION_3_4,
        ).build()
        savedLocations = SavedLocationRepository(catalogDatabase)
        val selectorStore = RepositoryLocationSelectorStore(savedLocations)
        val catalogStorage = CatalogDatasetStorage(catalogDatabase.datasets()).also { storage ->
            storage.onSaveAttempt = {
                if (isDebuggable) debugStorageWriteCounter?.incrementAndGet()
                else ReleaseWorldObservationLedger.recordCatalogStorageSaveAttempt()
            }
        }
        val catalogSources = CatalogSourceRegistry(listOf(
            OpenMeteoCatalogSource(),
            SimulatedCatalogSource(),
            RecordedCatalogSource(null),
        ), onSourceLoad = { _ ->
            if (isDebuggable) debugSourceLoadCount?.incrementAndGet()
            else ReleaseWorldObservationLedger.recordSourceLoadAttempt()
        })
        val clock = Clock.systemUTC()
        val liveCatalogRepository = LiveCatalogRepository(catalogSources, catalogStorage, clock)
        var lastDebugProbeSignature: String? = null
        activationCoordinator = CatalogActivationCoordinator(
            scope = lifecycleScope,
            savedLocations = savedLocations,
            storage = catalogStorage,
            liveRepository = liveCatalogRepository,
            sources = catalogSources,
            clock = clock,
            onRequestStarted = if (isDebuggable) ({
                debugCoordinatorRequestCount?.incrementAndGet()
            }) else null,
        )
            lifecycleScope.launch {
                activationCoordinator.state.collect { state ->
                    variantDelegate?.onCatalogActivationState(this@MainActivity, state)
                    val activeForProbe = state.active
                    val probeSignature = activeForProbe?.let {
                        "${it.viewGeneration}:${it.selectedInstant}:${it.delivery}"
                    }
                    if (isDebuggable && activeForProbe != null && probeSignature != lastDebugProbeSignature) {
                        lastDebugProbeSignature = probeSignature
                        android.util.Log.i("OX19WorldProbe", org.json.JSONObject()
                            .put("event", "catalogActivationState")
                            .put("processId", android.os.Process.myPid())
                            .put("locationId", activeForProbe.location.id.value)
                            .put("origin", activeForProbe.origin.name)
                            .put("datasetId", activeForProbe.datasetId.value)
                            .put("delivery", activeForProbe.delivery.name)
                            .put("storedAt", activeForProbe.storedAt?.toString())
                            .put("selectedInstant", activeForProbe.selectedInstant.toString())
                            .put("viewGeneration", activeForProbe.viewGeneration)
                            .put("storedPayloadSha256", activeForProbe.storedPayloadSha256)
                            .put("recordingPayloadSha256", debugCatalogPayloadSha256(activeForProbe))
                            .put("coordinatorRequests", debugCoordinatorRequestCount?.get())
                            .put("sourceLoadCalls", debugSourceLoadCount?.get())
                            .put("storageWriteAttempts", debugStorageWriteCounter?.get())
                            .toString())
                    }
                    val waitingFor = pendingForegroundUpdate
                if (waitingFor != null && state.selectedLocation?.id == waitingFor) {
                    if (state.loading) pendingForegroundLoadingObserved = true
                    else if (pendingForegroundLoadingObserved) {
                        pendingForegroundUpdate = null
                        pendingForegroundLoadingObserved = false
                        val active = state.active?.takeIf {
                            it.location.id == waitingFor && it.origin == CatalogOrigin.LIVE && state.lastError == null
                        }
                        if (active != null) {
                            pendingForegroundError = null
                            closeLocationSelectorAction?.invoke()
                            lifecycleScope.launch {
                                val locations = savedLocations.list() as? SavedLocationListResult.Locations ?: return@launch
                                locations.values.asSequence().filter { it.location.id != waitingFor }.forEach { saved ->
                                    val id = saved.location.id
                                    val version = savedLocations.backgroundUpdateVersion(id)
                                    try {
                                        savedLocations.updateSavedLocationIfCurrent(id, version) { location ->
                                            liveCatalogRepository.load(location, DatasetId("forecast-28d"))
                                        }
                                    } catch (cancelled: kotlinx.coroutines.CancellationException) {
                                        throw cancelled
                                    } catch (_: Exception) {
                                        // Each location update is best effort; its previous catalog remains available.
                                    }
                                }
                            }
                        } else pendingForegroundError = state.lastError ?: "Forecast unavailable."
                    }
                }
            }
        }
        if (variantDelegate?.onMainActivityCreated(this, intent) != true) restoreStartupCatalog()
        val placeSearcher = if (isDebuggable && intent.getBooleanExtra(EXTRA_LOCATION_FIXTURE_SEARCH, false)) {
            variantDelegate?.createFixturePlaceSearcher(this) ?: OpenMeteoPlaceSearcher()
        } else OpenMeteoPlaceSearcher()
        val openLocationSelector = isDebuggable && intent.getBooleanExtra(EXTRA_LOCATION_SELECTOR, false)
        val debugCanopyAsset = if (isDebuggable) when (intent.getStringExtra(EXTRA_OX39_CANOPY_ASSET)) {
            "baseline" -> FirstCityCanopyAsset.BASELINE
            "olive" -> FirstCityCanopyAsset.OLIVE
            else -> null
        } else null
        val forceSg2NullWeather = isDebuggable && intent.getBooleanExtra(EXTRA_SG2_NULL_WEATHER, false)
        val forceSg2MissingOptionalLayer = isDebuggable && intent.getBooleanExtra(EXTRA_SG2_MISSING_OPTIONAL_LAYER, false)
        val showSnowPreview = isDebuggable && intent.getBooleanExtra(EXTRA_PREVIEW_SNOW, false)
        val showStormPreview = isDebuggable && intent.getBooleanExtra(EXTRA_ATM6_STORM, false)
        val showClearNightPreview = isDebuggable && intent.getBooleanExtra(EXTRA_ATM6_CLEAR_NIGHT, false)
        val debugSelectedHour = if (isDebuggable) {
            intent.getStringExtra(EXTRA_ATM6_HOUR)?.toDoubleOrNull()
                ?.takeIf { it.isFinite() && it in 0.0..SampleForecast.hours.lastIndex.toDouble() }
        } else null
        val effectPreview = if (showStormPreview) {
            AtmospherePreview.ILLUSTRATIVE_STORM
        } else if (showClearNightPreview) {
            AtmospherePreview.ILLUSTRATIVE_CLEAR_NIGHT
        } else if (isDebuggable) {
            when (intent.getStringExtra(EXTRA_ATM5_PREVIEW)) {
                "haze" -> AtmospherePreview.ILLUSTRATIVE_HAZE
                "turbulence" -> AtmospherePreview.ILLUSTRATIVE_TURBULENCE
                "combined" -> AtmospherePreview.ILLUSTRATIVE_HAZE_AND_TURBULENCE
                else -> AtmospherePreview.NONE
            }
        } else AtmospherePreview.NONE
        val effectPreviewHour = if (isDebuggable) {
            intent.getStringExtra(EXTRA_ATM5_HOUR)?.toDoubleOrNull()
                ?.takeIf { it.isFinite() && it in 0.0..SampleForecast.hours.lastIndex.toDouble() }
        } else null
        val previewHour = if (isDebuggable && intent.hasExtra(EXTRA_PREVIEW_HOUR)) {
            intent.getIntExtra(EXTRA_PREVIEW_HOUR, -1).takeIf { it in SampleForecast.hours.indices }
        } else null
        setContent {
            val activation by activationCoordinator.state.collectAsState()
            var catalogHourlyMode by rememberSaveable { mutableStateOf(false) }
            val active = activation.active
            val matchingActive = active?.takeIf { it.location == activation.selectedLocation }
            val presenter by produceState<CatalogTimelinePresenter?>(null, matchingActive?.viewGeneration) {
                // Retain the last prepared presenter while a matching replacement is built.
                val selection = matchingActive
                value = if (selection == null) {
                    null
                } else withContext(Dispatchers.Default) {
                    CatalogTimelinePresenter(selection)
                }
            }
            val currentPresenter = presenter
            val preparedSelection = currentPresenter?.selection
            val presentationSelection = matchingActive?.takeIf { requested ->
                preparedSelection?.let { prepared ->
                    prepared.location == requested.location &&
                        prepared.datasetId == requested.datasetId &&
                        prepared.origin == requested.origin &&
                        prepared.replayRecordingId == requested.replayRecordingId
                } == true
            }
            val presentationActivation = if (presentationSelection != null) {
                activation.copy(active = presentationSelection.copy(
                    recording = requireNotNull(preparedSelection).recording,
                ))
            } else activation
            var catalogLocationSelectorOpen by remember { mutableStateOf(openLocationSelector) }
            var locationSelectorFocusSearch by remember { mutableStateOf(false) }
            closeLocationSelectorAction = {
                catalogLocationSelectorOpen = false
                locationSelectorFocusSearch = false
            }
            val selectorScope = rememberCoroutineScope()
            val catalogSelector = remember(placeSearcher, selectorStore, selectorScope) {
                LocationSelectorController(selectorScope, placeSearcher, selectorStore,
                    onSearchSubmission = { variantDelegate?.onSearchSubmission(this@MainActivity, it) == true },
                    beforeSelection = { variantDelegate?.beforeOrdinaryAction(this@MainActivity) },
                    onSelectionCompleted = {
                        catalogLocationSelectorOpen = false
                        locationSelectorFocusSearch = false
                    },
                    onTransientView = { location, name, displayLabel, population ->
                        lifecycleScope.launch {
                            variantDelegate?.beforeOrdinaryAction(this@MainActivity)
                            pendingForegroundUpdate = null
                            pendingForegroundLoadingObserved = false
                            pendingForegroundError = null
                            val result = activationCoordinator.requestTransientLive(
                                location, name, displayLabel, population,
                            ).await()
                            if (result is com.oxygen.weather.timeline.data.catalog.DebugActivationResult.Success) {
                                catalogLocationSelectorOpen = false
                                locationSelectorFocusSearch = false
                            }
                        }
                    },
                    preserveSubmittedSetWhileEditing = true,
                    resetSearchAfterResultSelection = true,
                    onCommittedSelection = { selected ->
                        pendingForegroundUpdate = selected.location.id
                        pendingForegroundLoadingObserved = false
                        pendingForegroundError = null
                        activationCoordinator.committedLocationSelection(
                            selected.location,
                            selected.candidate.name,
                            selected.candidate.sceneDisplayLabel,
                            selected.candidate.population,
                        )
                    },
                )
            }
            val fixturePreview = isDebuggable && (showStormPreview || showClearNightPreview ||
                debugSelectedHour != null || effectPreview != AtmospherePreview.NONE ||
                effectPreviewHour != null)
            CompositionLocalProvider(LocalAppClock provides AppClock.clock) {
                MaterialTheme {
                    when {
                        showSnowPreview -> SyntheticSnowPreview()
                        previewHour != null -> FixturePrecipitationPreview(previewHour)
                        fixturePreview -> TimeLabScreen(
                            effectPreview = effectPreview,
                            initialSelectedHour = debugSelectedHour
                                ?: if (showStormPreview) 0.0
                                else if (showClearNightPreview) 48.0
                                else effectPreviewHour ?: 36.0,
                            initialPrecisionMode = showStormPreview || showClearNightPreview || debugSelectedHour != null,
                            placeSearcher = placeSearcher,
                            locationStore = selectorStore,
                            onCommittedLocationSelection = { activationCoordinator.committedLocationSelection(it.location) },
                            openLocationSelectorOnLaunch = openLocationSelector,
                            showDebugLocationLauncher = isDebuggable,
                        )
                        matchingActive != null && currentPresenter != null && presentationSelection != null -> run {
                            val basePresentation = currentPresenter.scenePresentation(presentationActivation)
                            val variantPresentation = variantDelegate?.catalogScenePresentation(
                                this@MainActivity, matchingActive, basePresentation,
                            ) ?: basePresentation
                            val scenePresentation = if (forceSg2NullWeather) variantPresentation.copy(
                                timeline = variantPresentation.timeline.copy(scene = null),
                            ) else variantPresentation
                            val treatmentPresentation = debugCanopyAsset?.let { asset ->
                                scenePresentation.copy(
                                    composition = scenePresentation.composition.copy(canopyAsset = asset),
                                )
                            } ?: scenePresentation
                            CatalogTimeLabScreen(
                            presentation = treatmentPresentation,
                            debugRun3WorldProofMode = if (isDebuggable) run3WorldProofMode else null,
                            hourlyMode = catalogHourlyMode,
                            onHourlyModeChange = { catalogHourlyMode = it },
                            onSelectInstant = activationCoordinator::selectInstant,
                            onReturnToNow = {
                                activationCoordinator.selectInstant(
                                    if (matchingActive.origin == CatalogOrigin.LIVE) clock.instant()
                                    else matchingActive.recording.catalog.asOf,
                                    matchingActive.viewGeneration,
                                )
                            },
                            onBrowseCatalogs = if (isDebuggable) {
                                { variantDelegate?.openCatalogPicker(this@MainActivity) }
                            } else null,
                            onChooseLocation = {
                                locationSelectorFocusSearch = false
                                catalogLocationSelectorOpen = true
                            },
                            onSearchForLocation = {
                                locationSelectorFocusSearch = true
                                catalogLocationSelectorOpen = true
                            },
                            onRefresh = { lifecycleScope.launch {
                                variantDelegate?.beforeOrdinaryAction(this@MainActivity)
                                pendingForegroundUpdate = if (activationCoordinator.isTransientSelection()) null
                                    else activationCoordinator.state.value.selectedLocation?.id
                                pendingForegroundLoadingObserved = false
                                pendingForegroundError = null
                                activationCoordinator.refreshCurrent()
                            } },
                            omitOptionalCityLayers = forceSg2MissingOptionalLayer,
                            diagnosticOverlay = if (isDebuggable) ({
                                variantDelegate?.MainScreenOverlay(this@MainActivity, scenePresentation.diagnostics)
                            }) else null,
                            onWorldObservation = if (isDebuggable) ({ event ->
                                val active = activationCoordinator.state.value.active
                                val catalog = active?.recording?.catalog
                                val selectedLocalDate = active?.let {
                                    it.selectedInstant.atZone(it.location.timeZone).toLocalDate()
                                }
                                val selectedProduct = catalog?.productSegments?.firstOrNull { segment ->
                                    selectedLocalDate != null && selectedLocalDate >= segment.startDateInclusive &&
                                        selectedLocalDate < segment.endDateExclusive
                                }
                                android.util.Log.i("OX19WorldProbe", "event=$event location=${active?.location?.id} " +
                                    "origin=${active?.origin} dataset=${active?.datasetId} replay=${active?.replayRecordingId} " +
                                    "coordinates=${active?.location?.coordinates} zone=${active?.location?.timeZone} " +
                                "asOf=${catalog?.asOf} provenance=${catalog?.provenance} " +
                                "productSegment=$selectedProduct delivery=${active?.delivery} storedAt=${active?.storedAt} " +
                                "storedPayloadSha256=${active?.storedPayloadSha256} " +
                                "recordingPayloadSha256=${debugCatalogPayloadSha256(active)} " +
                                    "generation=${active?.viewGeneration} selectedInstant=${active?.selectedInstant} " +
                                    "coordinatorRequests=${debugCoordinatorRequestCount?.get()} " +
                                    "sourceLoadCalls=${debugSourceLoadCount?.get()} " +
                                    "storageWriteAttempts=${debugStorageWriteCounter?.get()}")
                            }) else null,
                            worldControlBelowDebugBanner = isDebuggable &&
                                matchingActive.origin != CatalogOrigin.LIVE,
                            themeCatalogEntries = if (isDebuggable) themeCatalogEntries
                                else approvedWorldReleaseState.catalogEntries,
                            resolveInstalledScenePack = if (isDebuggable) {
                                { entry -> variantDelegate?.resolveInstalledScenePack(this@MainActivity, entry) }
                            } else null,
                            worldPackCandidateEntry = if (isDebuggable) {
                                variantDelegate?.worldPackCandidateEntry(this@MainActivity)
                            } else null,
                            resolveWorldPackCandidateMultiPlane = if (isDebuggable) {
                                { entry -> variantDelegate?.resolveWorldPackCandidateMultiPlane(this@MainActivity, entry) }
                            } else null,
                            selectedInstalledThemeId = if (!isDebuggable || debugCanopyAsset == null) {
                                selectedInstalledThemeId
                            } else null,
                            onInstalledThemeSelectionChanged = if (!isDebuggable || debugCanopyAsset == null) {
                                { packId -> persistInstalledThemeSelection(packId) }
                            } else null,
                            releaseCatalogReady = !isDebuggable && approvedWorldReleaseState.initialized,
                            releaseImportInProgress = !isDebuggable && approvedWorldReleaseState.importInProgress,
                            releaseImportStatus = if (isDebuggable) null else approvedWorldReleaseState.importMessage,
                            onRequestApprovedWorldImport = if (isDebuggable) null else ({
                                approvedWorldDocumentPicker?.launch(
                                    arrayOf("application/zip", "application/octet-stream"),
                                )
                            }),
                            onReleaseObservation = if (isDebuggable) null else ::recordReleaseWorldObservation,
                            approvedWorldReleaseGateway = if (isDebuggable) null else approvedWorldReleaseGateway,
                        ) }
                        matchingActive != null -> CatalogStartupSummary(
                            active = matchingActive,
                            locationLabel = activation.selectedLocationDisplayLabel
                                ?: activation.selectedLocationName
                                ?: matchingActive.location.id.value,
                            updating = activation.loading,
                            onChooseLocation = { catalogLocationSelectorOpen = true },
                        )
                        else -> Box(Modifier.fillMaxSize().background(Color(0xFF11263D))) {
                            Column(
                                Modifier.align(Alignment.Center).padding(25.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text("OXYGEN  /  TIME LAB", color = Color.White)
                                Text(
                                    when {
                                        activation.loading -> "Loading forecast…"
                                        activation.lastError != null -> activation.lastError ?: "Forecast unavailable"
                                        else -> "No active forecast catalog"
                                    },
                                    color = Color.White,
                                )
                                activation.selectedLocationName?.let { Text(it, color = Color.White) }
                                TextButton(
                                    onClick = { catalogLocationSelectorOpen = true },
                                    colors = ButtonDefaults.textButtonColors(contentColor = Color.White),
                                ) {
                                    Text("Choose location")
                                }
                        if (activation.selectedLocation != null && !activation.loading) {
                            TextButton(onClick = { lifecycleScope.launch {
                                variantDelegate?.beforeOrdinaryAction(this@MainActivity)
                                pendingForegroundUpdate = if (activationCoordinator.isTransientSelection()) null
                                    else activationCoordinator.state.value.selectedLocation?.id
                                pendingForegroundLoadingObserved = false
                                pendingForegroundError = null
                                activationCoordinator.refreshCurrent()
                                    } }) {
                                        Text("Retry forecast", color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                    if (!fixturePreview && catalogLocationSelectorOpen) {
                        LocationSelectorPanel(
                            controller = catalogSelector,
                            focusSearchOnOpen = locationSelectorFocusSearch,
                            selectedInstant = matchingActive?.selectedInstant,
                            currentLocationName = activation.selectedLocationName,
                            forecastError = pendingForegroundError,
                            onRetryForecast = {
                                lifecycleScope.launch {
                                    val selectedId = activationCoordinator.state.value.selectedLocation?.id
                                    if (selectedId != null) {
                                        variantDelegate?.beforeOrdinaryAction(this@MainActivity)
                                        pendingForegroundUpdate = selectedId
                                        pendingForegroundLoadingObserved = false
                                        pendingForegroundError = null
                                        activationCoordinator.refreshCurrent()
                                    }
                                }
                            },
                            loadSavedTemperature = { saved, selectedInstant ->
                                val stored = catalogStorage.load(
                                    saved.location,
                                    CatalogStorageNamespace.LIVE,
                                    DatasetId("forecast-28d"),
                                )
                                val recording = (stored as? StoredCatalogResult.Found)?.recording
                                SavedLocationRailTemperatureProjection.project(
                                    saved.location,
                                    recording,
                                    selectedInstant,
                                )
                            },
                            onDismiss = {
                                catalogLocationSelectorOpen = false
                                locationSelectorFocusSearch = false
                            },
                        )
                    }
                    if (sessionMenuVisible) variantDelegate?.DebugSessionMenu(this@MainActivity)
                }
            }
        }
    }

    override fun restoreStartupCatalog() = activationCoordinator.restoreStartup()

    private fun debugCatalogPayloadSha256(active: ActiveCatalogSelection?): String? {
        if (active == null || active.origin != CatalogOrigin.LIVE) {
            debugPayloadDigestGeneration = null
            debugPayloadDigest = null
            return null
        }
        active.storedPayloadSha256?.let { return it }
        if (debugPayloadDigestGeneration != active.viewGeneration) {
            val bytes = try {
                RecordedCatalogCodec.encode(active.recording)
            } catch (_: Exception) {
                null
            }
            debugPayloadDigest = bytes?.let {
                MessageDigest.getInstance("SHA-256").digest(it)
                    .joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }
            }
            debugPayloadDigestGeneration = active.viewGeneration
        }
        return debugPayloadDigest
    }

    private fun recordReleaseWorldObservation(observation: ReleaseWorldObservation) {
        if (applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0) return
        val isWindDebrisSceneTrace = observation.event == "wind-debris-selected-time"
        val active = if (::activationCoordinator.isInitialized) activationCoordinator.state.value.active else null
        val savedPackId = getSharedPreferences(
            SELECTED_THEME_PREFERENCES,
            android.content.Context.MODE_PRIVATE,
        ).getString(SELECTED_THEME_PACK_ID, null)
        val admission = WorldPackCandidateLoader.admissionSnapshot()
        val json = JSONObject()
            .put("processId", android.os.Process.myPid())
            .put("eventSequence", ReleaseWorldObservationLedger.nextEventId())
            .put("requestSequence", ReleaseWorldObservationLedger.currentRequestSequence())
            .put("requestId", observation.requestId ?: JSONObject.NULL)
            .put("event", observation.event)
            .put("requestedPackId", observation.requestedPackId ?: JSONObject.NULL)
            .put("pendingPackId", observation.pendingPackId ?: JSONObject.NULL)
            .put("packId", observation.packId ?: JSONObject.NULL)
            .put("contentIdentity", observation.contentIdentity ?: JSONObject.NULL)
            .put("savedPackId", savedPackId ?: JSONObject.NULL)
            .put("committedPackId", observation.committedPackId ?: JSONObject.NULL)
            .put("selectedInstant", observation.sceneSelectedInstant ?: active?.selectedInstant?.toString() ?: JSONObject.NULL)
            .put("windPairActive", observation.windPairActive ?: JSONObject.NULL)
            .put("windPairStart", observation.windPairStart ?: JSONObject.NULL)
            .put("windPairEnd", observation.windPairEnd ?: JSONObject.NULL)
            .put("windSpeedKph", observation.windSpeedKph ?: JSONObject.NULL)
            .put("windFromDegrees", observation.windFromDegrees ?: JSONObject.NULL)
            .put("windDisplacementXViewportLengths", observation.windDisplacementXViewportLengths ?: JSONObject.NULL)
            .put("windDisplacementYViewportLengths", observation.windDisplacementYViewportLengths ?: JSONObject.NULL)
            .put("sceneViewportWidthPx", observation.sceneViewportWidthPx ?: JSONObject.NULL)
            .put("sceneViewportHeightPx", observation.sceneViewportHeightPx ?: JSONObject.NULL)
            .put("windSpriteAssetCount", observation.windSpriteAssetCount ?: JSONObject.NULL)
            .put("windSpriteInstanceCount", observation.windSpriteInstanceCount ?: JSONObject.NULL)
            .put("locationId", if (isWindDebrisSceneTrace) JSONObject.NULL else active?.location?.id?.value ?: JSONObject.NULL)
            .put("catalogOrigin", if (isWindDebrisSceneTrace) JSONObject.NULL else active?.origin?.name ?: JSONObject.NULL)
            .put("datasetId", if (isWindDebrisSceneTrace) JSONObject.NULL else active?.datasetId?.value ?: JSONObject.NULL)
            .put("catalogRevisionId", if (isWindDebrisSceneTrace) JSONObject.NULL else active?.replayRecordingId ?: active?.storedPayloadSha256 ?: JSONObject.NULL)
            .put("storedPayloadSha256", if (isWindDebrisSceneTrace) JSONObject.NULL else active?.storedPayloadSha256 ?: JSONObject.NULL)
            .put("liveCandidateSlots", admission.liveCandidateSlots)
            .put("retainedDecodedBytes", admission.retainedDecodedBytes)
            .put("decodeInFlight", admission.decodeInFlight)
            .put("sourceLoadCalls", ReleaseWorldObservationLedger.sourceLoadCalls())
            .put("catalogStorageSaveAttempts", ReleaseWorldObservationLedger.catalogStorageSaveAttempts())
        android.util.Log.i("OXReleaseWorld", json.toString())
    }

    override fun publishThemeCatalog(entries: List<InstalledThemeCatalogEntry>) {
        themeCatalogEntries = entries
    }

    private fun persistInstalledThemeSelection(packId: String?) {
        val preferences = getSharedPreferences(
            SELECTED_THEME_PREFERENCES,
            android.content.Context.MODE_PRIVATE,
        )
        preferences.edit().apply {
            if (packId == null) remove(SELECTED_THEME_PACK_ID)
            else putString(SELECTED_THEME_PACK_ID, packId)
        }.apply()
        selectedInstalledThemeId = packId
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        val handledByVariant = variantDelegate?.onMainActivityNewIntent(this, intent) == true
        if (!handledByVariant && applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0 &&
            intent.getBooleanExtra(EXTRA_LOCATION_SELECTOR, false)) recreate()
    }

    override fun setDebugSessionMenuVisible(visible: Boolean) {
        sessionMenuVisible = visible
    }

    override fun setDebugRun3WorldProofMode(mode: String?) {
        run3WorldProofMode = mode
    }

    override fun closeLocationSelector() {
        closeLocationSelectorAction?.invoke()
    }

    override fun onDestroy() {
        if (::catalogDatabase.isInitialized) catalogDatabase.close()
        super.onDestroy()
    }
}

private val DEBUG_STORAGE_WRITE_ATTEMPTS = AtomicLong()

private const val EXTRA_PREVIEW_SNOW = "preview_snow"
private const val EXTRA_PREVIEW_HOUR = "preview_hour"
private const val EXTRA_ATM5_PREVIEW = "atm5_preview"
private const val EXTRA_ATM5_HOUR = "atm5_hour"
private const val EXTRA_ATM6_STORM = "atm6_storm"
private const val EXTRA_ATM6_CLEAR_NIGHT = "atm6_clear_night"
private const val EXTRA_ATM6_HOUR = "atm6_hour"
private const val EXTRA_LOCATION_SELECTOR = "location_selector"
private const val EXTRA_LOCATION_FIXTURE_SEARCH = "location_fixture_search"
private const val EXTRA_OX39_CANOPY_ASSET = "ox39_canopy_asset"
private const val EXTRA_SG2_NULL_WEATHER = "sg2_null_weather"
private const val EXTRA_SG2_MISSING_OPTIONAL_LAYER = "sg2_missing_optional_layer"
internal const val SELECTED_THEME_PREFERENCES = "selected_installed_theme"
internal const val SELECTED_THEME_PACK_ID = "selected_pack_id"
@androidx.compose.runtime.Composable
private fun FixturePrecipitationPreview(hourOffset: Int) {
    val view = ForecastProjection.fromHourOffset(hourOffset.toDouble(), precision = true)
    val amountLabel = when (val amount = view.sky.precipitationAmount) {
        is com.oxygen.weather.timeline.data.PrecipitationAmount.RainLiquidMm -> " · ${amount.value} MM"
        is com.oxygen.weather.timeline.data.PrecipitationAmount.SnowDepthCm -> " · ${amount.value} CM SNOW"
        null -> " · AMOUNT UNKNOWN"
    }
    val input = AtmosphereInput(
        sky = view.sky,
        precisionMode = true,
        localHour = hourOffset % 24.0,
        selectedHour = hourOffset.toDouble(),
    )
    Box(Modifier.fillMaxSize()) {
        AtmosphericScene(input = input)
        Text(
            text = "ILLUSTRATIVE ${view.conditionsLabel.uppercase()} · ${view.precipitationPercent}% CHANCE$amountLabel",
            modifier = Modifier.align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp, vertical = 32.dp)
                .background(Color(0xDD102237))
                .padding(horizontal = 18.dp, vertical = 12.dp),
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = .5.sp,
            textAlign = TextAlign.Center,
        )
    }
}

@androidx.compose.runtime.Composable
private fun SyntheticSnowPreview() {
    val input = AtmosphereInput(
        sky = SkyFrame(
            condition = SkyCondition.CLOUDY,
            baseSkyCondition = SkyCondition.CLOUDY,
            precipitationType = PrecipitationType.NONE,
            precipitationAmount = null,
            temperatureC = 2.0,
            cloudPercent = 70.0,
            precipitationChancePercent = 0.0,
            windKph = 0.0,
        ),
        precisionMode = false,
        localHour = 15.0,
        preview = AtmospherePreview.SYNTHETIC_SNOW,
    )
    Box(Modifier.fillMaxSize()) {
        AtmosphericScene(input = input)
        Text(
            text = "SYNTHETIC SNOW PREVIEW",
            modifier = Modifier.align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp, vertical = 32.dp)
                .background(Color(0xDD102237))
                .padding(horizontal = 18.dp, vertical = 12.dp),
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.sp,
            textAlign = TextAlign.Center,
        )
    }
}
