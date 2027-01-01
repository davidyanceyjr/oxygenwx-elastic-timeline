package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.data.catalog.AccumulatedMillimeters
import com.oxygen.weather.timeline.data.catalog.AccumulatedSnowfallCentimeters
import com.oxygen.weather.timeline.data.catalog.AccumulationInterval
import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CanonicalWeatherFacts
import com.oxygen.weather.timeline.data.catalog.CatalogDay
import com.oxygen.weather.timeline.data.catalog.CatalogField
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import com.oxygen.weather.timeline.data.catalog.PrecipitationRate
import com.oxygen.weather.timeline.data.catalog.WeatherCondition
import com.oxygen.weather.timeline.data.catalog.WeatherPhenomenon
import java.time.Instant

/** App-owned typed identity and canonical value extraction for one hourly fixture field. */
sealed class HourlyFixtureField<T> protected constructor(
    val id: CatalogField,
    val canonicalUnit: HourlyCanonicalUnit,
    val supportKind: HourlySupportKind,
) {
    internal abstract fun valueAt(facts: CanonicalWeatherFacts): T?
    internal open fun boundsOf(value: T): AccumulationInterval? = null
}

enum class HourlyCanonicalUnit {
    CATEGORY,
    DEGREES_CELSIUS,
    PERCENT,
    KILOMETERS_PER_HOUR,
    DEGREES,
    MILLIMETERS,
    MILLIMETERS_PER_HOUR,
    CENTIMETERS,
    HECTOPASCALS,
    KILOMETERS,
}

enum class HourlySupportKind { POINT, INTERVAL }

private class PointFixtureField<T>(
    id: CatalogField,
    unit: HourlyCanonicalUnit,
    private val read: (CanonicalWeatherFacts) -> T?,
) : HourlyFixtureField<T>(id, unit, HourlySupportKind.POINT) {
    override fun valueAt(facts: CanonicalWeatherFacts): T? = read(facts)
}

private class IntervalFixtureField<T>(
    id: CatalogField,
    unit: HourlyCanonicalUnit,
    private val read: (CanonicalWeatherFacts) -> T?,
    private val bounds: (T) -> AccumulationInterval,
) : HourlyFixtureField<T>(id, unit, HourlySupportKind.INTERVAL) {
    override fun valueAt(facts: CanonicalWeatherFacts): T? = read(facts)
    override fun boundsOf(value: T): AccumulationInterval = bounds(value)
}

private fun <T> pointField(
    id: CatalogField,
    unit: HourlyCanonicalUnit,
    read: (CanonicalWeatherFacts) -> T?,
): HourlyFixtureField<T> = PointFixtureField(id, unit, read)

private fun <T> intervalField(
    id: CatalogField,
    unit: HourlyCanonicalUnit,
    read: (CanonicalWeatherFacts) -> T?,
    bounds: (T) -> AccumulationInterval,
): HourlyFixtureField<T> = IntervalFixtureField(id, unit, read, bounds)

