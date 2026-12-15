package com.oxygen.weather.timeline.presentation.scene

import java.time.Instant
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SunVisualStageProjectionTest {
    private val sunrise = Instant.parse("2026-06-21T10:00:00Z")
    private val sunset = Instant.parse("2026-06-21T22:00:00Z")
    private val events = SolarDayEvents(LocalDate.parse("2026-06-21"), sunrise, sunset)

    private fun reading(
        instant: Instant,
        elevation: Double = 10.0,
        eventPair: SolarDayEvents? = events,
    ) = SceneReading(
        selectedInstant = instant,
        lightInterval = LightInterval(instant, instant.plusSeconds(1), LightPhase.DAY),
        solarEvents = eventPair,
        solarPosition = SolarPosition(180.0, elevation),
    )

    private fun atProgress(progress: Double) = sunrise.plusSeconds((12 * 3600 * progress).toLong())

    @Test fun `six visual stages use the selected instant and geometric twilight bands`() {
        assertEquals(SunVisualStage.BLUE_HOUR,
            SunVisualStageProjection.project(reading(sunrise.minusSeconds(1800), -9.0))?.lower)
        assertEquals(SunVisualStage.DAWN,
            SunVisualStageProjection.project(reading(sunrise.minusSeconds(600), -3.0))?.lower)
        assertEquals(SunVisualStage.SUNRISE,
            SunVisualStageProjection.project(reading(atProgress(.05)))?.lower)
        assertEquals(SunVisualStage.MIDDAY,
            SunVisualStageProjection.project(reading(atProgress(.30)))?.lower)
        assertEquals(SunVisualStage.EVENING,
            SunVisualStageProjection.project(reading(atProgress(.80)))?.lower)
        assertEquals(SunVisualStage.SUNSET,
            SunVisualStageProjection.project(reading(atProgress(.98)))?.upper)
        assertEquals(SunVisualStage.BLUE_HOUR,
            SunVisualStageProjection.project(reading(sunset.plusSeconds(600), -4.0))?.lower)
    }

    @Test fun `pre-sunrise stage thresholds include minus twelve and minus six in their approved ranges`() {
        assertEquals(SunVisualStage.DAWN,
            SunVisualStageProjection.project(reading(sunrise.minusSeconds(60), -6.0))?.lower)
        assertEquals(SunVisualStage.BLUE_HOUR,
            SunVisualStageProjection.project(reading(sunrise.minusSeconds(60), -12.0))?.lower)
        assertNull(SunVisualStageProjection.project(reading(sunrise.minusSeconds(60), -12.01)))
        assertNull(SunVisualStageProjection.project(reading(sunrise.minusSeconds(60), .1)))
        assertNull(SunVisualStageProjection.project(reading(sunset.plusSeconds(60), 0.0)))
    }

    @Test fun `in-daylight transitions cross-fade linearly in four-percent bands`() {
        val before = requireNotNull(SunVisualStageProjection.project(reading(atProgress(.13))))
        val middle = requireNotNull(SunVisualStageProjection.project(reading(atProgress(.15))))
        val after = requireNotNull(SunVisualStageProjection.project(reading(atProgress(.17))))
        assertEquals(0f, before.upperWeight, .001f)
        assertEquals(.5f, middle.upperWeight, .001f)
        assertEquals(1f, after.upperWeight, .001f)
        assertTrue(middle.weight(SunVisualStage.SUNRISE) > 0f)
        assertTrue(middle.weight(SunVisualStage.MIDDAY) > 0f)

        val selected = atProgress(.705)
        assertEquals(SunVisualStageProjection.project(reading(selected)),
            SunVisualStageProjection.project(reading(selected)))
    }

    @Test fun `sky tint is selected for valid events without requiring a visible disk`() {
        val sunriseFrame = requireNotNull(SunVisualStageProjection.project(reading(sunrise)))
        val middayFrame = requireNotNull(SunVisualStageProjection.project(reading(atProgress(.4))))
        val sunsetFrame = requireNotNull(SunVisualStageProjection.project(reading(sunset)))
        assertEquals(SunVisualStage.SUNRISE, sunriseFrame.lower)
        assertEquals(SunVisualStage.MIDDAY, middayFrame.lower)
        assertEquals(SunVisualStage.SUNSET, sunsetFrame.lower)
        assertTrue(sunriseFrame.skyTint != middayFrame.skyTint)
        assertTrue(middayFrame.skyTint != sunsetFrame.skyTint)

        val invalid = SolarDayEvents(LocalDate.parse("2026-06-21"), sunset, sunrise)
        assertNull(SunVisualStageProjection.project(reading(atProgress(.5), eventPair = invalid)))
        assertNull(SunVisualStageProjection.project(reading(atProgress(.5), eventPair = null)))
        assertNull(SunVisualStageProjection.project(reading(atProgress(.5)).copy(solarPosition = null)))
    }
}
