package com.oxygen.weather.timeline.data.debug

import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CatalogLoadRequest
import com.oxygen.weather.timeline.data.catalog.CatalogLoadResult
import com.oxygen.weather.timeline.data.catalog.CatalogLocation
import com.oxygen.weather.timeline.data.catalog.CatalogRecording
import com.oxygen.weather.timeline.data.catalog.CatalogField
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import com.oxygen.weather.timeline.data.catalog.SimulatedCatalogSource
import com.oxygen.weather.timeline.data.catalog.WeatherCondition
import com.oxygen.weather.timeline.data.catalog.WeatherEventFact
import com.oxygen.weather.timeline.data.catalog.WeatherEventId
import com.oxygen.weather.timeline.data.catalog.CanonicalWeatherFacts
import java.time.Instant

/** Eight typed visibility and wind facts for installed SG.11d review. */
internal object DebugSg11VisibilityWindCatalogFixture {
    const val COMPARISON_VISIBILITY_KM = 0.3
    const val FOG_HOUR = 9
    const val NEUTRAL_VISIBILITY_HOUR = 16
    val ids = listOf(
        WeatherEventId.MIST, WeatherEventId.FOG, WeatherEventId.FREEZING_FOG,
        WeatherEventId.HAZE_SMOKE, WeatherEventId.DUST_SAND_ASH,
        WeatherEventId.WINDY_GUSTY, WeatherEventId.BLOWING_SNOW, WeatherEventId.BLIZZARD,
    )
    val expectedEvents = ids.indices.map { index ->
        val sourceCode = listOf(null, 45, 48, null, null, null, null, null)[index]
        val description = listOf(null, "Fog", "Depositing rime fog", null, null, null, null, null)[index]
        WeatherEventFact(ids[index], sourceCode = sourceCode, provider = "oxygen-debug-sg11",
            documentedCodeDescription = description,
            descriptionSource = description?.let { "open-meteo:forecast-api-weather-code-table" })
    }
    val asOf: Instant = Instant.parse(DebugCatalogActivity.CHICAGO_REPLAY_AS_OF)

    suspend fun recording(location: CatalogLocation): CatalogRecording {
        val dataset = DatasetId(DebugCatalogActivity.SG11_VISIBILITY_WIND_REPLAY_ID)
        val result = SimulatedCatalogSource().load(CatalogLoadRequest(location, dataset, asOf))
        val baseline = when (result) {
            is CatalogLoadResult.Success -> CatalogRecording(result.catalog, result.expectedSupport, result.dailyExpectedSupport)
            is CatalogLoadResult.Partial -> CatalogRecording(result.catalog, result.expectedSupport, result.dailyExpectedSupport)
            else -> error("SG.11 Visibility and wind baseline unavailable")
        }
        val date = asOf.atZone(location.timeZone).toLocalDate()
        val instants = ids.indices.map { index -> date.atTime(8 + index, 0).atZone(location.timeZone).toInstant() }
        val visibilityInstants = setOf(
            date.atTime(FOG_HOUR, 0).atZone(location.timeZone).toInstant(),
            date.atTime(NEUTRAL_VISIBILITY_HOUR, 0).atZone(location.timeZone).toInstant(),
        )
        require(instants.all { time -> baseline.catalog.facts.any { it.validTime == time } })
        require(visibilityInstants.all { time -> baseline.catalog.facts.any { it.validTime == time } })
        val eventByTime = instants.indices.associate { instants[it] to expectedEvents[it] }
        val facts = baseline.catalog.facts.map { fact ->
            val event = eventByTime[fact.validTime]
            val withEvents = if (event == null) fact.withEvents(emptyList(), null) else fact.withEvents(listOf(event), 0,
                if (event.id == WeatherEventId.FOG || event.id == WeatherEventId.FREEZING_FOG)
                    setOf(WeatherCondition.CLOUDY) else emptySet())
            if (fact.validTime in visibilityInstants) withEvents.withVisibility(COMPARISON_VISIBILITY_KM)
            else withEvents
        }
        val source = baseline.catalog
        val catalog = CanonicalCatalog(source.location, source.datasetId, source.provenance, source.asOf,
            facts, source.productSegments, source.dailySummaries)
        val supportForDate = baseline.expectedSupport[date].orEmpty().toMutableMap()
        val existingVisibility = (supportForDate[CatalogField.VISIBILITY_KM] as? ExpectedFieldSupport.Points)
            ?.instants.orEmpty()
        supportForDate[CatalogField.VISIBILITY_KM] = ExpectedFieldSupport.Points(existingVisibility + visibilityInstants)
        return baseline.copy(catalog = catalog, expectedSupport = baseline.expectedSupport + (date to supportForDate))
    }

    private fun CanonicalWeatherFacts.withVisibility(valueKm: Double): CanonicalWeatherFacts = CanonicalWeatherFacts(
        validTime = validTime,
        conditions = conditions,
        phenomena = phenomena,
        temperatureC = temperatureC,
        precipitationProbabilityPercent = precipitationProbabilityPercent,
        thunderstormProbabilityPercent = thunderstormProbabilityPercent,
        relativeHumidityPercent = relativeHumidityPercent,
        cloudCoverPercent = cloudCoverPercent,
        windSpeedKph = windSpeedKph,
        windGustKph = windGustKph,
        windDirectionDegrees = windDirectionDegrees,
        rainAmountMillimeters = rainAmountMillimeters,
        totalPrecipitationMillimeters = totalPrecipitationMillimeters,
        precipitationRate = precipitationRate,
        snowfallCentimeters = snowfallCentimeters,
        snowDepthCentimeters = snowDepthCentimeters,
        surfacePressureHpa = surfacePressureHpa,
        meanSeaLevelPressureHpa = meanSeaLevelPressureHpa,
        visibilityKm = valueKm,
        events = events,
        primaryEventIndex = primaryEventIndex,
        sourceWeatherCode = sourceWeatherCode,
        apparentTemperatureC = apparentTemperatureC,
    )
}
