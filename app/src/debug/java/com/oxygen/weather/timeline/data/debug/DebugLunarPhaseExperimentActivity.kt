package com.oxygen.weather.timeline.data.debug

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.FrameMetrics
import android.view.Window
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import com.oxygen.weather.timeline.presentation.scene.AstronomyEngineLunarModel
import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import java.time.Duration
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.math.ceil
import kotlin.math.roundToInt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Debug-only, offline comparison of three phase-rendering candidates. */
class DebugLunarPhaseExperimentActivity : ComponentActivity() {
    private val renderer by lazy { LunarPhaseExperimentRenderer(applicationContext) }
    private val telemetry = LunarPhaseExperimentTelemetry()
    private val frameMetricsListener = Window.OnFrameMetricsAvailableListener { _, metrics, _ ->
        telemetry.recordFrame(metrics)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            window.addOnFrameMetricsAvailableListener(frameMetricsListener, Handler(Looper.getMainLooper()))
        }
        val initialCandidate = intent.getStringExtra(EXTRA_CANDIDATE)
            ?.let { value -> LunarPhaseCandidate.entries.firstOrNull { it.name == value } }
            ?: LunarPhaseCandidate.PNG_64
        val initialPhaseTarget = intent.getIntExtra(EXTRA_PHASE_TARGET, -1).takeIf { it in PHASE_TARGETS.indices }
        val initialSample = intent.getIntExtra(EXTRA_SAMPLE_INDEX, 0).coerceIn(0, SAMPLE_COUNT - 1)
        val initialDark = intent.getBooleanExtra(EXTRA_DARK_BACKGROUND, true)
        setContent {
            MaterialTheme {
                LunarPhaseExperimentScreen(
                    renderer = renderer,
                    telemetry = telemetry,
                    initialCandidate = initialCandidate,
                    initialPhaseTarget = initialPhaseTarget,
                    initialSample = initialSample,
                    initialDark = initialDark,
                )
            }
        }
    }

    override fun onDestroy() {
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            window.removeOnFrameMetricsAvailableListener(frameMetricsListener)
        }
        renderer.release()
        super.onDestroy()
    }

    companion object {
        const val EXTRA_CANDIDATE = "ox_lun4_candidate"
        const val EXTRA_PHASE_TARGET = "ox_lun4_phase_target"
        const val EXTRA_SAMPLE_INDEX = "ox_lun4_sample_index"
        const val EXTRA_DARK_BACKGROUND = "ox_lun4_dark_background"
    }
}

private data class LunarLunationSamples(
    val instants: List<Instant>,
    val states: List<LunarAstronomicalState>,
    val presentations: List<LunarSamplePresentation>,
)

private data class LunarSamplePresentation(val summary: String, val geometry: String)

private data class BenchmarkReport(
    val candidate: LunarPhaseCandidate,
    val trial: Int,
    val frameSamplesNanos: List<Long>,
    val p95FrameMillis: Double?,
    val framesOver33MillisPercent: Double?,
    val renderSamplesNanos: List<Long>,
    val p95RenderMillis: Double?,
    val peakBitmapBytes: Long,
) {
    val frameCount: Int get() = frameSamplesNanos.size

    fun summary(): String =
        "${candidate.label} run $trial: frames=$frameCount, p95=${p95FrameMillis?.formatMs()}, " +
            ">33.3ms=${framesOver33MillisPercent?.formatPercent()}, " +
            "render p95=${p95RenderMillis?.formatMs()}, peak bitmaps=${peakBitmapBytes / 1_048_576.0}MiB " +
            "(individual run)"
}

private data class CandidateAggregate(
    val candidate: LunarPhaseCandidate,
    val runCount: Int,
    val frameCount: Int,
    val p95FrameMillis: Double?,
    val framesOver33MillisPercent: Double?,
    val p95RenderMillis: Double?,
    val peakBitmapBytes: Long,
) {
    val passed: Boolean
        get() = runCount == 3 && frameCount > 0 && p95FrameMillis != null && p95FrameMillis <= 16.7 &&
            framesOver33MillisPercent != null && framesOver33MillisPercent < 1.0 &&
            peakBitmapBytes <= MAX_BITMAP_BYTES

    fun summary(): String =
        "${candidate.label} pooled $runCount × 10s: frames=$frameCount, p95=${p95FrameMillis?.formatMs()}, " +
            ">33.3ms=${framesOver33MillisPercent?.formatPercent()}, " +
            "render p95=${p95RenderMillis?.formatMs()}, peak bitmaps=${peakBitmapBytes / 1_048_576.0}MiB " +
            if (passed) "PASS" else "FAIL"
}

