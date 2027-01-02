package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolId
import com.oxygen.weather.timeline.data.catalog.WeatherEventId
import androidx.compose.ui.unit.IntRect
import com.oxygen.weather.scenecore.ScenePlaneContactShadow
import java.time.Instant

/** One bounded, distant-city veil. Event identities remain on the source reading. */
internal data class UrbanParkFogHazeTreatment(
    val eventIds: List<WeatherEventId>,
    /** Maximum ridge blend is 0.30; this is an artistic blend, not physical extinction. */
    val ridgeBlend: Float,
)

/** Explicit event authorization with a monotonic visibility modifier and a positive fallback. */
internal fun resolveUrbanParkFogHaze(reading: SceneReading): UrbanParkFogHazeTreatment? {
    val eventIds = reading.weatherEvents
        ?.takeIf { it.evidence == SceneEvidence.SUPPLIED }
        ?.value
        ?.map { it.id }
        ?.filter { it == WeatherEventId.FOG || it == WeatherEventId.FREEZING_FOG || it == WeatherEventId.HAZE_SMOKE }
        .orEmpty()
    if (eventIds.isEmpty()) return null

    val visibility = reading.visibilityKm
        ?.takeIf { it.evidence == SceneEvidence.SUPPLIED }
        ?.value
        ?.takeIf { it.isFinite() && it in 0.0..500.0 }
    val blend = visibility?.let { .30 - .24 * (it / 500.0) } ?: .18
    return UrbanParkFogHazeTreatment(eventIds, blend.coerceIn(0.0, .30).toFloat())
}

/** Park-only scene passes; their order is independent of First City's shared layer order. */
internal enum class UrbanParkLayer(val backToFrontPosition: Int) {
    BACKGROUND(0),
    SKY_UNDERLAY(10),
    FOG_HAZE(12),
    STARS(15),
    SUN(20),
    MOON(25),
    CLOUD_LAYER_1(30),
    CLOUD_LAYER_2(34),
    CLOUD_LAYER_3(38),
    WIND_DEBRIS_BEHIND_MIDDLEGROUND(42),
    PRECIPITATION_FAR(50),
    MIDDLEGROUND(100),
    WIND_DEBRIS_BETWEEN_PLANES(150),
    FOREGROUND(200),
    CONTACT_SHADOWS(210),
    ARTIFICIAL_EMITTER_AIR_GLOW(214),
    ARTIFICIAL_EMITTER_BULBS(218),
    ARTIFICIAL_EMITTER_POOLS(222),
    WIND_DEBRIS_IN_FRONT(240),
    PRECIPITATION_NEAR(250),
    DATE_SIGN(300),
    LOCATION_INSCRIPTION(302),
    MURAL_READER(304),
}

/** Fixed, testable treatment for one bounded Park precipitation depth field. */
internal data class UrbanParkPrecipitationFieldSpec(
    val markCount: Int,
    val scale: Float,
    val opacity: Float,
    val speed: Double,
    val cloudlessSourceTop: Float,
    val cloudlessSourceBottom: Float,
)

internal fun urbanParkPrecipitationFieldSpec(
    precipitation: CityPrecipitation,
    near: Boolean,
): UrbanParkPrecipitationFieldSpec {
    require(precipitation == CityPrecipitation.RAIN || precipitation == CityPrecipitation.SNOW)
    val rain = precipitation == CityPrecipitation.RAIN
    return UrbanParkPrecipitationFieldSpec(
        markCount = if (rain) URBAN_PARK_RAIN_MARKS_PER_FIELD else URBAN_PARK_SNOW_MARKS_PER_FIELD,
        scale = if (near) 1f else URBAN_PARK_FAR_SCALE,
        opacity = if (near) 1f else URBAN_PARK_FAR_OPACITY,
        speed = if (near) URBAN_PARK_NEAR_SPEED else URBAN_PARK_FAR_SPEED,
        cloudlessSourceTop = if (rain) .22f else .18f,
        cloudlessSourceBottom = if (rain) .34f else .30f,
    )
}

internal fun urbanParkPrecipitationPhase(
    index: Int,
    instantMillis: Long,
    speed: Double,
    reducedMotion: Boolean,
): Double {
    val seedPhase = urbanParkSeedPhase(index)
    if (reducedMotion) return seedPhase
    val epochCycles = instantMillis.toDouble() / URBAN_PARK_PRECIPITATION_CYCLE_MILLIS
    val value = epochCycles * speed + seedPhase
    return value - kotlin.math.floor(value)
}

private fun urbanParkSeedPhase(index: Int): Double = urbanParkSeedUnit(index, 97, 53, 101).toDouble()

private fun urbanParkSeedUnit(index: Int, linear: Int, quadratic: Int, offset: Int): Float {
    val value = (index.toLong() * linear + index.toLong() * index * quadratic + offset) % 997L
    return value.toFloat() / 997f
}

private const val URBAN_PARK_RAIN_MARKS_PER_FIELD = 400
private const val URBAN_PARK_SNOW_MARKS_PER_FIELD = 240
private const val URBAN_PARK_FAR_SCALE = .68f
private const val URBAN_PARK_FAR_OPACITY = .50f
private const val URBAN_PARK_FAR_SPEED = 1.0
private const val URBAN_PARK_NEAR_SPEED = 1.35
private const val URBAN_PARK_PRECIPITATION_CYCLE_MILLIS = 480_000.0