/** Closed descriptor set: every canonical catalog field has a typed app-owned binding. */
object HourlyFixtureFields {
    val CONDITIONS: HourlyFixtureField<Set<WeatherCondition>> = pointField(
        CatalogField.CONDITIONS, HourlyCanonicalUnit.CATEGORY,
    ) { it.conditions.takeIf { values -> values.isNotEmpty() } }
    val PHENOMENA: HourlyFixtureField<Set<WeatherPhenomenon>> = pointField(
        CatalogField.PHENOMENA, HourlyCanonicalUnit.CATEGORY,
    ) { it.phenomena.takeIf { values -> values.isNotEmpty() } }
    val TEMPERATURE_C: HourlyFixtureField<Double> = pointField(
        CatalogField.TEMPERATURE_C, HourlyCanonicalUnit.DEGREES_CELSIUS,
    ) { it.temperatureC }
    val APPARENT_TEMPERATURE_C: HourlyFixtureField<Double> = pointField(
        CatalogField.APPARENT_TEMPERATURE_C, HourlyCanonicalUnit.DEGREES_CELSIUS,
    ) { it.apparentTemperatureC }
    val PRECIPITATION_PROBABILITY_PERCENT: HourlyFixtureField<Double> = pointField(
        CatalogField.PRECIPITATION_PROBABILITY_PERCENT, HourlyCanonicalUnit.PERCENT,
    ) { it.precipitationProbabilityPercent }
    val THUNDERSTORM_PROBABILITY_PERCENT: HourlyFixtureField<Double> = pointField(
        CatalogField.THUNDERSTORM_PROBABILITY_PERCENT, HourlyCanonicalUnit.PERCENT,
    ) { it.thunderstormProbabilityPercent }
    val RELATIVE_HUMIDITY_PERCENT: HourlyFixtureField<Double> = pointField(
        CatalogField.RELATIVE_HUMIDITY_PERCENT, HourlyCanonicalUnit.PERCENT,
    ) { it.relativeHumidityPercent }
    val CLOUD_COVER_PERCENT: HourlyFixtureField<Double> = pointField(
        CatalogField.CLOUD_COVER_PERCENT, HourlyCanonicalUnit.PERCENT,
    ) { it.cloudCoverPercent }
    val WIND_SPEED_KPH: HourlyFixtureField<Double> = pointField(
        CatalogField.WIND_SPEED_KPH, HourlyCanonicalUnit.KILOMETERS_PER_HOUR,
    ) { it.windSpeedKph }
    val WIND_GUST_KPH: HourlyFixtureField<Double> = pointField(
        CatalogField.WIND_GUST_KPH, HourlyCanonicalUnit.KILOMETERS_PER_HOUR,
    ) { it.windGustKph }
    val WIND_DIRECTION_DEGREES: HourlyFixtureField<Double> = pointField(
        CatalogField.WIND_DIRECTION_DEGREES, HourlyCanonicalUnit.DEGREES,
    ) { it.windDirectionDegrees }
    val RAIN_AMOUNT_MILLIMETERS: HourlyFixtureField<AccumulatedMillimeters> = intervalField(
        CatalogField.RAIN_AMOUNT_MILLIMETERS,
        HourlyCanonicalUnit.MILLIMETERS,
        { it.rainAmountMillimeters },
        AccumulatedMillimeters::interval,
    )
    val TOTAL_PRECIPITATION_MILLIMETERS: HourlyFixtureField<AccumulatedMillimeters> = intervalField(
        CatalogField.TOTAL_PRECIPITATION_MILLIMETERS,
        HourlyCanonicalUnit.MILLIMETERS,
        { it.totalPrecipitationMillimeters },
        AccumulatedMillimeters::interval,
    )
    val PRECIPITATION_RATE: HourlyFixtureField<PrecipitationRate> = pointField(
        CatalogField.PRECIPITATION_RATE, HourlyCanonicalUnit.MILLIMETERS_PER_HOUR,
    ) { it.precipitationRate }
    val SNOWFALL_CENTIMETERS: HourlyFixtureField<AccumulatedSnowfallCentimeters> = intervalField(
        CatalogField.SNOWFALL_CENTIMETERS,
        HourlyCanonicalUnit.CENTIMETERS,
        { it.snowfallCentimeters },
        AccumulatedSnowfallCentimeters::interval,
    )
    val SNOW_DEPTH_CENTIMETERS: HourlyFixtureField<Double> = pointField(
        CatalogField.SNOW_DEPTH_CENTIMETERS, HourlyCanonicalUnit.CENTIMETERS,
    ) { it.snowDepthCentimeters }
    val SURFACE_PRESSURE_HPA: HourlyFixtureField<Double> = pointField(
        CatalogField.SURFACE_PRESSURE_HPA, HourlyCanonicalUnit.HECTOPASCALS,
    ) { it.surfacePressureHpa }
    val MEAN_SEA_LEVEL_PRESSURE_HPA: HourlyFixtureField<Double> = pointField(
        CatalogField.MEAN_SEA_LEVEL_PRESSURE_HPA, HourlyCanonicalUnit.HECTOPASCALS,
    ) { it.meanSeaLevelPressureHpa }
    val VISIBILITY_KM: HourlyFixtureField<Double> = pointField(
        CatalogField.VISIBILITY_KM, HourlyCanonicalUnit.KILOMETERS,
    ) { it.visibilityKm }

    val all: List<HourlyFixtureField<*>> = listOf(
        CONDITIONS,
        PHENOMENA,
        TEMPERATURE_C,
        APPARENT_TEMPERATURE_C,
        PRECIPITATION_PROBABILITY_PERCENT,
        THUNDERSTORM_PROBABILITY_PERCENT,
        RELATIVE_HUMIDITY_PERCENT,
        CLOUD_COVER_PERCENT,
        WIND_SPEED_KPH,
        WIND_GUST_KPH,
        WIND_DIRECTION_DEGREES,
        RAIN_AMOUNT_MILLIMETERS,
        TOTAL_PRECIPITATION_MILLIMETERS,
        PRECIPITATION_RATE,
        SNOWFALL_CENTIMETERS,
        SNOW_DEPTH_CENTIMETERS,
        SURFACE_PRESSURE_HPA,
        MEAN_SEA_LEVEL_PRESSURE_HPA,
        VISIBILITY_KM,
    )

    init {
        require(all.map { it.id }.toSet() == CatalogField.entries.toSet()) {
            "Every CatalogField must have exactly one typed hourly fixture field"
        }
    }
}

