package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.data.catalog.AccumulatedMillimeters
import com.oxygen.weather.timeline.data.catalog.AccumulatedSnowfallCentimeters
import com.oxygen.weather.timeline.data.catalog.AccumulationInterval
import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CanonicalWeatherFacts
import com.oxygen.weather.timeline.data.catalog.CatalogDay
import com.oxygen.weather.timeline.data.catalog.CatalogField
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import com.oxygen.weather.timeline.data.catalog.PrecipitationRate
import com.oxygen.weather.timeline.data.catalog.WeatherCondition
import com.oxygen.weather.timeline.data.catalog.WeatherEventFact
import com.oxygen.weather.timeline.data.catalog.WeatherPhenomenon
import com.oxygen.weather.timeline.presentation.HourlyBindingMissingReason
import com.oxygen.weather.timeline.presentation.HourlyExpectedSupport
import com.oxygen.weather.timeline.presentation.HourlyFixtureBinding
import com.oxygen.weather.timeline.presentation.HourlyFixtureBindingResolver
import com.oxygen.weather.timeline.presentation.HourlyFixtureBindings
import com.oxygen.weather.timeline.presentation.HourlyFixtureResolution
import com.oxygen.weather.timeline.presentation.DailyFixtureBindingResolver
import com.oxygen.weather.timeline.presentation.DailyFixtureBindings
import com.oxygen.weather.timeline.presentation.suppliedValueOrNull
import java.security.MessageDigest
import java.time.Duration
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** Display bounds are illustrative. Their endpoints are never reported weather-event times. */
data class RepresentativeCell(val startInclusive: Instant, val endExclusive: Instant) {
    init { require(startInclusive < endExclusive) }
}

enum class SceneEvidence { SUPPLIED, SUPPLIED_EMPTY, EXPECTED_MISSING, PROBABILITY_ONLY, LIGHT_RULE }
enum class LightPhase { DAY, DAWN, DUSK, NIGHT, UNAVAILABLE }

data class SolarDayEvents(
    val date: LocalDate,
    val sunriseInstant: Instant?,
    val sunsetInstant: Instant?,
) {
    val hasCompleteDaylight: Boolean
        get() = sunriseInstant != null && sunsetInstant != null && sunriseInstant < sunsetInstant
}

/** One typed point value with its expected slot, source time, support, and display cell. */
data class ScenePoint<T>(
    val expectedSlot: Instant,
    val sourceValidTime: Instant?,
    val value: T?,
    val evidence: SceneEvidence,
    val representativeCell: RepresentativeCell?,
)

enum class LunarEventKind { RISE, SET }
data class LunarEvent(val date: LocalDate, val kind: LunarEventKind, val instant: Instant)
data class LunarDayFacts(val date: LocalDate, val phase: Double?, val rise: Instant?, val set: Instant?)

/** A typed interval value retaining the source's exact half-open bounds and valid time. */
data class SceneInterval<T>(
    val sourceBounds: AccumulationInterval,
    val sourceValidTime: Instant?,
    val value: T?,
    val evidence: SceneEvidence,
)

/** One selected time's typed canonical values and their independent support records. */
data class SceneReading(
    val selectedInstant: Instant,
    /** Full typed OX-FIX hourly contract for data-fixture consumers. */
    val hourlyBindings: HourlyFixtureBindings? = null,
    /** Date-keyed OX-FIX.4 values used by the existing solar and lunar scene consumers. */
    val dailyBindings: DailyFixtureBindings? = null,
    val conditions: ScenePoint<Set<WeatherCondition>>? = null,
    val phenomena: ScenePoint<Set<WeatherPhenomenon>>? = null,
    /** Exact selected-hour event identities; absent without an event-bearing source hour. */
    val weatherEvents: ScenePoint<List<WeatherEventFact>>? = null,
    val cloudCoverPercent: ScenePoint<Double>? = null,
    /** Independent provider visibility support; never inferred from event evidence. */
    val visibilityKm: ScenePoint<Double>? = null,
    val windSpeedKph: ScenePoint<Double>? = null,
    val windDirectionDegrees: ScenePoint<Double>? = null,
    val activeWindPair: SelectedTimeWindPair? = null,
    val windDisplacement: WindPathDisplacement = WindPathDisplacement.ZERO,
    val parkCloudTrackOffsets: ParkCloudTrackOffsets = ParkCloudTrackOffsets.ZERO,
    val precipitationChancePercent: ScenePoint<Double>? = null,
    val precipitationRate: ScenePoint<PrecipitationRate>? = null,
    val rainAmount: SceneInterval<AccumulatedMillimeters>? = null,
    val totalPrecipitation: SceneInterval<AccumulatedMillimeters>? = null,
    val snowfall: SceneInterval<AccumulatedSnowfallCentimeters>? = null,
    val lightInterval: LightInterval,
    val solarEvents: SolarDayEvents? = null,
    val coordinates: GeoCoordinates? = null,
    val solarPosition: SolarPosition? = null,
    val solarPathAnchors: SolarPathAnchors? = null,
    val lunarDay: LunarDayFacts? = null,
    val lunarEvents: List<LunarEvent> = emptyList(),
    val calculatedLunarState: LunarAstronomicalState? = null,
    /** Wind fixture values resolved over the shared display support cell for Park debris. */
    val windFixturePair: SelectedTimeWindPair? = null,
    /** Selected-time travel integrated from the wind values shown by the fixture. */
    val windFixtureDisplacement: WindPathDisplacement = WindPathDisplacement.ZERO,
) {
    /** Compatibility constructor for existing theme-only callers that supply no weather tracks. */
    @Deprecated("Catalog weather values are carried by the typed SceneReading fields")
    constructor(
        selectedInstant: Instant,
        weather: Map<String, ScenePoint<String>?>,
        intervals: Map<String, SceneInterval<String>?>,
        lightInterval: LightInterval,
        solarEvents: SolarDayEvents? = null,
    ) : this(
        selectedInstant = selectedInstant,
        lightInterval = lightInterval,
        solarEvents = solarEvents,
    )

    val lightPhase: LightPhase get() = lightInterval.phase
}