/** Stable Park cloud identities with their independent selected-time tracks. */
internal enum class UrbanParkCloudLayer(val sceneLayer: UrbanParkLayer) {
    LAYER_1(UrbanParkLayer.CLOUD_LAYER_1),
    LAYER_2(UrbanParkLayer.CLOUD_LAYER_2),
    LAYER_3(UrbanParkLayer.CLOUD_LAYER_3),
}

/** Park rendering reuses resolved First City weather/celestial inputs and adds Park-only cloud depth. */
internal data class UrbanParkComposition(
    val firstCity: FirstCityComposition,
    val selectedWeatherSymbolId: WeatherSymbolId?,
    val wallReader: UrbanParkWallReader,
    /** Debug preview only; normal production compositions leave declared emitters enabled. */
    val debugDisabledEmitterIds: Set<String> = emptySet(),
    /** Park-owned source map; absent on proof routes that reuse this composition type. */
    val fixturePlacement: UrbanParkFixturePlacementDeclaration? = null,
) {
    val selectedInstant: Instant get() = firstCity.selectedInstant

    init {
        require(wallReader.selectedInstant == selectedInstant)
    }

    val cloudLayers: List<UrbanParkCloudLayer> = when (selectedWeatherSymbolId) {
        WeatherSymbolId.PARTLY_SUNNY_CLOUDY,
        WeatherSymbolId.PARTLY_CLOUDY_NIGHT -> listOf(UrbanParkCloudLayer.LAYER_1)
        WeatherSymbolId.MOSTLY_CLOUDY -> listOf(
            UrbanParkCloudLayer.LAYER_1,
            UrbanParkCloudLayer.LAYER_2,
        )
        WeatherSymbolId.CLOUDY_OVERCAST -> UrbanParkCloudLayer.entries
        else -> emptyList()
    }

    val layerOrder: List<UrbanParkLayer> = buildList {
        add(UrbanParkLayer.SKY_UNDERLAY)
        add(UrbanParkLayer.BACKGROUND)
        if (resolveUrbanParkFogHaze(firstCity.weatherDecision.reading) != null) {
            add(UrbanParkLayer.FOG_HAZE)
        }
        add(UrbanParkLayer.STARS)
        if (firstCity.sunCue.visible) add(UrbanParkLayer.SUN)
        if (firstCity.moonCue.visible) add(UrbanParkLayer.MOON)
        cloudLayers.forEach { add(it.sceneLayer) }
        add(UrbanParkLayer.WIND_DEBRIS_BEHIND_MIDDLEGROUND)
        add(UrbanParkLayer.MIDDLEGROUND)
        add(UrbanParkLayer.WIND_DEBRIS_BETWEEN_PLANES)
        add(UrbanParkLayer.FOREGROUND)
        add(UrbanParkLayer.CONTACT_SHADOWS)
        add(UrbanParkLayer.ARTIFICIAL_EMITTER_AIR_GLOW)
        add(UrbanParkLayer.ARTIFICIAL_EMITTER_BULBS)
        add(UrbanParkLayer.ARTIFICIAL_EMITTER_POOLS)
        add(UrbanParkLayer.WIND_DEBRIS_IN_FRONT)
        if (FirstCityLayer.PRECIPITATION in firstCity.layerOrder) {
            add(UrbanParkLayer.PRECIPITATION_FAR)
            add(UrbanParkLayer.PRECIPITATION_NEAR)
        }
        add(UrbanParkLayer.DATE_SIGN)
        add(UrbanParkLayer.LOCATION_INSCRIPTION)
        add(UrbanParkLayer.MURAL_READER)
    }
}

/** One original caster contour mapped into a receiver-space shadow footprint. */
internal data class UrbanParkShadowFootprintArtwork(
    val maskResource: Int,
    val casterBounds: IntRect,
    val anchorX: Float,
    val anchorY: Float,
    val width: Float,
)

/** Fixed receiver-space art conventions for the two approved Park walkway shadow footprints. */
internal object UrbanParkShadowArtwork {
    val directionalFootprints = listOf(
        UrbanParkShadowFootprintArtwork(
            maskResource = com.oxygen.weather.timeline.R.drawable.urban_park_streetlamp_shadow_mask,
            casterBounds = IntRect(left = 699, top = 296, right = 874, bottom = 1203),
            anchorX = 585f,
            anchorY = 1260f,
            width = 52f,
        ),
        UrbanParkShadowFootprintArtwork(
            maskResource = com.oxygen.weather.timeline.R.drawable.urban_park_mural_edge_shadow_mask,
            casterBounds = IntRect(left = 301, top = 870, right = 400, bottom = 1136),
            anchorX = 482f,
            anchorY = 1226f,
            width = 58f,
        ),
    )

    val contactShadows = listOf(
        // Receiver-side contact point for the mural/ivy edge footprint.
        ScenePlaneContactShadow(centerX = 482f, centerY = 1226f, radiusX = 28f, radiusY = 8f),
        // Receiver-side contact point for the lamp foot, clipped to the authored walkway edge.
        ScenePlaneContactShadow(centerX = 585f, centerY = 1260f, radiusX = 34f, radiusY = 9f),
    )
}
