package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.scenecore.ScenePlane
import kotlin.math.cos
import kotlin.math.sin

/** Source artwork registered in the Park's shared normalized scene frame. */
internal object UrbanParkLightingGeometry {
    const val REFERENCE_WIDTH_PIXELS = 887
    const val REFERENCE_HEIGHT_PIXELS = 1774
    const val COORDINATE_ORIGIN = "top-left"
    const val PLANE_ORDER = "background, middleground, foreground"
    const val DEPTH_CONVENTION = "later planes are nearer; positive direction depth points away from camera"

    val assets = listOf(
        UrbanParkPlaneAsset(ScenePlane.BACKGROUND, "urban_park_background.png", 0),
        UrbanParkPlaneAsset(ScenePlane.MIDDLEGROUND, "urban_park_middleground.png", 1),
        UrbanParkPlaneAsset(ScenePlane.FOREGROUND, "urban_park_foreground_matte.png", 2),
    )

    val receiverRegions = listOf(
        UrbanParkReceiverRegion(
            id = "grass",
            plane = ScenePlane.MIDDLEGROUND,
            normal = ParkVector3(0.0, 1.0, 0.0),
            colorArgb = 0xFF00E5FF.toInt(),
            polygons = listOf(
                polygon(.00f, .558f, .580f, .558f, .580f, .748f, .00f, .748f),
                polygon(.00f, .818f, 1.00f, .818f, 1.00f, 1.00f, .00f, 1.00f),
            ),
        ),
        UrbanParkReceiverRegion(
            id = "kiosk-sign",
            plane = ScenePlane.MIDDLEGROUND,
            normal = ParkVector3(0.0, 0.0, -1.0),
            colorArgb = 0xFFFFD54F.toInt(),
            polygons = listOf(
                polygon(.618f, .560f, .754f, .559f, .754f, .635f, .618f, .636f),
            ),
        ),
        UrbanParkReceiverRegion(
            id = "kiosk-front",
            plane = ScenePlane.MIDDLEGROUND,
            normal = ParkVector3(0.0, 0.0, -1.0),
            colorArgb = 0xFFFF8A65.toInt(),
            polygons = listOf(
                polygon(.584f, .520f, .790f, .526f, .790f, .674f, .580f, .674f),
            ),
        ),
        UrbanParkReceiverRegion(
            id = "kiosk-side",
            plane = ScenePlane.MIDDLEGROUND,
            normal = ParkVector3(.4472, 0.0, -.8944),
            colorArgb = 0xFFFFAB91.toInt(),
            polygons = listOf(
                polygon(.790f, .526f, .862f, .508f, .864f, .660f, .790f, .674f),
            ),
        ),
        UrbanParkReceiverRegion(
            id = "mural-wall",
            plane = ScenePlane.FOREGROUND,
            normal = ParkVector3(0.0, 0.0, -1.0),
            colorArgb = 0xFF80D8FF.toInt(),
            polygons = listOf(
                polygon(.080f, .489f, .350f, .544f, .350f, .630f, .080f, .646f),
            ),
        ),
        UrbanParkReceiverRegion(
            id = "pathway",
            plane = ScenePlane.FOREGROUND,
            normal = ParkVector3(0.0, 1.0, 0.0),
            colorArgb = 0xFFAED581.toInt(),
            polygons = listOf(
                polygon(
                    .440f, .720f, .620f, .720f, .700f, .722f, .730f, .740f,
                    .690f, .758f, .662f, .786f, .682f, .826f, .716f, .900f,
                    .750f, 1.000f, .228f, 1.000f, .270f, .914f, .302f, .832f,
                    .330f, .774f, .368f, .732f, .410f, .720f,
                ),
            ),
        ),
        UrbanParkReceiverRegion(
            id = "water",
            plane = ScenePlane.FOREGROUND,
            normal = ParkVector3(0.0, 1.0, 0.0),
            colorArgb = 0xFF4FC3F7.toInt(),
            polygons = listOf(
                polygon(.922f, .845f, 1.000f, .835f, 1.000f, 1.000f, .820f, 1.000f, .790f, .938f),
            ),
        ),
        UrbanParkReceiverRegion(
            id = "banner",
            plane = ScenePlane.FOREGROUND,
            normal = ParkVector3(0.0, 0.0, -1.0),
            colorArgb = 0xFFCE93D8.toInt(),
            polygons = listOf(
                polygon(.738f, .294f, .910f, .294f, .910f, .450f, .738f, .450f),
            ),
        ),
    )