/** Normalized horizontal positions for the three fixed Park cloud tracks. */
data class ParkCloudTrackOffsets(val layer1: Double, val layer2: Double, val layer3: Double) {
    companion object {
        val ZERO = ParkCloudTrackOffsets(0.0, 0.0, 0.0)
    }
}

/** One supported speed and wind-from sample paired one-to-one at selected-time source bounds. */
data class SelectedTimeWindPair(
    val startInclusive: Instant,
    val endExclusive: Instant,
    val speedKph: Double,
    val windFromDegrees: Double,
) {
    init {
        require(startInclusive < endExclusive)
        require(speedKph.isFinite() && speedKph in 0.0..500.0)
        require(windFromDegrees.isFinite() && windFromDegrees >= 0.0 && windFromDegrees < 360.0)
    }
}

/** Downwind travel in viewport-diagonal lengths, integrated from the selected window's paired wind track. */
data class WindPathDisplacement(val xViewportLengths: Double, val yViewportLengths: Double) {
    companion object {
        val ZERO = WindPathDisplacement(0.0, 0.0)
    }
}

/** Shared ATM.4 one-to-one supported wind pairing used by cloud tracks and selected-time wind debris. */
internal class SelectedTimeWindPairTrack private constructor(val pairs: List<SelectedTimeWindPair>) {
    fun pairAt(instant: Instant): SelectedTimeWindPair? = pairs.firstOrNull {
        instant >= it.startInclusive && instant < it.endExclusive
    }

    fun displacementAt(instant: Instant): WindPathDisplacement {
        var x = 0.0
        var y = 0.0
        for (pair in pairs) {
            if (instant <= pair.startInclusive) break
            val activeEnd = minOf(instant, pair.endExclusive)
            if (activeEnd <= pair.startInclusive || pair.speedKph <= 0.0) continue
            val elapsedHours = Duration.between(pair.startInclusive, activeEnd).toNanos() / 3_600_000_000_000.0
            val speedFraction = (pair.speedKph / 50.0).coerceIn(0.0, 1.0)
            val towardRadians = (pair.windFromDegrees + 180.0) * PI / 180.0
            val distance = speedFraction * elapsedHours
            x += sin(towardRadians) * distance
            y -= cos(towardRadians) * distance
        }
        return WindPathDisplacement(x, y)
    }

    companion object {
        private const val MAX_PAIR_SEPARATION_NANOS = 3_600_000_000_000L

        fun create(window: CatalogWindow, start: Instant, end: Instant): SelectedTimeWindPairTrack {
            val speedPoints = mutableListOf<Pair<Instant, Double>>()
            val directionPoints = mutableListOf<Pair<Instant, Double>>()
            for (day in window.days) {
                val support = day.expectedFieldSupport()
                val speeds = (support[CatalogField.WIND_SPEED_KPH] as? ExpectedFieldSupport.Points)
                    ?.instants.orEmpty()
                val directions = (support[CatalogField.WIND_DIRECTION_DEGREES] as? ExpectedFieldSupport.Points)
                    ?.instants.orEmpty()
                for (slot in speeds) {
                    if (slot < start || slot >= end) continue
                    day.facts.firstOrNull { it.validTime == slot }?.windSpeedKph
                        ?.takeIf { it.isFinite() && it in 0.0..500.0 }
                        ?.let { speedPoints += slot to it }
                }
                for (slot in directions) {
                    if (slot < start || slot >= end) continue
                    day.facts.firstOrNull { it.validTime == slot }?.windDirectionDegrees
                        ?.takeIf { it.isFinite() && it >= 0.0 && it < 360.0 }
                        ?.let { directionPoints += slot to it }
                }
            }
            val speeds = speedPoints.sortedBy { it.first }
            val directions = directionPoints.sortedBy { it.first }
            val starts = mutableListOf<Triple<Instant, Double, Double>>()
            var speedIndex = 0
            var directionIndex = 0
            while (speedIndex < speeds.size && directionIndex < directions.size) {
                val speed = speeds[speedIndex]
                val direction = directions[directionIndex]
                val separationNanos = Duration.between(speed.first, direction.first).toNanos()
                when {
                    kotlin.math.abs(separationNanos) > MAX_PAIR_SEPARATION_NANOS ->
                        if (separationNanos < 0L) speedIndex++ else directionIndex++
                    else -> {
                        starts += Triple(maxOf(speed.first, direction.first), speed.second, direction.second)
                        speedIndex++
                        directionIndex++
                    }
                }
            }
            val pairs = starts.mapIndexedNotNull { index, (pairStart, speed, bearing) ->
                if (pairStart >= end) return@mapIndexedNotNull null
                val nextPairStart = starts.getOrNull(index + 1)?.first ?: end
                val pairEnd = minOf(pairStart.plusSeconds(3600), nextPairStart, end)
                if (pairStart >= pairEnd) null
                else SelectedTimeWindPair(pairStart, pairEnd, speed, bearing)
            }
            return SelectedTimeWindPairTrack(pairs)
        }
    }
}

