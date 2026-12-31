package com.oxygen.weather.timeline.data.debug

import com.oxygen.weather.timeline.data.catalog.CatalogLocation
import com.oxygen.weather.timeline.data.catalog.CatalogRecording
import com.oxygen.weather.timeline.data.catalog.CatalogField
import com.oxygen.weather.timeline.data.catalog.CatalogOrigin
import com.oxygen.weather.timeline.data.catalog.DatasetId
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import java.time.Instant
import java.time.LocalDateTime

/** Fixed low/high/low wind sequence for installed Park timeline scrubbing evidence. */
internal object DebugParkWindDebrisThresholdFixture {
    const val SIMULATED_DATASET_ID = "park-wind-debris-threshold-simulated-v1"
    const val REPLAY_DATASET_ID = "park-wind-debris-threshold-replay-v1"
    const val AS_OF = "2026-10-28T12:00:00Z"
    const val DATE = "2026-10-28"
    const val BEFORE_HOUR = 10
    const val DURING_HOUR = 11
    const val AFTER_HOUR = 12
    const val BELOW_THRESHOLD_KPH = 15.9
    const val ACTIVE_WIND_KPH = 19.3
    const val WIND_BEARING_DEGREES = 225.0

    val asOf: Instant = Instant.parse(AS_OF)
    val simulatedDatasetId = DatasetId(SIMULATED_DATASET_ID)
    val replayDatasetId = DatasetId(REPLAY_DATASET_ID)

    fun definition(location: CatalogLocation) = DebugAuthoredCatalog(
        name = "Park wind threshold · low / high / low",
        location = location,
        datasetId = simulatedDatasetId,
        asOf = asOf,
        startLocal = local(BEFORE_HOUR),
        endLocalExclusive = local(AFTER_HOUR + 1),
        values = wind(BELOW_THRESHOLD_KPH),
        events = listOf(
            DebugAuthoredEvent(local(BEFORE_HOUR), local(BEFORE_HOUR + 1), wind(BELOW_THRESHOLD_KPH)),
            DebugAuthoredEvent(local(DURING_HOUR), local(DURING_HOUR + 1), wind(ACTIVE_WIND_KPH)),
            DebugAuthoredEvent(local(AFTER_HOUR), local(AFTER_HOUR + 1), wind(BELOW_THRESHOLD_KPH)),
        ),
    )

    fun matches(recording: CatalogRecording, location: CatalogLocation, datasetId: DatasetId): Boolean {
        if (recording.catalog.location != location || recording.catalog.datasetId != datasetId ||
            recording.catalog.asOf != asOf || recording.catalog.provenance.origin != CatalogOrigin.SIMULATED) return false
        val expected = listOf(
            BEFORE_HOUR to BELOW_THRESHOLD_KPH,
            DURING_HOUR to ACTIVE_WIND_KPH,
            AFTER_HOUR to BELOW_THRESHOLD_KPH,
        )
        return expected.all { (hour, speed) ->
            val instant = local(hour).atZone(location.timeZone).toInstant()
            val fact = recording.catalog.facts.singleOrNull { it.validTime == instant } ?: return@all false
            val daySupport = recording.expectedSupport[local(hour).toLocalDate()]
            val windSupport = daySupport?.get(CatalogField.WIND_SPEED_KPH) as? ExpectedFieldSupport.Points
            val directionSupport = daySupport?.get(CatalogField.WIND_DIRECTION_DEGREES) as? ExpectedFieldSupport.Points
            fact.windSpeedKph == speed && fact.windDirectionDegrees == WIND_BEARING_DEGREES &&
                windSupport?.instants?.contains(instant) == true && directionSupport?.instants?.contains(instant) == true
        }
    }

    private fun local(hour: Int) = LocalDateTime.parse("$DATET${hour.toString().padStart(2, '0')}:00")

    private fun wind(speedKph: Double) = DebugAuthoredWeatherValues(
        windSpeedKph = speedKph,
        windDirectionDegrees = WIND_BEARING_DEGREES,
    )

    private const val DATET = "2026-10-28T"
}
