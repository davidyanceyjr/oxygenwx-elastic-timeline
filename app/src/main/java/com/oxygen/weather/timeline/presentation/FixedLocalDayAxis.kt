package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolId
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import kotlin.math.floor
import kotlin.math.roundToLong

/** A real local-day timeline projected from its midnight boundary across a fixed viewport. */
object FixedLocalDayAxis {
    fun xForInstant(instant: Instant, bounds: LocalDayBounds, width: Double): Double {
        require(width.isFinite() && width > 0.0)
        val elapsed = InstantTimeAxis.elapsedSecondsBetween(bounds.startInclusive, bounds.endExclusive)
        val position = InstantTimeAxis.elapsedSecondsBetween(bounds.startInclusive, instant)
        return (position / elapsed * width).coerceIn(0.0, width)
    }

    /**
     * Invert a fixed-day coordinate. The exclusive next-midnight boundary is visible at the
     * right edge but never becomes a selectable instant. Catalog support is intersected with
     * the day before returning a result.
     */
    fun instantAtX(
        x: Double,
        bounds: LocalDayBounds,
        width: Double,
        supported: SupportedTimeInterval,
    ): Instant {
        require(width.isFinite() && width > 0.0)
        val selectableStart = maxOf(bounds.startInclusive, supported.startInclusive)
        val selectableEnd = minOf(bounds.endExclusive.minusNanos(1), supported.endInclusive)
        require(!selectableEnd.isBefore(selectableStart)) { "Supported interval does not intersect local day" }

        val secondsPerPixel =
            InstantTimeAxis.elapsedSecondsBetween(bounds.startInclusive, bounds.endExclusive) / width
        val projected = InstantTimeAxis.instantAtXUnbounded(
            x.coerceIn(0.0, width), bounds.startInclusive, 0.0, 1.0 / secondsPerPixel,
        ).coerceIn(selectableStart, selectableEnd)
        return projected
    }

    /** Hour boundaries that really occur in [date], including both offsets in a repeated hour. */
    fun hourlyTicks(date: LocalDate, zone: ZoneId): List<LocalHourTick> {
        val bounds = InstantTimeAxis.localDayBounds(date, zone)
        val endLocal = date.plusDays(1).atStartOfDay()
        val ticks = mutableListOf<LocalHourTick>()
        var local = date.atStartOfDay()
        while (local < endLocal) {
            val offsets = zone.rules.getValidOffsets(local)
            offsets.forEach { offset ->
                val instant = local.toInstant(offset)
                if (instant >= bounds.startInclusive && instant < bounds.endExclusive) {
                    ticks += LocalHourTick(instant, local, offset, offsets.size > 1)
                }
            }
            local = local.plusHours(1)
        }
        return ticks.sortedBy { it.instant }
    }

    /** Fixed 24-hour fixture mapping; fixture sources have no timezone or DST rules. */
    fun xForFixtureHour(hourOffset: Double, dayStartHour: Double, width: Double): Double {
        require(width.isFinite() && width > 0.0)
        val fraction = ((hourOffset - dayStartHour) / HOURS_PER_FIXTURE_DAY).coerceIn(0.0, 1.0)
        return fraction * width
    }

    fun fixtureHourAtX(
        x: Double,
        dayStartHour: Double,
        width: Double,
        maxSelectableHour: Double,
    ): Double {
        require(width.isFinite() && width > 0.0)
        val fraction = (x / width).coerceIn(0.0, 1.0)
        return (dayStartHour + fraction * HOURS_PER_FIXTURE_DAY).coerceIn(0.0, maxSelectableHour)
    }

    fun fixtureDayStart(hourOffset: Double): Double =
        floor(hourOffset / HOURS_PER_FIXTURE_DAY) * HOURS_PER_FIXTURE_DAY

    fun fixtureHourForDayAndTime(dayStartHour: Double, time: LocalTime): Double =
        dayStartHour + time.toNanoOfDay().toDouble() / NANOS_PER_HOUR

    fun fixtureDateTimeAtHour(hourOffset: Double, firstHour: LocalDateTime): LocalDateTime =
        firstHour.plusNanos((hourOffset * NANOS_PER_HOUR).roundToLong())

    private const val HOURS_PER_FIXTURE_DAY = 24.0
    private const val NANOS_PER_HOUR = 3_600_000_000_000.0
}

enum class CatalogHourlyEntryNotice { COVERAGE_CLAMPED, OUT_OF_WINDOW_FALLBACK, NO_IN_CATALOG_TARGET_TIME }

data class CatalogHourlyEntrySelection(
    val instant: Instant,
    val requestedInstant: Instant,
    val notice: CatalogHourlyEntryNotice? = null,
)