    val fixtureAnchors = listOf(
        UrbanParkFixtureAnchor("wall-lamp", ScenePlane.FOREGROUND, ParkUnitPoint(.268f, .470f), ParkUnitPoint(.252f, .498f)),
        UrbanParkFixtureAnchor("street-lamp", ScenePlane.FOREGROUND, ParkUnitPoint(.875f, .224f), ParkUnitPoint(.936f, .718f)),
    )

    /** Stable image-space landmarks for foliage groups; no vegetation receiver masks are authored yet. */
    val vegetationAnchors = listOf(
        UrbanParkFeatureAnchor("mural-vines", ScenePlane.FOREGROUND, ParkUnitPoint(.025f, .548f)),
        UrbanParkFeatureAnchor("kiosk-planters", ScenePlane.MIDDLEGROUND, ParkUnitPoint(.715f, .716f)),
        UrbanParkFeatureAnchor("left-path-grasses", ScenePlane.FOREGROUND, ParkUnitPoint(.105f, .884f)),
        UrbanParkFeatureAnchor("waterside-planting", ScenePlane.FOREGROUND, ParkUnitPoint(.780f, .755f)),
    )

    val casterProxies = listOf(
        UrbanParkCasterProxy(
            id = "kiosk",
            plane = ScenePlane.MIDDLEGROUND,
            base = ParkUnitPoint(.784f, .704f),
            colorArgb = 0xFFFF7043.toInt(),
            polygons = listOf(
                polygon(.584f, .522f, .827f, .519f, .860f, .538f, .860f, .674f, .790f, .704f, .584f, .690f),
            ),
        ),
        UrbanParkCasterProxy(
            id = "street-lamp",
            plane = ScenePlane.FOREGROUND,
            base = ParkUnitPoint(.936f, .718f),
            colorArgb = 0xFFFFF176.toInt(),
            polygons = listOf(
                polygon(.838f, .279f, .831f, .231f, .844f, .202f, .868f, .184f, .898f, .184f, .922f, .202f, .939f, .233f, .946f, .270f),
                polygon(.802f, .286f, .815f, .258f, .840f, .246f, .900f, .247f, .923f, .265f, .927f, .296f, .913f, .327f, .855f, .334f, .820f, .318f),
                polygon(.928f, .300f, .962f, .300f, .962f, .724f, .920f, .724f),
            ),
        ),
        UrbanParkCasterProxy(
            id = "wall-lamp",
            plane = ScenePlane.FOREGROUND,
            base = ParkUnitPoint(.252f, .498f),
            colorArgb = 0xFFFFF176.toInt(),
            polygons = listOf(
                polygon(.207f, .439f, .252f, .435f, .289f, .448f, .309f, .473f, .294f, .497f, .231f, .501f, .195f, .483f),
            ),
        ),
        UrbanParkCasterProxy(
            id = "banner",
            plane = ScenePlane.FOREGROUND,
            base = ParkUnitPoint(.910f, .450f),
            colorArgb = 0xFFCE93D8.toInt(),
            polygons = listOf(
                polygon(.738f, .294f, .910f, .294f, .910f, .450f, .738f, .450f),
            ),
        ),
    )

    private fun polygon(vararg coordinates: Float): UrbanParkPolygon {
        require(coordinates.size >= 6 && coordinates.size % 2 == 0)
        return UrbanParkPolygon(coordinates.toList().chunked(2).map { (x, y) -> ParkUnitPoint(x, y) })
    }
}

