package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.data.catalog.AccumulatedMillimeters
import com.oxygen.weather.timeline.data.catalog.AccumulatedSnowfallCentimeters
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
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import com.oxygen.weather.timeline.data.catalog.GeoCoordinates
import com.oxygen.weather.timeline.data.catalog.LocationId
import com.oxygen.weather.timeline.data.catalog.PrecipitationRate
import com.oxygen.weather.timeline.data.catalog.WeatherCondition
import com.oxygen.weather.timeline.data.catalog.WeatherPhenomenon
import com.oxygen.weather.timeline.presentation.scene.SemanticSceneGenerator
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HourlyFixtureBindingTest {
    private val zone = ZoneId.of("America/Chicago")
    private val date = LocalDate.parse("2026-10-28")
    private val slot19 = date.atTime(19, 0).atZone(zone).toInstant()
    private val slot20 = slot19.plusSeconds(3600)
    private val slot21 = slot20.plusSeconds(3600)

    @Test
    fun everyCatalogFieldHasATypedDescriptorAndEachDeclaredFieldUsesItsOwnSupport() {
        val fieldsById = HourlyFixtureFields.all.associateBy { it.id }
        assertEquals(CatalogField.entries.toSet(), fieldsById.keys)

        val support = linkedMapOf<LocalDate, Map<CatalogField, ExpectedFieldSupport>>()
        val fields = linkedMapOf<CatalogField, ExpectedFieldSupport>()
        CatalogField.entries.filterNot { it == CatalogField.THUNDERSTORM_PROBABILITY_PERCENT }.forEach { field ->
            fields[field] = if (field in ACCUMULATION_FIELDS) {
                ExpectedFieldSupport.Intervals(
                    setOf(interval(slot19), interval(slot20), interval(slot21)),
                )
            } else ExpectedFieldSupport.Points(setOf(slot19, slot20, slot21))
        }
        support[date] = fields

        val facts = listOf(
            completeFact(slot19, pointValue = 19.0, amountStart = slot19.minusSeconds(3600)),
            completeFact(slot20, pointValue = 20.0, amountStart = slot19),
            completeFact(slot21, pointValue = 21.0, amountStart = slot20),
            completeFact(slot21.plusSeconds(3600), pointValue = 22.0, amountStart = slot21),
        )
        val (catalog, window) = snapshot(facts, support)
        val resolver = HourlyFixtureBindingResolver(catalog, window)

        val first = resolver.resolveAll(slot19.plusSeconds(42 * 60L))
        HourlyFixtureFields.all.forEach { field ->
            val binding = first.binding(field)
            assertEquals(
                if (field.id in ACCUMULATION_FIELDS) HourlySupportKind.INTERVAL else HourlySupportKind.POINT,
                field.supportKind,
            )
            if (field.id == CatalogField.THUNDERSTORM_PROBABILITY_PERCENT) {
                assertTrue("${field.id} must remain explicitly unsupported", binding.resolution is HourlyFixtureResolution.Unsupported)
            } else {
                val supplied = binding.resolution as HourlyFixtureResolution.Supplied<*>
                when (field.id) {
                    in ACCUMULATION_FIELDS -> {
                        assertEquals(HourlyExpectedSupport.Interval(interval(slot19)), supplied.expectedSupport)
                        assertEquals(slot20, supplied.sourceValidTime)
                    }
                    else -> {
                        assertEquals(HourlyExpectedSupport.Point(slot19, slot20), supplied.expectedSupport)
                        assertEquals(slot19, supplied.sourceValidTime)
                    }
                }
            }
        }
        assertEquals(0.0, (first.precipitationProbabilityPercent.resolution as HourlyFixtureResolution.Supplied).value, 0.0)
        assertEquals(0.0, (first.windSpeedKph.resolution as HourlyFixtureResolution.Supplied).value, 0.0)
        assertEquals(HourlyCanonicalUnit.DEGREES_CELSIUS, first.temperatureC.field.canonicalUnit)
        assertEquals(HourlyCanonicalUnit.MILLIMETERS, first.rainAmountMillimeters.field.canonicalUnit)
        val lastPointSecond = resolver.resolveAll(slot20.minusSeconds(1))
        assertEquals(slot19, (lastPointSecond.temperatureC.resolution as HourlyFixtureResolution.Supplied).sourceValidTime)
        val immediatelyBeforeBoundary = resolver.resolveAll(slot20.minusNanos(1))
        assertEquals(slot19, (immediatelyBeforeBoundary.temperatureC.resolution as HourlyFixtureResolution.Supplied).sourceValidTime)

        val boundary = resolver.resolveAll(slot20)
        assertEquals(slot20, (boundary.temperatureC.resolution as HourlyFixtureResolution.Supplied).sourceValidTime)
        val rain = boundary.rainAmountMillimeters.resolution as HourlyFixtureResolution.Supplied
        assertEquals(HourlyExpectedSupport.Interval(interval(slot20)), rain.expectedSupport)
        assertEquals(slot21, rain.sourceValidTime)

        val forecast = CanonicalForecastProjection.project(catalog, window, slot19.plusSeconds(42 * 60L), ForecastDisplayUnits.METRIC)
        val scene = SemanticSceneGenerator.generate(
            catalog,
            window,
            date.atStartOfDay(zone).toInstant(),
            date.plusDays(1).atStartOfDay(zone).toInstant(),
        ).evaluate(slot19.plusSeconds(42 * 60L))
        assertEquals(forecast.hourlyBindings, scene.hourlyBindings)
        assertEquals(slot19, scene.conditions?.expectedSlot)
        assertEquals(slot19, scene.conditions?.sourceValidTime)
        val sceneChance = requireNotNull(scene.precipitationChancePercent)
        assertEquals(0.0, requireNotNull(sceneChance.value), 0.0)
        val sceneRain = requireNotNull(scene.rainAmount)
        assertEquals(interval(slot19), sceneRain.sourceBounds)
        assertEquals(slot20, sceneRain.sourceValidTime)
        assertEquals(0.0, requireNotNull(sceneRain.value).valueMillimeters, 0.0)
        assertEquals(slot19.plusSeconds(42 * 60L), forecast.selectedInstant)
        assertEquals(slot20, forecast.factSample?.validTime)
    }

    @Test
    fun missingPointDoesNotBorrowEitherNeighborAndNullDiffersFromZero() {
        val support = mapOf(date to mapOf(
            CatalogField.CONDITIONS to ExpectedFieldSupport.Points(setOf(slot19, slot20, slot21)),
            CatalogField.TEMPERATURE_C to ExpectedFieldSupport.Points(setOf(slot19, slot20, slot21)),
            CatalogField.PRECIPITATION_PROBABILITY_PERCENT to ExpectedFieldSupport.Points(setOf(slot19, slot20, slot21)),
        ))
        val (catalog, window) = snapshot(
            listOf(
                CanonicalWeatherFacts(slot19, conditions = setOf(WeatherCondition.CLEAR), precipitationProbabilityPercent = 0.0),
                CanonicalWeatherFacts(slot21, conditions = setOf(WeatherCondition.RAIN), temperatureC = 21.0,
                    precipitationProbabilityPercent = 70.0),
            ),
            support,
        )
        val missingSlot = HourlyFixtureBindingResolver(catalog, window).resolveAll(slot20)
        val condition = missingSlot.conditions.resolution as HourlyFixtureResolution.Missing
        assertEquals(HourlyExpectedSupport.Point(slot20, slot21), condition.expectedSupport)
        assertEquals(HourlyBindingMissingReason.NO_FACT_AT_EXPECTED_SUPPORT, condition.reason)
        assertEquals(HourlyFixtureResolution.Supplied(
            HourlyExpectedSupport.Point(slot19, slot20), slot19, 0.0,
        ), HourlyFixtureBindingResolver(catalog, window).resolve(
            HourlyFixtureFields.PRECIPITATION_PROBABILITY_PERCENT, slot19.plusSeconds(1800),
        ).resolution)
        assertEquals(HourlyBindingMissingReason.NO_FACT_AT_EXPECTED_SUPPORT,
            (missingSlot.temperatureC.resolution as HourlyFixtureResolution.Missing).reason)

        val (nextOnlyCatalog, nextOnlyWindow) = snapshot(
            listOf(CanonicalWeatherFacts(slot20, temperatureC = 20.0)),
            mapOf(date to mapOf(
                CatalogField.TEMPERATURE_C to ExpectedFieldSupport.Points(setOf(slot19, slot20)),
            )),
        )
        val missing19At1942 = HourlyFixtureBindingResolver(nextOnlyCatalog, nextOnlyWindow)
            .resolve(HourlyFixtureFields.TEMPERATURE_C, slot19.plusSeconds(42 * 60L)).resolution
            as HourlyFixtureResolution.Missing
        assertEquals(HourlyExpectedSupport.Point(slot19, slot20), missing19At1942.expectedSupport)
        assertEquals(HourlyBindingMissingReason.NO_FACT_AT_EXPECTED_SUPPORT, missing19At1942.reason)
    }

    @Test
    fun absentSupportNullPointAndAccumulationFailuresKeepDistinctStates() {
        val support = mapOf(date to mapOf(
            CatalogField.TEMPERATURE_C to ExpectedFieldSupport.Points(setOf(slot19, slot21)),
            CatalogField.PRECIPITATION_PROBABILITY_PERCENT to ExpectedFieldSupport.Points(setOf(slot19, slot20)),
            CatalogField.RAIN_AMOUNT_MILLIMETERS to ExpectedFieldSupport.Intervals(setOf(interval(slot19))),
            CatalogField.TOTAL_PRECIPITATION_MILLIMETERS to ExpectedFieldSupport.Intervals(setOf(interval(slot19))),
            CatalogField.SNOWFALL_CENTIMETERS to ExpectedFieldSupport.Intervals(setOf(interval(slot19))),
        ))
        val endRow = CanonicalWeatherFacts(
            slot20,
            precipitationProbabilityPercent = 0.0,
            rainAmountMillimeters = AccumulatedMillimeters(3.0, interval(slot19).copy(start = slot19.minusSeconds(3600))),
            snowfallCentimeters = AccumulatedSnowfallCentimeters(0.0, interval(slot19)),
        )
        val (catalog, window) = snapshot(listOf(CanonicalWeatherFacts(slot19), endRow), support)
        val resolver = HourlyFixtureBindingResolver(catalog, window)
        val selected = resolver.resolveAll(slot19.plusSeconds(1800))

        assertTrue(selected.conditions.resolution is HourlyFixtureResolution.Unsupported)
        assertEquals(HourlyBindingMissingReason.NO_EXPECTED_SUPPORT_AT_SELECTED_INSTANT,
            (resolver.resolve(HourlyFixtureFields.TEMPERATURE_C, slot20).resolution as HourlyFixtureResolution.Missing).reason)
        assertEquals(HourlyBindingMissingReason.FIELD_VALUE_MISSING,
            (resolver.resolve(HourlyFixtureFields.TOTAL_PRECIPITATION_MILLIMETERS, slot19).resolution as HourlyFixtureResolution.Missing).reason)
        val nullPoint = resolver.resolve(HourlyFixtureFields.TEMPERATURE_C, slot19)
            .resolution as HourlyFixtureResolution.Missing
        assertEquals(HourlyExpectedSupport.Point(slot19, slot20), nullPoint.expectedSupport)
        assertEquals(HourlyBindingMissingReason.FIELD_VALUE_MISSING, nullPoint.reason)
        assertEquals(HourlyBindingMissingReason.INTERVAL_BOUNDS_MISMATCH,
            (selected.rainAmountMillimeters.resolution as HourlyFixtureResolution.Missing).reason)
        assertEquals(0.0,
            (selected.snowfallCentimeters.resolution as HourlyFixtureResolution.Supplied).value.valueCentimeters,
            0.0)
        val (emptyCatalog, emptyWindow) = snapshot(
            emptyList(),
            mapOf(date to mapOf(
                CatalogField.RAIN_AMOUNT_MILLIMETERS to ExpectedFieldSupport.Intervals(setOf(interval(slot19))),
            )),
        )
        assertEquals(HourlyBindingMissingReason.NO_FACT_AT_EXPECTED_SUPPORT,
            (HourlyFixtureBindingResolver(emptyCatalog, emptyWindow)
                .resolve(HourlyFixtureFields.RAIN_AMOUNT_MILLIMETERS, slot19)
                .resolution as HourlyFixtureResolution.Missing).reason)
    }

    private fun completeFact(time: Instant, pointValue: Double, amountStart: Instant) = CanonicalWeatherFacts(
        validTime = time,
        conditions = setOf(WeatherCondition.CLEAR),
        phenomena = setOf(WeatherPhenomenon.FOG),
        temperatureC = pointValue,
        apparentTemperatureC = pointValue - 1.0,
        precipitationProbabilityPercent = 0.0,
        relativeHumidityPercent = 50.0,
        cloudCoverPercent = 0.0,
        windSpeedKph = 0.0,
        windGustKph = pointValue,
        windDirectionDegrees = 0.0,
        rainAmountMillimeters = AccumulatedMillimeters(0.0, AccumulationInterval(amountStart, time)),
        totalPrecipitationMillimeters = AccumulatedMillimeters(pointValue, AccumulationInterval(amountStart, time)),
        precipitationRate = PrecipitationRate(pointValue),
        snowfallCentimeters = AccumulatedSnowfallCentimeters(0.0, AccumulationInterval(amountStart, time)),
        snowDepthCentimeters = pointValue,
        surfacePressureHpa = 900.0 + pointValue,
        meanSeaLevelPressureHpa = 1000.0,
        visibilityKm = pointValue,
    )

    private fun snapshot(
        facts: List<CanonicalWeatherFacts>,
        support: Map<LocalDate, Map<CatalogField, ExpectedFieldSupport>>,
    ): Pair<CanonicalCatalog, CatalogWindow> {
        val catalog = CanonicalCatalog(
            CatalogLocation(LocationId("binding-test"), GeoCoordinates(41.0, -87.0), zone),
            DatasetId("binding-test-$date"),
            CatalogProvenance(CatalogOrigin.LIVE, CatalogProductKind.FORECAST, "test", "test"),
            date.atTime(12, 0).atZone(zone).toInstant(),
            facts,
        )
        val window = (CatalogWindow.create(catalog, support) as CatalogWindowResult.Success).window
        return catalog to window
    }

    private fun interval(start: Instant) = AccumulationInterval(start, start.plusSeconds(3600))

    private companion object {
        val ACCUMULATION_FIELDS = setOf(
            CatalogField.RAIN_AMOUNT_MILLIMETERS,
            CatalogField.TOTAL_PRECIPITATION_MILLIMETERS,
            CatalogField.SNOWFALL_CENTIMETERS,
        )
    }
}