@Composable
private fun LunarPhaseExperimentScreen(
    renderer: LunarPhaseExperimentRenderer,
    telemetry: LunarPhaseExperimentTelemetry,
    initialCandidate: LunarPhaseCandidate,
    initialPhaseTarget: Int?,
    initialSample: Int,
    initialDark: Boolean,
) {
    val scope = rememberCoroutineScope()
    var samples by remember { mutableStateOf<LunarLunationSamples?>(null) }
    var candidate by remember { mutableStateOf(initialCandidate) }
    var sampleIndex by remember { mutableIntStateOf(initialSample) }
    var darkBackground by remember { mutableStateOf(initialDark) }
    var render by remember { mutableStateOf<LunarPhaseRender?>(null) }
    var benchmarkRunning by remember { mutableStateOf(false) }
    var benchmarkSummary by remember { mutableStateOf("No benchmark run yet") }
    var renderLatencyMillis by remember { mutableStateOf<Double?>(null) }

    LaunchedEffect(Unit) {
        samples = withContext(Dispatchers.Default) { buildLunationSamples() }
    }
    LaunchedEffect(samples) {
        val prepared = samples ?: return@LaunchedEffect
        if (initialPhaseTarget != null) {
            sampleIndex = LunarPhaseExperimentMath.phaseTargetIndex(
                prepared.states,
                PHASE_TARGETS[initialPhaseTarget].fraction,
            )
        }
    }
    LaunchedEffect(candidate, sampleIndex, samples, benchmarkRunning) {
        val prepared = samples ?: return@LaunchedEffect
        val requestedAt = SystemClock.elapsedRealtimeNanos()
        val targetState = prepared.states[sampleIndex]
        val result = renderer.render(candidate, sampleIndex, targetState)
        val elapsed = (SystemClock.elapsedRealtimeNanos() - requestedAt) / 1_000_000.0
        if (!benchmarkRunning) renderLatencyMillis = elapsed
        telemetry.recordRender(requestedAt, elapsed, result.peakRetainedBitmapBytes)
        render = result
        renderer.markDisplayed(result.bitmap)
    }

    val state = samples?.states?.getOrNull(sampleIndex)
    val presentation = samples?.presentations?.getOrNull(sampleIndex)
    val image = remember(render?.bitmap) { render?.bitmap?.asImageBitmap() }
    val background = if (darkBackground) Color(0xFF172334) else Color(0xFFECE9E1)
    val foreground = if (darkBackground) Color(0xFFF4F6FA) else Color(0xFF222B36)
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF111820))
            .then(if (benchmarkRunning) Modifier else Modifier.verticalScroll(scrollState))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        if (benchmarkRunning && state != null && presentation != null && image != null && render != null) {
            Box(
                modifier = Modifier.fillMaxWidth().weight(1f).background(background),
                contentAlignment = Alignment.Center,
            ) {
                val displayedRotation = render?.rotationDegrees ?: 0f
                Image(
                    bitmap = image,
                    contentDescription = "Moon phase artwork, ${candidate.label}",
                    modifier = Modifier.size(232.dp).graphicsLayer { rotationZ = displayedRotation },
                )
                Text(
                    "${candidate.label} · ${presentation.summary}",
                    modifier = Modifier.align(Alignment.BottomStart).padding(10.dp),
                    color = foreground,
                    fontSize = 13.sp,
                )
            }
            Text(presentation.geometry, color = Color(0xFFB9C6D6), fontSize = 12.sp)
        } else {
        Text("OX-LUN.4 · lunar renderer experiment", color = Color.White, fontSize = 20.sp)
        Text("Chicago · fixed UTC lunation · offline model", color = Color(0xFFB9C6D6), fontSize = 13.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            LunarPhaseCandidate.entries.forEach { option ->
                Button(onClick = {
                    if (candidate != option) {
                        render = null
                        candidate = option
                    }
                }, enabled = !benchmarkRunning || candidate == option) {
                    Text(if (candidate == option) "• ${option.label}" else option.label, fontSize = 12.sp)
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            PHASE_TARGETS.forEachIndexed { index, target ->
                Button(onClick = {
                    val prepared = samples ?: return@Button
                    sampleIndex = LunarPhaseExperimentMath.phaseTargetIndex(prepared.states, target.fraction)
                }, enabled = samples != null && !benchmarkRunning) {
                    Text(target.label, fontSize = 11.sp)
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { darkBackground = true }, enabled = !darkBackground) { Text("Dark") }
            Button(onClick = { darkBackground = false }, enabled = darkBackground) { Text("Light") }
            Text("Light/dark edge check", color = Color(0xFFB9C6D6), fontSize = 12.sp)
        }
        if (samples == null) {
            Box(Modifier.fillMaxWidth().height(320.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .background(background),
                contentAlignment = Alignment.Center,
            ) {
                if (image == null || render == null) {
                    CircularProgressIndicator()
                } else {
                    val displayedRotation = render?.rotationDegrees ?: 0f
                    Image(
                        bitmap = image,
                        contentDescription = "Moon phase artwork, ${candidate.label}",
                        modifier = Modifier
                            .size(282.dp)
                            .graphicsLayer { rotationZ = displayedRotation },
                    )
                }
                Text(
                    text = candidate.label,
                    modifier = Modifier.align(Alignment.BottomStart).padding(10.dp),
                    color = foreground,
                    fontSize = 12.sp,
                )
            }
            state?.let {
                Text(presentation?.summary.orEmpty(), color = Color.White, fontSize = 13.sp)
                Text(presentation?.geometry.orEmpty(), color = Color(0xFFB9C6D6), fontSize = 12.sp)
            }
            Slider(
                value = sampleIndex.toFloat(),
                onValueChange = { sampleIndex = it.roundToInt().coerceIn(0, SAMPLE_COUNT - 1) },
                valueRange = 0f..(SAMPLE_COUNT - 1).toFloat(),
                steps = SAMPLE_COUNT - 2,
                enabled = !benchmarkRunning,
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Sample $sampleIndex / ${SAMPLE_COUNT - 1}", color = Color(0xFFB9C6D6), fontSize = 12.sp)
                Text("render ${renderLatencyMillis?.formatMs() ?: "—"}", color = Color(0xFFB9C6D6), fontSize = 12.sp)
            }
            Spacer(Modifier.height(2.dp))
            Button(
                onClick = {
                    if (benchmarkRunning) return@Button
                    scope.launch {
                        benchmarkRunning = true
                        val reports = mutableListOf<BenchmarkReport>()
                        try {
                            LunarPhaseCandidate.entries.forEach { trialCandidate ->
                                candidate = trialCandidate
                                sampleIndex = 0
                                delay(700)
                                warmupLunation(onIndex = { sampleIndex = it })
                                sampleIndex = 0
                                delay(250)
                                repeat(3) { trialIndex ->
                                    sampleIndex = 0
                                    delay(250)
                                    val report = runTenSecondScrub(
                                        trialCandidate,
                                        trialIndex + 1,
                                        telemetry,
                                        onIndex = { sampleIndex = it },
                                    )
                                    reports += report
                                    android.util.Log.i(TAG, report.summary())
                                }
                            }
                            val aggregates = LunarPhaseCandidate.entries.map { trialCandidate ->
                                val candidateRuns = reports.filter { it.candidate == trialCandidate }
                                aggregateRuns(trialCandidate, candidateRuns)
                            }
                            aggregates.forEach { android.util.Log.i(TAG, it.summary()) }
                            val failures = aggregates.filterNot { it.passed }
                            benchmarkSummary = reports.joinToString("\n") { it.summary() } + "\n" +
                                aggregates.joinToString("\n") { it.summary() } +
                                if (failures.isEmpty()) "\nAll three candidates met the approved thresholds across three repeats."
                                else "\n${failures.size} candidate(s) exceeded an approved pooled threshold."
                        } finally {
                            benchmarkRunning = false
                        }
                    }
                },
                enabled = samples != null && !benchmarkRunning,
            ) {
                Text(if (benchmarkRunning) "Running 3 × 10s per candidate…" else "Run 3 × 10s per candidate")
            }
            Text(
                "Approved limits: frame p95 ≤16.7ms, >33.3ms frames <1%, decoded/cached bitmaps ≤8MiB.",
                color = Color(0xFFB9C6D6),
                fontSize = 12.sp,
            )
            Text(benchmarkSummary, color = Color.White, fontSize = 12.sp, lineHeight = 17.sp)
            Text(
                "Sequence candidates rotate the entire surface to align the calculated limb. CPU lighting " +
                    "uses the calculated limb and keeps surface geography fixed. Production drawing is unchanged.",
                color = Color(0xFFB9C6D6),
                fontSize = 12.sp,
            )
        }
        Spacer(Modifier.height(12.dp))
        }
    }
}

private data class PhaseTarget(val label: String, val fraction: Double)

private val PHASE_TARGETS = listOf(
    PhaseTarget("New", 0.0),
    PhaseTarget("Waxing Q", 0.25),
    PhaseTarget("Full", 0.5),
    PhaseTarget("Waning Q", 0.75),
)

private const val SAMPLE_COUNT = 600
private const val MAX_BITMAP_BYTES = 8L * 1024L * 1024L
private val SAMPLE_CYCLE_NANOS = (29.530588853 * 86_400_000_000_000.0).toLong()
private val FIXED_START = Instant.parse("2026-12-10T00:00:00Z")
private val CHICAGO = GeoCoordinates(41.8781, -87.6298)
private val CHICAGO_ZONE = ZoneId.of("America/Chicago")
private val DISPLAY_TIME = DateTimeFormatter.ofPattern("MMM d HH:mm z")
private const val TEN_SECONDS_NANOS = 10_000_000_000L
private const val TAG = "OXLun4Experiment"

private fun buildLunationSamples(): LunarLunationSamples {
    val intervalNanos = SAMPLE_CYCLE_NANOS
    val instants = List(SAMPLE_COUNT) { index ->
        FIXED_START.plusNanos(intervalNanos * index / SAMPLE_COUNT)
    }
    val states = instants.map { instant -> AstronomyEngineLunarModel.calculate(CHICAGO, instant) }
    val presentations = instants.indices.map { index ->
        val state = states[index]
        val summary = String.format(
            Locale.US,
            "%s · %s · %s · illumination %d%%",
            instants[index].atZone(CHICAGO_ZONE).format(DISPLAY_TIME),
            dayPhase(state),
            state.phaseTrend.name.lowercase(Locale.US),
            (state.illuminatedFraction * 100).roundToInt(),
        )
        val positionAngle = state.brightLimbPositionAngleDegrees?.let { String.format(Locale.US, "%.1f°", it) }
            ?: "unstable"
        val geometry = String.format(
            Locale.US,
            "phase %.4f · alt %.1f° · az %.1f° · bright PA %s",
            state.phaseCycleFraction,
            state.position.geometricElevationDegrees,
            state.position.azimuthDegrees,
            positionAngle,
        )
        LunarSamplePresentation(summary, geometry)
    }
    return LunarLunationSamples(instants, states, presentations)
}

private fun dayPhase(state: LunarAstronomicalState): String =
    if (state.position.geometricElevationDegrees >= 0.0) "above horizon" else "below horizon"

private suspend fun runTenSecondScrub(
    candidate: LunarPhaseCandidate,
    trial: Int,
    telemetry: LunarPhaseExperimentTelemetry,
    onIndex: (Int) -> Unit,
): BenchmarkReport {
    val run = telemetry.begin()
    var frameTime = withFrameNanos { time ->
        telemetry.setStart(run, time)
        onIndex(0)
        time
    }
    do {
        frameTime = withFrameNanos { time ->
            val elapsed = (time - run.startNanos).coerceIn(0L, TEN_SECONDS_NANOS)
            val index = ((elapsed.toDouble() / TEN_SECONDS_NANOS) * (SAMPLE_COUNT - 1)).roundToInt()
            onIndex(index)
            time
        }
    } while (frameTime - run.startNanos < TEN_SECONDS_NANOS)
    return telemetry.finish(run, candidate, trial, run.startNanos + TEN_SECONDS_NANOS)
}

private suspend fun warmupLunation(onIndex: (Int) -> Unit) {
    val warmupNanos = 2_000_000_000L
    val startNanos = withFrameNanos { time ->
        onIndex(0)
        time
    }
    var frameTime = startNanos
    do {
        frameTime = withFrameNanos { time ->
            val elapsed = (time - startNanos).coerceIn(0L, warmupNanos)
            onIndex(((elapsed.toDouble() / warmupNanos) * (SAMPLE_COUNT - 1)).roundToInt())
            time
        }
    } while (frameTime - startNanos < warmupNanos)
}

private class LunarPhaseExperimentTelemetry {
    @Volatile private var activeRun: RunMetrics? = null

    fun begin(): RunMetrics = RunMetrics().also { activeRun = it }

    fun setStart(run: RunMetrics, startNanos: Long) {
        run.startNanos = startNanos
    }

    fun recordFrame(metrics: FrameMetrics) {
        val run = activeRun ?: return
        val intendedVsync = metrics.getMetric(FrameMetrics.INTENDED_VSYNC_TIMESTAMP)
        val duration = metrics.getMetric(FrameMetrics.TOTAL_DURATION)
        if (intendedVsync >= run.startNanos && intendedVsync < run.endNanos && duration > 0L) {
            run.frameDurationsNanos.add(duration)
        }
    }

    fun recordRender(requestedAtNanos: Long, durationMillis: Double, bitmapBytes: Long) {
        val run = activeRun ?: return
        if (requestedAtNanos < run.startNanos || requestedAtNanos >= run.endNanos) return
        run.renderDurationsNanos.add((durationMillis * 1_000_000.0).toLong())
        run.peakBitmapBytes = maxOf(run.peakBitmapBytes, bitmapBytes)
    }

    suspend fun finish(
        run: RunMetrics,
        candidate: LunarPhaseCandidate,
        trial: Int,
        endNanos: Long,
    ): BenchmarkReport {
        run.endNanos = endNanos
        delay(250)
        if (activeRun === run) activeRun = null
        val frameTimes = run.frameDurationsNanos.toList()
        val renderTimes = run.renderDurationsNanos.toList()
        val longFrames = frameTimes.count { it > 33_300_000L }
        return BenchmarkReport(
            candidate = candidate,
            trial = trial,
            frameSamplesNanos = frameTimes,
            p95FrameMillis = percentile95(frameTimes),
            framesOver33MillisPercent = if (frameTimes.isEmpty()) null else longFrames * 100.0 / frameTimes.size,
            renderSamplesNanos = renderTimes,
            p95RenderMillis = percentile95(renderTimes),
            peakBitmapBytes = run.peakBitmapBytes,
        )
    }

    class RunMetrics {
        @Volatile var startNanos: Long = Long.MAX_VALUE
        @Volatile var endNanos: Long = Long.MAX_VALUE
        val frameDurationsNanos = ConcurrentLinkedQueue<Long>()
        val renderDurationsNanos = ConcurrentLinkedQueue<Long>()
        @Volatile var peakBitmapBytes: Long = 0L
    }
}

private fun percentile95(values: List<Long>): Double? {
    if (values.isEmpty()) return null
    val sorted = values.sorted()
    return sorted[(ceil(sorted.size * 0.95).toInt() - 1).coerceAtLeast(0)] / 1_000_000.0
}

private fun aggregateRuns(
    candidate: LunarPhaseCandidate,
    reports: List<BenchmarkReport>,
): CandidateAggregate {
    val frameSamples = reports.flatMap(BenchmarkReport::frameSamplesNanos)
    val renderSamples = reports.flatMap(BenchmarkReport::renderSamplesNanos)
    val longFrames = frameSamples.count { it > 33_300_000L }
    return CandidateAggregate(
        candidate = candidate,
        runCount = reports.size,
        frameCount = frameSamples.size,
        p95FrameMillis = percentile95(frameSamples),
        framesOver33MillisPercent = if (frameSamples.isEmpty()) null else longFrames * 100.0 / frameSamples.size,
        p95RenderMillis = percentile95(renderSamples),
        peakBitmapBytes = reports.maxOfOrNull(BenchmarkReport::peakBitmapBytes) ?: 0L,
    )
}

private fun Double?.formatMs(): String = this?.let { "%.2fms".format(it) } ?: "n/a"

private fun Double?.formatPercent(): String = this?.let { "%.2f%%".format(it) } ?: "n/a"
