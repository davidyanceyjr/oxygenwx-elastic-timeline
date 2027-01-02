package com.oxygen.weather.timeline.data.debug

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.FrameMetrics
import android.view.Window
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import com.oxygen.weather.timeline.AppClock
import com.oxygen.weather.timeline.LocalAppClock
import com.oxygen.weather.timeline.presentation.scene.AstronomyEngineLunarModel
import com.oxygen.weather.timeline.presentation.scene.FirstCityComposition
import com.oxygen.weather.timeline.presentation.scene.FirstCityTheme
import com.oxygen.weather.timeline.presentation.scene.LightInterval
import com.oxygen.weather.timeline.presentation.scene.LightPhase
import com.oxygen.weather.timeline.presentation.scene.NrelSolarPositionModel
import com.oxygen.weather.timeline.presentation.scene.SolarDayEvents
import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.SceneReading
import com.oxygen.weather.timeline.presentation.scene.UrbanParkComposition
import com.oxygen.weather.timeline.presentation.scene.UrbanParkFixturePlacements
import com.oxygen.weather.timeline.presentation.scene.UrbanParkWallReader
import com.oxygen.weather.timeline.ui.CatalogAtmosphericScene
import com.oxygen.weather.timeline.ui.CatalogUrbanParkScene
import com.oxygen.weather.timeline.ui.UrbanParkWindBannerReading
import com.oxygen.weather.timeline.ui.rememberLunarPhaseImage
import java.time.Instant
import java.time.ZoneId
import java.util.Locale
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.math.ceil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.math.abs
import kotlin.math.min
import kotlin.math.roundToInt

