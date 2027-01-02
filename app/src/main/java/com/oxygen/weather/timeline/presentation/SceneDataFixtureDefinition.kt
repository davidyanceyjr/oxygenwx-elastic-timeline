package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CatalogProvenance
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import java.time.Instant
import java.util.Locale

/** App-owned semantic definition for one exact hourly or daily source field. */
data class SceneDataFixtureDefinition<T>(
    val id: String,
    val source: SceneDataFixtureSource<T>,
    val canonicalUnit: String,
    val precisionDigits: Int,
    val temporalMeaning: String,
    val provenanceLimits: String,
    val missingText: String,
    val unsupportedText: String,
    val accessibleMeaning: (T) -> String,
) {
    init {
        require(id.matches(Regex("[a-z][a-z0-9]*(?:\\.[a-z0-9-]+)+")))
        require(canonicalUnit.isNotBlank() && temporalMeaning.isNotBlank())
        require(provenanceLimits.isNotBlank() && missingText.isNotBlank() && unsupportedText.isNotBlank())
        require(precisionDigits in 0..6)
    }

    fun format(value: T): String = when (value) {
        is Number -> String.format(Locale.ROOT, "% .${precisionDigits}f %s", value.toDouble(), canonicalUnit).trimStart()
        is com.oxygen.weather.timeline.data.catalog.AccumulatedMillimeters ->
            String.format(Locale.ROOT, "% .${precisionDigits}f %s", value.valueMillimeters, canonicalUnit).trimStart()
        is com.oxygen.weather.timeline.data.catalog.AccumulatedSnowfallCentimeters ->
            String.format(Locale.ROOT, "% .${precisionDigits}f %s", value.valueCentimeters, canonicalUnit).trimStart()
        is Instant -> value.toString()
        else -> value.toString()
    }
}

sealed interface SceneDataFixtureSource<T> {
    data class Hourly<T>(val field: HourlyFixtureField<T>) : SceneDataFixtureSource<T>
    data class Daily<T>(val field: DailyFixtureField<T>) : SceneDataFixtureSource<T>
}

sealed interface SceneDataFixtureBinding<out T> {
    data class Hourly<T>(val binding: HourlyFixtureBinding<T>) : SceneDataFixtureBinding<T>
    data class Daily<T>(val binding: DailyFixtureBinding<T>) : SceneDataFixtureBinding<T>
}

/** Result keeps the original typed binding intact; support and failure details remain source-specific. */
data class ResolvedSceneDataFixture<T>(
    val definition: SceneDataFixtureDefinition<T>,
    val binding: SceneDataFixtureBinding<T>,
    val catalogProvenance: CatalogProvenance,
    val presentation: SceneDataFixturePresentation,
)

data class SceneDataFixturePresentation(
    val text: String,
    val accessibleText: String,
    val value: Any?,
)

class SceneDataFixtureDefinitionResolver(
    private val catalog: CanonicalCatalog,
    private val window: CatalogWindow,
) {
    private val hourly = HourlyFixtureBindingResolver(catalog, window)
    private val daily = DailyFixtureBindingResolver(catalog, window)

    fun <T> resolve(
        definition: SceneDataFixtureDefinition<T>,
        selectedInstant: Instant,
    ): ResolvedSceneDataFixture<T> {
        val binding = when (val source = definition.source) {
            is SceneDataFixtureSource.Hourly -> SceneDataFixtureBinding.Hourly(
                hourly.resolve(source.field, selectedInstant),
            )
            is SceneDataFixtureSource.Daily -> SceneDataFixtureBinding.Daily(
                daily.resolveSelected(selectedInstant).binding(source.field),
            )
        }
        val presentation = when (binding) {
            is SceneDataFixtureBinding.Hourly -> when (val result = binding.binding.resolution) {
                is HourlyFixtureResolution.Supplied -> SceneDataFixturePresentation(
                    definition.format(result.value), definition.accessibleMeaning(result.value), result.value,
                )
                is HourlyFixtureResolution.Missing -> SceneDataFixturePresentation(
                    definition.missingText, definition.missingText, null,
                )
                is HourlyFixtureResolution.Unsupported -> SceneDataFixturePresentation(
                    definition.unsupportedText, definition.unsupportedText, null,
                )
            }
            is SceneDataFixtureBinding.Daily -> when (val result = binding.binding.resolution) {
                is DailyFixtureResolution.Supplied -> SceneDataFixturePresentation(
                    definition.format(result.value), definition.accessibleMeaning(result.value), result.value,
                )
                is DailyFixtureResolution.Missing -> SceneDataFixturePresentation(
                    definition.missingText, definition.missingText, null,
                )
                is DailyFixtureResolution.Unsupported -> SceneDataFixturePresentation(
                    definition.unsupportedText, definition.unsupportedText, null,
                )
            }
        }
        return ResolvedSceneDataFixture(definition, binding, catalog.provenance, presentation)
    }
}

