package com.oxygen.weather.timeline.data.debug

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.oxygen.weather.timeline.MainActivity
import com.oxygen.weather.timeline.data.catalog.CatalogActivationRequest
import com.oxygen.weather.timeline.data.catalog.CatalogField
import com.oxygen.weather.timeline.data.catalog.CatalogDatasetStorage
import com.oxygen.weather.timeline.data.catalog.CatalogLoadRequest
import com.oxygen.weather.timeline.data.catalog.CatalogLoadResult
import com.oxygen.weather.timeline.data.catalog.CatalogOrigin
import com.oxygen.weather.timeline.data.catalog.CatalogRecording
import com.oxygen.weather.timeline.data.catalog.RecordedCatalogCodec
import com.oxygen.weather.timeline.data.catalog.CatalogStorageDatabase
import com.oxygen.weather.timeline.data.catalog.CatalogStorageNamespace
import com.oxygen.weather.timeline.data.catalog.CatalogLocation
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import com.oxygen.weather.timeline.data.catalog.WeatherCondition
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.SavedLocation
import com.oxygen.weather.timeline.data.catalog.SavedLocationListResult
import com.oxygen.weather.timeline.data.catalog.SavedLocationRepository
import com.oxygen.weather.timeline.data.catalog.SimulatedCatalogSource
import com.oxygen.weather.timeline.data.catalog.StoredCatalogResult
import java.time.Instant
import java.time.Duration
import java.time.format.DateTimeFormatter
import java.security.MessageDigest
import kotlinx.coroutines.launch
import kotlinx.coroutines.Job

/** Debug-only chooser for canonical location catalogs. It never owns activation state. */
class DebugCatalogActivity : ComponentActivity() {
    private lateinit var database: CatalogStorageDatabase
    private lateinit var locations: SavedLocationRepository
    private lateinit var storage: CatalogDatasetStorage

