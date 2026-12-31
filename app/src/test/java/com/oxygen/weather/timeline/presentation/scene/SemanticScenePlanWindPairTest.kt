package com.oxygen.weather.timeline.presentation.scene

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
import java.time.Instant
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SemanticScenePlanWindPairTest {
    private val zone = ZoneId.of("America/Chicago")
    private val firstSlot = Instant.parse("2026-08-10T15:00:00Z")

    @Test
    fun pairsSupportedWindPointsOnceAtTheLaterSourceTimeAndExpiresIntoNeutralGaps() {
        val laterDirection = firstSlot.plusSeconds(3599)
        val plan = plan(
            points = listOf(
                CanonicalWeatherFacts(validTime = firstSlot, windSpeedKph = 25.0),
                CanonicalWeatherFacts(validTime = laterDirection, windDirectionDegrees = 90.0),
            ),
            speedSlots = setOf(firstSlot),
            directionSlots = setOf(laterDirection),
        )

        assertNull(plan.evaluate(laterDirection.minusSeconds(1)).activeWindPair)
        val selected = plan.evaluate(laterDirection)
        assertEquals(laterDirection, selected.activeWindPair?.startInclusive)
        assertEquals(laterDirection.plusSeconds(3600), selected.activeWindPair?.endExclusive)
        assertEquals(25.0, selected.activeWindPair!!.speedKph, 0.0)
        assertEquals(90.0, selected.activeWindPair!!.windFromDegrees, 0.0)
        assertEquals(selected.activeWindPair, plan.evaluate(laterDirection).activeWindPair)
        assertNull(plan.evaluate(laterDirection.plusSeconds(3600)).activeWindPair)
    }

    @Test
    fun doesNotPairMissingUnsupportedOrMoreThanOneHourSeparatedWindPoints() {
        val farDirection = firstSlot.plusSeconds(3601)
        val unpaired = plan(
            points = listOf(
                CanonicalWeatherFacts(validTime = firstSlot, windSpeedKph = 30.0),
                CanonicalWeatherFacts(validTime = farDirection, windDirectionDegrees = 270.0),
            ),
            speedSlots = setOf(firstSlot),
            directionSlots = setOf(farDirection),
        )
        assertNull(unpaired.evaluate(firstSlot).activeWindPair)
        assertNull(unpaired.evaluate(farDirection).activeWindPair)

        val missingDirection = plan(
            points = listOf(CanonicalWeatherFacts(validTime = firstSlot, windSpeedKph = 30.0)),
            speedSlots = setOf(firstSlot),
            directionSlots = emptySet(),
        )
        assertNull(missingDirection.evaluate(firstSlot).activeWindPair)
    }

    @Test
    fun displacementUsesDownwindCardinalsAndCapsSpeedAtFiftyKilometresPerHour() {
        fun displacement(speed: Double, bearing: Double): WindPathDisplacement {
            val plan = plan(
                points = listOf(
                    CanonicalWeatherFacts(
                        validTime = firstSlot,
                        windSpeedKph = speed,
                        windDirectionDegrees = bearing,
                    ),
                ),
                speedSlots = setOf(firstSlot),
                directionSlots = setOf(firstSlot),
            )
            return plan.evaluate(firstSlot.plusSeconds(3600)).windDisplacement
        }

        assertDisplacement(0.0, 1.0, displacement(50.0, 0.0))
        assertDisplacement(-1.0, 0.0, displacement(50.0, 90.0))
        assertDisplacement(0.0, -1.0, displacement(50.0, 180.0))
        assertDisplacement(1.0, 0.0, displacement(50.0, 270.0))
        assertDisplacement(-0.5, 0.0, displacement(25.0, 90.0))
        assertDisplacement(-1.0, 0.0, displacement(100.0, 90.0))
    }

    @Test
    fun displacementIsStableAcrossRepeatedEvaluationAndAddsNoTravelDuringPairGaps() {
        val secondSlot = firstSlot.plusSeconds(7200)
        val plan = plan(
            points = listOf(
                CanonicalWeatherFacts(validTime = firstSlot, windSpeedKph = 25.0, windDirectionDegrees = 90.0),
                CanonicalWeatherFacts(validTime = secondSlot, windSpeedKph = 50.0, windDirectionDegrees = 0.0),
            ),
            speedSlots = setOf(firstSlot, secondSlot),
            directionSlots = setOf(firstSlot, secondSlot),
        )

        val firstPairEnd = firstSlot.plusSeconds(3600)
        val gapReading = plan.evaluate(firstPairEnd.plusSeconds(1800))
        assertDisplacement(-0.5, 0.0, gapReading.windDisplacement)
        assertNull(gapReading.activeWindPair)
        val secondPairStart = plan.evaluate(secondSlot)
        assertDisplacement(-0.5, 0.0, secondPairStart.windDisplacement)
        assertEquals(secondPairStart, plan.evaluate(secondSlot))
        assertDisplacement(-0.5, 1.0, plan.evaluate(secondSlot.plusSeconds(3600)).windDisplacement)
    }

    @Test
    fun parkDebrisUsesTheWindFixtureSampleAcrossItsDisplayedSupportCell() {
        val secondSlot = firstSlot.plusSeconds(3600)
        val plan = plan(
            points = listOf(
                CanonicalWeatherFacts(validTime = firstSlot, windSpeedKph = 25.0, windDirectionDegrees = 90.0),
                CanonicalWeatherFacts(validTime = secondSlot, windSpeedKph = 25.0, windDirectionDegrees = 90.0),
            ),
            speedSlots = setOf(firstSlot, secondSlot),
            directionSlots = setOf(firstSlot, secondSlot),
        )

        val beforeSourceTime = plan.evaluate(firstSlot.minusSeconds(20 * 60L))
        assertNull(beforeSourceTime.activeWindPair)
        assertEquals(25.0, beforeSourceTime.windSpeedKph?.value!!, 0.0)
        assertEquals(90.0, beforeSourceTime.windDirectionDegrees?.value!!, 0.0)
        assertEquals(firstSlot.minusSeconds(1800), beforeSourceTime.windFixturePair?.startInclusive)
        assertEquals(firstSlot.plusSeconds(1800), beforeSourceTime.windFixturePair?.endExclusive)
        assertEquals(25.0, beforeSourceTime.windFixturePair?.speedKph!!, 0.0)
        assertDisplacement(-1.0 / 12.0, 0.0, beforeSourceTime.windFixtureDisplacement)

        val afterSourceTime = plan.evaluate(firstSlot.plusSeconds(15 * 60L))
        assertDisplacement(-0.375, 0.0, afterSourceTime.windFixtureDisplacement)
        assertDisplacement(-0.125, 0.0, afterSourceTime.windDisplacement)
    }

    @Test
    fun calmMissingAndUnpairedWindProduceNoPathTravel() {
        val calm = plan(
            points = listOf(CanonicalWeatherFacts(validTime = firstSlot, windSpeedKph = 0.0, windDirectionDegrees = 90.0)),
            speedSlots = setOf(firstSlot),
            directionSlots = setOf(firstSlot),
        )
        assertDisplacement(0.0, 0.0, calm.evaluate(firstSlot.plusSeconds(1800)).windDisplacement)

        val missing = plan(points = emptyList(), speedSlots = emptySet(), directionSlots = emptySet())
        assertDisplacement(0.0, 0.0, missing.evaluate(firstSlot).windDisplacement)
    }

    private fun assertDisplacement(expectedX: Double, expectedY: Double, actual: WindPathDisplacement) {
        assertEquals(expectedX, actual.xViewportLengths, 1e-9)
        assertEquals(expectedY, actual.yViewportLengths, 1e-9)
    }

    private fun plan(
        points: List<CanonicalWeatherFacts>,
        speedSlots: Set<Instant>,
        directionSlots: Set<Instant>,
    ): SemanticScenePlan {
        val catalog = CanonicalCatalog(
            location = CatalogLocation(LocationId("wind-pair-test"), GeoCoordinates(41.8781, -87.6298), zone),
            datasetId = DatasetId("wind-pair-test-${points.size}"),
            provenance = CatalogProvenance(CatalogOrigin.LIVE, CatalogProductKind.FORECAST),
            asOf = firstSlot,
            facts = points,
        )
        val date = firstSlot.atZone(zone).toLocalDate()
        val expected = mapOf(
            date to buildMap {
                if (speedSlots.isNotEmpty()) put(CatalogField.WIND_SPEED_KPH, ExpectedFieldSupport.Points(speedSlots))
                if (directionSlots.isNotEmpty()) {
                    put(CatalogField.WIND_DIRECTION_DEGREES, ExpectedFieldSupport.Points(directionSlots))
                }
            },
        )
        val window = when (val result = CatalogWindow.create(catalog, expected)) {
            is CatalogWindowResult.Success -> result.window
            is CatalogWindowResult.Failure -> error("Wind test catalog window failed: ${result.error}")
        }
        return SemanticSceneGenerator.generate(catalog, window, window.startInclusive, window.endExclusive)
    }
}