/** Small foundation set; later fixture families add definitions alongside their binding slices. */
object SceneDataFixtureDefinitions {
    val HOURLY_TEMPERATURE_C = SceneDataFixtureDefinition(
        "weather.temperature", SceneDataFixtureSource.Hourly(HourlyFixtureFields.TEMPERATURE_C), "°C", 0,
        "Point value for the selected hourly support slot; source valid time is retained.",
        "Catalog provenance describes the catalog product, not per-measurement provider identity.",
        "Temperature unavailable", "Temperature unsupported",
    ) { "Temperature ${it.toInt()} degrees Celsius for the source hour" }

    val HOURLY_RAIN_MM = SceneDataFixtureDefinition(
        "weather.rain-amount", SceneDataFixtureSource.Hourly(HourlyFixtureFields.RAIN_AMOUNT_MILLIMETERS), "mm", 1,
        "Accumulation over the exact selected half-open interval; source valid time is its end.",
        "Catalog provenance describes the catalog product, not per-measurement provider identity.",
        "Rain amount unavailable", "Rain amount unsupported",
    ) { "Rain amount ${it.valueMillimeters} millimeters over its source interval" }

    val DAILY_HIGH_C = SceneDataFixtureDefinition(
        "weather.daily-high", SceneDataFixtureSource.Daily(DailyFixtureFields.TEMPERATURE_MAX_C), "°C", 0,
        "Date-valued high associated with the source date and its location-local day support.",
        "Catalog provenance is catalog-level; daily origin and derivation support remain on the binding.",
        "Daily high unavailable", "Daily high unsupported",
    ) { "Daily high ${it.toInt()} degrees Celsius" }

    val DAILY_SUNRISE = SceneDataFixtureDefinition(
        "sun.sunrise", SceneDataFixtureSource.Daily(DailyFixtureFields.SUNRISE), "instant", 0,
        "Date-associated event with exact absolute event instant and source date.",
        "Catalog provenance is catalog-level; no per-measurement provider identity is implied.",
        "Sunrise unavailable", "Sunrise unsupported",
    ) { "Sunrise at $it" }

    val DAILY_MOON_PHASE = SceneDataFixtureDefinition(
        "moon.phase", SceneDataFixtureSource.Daily(DailyFixtureFields.MOON_PHASE), "fraction", 2,
        "Date-associated fraction with no event instant or local-day interval.",
        "Catalog provenance is catalog-level; no per-measurement provider identity is implied.",
        "Moon phase unavailable", "Moon phase unsupported",
    ) { "Moon phase fraction $it for the source date" }

    val all: List<SceneDataFixtureDefinition<*>> = listOf(
        HOURLY_TEMPERATURE_C, HOURLY_RAIN_MM, DAILY_HIGH_C, DAILY_SUNRISE, DAILY_MOON_PHASE,
    )
}
