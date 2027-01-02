package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.presentation.DailyFixtureFields
import com.oxygen.weather.timeline.presentation.HourlyFixtureFields
import com.oxygen.weather.timeline.presentation.SceneDataFixtureDefinition
import com.oxygen.weather.timeline.presentation.SceneDataFixtureDefinitions
import com.oxygen.weather.timeline.presentation.SceneDataFixtureSource
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant
import java.time.ZoneId

class UrbanParkFixturePlacementTest {
    private val zone = ZoneId.of("America/Chicago")
    private val selected = Instant.parse("2026-10-28T15:42:00Z")

    @Test
    fun activeParkRoutesExposeTheirParkOwnedPlacementDeclarations() {
        val reading = SceneReading(
            selectedInstant = selected,
            lightInterval = LightInterval(selected.minusSeconds(60), selected.plusSeconds(60), LightPhase.DAY),
        )
        val firstCity = FirstCityTheme.compose(reading, zone)
        val catalog = UrbanParkComposition(
            firstCity = firstCity,
            selectedWeatherSymbolId = null,
            wallReader = UrbanParkWallReader(selected, null, null, null, null),
            fixturePlacement = UrbanParkFixturePlacements.catalog,
        )
        val sharedProofComposition = UrbanParkComposition(
            firstCity = firstCity,
            selectedWeatherSymbolId = null,
            wallReader = UrbanParkWallReader(selected, null, null, null, null),
        )
        val living = LivingUrbanParkTheme.compose(SceneWeatherDecision.resolve(reading, zone))
        val catalogPlacement = requireNotNull(catalog.fixturePlacement)

        assertSame(UrbanParkFixturePlacements.catalog, catalog.fixturePlacement)
        assertEquals(null, sharedProofComposition.fixturePlacement)
        assertSame(UrbanParkFixturePlacements.living, living.fixturePlacement)
        assertEquals(UrbanParkFixtureRoute.CATALOG_URBAN_PARK, catalogPlacement.route)
        assertEquals(UrbanParkFixtureRoute.LIVING_URBAN_PARK, living.fixturePlacement.route)
        assertTrue(catalogPlacement.placements.all { it.surface != null && it.currentInput != null })
        assertTrue(catalogPlacement.retainedUnplaced.all { it.surface == null && it.currentInput == null })
    }

    @Test
    fun definitionReferencesKeepTheirExactTypedFieldsAndCurrentDisplaySupportSeparate() {
        val placements = UrbanParkFixturePlacements.catalog.placements
        val temperature = placements.single { it.role == UrbanParkFixtureRole.MURAL_CURRENT_TEMPERATURE }
        val temperatureDefinition = (temperature.source as UrbanParkFixtureSourceReference.Definition).definition
        val temperatureField = (temperatureDefinition.source as SceneDataFixtureSource.Hourly<*>).field
        assertSame(SceneDataFixtureDefinitions.HOURLY_TEMPERATURE_C, temperatureDefinition)
        assertSame(HourlyFixtureFields.TEMPERATURE_C, temperatureField)
        assertEquals(UrbanParkRendererInput.CATALOG_VIEW_TEMPERATURE, temperature.currentInput)
        assertEquals(UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL, temperature.currentSupport)
        assertEquals(UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT, temperature.bindingSupport)

        val sunrise = placements.single { it.role == UrbanParkFixtureRole.SUNRISE_PATH_ANCHOR }
        val sunriseDefinition = (sunrise.source as UrbanParkFixtureSourceReference.Definition).definition
        val sunriseField = (sunriseDefinition.source as SceneDataFixtureSource.Daily<*>).field
        assertSame(SceneDataFixtureDefinitions.DAILY_SUNRISE, sunriseDefinition)
        assertSame(DailyFixtureFields.SUNRISE, sunriseField)
        assertEquals(UrbanParkFixtureSupport.DAILY_SOURCE_DATE_AND_EXACT_EVENT_INSTANT, sunrise.currentSupport)
        assertEquals(sunrise.currentSupport, sunrise.bindingSupport)

        val sunset = placements.single { it.role == UrbanParkFixtureRole.SUNSET_PATH_ANCHOR }
        assertSame(DailyFixtureFields.SUNSET, (sunset.source as UrbanParkFixtureSourceReference.DailyField).field)
        assertEquals(UrbanParkRendererInput.FIRST_CITY_SOLAR_EVENTS, sunrise.currentInput)
        assertEquals(UrbanParkRendererInput.FIRST_CITY_SOLAR_EVENTS, sunset.currentInput)
    }