/** Installed debug harness that exercises the production First City/Urban Park lunar cue path. */
class DebugLunarProductionSceneActivity : ComponentActivity() {
    private val measuredFrames = ConcurrentLinkedQueue<Long>()
    @Volatile private var measureStartNanos = Long.MAX_VALUE
    @Volatile private var measureEndNanos = Long.MAX_VALUE
    private var frameMetricsAttached = false
    private val frameMetricsListener = Window.OnFrameMetricsAvailableListener { _, metrics, _ ->
        val vsync = metrics.getMetric(FrameMetrics.INTENDED_VSYNC_TIMESTAMP)
        val duration = metrics.getMetric(FrameMetrics.TOTAL_DURATION)
        if (vsync >= measureStartNanos && vsync < measureEndNanos && duration > 0L) {
            measuredFrames.add(duration)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        val benchmarkMode = intent?.data?.getQueryParameter("benchmark")
        val timedScrub = benchmarkMode != null
        val displayOnlyBenchmark = benchmarkMode == "renderer"
        val freezeLunarLighting = benchmarkMode == "scene-fixed-lunar"
        if (timedScrub) {
            window.addOnFrameMetricsAvailableListener(frameMetricsListener, Handler(Looper.getMainLooper()))
            frameMetricsAttached = true
        }
        setContent {
            CompositionLocalProvider(LocalAppClock provides AppClock.clock) {
                MaterialTheme {
                    LunarProductionScenePreview(
                        timedScrub,
                        displayOnlyBenchmark,
                        freezeLunarLighting,
                        this@DebugLunarProductionSceneActivity,
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        if (frameMetricsAttached) window.removeOnFrameMetricsAvailableListener(frameMetricsListener)
        super.onDestroy()
    }

    fun beginFrameMeasurement(startNanos: Long) {
        measuredFrames.clear()
        measureEndNanos = Long.MAX_VALUE
        measureStartNanos = startNanos
    }

    fun endFrameMeasurement(endNanos: Long) {
        measureEndNanos = endNanos
    }

    fun logFrameMeasurement() {
        val samples = measuredFrames.toList().sorted()
        val p95 = samples.getOrNull((ceil(samples.size * 0.95).toInt() - 1).coerceAtLeast(0))
            ?.div(1_000_000.0)
        val over33Percent = if (samples.isEmpty()) null else
            samples.count { it > 33_300_000L } * 100.0 / samples.size
        Log.i(
            "LunarProductionBench",
            "runs=3 samples=${samples.size} pooled_frame_p95_ms=$p95 frames_over_33_3ms_percent=$over33Percent",
        )
        measureStartNanos = Long.MAX_VALUE
        measureEndNanos = Long.MAX_VALUE
    }
}

private data class LunarPreviewSample(
    val instant: Instant,
    val state: LunarAstronomicalState,
)

private data class LunarPreviewDataset(
    val visibleSamples: List<LunarPreviewSample>,
    val targetIndexes: List<Int>,
)

private data class LunarPreviewTarget(val label: String, val fraction: Double)

private val LUNAR_PREVIEW_TARGETS = listOf(
    LunarPreviewTarget("New", 0.0),
    LunarPreviewTarget("Waxing Crescent", .125),
    LunarPreviewTarget("First Quarter", .25),
    LunarPreviewTarget("Waxing Gibbous", .375),
    LunarPreviewTarget("Full", .5),
    LunarPreviewTarget("Waning Gibbous", .625),
    LunarPreviewTarget("Last Quarter", .75),
    LunarPreviewTarget("Waning Crescent", .875),
)

private val LUNAR_PREVIEW_COORDINATES = GeoCoordinates(41.8781, -87.6298)
private val LUNAR_PREVIEW_ZONE = ZoneId.of("America/Chicago")
private val LUNAR_PREVIEW_START = Instant.parse("2026-12-10T00:00:00Z")
private val LUNAR_PREVIEW_CYCLE_NANOS = (29.530588853 * 86_400_000_000_000.0).toLong()
private const val LUNAR_PREVIEW_SAMPLE_COUNT = 600

@Composable
private fun LunarProductionScenePreview(
    timedScrub: Boolean,
    displayOnlyBenchmark: Boolean,
    freezeLunarLighting: Boolean,
    activity: DebugLunarProductionSceneActivity,
) {
    var dataset by remember { mutableStateOf<LunarPreviewDataset?>(null) }
    var selectedIndex by remember { mutableIntStateOf(0) }
    var urbanPark by remember { mutableStateOf(false) }
    var disabledEmitterIds by remember { mutableStateOf(emptySet<String>()) }
    LaunchedEffect(Unit) {
        val prepared = withContext(Dispatchers.Default) { createLunarPreviewDataset() }
        dataset = prepared
        selectedIndex = prepared.targetIndexes.first()
        if (timedScrub) {
            val lastIndex = prepared.visibleSamples.lastIndex
            suspend fun scrub(durationNanos: Long, measured: Boolean): Long {
                val start = withFrameNanos { frameTime ->
                    if (measured) activity.beginFrameMeasurement(frameTime)
                    frameTime
                }
                var frameTime = start
                do {
                    frameTime = withFrameNanos { time ->
                        val fraction = ((time - start) % durationNanos).toDouble() / durationNanos
                        selectedIndex = (fraction * lastIndex).roundToInt().coerceIn(0, lastIndex)
                        time
                    }
                } while (frameTime - start < durationNanos)
                return frameTime
            }

            scrub(durationNanos = 2_000_000_000L, measured = false)
            var finalFrame = withFrameNanos { time ->
                activity.beginFrameMeasurement(time)
                time
            }
            repeat(3) {
                val runStart = finalFrame
                do {
                    finalFrame = withFrameNanos { time ->
                        val fraction = ((time - runStart) % 10_000_000_000L).toDouble() / 10_000_000_000L
                        selectedIndex = (fraction * lastIndex).roundToInt().coerceIn(0, lastIndex)
                        time
                    }
                } while (finalFrame - runStart < 10_000_000_000L)
            }
            activity.endFrameMeasurement(finalFrame)
            delay(250)
            activity.logFrameMeasurement()
        }
    }

    val preview = dataset?.visibleSamples?.getOrNull(selectedIndex)
    val fixedLunarVisualState = dataset?.let { prepared ->
        prepared.visibleSamples[prepared.targetIndexes.first()].state
    }
    val composition = remember(preview, displayOnlyBenchmark, freezeLunarLighting, fixedLunarVisualState) {
        if (displayOnlyBenchmark) null else preview?.let { sample ->
            val current = createFirstCityComposition(sample)
            if (freezeLunarLighting && fixedLunarVisualState != null) {
                current.copy(lunarVisualState = fixedLunarVisualState)
            } else {
                current
            }
        }
    }
    Column(Modifier.fillMaxSize().navigationBarsPadding().background(Color(0xFF111820))) {
        Box(Modifier.weight(1f).fillMaxWidth()) {
            if (displayOnlyBenchmark && preview != null) {
                val lunarImage = rememberLunarPhaseImage(preview.state)
                Box(
                    Modifier.fillMaxSize().background(Color(0xFF101319)),
                    contentAlignment = Alignment.Center,
                ) {
                    lunarImage?.let { Image(it, contentDescription = null, modifier = Modifier.size(232.dp)) }
                }
            } else if (preview == null || composition == null) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            } else if (urbanPark) {
                CatalogUrbanParkScene(
                    composition = UrbanParkComposition(
                        firstCity = composition,
                        selectedWeatherSymbolId = null,
                        wallReader = UrbanParkWallReader(
                            selectedInstant = preview.instant,
                            weatherSymbolId = null,
                            description = "Lunar phase preview",
                            currentTemperature = null,
                            feelsLikeTemperature = null,
                        ),
                        debugDisabledEmitterIds = disabledEmitterIds,
                        fixturePlacement = UrbanParkFixturePlacements.catalog,
                    ),
                    selectedLocationName = "Chicago",
                    selectedLocationDisplayLabel = "Chicago, IL",
                    selectedLocationPopulation = null,
                    precipitationChancePercent = null,
                    locationTimeZone = LUNAR_PREVIEW_ZONE,
                    windReading = UrbanParkWindBannerReading.from("4 mph", 270.0),
                    modifier = Modifier.fillMaxSize(),
                )
            } else {
                CatalogAtmosphericScene(
                    composition = composition,
                    modifier = Modifier.fillMaxSize(),
                )
            }
            if (!displayOnlyBenchmark) {
                Text(
                    text = preview?.let(::previewDescription) ?: "Preparing deterministic lunar states…",
                    modifier = Modifier.align(Alignment.TopCenter).fillMaxWidth()
                        .background(Color(0xCC10243A)).padding(horizontal = 12.dp, vertical = 8.dp),
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
        if (!displayOnlyBenchmark) dataset?.let { prepared ->
            Text(
                text = "OX-LUN.5 production cue · ${if (urbanPark) "Urban Park" else "First City"}",
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
                color = Color(0xFFB9C6D6),
                style = MaterialTheme.typography.labelMedium,
            )
            Slider(
                value = selectedIndex.toFloat(),
                onValueChange = { selectedIndex = it.roundToInt().coerceIn(prepared.visibleSamples.indices) },
                valueRange = 0f..prepared.visibleSamples.lastIndex.toFloat(),
            )
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Button(onClick = { urbanPark = !urbanPark }) {
                    Text(if (urbanPark) "First City" else "Urban Park")
                }
                if (urbanPark) {
                    listOf("Day" to 12 * 60, "Blue hour" to 7 * 60, "Dusk" to 17 * 60, "Night" to 23 * 60)
                        .forEach { (label, minutes) ->
                            Button(onClick = {
                                selectedIndex = prepared.visibleSamples.indices.minBy { index ->
                                    val localTime = prepared.visibleSamples[index].instant.atZone(LUNAR_PREVIEW_ZONE)
                                    val sampleMinutes = localTime.hour * 60 + localTime.minute
                                    val difference = kotlin.math.abs(sampleMinutes - minutes)
                                    min(difference, 24 * 60 - difference)
                                }
                            }) { Text(label) }
                        }
                    listOf("streetlamp-east", "wall-sconce-west").forEach { emitterId ->
                        Button(onClick = {
                            disabledEmitterIds = if (emitterId in disabledEmitterIds) {
                                disabledEmitterIds - emitterId
                            } else {
                                disabledEmitterIds + emitterId
                            }
                        }) {
                            Text(if (emitterId in disabledEmitterIds) "${emitterId}: off" else "${emitterId}: on")
                        }
                    }
                }
                LUNAR_PREVIEW_TARGETS.forEachIndexed { index, target ->
                    Button(onClick = { selectedIndex = prepared.targetIndexes[index] }) {
                        Text(target.label)
                    }
                }
            }
        }
    }
}

private fun createLunarPreviewDataset(): LunarPreviewDataset {
    val samples = List(LUNAR_PREVIEW_SAMPLE_COUNT) { index ->
        val instant = LUNAR_PREVIEW_START.plusNanos(LUNAR_PREVIEW_CYCLE_NANOS * index / LUNAR_PREVIEW_SAMPLE_COUNT)
        LunarPreviewSample(instant, AstronomyEngineLunarModel.calculate(LUNAR_PREVIEW_COORDINATES, instant))
    }.filter { it.state.position.geometricElevationDegrees >= 0.0 }
    require(samples.isNotEmpty()) { "Lunar preview has no above-horizon samples" }
    val targetIndexes = LUNAR_PREVIEW_TARGETS.map { target ->
        val representative = samples.indices.filter { index ->
            samples[index].state.position.geometricElevationDegrees >= 15.0
        }
        (representative.ifEmpty { samples.indices }).minBy { index ->
            phaseDistance(samples[index].state.phaseCycleFraction, target.fraction)
        }
    }
    return LunarPreviewDataset(samples, targetIndexes)
}

private fun phaseDistance(first: Double, second: Double): Double {
    val direct = abs(first - second)
    return min(direct, 1.0 - direct)
}

private fun createFirstCityComposition(sample: LunarPreviewSample): FirstCityComposition {
    val local = sample.instant.atZone(LUNAR_PREVIEW_ZONE)
    val lightPhase = when (local.hour) {
        in 7..16 -> LightPhase.DAY
        else -> LightPhase.NIGHT
    }
    return FirstCityTheme.compose(
        SceneReading(
            selectedInstant = sample.instant,
            lightInterval = LightInterval(
                startInclusive = sample.instant.minusSeconds(1),
                endExclusive = sample.instant.plusSeconds(1),
                phase = lightPhase,
            ),
            coordinates = LUNAR_PREVIEW_COORDINATES,
            solarEvents = SolarDayEvents(
                date = local.toLocalDate(),
                sunriseInstant = local.toLocalDate().atTime(7, 20).atZone(LUNAR_PREVIEW_ZONE).toInstant(),
                sunsetInstant = local.toLocalDate().atTime(16, 30).atZone(LUNAR_PREVIEW_ZONE).toInstant(),
            ),
            solarPosition = NrelSolarPositionModel.calculate(LUNAR_PREVIEW_COORDINATES, sample.instant),
            calculatedLunarState = sample.state,
        ),
        LUNAR_PREVIEW_ZONE,
    )
}

private fun previewDescription(sample: LunarPreviewSample): String {
    val local = sample.instant.atZone(LUNAR_PREVIEW_ZONE)
    val illumination = (sample.state.illuminatedFraction * 100.0).roundToInt()
    val context = if (local.hour in 7..16) "day" else "night"
    return String.format(
        Locale.US,
        "%s · %.3f cycle · %d%% illuminated · %s · alt %.1f° · PA %s · %s",
        FirstCityTheme.phaseLabel(sample.state.phaseCycleFraction) ?: "Phase unavailable",
        sample.state.phaseCycleFraction,
        illumination,
        local.format(java.time.format.DateTimeFormatter.ofPattern("MMM d HH:mm z")),
        sample.state.position.geometricElevationDegrees,
        sample.state.brightLimbPositionAngleDegrees?.let { "%.1f°".format(Locale.US, it) } ?: "unstable",
        context,
    )
}