sealed interface HourlyExpectedSupport {
    data class Point(val slotStart: Instant, val slotEnd: Instant) : HourlyExpectedSupport {
        init { require(slotStart < slotEnd) }
    }

    data class Interval(val bounds: AccumulationInterval) : HourlyExpectedSupport
}

enum class HourlyBindingMissingReason {
    NO_EXPECTED_SUPPORT_AT_SELECTED_INSTANT,
    NO_FACT_AT_EXPECTED_SUPPORT,
    FIELD_VALUE_MISSING,
    INTERVAL_BOUNDS_MISMATCH,
    SELECTED_INSTANT_OUTSIDE_WINDOW,
}

enum class HourlyBindingUnsupportedReason { NO_DECLARED_FIELD_SUPPORT }

sealed interface HourlyFixtureResolution<out T> {
    data class Supplied<T>(
        val expectedSupport: HourlyExpectedSupport,
        val sourceValidTime: Instant,
        val value: T,
    ) : HourlyFixtureResolution<T>

    data class Missing(
        val expectedSupport: HourlyExpectedSupport?,
        val reason: HourlyBindingMissingReason,
    ) : HourlyFixtureResolution<Nothing>

    data class Unsupported(
        val reason: HourlyBindingUnsupportedReason,
    ) : HourlyFixtureResolution<Nothing>
}

data class HourlyFixtureBinding<T>(
    val field: HourlyFixtureField<T>,
    val selectedInstant: Instant,
    val resolution: HourlyFixtureResolution<T>,
)

/** Typed lookup over the complete app-owned hourly field set. */
class HourlyFixtureBindings internal constructor(
    val selectedInstant: Instant,
    private val byField: Map<CatalogField, HourlyFixtureBinding<*>>,
) {
    init {
        require(byField.keys == CatalogField.entries.toSet()) { "Hourly bindings must cover every CatalogField" }
        require(byField.values.all { it.selectedInstant == selectedInstant })
    }

    @Suppress("UNCHECKED_CAST")
    fun <T> binding(field: HourlyFixtureField<T>): HourlyFixtureBinding<T> =
        byField.getValue(field.id) as HourlyFixtureBinding<T>

    val conditions get() = binding(HourlyFixtureFields.CONDITIONS)
    val phenomena get() = binding(HourlyFixtureFields.PHENOMENA)
    val temperatureC get() = binding(HourlyFixtureFields.TEMPERATURE_C)
    val apparentTemperatureC get() = binding(HourlyFixtureFields.APPARENT_TEMPERATURE_C)
    val precipitationProbabilityPercent get() = binding(HourlyFixtureFields.PRECIPITATION_PROBABILITY_PERCENT)
    val thunderstormProbabilityPercent get() = binding(HourlyFixtureFields.THUNDERSTORM_PROBABILITY_PERCENT)
    val relativeHumidityPercent get() = binding(HourlyFixtureFields.RELATIVE_HUMIDITY_PERCENT)
    val cloudCoverPercent get() = binding(HourlyFixtureFields.CLOUD_COVER_PERCENT)
    val windSpeedKph get() = binding(HourlyFixtureFields.WIND_SPEED_KPH)
    val windGustKph get() = binding(HourlyFixtureFields.WIND_GUST_KPH)
    val windDirectionDegrees get() = binding(HourlyFixtureFields.WIND_DIRECTION_DEGREES)
    val rainAmountMillimeters get() = binding(HourlyFixtureFields.RAIN_AMOUNT_MILLIMETERS)
    val totalPrecipitationMillimeters get() = binding(HourlyFixtureFields.TOTAL_PRECIPITATION_MILLIMETERS)
    val precipitationRate get() = binding(HourlyFixtureFields.PRECIPITATION_RATE)
    val snowfallCentimeters get() = binding(HourlyFixtureFields.SNOWFALL_CENTIMETERS)
    val snowDepthCentimeters get() = binding(HourlyFixtureFields.SNOW_DEPTH_CENTIMETERS)
    val surfacePressureHpa get() = binding(HourlyFixtureFields.SURFACE_PRESSURE_HPA)
    val meanSeaLevelPressureHpa get() = binding(HourlyFixtureFields.MEAN_SEA_LEVEL_PRESSURE_HPA)
    val visibilityKm get() = binding(HourlyFixtureFields.VISIBILITY_KM)

    override fun equals(other: Any?): Boolean = other is HourlyFixtureBindings &&
        selectedInstant == other.selectedInstant && byField == other.byField

    override fun hashCode(): Int = 31 * selectedInstant.hashCode() + byField.hashCode()

    companion object {
        internal fun create(
            selectedInstant: Instant,
            byField: Map<CatalogField, HourlyFixtureBinding<*>>,
        ) = HourlyFixtureBindings(selectedInstant, byField)
    }
}

