package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.data.catalog.AccumulationInterval
import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CatalogField
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.catalog.CoverageStatus
import com.oxygen.weather.timeline.data.catalog.DailyCatalogField
import com.oxygen.weather.timeline.data.catalog.DailyValueOrigin
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import com.oxygen.weather.timeline.data.catalog.ProviderDailySummary
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.util.Collections

/** App-owned identity, unit, and source-field mapping for the OX-FIX.4 daily fields. */
class DailyFixtureField<T> internal constructor(
    val id: DailyCatalogField,
    val canonicalUnit: DailyCanonicalUnit,
    val hasLocalDaySupport: Boolean,
    val isEventInstant: Boolean = false,
    internal val temperatureExtreme: DailyTemperatureExtreme? = null,
    internal val providerValue: (ProviderDailySummary) -> T?,
)

enum class DailyCanonicalUnit { DEGREES_CELSIUS, INSTANT, FRACTION }
internal enum class DailyTemperatureExtreme { MAXIMUM, MINIMUM }

object DailyFixtureFields {
    val TEMPERATURE_MAX_C = DailyFixtureField(
        DailyCatalogField.TEMPERATURE_MAX_C,
        DailyCanonicalUnit.DEGREES_CELSIUS,
        hasLocalDaySupport = true,
        temperatureExtreme = DailyTemperatureExtreme.MAXIMUM,
    ) { it.temperatureMaxC }
    val TEMPERATURE_MIN_C = DailyFixtureField(
        DailyCatalogField.TEMPERATURE_MIN_C,
        DailyCanonicalUnit.DEGREES_CELSIUS,
        hasLocalDaySupport = true,
        temperatureExtreme = DailyTemperatureExtreme.MINIMUM,
    ) { it.temperatureMinC }
    val SUNRISE = DailyFixtureField(
        DailyCatalogField.SUNRISE,
        DailyCanonicalUnit.INSTANT,
        hasLocalDaySupport = false,
        isEventInstant = true,
    ) { it.sunriseInstant }
    val SUNSET = DailyFixtureField(
        DailyCatalogField.SUNSET,
        DailyCanonicalUnit.INSTANT,
        hasLocalDaySupport = false,
        isEventInstant = true,
    ) { it.sunsetInstant }
    val MOONRISE = DailyFixtureField(
        DailyCatalogField.MOONRISE,
        DailyCanonicalUnit.INSTANT,
        hasLocalDaySupport = false,
        isEventInstant = true,
    ) { it.moonriseInstant }
    val MOONSET = DailyFixtureField(
        DailyCatalogField.MOONSET,
        DailyCanonicalUnit.INSTANT,
        hasLocalDaySupport = false,
        isEventInstant = true,
    ) { it.moonsetInstant }
    val MOON_PHASE = DailyFixtureField(
        DailyCatalogField.MOON_PHASE,
        DailyCanonicalUnit.FRACTION,
        hasLocalDaySupport = false,
    ) { it.moonPhase }

    val all: List<DailyFixtureField<*>> = listOf(
        TEMPERATURE_MAX_C,
        TEMPERATURE_MIN_C,
        SUNRISE,
        SUNSET,
        MOONRISE,
        MOONSET,
        MOON_PHASE,
    )

    init {
        require(all.map { it.id }.toSet().size == all.size)
    }
}

enum class DailyBindingMissingReason {
    SOURCE_DATE_OUTSIDE_WINDOW,
    NO_DAILY_SUMMARY,
    DAILY_FIELD_VALUE_MISSING,
    NO_COMPLETE_HOURLY_TEMPERATURE_SUPPORT,
}

enum class DailyBindingUnsupportedReason { NO_DECLARED_DAILY_OR_HOURLY_SUPPORT }

sealed interface DailyFixtureResolution<out T> {
    data class Supplied<T>(
        val value: T,
        /** Exact event instant for sun/moon event fields; null for date-valued fields. */
        val validInstant: Instant?,
        val origin: DailyValueOrigin,
        /** Present only when a missing daily temperature was derived from hourly temperatures. */
        val derivationSupport: ExpectedFieldSupport? = null,
    ) : DailyFixtureResolution<T>