internal data class UrbanParkPlaneAsset(
    val plane: ScenePlane,
    val fileName: String,
    val depthOrder: Int,
)

internal data class ParkUnitPoint(val x: Float, val y: Float) {
    init {
        require(x.isFinite() && y.isFinite())
        require(x in 0f..1f && y in 0f..1f)
    }
}

internal data class UrbanParkPolygon(val points: List<ParkUnitPoint>) {
    init {
        require(points.size >= 3)
    }
}

internal data class ParkVector3(val x: Double, val y: Double, val z: Double) {
    init {
        require(x.isFinite() && y.isFinite() && z.isFinite())
        require(kotlin.math.abs(x * x + y * y + z * z - 1.0) < .001)
    }
}

internal data class UrbanParkReceiverRegion(
    val id: String,
    val plane: ScenePlane,
    val normal: ParkVector3,
    val colorArgb: Int,
    val polygons: List<UrbanParkPolygon>,
)

internal data class UrbanParkFixtureAnchor(
    val id: String,
    val plane: ScenePlane,
    val source: ParkUnitPoint,
    val ground: ParkUnitPoint,
)

internal data class UrbanParkFeatureAnchor(
    val id: String,
    val plane: ScenePlane,
    val source: ParkUnitPoint,
)

internal data class UrbanParkCasterProxy(
    val id: String,
    val plane: ScenePlane,
    val base: ParkUnitPoint,
    val colorArgb: Int,
    val polygons: List<UrbanParkPolygon>,
)

/** Artistic theme-local coordinates; they are not a compass-aligned camera frame. */
internal data class UrbanParkVirtualDirection(
    val unboundedSweepProgress: Double,
    val horizontal: Double,
    val vertical: Double,
    val depth: Double,
)

internal object UrbanParkDirectionMapping {
    /**
     * Keeps the full sunrise-to-sunset sweep on the scene's left-to-right axis.
     * Progress is intentionally unbounded so twilight directions continue past both edges.
     * Callers performing surface-light calculations normalize the returned coordinates.
     */
    fun map(progress: Double, geometricElevationDegrees: Double): UrbanParkVirtualDirection {
        require(progress.isFinite())
        require(geometricElevationDegrees.isFinite() && geometricElevationDegrees in -90.0..90.0)
        val elevationRadians = Math.toRadians(geometricElevationDegrees)
        val elevationCosine = cos(elevationRadians)
        return UrbanParkVirtualDirection(
            unboundedSweepProgress = progress,
            horizontal = (2.0 * progress - 1.0) * elevationCosine,
            vertical = sin(elevationRadians),
            depth = elevationCosine,
        )
    }

    fun fromSolarPath(
        selectedInstant: java.time.Instant,
        events: SolarDayEvents?,
        selectedPosition: SolarPosition?,
        anchors: SolarPathAnchors?,
    ): UrbanParkVirtualDirection? {
        val position = selectedPosition ?: return null
        return fromCelestialDirection(
            selectedInstant,
            events,
            position.azimuthDegrees,
            position.geometricElevationDegrees,
            anchors,
        )
    }

    fun fromLunarPath(
        selectedInstant: java.time.Instant,
        events: SolarDayEvents?,
        selectedPosition: LunarPosition?,
        anchors: SolarPathAnchors?,
    ): UrbanParkVirtualDirection? {
        val position = selectedPosition ?: return null
        return fromCelestialDirection(
            selectedInstant,
            events,
            position.azimuthDegrees,
            position.geometricElevationDegrees,
            anchors,
        )
    }

    private fun fromCelestialDirection(
        selectedInstant: java.time.Instant,
        events: SolarDayEvents?,
        azimuthDegrees: Double,
        geometricElevationDegrees: Double,
        anchors: SolarPathAnchors?,
    ): UrbanParkVirtualDirection? {
        val progress = SolarPathProjection.sweepProgress(selectedInstant, events, azimuthDegrees, anchors) ?: return null
        return map(progress, geometricElevationDegrees)
    }
}