/** Wind values paired over the support cells that resolve the fixture displayed at selected time. */
internal class SelectedTimeDisplayedWindTrack private constructor(
    private val pairs: List<SelectedTimeWindPair>,
) {
    fun pairAt(instant: Instant): SelectedTimeWindPair? = pairs.firstOrNull {
        instant >= it.startInclusive && instant < it.endExclusive
    }

    fun displacementAt(instant: Instant): WindPathDisplacement {
        var x = 0.0
        var y = 0.0
        for (pair in pairs) {
            if (instant <= pair.startInclusive) break
            val activeEnd = minOf(instant, pair.endExclusive)
            if (activeEnd <= pair.startInclusive || pair.speedKph <= 0.0) continue
            val elapsedHours = Duration.between(pair.startInclusive, activeEnd).toNanos() / 3_600_000_000_000.0
            val speedFraction = (pair.speedKph / 50.0).coerceIn(0.0, 1.0)
            val towardRadians = (pair.windFromDegrees + 180.0) * PI / 180.0
            val distance = speedFraction * elapsedHours
            x += sin(towardRadians) * distance
            y -= cos(towardRadians) * distance
        }
        return WindPathDisplacement(x, y)
    }

    companion object {
        fun create(
            speedPoints: List<ScenePoint<Double>>,
            directionPoints: List<ScenePoint<Double>>,
        ): SelectedTimeDisplayedWindTrack {
            val speeds = speedPoints.mapNotNull { point ->
                val value = point.value
                val cell = point.representativeCell
                if (point.evidence != SceneEvidence.SUPPLIED || point.sourceValidTime == null ||
                    value == null || !value.isFinite() || value !in 0.0..500.0 || cell == null
                ) null else cell to value
            }
            val directions = directionPoints.mapNotNull { point ->
                val value = point.value
                val cell = point.representativeCell
                if (point.evidence != SceneEvidence.SUPPLIED || point.sourceValidTime == null ||
                    value == null || !value.isFinite() || value < 0.0 || value >= 360.0 || cell == null
                ) null else cell to value
            }
            val pairs = speeds.flatMap { (speedCell, speedKph) ->
                directions.mapNotNull { (directionCell, windFromDegrees) ->
                    val start = maxOf(speedCell.startInclusive, directionCell.startInclusive)
                    val end = minOf(speedCell.endExclusive, directionCell.endExclusive)
                    if (start >= end) null
                    else SelectedTimeWindPair(start, end, speedKph, windFromDegrees)
                }
            }.sortedBy { it.startInclusive }
            return SelectedTimeDisplayedWindTrack(pairs)
        }
    }
}

/** Generated local-clock light segment, clipped to the requested window. */
data class LightInterval(val startInclusive: Instant, val endExclusive: Instant, val phase: LightPhase) {
    init { require(startInclusive < endExclusive) }
}