    data class Missing(
        val reason: DailyBindingMissingReason,
    ) : DailyFixtureResolution<Nothing>

    data class Unsupported(
        val reason: DailyBindingUnsupportedReason,
    ) : DailyFixtureResolution<Nothing>
}

/** One field resolved for a source LocalDate in the catalog's own timezone. */
data class DailyFixtureBinding<T>(
    val field: DailyFixtureField<T>,
    val sourceDate: LocalDate,
    val locationTimeZone: ZoneId,
    /** Real IANA local-day support for daily temperature values; events/phase are date-associated. */
    val localDateSupport: AccumulationInterval?,
    val expectedDailySupport: Boolean,
    val resolution: DailyFixtureResolution<T>,
)

/** Typed, complete set of OX-FIX.4 fields for one location-local date. */
class DailyFixtureBindings internal constructor(
    val sourceDate: LocalDate,
    val locationTimeZone: ZoneId,
    byField: Map<DailyCatalogField, DailyFixtureBinding<*>>,
) {
    private val byField = Collections.unmodifiableMap(byField.toMap())

    init {
        require(this.byField.keys == DailyFixtureFields.all.map { it.id }.toSet()) {
            "Daily bindings must cover every OX-FIX.4 field"
        }
        require(this.byField.values.all {
            it.sourceDate == sourceDate && it.locationTimeZone == locationTimeZone
        })
    }

    val all: List<DailyFixtureBinding<*>> = Collections.unmodifiableList(
        DailyFixtureFields.all.map { this.byField.getValue(it.id) },
    )

    @Suppress("UNCHECKED_CAST")
    fun <T> binding(field: DailyFixtureField<T>): DailyFixtureBinding<T> =
        byField.getValue(field.id) as DailyFixtureBinding<T>

    val temperatureMaxC get() = binding(DailyFixtureFields.TEMPERATURE_MAX_C)
    val temperatureMinC get() = binding(DailyFixtureFields.TEMPERATURE_MIN_C)
    val sunrise get() = binding(DailyFixtureFields.SUNRISE)
    val sunset get() = binding(DailyFixtureFields.SUNSET)
    val moonrise get() = binding(DailyFixtureFields.MOONRISE)
    val moonset get() = binding(DailyFixtureFields.MOONSET)
    val moonPhase get() = binding(DailyFixtureFields.MOON_PHASE)
}

/** Resolves only a matching date in the location-scoped catalog window. */
class DailyFixtureBindingResolver(catalog: CanonicalCatalog, private val window: CatalogWindow) {
    private val zoneId = catalog.location.timeZone

    init {
        require(zoneId == window.zoneId) { "Catalog and window timezones must match" }
    }

    fun resolveSelected(selectedInstant: Instant): DailyFixtureBindings =
        resolveDate(selectedInstant.atZone(zoneId).toLocalDate())

    fun resolveDate(sourceDate: LocalDate): DailyFixtureBindings = DailyFixtureBindings(
        sourceDate = sourceDate,
        locationTimeZone = zoneId,
        byField = DailyFixtureFields.all.associate { field ->
            field.id to resolveOne(field, sourceDate)
        },
    )

    private fun <T> resolveOne(
        field: DailyFixtureField<T>,
        sourceDate: LocalDate,
    ): DailyFixtureBinding<T> {
        val day = window.days.firstOrNull { it.date == sourceDate }
            ?: return DailyFixtureBinding(
                field,
                sourceDate,
                zoneId,
                null,
                expectedDailySupport = false,
                DailyFixtureResolution.Missing(DailyBindingMissingReason.SOURCE_DATE_OUTSIDE_WINDOW),
            )
        val daySupport = AccumulationInterval(day.localStart, day.localEnd)
        val expectedDaily = field.id in day.dailyCoverage
        val dateSupport = daySupport.takeIf { field.hasLocalDaySupport }
        val resolution = if (field.temperatureExtreme != null) {
            resolveTemperature(field, day, expectedDaily)
        } else {
            resolveDateField(field, day, expectedDaily)
        }
        return DailyFixtureBinding(field, sourceDate, zoneId, dateSupport, expectedDaily, resolution)
    }