    @Test
    fun fieldOnlyAndDerivedPlacementsKeepTheirCurrentOwnersAndSourceSplit() {
        val declaration = UrbanParkFixturePlacements.catalog
        val placements = declaration.placements
        val apparent = placements.single { it.role == UrbanParkFixtureRole.MURAL_APPARENT_TEMPERATURE }
        assertSame(
            HourlyFixtureFields.APPARENT_TEMPERATURE_C,
            (apparent.source as UrbanParkFixtureSourceReference.HourlyField).field,
        )
        assertEquals(UrbanParkFixtureOwner.OX_FIX_8, apparent.owner)
        assertEquals(UrbanParkRendererInput.CATALOG_VIEW_APPARENT_TEMPERATURE, apparent.currentInput)
        assertEquals(UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL, apparent.currentSupport)
        assertEquals(UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT, apparent.bindingSupport)

        val chance = placements.single { it.role == UrbanParkFixtureRole.KIOSK_PRECIPITATION_CHANCE }
        assertSame(
            HourlyFixtureFields.PRECIPITATION_PROBABILITY_PERCENT,
            (chance.source as UrbanParkFixtureSourceReference.HourlyField).field,
        )
        assertEquals(UrbanParkFixtureOwner.OX_FIX_11, chance.owner)

        val speed = placements.single { it.role == UrbanParkFixtureRole.WIND_SPEED }
        val direction = placements.single { it.role == UrbanParkFixtureRole.WIND_FROM_DIRECTION }
        assertSame(HourlyFixtureFields.WIND_SPEED_KPH, (speed.source as UrbanParkFixtureSourceReference.HourlyField).field)
        assertSame(
            HourlyFixtureFields.WIND_DIRECTION_DEGREES,
            (direction.source as UrbanParkFixtureSourceReference.HourlyField).field,
        )
        assertEquals(UrbanParkFixtureOwner.OX_FIX_14, speed.owner)
        assertEquals(UrbanParkFixtureOwner.OX_FIX_14, direction.owner)
        assertEquals(UrbanParkRendererInput.WIND_BANNER_READING, speed.currentInput)
        assertEquals(UrbanParkRendererInput.WIND_BANNER_READING, direction.currentInput)
        assertEquals(UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL, speed.currentSupport)
        assertEquals(UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL, direction.currentSupport)
        assertEquals(UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT, speed.bindingSupport)
        assertEquals(UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT, direction.bindingSupport)

        val sunPosition = placements.single {
            it.role == UrbanParkFixtureRole.SELECTED_TIME_SOLAR_POSITION_AND_LIGHTING
        }
        assertEquals(
            UrbanParkSceneField.CALCULATED_SOLAR_POSITION,
            (sunPosition.source as UrbanParkFixtureSourceReference.SceneField).field,
        )
        val moonVisual = placements.single {
            it.role == UrbanParkFixtureRole.SELECTED_TIME_CALCULATED_LUNAR_VISUAL
        }
        assertEquals(
            UrbanParkSceneField.CALCULATED_LUNAR_STATE,
            (moonVisual.source as UrbanParkFixtureSourceReference.SceneField).field,
        )
        assertTrue(declaration.retainedUnplaced.none { it.role == UrbanParkFixtureRole.SELECTED_TIME_CALCULATED_LUNAR_VISUAL })
    }

    @Test
    fun providerMoonriseMoonsetAndPhaseRemainUnplacedFromMoonVisuals() {
        val retained = UrbanParkFixturePlacements.catalog.retainedUnplaced
        val moonrise = retained.single { it.role == UrbanParkFixtureRole.RETAINED_MOONRISE }
        val moonset = retained.single { it.role == UrbanParkFixtureRole.RETAINED_MOONSET }
        val phase = retained.single { it.role == UrbanParkFixtureRole.RETAINED_MOON_PHASE }

        assertSame(DailyFixtureFields.MOONRISE, (moonrise.source as UrbanParkFixtureSourceReference.DailyField).field)
        assertSame(DailyFixtureFields.MOONSET, (moonset.source as UrbanParkFixtureSourceReference.DailyField).field)
        val phaseDefinition = (phase.source as UrbanParkFixtureSourceReference.Definition).definition
        assertSame(SceneDataFixtureDefinitions.DAILY_MOON_PHASE, phaseDefinition)
        assertSame(
            DailyFixtureFields.MOON_PHASE,
            (phaseDefinition.source as SceneDataFixtureSource.Daily<*>).field,
        )
        assertTrue(retained.all { it.isRetainedUnplaced && it.owner == UrbanParkFixtureOwner.OX_FIX_4 })
    }

    @Test
    fun fixtureDefinitionsRemainFreeOfParkGeometry() {
        val definitionFieldTypes = SceneDataFixtureDefinition::class.java.declaredFields.map { it.type.name }

        assertFalse(definitionFieldTypes.any { it.contains("UrbanParkFixtureSurface") })
        assertFalse(definitionFieldTypes.any { it.contains("ScenePaintedSurfaceGeometry") })
    }
}
