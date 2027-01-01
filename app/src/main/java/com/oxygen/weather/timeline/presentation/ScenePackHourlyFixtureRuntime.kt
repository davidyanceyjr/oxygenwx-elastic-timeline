package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.data.catalog.AccumulatedMillimeters
import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.scenepack.ScenePackDataFixtureField
import java.time.Instant
import java.util.Collections

/** One declared v6 fixture field and its app-owned field-specific hourly resolution. */
sealed interface ScenePackHourlyFixtureResult {
    val field: ScenePackDataFixtureField
    val selectedInstant: Instant

    data class PrecipitationProbability(
        val binding: HourlyFixtureBinding<Double>,
    ) : ScenePackHourlyFixtureResult {
        override val field = ScenePackDataFixtureField.PRECIPITATION_PROBABILITY
        override val selectedInstant: Instant get() = binding.selectedInstant
    }

    data class RainAmount(
        val binding: HourlyFixtureBinding<AccumulatedMillimeters>,
    ) : ScenePackHourlyFixtureResult {
        override val field = ScenePackDataFixtureField.RAIN_AMOUNT
        override val selectedInstant: Instant get() = binding.selectedInstant
    }
}

/** Selected-time results exposed to an app-owned scene runtime for the manifest's exact subset. */
class ScenePackHourlyFixtureView internal constructor(
    val selectedInstant: Instant,
    declaredFields: List<ScenePackDataFixtureField>,
    results: List<ScenePackHourlyFixtureResult>,
) {
    val declaredFields: List<ScenePackDataFixtureField> = Collections.unmodifiableList(declaredFields.toList())
    val results: List<ScenePackHourlyFixtureResult> = Collections.unmodifiableList(results.toList())

    init {
        require(this.declaredFields.isNotEmpty())
        require(this.declaredFields.size == this.results.size)
        require(this.declaredFields == this.results.map { it.field })
        require(this.results.all { it.selectedInstant == selectedInstant })
    }
}

/** Resolves only fields selected by the validated pack declaration. */
object ScenePackHourlyFixtureRuntime {
    fun resolve(
        declaredFields: List<ScenePackDataFixtureField>,
        catalog: CanonicalCatalog,
        window: CatalogWindow,
        selectedInstant: Instant,
    ): ScenePackHourlyFixtureView? {
        if (declaredFields.isEmpty()) return null
        require(declaredFields.distinct().size == declaredFields.size) { "Fixture field declarations must be unique" }

        val resolver = HourlyFixtureBindingResolver(catalog, window)
        val results = declaredFields.map { field ->
            when (field) {
                ScenePackDataFixtureField.PRECIPITATION_PROBABILITY ->
                    ScenePackHourlyFixtureResult.PrecipitationProbability(
                        resolver.resolve(HourlyFixtureFields.PRECIPITATION_PROBABILITY_PERCENT, selectedInstant),
                    )
                ScenePackDataFixtureField.RAIN_AMOUNT ->
                    ScenePackHourlyFixtureResult.RainAmount(
                        resolver.resolve(HourlyFixtureFields.RAIN_AMOUNT_MILLIMETERS, selectedInstant),
                    )
            }
        }
        return ScenePackHourlyFixtureView(selectedInstant, declaredFields, results)
    }
}