    private fun <T> resolveDateField(
        field: DailyFixtureField<T>,
        day: com.oxygen.weather.timeline.data.catalog.CatalogDay,
        expectedDaily: Boolean,
    ): DailyFixtureResolution<T> {
        if (!expectedDaily) {
            return DailyFixtureResolution.Unsupported(
                DailyBindingUnsupportedReason.NO_DECLARED_DAILY_OR_HOURLY_SUPPORT,
            )
        }
        val summary = day.dailySummary
            ?: return DailyFixtureResolution.Missing(DailyBindingMissingReason.NO_DAILY_SUMMARY)
        if (day.dailyCoverage[field.id] != CoverageStatus.COMPLETE) {
            return DailyFixtureResolution.Missing(DailyBindingMissingReason.DAILY_FIELD_VALUE_MISSING)
        }
        val value = field.providerValue(summary)
            ?: return DailyFixtureResolution.Missing(DailyBindingMissingReason.DAILY_FIELD_VALUE_MISSING)
        return DailyFixtureResolution.Supplied(
            value = value,
            validInstant = if (field.isEventInstant) value as Instant else null,
            origin = summary.origin,
        )
    }

    private fun <T> resolveTemperature(
        field: DailyFixtureField<T>,
        day: com.oxygen.weather.timeline.data.catalog.CatalogDay,
        expectedDaily: Boolean,
    ): DailyFixtureResolution<T> {
        val summary = day.dailySummary
        val providerValue = summary?.takeIf {
            day.dailyCoverage[field.id] == CoverageStatus.COMPLETE
        }?.let(field.providerValue)
        if (providerValue != null) {
            return DailyFixtureResolution.Supplied(providerValue, validInstant = null, origin = summary.origin)
        }

        val derivationSupport = day.expectedFieldSupport()[CatalogField.TEMPERATURE_C]
        if (day.fieldCoverage[CatalogField.TEMPERATURE_C] == CoverageStatus.COMPLETE &&
            derivationSupport is ExpectedFieldSupport.Points
        ) {
            val values = day.facts.asSequence()
                .filter { it.validTime >= day.localStart && it.validTime < day.localEnd }
                .mapNotNull { it.temperatureC }
                .toList()
            val extreme = when (field.temperatureExtreme) {
                DailyTemperatureExtreme.MAXIMUM -> values.maxOrNull()
                DailyTemperatureExtreme.MINIMUM -> values.minOrNull()
                null -> null
            }
            if (extreme != null) {
                @Suppress("UNCHECKED_CAST")
                return DailyFixtureResolution.Supplied(
                    value = extreme as T,
                    validInstant = null,
                    origin = DailyValueOrigin.DERIVED,
                    derivationSupport = derivationSupport,
                )
            }
        }

        if (!expectedDaily && derivationSupport == null) {
            return DailyFixtureResolution.Unsupported(
                DailyBindingUnsupportedReason.NO_DECLARED_DAILY_OR_HOURLY_SUPPORT,
            )
        }
        val reason = when {
            summary == null && expectedDaily -> DailyBindingMissingReason.NO_DAILY_SUMMARY
            summary != null && expectedDaily -> DailyBindingMissingReason.DAILY_FIELD_VALUE_MISSING
            else -> DailyBindingMissingReason.NO_COMPLETE_HOURLY_TEMPERATURE_SUPPORT
        }
        return DailyFixtureResolution.Missing(reason)
    }
}

fun <T> DailyFixtureBinding<T>.suppliedValueOrNull(): T? =
    (resolution as? DailyFixtureResolution.Supplied<T>)?.value