/** Resolve the current local wall-clock entry target against one true date and catalog support. */
fun resolveCatalogHourlyEntry(
    touchedDate: LocalDate,
    now: Instant,
    zone: ZoneId,
    catalogDates: Iterable<LocalDate>,
    supported: SupportedTimeInterval,
): CatalogHourlyEntrySelection {
    fun supportedDay(date: LocalDate): Pair<Instant, Instant>? {
        val bounds = InstantTimeAxis.localDayBounds(date, zone)
        val start = maxOf(bounds.startInclusive, supported.startInclusive)
        val end = minOf(bounds.endExclusive.minusNanos(1), supported.endInclusive)
        return if (end.isBefore(start)) null else start to end
    }

    val localNow = now.atZone(zone)
    fun target(date: LocalDate): Instant = if (date == localNow.toLocalDate()) {
        now
    } else {
        date.atTime(localNow.toLocalTime()).atZone(zone).toInstant()
    }
    val requested = target(touchedDate)
    val touchedBounds = supportedDay(touchedDate)
    if (touchedBounds != null) {
        val selected = requested.coerceIn(touchedBounds.first, touchedBounds.second)
        return CatalogHourlyEntrySelection(
            instant = selected,
            requestedInstant = requested,
            notice = if (selected == requested) null else CatalogHourlyEntryNotice.COVERAGE_CLAMPED,
        )
    }

    val coveredDates = catalogDates.distinct().sorted().mapNotNull { date ->
        supportedDay(date)?.let { date to it }
    }
    val fallback = coveredDates.firstOrNull { (date, bounds) -> target(date) in bounds.first..bounds.second }
    if (fallback != null) {
        return CatalogHourlyEntrySelection(
            instant = target(fallback.first),
            requestedInstant = requested,
            notice = CatalogHourlyEntryNotice.OUT_OF_WINDOW_FALLBACK,
        )
    }
    val earliest = coveredDates.firstOrNull()?.second?.first ?: supported.startInclusive
    return CatalogHourlyEntrySelection(
        instant = earliest,
        requestedInstant = requested,
        notice = CatalogHourlyEntryNotice.NO_IN_CATALOG_TARGET_TIME,
    )
}

data class LocalHourTick(
    val instant: Instant,
    val localDateTime: LocalDateTime,
    val offset: ZoneOffset,
    val ambiguous: Boolean,
)

data class HourlyWeatherCandidate<T, E : Any>(
    val time: T,
    val eventIdentity: E?,
    val symbolId: WeatherSymbolId?,
    val startsNewSequence: Boolean = false,
)

data class HourlyWeatherMarker<T, E : Any>(
    val time: T,
    val eventIdentity: E,
    val symbolId: WeatherSymbolId,
)

/** Keep the first supported event and later identity changes; missing samples restart the sequence. */
fun <T, E : Any> hourlyWeatherChangeMarkers(
    candidates: Iterable<HourlyWeatherCandidate<T, E>>,
): List<HourlyWeatherMarker<T, E>> {
    var previousSupported: E? = null
    return buildList {
        candidates.forEach { candidate ->
            if (candidate.startsNewSequence) previousSupported = null
            val identity = candidate.eventIdentity
            val symbol = candidate.symbolId
            if (identity == null || symbol == null) {
                previousSupported = null
            } else {
                if (identity != previousSupported) {
                    add(HourlyWeatherMarker(candidate.time, identity, symbol))
                }
                previousSupported = identity
            }
        }
    }
}

/** Fixture hours are complete source samples, so their event markers retain each source timestamp. */
fun fixtureHourlyWeatherChangeMarkers(
    source: ForecastSource,
): List<HourlyWeatherMarker<LocalDateTime, PresentedCondition>> = hourlyWeatherChangeMarkers(
    source.hours.map { hour ->
        HourlyWeatherCandidate(
            time = hour.time,
            eventIdentity = hour.condition,
            symbolId = hour.condition.fixtureTimelineSymbol(),
        )
    },
)

private fun PresentedCondition.fixtureTimelineSymbol(): WeatherSymbolId? = when (this) {
    PresentedCondition.CLEAR -> WeatherSymbolId.SUNNY
    PresentedCondition.PARTLY_CLOUDY -> WeatherSymbolId.PARTLY_SUNNY_CLOUDY
    PresentedCondition.CLOUDY -> WeatherSymbolId.CLOUDY_OVERCAST
    PresentedCondition.RAIN -> WeatherSymbolId.RAIN
    PresentedCondition.SNOW -> WeatherSymbolId.SNOW
    PresentedCondition.STORM -> WeatherSymbolId.THUNDERSTORM
}