/** Selection evaluates fixed typed tracks and never moves or interpolates the selected instant. */
class SemanticScenePlan internal constructor(
    val identity: String,
    val zoneId: ZoneId,
    val windowStart: Instant,
    val windowEnd: Instant,
    private val conditions: List<ScenePoint<Set<WeatherCondition>>>,
    private val phenomena: List<ScenePoint<Set<WeatherPhenomenon>>>,
    private val visibilityKm: List<ScenePoint<Double>>,
    private val cloudCoverPercent: List<ScenePoint<Double>>,
    private val windSpeedKph: List<ScenePoint<Double>>,
    private val windDirectionDegrees: List<ScenePoint<Double>>,
    private val selectedTimeWindPairs: SelectedTimeWindPairTrack,
    private val selectedTimeDisplayedWind: SelectedTimeDisplayedWindTrack,
    private val parkCloudMotion: ParkCloudMotionTrack,
    private val precipitationChancePercent: List<ScenePoint<Double>>,
    private val precipitationRate: List<ScenePoint<PrecipitationRate>>,
    private val rainAmount: List<SceneInterval<AccumulatedMillimeters>>,
    private val totalPrecipitation: List<SceneInterval<AccumulatedMillimeters>>,
    private val snowfall: List<SceneInterval<AccumulatedSnowfallCentimeters>>,
    private val days: List<CatalogDay>,
    private val coordinates: GeoCoordinates,
    private val dailyBindingsByDate: Map<LocalDate, DailyFixtureBindings>,
    private val solarEventsByDate: Map<LocalDate, SolarDayEvents>,
    private val lunarDaysByDate: Map<LocalDate, LunarDayFacts>,
    private val lunarEvents: List<LunarEvent>,
    private val hourlyBindingResolver: HourlyFixtureBindingResolver,
) {
    /** Generate the costly twilight boundaries only when a date is first selected. */
    private val lightIntervalsByDate = ConcurrentHashMap<LocalDate, List<LightInterval>>()
    /** Solar path anchors use the same NREL model and are generated only for selected dates. */
    private val solarPathAnchorsByDate = ConcurrentHashMap<LocalDate, SolarPathAnchors>()

    fun evaluate(selectedInstant: Instant): SceneReading {
        require(selectedInstant >= windowStart && selectedInstant < windowEnd)
        val localDate = selectedInstant.atZone(zoneId).toLocalDate()
        val dailyBindings = dailyBindingsByDate.getValue(localDate)
        val lights = lightIntervalsByDate.computeIfAbsent(localDate) { date ->
            lightIntervals(
                windowStart,
                windowEnd,
                zoneId,
                days.filter { it.date == date },
                coordinates,
                solarEventsByDate.filterKeys { it == date },
            )
        }
        val events = solarEventsByDate[localDate]
        val solarPathAnchors = if (events?.hasCompleteDaylight == true) {
            solarPathAnchorsByDate.computeIfAbsent(localDate) {
                SolarPathAnchors(
                    sunrise = NrelSolarPositionModel.calculate(coordinates, requireNotNull(events.sunriseInstant)),
                    sunset = NrelSolarPositionModel.calculate(coordinates, requireNotNull(events.sunsetInstant)),
                )
            }
        } else null
        val hourlyBindings = hourlyBindingResolver.resolveAll(selectedInstant)
        val exactWindPair = selectedTimeWindPairs.pairAt(selectedInstant)
        val selectedWindSpeed = hourlyBindings.windSpeedKph.toScenePoint(
            hourlyBindings.windSpeedKph.representativeCellFrom(windSpeedKph),
        )
        val selectedWindDirection = hourlyBindings.windDirectionDegrees.toScenePoint(
            hourlyBindings.windDirectionDegrees.representativeCellFrom(windDirectionDegrees),
        )
        val displayedWindPair = selectedTimeDisplayedWind.pairAt(selectedInstant)
        val exactFixturePair = exactWindPair?.takeIf { pair ->
            selectedWindSpeed?.evidence == SceneEvidence.SUPPLIED &&
                selectedWindDirection?.evidence == SceneEvidence.SUPPLIED &&
                selectedWindSpeed.value == pair.speedKph &&
                selectedWindDirection.value == pair.windFromDegrees
        }
        return SceneReading(
            selectedInstant = selectedInstant,
            hourlyBindings = hourlyBindings,
            dailyBindings = dailyBindings,
            conditions = hourlyBindings.conditions.toScenePoint(hourlyBindings.conditions.representativeCellFrom(conditions)),
            phenomena = hourlyBindings.phenomena.toScenePoint(hourlyBindings.phenomena.representativeCellFrom(phenomena)),
            weatherEvents = days.asSequence()
                .filter { selectedInstant >= it.localStart && selectedInstant < it.localEnd }
                .flatMap { it.facts.asSequence() }
                .firstOrNull { fact ->
                    fact.events.isNotEmpty() && selectedInstant >= fact.validTime &&
                        selectedInstant < fact.validTime.plusSeconds(3600)
                }
                ?.let { fact ->
                    ScenePoint(
                        expectedSlot = fact.validTime,
                        sourceValidTime = fact.validTime,
                        value = fact.events,
                        evidence = SceneEvidence.SUPPLIED,
                        representativeCell = null,
                    )
                },
            cloudCoverPercent = hourlyBindings.cloudCoverPercent.toScenePoint(
                hourlyBindings.cloudCoverPercent.representativeCellFrom(cloudCoverPercent),
            ),
            visibilityKm = hourlyBindings.visibilityKm.toScenePoint(
                hourlyBindings.visibilityKm.representativeCellFrom(visibilityKm),
            ),
            windSpeedKph = selectedWindSpeed,
            windDirectionDegrees = selectedWindDirection,
            activeWindPair = exactWindPair,
            windDisplacement = selectedTimeWindPairs.displacementAt(selectedInstant),
            parkCloudTrackOffsets = parkCloudMotion.offsetsAt(selectedInstant),
            precipitationChancePercent = hourlyBindings.precipitationProbabilityPercent.toScenePoint(
                hourlyBindings.precipitationProbabilityPercent.representativeCellFrom(precipitationChancePercent),
            ),
            precipitationRate = hourlyBindings.precipitationRate.toScenePoint(
                hourlyBindings.precipitationRate.representativeCellFrom(precipitationRate),
            ),
            rainAmount = hourlyBindings.rainAmountMillimeters.toSceneInterval(),
            totalPrecipitation = hourlyBindings.totalPrecipitationMillimeters.toSceneInterval(),
            snowfall = hourlyBindings.snowfallCentimeters.toSceneInterval(),
            lightInterval = requireNotNull(lights.firstOrNull {
                selectedInstant >= it.startInclusive && selectedInstant < it.endExclusive
            }),
            solarEvents = solarEventsByDate[localDate],
            coordinates = coordinates,
            solarPosition = NrelSolarPositionModel.calculate(coordinates, selectedInstant),
            solarPathAnchors = solarPathAnchors,
            lunarDay = lunarDaysByDate[localDate],
            lunarEvents = lunarEvents,
            calculatedLunarState = AstronomyEngineLunarModel.calculate(coordinates, selectedInstant),
            windFixturePair = displayedWindPair ?: exactFixturePair,
            windFixtureDisplacement = when {
                displayedWindPair != null -> selectedTimeDisplayedWind.displacementAt(selectedInstant)
                exactFixturePair != null -> selectedTimeWindPairs.displacementAt(selectedInstant)
                else -> WindPathDisplacement.ZERO
            },
        )
    }
}

object SemanticSceneGenerator {
    const val VERSION = "sg9-typed-selected-scene-v9"