/** Shared hourly resolver. It never substitutes a neighboring point or interval. */
class HourlyFixtureBindingResolver(catalog: CanonicalCatalog, private val window: CatalogWindow) {
    init {
        require(catalog.location.timeZone == window.zoneId) { "Catalog and window timezones must match" }
    }

    fun resolveAll(selectedInstant: Instant): HourlyFixtureBindings = HourlyFixtureBindings.create(
        selectedInstant,
        HourlyFixtureFields.all.associate { field ->
            field.id to resolveUnchecked(field, selectedInstant)
        },
    )

    fun <T> resolve(field: HourlyFixtureField<T>, selectedInstant: Instant): HourlyFixtureBinding<T> =
        HourlyFixtureBinding(field, selectedInstant, resolveOne(field, selectedInstant))

    private fun resolveUnchecked(
        field: HourlyFixtureField<*>,
        selectedInstant: Instant,
    ): HourlyFixtureBinding<*> = resolveCaptured(field, selectedInstant)

    private fun <T> resolveCaptured(
        field: HourlyFixtureField<T>,
        selectedInstant: Instant,
    ): HourlyFixtureBinding<T> = resolve(field, selectedInstant)

    private fun <T> resolveOne(
        field: HourlyFixtureField<T>,
        selectedInstant: Instant,
    ): HourlyFixtureResolution<T> {
        val day = window.days.firstOrNull { selectedInstant >= it.localStart && selectedInstant < it.localEnd }
            ?: return HourlyFixtureResolution.Missing(null, HourlyBindingMissingReason.SELECTED_INSTANT_OUTSIDE_WINDOW)
        val declared = day.expectedFieldSupport()[field.id]
            ?: return HourlyFixtureResolution.Unsupported(HourlyBindingUnsupportedReason.NO_DECLARED_FIELD_SUPPORT)
        return when (field.supportKind) {
            HourlySupportKind.POINT -> resolvePoint(field, day, declared, selectedInstant)
            HourlySupportKind.INTERVAL -> resolveInterval(field, day, declared, selectedInstant)
        }
    }

    private fun <T> resolvePoint(
        field: HourlyFixtureField<T>,
        day: CatalogDay,
        declared: ExpectedFieldSupport,
        selectedInstant: Instant,
    ): HourlyFixtureResolution<T> {
        val points = declared as? ExpectedFieldSupport.Points
            ?: error("${field.id} must declare point support")
        val slot = points.instants.asSequence()
            .filter { selectedInstant >= it && selectedInstant < it.plusSeconds(3600) }
            .maxOrNull()
            ?: return HourlyFixtureResolution.Missing(
                null,
                HourlyBindingMissingReason.NO_EXPECTED_SUPPORT_AT_SELECTED_INSTANT,
            )
        val support = HourlyExpectedSupport.Point(slot, slot.plusSeconds(3600))
        val fact = day.facts.firstOrNull { it.validTime == slot }
            ?: return HourlyFixtureResolution.Missing(support, HourlyBindingMissingReason.NO_FACT_AT_EXPECTED_SUPPORT)
        val value = field.valueAt(fact)
            ?: return HourlyFixtureResolution.Missing(support, HourlyBindingMissingReason.FIELD_VALUE_MISSING)
        return HourlyFixtureResolution.Supplied(support, fact.validTime, value)
    }

    private fun <T> resolveInterval(
        field: HourlyFixtureField<T>,
        day: CatalogDay,
        declared: ExpectedFieldSupport,
        selectedInstant: Instant,
    ): HourlyFixtureResolution<T> {
        val intervals = declared as? ExpectedFieldSupport.Intervals
            ?: error("${field.id} must declare interval support")
        val bounds = intervals.intervals.firstOrNull { selectedInstant >= it.start && selectedInstant < it.end }
            ?: return HourlyFixtureResolution.Missing(
                null,
                HourlyBindingMissingReason.NO_EXPECTED_SUPPORT_AT_SELECTED_INSTANT,
            )
        val support = HourlyExpectedSupport.Interval(bounds)
        val fact = day.facts.firstOrNull { it.validTime == bounds.end }
            ?: return HourlyFixtureResolution.Missing(support, HourlyBindingMissingReason.NO_FACT_AT_EXPECTED_SUPPORT)
        val value = field.valueAt(fact)
            ?: return HourlyFixtureResolution.Missing(support, HourlyBindingMissingReason.FIELD_VALUE_MISSING)
        if (field.boundsOf(value) != bounds) {
            return HourlyFixtureResolution.Missing(support, HourlyBindingMissingReason.INTERVAL_BOUNDS_MISMATCH)
        }
        return HourlyFixtureResolution.Supplied(support, fact.validTime, value)
    }
}
