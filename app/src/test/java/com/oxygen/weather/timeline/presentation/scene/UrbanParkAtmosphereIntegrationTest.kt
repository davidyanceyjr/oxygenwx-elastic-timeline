package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.data.catalog.WeatherCondition
import com.oxygen.weather.timeline.data.catalog.WeatherEventFact
import com.oxygen.weather.timeline.data.catalog.WeatherEventId
import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolId
import java.time.Instant
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UrbanParkAtmosphereIntegrationTest {
    private val zone = ZoneId.of("America/Chicago")

    @Test
    fun `production composition gives each weather role one ordered owner`() {
        val selected = Instant.parse("2026-10-28T14:00:00Z")
        val park = composition(
            reading(selected, conditions = setOf(WeatherCondition.RAIN), events = listOf(event(WeatherEventId.FOG))),
            WeatherSymbolId.CLOUDY_OVERCAST,
        )

        assertEquals(park.layerOrder.size, park.layerOrder.toSet().size)
        assertEquals(1, park.layerOrder.count { it == UrbanParkLayer.FOG_HAZE })
        assertEquals(1, park.layerOrder.count { it == UrbanParkLayer.CLOUD_LAYER_1 })
        assertEquals(1, park.layerOrder.count { it == UrbanParkLayer.CLOUD_LAYER_2 })
        assertEquals(1, park.layerOrder.count { it == UrbanParkLayer.CLOUD_LAYER_3 })
        assertEquals(1, park.layerOrder.count { it == UrbanParkLayer.PRECIPITATION_FAR })
        assertEquals(1, park.layerOrder.count { it == UrbanParkLayer.PRECIPITATION_NEAR })
    }

    @Test
    fun `fog and haze pass requires a supplied supported event`() {
        val selected = Instant.parse("2026-10-28T14:00:00Z")
        val fog = composition(reading(selected, events = listOf(event(WeatherEventId.FOG))), WeatherSymbolId.FOG)
        val neutral = composition(reading(selected, visibility = .3), WeatherSymbolId.CLOUDY_OVERCAST)
        val unsupported = composition(
            reading(selected, events = listOf(event(WeatherEventId.MIST)), visibility = .3),
            WeatherSymbolId.MIST,
        )

        assertTrue(UrbanParkLayer.FOG_HAZE in fog.layerOrder)
        assertFalse(UrbanParkLayer.FOG_HAZE in neutral.layerOrder)
        assertFalse(UrbanParkLayer.FOG_HAZE in unsupported.layerOrder)
    }

    @Test
    fun `near and far precipitation passes appear conditionally in depth order`() {
        val selected = Instant.parse("2026-10-28T14:00:00Z")
        for ((condition, symbol) in listOf(
            WeatherCondition.RAIN to WeatherSymbolId.RAIN,
            WeatherCondition.SNOW to WeatherSymbolId.SNOW,
        )) {
            val park = composition(
                reading(selected, conditions = setOf(condition)),
                symbol,
            )
            val far = park.layerOrder.indexOf(UrbanParkLayer.PRECIPITATION_FAR)
            val near = park.layerOrder.indexOf(UrbanParkLayer.PRECIPITATION_NEAR)
            assertTrue(far >= 0)
            assertTrue(near > far)
            assertTrue(
                UrbanParkLayer.PRECIPITATION_FAR.backToFrontPosition <
                    UrbanParkLayer.MIDDLEGROUND.backToFrontPosition,
            )
            assertTrue(
                UrbanParkLayer.PRECIPITATION_NEAR.backToFrontPosition >
                    UrbanParkLayer.FOREGROUND.backToFrontPosition,
            )
        }

        val clear = composition(reading(selected), WeatherSymbolId.SUNNY)
        assertFalse(UrbanParkLayer.PRECIPITATION_FAR in clear.layerOrder)
        assertFalse(UrbanParkLayer.PRECIPITATION_NEAR in clear.layerOrder)
    }

    @Test
    fun `bundled wind debris passes surround the Park scene planes`() {
        val selected = Instant.parse("2026-10-28T14:00:00Z")
        val park = composition(reading(selected), WeatherSymbolId.SUNNY)

        val behind = park.layerOrder.indexOf(UrbanParkLayer.WIND_DEBRIS_BEHIND_MIDDLEGROUND)
        val middleground = park.layerOrder.indexOf(UrbanParkLayer.MIDDLEGROUND)
        val between = park.layerOrder.indexOf(UrbanParkLayer.WIND_DEBRIS_BETWEEN_PLANES)
        val foreground = park.layerOrder.indexOf(UrbanParkLayer.FOREGROUND)
        val inFront = park.layerOrder.indexOf(UrbanParkLayer.WIND_DEBRIS_IN_FRONT)

        assertTrue(behind >= 0)
        assertTrue(behind < middleground)
        assertTrue(middleground < between)
        assertTrue(between < foreground)
        assertTrue(foreground < inFront)
        assertEquals(1, park.layerOrder.count { it == UrbanParkLayer.WIND_DEBRIS_BEHIND_MIDDLEGROUND })
        assertEquals(1, park.layerOrder.count { it == UrbanParkLayer.WIND_DEBRIS_BETWEEN_PLANES })
        assertEquals(1, park.layerOrder.count { it == UrbanParkLayer.WIND_DEBRIS_IN_FRONT })
    }

    @Test
    fun `all Park composition inputs use the selected instant`() {
        val selected = Instant.parse("2026-10-28T21:00:00Z")
        val park = composition(reading(selected), WeatherSymbolId.SUNNY)

        assertEquals(selected, park.selectedInstant)
        assertEquals(selected, park.firstCity.selectedInstant)
        assertEquals(selected, park.firstCity.weatherDecision.reading.selectedInstant)
        assertEquals(selected, park.wallReader.selectedInstant)
    }

    private fun composition(reading: SceneReading, symbol: WeatherSymbolId): UrbanParkComposition {
        val firstCity = FirstCityTheme.compose(reading, zone)
        return UrbanParkComposition(
            firstCity = firstCity,
            selectedWeatherSymbolId = symbol,
            wallReader = UrbanParkWallReader(
                selectedInstant = reading.selectedInstant,
                weatherSymbolId = symbol,
                description = symbol.label,
                currentTemperature = null,
                feelsLikeTemperature = null,
            ),
        )
    }

    private fun reading(
        selected: Instant,
        conditions: Set<WeatherCondition>? = null,
        events: List<WeatherEventFact>? = null,
        visibility: Double? = null,
    ) = SceneReading(
        selectedInstant = selected,
        conditions = conditions?.let {
            ScenePoint(selected, selected, it, SceneEvidence.SUPPLIED, null)
        },
        weatherEvents = events?.let {
            ScenePoint(selected, selected, it, SceneEvidence.SUPPLIED, null)
        },
        visibilityKm = visibility?.let {
            ScenePoint(selected, selected, it, SceneEvidence.SUPPLIED, null)
        },
        lightInterval = LightInterval(selected.minusSeconds(3600), selected.plusSeconds(3600), LightPhase.DAY),
    )

    private fun event(id: WeatherEventId) = WeatherEventFact(id = id, provider = "test-provider")
}
