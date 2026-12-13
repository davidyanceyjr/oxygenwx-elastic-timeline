package com.oxygen.weather.timeline.data.catalog

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class SimulatedCatalogSourceTest {
    private val chicago = CatalogLocation(LocationId("chicago"), GeoCoordinates(41.88, -87.63), ZoneId.of("America/Chicago"))
    private val source = SimulatedCatalogSource()

    private fun request(asOf: String = "2026-03-10T18:00:00Z") =
        CatalogLoadRequest(chicago, DatasetId("demo"), Instant.parse(asOf))

    private fun load(request: CatalogLoadRequest = request()): Pair<CanonicalCatalog, CatalogWindow> = runBlocking {
        val registry = CatalogSourceRegistry(listOf(source))
        val result = registry.load(CatalogOrigin.SIMULATED, request) as CatalogLoadResult.Success
        val window = (CatalogWindow.create(result.catalog, result.expectedSupport) as CatalogWindowResult.Success).window
        result.catalog to window
    }

    @Test fun deterministicIdentityAndCompleteTwentyEightLocalDates() {
        val req = request()
        val first = runBlocking { source.load(req) as CatalogLoadResult.Success }
        val second = runBlocking { source.load(req) as CatalogLoadResult.Success }
        assertEquals(first.catalog, second.catalog)
        assertEquals(first.expectedSupport.keys, second.expectedSupport.keys)
        first.expectedSupport.forEach { (date, fields) ->
            val other = second.expectedSupport.getValue(date)
            assertEquals(fields.keys, other.keys)
            fields.forEach { (field, value) ->
                when (value) {
                    is ExpectedFieldSupport.Points -> assertEquals(value.instants, (other.getValue(field) as ExpectedFieldSupport.Points).instants)
                    is ExpectedFieldSupport.Intervals -> assertEquals(value.intervals, (other.getValue(field) as ExpectedFieldSupport.Intervals).intervals)
                }
            }
        }
        val (catalog, window) = load(req)
        assertEquals(window.days.sumOf { (it.localEnd.epochSecond - it.localStart.epochSecond) / 3600L }.toInt(), catalog.facts.size)
        assertEquals(28, window.days.size)
        assertEquals(LocalDate.of(2026, 3, 10), window.anchorDate)
        assertEquals(window.anchorDate.minusDays(14), window.days.first().date)
        assertEquals(window.anchorDate.plusDays(13), window.days.last().date)
        assertEquals(14, window.days.count { it.date < window.anchorDate })
        assertEquals(14, window.days.count { it.date >= window.anchorDate })
        assertTrue("Unexpected daily catalog content or coverage", window.days.filter { day ->
            val expectedHours = (day.localEnd.epochSecond - day.localStart.epochSecond) / 3600L
            day.facts.count { it.validTime >= day.localStart && it.validTime < day.localEnd } == expectedHours.toInt() &&
                day.fieldCoverage.values.all { status -> status == CoverageStatus.COMPLETE }
        }.size == window.days.size)
        assertEquals(CatalogOrigin.SIMULATED, catalog.provenance.origin)
        assertEquals(CatalogProductKind.SYNTHETIC_METEOROLOGICAL_PRODUCT, catalog.provenance.productKind)
        assertNull(catalog.provenance.issuedAt)
    }

    @Test fun eventSequenceAndNullVersusZeroAreExplicit() {
        val (_, window) = load()
        fun day(offset: Long) = window.days.single { it.date == window.anchorDate.plusDays(offset) }
        fun ownFacts(offset: Long) = day(offset).facts.filter { it.validTime < day(offset).localEnd }
        listOf(12L, 13L).forEach { offset ->
            assertTrue(ownFacts(offset).all { it.conditions == setOf(WeatherCondition.CLEAR) && it.rainAmountMillimeters?.valueMillimeters == 0.0 })
        }
        assertTrue(ownFacts(-14).all { WeatherPhenomenon.HAZE !in it.phenomena })
        assertTrue(ownFacts(-8).all { WeatherPhenomenon.ICE_PELLETS in it.phenomena })
        assertTrue(ownFacts(-4).all { it.snowfallCentimeters?.valueCentimeters == 0.0 && it.snowDepthCentimeters == 7.0 })
        assertTrue(ownFacts(2).all { it.thunderstormProbabilityPercent == 27.0 && it.precipitationProbabilityPercent == 35.0 })
        assertTrue(ownFacts(3).all { it.thunderstormProbabilityPercent == 90.0 && it.rainAmountMillimeters == null })
        assertEquals(setOf(WeatherPhenomenon.FOG), ownFacts(-11).single { it.validTime.atZone(chicago.timeZone).hour == 9 }.phenomena)
        assertTrue(ownFacts(-11).single { it.validTime.atZone(chicago.timeZone).hour == 21 }.phenomena.isEmpty())
        assertEquals(setOf(WeatherPhenomenon.FOG), ownFacts(9).single { it.validTime.atZone(chicago.timeZone).hour == 9 }.phenomena)
        assertTrue(ownFacts(9).single { it.validTime.atZone(chicago.timeZone).hour == 21 }.phenomena.isEmpty())
        assertTrue(window.days.flatMap { it.facts }.all { it.totalPrecipitationMillimeters == null })
    }

    @Test fun supportedSyntheticConditionSamplesCarryTypedEventIdentities() {
        val (catalog, window) = load()
        val facts = window.days.flatMap { day -> day.facts.filter { it.validTime < day.localEnd } }
        assertEquals(catalog.facts.size, facts.size)
        assertTrue(facts.all { fact ->
            fact.conditions.isNotEmpty() && fact.events.size == 1 && fact.primaryEventIndex == 0 &&
                fact.events.single().provider == "oxygen-wx10-simulated"
        })

        fun event(where: (CanonicalWeatherFacts) -> Boolean) = facts.first(where).events.single().id
        assertEquals(WeatherEventId.FOG, event { WeatherPhenomenon.FOG in it.phenomena })
        assertEquals(WeatherEventId.FREEZING_RAIN, event { WeatherPhenomenon.FREEZING_RAIN in it.phenomena })
        assertEquals(WeatherEventId.ICE_PELLETS, event { WeatherPhenomenon.ICE_PELLETS in it.phenomena })
        assertEquals(WeatherEventId.THUNDERSTORM_WITH_RAIN,
            event { WeatherCondition.STORM in it.conditions && WeatherCondition.RAIN in it.conditions })
        assertEquals(WeatherEventId.SNOW, event { WeatherCondition.SNOW in it.conditions })
        assertEquals(WeatherEventId.RAIN,
            event {
                WeatherCondition.RAIN in it.conditions && WeatherCondition.STORM !in it.conditions &&
                    WeatherCondition.SNOW !in it.conditions && it.phenomena.isEmpty()
            })
        assertEquals(WeatherEventId.CLOUDY_OVERCAST,
            event { WeatherCondition.CLOUDY in it.conditions && WeatherPhenomenon.FOG !in it.phenomena })

        val zone = chicago.timeZone
        val clearNight = facts.first { it.conditions == setOf(WeatherCondition.CLEAR) && it.validTime.atZone(zone).hour == 0 }
        val clearDay = facts.first { it.conditions == setOf(WeatherCondition.CLEAR) && it.validTime.atZone(zone).hour == 12 }
        assertEquals(WeatherEventId.CLEAR_NIGHT, clearNight.events.single().id)
        assertEquals(WeatherEventId.SUNNY, clearDay.events.single().id)
    }

    @Test fun springAndFallDstUseLocalDatesAndOneHourIntervals() {
        listOf("2026-03-10T18:00:00Z", "2026-11-03T18:00:00Z").forEach { asOf ->
            val (catalog, window) = load(request(asOf))
            val zone = chicago.timeZone
            assertEquals(28, window.days.size)
            assertEquals(window.days.sumOf { (it.localEnd.epochSecond - it.localStart.epochSecond) / 3600L }.toInt(), catalog.facts.size)
            assertTrue(window.days.all { day ->
                val ownFacts = day.facts.filter { it.validTime < day.localEnd }
                ownFacts.map { it.validTime.atZone(zone).toLocalDate() }.toSet() == setOf(day.date) &&
                    ownFacts.map { it.validTime.atZone(zone).hour } == (0 until ((day.localEnd.epochSecond - day.localStart.epochSecond) / 3600L).toInt()).map { hour ->
                        day.localStart.plusSeconds(hour * 3600L).atZone(zone).hour
                    }
            })
            assertTrue(catalog.facts.flatMap { listOfNotNull(it.rainAmountMillimeters?.interval, it.snowfallCentimeters?.interval) }
                .all { it.end.epochSecond - it.start.epochSecond == 3600L })
            assertTrue(window.days.any { it.localEnd.epochSecond - it.localStart.epochSecond != 86400L })
        }
    }

    @Test fun requestLocationAndDatasetRemainAuthoritative() {
        val tokyo = CatalogLocation(LocationId("tokyo"), GeoCoordinates(35.68, 139.69), ZoneId.of("Asia/Tokyo"))
        val req = CatalogLoadRequest(tokyo, DatasetId("alternate-id"), Instant.parse("2026-03-10T18:00:00Z"))
        val (catalog, window) = load(req)
        assertEquals(tokyo, catalog.location)
        assertEquals(req.datasetId, catalog.datasetId)
        assertEquals(req.asOf, catalog.asOf)
        assertEquals(LocalDate.of(2026, 3, 11), window.anchorDate)
    }
}
