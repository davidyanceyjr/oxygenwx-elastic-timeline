package com.oxygen.weather.timeline.data.catalog

import java.net.URI
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Test

class PlaceSearchSceneDisplayLabelTest {
    @Test
    fun sceneLabelDropsCountryAndUsesCompactAdministrativeContext() {
        assertEquals("Boston, MA", candidate("Boston", "United States", "US", "Massachusetts").sceneDisplayLabel)
        assertEquals("Florence, Tuscany", candidate(
            "Florence", "Italy", "IT", "Tuscany", "Province of Florence", "Florence",
        ).sceneDisplayLabel)
        assertEquals("Kingston, St. Andrew, Par.", candidate(
            "Kingston", "Jamaica", "JM", "Parish of St. Andrew",
        ).sceneDisplayLabel)
    }

    private fun candidate(
        name: String,
        countryName: String,
        countryCode: String,
        vararg administrativeAreas: String,
    ) = PlaceSearchCandidate(
        name = name,
        countryName = countryName,
        countryCode = countryCode,
        administrativeAreas = administrativeAreas.toList(),
        coordinates = GeoCoordinates(42.3601, -71.0589),
        timeZone = ZoneId.of("America/New_York"),
        sourceReference = "test",
        attribution = PlaceSearchAttribution(
            sourceName = "Test",
            sourceUrl = URI("https://example.org/source"),
            licenseName = "Test license",
            licenseUrl = URI("https://example.org/license"),
            changesMadeNotice = null,
        ),
    )
}