    fun generate(catalog: CanonicalCatalog, window: CatalogWindow, start: Instant, end: Instant): SemanticScenePlan {
        require(start < end && start >= window.startInclusive && end <= window.endExclusive)
        require(catalog.location.timeZone == window.zoneId)
        val conditions = pointTrack(window, start, end, CatalogField.CONDITIONS) { facts ->
            facts.conditions.takeIf { it.isNotEmpty() }
        }
        val phenomena = pointTrack(window, start, end, CatalogField.PHENOMENA) { facts ->
            facts.phenomena.takeIf { it.isNotEmpty() }
        }
        val visibilityKm = pointTrack(window, start, end, CatalogField.VISIBILITY_KM) { it.visibilityKm }
        val cloudCoverPercent = pointTrack(window, start, end, CatalogField.CLOUD_COVER_PERCENT) { it.cloudCoverPercent }
        val windSpeedKph = pointTrack(window, start, end, CatalogField.WIND_SPEED_KPH) { it.windSpeedKph }
        val windDirectionDegrees = pointTrack(window, start, end, CatalogField.WIND_DIRECTION_DEGREES) { it.windDirectionDegrees }
        val selectedTimeWindPairs = SelectedTimeWindPairTrack.create(window, start, end)
        val selectedTimeDisplayedWind = SelectedTimeDisplayedWindTrack.create(windSpeedKph, windDirectionDegrees)
        val parkCloudMotion = ParkCloudMotionTrack.create(start, end, selectedTimeWindPairs)
        val precipitationChancePercent = pointTrack(
            window, start, end, CatalogField.PRECIPITATION_PROBABILITY_PERCENT,
        ) { it.precipitationProbabilityPercent }
        val precipitationRate = pointTrack(window, start, end, CatalogField.PRECIPITATION_RATE) { it.precipitationRate }
        val rainAmount = intervalTrack(window, start, end, CatalogField.RAIN_AMOUNT_MILLIMETERS) { facts, bounds ->
            facts.rainAmountMillimeters?.takeIf { it.interval == bounds }
        }
        val totalPrecipitation = intervalTrack(
            window, start, end, CatalogField.TOTAL_PRECIPITATION_MILLIMETERS,
        ) { facts, bounds -> facts.totalPrecipitationMillimeters?.takeIf { it.interval == bounds } }
        val snowfall = intervalTrack(window, start, end, CatalogField.SNOWFALL_CENTIMETERS) { facts, bounds ->
            facts.snowfallCentimeters?.takeIf { it.interval == bounds }
        }
        val dailyBindingResolver = DailyFixtureBindingResolver(catalog, window)
        val dailyBindingsByDate = window.days.associate { day ->
            day.date to dailyBindingResolver.resolveDate(day.date)
        }
        val summaryDates = window.days.filter { it.dailySummary != null }.map { it.date }
        val solarEventsByDate = summaryDates.associateWith { date ->
            val binding = dailyBindingsByDate.getValue(date)
            SolarDayEvents(date, binding.sunrise.suppliedValueOrNull(), binding.sunset.suppliedValueOrNull())
        }
        val lunarDaysByDate = summaryDates.associateWith { date ->
            val binding = dailyBindingsByDate.getValue(date)
            LunarDayFacts(
                date,
                binding.moonPhase.suppliedValueOrNull(),
                binding.moonrise.suppliedValueOrNull(),
                binding.moonset.suppliedValueOrNull(),
            )
        }
        val lunarEvents = summaryDates.flatMap { date ->
            val binding = dailyBindingsByDate.getValue(date)
            listOfNotNull(
                binding.moonrise.suppliedValueOrNull()?.let { LunarEvent(date, LunarEventKind.RISE, it) },
                binding.moonset.suppliedValueOrNull()?.let { LunarEvent(date, LunarEventKind.SET, it) },
            )
        }.sortedBy { it.instant }
        val coordinates = catalog.location.coordinates
        val expectedSupportIdentity = window.days.joinToString(";") { day ->
            val fields = day.expectedFieldSupport().toSortedMap(compareBy { it.name })
            fields.entries.joinToString(",") { (field, support) ->
                val detail = when (support) {
                    is ExpectedFieldSupport.Points -> support.instants.sorted().joinToString("/")
                    is ExpectedFieldSupport.Intervals -> support.intervals.sortedBy { it.start }
                        .joinToString("/") { "${it.start}-${it.end}" }
                }
                "${field.name}=$detail"
            }.let { "${day.date}:$it" }
        }
        val dailySupportIdentity = window.days.joinToString(";") { day ->
            "${day.date}:${day.dailyCoverage.toSortedMap(compareBy { it.name })}"
        }
        val canonical = buildString {
            append(VERSION).append('|').append(catalog.datasetId.value).append('|')
            append(catalog.location).append('|').append(catalog.provenance).append('|').append(catalog.asOf)
            append('|').append(catalog.productSegments).append('|').append(start).append('|').append(end)
            append('|').append(window.zoneId.id).append('|')
            append(conditions).append('|').append(phenomena).append('|').append(visibilityKm).append('|')
                .append(cloudCoverPercent).append('|')
            append(windSpeedKph).append('|').append(windDirectionDegrees).append('|').append(parkCloudMotion.identity).append('|')
            append(precipitationChancePercent).append('|').append(precipitationRate).append('|')
            append(rainAmount).append('|').append(totalPrecipitation).append('|').append(snowfall).append('|')
            append(coordinates).append('|').append(NrelSolarPositionModel.CATALOG_DELTA_T_SECONDS).append('|')
            append(AstronomyEngineLunarModel.VERSION).append('|')
            append(SolarPhaseRules.CIVIL_TWILIGHT_ELEVATION_DEGREES).append('|')
                .append(solarEventsByDate)
                .append('|').append(lunarDaysByDate).append('|').append(lunarEvents)
            // Non-scene catalog changes still identify a new snapshot.
            append('|').append(catalog.facts.map { it.toString() }).append('|').append(catalog.dailySummaries)
            append('|').append(expectedSupportIdentity).append('|').append(dailySupportIdentity)
        }
        val digest = MessageDigest.getInstance("SHA-256").digest(canonical.toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
        return SemanticScenePlan(
            identity = "$VERSION:$digest",
            zoneId = window.zoneId,
            windowStart = start,
            windowEnd = end,
            conditions = conditions,
            phenomena = phenomena,
            visibilityKm = visibilityKm,
            cloudCoverPercent = cloudCoverPercent,
            windSpeedKph = windSpeedKph,
            windDirectionDegrees = windDirectionDegrees,
            selectedTimeWindPairs = selectedTimeWindPairs,
            selectedTimeDisplayedWind = selectedTimeDisplayedWind,
            parkCloudMotion = parkCloudMotion,
            precipitationChancePercent = precipitationChancePercent,
            precipitationRate = precipitationRate,
            rainAmount = rainAmount,
            totalPrecipitation = totalPrecipitation,
            snowfall = snowfall,
            days = window.days,
            coordinates = coordinates,
            dailyBindingsByDate = dailyBindingsByDate,
            solarEventsByDate = solarEventsByDate,
            lunarDaysByDate = lunarDaysByDate,
            lunarEvents = lunarEvents,
            hourlyBindingResolver = HourlyFixtureBindingResolver(catalog, window),
        )
    }
}

/** Adapts shared source bindings to scene values without using display cells to choose facts. */
internal fun <T> HourlyFixtureBinding<T>.toScenePoint(
    representativeCell: RepresentativeCell?,
): ScenePoint<T>? {
    return when (val result = resolution) {
        is HourlyFixtureResolution.Supplied -> {
            val point = result.expectedSupport as? HourlyExpectedSupport.Point ?: return null
            ScenePoint(
                point.slotStart,
                result.sourceValidTime,
                result.value,
                if (field.id == CatalogField.PRECIPITATION_PROBABILITY_PERCENT) SceneEvidence.PROBABILITY_ONLY
                else SceneEvidence.SUPPLIED,
                representativeCell,
            )
        }
        is HourlyFixtureResolution.Missing -> {
            val point = result.expectedSupport as? HourlyExpectedSupport.Point ?: return null
            ScenePoint(
                point.slotStart,
                null,
                null,
                if (result.reason == HourlyBindingMissingReason.FIELD_VALUE_MISSING) SceneEvidence.SUPPLIED_EMPTY
                else SceneEvidence.EXPECTED_MISSING,
                representativeCell,
            )
        }
        is HourlyFixtureResolution.Unsupported -> null
    }
}

internal fun <T> HourlyFixtureBinding<T>.representativeCellFrom(
    track: List<ScenePoint<T>>,
): RepresentativeCell? {
    val support = when (val result = resolution) {
        is HourlyFixtureResolution.Supplied -> result.expectedSupport
        is HourlyFixtureResolution.Missing -> result.expectedSupport
        is HourlyFixtureResolution.Unsupported -> null
    } as? HourlyExpectedSupport.Point ?: return null
    return track.firstOrNull { it.expectedSlot == support.slotStart }?.representativeCell
}

internal fun <T> HourlyFixtureBinding<T>.toSceneInterval(): SceneInterval<T>? {
    return when (val result = resolution) {
        is HourlyFixtureResolution.Supplied -> {
            val interval = result.expectedSupport as? HourlyExpectedSupport.Interval ?: return null
            SceneInterval(interval.bounds, result.sourceValidTime, result.value, SceneEvidence.SUPPLIED)
        }
        is HourlyFixtureResolution.Missing -> {
            val interval = result.expectedSupport as? HourlyExpectedSupport.Interval ?: return null
            SceneInterval(interval.bounds, null, null, SceneEvidence.EXPECTED_MISSING)
        }
        is HourlyFixtureResolution.Unsupported -> null
    }
}

/** Finite anchored integration of the catalog's paired Park wind points. */
internal class ParkCloudMotionTrack private constructor(
    private val segments: List<Segment>,
    val identity: String,
) {
    private data class Segment(
        val start: Instant,
        val end: Instant,
        val rates: DoubleArray,
        val startOffsets: DoubleArray,
    )

    fun offsetsAt(instant: Instant): ParkCloudTrackOffsets {
        val segment = segments.firstOrNull { instant >= it.start && instant < it.end }
            ?: return ParkCloudTrackOffsets.ZERO
        val elapsedHours = Duration.between(segment.start, instant).toNanos() / 3_600_000_000_000.0
        return ParkCloudTrackOffsets(
            wrap(segment.startOffsets[0] + segment.rates[0] * elapsedHours),
            wrap(segment.startOffsets[1] + segment.rates[1] * elapsedHours),
            wrap(segment.startOffsets[2] + segment.rates[2] * elapsedHours),
        )
    }

    companion object {
        private val fallback = doubleArrayOf(.085, -.035, .12)

        fun create(
            start: Instant,
            end: Instant,
            windPairs: SelectedTimeWindPairTrack,
        ): ParkCloudMotionTrack {
            val points = windPairs.pairs
            val intervals = mutableListOf<Pair<Instant, Pair<Instant, DoubleArray>>>()
            if (points.firstOrNull()?.startInclusive?.let { it > start } != false) {
                val first = points.firstOrNull()?.startInclusive ?: end
                if (start < first) intervals += start to (first to fallback)
            }
            for (index in points.indices) {
                val point = points[index]
                val slot = point.startInclusive
                val next = points.getOrNull(index + 1)?.startInclusive ?: end
                if (slot >= end || slot >= next) continue
                intervals += slot to (point.endExclusive to windRates(point.speedKph, point.windFromDegrees))
            }
            if (intervals.isEmpty() || intervals.last().first + Duration.between(intervals.last().first, intervals.last().second.first) < end) {
                val tailStart = intervals.lastOrNull()?.second?.first ?: start
                if (tailStart < end) intervals += tailStart to (end to fallback)
            }
            val built = mutableListOf<Segment>()
            var offsets = doubleArrayOf(0.0, 0.0, 0.0)
            for ((segmentStart, endAndRates) in intervals) {
                val (segmentEnd, rates) = endAndRates
                if (segmentStart >= segmentEnd) continue
                val effectiveStart = maxOf(segmentStart, start)
                val effectiveEnd = minOf(segmentEnd, end)
                if (effectiveStart >= effectiveEnd) continue
                if (built.lastOrNull()?.end?.let { it < effectiveStart } == true) {
                    val gapStart = built.last().end
                    built += Segment(gapStart, effectiveStart, fallback, offsets.copyOf())
                    integrate(offsets, fallback, gapStart, effectiveStart)
                }
                val base = offsets.copyOf()
                built += Segment(effectiveStart, effectiveEnd, rates, base)
                integrate(offsets, rates, effectiveStart, effectiveEnd)
            }
            if (built.isEmpty()) built += Segment(start, end, fallback, offsets.copyOf())
            else if (built.last().end < end) {
                val tail = built.last().end
                val base = offsets.copyOf()
                built += Segment(tail, end, fallback, base)
            }
            val identity = built.joinToString("|") { "${it.start}/${it.end}/${it.rates.joinToString(",")}" }
            return ParkCloudMotionTrack(built, identity)
        }

        private fun windRates(speedKph: Double, bearingDegrees: Double): DoubleArray {
            if (speedKph == 0.0) return doubleArrayOf(0.0, 0.0, 0.0)
            val horizontal = -sin(bearingDegrees * PI / 180.0)
            return doubleArrayOf(.75, 1.0, 1.25).map { multiplier ->
                ((speedKph.coerceAtMost(50.0) / 50.0) * .06 * multiplier * horizontal).coerceIn(-.06, .06)
            }.toDoubleArray()
        }

        private fun integrate(offsets: DoubleArray, rates: DoubleArray, start: Instant, end: Instant) {
            val hours = Duration.between(start, end).toNanos() / 3_600_000_000_000.0
            for (index in offsets.indices) offsets[index] += rates[index] * hours
        }

        private fun wrap(value: Double): Double = value - kotlin.math.floor(value)
    }
}

/** Build the shared SG.1 cell for one field's expected point slot. */
internal fun representativeCellForExpectedPoint(
    day: CatalogDay,
    expected: List<Instant>,
    index: Int,
    start: Instant,
    end: Instant,
    directlySupplied: Boolean,
): RepresentativeCell? {
    val slot = expected[index]
    val left = expected.getOrNull(index - 1)?.takeIf { slot.epochSecond - it.epochSecond == 3600L }
    val right = expected.getOrNull(index + 1)?.takeIf { it.epochSecond - slot.epochSecond == 3600L }
    if (left == null && right == null) return null

    val from = left?.plusSeconds(1800) ?: slot.minusSeconds(1800)
    val to = when {
        right != null -> right.minusSeconds(1800)
        index == expected.lastIndex && directlySupplied && left != null -> day.localEnd
        else -> slot.plusSeconds(1800)
    }
    val clippedStart = maxOf(from, start, day.localStart)
    val clippedEnd = minOf(to, end, day.localEnd)
    return if (clippedStart < clippedEnd) RepresentativeCell(clippedStart, clippedEnd) else null
}

private fun <T> pointTrack(
    window: CatalogWindow,
    start: Instant,
    end: Instant,
    field: CatalogField,
    valueOf: (CanonicalWeatherFacts) -> T?,
): List<ScenePoint<T>> = window.days.flatMap { day ->
    val support = day.expectedFieldSupport()[field] as? ExpectedFieldSupport.Points
        ?: return@flatMap emptyList()
    val expected = support.instants.sorted()
    expected.mapIndexed { index, slot ->
        val fact = day.facts.firstOrNull { it.validTime == slot }
        val directlySupplied = fact?.let(valueOf)
        val cell = representativeCellForExpectedPoint(
            day, expected, index, start, end, directlySupplied != null,
        )
        ScenePoint(
            expectedSlot = slot,
            sourceValidTime = slot.takeIf { directlySupplied != null },
            value = directlySupplied,
            evidence = when {
                fact == null -> SceneEvidence.EXPECTED_MISSING
                directlySupplied == null -> SceneEvidence.SUPPLIED_EMPTY
                field == CatalogField.PRECIPITATION_PROBABILITY_PERCENT -> SceneEvidence.PROBABILITY_ONLY
                else -> SceneEvidence.SUPPLIED
            },
            representativeCell = cell,
        )
    }.filter { it.expectedSlot >= start && it.expectedSlot < end || it.representativeCell != null }
}

private fun <T> intervalTrack(
    window: CatalogWindow,
    start: Instant,
    end: Instant,
    field: CatalogField,
    valueOf: (CanonicalWeatherFacts, AccumulationInterval) -> T?,
): List<SceneInterval<T>> = window.days.flatMap { day ->
    val support = day.expectedFieldSupport()[field] as? ExpectedFieldSupport.Intervals
        ?: return@flatMap emptyList()
    support.intervals.sortedBy { it.start }.map { bounds ->
        val fact = day.facts.firstOrNull { it.validTime == bounds.end && valueOf(it, bounds) != null }
        val value = fact?.let { valueOf(it, bounds) }
        SceneInterval(
            sourceBounds = bounds,
            sourceValidTime = fact?.validTime,
            value = value,
            evidence = if (value == null) SceneEvidence.EXPECTED_MISSING else SceneEvidence.SUPPLIED,
        )
    }.filter { it.sourceBounds.start < end && it.sourceBounds.end > start }
}

private fun <T> List<ScenePoint<T>>.at(selectedInstant: Instant): ScenePoint<T>? =
    firstOrNull { it.expectedSlot == selectedInstant } ?:
        firstOrNull { it.representativeCell?.endExclusive == selectedInstant &&
            any { next -> next.representativeCell?.startInclusive == selectedInstant } } ?:
        firstOrNull { point -> point.representativeCell?.let { cell ->
            selectedInstant >= cell.startInclusive && selectedInstant < cell.endExclusive
        } == true }

private fun <T> List<SceneInterval<T>>.at(selectedInstant: Instant): SceneInterval<T>? = firstOrNull {
    selectedInstant >= it.sourceBounds.start && selectedInstant < it.sourceBounds.end
}

private fun lightIntervals(
    start: Instant,
    end: Instant,
    zone: ZoneId,
    days: List<CatalogDay>,
    coordinates: GeoCoordinates,
    solarEventsByDate: Map<LocalDate, SolarDayEvents>,
): List<LightInterval> {
    val boundaries = mutableListOf(start, end)
    val civilBoundariesByDate = mutableMapOf<LocalDate, Pair<Instant?, Instant?>>()
    for (day in days) {
        if (day.localStart > start && day.localStart < end) boundaries += day.localStart
        if (day.localEnd > start && day.localEnd < end) boundaries += day.localEnd
    }
    for (events in solarEventsByDate.values) {
        if (!events.hasCompleteDaylight) continue
        val sunrise = requireNotNull(events.sunriseInstant)
        val sunset = requireNotNull(events.sunsetInstant)
        val dawnStart = findCivilBoundary(sunrise, rising = true, coordinates)
        val duskEnd = findCivilBoundary(sunset, rising = false, coordinates)
        civilBoundariesByDate[events.date] = dawnStart to duskEnd
        dawnStart?.let { boundary ->
            if (boundary > start && boundary < end) boundaries += boundary
        }
        if (sunrise > start && sunrise < end) boundaries += sunrise
        if (sunset > start && sunset < end) boundaries += sunset
        if (sunset < Instant.MAX) {
            val afterSunset = sunset.plusNanos(1)
            if (afterSunset > start && afterSunset < end) boundaries += afterSunset
        }
        duskEnd?.let { boundary ->
            if (boundary > start && boundary < end) boundaries += boundary
        }
    }
    return boundaries.distinct().sorted().zipWithNext { from, to ->
        val midpoint = from.plusNanos(Duration.between(from, to).toNanos() / 2L)
        LightInterval(from, to, phaseForGeneratedSegment(midpoint, zone, solarEventsByDate, civilBoundariesByDate))
    }
}

/** Generated boundaries already divide each day into exact solar phase bands. */
private fun phaseForGeneratedSegment(
    instant: Instant,
    zone: ZoneId,
    solarEventsByDate: Map<LocalDate, SolarDayEvents>,
    civilBoundariesByDate: Map<LocalDate, Pair<Instant?, Instant?>>,
): LightPhase {
    val date = instant.atZone(zone).toLocalDate()
    val events = solarEventsByDate[date]
    if (events == null || !events.hasCompleteDaylight) return LightPhase.UNAVAILABLE
    val sunrise = requireNotNull(events.sunriseInstant)
    val sunset = requireNotNull(events.sunsetInstant)
    val (dawnStart, duskEnd) = civilBoundariesByDate[date] ?: (null to null)
    return when {
        instant >= sunrise && instant <= sunset -> LightPhase.DAY
        instant < sunrise && dawnStart != null && instant >= dawnStart -> LightPhase.DAWN
        instant > sunset && duskEnd != null && instant < duskEnd -> LightPhase.DUSK
        else -> LightPhase.NIGHT
    }
}

/** Find the first instant entering or leaving the approved geometric civil-twilight band. */
private fun findCivilBoundary(
    event: Instant,
    rising: Boolean,
    coordinates: GeoCoordinates,
): Instant? {
    val threshold = SolarPhaseRules.CIVIL_TWILIGHT_ELEVATION_DEGREES
    var nearerInstant = event
    var nearerElevation = NrelSolarPositionModel.calculate(coordinates, event).geometricElevationDegrees
    if (nearerElevation < threshold) return null

    for (stepHours in 1L..48L) {
        val fartherInstant = if (rising) event.minusSeconds(stepHours * 3600L) else event.plusSeconds(stepHours * 3600L)
        val fartherElevation = NrelSolarPositionModel.calculate(coordinates, fartherInstant).geometricElevationDegrees
        if (fartherElevation < threshold && nearerElevation >= threshold) {
            return if (rising) {
                firstAtOrAboveCivilThreshold(fartherInstant, nearerInstant, coordinates)
            } else {
                firstBelowCivilThreshold(nearerInstant, fartherInstant, coordinates)
            }
        }
        nearerInstant = fartherInstant
        nearerElevation = fartherElevation
    }
    return null
}

private fun firstAtOrAboveCivilThreshold(
    below: Instant,
    atOrAbove: Instant,
    coordinates: GeoCoordinates,
): Instant {
    var low = below
    var high = atOrAbove
    val threshold = SolarPhaseRules.CIVIL_TWILIGHT_ELEVATION_DEGREES
    while (Duration.between(low, high).toMillis() > 1_000L) {
        val middle = low.plusNanos(Duration.between(low, high).toNanos() / 2L)
        if (NrelSolarPositionModel.calculate(coordinates, middle).geometricElevationDegrees >= threshold) high = middle
        else low = middle
    }
    return high
}

private fun firstBelowCivilThreshold(
    atOrAbove: Instant,
    below: Instant,
    coordinates: GeoCoordinates,
): Instant {
    var low = atOrAbove
    var high = below
    val threshold = SolarPhaseRules.CIVIL_TWILIGHT_ELEVATION_DEGREES
    while (Duration.between(low, high).toMillis() > 1_000L) {
        val middle = low.plusNanos(Duration.between(low, high).toNanos() / 2L)
        if (NrelSolarPositionModel.calculate(coordinates, middle).geometricElevationDegrees < threshold) high = middle
        else low = middle
    }
    return high
}