    private var saved by mutableStateOf<List<SavedLocation>>(emptyList())
    private var loadError by mutableStateOf<String?>(null)
    private var replayIds by mutableStateOf<List<String>>(emptyList())
    private var fixtureStatus by mutableStateOf("Preparing Chicago replay fixture…")
    private var fixtureReady by mutableStateOf(false)
    private var skyFixtureReady by mutableStateOf(false)
    private var skyFixtureLocationId by mutableStateOf<com.oxygen.weather.timeline.data.catalog.LocationId?>(null)
    private var rainIceFixtureReady by mutableStateOf(false)
    private var rainIceFixtureLocationId by mutableStateOf<com.oxygen.weather.timeline.data.catalog.LocationId?>(null)
    private var snowMixedFixtureReady by mutableStateOf(false)
    private var snowMixedFixtureLocationId by mutableStateOf<com.oxygen.weather.timeline.data.catalog.LocationId?>(null)
    private var visibilityWindFixtureReady by mutableStateOf(false)
    private var visibilityWindFixtureLocationId by mutableStateOf<com.oxygen.weather.timeline.data.catalog.LocationId?>(null)
    private var stormFallbackFixtureReady by mutableStateOf(false)
    private var stormFallbackFixtureLocationId by mutableStateOf<com.oxygen.weather.timeline.data.catalog.LocationId?>(null)
    private var unavailableFixtureReady by mutableStateOf(false)
    private var unavailableFixtureLocationId by mutableStateOf<com.oxygen.weather.timeline.data.catalog.LocationId?>(null)
    private var additionalEventsFixtureReady by mutableStateOf(false)
    private var additionalEventsFixtureLocationId by mutableStateOf<com.oxygen.weather.timeline.data.catalog.LocationId?>(null)
    private var ox05ReviewLoading by mutableStateOf(false)
    private var ox05ReviewStatus by mutableStateOf("Fixed synthetic Chicago review fixture")
    private var showAuthoredLibrary by mutableStateOf(false)
    private var authoredPreviewError by mutableStateOf<String?>(null)
    private var reloadJob: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!intent.getBooleanExtra(EXTRA_DEBUG_SESSION, false)) {
            finish()
            return
        }
        showAuthoredLibrary = intent.getBooleanExtra(EXTRA_OPEN_AUTHORED_LIBRARY, false)
        authoredPreviewError = intent.getStringExtra(EXTRA_AUTHORED_PREVIEW_ERROR)
        database = sharedStorageDatabase(applicationContext)
        locations = SavedLocationRepository(database)
        storage = CatalogDatasetStorage(database.datasets())
        reloadLocations()
        setContent { CatalogPickerScreen() }
    }

    override fun onResume() {
        super.onResume()
        if (::locations.isInitialized) reloadLocations()
    }

    override fun onDestroy() {
        reloadJob?.cancel()
        super.onDestroy()
    }

    private suspend fun prepareChicagoReplay(location: CatalogLocation) {
        val id = DatasetId(CHICAGO_REPLAY_ID)
        val fixedAsOf = Instant.parse(CHICAGO_REPLAY_AS_OF)
        fun valid(recording: com.oxygen.weather.timeline.data.catalog.CatalogRecording) =
            recording.catalog.location == location && recording.catalog.datasetId == id &&
                recording.catalog.asOf == fixedAsOf && recording.catalog.provenance.origin == CatalogOrigin.SIMULATED

        val existing = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        val retained = (existing as? StoredCatalogResult.Found)?.recording?.takeIf(::valid)
        if (retained == null) {
            fixtureStatus = "Generating deterministic Chicago replay…"
            val result = SimulatedCatalogSource().load(CatalogLoadRequest(location, id, fixedAsOf))
            val recording = when (result) {
                is CatalogLoadResult.Success -> com.oxygen.weather.timeline.data.catalog.CatalogRecording(
                    result.catalog, result.expectedSupport, result.dailyExpectedSupport)
                is CatalogLoadResult.Partial -> com.oxygen.weather.timeline.data.catalog.CatalogRecording(
                    result.catalog, result.expectedSupport, result.dailyExpectedSupport)
                else -> error("The deterministic SIMULATED source returned no usable Chicago catalog")
            }
            check(valid(recording)) { "The deterministic Chicago catalog did not match its fixed identity" }
            storage.save(CatalogStorageNamespace.REPLAY, recording)
        }
        val reloaded = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        check(reloaded is StoredCatalogResult.Found && valid(reloaded.recording)) {
            "The stored Chicago replay failed canonical payload validation"
        }
        val history = storage.history(location.id, CatalogStorageNamespace.REPLAY)
        check(history.any { it.datasetId == id.value }) { "The Chicago replay is missing from REPLAY history" }
        replayIds = history.map { it.datasetId }.distinct().sorted()
        fixtureReady = true
        fixtureStatus = "Chicago replay ready · captured SIMULATED · $CHICAGO_REPLAY_AS_OF"
    }

    private suspend fun prepareSg4GapReplay(location: CatalogLocation) {
        val id = DatasetId(SG4_GAP_REPLAY_ID)
        val asOf = Instant.parse(CHICAGO_REPLAY_AS_OF)
        val existing = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        if (existing !is StoredCatalogResult.Found || existing.recording.catalog.asOf != asOf) {
            storage.save(CatalogStorageNamespace.REPLAY,
                sg4GapRecording(CatalogLoadRequest(location, id, asOf)))
        }
        replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
            .map { it.datasetId }.distinct().sorted()
    }

    private suspend fun prepareSg11SkyReplay(location: CatalogLocation) {
        val id = DatasetId(SG11_SKY_REPLAY_ID)
        val existing = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        val current = (existing as? StoredCatalogResult.Found)?.recording
        if (current == null || current.catalog.asOf != DebugSg11SkyCatalogFixture.asOf ||
            current.catalog.facts.count { it.events.isNotEmpty() } != DebugSg11SkyCatalogFixture.ids.size) {
            storage.save(CatalogStorageNamespace.REPLAY, DebugSg11SkyCatalogFixture.recording(location))
        }
        val reloaded = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        check(reloaded is StoredCatalogResult.Found &&
            reloaded.recording.catalog.facts.count { it.events.isNotEmpty() } == DebugSg11SkyCatalogFixture.ids.size)
        skyFixtureReady = true
        skyFixtureLocationId = location.id
        replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
            .map { it.datasetId }.distinct().sorted()
    }

    private suspend fun prepareSg11RainIceReplay(location: CatalogLocation) {
        val id = DatasetId(SG11_RAIN_ICE_REPLAY_ID)
        fun matches(recording: CatalogRecording): Boolean {
            val date = DebugSg11RainIceCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
            return DebugSg11RainIceCatalogFixture.ids.indices.all { index ->
                val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                recording.catalog.facts.firstOrNull { it.validTime == instant }?.let { fact ->
                    fact.events == listOf(DebugSg11RainIceCatalogFixture.expectedEvents[index]) &&
                        fact.primaryEventIndex == 0 && WeatherCondition.RAIN in fact.conditions
                } == true
            }
        }
        val existing = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        val current = (existing as? StoredCatalogResult.Found)?.recording
        if (current == null || current.catalog.asOf != DebugSg11RainIceCatalogFixture.asOf || !matches(current)) {
            storage.save(CatalogStorageNamespace.REPLAY, DebugSg11RainIceCatalogFixture.recording(location))
        }
        val reloaded = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        check(reloaded is StoredCatalogResult.Found && matches(reloaded.recording)) {
            "The Rain and ice recording did not preserve its typed facts through version-5 reload"
        }
        rainIceFixtureReady = true
        rainIceFixtureLocationId = location.id
        replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
            .map { it.datasetId }.distinct().sorted()
    }

    private suspend fun prepareSg11SnowMixedReplay(location: CatalogLocation) {
        val id = DatasetId(SG11_SNOW_MIXED_REPLAY_ID)
        fun matches(recording: CatalogRecording): Boolean {
            val date = DebugSg11SnowMixedCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
            return DebugSg11SnowMixedCatalogFixture.ids.indices.all { index ->
                val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                recording.catalog.facts.firstOrNull { it.validTime == instant }?.let { fact ->
                    fact.events == listOf(DebugSg11SnowMixedCatalogFixture.expectedEvents[index]) &&
                        fact.primaryEventIndex == 0 && WeatherCondition.SNOW in fact.conditions
                } == true
            }
        }
        val existing = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        val current = (existing as? StoredCatalogResult.Found)?.recording
        if (current == null || current.catalog.asOf != DebugSg11SnowMixedCatalogFixture.asOf || !matches(current)) {
            storage.save(CatalogStorageNamespace.REPLAY, DebugSg11SnowMixedCatalogFixture.recording(location))
        }
        val reloaded = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        check(reloaded is StoredCatalogResult.Found && matches(reloaded.recording)) {
            "The Snow and mixed precipitation recording did not preserve its typed facts through version-5 reload"
        }
        snowMixedFixtureReady = true
        snowMixedFixtureLocationId = location.id
        replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
            .map { it.datasetId }.distinct().sorted()
    }

    private suspend fun prepareSg11VisibilityWindReplay(location: CatalogLocation) {
        val id = DatasetId(SG11_VISIBILITY_WIND_REPLAY_ID)
        fun matches(recording: CatalogRecording): Boolean {
            val date = DebugSg11VisibilityWindCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
            return DebugSg11VisibilityWindCatalogFixture.ids.indices.all { index ->
                val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                recording.catalog.facts.firstOrNull { it.validTime == instant }?.let { fact ->
                    fact.events == listOf(DebugSg11VisibilityWindCatalogFixture.expectedEvents[index]) &&
                        fact.primaryEventIndex == 0 &&
                        (index != 1 || fact.visibilityKm == DebugSg11VisibilityWindCatalogFixture.COMPARISON_VISIBILITY_KM)
                } == true
            } && run {
                val visibilityInstants = setOf(
                    date.atTime(DebugSg11VisibilityWindCatalogFixture.FOG_HOUR, 0).atZone(location.timeZone).toInstant(),
                    date.atTime(DebugSg11VisibilityWindCatalogFixture.NEUTRAL_VISIBILITY_HOUR, 0).atZone(location.timeZone).toInstant(),
                )
                val support = recording.expectedSupport[date]?.get(CatalogField.VISIBILITY_KM) as? ExpectedFieldSupport.Points
                val neutralFact = recording.catalog.facts.firstOrNull {
                    it.validTime == date.atTime(DebugSg11VisibilityWindCatalogFixture.NEUTRAL_VISIBILITY_HOUR, 0)
                        .atZone(location.timeZone).toInstant()
                }
                support?.instants?.containsAll(visibilityInstants) == true && visibilityInstants.all { instant ->
                    recording.catalog.facts.firstOrNull { it.validTime == instant }?.visibilityKm ==
                        DebugSg11VisibilityWindCatalogFixture.COMPARISON_VISIBILITY_KM
                } && neutralFact?.events?.isEmpty() == true
            }
        }
        val existing = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        val current = (existing as? StoredCatalogResult.Found)?.recording
        if (current == null || current.catalog.asOf != DebugSg11VisibilityWindCatalogFixture.asOf || !matches(current)) {
            storage.save(CatalogStorageNamespace.REPLAY, DebugSg11VisibilityWindCatalogFixture.recording(location))
        }
        val reloaded = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        check(reloaded is StoredCatalogResult.Found && matches(reloaded.recording)) {
            "The Visibility and wind recording did not preserve its typed facts through version-5 reload"
        }
        visibilityWindFixtureReady = true
        visibilityWindFixtureLocationId = location.id
        replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
            .map { it.datasetId }.distinct().sorted()
    }

    private suspend fun prepareSg11StormFallbackReplay(location: CatalogLocation) {
        val id = DatasetId(SG11_STORM_FALLBACK_REPLAY_ID)
        fun matches(recording: CatalogRecording): Boolean {
            val date = DebugSg11StormFallbackCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
            val stormStatesMatch = DebugSg11StormFallbackCatalogFixture.ids.indices.all { index ->
                val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                recording.catalog.facts.firstOrNull { it.validTime == instant }?.let { fact ->
                    fact.events == listOf(DebugSg11StormFallbackCatalogFixture.expectedEvents[index]) &&
                        fact.primaryEventIndex == 0 && WeatherCondition.STORM in fact.conditions &&
                        WeatherCondition.RAIN !in fact.conditions
                } == true
            }
            val handoffMatches = (0..1).all { offset ->
                val time = date.atTime(8 + DebugSg11StormFallbackCatalogFixture.handoffIndex + offset, 0)
                    .atZone(location.timeZone).toInstant()
                recording.catalog.facts.firstOrNull { it.validTime == time }?.let { fact ->
                    fact.events == listOf(DebugSg11StormFallbackCatalogFixture.handoffEvent) &&
                        fact.primaryEventIndex == 0 && fact.conditions == setOf(WeatherCondition.PARTLY_CLOUDY)
                } == true
            }
            return stormStatesMatch && handoffMatches
        }
        val existing = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        val current = (existing as? StoredCatalogResult.Found)?.recording
        if (current == null || current.catalog.asOf != DebugSg11StormFallbackCatalogFixture.asOf || !matches(current)) {
            storage.save(CatalogStorageNamespace.REPLAY, DebugSg11StormFallbackCatalogFixture.recording(location))
        }
        val reloaded = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        check(reloaded is StoredCatalogResult.Found && matches(reloaded.recording)) {
            "The Storm and fallback recording did not preserve its typed facts through version-5 reload"
        }
        stormFallbackFixtureReady = true
        stormFallbackFixtureLocationId = location.id
        replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
            .map { it.datasetId }.distinct().sorted()
    }

    private suspend fun prepareOx01fUnavailableReplay(location: CatalogLocation) {
        val id = DatasetId(OX01F_UNAVAILABLE_REPLAY_ID)
        fun matches(recording: CatalogRecording): Boolean {
            val date = DebugSg11StormFallbackCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
            val time = date.atTime(8 + DebugSg11StormFallbackCatalogFixture.handoffIndex, 0)
                .atZone(location.timeZone).toInstant()
            return recording.catalog.facts.firstOrNull { it.validTime == time }?.let { fact ->
                fact.events.isEmpty() && fact.primaryEventIndex == null && fact.conditions.isEmpty()
            } == true
        }
        val existing = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        val current = (existing as? StoredCatalogResult.Found)?.recording
        if (current == null || current.catalog.asOf != DebugSg11StormFallbackCatalogFixture.asOf || !matches(current)) {
            storage.save(CatalogStorageNamespace.REPLAY,
                DebugSg11StormFallbackCatalogFixture.unavailableRecording(location))
        }
        val reloaded = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        check(reloaded is StoredCatalogResult.Found && matches(reloaded.recording)) {
            "The OX-01f unavailable diagnostic did not preserve its empty condition through reload"
        }
        unavailableFixtureReady = true
        unavailableFixtureLocationId = location.id
        replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
            .map { it.datasetId }.distinct().sorted()
    }

    private suspend fun prepareSg11AdditionalEventsReplay(location: CatalogLocation) {
        val id = DatasetId(SG11_ADDITIONAL_EVENTS_REPLAY_ID)
        fun matches(recording: CatalogRecording): Boolean {
            val date = DebugSg11AdditionalEventsCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
            return DebugSg11AdditionalEventsCatalogFixture.ids.indices.all { index ->
                val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                recording.catalog.facts.firstOrNull { it.validTime == instant }?.let { fact ->
                    fact.events == listOf(DebugSg11AdditionalEventsCatalogFixture.expectedEvents[index]) &&
                        fact.primaryEventIndex == 0 && fact.conditions.isEmpty()
                } == true
            }
        }
        val existing = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        val current = (existing as? StoredCatalogResult.Found)?.recording
        if (current == null || current.catalog.asOf != DebugSg11AdditionalEventsCatalogFixture.asOf || !matches(current)) {
            storage.save(CatalogStorageNamespace.REPLAY, DebugSg11AdditionalEventsCatalogFixture.recording(location))
        }
        val reloaded = storage.load(location, CatalogStorageNamespace.REPLAY, id)
        check(reloaded is StoredCatalogResult.Found && matches(reloaded.recording)) {
            "The Additional events recording did not preserve canonical-only typed facts through version-5 reload"
        }
        additionalEventsFixtureReady = true
        additionalEventsFixtureLocationId = location.id
        replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
            .map { it.datasetId }.distinct().sorted()
    }

    private fun reloadLocations() {
        reloadJob?.cancel()
        reloadJob = lifecycleScope.launch {
            when (val result = locations.list()) {
                is SavedLocationListResult.Locations -> {
                    saved = result.values
                    loadError = if (result.values.isEmpty())
                        "No saved locations. Add Chicago and Miami with the existing location selector." else null
                    result.values.firstOrNull(::isChicago)?.let {
                        prepareChicagoReplay(it.location)
                        prepareParkWindDebrisReplay(it.location)
                    }
                    result.values.firstOrNull()?.let {
                        prepareSg4GapReplay(it.location)
                        prepareSg11SkyReplay(it.location)
                        prepareSg11RainIceReplay(it.location)
                        prepareSg11SnowMixedReplay(it.location)
                        prepareSg11VisibilityWindReplay(it.location)
                        prepareSg11StormFallbackReplay(it.location)
                        prepareOx01fUnavailableReplay(it.location)
                        prepareSg11AdditionalEventsReplay(it.location)
                        fixtureReady = true
                        fixtureStatus = "SG.4 canonical gap replay ready"
                    }
                }
                SavedLocationListResult.MalformedRecord -> loadError =
                    "A saved location is invalid. Repair it in the location selector."
            }
        }
    }

    private suspend fun prepareParkWindDebrisReplay(location: CatalogLocation) {
        val metadata = DebugAuthoredCatalogMetadataStore(
            getSharedPreferences("debug_authored_catalogs", MODE_PRIVATE),
        )
        val repository = DebugAuthoredCatalogRepository(storage, metadata)
        val simulated = storage.load(
            location,
            CatalogStorageNamespace.SIMULATED,
            DebugParkWindDebrisThresholdFixture.simulatedDatasetId,
        )
        when (simulated) {
            StoredCatalogResult.Missing -> repository.save(DebugParkWindDebrisThresholdFixture.definition(location))
            is StoredCatalogResult.Found -> check(DebugParkWindDebrisThresholdFixture.matches(
                simulated.recording,
                location,
                DebugParkWindDebrisThresholdFixture.simulatedDatasetId,
            ) && repository.reopen(location, DebugParkWindDebrisThresholdFixture.simulatedDatasetId) != null) {
                "The fixed Park wind SIMULATED fixture identity is already used by different data"
            }
            else -> error("The fixed Park wind SIMULATED fixture could not be read")
        }

        val replay = storage.load(
            location,
            CatalogStorageNamespace.REPLAY,
            DebugParkWindDebrisThresholdFixture.replayDatasetId,
        )
        when (replay) {
            StoredCatalogResult.Missing -> repository.captureReplay(
                location,
                DebugParkWindDebrisThresholdFixture.simulatedDatasetId,
                DebugParkWindDebrisThresholdFixture.replayDatasetId,
            )
            is StoredCatalogResult.Found -> check(DebugParkWindDebrisThresholdFixture.matches(
                replay.recording,
                location,
                DebugParkWindDebrisThresholdFixture.replayDatasetId,
            ) && repository.reopenReplay(location, DebugParkWindDebrisThresholdFixture.replayDatasetId) != null) {
                "The fixed Park wind REPLAY identity is already used by different data"
            }
            else -> error("The fixed Park wind REPLAY fixture could not be read")
        }

        val stored = storage.load(
            location,
            CatalogStorageNamespace.REPLAY,
            DebugParkWindDebrisThresholdFixture.replayDatasetId,
        )
        check(stored is StoredCatalogResult.Found && DebugParkWindDebrisThresholdFixture.matches(
            stored.recording,
            location,
            DebugParkWindDebrisThresholdFixture.replayDatasetId,
        )) { "The captured Park wind REPLAY failed validation after storage" }
        replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
            .map { it.datasetId }.distinct().sorted()
    }

    private fun isChicago(value: SavedLocation): Boolean = value.candidate.name.equals("Chicago", true) &&
        value.candidate.countryCode.equals("US", true)

    @androidx.compose.runtime.Composable
    private fun CatalogPickerScreen() {
        val relay by DebugCatalogRelay.state.collectAsState()
        var selectedLocation by remember(saved) { mutableStateOf(saved.firstOrNull()) }
        var selectedOrigin by remember { mutableStateOf(CatalogOrigin.SIMULATED) }
        var selectedReplay by remember(replayIds) { mutableStateOf(replayIds.singleOrNull()) }
        LaunchedEffect(selectedLocation?.location?.id) {
            val location = selectedLocation?.location ?: return@LaunchedEffect
            replayIds = storage.history(location.id, CatalogStorageNamespace.REPLAY)
                .map { it.datasetId }.distinct().sorted()
        }

        MaterialTheme {
            if (showAuthoredLibrary) {
                AuthoredCatalogLibrary(
                    activity = this,
                    locations = saved,
                    storage = storage,
                    initialPreviewError = authoredPreviewError,
                    onBack = {
                        showAuthoredLibrary = false
                        authoredPreviewError = null
                    },
                    onPreview = { location, origin, id -> routeSavedPreview(location, origin, id) },
                )
                return@MaterialTheme
            }
            Column(
                Modifier.fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .verticalScroll(rememberScrollState()).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("Debug dataset picker", style = MaterialTheme.typography.headlineSmall)
                OutlinedButton(onClick = { showAuthoredLibrary = true }) { Text("Catalog library and editor") }
                Text("Catalog activation and 28-date timeline review")
                OutlinedButton(
                    enabled = !ox05ReviewLoading && !relay.activation.loading,
                    onClick = { loadOx05ReviewFixture() },
                ) {
                    Text(if (ox05ReviewLoading) "Preparing OX-05 review fixture…" else "Load OX-05 review fixture")
                }
                Text(ox05ReviewStatus)
                val current = relay.activation.active
                if (current != null) Text(
                    "Active catalog: ${current.origin} · ${current.location.id.value} · ${current.datasetId.value} · " +
                        "${current.delivery}${current.freshness?.let { " · $it" } ?: ""}",
                )
                if (relay.activation.loading) Text("Catalog loading… prior valid catalog remains active.")
                relay.activation.lastError?.let { Text("Load failed · prior valid catalog kept · $it") }
                relay.requestError?.let { Text("Request rejected · no catalog load started · $it") }
                loadError?.let { Text(it) }

                Text("Location", style = MaterialTheme.typography.titleMedium)
                saved.forEach { location ->
                    val label = "${location.candidate.displayLabel} · ${location.location.timeZone.id}"
                    if (selectedLocation?.location?.id == location.location.id) Text("Selected · $label")
                    else OutlinedButton(onClick = { selectedLocation = location }) { Text(label) }
                }
                Row(
                    Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    CatalogOrigin.entries.forEach { origin ->
                        if (selectedOrigin == origin) Button(onClick = { selectedOrigin = origin }) { Text(origin.name) }
                        else OutlinedButton(onClick = { selectedOrigin = origin }) { Text(origin.name) }
                    }
                }
                when (selectedOrigin) {
                    CatalogOrigin.SIMULATED -> {
                        Text("SIMULATED · $SIMULATED_DATASET_ID · deterministic synthetic catalog")
                        val location = selectedLocation?.location
                        if (location != null) {
                            OutlinedButton(
                                enabled = !relay.activation.loading,
                                onClick = {
                                    val zone = location.timeZone
                                    val requested = Instant.now().atZone(zone).toLocalDate()
                                        .plusDays(16).atTime(12, 0).atZone(zone).toInstant()
                                    routeActivation(
                                        location, CatalogOrigin.SIMULATED, SIMULATED_DATASET_ID, requested,
                                    )
                                },
                            ) { Text("Verify full-window end clamp") }
                        }
                    }
                    CatalogOrigin.LIVE -> Text("LIVE · forecast-28d · force refresh selected location")
                    CatalogOrigin.REPLAY -> {
                        Text(fixtureStatus)
                        replayIds.forEach { id ->
                            val active = selectedReplay == id
                            if (active) Text("Selected recording · $id")
                            else OutlinedButton(onClick = { selectedReplay = id }) { Text(id) }
                        }
                        if (selectedReplay == SG4_GAP_REPLAY_ID) {
                            val zone = selectedLocation?.location?.timeZone
                            val rainDay = selectedLocation?.location?.let { location ->
                                sg4GapRainDate(CatalogLoadRequest(
                                    location = location,
                                    datasetId = DatasetId(SG4_GAP_REPLAY_ID),
                                    asOf = Instant.parse(CHICAGO_REPLAY_AS_OF),
                                ))
                            }
                            val zeroDay = zone?.let {
                                Instant.parse(CHICAGO_REPLAY_AS_OF).atZone(it).toLocalDate().plusDays(5)
                            }
                            if (zone != null && rainDay != null) {
                                Text("SG.4 exact-time inspection · ${rainDay}")
                                val inspectionTargets = buildList {
                                    if (zeroDay != null) add("$zeroDay 01:00 · explicit zero rain amount" to
                                        zeroDay.atTime(1, 0).atZone(zone).toInstant())
                                    addAll(listOf(
                                    "09:30:00 · tie uses earlier value" to rainDay.atTime(9, 30).atZone(zone).toInstant(),
                                    "09:30:00.001 · just after tie" to rainDay.atTime(9, 30).atZone(zone).toInstant().plusMillis(1),
                                    "19:30:00 · clear/rain tie" to rainDay.atTime(19, 30).atZone(zone).toInstant(),
                                    "19:30:00.001 · just after tie" to rainDay.atTime(19, 30).atZone(zone).toInstant().plusMillis(1),
                                    "20:00 · supplied rain point" to rainDay.atTime(20, 0).atZone(zone).toInstant(),
                                    "10:30 supported rain / 11:30 missing midpoint" to rainDay.atTime(11, 30).atZone(zone).toInstant(),
                                    "13:45 · interval-only rain" to rainDay.atTime(13, 45).atZone(zone).toInstant(),
                                    "14:30 · simultaneous rain/snow intervals" to rainDay.atTime(14, 30).atZone(zone).toInstant(),
                                    ))
                                }
                                inspectionTargets.forEach { (label, instant) ->
                                    OutlinedButton(
                                        enabled = !relay.activation.loading && selectedLocation != null,
                                        onClick = {
                                            selectedLocation?.location?.let {
                                                routeActivation(it, CatalogOrigin.REPLAY, SG4_GAP_REPLAY_ID, instant)
                                            }
                                        },
                                    ) { Text("Inspect $label") }
                                }
                            }
                        }
                        if (selectedReplay == SG11_SKY_REPLAY_ID && skyFixtureReady &&
                            selectedLocation?.location?.id == skyFixtureLocationId) {
                            val location = selectedLocation?.location
                            if (location != null) {
                                val date = DebugSg11SkyCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
                                DebugSg11SkyCatalogFixture.ids.forEachIndexed { index, id ->
                                    val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                                    OutlinedButton(onClick = {
                                        routeActivation(location, CatalogOrigin.REPLAY, SG11_SKY_REPLAY_ID, instant)
                                    }) { Text("Inspect ${id.name} · ${8 + index}:00") }
                                }
                            }
                        }
                        if (selectedReplay == SG11_RAIN_ICE_REPLAY_ID && rainIceFixtureReady &&
                            selectedLocation?.location?.id == rainIceFixtureLocationId) {
                            val location = selectedLocation?.location
                            if (location != null) {
                                val date = DebugSg11RainIceCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
                                DebugSg11RainIceCatalogFixture.ids.forEachIndexed { index, id ->
                                    val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                                    OutlinedButton(onClick = {
                                        routeActivation(location, CatalogOrigin.REPLAY, SG11_RAIN_ICE_REPLAY_ID, instant)
                                    }) { Text("Inspect ${id.name} · ${8 + index}:00") }
                                }
                            }
                        }
                        if (selectedReplay == SG11_SNOW_MIXED_REPLAY_ID && snowMixedFixtureReady &&
                            selectedLocation?.location?.id == snowMixedFixtureLocationId) {
                            val location = selectedLocation?.location
                            if (location != null) {
                                val date = DebugSg11SnowMixedCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
                                DebugSg11SnowMixedCatalogFixture.ids.forEachIndexed { index, id ->
                                    val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                                    OutlinedButton(onClick = {
                                        routeActivation(location, CatalogOrigin.REPLAY, SG11_SNOW_MIXED_REPLAY_ID, instant)
                                    }) { Text("Inspect ${id.name} · ${8 + index}:00") }
                                }
                            }
                        }
                        if (selectedReplay == SG11_VISIBILITY_WIND_REPLAY_ID && visibilityWindFixtureReady &&
                            selectedLocation?.location?.id == visibilityWindFixtureLocationId) {
                            val location = selectedLocation?.location
                            if (location != null) {
                                val date = DebugSg11VisibilityWindCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
                                DebugSg11VisibilityWindCatalogFixture.ids.forEachIndexed { index, id ->
                                    val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                                    OutlinedButton(onClick = {
                                        routeActivation(location, CatalogOrigin.REPLAY, SG11_VISIBILITY_WIND_REPLAY_ID, instant)
                                    }) { Text("Inspect ${id.name} · ${8 + index}:00") }
                                }
                            }
                        }
                        if (selectedReplay == SG11_STORM_FALLBACK_REPLAY_ID && stormFallbackFixtureReady &&
                            selectedLocation?.location?.id == stormFallbackFixtureLocationId) {
                            val location = selectedLocation?.location
                            if (location != null) {
                                val date = DebugSg11StormFallbackCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
                                DebugSg11StormFallbackCatalogFixture.ids.forEachIndexed { index, id ->
                                    val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                                    OutlinedButton(onClick = {
                                        routeActivation(location, CatalogOrigin.REPLAY, SG11_STORM_FALLBACK_REPLAY_ID, instant)
                                    }) { Text("Inspect ${id.name} · ${8 + index}:00") }
                                }
                                val handoffIndex = DebugSg11StormFallbackCatalogFixture.handoffIndex
                                (0..1).forEach { offset ->
                                    val instant = date.atTime(8 + handoffIndex + offset, 0)
                                        .atZone(location.timeZone).toInstant()
                                    OutlinedButton(onClick = {
                                        routeActivation(location, CatalogOrigin.REPLAY, SG11_STORM_FALLBACK_REPLAY_ID,
                                            instant)
                                    }) { Text("Inspect PARTLY_SUNNY_CLOUDY · ${8 + handoffIndex + offset}:00") }
                                }
                            }
                        }
                        if (selectedReplay == OX01F_UNAVAILABLE_REPLAY_ID && unavailableFixtureReady &&
                            selectedLocation?.location?.id == unavailableFixtureLocationId) {
                            val location = selectedLocation?.location
                            if (location != null) {
                                val date = DebugSg11StormFallbackCatalogFixture.asOf.atZone(location.timeZone).toLocalDate()
                                val hour = 8 + DebugSg11StormFallbackCatalogFixture.handoffIndex
                                val instant = date.atTime(hour, 0).atZone(location.timeZone).toInstant()
                                OutlinedButton(onClick = {
                                    routeActivation(location, CatalogOrigin.REPLAY, OX01F_UNAVAILABLE_REPLAY_ID, instant)
                                }) { Text("Inspect diagnostic CONDITION_UNAVAILABLE · $hour:00") }
                            }
                        }
                        if (selectedReplay == SG11_ADDITIONAL_EVENTS_REPLAY_ID && additionalEventsFixtureReady &&
                            selectedLocation?.location?.id == additionalEventsFixtureLocationId) {
                            val location = selectedLocation?.location
                            if (location != null) {
                                val date = DebugSg11AdditionalEventsCatalogFixture.asOf
                                    .atZone(location.timeZone).toLocalDate()
                                DebugSg11AdditionalEventsCatalogFixture.ids.forEachIndexed { index, id ->
                                    val instant = date.atTime(8 + index, 0).atZone(location.timeZone).toInstant()
                                    OutlinedButton(onClick = {
                                        routeActivation(location, CatalogOrigin.REPLAY,
                                            SG11_ADDITIONAL_EVENTS_REPLAY_ID, instant)
                                    }) { Text("Inspect ${id.name} · ${8 + index}:00") }
                                }
                            }
                        }
                    }
                }
                val liveSolarCatalog = relay.activation.active?.takeIf {
                    it.origin == CatalogOrigin.LIVE && it.datasetId.value == LIVE_DATASET_ID
                }
                val solarDay = liveSolarCatalog?.recording?.catalog?.dailySummaries?.firstOrNull {
                    it.sunriseInstant != null && it.sunsetInstant != null
                }
                if (liveSolarCatalog != null && solarDay != null) {
                    val zone = liveSolarCatalog.location.timeZone
                    val solarTimeFormat = DateTimeFormatter.ofPattern("h:mm a z")
                    val sunrise = requireNotNull(solarDay.sunriseInstant)
                    val sunset = requireNotNull(solarDay.sunsetInstant)
                    Text("LIVE solar source · ${liveSolarCatalog.recording.catalog.provenance.sourceId} · " +
                        "${solarDay.date} · sunrise ${sunrise.atZone(zone).format(solarTimeFormat)} · " +
                        "sunset ${sunset.atZone(zone).format(solarTimeFormat)}")
                    val solarTargets = listOf(
                        "45 min before sunrise" to sunrise.minusSeconds(45 * 60L),
                        "sunrise" to sunrise,
                        "45 min after sunrise" to sunrise.plusSeconds(45 * 60L),
                        "45 min before sunset" to sunset.minusSeconds(45 * 60L),
                        "sunset" to sunset,
                        "45 min after sunset" to sunset.plusSeconds(45 * 60L),
                    )
                    solarTargets.forEach { (label, instant) ->
                        OutlinedButton(
                            enabled = !relay.activation.loading,
                            onClick = {
                                val payloadSha256 = liveSolarCatalog.storedPayloadSha256
                                    ?: sha256(RecordedCatalogCodec.encode(liveSolarCatalog.recording))
                                routeExactSelection(
                                    liveSolarCatalog.location,
                                    LIVE_DATASET_ID,
                                    instant,
                                    liveSolarCatalog.recording.catalog.asOf,
                                    payloadSha256,
                                )
                            },
                        ) { Text("Inspect $label · ${instant.atZone(zone).format(solarTimeFormat)}") }
                    }
                }
                OutlinedButton(onClick = { openLocationSelector() }) { Text("Add or manage saved locations") }
                Button(
                    enabled = selectedLocation != null && !relay.activation.loading &&
                        (selectedOrigin != CatalogOrigin.REPLAY ||
                            (fixtureReady && selectedReplay != null && selectedReplay in replayIds)),
                    onClick = {
                        val location = selectedLocation ?: return@Button
                        val dataset = when (selectedOrigin) {
                            CatalogOrigin.LIVE -> LIVE_DATASET_ID
                            CatalogOrigin.SIMULATED -> SIMULATED_DATASET_ID
                            CatalogOrigin.REPLAY -> selectedReplay ?: return@Button
                        }
                        routeActivation(location.location, selectedOrigin, dataset)
                    },
                ) { Text(if (relay.activation.loading) "Loading catalog…" else "Load dataset") }
                Text("${fixtureStatus}")
                OutlinedButton(onClick = { openLegacyProfiles() }) { Text("Open legacy forecast profiles") }
                OutlinedButton(onClick = { finish() }) { Text("Open immersive timeline") }
                if (relay.requestError != null || relay.activation.lastError != null) {
                    OutlinedButton(onClick = { routePickerAgain() }) { Text("Retry or choose another dataset") }
                }
            }
        }
    }

    private fun routeActivation(
        location: CatalogLocation,
        origin: CatalogOrigin,
        dataset: String,
        selectedInstant: Instant? = null,
    ) {
        val request = Intent(this, MainActivity::class.java)
            .setAction(ACTION_ACTIVATE_CATALOG)
            .putExtra(EXTRA_VERSION, CONTRACT_VERSION)
            .putExtra(EXTRA_LOCATION_ID, location.id.value)
            .putExtra(EXTRA_ORIGIN, origin.name)
            .putExtra(EXTRA_DATASET_ID, dataset)
            .putExtra(EXTRA_FORCE_REFRESH, origin == CatalogOrigin.LIVE)
        if (origin == CatalogOrigin.REPLAY) request.putExtra(EXTRA_REPLAY_ID, dataset)
        if (selectedInstant != null) request.putExtra(EXTRA_SELECTED_INSTANT, selectedInstant.toString())
        request.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        startActivity(request)
        finish()
    }

    private fun routeExactSelection(
        location: CatalogLocation,
        dataset: String,
        instant: Instant,
        cacheAsOf: Instant,
        cachePayloadSha256: String,
    ) {
        startActivity(Intent(this, MainActivity::class.java)
            .setAction(ACTION_SELECT_CATALOG_INSTANT)
            .putExtra(EXTRA_VERSION, CONTRACT_VERSION)
            .putExtra(EXTRA_LOCATION_ID, location.id.value)
            .putExtra(EXTRA_ORIGIN, CatalogOrigin.LIVE.name)
            .putExtra(EXTRA_DATASET_ID, dataset)
            .putExtra(EXTRA_FORCE_REFRESH, false)
            .putExtra(EXTRA_SELECTED_INSTANT, instant.toString())
            .putExtra(CatalogPickerDelegate.EXTRA_CACHE_ONLY_LIVE, true)
            .putExtra(CatalogPickerDelegate.EXTRA_CACHE_AS_OF, cacheAsOf.toString())
            .putExtra(CatalogPickerDelegate.EXTRA_CACHE_PAYLOAD_SHA256, cachePayloadSha256)
            .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP))
        finish()
    }

    private fun sha256(bytes: ByteArray): String = MessageDigest.getInstance("SHA-256")
        .digest(bytes)
        .joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }

    private fun routeSavedPreview(location: CatalogLocation, origin: CatalogOrigin, dataset: String) {
        require(origin == CatalogOrigin.SIMULATED || origin == CatalogOrigin.REPLAY)
        val request = Intent(this, MainActivity::class.java)
            .setAction(ACTION_ACTIVATE_CATALOG)
            .putExtra(EXTRA_VERSION, CONTRACT_VERSION)
            .putExtra(EXTRA_LOCATION_ID, location.id.value)
            .putExtra(EXTRA_ORIGIN, origin.name)
            .putExtra(EXTRA_DATASET_ID, dataset)
            .putExtra(EXTRA_FORCE_REFRESH, false)
            .putExtra(CatalogPickerDelegate.EXTRA_SAVED_PREVIEW, true)
        if (origin == CatalogOrigin.REPLAY) request.putExtra(EXTRA_REPLAY_ID, dataset)
        request.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        startActivity(request)
        finish()
    }

    private fun routePickerAgain() = startActivity(Intent(this, DebugCatalogActivity::class.java)
        .putExtra(EXTRA_DEBUG_SESSION, true))

    private fun loadOx05ReviewFixture() {
        if (ox05ReviewLoading) return
        lifecycleScope.launch {
            ox05ReviewLoading = true
            ox05ReviewStatus = "Preparing deterministic SIMULATED recording…"
            try {
                val recording = DebugOx05DepthOrderingFixture.recording()
                storage.save(DebugOx05DepthOrderingFixture.storageNamespace, recording)
                val stored = storage.load(
                    DebugOx05DepthOrderingFixture.location,
                    DebugOx05DepthOrderingFixture.storageNamespace,
                    DebugOx05DepthOrderingFixture.datasetId,
                )
                check(stored is StoredCatalogResult.Found &&
                    DebugOx05DepthOrderingFixture.matchesReviewContract(stored.recording)
                ) {
                    "The OX-05 review recording did not validate after storage"
                }
                routeOx05ReviewFixture()
            } catch (cancelled: kotlinx.coroutines.CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                ox05ReviewStatus = "OX-05 fixture unavailable · ${error.message ?: "catalog validation failed"}"
            } finally {
                ox05ReviewLoading = false
            }
        }
    }

    private fun routeOx05ReviewFixture() {
        startActivity(
            Intent(this, MainActivity::class.java)
                .setAction(ACTION_ACTIVATE_OX05_DEPTH_REVIEW)
                .putExtra(EXTRA_VERSION, CONTRACT_VERSION)
                .putExtra(EXTRA_DATASET_ID, DebugOx05DepthOrderingFixture.DATASET_ID)
                .putExtra(EXTRA_SELECTED_INSTANT, DebugOx05DepthOrderingFixture.CELESTIAL_OVERLAP_INSTANT)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP),
        )
        finish()
    }

    private fun openLocationSelector() = startActivity(Intent(this, MainActivity::class.java)
        .putExtra("location_selector", true).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP))

    private fun openLegacyProfiles() = startActivity(Intent(this, DebugForecastActivity::class.java))

    companion object {
        @Volatile private var sharedDatabase: CatalogStorageDatabase? = null

        @Synchronized
        private fun sharedStorageDatabase(context: android.content.Context): CatalogStorageDatabase =
            sharedDatabase ?: Room.databaseBuilder(context.applicationContext,
                CatalogStorageDatabase::class.java, "oxygen-time-lab-catalog.db")
                .addMigrations(CatalogStorageDatabase.MIGRATION_1_2, CatalogStorageDatabase.MIGRATION_2_3)
                .build().also { sharedDatabase = it }

        const val ACTION_ACTIVATE_CATALOG = CatalogPickerDelegate.ACTION_ACTIVATE_CATALOG
        const val ACTION_SELECT_CATALOG_INSTANT = CatalogPickerDelegate.ACTION_SELECT_CATALOG_INSTANT
        const val ACTION_ACTIVATE_OX05_DEPTH_REVIEW = CatalogPickerDelegate.ACTION_ACTIVATE_OX05_DEPTH_REVIEW
        const val CONTRACT_VERSION = CatalogPickerDelegate.CONTRACT_VERSION
        const val EXTRA_VERSION = CatalogPickerDelegate.EXTRA_VERSION
        const val EXTRA_LOCATION_ID = CatalogPickerDelegate.EXTRA_LOCATION_ID
        const val EXTRA_ORIGIN = CatalogPickerDelegate.EXTRA_ORIGIN
        const val EXTRA_DATASET_ID = CatalogPickerDelegate.EXTRA_DATASET_ID
        const val EXTRA_REPLAY_ID = CatalogPickerDelegate.EXTRA_REPLAY_ID
        const val EXTRA_FORCE_REFRESH = CatalogPickerDelegate.EXTRA_FORCE_REFRESH
        const val EXTRA_SELECTED_INSTANT = CatalogPickerDelegate.EXTRA_SELECTED_INSTANT
        const val EXTRA_DEBUG_SESSION = "debug_catalog_session_active"
        const val EXTRA_OPEN_AUTHORED_LIBRARY = "debug_catalog_open_authored_library"
        const val EXTRA_AUTHORED_PREVIEW_ERROR = "debug_catalog_authored_preview_error"
        const val SIMULATED_DATASET_ID = "wx22-debug-simulated-v4"
        const val LIVE_DATASET_ID = "forecast-28d"
        const val CHICAGO_REPLAY_ID = "wx22-chicago-replay-v3"
        const val SG4_GAP_REPLAY_ID = "sg4-canonical-gaps-v8"
        const val SG11_SKY_REPLAY_ID = "sg11-sky-typed-v2"
        const val SG11_RAIN_ICE_REPLAY_ID = "sg11-rain-ice-typed-v2"
                        const val SG11_SNOW_MIXED_REPLAY_ID = "sg11-snow-mixed-typed-v2"
                        const val SG11_VISIBILITY_WIND_REPLAY_ID = "sg11-visibility-wind-typed-v2"
        const val SG11_STORM_FALLBACK_REPLAY_ID = "sg11-storm-fallback-typed-v2"
        const val OX01F_UNAVAILABLE_REPLAY_ID = "ox01f-condition-unavailable-typed-v1"
        const val SG11_ADDITIONAL_EVENTS_REPLAY_ID = "sg11-additional-events-typed-v2"
        const val CHICAGO_REPLAY_AS_OF = "2026-10-28T12:00:00Z"
    }
}
