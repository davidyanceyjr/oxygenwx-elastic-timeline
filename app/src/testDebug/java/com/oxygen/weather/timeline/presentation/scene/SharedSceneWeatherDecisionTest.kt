package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.data.catalog.CatalogLoadRequest
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.catalog.CatalogWindowResult
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.WeatherCondition
import com.oxygen.weather.timeline.data.debug.DebugCatalogActivity
import com.oxygen.weather.timeline.data.debug.DebugOx18ReviewScenario
import com.oxygen.weather.timeline.data.debug.DebugSg11StormFallbackCatalogFixture
import com.oxygen.weather.timeline.data.debug.sg4GapRecording
import java.time.Instant
import java.time.ZoneId
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class SharedSceneWeatherDecisionTest {
    private val zone = ZoneId.of("America/Chicago")

    @Test fun `reversible world composition keeps the precise reading and weather evidence`() = runBlocking {
        val selected = DebugOx18ReviewScenario.selectedInstant.plusNanos(123456789)
        val reading = sg4Reading(selected)
        val decision = SceneWeatherDecision.resolve(reading, zone)
        val firstCity = FirstCityTheme.compose(decision, zone)
        val landscape = MinimalOpenLandscapeTheme.compose(decision)
        val park = LivingUrbanParkTheme.compose(decision)
        val returnedCity = FirstCityTheme.compose(decision, zone)

        assertEquals(selected, firstCity.selectedInstant)
        assertEquals(selected, landscape.selectedInstant)
        assertEquals(selected, park.selectedInstant)
        assertEquals(selected, returnedCity.selectedInstant)
        assertSame(reading, firstCity.weatherDecision.reading)
        assertSame(reading, landscape.weatherDecision.reading)
        assertSame(reading, park.weatherDecision.reading)
        assertSame(reading, returnedCity.weatherDecision.reading)
        assertEquals(firstCity.precipitation, landscape.precipitation)
        assertEquals(firstCity.precipitation, park.weatherDecision.precipitation)
        assertEquals(firstCity.precipitation, returnedCity.precipitation)
        assertEquals(firstCity.weatherDecision.reading.conditions,
            landscape.weatherDecision.reading.conditions)
    }

    @Test fun `both vegetation adapters consume the shared declaration shape and decision`() = runBlocking {
        val selected = DebugOx18ReviewScenario.selectedInstant
        val decision = SceneWeatherDecision.resolve(sg4Reading(selected), zone)
        val city = FirstCityTheme.compose(decision, zone)
        val landscape = MinimalOpenLandscapeTheme.compose(decision)
        val cityDeclaration = FirstCitySemanticInventory.canopy(FirstCityCanopyAsset.OLIVE)
            .canopyDeclaration()
        val landscapeDeclaration = OpenLandscapeSemanticInventory.leftTreeGroup
        val cityInput = city.canopyRenderInput()
        val landscapeInput = landscape.treeGroupRenderInput()

        assertEquals(SceneElementRole.VEGETATION, cityDeclaration.role)
        assertEquals(SceneElementRole.VEGETATION, landscapeDeclaration.role)
        assertEquals(FirstCityElementId.CANOPY, cityDeclaration.id)
        assertEquals(FirstCityLayer.CANOPY, cityDeclaration.pass.layer)
        assertEquals(FirstCityWorldBounds(0f, 0f, 1024f, 1536f), cityInput.bounds)
        assertEquals(FirstCityCanopyAsset.OLIVE, cityInput.asset)
        assertEquals(OpenLandscapeElementId.LEFT_TREE_GROUP, landscapeDeclaration.id)
        assertEquals(OpenLandscapePass.FIRST_TREE_GROUP, landscapeDeclaration.pass)
        assertEquals(OpenLandscapeTreeGeometry(.20f, 1f), landscapeInput.geometry)
        assertEquals(selected, cityInput.selectedInstant)
        assertEquals(selected, landscapeInput.selectedInstant)
        assertSame(decision, city.weatherDecision)
        assertSame(decision, landscape.weatherDecision)
    }

    @Test fun `cloud-cover slot keeps supplied value and source evidence`() = runBlocking {
        val selected = Instant.parse("2026-10-28T20:00:00Z")
        val recording = DebugSg11StormFallbackCatalogFixture.unavailableRecording(
            DebugOx18ReviewScenario.location,
        )
        val decision = SceneWeatherDecision.resolve(recording.reading(selected), zone)
        val slot = CloudCoverInputSlot.from(decision)

        assertEquals(FirstCityElementId.CLOUD_COVER, slot.elementId)
        assertEquals(selected, slot.selectedInstant)
        assertEquals(.4, requireNotNull(slot.coverFraction), 0.0)
        assertEquals(decision.clouds.coverFraction, slot.coverFraction)
        val source = requireNotNull(slot.source)
        assertEquals(SceneEvidence.SUPPLIED, source.evidence)
        assertEquals(40.0, requireNotNull(source.value), 0.0)
        assertEquals(source.expectedSlot, source.sourceValidTime)
    }

    @Test fun `cloud-cover slot leaves missing cover unavailable despite carried rain and chance`() = runBlocking {
        val selected = DebugOx18ReviewScenario.selectedInstant.plusSeconds(3600)
        val decision = SceneWeatherDecision.resolve(sg4Reading(selected), zone)
        val slot = CloudCoverInputSlot.from(decision)

        assertEquals(selected, slot.selectedInstant)
        assertNull(slot.coverFraction)
        assertEquals(SceneEvidence.EXPECTED_MISSING, slot.source?.evidence)
        assertNull(slot.source?.value)
        assertNull(slot.source?.sourceValidTime)
        assertEquals(SceneEvidence.EXPECTED_MISSING, decision.reading.conditions?.evidence)
        assertEquals(DebugOx18ReviewScenario.selectedInstant.minusSeconds(1800), decision.reading.conditions?.sourceValidTime)
        assertEquals(ScenePrecipitation.RAIN, decision.precipitation)
    }

    @Test fun `supplied rain decisions share one reading and retain independent probability`() = runBlocking {
        val selected = DebugOx18ReviewScenario.selectedInstant
        val reading = sg4Reading(selected)
        val decision = SceneWeatherDecision.resolve(reading, zone)
        val city = FirstCityTheme.compose(decision, zone)
        val landscape = MinimalOpenLandscapeTheme.compose(decision)

        assertSame(reading, decision.reading)
        assertSharedDecision(decision, city, landscape, selected)
        assertEquals(setOf(WeatherCondition.RAIN), reading.conditions?.value)
        assertEquals(SceneEvidence.SUPPLIED, reading.conditions?.evidence)
        assertEquals(ScenePrecipitation.RAIN, city.precipitation)
        assertEquals(ScenePrecipitation.RAIN, landscape.precipitation)
        assertEquals(75.0, requireNotNull(reading.precipitationChancePercent?.value), 0.0)
        assertEquals(reading.precipitationChancePercent, decision.reading.precipitationChancePercent)
        assertEquals(reading.rainAmount, decision.reading.rainAmount)
        assertEquals(reading.precipitationRate, decision.reading.precipitationRate)
    }

    @Test fun `eligible carried rain keeps source time and shows clouds without inferring cloud cover`() = runBlocking {
        val selected = DebugOx18ReviewScenario.selectedInstant.plusSeconds(3600)
        val reading = sg4Reading(selected)
        val decision = SceneWeatherDecision.resolve(reading, zone)
        val city = FirstCityTheme.compose(decision, zone)
        val landscape = MinimalOpenLandscapeTheme.compose(decision)

        assertSharedDecision(decision, city, landscape, selected)
        assertEquals(setOf(WeatherCondition.RAIN), reading.conditions?.value)
        assertEquals(SceneEvidence.EXPECTED_MISSING, reading.conditions?.evidence)
        assertEquals(DebugOx18ReviewScenario.selectedInstant.minusSeconds(1800), reading.conditions?.sourceValidTime)
        assertEquals(ScenePrecipitation.RAIN, city.precipitation)
        assertEquals(ScenePrecipitation.RAIN, landscape.precipitation)
        assertNull(reading.cloudCoverPercent?.value)
        assertNull(city.clouds.coverFraction)
        assertTrue(city.clouds.visible)
        assertTrue(landscape.clouds.visible)
        assertTrue(LivingUrbanParkTheme.compose(decision).weatherDecision.clouds.visible)
    }

    @Test fun `rain and snow always show clouds with absent or zero cover across scene compositions`() {
        for (condition in listOf(WeatherCondition.RAIN, WeatherCondition.SNOW)) {
            for (cover in listOf(null, 0.0)) {
                val selected = Instant.parse("2026-12-23T12:37:00Z")
                val suppliedCondition = ScenePoint(
                    selected, selected, setOf(condition), SceneEvidence.SUPPLIED, null,
                )
                val suppliedCover = cover?.let {
                    ScenePoint(selected, selected, it, SceneEvidence.SUPPLIED, null)
                }
                val reading = SceneReading(
                    selectedInstant = selected,
                    conditions = suppliedCondition,
                    cloudCoverPercent = suppliedCover,
                    precipitationChancePercent = ScenePoint(
                        selected, selected, 53.0, SceneEvidence.SUPPLIED, null,
                    ),
                    lightInterval = LightInterval(
                        selected.minusSeconds(60), selected.plusSeconds(60), LightPhase.DAY,
                    ),
                )
                val decision = SceneWeatherDecision.resolve(reading, zone)
                val firstCity = FirstCityTheme.compose(decision, zone)
                val openLandscape = MinimalOpenLandscapeTheme.compose(decision)
                val livingUrbanPark = LivingUrbanParkTheme.compose(decision)

                assertTrue("$condition cover=$cover", decision.clouds.visible)
                assertEquals(cover?.div(100.0), decision.clouds.coverFraction)
                assertEquals(cover?.div(100.0), CloudCoverInputSlot.from(decision).coverFraction)
                assertTrue("First City $condition cover=$cover", firstCity.clouds.visible)
                assertTrue("Open Landscape $condition cover=$cover", openLandscape.clouds.visible)
                assertTrue("Living Urban Park $condition cover=$cover", livingUrbanPark.weatherDecision.clouds.visible)
            }
        }
    }

    @Test fun `zero cover stays cloudless for clear or storm and probability alone remains inactive`() {
        val selected = Instant.parse("2026-12-23T12:37:00Z")
        for (condition in listOf(WeatherCondition.CLEAR, WeatherCondition.STORM)) {
            val reading = SceneReading(
                selectedInstant = selected,
                conditions = ScenePoint(selected, selected, setOf(condition), SceneEvidence.SUPPLIED, null),
                cloudCoverPercent = ScenePoint(selected, selected, 0.0, SceneEvidence.SUPPLIED, null),
                precipitationChancePercent = ScenePoint(
                    selected, selected, 95.0, SceneEvidence.PROBABILITY_ONLY, null,
                ),
                lightInterval = LightInterval(
                    selected.minusSeconds(60), selected.plusSeconds(60), LightPhase.DAY,
                ),
            )
            val decision = SceneWeatherDecision.resolve(reading, zone)

            assertFalse("$condition", decision.clouds.visible)
            assertEquals(0.0, decision.clouds.coverFraction!!, 0.0)
            assertEquals(
                if (condition == WeatherCondition.STORM) ScenePrecipitation.STORM else ScenePrecipitation.NONE,
                decision.precipitation,
            )
        }
    }

    @Test fun `empty condition preserves independent clouds and chance without deriving precipitation`() = runBlocking {
        val selected = Instant.parse("2026-10-28T20:00:00Z")
        val recording = DebugSg11StormFallbackCatalogFixture.unavailableRecording(
            DebugOx18ReviewScenario.location,
        )
        val reading = recording.reading(selected)
        val decision = SceneWeatherDecision.resolve(reading, zone)
        val city = FirstCityTheme.compose(decision, zone)
        val landscape = MinimalOpenLandscapeTheme.compose(decision)

        assertSharedDecision(decision, city, landscape, selected)
        assertNull(reading.conditions?.value)
        assertEquals(SceneEvidence.SUPPLIED_EMPTY, reading.conditions?.evidence)
        assertNull(city.sky)
        assertNull(landscape.sky)
        assertEquals(ScenePrecipitation.NONE, city.precipitation)
        assertEquals(ScenePrecipitation.NONE, landscape.precipitation)
        assertEquals(40.0, requireNotNull(reading.cloudCoverPercent?.value), 0.0)
        assertEquals(SceneEvidence.SUPPLIED, requireNotNull(reading.cloudCoverPercent).evidence)
        assertEquals(.4, requireNotNull(city.clouds.coverFraction), 0.0)
        assertTrue(city.clouds.visible)
        assertTrue(landscape.clouds.visible)
        assertEquals(25.0, requireNotNull(reading.precipitationChancePercent?.value), 0.0)
        assertEquals(SceneEvidence.PROBABILITY_ONLY, requireNotNull(reading.precipitationChancePercent).evidence)
        assertNull(reading.rainAmount?.value)
        assertNull(reading.precipitationRate?.value)
    }

    private fun assertSharedDecision(
        decision: SceneWeatherDecision,
        city: FirstCityComposition,
        landscape: MinimalOpenLandscapeComposition,
        selected: Instant,
    ) {
        assertSame(decision, city.weatherDecision)
        assertSame(decision, landscape.weatherDecision)
        assertEquals(selected, decision.selectedInstant)
        assertEquals(selected, city.selectedInstant)
        assertEquals(selected, landscape.selectedInstant)
    }

    private suspend fun sg4Reading(selected: Instant): SceneReading {
        val recording = sg4GapRecording(
            CatalogLoadRequest(
                location = DebugOx18ReviewScenario.location,
                datasetId = DatasetId(DebugCatalogActivity.SG4_GAP_REPLAY_ID),
                asOf = Instant.parse(DebugCatalogActivity.CHICAGO_REPLAY_AS_OF),
            ),
        )
        return recording.reading(selected)
    }

    private fun com.oxygen.weather.timeline.data.catalog.CatalogRecording.reading(
        selected: Instant,
    ): SceneReading {
        val window = when (val result = CatalogWindow.create(
            catalog = catalog,
            expectedSupport = expectedSupport,
            dailyExpectedSupport = dailyExpectedSupport,
        )) {
            is CatalogWindowResult.Success -> result.window
            is CatalogWindowResult.Failure -> error("OX-18 test catalog window failed: ${result.error}")
        }
        return SemanticSceneGenerator.generate(
            catalog,
            window,
            window.startInclusive,
            window.endExclusive,
        ).evaluate(selected)
    }
}
