package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.data.catalog.AccumulatedMillimeters
import com.oxygen.weather.timeline.data.catalog.AccumulationInterval
import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CanonicalWeatherFacts
import com.oxygen.weather.timeline.data.catalog.CatalogField
import com.oxygen.weather.timeline.data.catalog.CatalogLocation
import com.oxygen.weather.timeline.data.catalog.CatalogOrigin
import com.oxygen.weather.timeline.data.catalog.CatalogProductKind
import com.oxygen.weather.timeline.data.catalog.CatalogProvenance
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.catalog.CatalogWindowResult
import com.oxygen.weather.timeline.data.catalog.DailyCatalogField
import com.oxygen.weather.timeline.data.catalog.DailyValueOrigin
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import com.oxygen.weather.timeline.data.catalog.LocationId
import com.oxygen.weather.timeline.data.catalog.ProviderDailySummary
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SceneDataFixtureDefinitionTest {
    private val zone = ZoneId.of("America/Chicago")
    private val date = LocalDate.parse("2026-10-28")
    private val start = date.atStartOfDay(zone).toInstant()
    private val end = date.plusDays(1).atStartOfDay(zone).toInstant()
    private val selected = start.plusSeconds(19 * 3600L + 1800L)

    @Test
    fun definitionsDelegateAndKeepTypedSupportMissingnessAndPresentation() {
        val interval = AccumulationInterval(start.plusSeconds(19 * 3600L), start.plusSeconds(20 * 3600L))
        val event = Instant.parse("2026-10-28T12:13:14Z")
        val summary = ProviderDailySummary(
            date = date,
            support = AccumulationInterval(start, end),
            temperatureMaxC = 0.0,
            sunriseInstant = event,
            moonPhase = 0.0,
            origin = DailyValueOrigin.PROVIDER_SUPPLIED,
        )
        val catalog = CanonicalCatalog(
            CatalogLocation(LocationId("fixture-definition-test"), GeoCoordinates(41.0, -87.0), zone),
            DatasetId("fixture-definitions"), CatalogProvenance(CatalogOrigin.LIVE, CatalogProductKind.FORECAST),
            selected,
            listOf(
                CanonicalWeatherFacts(validTime = start.plusSeconds(19 * 3600L), temperatureC = 0.0),
                CanonicalWeatherFacts(
                    validTime = start.plusSeconds(20 * 3600L),
                    rainAmountMillimeters = AccumulatedMillimeters(0.0, interval),
                ),
            ),
            dailySummaries = listOf(summary),
        )
        val support = mapOf(date to mapOf(
            CatalogField.TEMPERATURE_C to ExpectedFieldSupport.Points(setOf(start.plusSeconds(19 * 3600L))),
            CatalogField.RAIN_AMOUNT_MILLIMETERS to ExpectedFieldSupport.Intervals(setOf(interval)),
        ))
        val window = (CatalogWindow.create(
            catalog,
            support,
            dailyExpectedSupport = mapOf(date to setOf(
                DailyCatalogField.TEMPERATURE_MAX_C, DailyCatalogField.SUNRISE, DailyCatalogField.MOON_PHASE,
            )),
        ) as CatalogWindowResult.Success).window
        val resolver = SceneDataFixtureDefinitionResolver(catalog, window)

        val temperature = resolver.resolve(SceneDataFixtureDefinitions.HOURLY_TEMPERATURE_C, selected)
        val tempBinding = (temperature.binding as SceneDataFixtureBinding.Hourly).binding
        val temp = tempBinding.resolution as HourlyFixtureResolution.Supplied
        assertEquals(0.0, temp.value, 0.0)
        assertEquals(start.plusSeconds(19 * 3600L), temp.sourceValidTime)
        assertEquals("0 °C", temperature.presentation.text)
        assertEquals("Temperature 0 degrees Celsius for the source hour", temperature.presentation.accessibleText)
        assertEquals(catalog.provenance, temperature.catalogProvenance)

        val rain = resolver.resolve(SceneDataFixtureDefinitions.HOURLY_RAIN_MM, selected)
        val rainBinding = (rain.binding as SceneDataFixtureBinding.Hourly).binding
        val rainValue = (rainBinding.resolution as HourlyFixtureResolution.Supplied).value
        assertEquals(interval, rainValue.interval)
        assertEquals(0.0, rainValue.valueMillimeters, 0.0)
        assertEquals("0.0 mm", rain.presentation.text)

        val high = resolver.resolve(SceneDataFixtureDefinitions.DAILY_HIGH_C, selected)
        val highBinding = (high.binding as SceneDataFixtureBinding.Daily).binding
        val highValue = highBinding.resolution as DailyFixtureResolution.Supplied
        assertEquals(date, highBinding.sourceDate)
        assertEquals(AccumulationInterval(start, end), highBinding.localDateSupport)
        assertEquals(DailyValueOrigin.PROVIDER_SUPPLIED, highValue.origin)
        assertNull(highValue.validInstant)

        val sunrise = resolver.resolve(SceneDataFixtureDefinitions.DAILY_SUNRISE, selected)
        val sunriseBinding = (sunrise.binding as SceneDataFixtureBinding.Daily).binding
        assertEquals(date, sunriseBinding.sourceDate)
        assertNull(sunriseBinding.localDateSupport)
        assertEquals(event, (sunriseBinding.resolution as DailyFixtureResolution.Supplied).validInstant)

        val phase = resolver.resolve(SceneDataFixtureDefinitions.DAILY_MOON_PHASE, selected)
        val phaseBinding = (phase.binding as SceneDataFixtureBinding.Daily).binding
        assertEquals(date, phaseBinding.sourceDate)
        assertNull(phaseBinding.localDateSupport)
        assertNull((phaseBinding.resolution as DailyFixtureResolution.Supplied).validInstant)

        val missingCatalog = catalog.copyWithFacts(listOf(CanonicalWeatherFacts(start.plusSeconds(19 * 3600L))))
        val missingWindow = (CatalogWindow.create(
            missingCatalog,
            support,
            dailyExpectedSupport = mapOf(date to setOf(
                DailyCatalogField.TEMPERATURE_MAX_C, DailyCatalogField.SUNRISE, DailyCatalogField.MOON_PHASE,
            )),
        ) as CatalogWindowResult.Success).window
        val missing = SceneDataFixtureDefinitionResolver(missingCatalog, missingWindow)
            .resolve(SceneDataFixtureDefinitions.HOURLY_TEMPERATURE_C, selected)
        assertTrue((missing.binding as SceneDataFixtureBinding.Hourly).binding.resolution is HourlyFixtureResolution.Missing)
        assertNull(missing.presentation.value)
        assertEquals("Temperature unavailable", missing.presentation.accessibleText)

        val unsupportedDefinition = SceneDataFixtureDefinition(
            "weather.thunderstorm-probability",
            SceneDataFixtureSource.Hourly(HourlyFixtureFields.THUNDERSTORM_PROBABILITY_PERCENT),
            "%", 0, "Point value at the selected support slot.", "Catalog-level only.",
            "Thunderstorm probability unavailable", "Thunderstorm probability unsupported",
        ) { "Thunderstorm probability ${it.toInt()} percent" }
        val unsupported = SceneDataFixtureDefinitionResolver(catalog, window)
            .resolve(unsupportedDefinition, selected)
        assertTrue((unsupported.binding as SceneDataFixtureBinding.Hourly).binding.resolution is HourlyFixtureResolution.Unsupported)
        assertEquals("Thunderstorm probability unsupported", unsupported.presentation.text)
        assertFalse(SceneDataFixtureDefinitions.all.isEmpty())
    }
}

private fun CanonicalCatalog.copyWithFacts(facts: List<CanonicalWeatherFacts>) = CanonicalCatalog(
    location, datasetId, provenance, asOf, facts, productSegments, dailySummaries,
)
