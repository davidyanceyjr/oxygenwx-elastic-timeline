package com.oxygen.weather.timeline.ui

import android.graphics.BitmapFactory
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import kotlinx.coroutines.delay
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import com.oxygen.weather.scenecore.SceneDescription
import com.oxygen.weather.scenecore.SceneEntry
import com.oxygen.weather.scenecore.ScenePaintedDataSurface
import com.oxygen.weather.scenecore.ScenePaintedDataSurfaceStyle
import com.oxygen.weather.scenecore.ScenePaintedPathLayer
import com.oxygen.weather.scenecore.ScenePaintedPathSurface
import com.oxygen.weather.scenecore.ScenePaintedSurfaceGeometry
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.ScenePlaneQuadrilateral
import com.oxygen.weather.scenecore.ScenePlaneTransform
import com.oxygen.weather.scenecore.ScenePlaneDirectionalShadowFootprint
import com.oxygen.weather.scenecore.createScenePaintedGlyphPath
import com.oxygen.weather.scenecore.drawScene
import com.oxygen.weather.scenecore.drawScenePaintedDataSurface
import com.oxygen.weather.scenecore.drawScenePaintedPathSurface
import com.oxygen.weather.scenecore.drawScenePlaneDirectionalResponse
import com.oxygen.weather.scenecore.drawScenePlaneContactShadows
import com.oxygen.weather.scenecore.drawScenePlaneLocalEmitter
import com.oxygen.weather.timeline.presentation.atmosphere.AtmosphereInput
import com.oxygen.weather.timeline.presentation.atmosphere.AtmospherePreview
import com.oxygen.weather.timeline.presentation.atmosphere.DepictionKind
import com.oxygen.weather.timeline.presentation.atmosphere.PrecipitationKind
import com.oxygen.weather.timeline.presentation.atmosphere.SceneVisualState
import com.oxygen.weather.timeline.presentation.atmosphere.SceneVisualStateMapper
import com.oxygen.weather.timeline.presentation.SkyFrame
import com.oxygen.weather.timeline.presentation.SelectedTemperatureAvailability
import com.oxygen.weather.timeline.presentation.SelectedTemperatureBinding
import com.oxygen.weather.timeline.data.PrecipitationAmount
import com.oxygen.weather.timeline.data.SkyCondition
import com.oxygen.weather.timeline.presentation.scene.CityTreatment
import com.oxygen.weather.timeline.presentation.scene.ambientDarkness
import com.oxygen.weather.timeline.presentation.scene.CityCloudDecision
import com.oxygen.weather.timeline.presentation.scene.CityCloudAppearance
import com.oxygen.weather.timeline.presentation.scene.CityPrecipitation
import com.oxygen.weather.timeline.presentation.scene.ScenePrecipitation
import com.oxygen.weather.timeline.presentation.scene.FirstCityDepthGroup
import com.oxygen.weather.timeline.presentation.scene.FirstCityComposition
import com.oxygen.weather.timeline.presentation.scene.FirstCityCanopyAsset
import com.oxygen.weather.timeline.presentation.scene.FirstCityElementId
import com.oxygen.weather.timeline.presentation.scene.FirstCityCloudRenderStyle
import com.oxygen.weather.timeline.presentation.scene.FirstCityRainRenderStyle
import com.oxygen.weather.timeline.presentation.scene.FirstCitySnowRenderStyle
import com.oxygen.weather.timeline.presentation.scene.FirstCityLayer
import com.oxygen.weather.timeline.presentation.scene.FirstCityPassReference
import com.oxygen.weather.timeline.presentation.scene.FirstCityTheme
import com.oxygen.weather.timeline.presentation.scene.SelectedTimeSkyPalette
import com.oxygen.weather.timeline.presentation.scene.UrbanParkCloudLayer
import com.oxygen.weather.timeline.presentation.scene.UrbanParkComposition
import com.oxygen.weather.timeline.presentation.scene.UrbanParkSceneResources
import com.oxygen.weather.timeline.presentation.scene.RegisteredWorldPlanes
import com.oxygen.weather.timeline.presentation.scene.RegisteredSceneReceiver
import com.oxygen.weather.timeline.presentation.scene.CatalogWorld3FixtureDeclaration
import com.oxygen.weather.timeline.presentation.scene.drawRegisteredPlanePass
import com.oxygen.weather.timeline.presentation.scene.drawRegisteredDirectionalReceiverPass
import com.oxygen.weather.timeline.presentation.scene.drawRegisteredContactPass
import com.oxygen.weather.timeline.presentation.scene.urbanParkPrecipitationFieldSpec
import com.oxygen.weather.timeline.presentation.scene.urbanParkPrecipitationPhase
import com.oxygen.weather.timeline.presentation.scene.ParkCloudTrackOffsets
import com.oxygen.weather.timeline.presentation.scene.UrbanParkShadowArtwork
import com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSign
import com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSign
import com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSurface
import com.oxygen.weather.timeline.presentation.scene.UrbanParkLayer
import com.oxygen.weather.timeline.presentation.scene.resolveUrbanParkFogHaze
import com.oxygen.weather.timeline.presentation.scene.resolveUrbanParkEmitters
import com.oxygen.weather.timeline.presentation.scene.UrbanParkSolarMaskBounds
import com.oxygen.weather.timeline.presentation.scene.UrbanParkSolarReceiver
import com.oxygen.weather.timeline.presentation.scene.resolveUrbanParkSolarResponse
import com.oxygen.weather.timeline.presentation.scene.resolveUrbanParkLunarResponse
import com.oxygen.weather.timeline.presentation.scene.resolveUrbanParkSolarShadowProjection
import com.oxygen.weather.timeline.presentation.scene.resolveUrbanParkLunarShadowProjection
import com.oxygen.weather.timeline.presentation.scene.createUrbanParkWallReaderSurface
import com.oxygen.weather.timeline.presentation.scene.FirstCityWorldBounds
import com.oxygen.weather.timeline.presentation.scene.LivingUrbanParkComposition
import com.oxygen.weather.timeline.presentation.scene.LivingUrbanParkDataSurfaceDeclaration
import com.oxygen.weather.timeline.presentation.scene.LivingUrbanParkDepthPass
import com.oxygen.weather.timeline.presentation.scene.LivingUrbanParkElementId
import com.oxygen.weather.timeline.presentation.scene.LivingUrbanParkElementRole
import com.oxygen.weather.timeline.presentation.scene.LivingUrbanParkGeometry
import com.oxygen.weather.timeline.presentation.scene.ParkElementGeometry
import com.oxygen.weather.timeline.presentation.scene.ParkPoint
import com.oxygen.weather.timeline.presentation.scene.ParkQuadrilateral
import com.oxygen.weather.timeline.presentation.scene.canopyRenderInput
import com.oxygen.weather.timeline.presentation.scene.treeGroupRenderInput
import com.oxygen.weather.timeline.presentation.scene.OpenLandscapeElementId
import com.oxygen.weather.timeline.presentation.scene.OpenLandscapePass
import com.oxygen.weather.timeline.presentation.scene.OpenLandscapeCloudRenderStyle
import com.oxygen.weather.timeline.presentation.scene.OpenLandscapeRainRenderStyle
import com.oxygen.weather.timeline.presentation.scene.OpenLandscapeSnowRenderStyle
import com.oxygen.weather.timeline.presentation.scene.MinimalOpenLandscapeComposition
import com.oxygen.weather.timeline.presentation.scene.SceneReading
import com.oxygen.weather.timeline.presentation.scene.LunarAstronomicalState
import com.oxygen.weather.timeline.presentation.scene.LightPhase
import com.oxygen.weather.timeline.presentation.scene.SolarPathProjection
import com.oxygen.weather.timeline.presentation.scene.UrbanParkLunarOpacity
import com.oxygen.weather.timeline.presentation.scene.SelectedTimeLightingFrame
import com.oxygen.weather.timeline.presentation.scene.SelectedTimeLightingMode
import com.oxygen.weather.timeline.presentation.scene.SceneCloudRenderInput
import com.oxygen.weather.timeline.presentation.scene.SceneRainRenderInput
import com.oxygen.weather.timeline.presentation.scene.SceneSnowRenderInput
import com.oxygen.weather.timeline.presentation.scene.cloudRenderInput
import com.oxygen.weather.timeline.presentation.scene.rainRenderInput
import com.oxygen.weather.timeline.presentation.scene.snowRenderInput
import java.time.ZoneId
import java.time.Instant
import java.time.format.DateTimeFormatter
import java.util.Locale
import com.oxygen.weather.timeline.R
import android.animation.ValueAnimator
import kotlin.math.PI
import kotlin.math.floor
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin

private const val CLOUD_REGION_FRACTION = .33f
private const val URBAN_PARK_CLOUD_REGION_FRACTION = .40f
private const val URBAN_PARK_NEW_MOON_GLOW_CUTOFF = .005f
private const val CITY_RAIN_CLOUD_BASE_FRACTION = .24f
private const val CITY_RAIN_FIELD_BOTTOM_FRACTION = .87f
private const val CITY_RAIN_DEFAULT_START_FRACTION = .52f

private val URBAN_PARK_STAR_POSITIONS = listOf(
    .08f to .075f, .15f to .19f, .22f to .105f, .31f to .16f,
    .39f to .07f, .47f to .20f, .55f to .11f, .64f to .17f,
    .72f to .08f, .81f to .19f, .89f to .105f, .96f to .16f,
)

/** Decorative-only rendering. Legible forecast facts are supplied by UI text above this layer. */
@Composable
fun AtmosphericScene(input: AtmosphereInput, modifier: Modifier = Modifier) {
    val state = remember(input) { SceneVisualStateMapper.map(input) }
    AtmosphericScene(state = state, input = input, modifier = modifier)
}

/** Typed adapter seam; the current renderer keeps receiving the original forecast values. */
@Composable
fun AtmosphericScene(state: SceneVisualState, input: AtmosphereInput, modifier: Modifier = Modifier) {
    AtmosphericScene(
        state = state,
        localHour = input.localHour,
        selectedHour = input.selectedHour,
        modifier = modifier,
    )
}

/** Catalog route: presentation has already supplied a typed decorative state. */
@Composable
fun CatalogAtmosphericScene(
    state: SceneVisualState,
    localHour: Double,
    phaseHours: Double,
    modifier: Modifier = Modifier,
) {
    AtmosphericScene(state, localHour, phaseHours, modifier)
}

/** Catalog renderer: draws the decisions resolved by the first-city composition. */
@Composable
fun CatalogAtmosphericScene(
    composition: FirstCityComposition,
    omitOptionalCityLayers: Boolean = false,
    canopyOverride: ImageBitmap? = null,
    modifier: Modifier = Modifier,
) {
    val lunarImage = rememberLunarPhaseImage(
        composition.lunarVisualState.takeIf { composition.moonCue.visible },
    )
    val architecture = ImageBitmap.imageResource(R.drawable.sg2_city_architecture)
    val canopyAsset = composition.canopyRenderInput().asset
    val canopy = canopyOverride ?: ImageBitmap.imageResource(when (canopyAsset) {
        FirstCityCanopyAsset.BASELINE -> R.drawable.sg2_city_canopy
        FirstCityCanopyAsset.OLIVE -> R.drawable.sg2_city_canopy_olive
    })
    val reducedMotion = !ValueAnimator.areAnimatorsEnabled()
    val sceneDescription = SceneDescription(
        composition.layerOrder.map { layer ->
            SceneEntry {
                when (layer) {
                    FirstCityLayer.SKY -> {
                        val sky = composition.sky
                        if (sky == null) {
                            drawCityWorld(composition.treatment)
                        } else {
                            val cloudiness = composition.clouds.coverFraction
                            val storm = composition.precipitation == CityPrecipitation.STORM
                            drawSkyPalette(sky.condition, sky.daylight, cloudiness, storm)
                            if (composition.precipitation == CityPrecipitation.RAIN) {
                                drawRect(Brush.verticalGradient(
                                    0f to Color(0xFF4B6072), .55f to Color(0xFF5F7385),
                                    1f to Color.Transparent,
                                ))
                            }
                        }
                    }
                    FirstCityLayer.STARS -> drawCityStars(composition.treatment)
                    FirstCityLayer.TIME_CUE -> if (composition.cue.visible) {
                        drawCityTimeCue(composition.cue, composition.treatment)
                    }
                    FirstCityLayer.LUNAR_CUE -> if (composition.moonCue.visible) {
                        drawCityLunarCue(composition.moonCue, lunarImage)
                    }
                    FirstCityLayer.BACKGROUND_CLOUDS -> {
                        val input = composition.cloudRenderInput(layer)
                        check(input.selectedInstant == composition.selectedInstant)
                        check(input.id == FirstCityElementId.CLOUD_COVER)
                        check(input.pass.layer == layer)
                        drawCloudRenderer(input, reducedMotion)
                    }
                    FirstCityLayer.BACKGROUND_ARCHITECTURE -> {
                        composition.sky?.let { sky ->
                            val cloudiness = composition.clouds.coverFraction
                            val storm = composition.precipitation == CityPrecipitation.STORM
                            drawLandscape(
                                hazeStrength = 0f,
                                horizon = sceneHorizonColor(sky.condition, sky.daylight, cloudiness, storm),
                                daylight = sky.daylight,
                                isStorm = storm,
                            )
                        }
                        drawAlignedLayer(architecture)
                    }
                    FirstCityLayer.ATMOSPHERE -> composition.sky?.let { sky ->
                        drawCityDiffuseLight(
                            composition.cue.position,
                            composition.treatment,
                            composition.clouds.coverFraction,
                        )
                    }
                    FirstCityLayer.MIDDLE_GROUND_CLOUDS -> {
                        val input = composition.cloudRenderInput(layer)
                        check(input.selectedInstant == composition.selectedInstant)
                        check(input.id == FirstCityElementId.CLOUD_COVER)
                        check(input.pass.layer == layer)
                        drawCloudRenderer(input, reducedMotion)
                    }
                    FirstCityLayer.FOREGROUND_ARCHITECTURE -> drawCityForegroundLayer(architecture)
                    FirstCityLayer.CANOPY -> {
                        val input = composition.canopyRenderInput()
                        check(input.selectedInstant == composition.selectedInstant)
                        check(input.pass.layer == layer)
                        check(input.id == FirstCityElementId.CANOPY)
                        check(input.bounds == FirstCityWorldBounds(0f, 0f,
                            FirstCityTheme.worldWidth.toFloat(), FirstCityTheme.worldHeight.toFloat()))
                        drawAlignedLayer(canopy)
                    }
                    FirstCityLayer.TIME_WASH -> drawCityTimeWash(composition.treatment)
                    FirstCityLayer.READOUT_QUIET_ZONE -> drawCityReadoutQuietZone()
                    FirstCityLayer.WINDOW_LIGHTS -> if (!omitOptionalCityLayers) drawCityWindowLights()
                    FirstCityLayer.PRECIPITATION -> {
                        drawRect(
                            brush = Brush.verticalGradient(
                                0f to Color.Transparent,
                                .5f to Color(0x09091828),
                                1f to Color(0xDD081626),
                            ),
                        )
                        when (composition.precipitation) {
                            CityPrecipitation.RAIN -> {
                                val input = composition.rainRenderInput()
                                check(input.selectedInstant == composition.selectedInstant)
                                check(input.id == FirstCityElementId.PRECIPITATION_FIELD)
                                check(input.pass.layer == FirstCityLayer.PRECIPITATION)
                                drawRainRenderer(input)
                            }
                            CityPrecipitation.SNOW -> {
                                val input = composition.snowRenderInput()
                                check(input.selectedInstant == composition.selectedInstant)
                                check(input.id == FirstCityElementId.PRECIPITATION_FIELD)
                                check(input.pass.layer == FirstCityLayer.PRECIPITATION)
                                drawSnowRenderer(input)
                            }
                            CityPrecipitation.NONE, CityPrecipitation.STORM -> Unit
                        }
                    }
                }
            }
        },
    )
    Canvas(modifier.fillMaxSize()) {
        drawScene(sceneDescription)
    }
}

@Composable
internal fun rememberLunarPhaseImage(
    state: LunarAstronomicalState?,
    urbanParkMaster: Boolean = false,
): ImageBitmap? {
    val context = LocalContext.current.applicationContext
    val renderer = remember(context, urbanParkMaster) {
        LunarPhaseBitmapRenderer(context, urbanParkMaster)
    }
    val image = remember(renderer) { mutableStateOf<ImageBitmap?>(null) }
    val renderKey = state?.let(LunarPhaseRenderKey::from)
    DisposableEffect(renderer) {
        onDispose { renderer.release() }
    }
    LaunchedEffect(renderer, renderKey) {
        if (state == null) {
            renderer.clearDisplayed()
            image.value = null
        } else {
            val bitmap = renderer.render(state)
            renderer.markDisplayed(bitmap)
            image.value = bitmap.asImageBitmap()
        }
    }
    return image.value
}

@Composable
private fun loadRequiredUrbanParkBitmap(resourceId: Int): ImageBitmap? {
    val context = LocalContext.current
    return remember(context, resourceId) {
        try {
            BitmapFactory.decodeResource(context.resources, resourceId)
                ?.takeIf { it.width > 0 && it.height > 0 }
                ?.asImageBitmap()
        } catch (_: RuntimeException) {
            null
        }
    }
}

/** Resolves every required debug-fixture resource before the screen chooses its fact host. */
@Composable
internal fun rememberCatalogWorld3FixtureDeclaration(): CatalogWorld3FixtureDeclaration? {
    if (!com.oxygen.weather.timeline.BuildConfig.DEBUG) return null
    val background = loadRequiredUrbanParkBitmap(CatalogWorld3FixtureDeclaration.backgroundResourceId)
    val middleground = loadRequiredUrbanParkBitmap(CatalogWorld3FixtureDeclaration.middlegroundResourceId)
    val foreground = loadRequiredUrbanParkBitmap(CatalogWorld3FixtureDeclaration.foregroundResourceId)
    val walkwayMask = loadRequiredUrbanParkBitmap(CatalogWorld3FixtureDeclaration.walkwayMaskResourceId)
    return remember(background, middleground, foreground, walkwayMask) {
        if (background == null || middleground == null || foreground == null || walkwayMask == null) {
            null
        } else {
            CatalogWorld3FixtureDeclaration.register(
                background = background,
                middleground = middleground,
                foreground = foreground,
                walkwayMask = walkwayMask,
            )
        }
    }
}

/** Minimal RUN.3 comparison scene; all role decisions and operations remain app-owned. */
@Composable
internal fun CatalogTrustedWorldCompositionScene(
    firstCity: FirstCityComposition,
    registered: WorldPackRegisteredComposition,
    selectedLocationName: String?,
    selectedLocationDisplayLabel: String?,
    owner: WorldPackHostOwnership<WorldPackRegisteredComposition>? = null,
    ownerId: String? = null,
    proofLabel: String,
    onWorldObservation: ((String) -> Unit)? = null,
    onReleaseObservation: ((ReleaseWorldObservation) -> Unit)? = null,
) {
    val lighting = firstCity.weatherDecision.environmentalLighting
    val solarAnchors = firstCity.weatherDecision.reading.solarPathAnchors
    val lightPhase = firstCity.weatherDecision.reading.lightPhase
    val fogHaze = resolveUrbanParkFogHaze(firstCity.weatherDecision.reading)
    val solarResponse = resolveUrbanParkSolarResponse(
        lighting,
        solarAnchors,
        UrbanParkSolarReceiver.WALKWAY_TOP_FACING,
    )
    val lunarResponse = resolveUrbanParkLunarResponse(
        lighting,
        lightPhase,
        UrbanParkSolarReceiver.WALKWAY_TOP_FACING,
    )
    val sconceAnchor = registered.emitterAnchors.singleOrNull { it.id == "wall-sconce-west" }
    val emitterStates = resolveUrbanParkEmitters(
        firstCity.weatherDecision.environmentalLighting.selectedTimeMode,
        anchorOverrides = sconceAnchor?.let { anchor ->
            mapOf(anchor.id to (anchor.anchor.x.toFloat() to anchor.anchor.y.toFloat()))
        }.orEmpty(),
    )
    val sconceState = emitterStates.singleOrNull { it.instance.id == "wall-sconce-west" }
    val windDebrisSprites = registered.windDebrisSprites
    val sconceReceiverMask = sconceState?.let { loadRequiredUrbanParkBitmap(it.instance.receiverMaskRes) }
    val sconceGlassMask = sconceState?.let { loadRequiredUrbanParkBitmap(it.instance.type.glassMaskRes) }
    val roleOrder = trustedWorldCompositionRoleOrder(
        fogEligible = fogHaze != null,
        sunVisible = firstCity.sunCue.visible,
        moonVisible = firstCity.moonCue.visible,
        walkwayResponseEligible = solarResponse != null || lunarResponse != null,
        fixtureEmitterEligible = sconceAnchor != null,
        windDebrisEligible = windDebrisSprites.size == 3,
    )
    val paletteOverlay = trustedWorldSkyPaletteOverlay(
        skyPresent = registered.skyDisposition == WorldPackSkyDisposition.PRESENT,
        skyDataAvailable = firstCity.sky != null,
        selectedTimeFrameAvailable = firstCity.selectedTimeLighting != null,
        palette = registered.skyPalette,
    )
    val lunarImage = rememberLunarPhaseImage(
        firstCity.lunarVisualState.takeIf { firstCity.moonCue.visible },
        urbanParkMaster = true,
    )
    val lunarGlow = loadRequiredUrbanParkBitmap(R.drawable.moon_glow)
    val moonlightStrength = urbanParkMoonlightStrength(firstCity)
    val lastCanvasBounds = remember(ownerId) { mutableStateOf(IntSize.Zero) }
    val currentWorldObserver = rememberUpdatedState(onWorldObservation)
    val currentReleaseObserver = rememberUpdatedState(onReleaseObservation)
    val sceneReading = firstCity.weatherDecision.reading
    LaunchedEffect(
        ownerId,
        selectedLocationName,
        selectedLocationDisplayLabel,
        registered.packId,
        registered.version,
        registered.contentIdentity,
        registered.referenceIds,
        registered.receiverReferenceId,
        registered.skyDisposition,
        registered.skyPalette,
        lastCanvasBounds.value,
        firstCity.weatherDecision.reading,
        firstCity.selectedTimeLighting,
        firstCity.sunCue,
        firstCity.moonCue,
        roleOrder,
        paletteOverlay,
        fogHaze,
        solarResponse,
        lunarResponse,
        sconceAnchor,
        sconceState,
    ) {
        val observe = currentWorldObserver.value ?: return@LaunchedEffect
        val bounds = lastCanvasBounds.value
        if (bounds.width <= 0 || bounds.height <= 0) return@LaunchedEffect
        val reading = firstCity.weatherDecision.reading
        val receiver = registered.walkwayReceiver
        val transform = registered.planes.stack.centerCropTransform(
            Size(bounds.width.toFloat(), bounds.height.toFloat()),
        )
        val planeReferences = registered.referenceIds.entries.joinToString(",") { (role, referenceId) ->
            "${role.name}=$referenceId"
        }
        val eventPoint = reading.weatherEvents
        val visibilityPoint = reading.visibilityKm
        observe(
            "run3-resolved owner=${ownerId ?: "internal-reference"} " +
                "placeName=$selectedLocationName placeDisplayLabel=$selectedLocationDisplayLabel " +
                "pack=${registered.packId} version=${registered.version} identity=${registered.contentIdentity} " +
                "canvas=${bounds.width}x${bounds.height} " +
                "source=${registered.planes.stack.background.width}x${registered.planes.stack.background.height} " +
                "transformOffset=${transform.destinationOffset.x},${transform.destinationOffset.y} " +
                "transformSize=${transform.destinationSize.width}x${transform.destinationSize.height} " +
                "refs=$planeReferences receiver=${receiver.plane}:${registered.receiverReferenceId} " +
                "receiverBounds=${receiver.bounds.left},${receiver.bounds.top},${receiver.bounds.right},${receiver.bounds.bottom} " +
                "receiverMask=${receiver.mask.width}x${receiver.mask.height} " +
                "skyDisposition=${registered.skyDisposition} skyPalette=${registered.skyPalette} " +
                "skyOverlay=$paletteOverlay skyData=${firstCity.sky} " +
                "selectedInstant=${reading.selectedInstant} " +
                "conditionSample=${reading.conditions?.sourceValidTime}/${reading.conditions?.evidence} " +
                "eventSample=${eventPoint?.sourceValidTime}/${eventPoint?.evidence}/${eventPoint?.value} " +
                "visibility=${visibilityPoint?.value}/${visibilityPoint?.evidence}/sample=${visibilityPoint?.sourceValidTime} " +
                "selectedLighting=${firstCity.selectedTimeLighting} lightPhase=${reading.lightPhase} " +
                "solarAnchors=${reading.solarPathAnchors} sunDirection=${firstCity.weatherDecision.environmentalLighting.sun} " +
                "moonDirection=${firstCity.weatherDecision.environmentalLighting.moon} " +
                "sunCue=${firstCity.sunCue} moonCue=${firstCity.moonCue} " +
                "cloudAttenuation=${firstCity.weatherDecision.environmentalLighting.cloudAttenuation} " +
                "roles=${roleOrder.joinToString(">")} fog=$fogHaze solarResponse=$solarResponse " +
                "lunarResponse=$lunarResponse emitterAnchor=$sconceAnchor",
        )
    }

    LaunchedEffect(
        registered.packId,
        registered.contentIdentity,
        windDebrisSprites.size,
        lastCanvasBounds.value,
        sceneReading.selectedInstant,
        sceneReading.windFixturePair,
        sceneReading.windFixtureDisplacement,
    ) {
        if (registered.packId != "registered-park-wind-debris-v5" || windDebrisSprites.size != 3) {
            return@LaunchedEffect
        }
        // Coalesce an active timeline drag to its settled selected instant.
        delay(500L)
        val pair = sceneReading.windFixturePair
        currentReleaseObserver.value?.invoke(
            ReleaseWorldObservation(
                event = "wind-debris-selected-time",
                packId = registered.packId,
                contentIdentity = registered.contentIdentity,
                committedPackId = registered.packId,
                sceneSelectedInstant = sceneReading.selectedInstant.toString(),
                windPairActive = pair != null,
                windPairStart = pair?.startInclusive?.toString(),
                windPairEnd = pair?.endExclusive?.toString(),
                windSpeedKph = pair?.speedKph,
                windFromDegrees = pair?.windFromDegrees,
                windDisplacementXViewportLengths = sceneReading.windFixtureDisplacement.xViewportLengths,
                windDisplacementYViewportLengths = sceneReading.windFixtureDisplacement.yViewportLengths,
                sceneViewportWidthPx = lastCanvasBounds.value.width,
                sceneViewportHeightPx = lastCanvasBounds.value.height,
                windSpriteAssetCount = windDebrisSprites.size,
                windSpriteInstanceCount = if (
                    windDebrisEventActive(pair?.speedKph) && ValueAnimator.areAnimatorsEnabled()
                ) {
                    windDebrisTotalParticleCount()
                } else {
                    0
                },
            ),
        )
    }

    Box(Modifier.fillMaxSize()) {
        key(ownerId ?: "run3-internal-reference") {
            if (owner != null && ownerId != null) {
                DisposableEffect(owner, ownerId) {
                    onDispose { owner.drawNodeDetached(ownerId) }
                }
            }
            Canvas(
                modifier = Modifier.fillMaxSize()
                    .onSizeChanged { bounds ->
                        if (bounds != lastCanvasBounds.value) {
                            lastCanvasBounds.value = bounds
                            onWorldObservation?.invoke("run3-canvas-bounds:${bounds.width}x${bounds.height}")
                        }
                    }
                    .semantics { contentDescription = proofLabel }
                    .testTag("run3TrustedWorldCanvas"),
            ) {
                ownerId?.let { owner?.recordDraw(it) }
                val planeTransform = registered.planes.stack.centerCropTransform(size)
                val sceneDescription = SceneDescription(
                    entries = roleOrder.map { role ->
                        SceneEntry {
                            when (role) {
                                TrustedWorldCompositionRole.BACKGROUND -> {
                                    drawRegisteredPlanePass(
                                        registered.planes,
                                        ScenePlane.BACKGROUND,
                                        planeTransform,
                                        firstCity.selectedTimeLighting?.let {
                                            urbanParkPlaneGrade(UrbanParkLayer.BACKGROUND, it)
                                        },
                                    )
                                    firstCity.selectedTimeLighting?.let { drawSelectedTimeLighting(it.skyPalette) }
                                }
                                TrustedWorldCompositionRole.WEATHER_SKY -> {
                                    val sky = firstCity.sky
                                    if (sky == null) {
                                        drawCityWorld(firstCity.treatment)
                                    } else {
                                        drawSkyPalette(
                                            sky.condition,
                                            sky.daylight,
                                            firstCity.clouds.coverFraction,
                                            firstCity.precipitation == CityPrecipitation.STORM,
                                        )
                                        paletteOverlay?.let(::drawSelectedTimeLighting)
                                        if (firstCity.precipitation == CityPrecipitation.RAIN) {
                                            drawRect(
                                                Brush.verticalGradient(
                                                    0f to Color(0xFF4B6072),
                                                    .55f to Color(0xFF5F7385),
                                                    1f to Color.Transparent,
                                                ),
                                            )
                                        }
                                    }
                                }
                                TrustedWorldCompositionRole.FOG_HAZE -> fogHaze?.let { treatment ->
                                    drawRect(
                                        color = Color(0xFFDDE6E3).copy(alpha = treatment.ridgeBlend),
                                        topLeft = Offset(0f, size.height * .45f),
                                        size = Size(size.width, size.height * .11f),
                                    )
                                }
                                TrustedWorldCompositionRole.STARS -> {
                                    drawCityStars(firstCity.treatment, firstCity.selectedTimeLighting?.mode)
                                    drawUrbanParkStarAmbient(firstCity.selectedTimeLighting)
                                }
                                TrustedWorldCompositionRole.SUN -> drawCityTimeCue(
                                    firstCity.sunCue,
                                    firstCity.treatment,
                                )
                                TrustedWorldCompositionRole.MOON -> {
                                    drawUrbanParkLunarCue(
                                        cue = firstCity.moonCue,
                                        referenceScale = firstCity.sunCue.scale,
                                        lunarImage = lunarImage,
                                        glowImage = lunarGlow,
                                        lightPhase = firstCity.weatherDecision.reading.lightPhase,
                                        illumination = firstCity.lunarVisualState?.illuminatedFraction,
                                    )
                                    drawUrbanParkMoonlightAmbient(
                                        moonPosition = firstCity.moonCue.position.takeIf { firstCity.moonCue.visible },
                                        strength = moonlightStrength,
                                    )
                                }
                                TrustedWorldCompositionRole.WIND_DEBRIS_BEHIND_MIDDLEGROUND -> {
                                    val reading = firstCity.weatherDecision.reading
                                    drawWindDebrisBandPass(
                                        sprites = windDebrisSprites,
                                        band = WindDebrisDepthBand.BEHIND_MIDDLEGROUND,
                                        windSpeedKph = reading.windFixturePair?.speedKph,
                                        windFromDegrees = reading.windFixturePair?.windFromDegrees,
                                        windActive = reading.windFixturePair != null,
                                        displacement = reading.windFixtureDisplacement,
                                        reducedMotion = !ValueAnimator.areAnimatorsEnabled(),
                                    )
                                }
                                TrustedWorldCompositionRole.MIDDLEGROUND -> drawRegisteredPlanePass(
                                    registered.planes,
                                    ScenePlane.MIDDLEGROUND,
                                    planeTransform,
                                    firstCity.selectedTimeLighting?.let {
                                        urbanParkPlaneGrade(UrbanParkLayer.MIDDLEGROUND, it)
                                    },
                                )
                                TrustedWorldCompositionRole.WIND_DEBRIS_BETWEEN_PLANES -> {
                                    val reading = firstCity.weatherDecision.reading
                                    drawWindDebrisBandPass(
                                        sprites = windDebrisSprites,
                                        band = WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND,
                                        windSpeedKph = reading.windFixturePair?.speedKph,
                                        windFromDegrees = reading.windFixturePair?.windFromDegrees,
                                        windActive = reading.windFixturePair != null,
                                        displacement = reading.windFixtureDisplacement,
                                        reducedMotion = !ValueAnimator.areAnimatorsEnabled(),
                                    )
                                }
                                TrustedWorldCompositionRole.FOREGROUND -> drawRegisteredPlanePass(
                                    registered.planes,
                                    ScenePlane.FOREGROUND,
                                    planeTransform,
                                    firstCity.selectedTimeLighting?.let {
                                        urbanParkPlaneGrade(UrbanParkLayer.FOREGROUND, it)
                                    },
                                )
                                TrustedWorldCompositionRole.EMITTER_AIR_GLOW,
                                TrustedWorldCompositionRole.EMITTER_BULBS,
                                TrustedWorldCompositionRole.EMITTER_POOLS -> {
                                    val state = sconceState
                                    val receiverMask = sconceReceiverMask
                                    val glassMask = sconceGlassMask
                                    if (state != null && receiverMask != null && glassMask != null) {
                                        val type = state.instance.type
                                        drawScenePlaneLocalEmitter(
                                            image = registered.planes.image(ScenePlane.FOREGROUND),
                                            receiverMask = receiverMask,
                                            glassMask = glassMask,
                                            receiverBounds = type.receiverBounds,
                                            glassBounds = type.glassBounds,
                                            transform = planeTransform,
                                            anchorX = state.instance.anchorX + type.bulbOffset.first,
                                            anchorY = state.instance.anchorY + type.bulbOffset.second,
                                            tint = type.tint,
                                            bulbIntensity = state.bulb,
                                            glowIntensity = state.glow,
                                            poolIntensity = state.pool,
                                            filamentLength = type.filamentLength,
                                            filamentWidth = type.filamentWidth,
                                            filamentAngleDegrees = type.filamentAngleDegrees,
                                            bulbGlowRadiusX = type.bulbGlowRadiusX,
                                            bulbGlowRadiusY = type.bulbGlowRadiusY,
                                            airGlowRadiusX = type.airGlowRadiusX,
                                            airGlowRadiusY = type.airGlowRadiusY,
                                            poolCenterX = type.poolCenterX,
                                            poolCenterY = type.poolCenterY,
                                            poolRadiusX = type.poolRadiusX,
                                            poolRadiusY = type.poolRadiusY,
                                            poolRotationDegrees = type.poolRotationDegrees,
                                            poolFalloffHeightFraction = type.poolFalloffHeightFraction,
                                            poolPeakAlpha = type.poolPeakAlpha,
                                            drawAirGlow = role == TrustedWorldCompositionRole.EMITTER_AIR_GLOW,
                                            drawBulb = role == TrustedWorldCompositionRole.EMITTER_BULBS,
                                            drawReceiverPool = role == TrustedWorldCompositionRole.EMITTER_POOLS,
                                        )
                                    }
                                }
                                TrustedWorldCompositionRole.WALKWAY_RESPONSE -> {
                                    solarResponse?.let { response ->
                                        drawRegisteredDirectionalReceiverPass(
                                            receiver = registered.walkwayReceiver,
                                            transform = planeTransform,
                                            tint = response.tint,
                                            intensity = response.intensity,
                                            cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                        )
                                    }
                                    lunarResponse?.let { response ->
                                        drawRegisteredDirectionalReceiverPass(
                                            receiver = registered.walkwayReceiver,
                                            transform = planeTransform,
                                            tint = response.tint,
                                            intensity = response.intensity,
                                            cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                        )
                                    }
                                }
                                TrustedWorldCompositionRole.WIND_DEBRIS_IN_FRONT -> {
                                    val reading = firstCity.weatherDecision.reading
                                    drawWindDebrisBandPass(
                                        sprites = windDebrisSprites,
                                        band = WindDebrisDepthBand.IN_FRONT_OF_FOREGROUND,
                                        windSpeedKph = reading.windFixturePair?.speedKph,
                                        windFromDegrees = reading.windFixturePair?.windFromDegrees,
                                        windActive = reading.windFixturePair != null,
                                        displacement = reading.windFixtureDisplacement,
                                        reducedMotion = !ValueAnimator.areAnimatorsEnabled(),
                                    )
                                }
                            }
                        }
                    },
                )
                drawScene(sceneDescription)
            }
        }
        Text(
            text = proofLabel,
            color = Color.White,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.align(Alignment.TopStart).padding(12.dp)
                .testTag("run3TrustedWorldLabel"),
        )
    }
}

private enum class CatalogWorld3FixtureRole {
    SKY_UNDERLAY,
    BACKGROUND,
    FOG_HAZE,
    STARS,
    SUN,
    MOON,
    CLOUD_1,
    CLOUD_2,
    CLOUD_3,
    MIDDLEGROUND,
    FOREGROUND,
    CONTACT_SHADOWS,
    EMITTER_AIR_GLOW,
    EMITTER_BULBS,
    EMITTER_POOLS,
    PRECIPITATION_FAR,
    PRECIPITATION_NEAR,
    DATE_SIGN,
    LOCATION_INSCRIPTION,
    MURAL_READER,
}

/** A fixture-owned order built from the selected first-city facts and Park art roles. */
private fun catalogWorld3FixtureRoleOrder(
    composition: UrbanParkComposition,
): List<CatalogWorld3FixtureRole> = buildList {
    val firstCity = composition.firstCity
    add(CatalogWorld3FixtureRole.BACKGROUND)
    add(CatalogWorld3FixtureRole.SKY_UNDERLAY)
    if (resolveUrbanParkFogHaze(firstCity.weatherDecision.reading) != null) {
        add(CatalogWorld3FixtureRole.FOG_HAZE)
    }
    add(CatalogWorld3FixtureRole.STARS)
    if (firstCity.sunCue.visible) add(CatalogWorld3FixtureRole.SUN)
    if (firstCity.moonCue.visible) add(CatalogWorld3FixtureRole.MOON)
    composition.cloudLayers.forEach { layer ->
        add(when (layer) {
            UrbanParkCloudLayer.LAYER_1 -> CatalogWorld3FixtureRole.CLOUD_1
            UrbanParkCloudLayer.LAYER_2 -> CatalogWorld3FixtureRole.CLOUD_2
            UrbanParkCloudLayer.LAYER_3 -> CatalogWorld3FixtureRole.CLOUD_3
        })
    }
    add(CatalogWorld3FixtureRole.MIDDLEGROUND)
    add(CatalogWorld3FixtureRole.FOREGROUND)
    add(CatalogWorld3FixtureRole.CONTACT_SHADOWS)
    add(CatalogWorld3FixtureRole.EMITTER_AIR_GLOW)
    add(CatalogWorld3FixtureRole.EMITTER_BULBS)
    add(CatalogWorld3FixtureRole.EMITTER_POOLS)
    if (FirstCityLayer.PRECIPITATION in firstCity.layerOrder) {
        add(CatalogWorld3FixtureRole.PRECIPITATION_FAR)
        add(CatalogWorld3FixtureRole.PRECIPITATION_NEAR)
    }
    add(CatalogWorld3FixtureRole.DATE_SIGN)
    add(CatalogWorld3FixtureRole.LOCATION_INSCRIPTION)
    add(CatalogWorld3FixtureRole.MURAL_READER)
}

/** Independently declared same-art fixture using the registered plane and receiver seam. */
@Composable
internal fun CatalogWorld3FixtureScene(
    declaration: CatalogWorld3FixtureDeclaration,
    composition: UrbanParkComposition,
    selectedLocationName: String?,
    selectedLocationDisplayLabel: String?,
    selectedLocationPopulation: Int?,
    precipitationChancePercent: Double?,
    locationTimeZone: ZoneId,
    windReading: UrbanParkWindBannerReading,
    onChooseLocation: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val registeredPlanes = declaration.planes
    val planes = registeredPlanes.stack
    val middleground = planes.middleground
    val foreground = planes.foreground
    val walkwayReceiver = declaration.walkwayReceiver
    val firstCity = composition.firstCity
    val cloudArtwork = listOf(
        UrbanParkCloudArtwork(
            loadRequiredUrbanParkBitmap(R.drawable.urban_park_cloud_v0),
            loadRequiredUrbanParkBitmap(R.drawable.urban_park_cloud_response_v0),
        ),
        UrbanParkCloudArtwork(
            loadRequiredUrbanParkBitmap(R.drawable.urban_park_cloud_v1),
            loadRequiredUrbanParkBitmap(R.drawable.urban_park_cloud_response_v1),
        ),
        UrbanParkCloudArtwork(
            loadRequiredUrbanParkBitmap(R.drawable.urban_park_cloud_v2),
            loadRequiredUrbanParkBitmap(R.drawable.urban_park_cloud_response_v2),
        ),
        UrbanParkCloudArtwork(
            loadRequiredUrbanParkBitmap(R.drawable.urban_park_cloud_v3),
            loadRequiredUrbanParkBitmap(R.drawable.urban_park_cloud_response_v3),
        ),
    )
    val blueWallSolarMask = loadRequiredUrbanParkBitmap(R.drawable.urban_park_blue_wall_solar_mask)
    val directionalShadowFootprints = UrbanParkShadowArtwork.directionalFootprints.mapNotNull { artwork ->
        loadRequiredUrbanParkBitmap(artwork.maskResource)?.let { image ->
            ScenePlaneDirectionalShadowFootprint(
                image = image,
                casterBounds = artwork.casterBounds,
                anchorX = artwork.anchorX,
                anchorY = artwork.anchorY,
                width = artwork.width,
            )
        }
    }
    val emitterStates = resolveUrbanParkEmitters(
        firstCity.weatherDecision.environmentalLighting.selectedTimeMode,
        emptySet(),
    )
    val emitterArtwork = emitterStates.mapNotNull { state ->
        val receiverMask = loadRequiredUrbanParkBitmap(state.instance.receiverMaskRes)
        val glassMask = loadRequiredUrbanParkBitmap(state.instance.type.glassMaskRes)
        if (receiverMask == null || glassMask == null) null
        else state.instance.id to (receiverMask to glassMask)
    }.toMap()
    val fogHaze = resolveUrbanParkFogHaze(firstCity.weatherDecision.reading)
    val moonlightStrength = urbanParkMoonlightStrength(firstCity)
    val precipitationCloudLayers = composition.cloudLayers.takeIf { firstCity.clouds.visible } ?: emptyList()
    val precipitationCloudFallback = firstCity.clouds.visible && composition.cloudLayers.isEmpty() &&
        (firstCity.precipitation == ScenePrecipitation.RAIN ||
            firstCity.precipitation == ScenePrecipitation.SNOW)
    val lunarImage = rememberLunarPhaseImage(
        firstCity.lunarVisualState.takeIf { firstCity.moonCue.visible },
        urbanParkMaster = true,
    )
    val lunarGlow = loadRequiredUrbanParkBitmap(R.drawable.moon_glow)
    val focusedInstant = composition.selectedInstant
    val dateSign = remember(focusedInstant, locationTimeZone) {
        UrbanParkDateSign(focusedInstant, locationTimeZone)
    }
    val locationSign = remember(
        selectedLocationDisplayLabel, selectedLocationPopulation, precipitationChancePercent,
        focusedInstant, locationTimeZone,
    ) {
        UrbanParkLocationSign(
            selectedLocationDisplayLabel ?: selectedLocationName,
            focusedInstant,
            locationTimeZone,
            selectedLocationPopulation,
            precipitationChancePercent,
        )
    }
    val locationTextIsNight = firstCity.weatherDecision.environmentalLighting.selectedTimeMode ==
        SelectedTimeLightingMode.NIGHT
    val locationTextStyle = remember(middleground, locationTextIsNight) {
        urbanParkPlacardTextStyle(middleground, locationTextIsNight, 24f, 14f, 1f)
    }
    val locationValueSurface = remember(foreground, locationSign.locationText, locationTextStyle) {
        ScenePaintedDataSurface(
            locationSign.locationText, IntSize(foreground.width, foreground.height),
            UrbanParkLocationSurface.locationValue, locationTextStyle,
        )
    }
    val muralReader = remember(composition.wallReader, foreground, locationSign, dateSign) {
        createUrbanParkWallReaderSurface(
            composition.wallReader,
            foreground,
            locationSign.currentTimeLabel,
            dateSign.monthDayLabel,
        )
    }
    val context = LocalContext.current
    val windBanner = remember(windReading, foreground, context) {
        createUrbanParkWindBannerSurface(windReading, foreground)
    }
    val windHeading = remember(foreground, context) {
        createUrbanParkWindHeadingSurface(
            foreground,
            context.resources.getFont(R.font.unifrakturcook_bold),
        )
    }
    val welcomeSurface = remember(foreground, locationTextStyle) {
        ScenePaintedDataSurface(
            value = UrbanParkLocationSurface.WELCOME_LABEL,
            sourcePlaneSize = IntSize(foreground.width, foreground.height),
            geometry = UrbanParkLocationSurface.welcome,
            style = locationTextStyle,
        )
    }
    val populationValueSurface = remember(foreground, locationSign.populationText, locationTextStyle) {
        locationSign.populationText?.let { value -> ScenePaintedDataSurface(
            value,
            IntSize(foreground.width, foreground.height),
            UrbanParkLocationSurface.populationValue,
            locationTextStyle,
        ) }
    }
    val precipitationChanceSurface = remember(
        foreground, locationSign.precipitationChanceText, locationTextStyle,
    ) {
        locationSign.precipitationChanceText?.let { value -> ScenePaintedDataSurface(
            value,
            IntSize(foreground.width, foreground.height),
            UrbanParkLocationSurface.precipitationValue,
            locationTextStyle,
        ) }
    }
    val viewportSize = remember { mutableStateOf(IntSize.Zero) }
    val density = LocalDensity.current
    Box(modifier.fillMaxSize()) {
        Canvas(
            modifier = Modifier.fillMaxSize()
                .onSizeChanged { viewportSize.value = it }
                .semantics {
                    contentDescription = "${dateSign.accessibleDescription} " +
                        "${locationSign.accessibleDescription} " +
                        composition.wallReader.accessibleDescription + " " +
                        windReading.contentDescription
                }
                .testTag("world3CompositionProofCanvas"),
        ) {
            check(composition.wallReader.selectedInstant == composition.selectedInstant)
            val planeTransform = registeredPlanes.stack.centerCropTransform(size)
            val sceneDescription = SceneDescription(
                entries = catalogWorld3FixtureRoleOrder(composition).map { role ->
                    SceneEntry {
                        when (role) {
                            CatalogWorld3FixtureRole.SKY_UNDERLAY -> {
                                val sky = firstCity.sky
                                if (sky == null) {
                                    drawCityWorld(firstCity.treatment)
                                } else {
                                    drawSkyPalette(
                                        sky.condition,
                                        sky.daylight,
                                        firstCity.clouds.coverFraction,
                                        firstCity.precipitation == CityPrecipitation.STORM,
                                    )
                                    if (firstCity.selectedTimeLighting != null) {
                                        drawSelectedTimeLighting(declaration.skyPalette)
                                    }
                                    if (firstCity.precipitation == CityPrecipitation.RAIN) {
                                        drawRect(Brush.verticalGradient(
                                            0f to Color(0xFF4B6072), .55f to Color(0xFF5F7385),
                                            1f to Color.Transparent,
                                        ))
                                    }
                                }
                                if (precipitationCloudFallback) {
                                    drawUrbanParkCloudLayer(
                                        cloudArtwork,
                                        UrbanParkCloudLayer.LAYER_1,
                                        firstCity.selectedTimeLighting,
                                        firstCity.weatherDecision.environmentalLighting.ambientIntensity
                                            ?.value?.toFloat(),
                                        firstCity.weatherDecision.reading.parkCloudTrackOffsets.layer1,
                                    )
                                }
                            }
                            CatalogWorld3FixtureRole.BACKGROUND -> {
                                drawRegisteredPlanePass(
                                    registeredPlanes,
                                    ScenePlane.BACKGROUND,
                                    planeTransform,
                                    firstCity.selectedTimeLighting?.let {
                                        urbanParkPlaneGrade(UrbanParkLayer.BACKGROUND, it)
                                    },
                                )
                                firstCity.selectedTimeLighting?.let { drawSelectedTimeLighting(it.skyPalette) }
                            }
                            CatalogWorld3FixtureRole.FOG_HAZE -> fogHaze?.let { treatment ->
                                drawRect(
                                    color = Color(0xFFDDE6E3).copy(alpha = treatment.ridgeBlend),
                                    topLeft = Offset(0f, size.height * .45f),
                                    size = Size(size.width, size.height * .11f),
                                )
                            }
                            CatalogWorld3FixtureRole.STARS -> drawCityStars(
                                firstCity.treatment,
                                firstCity.selectedTimeLighting?.mode,
                            )
                            CatalogWorld3FixtureRole.SUN -> drawCityTimeCue(
                                firstCity.sunCue,
                                firstCity.treatment,
                            )
                            CatalogWorld3FixtureRole.MOON -> {
                                drawUrbanParkLunarCue(
                                    cue = firstCity.moonCue,
                                    referenceScale = firstCity.sunCue.scale,
                                    lunarImage = lunarImage,
                                    glowImage = lunarGlow,
                                    lightPhase = firstCity.weatherDecision.reading.lightPhase,
                                    illumination = firstCity.lunarVisualState?.illuminatedFraction,
                                )
                                drawUrbanParkMoonlightAmbient(
                                    moonPosition = firstCity.moonCue.position.takeIf { firstCity.moonCue.visible },
                                    strength = moonlightStrength,
                                )
                            }
                            CatalogWorld3FixtureRole.CLOUD_1 -> drawUrbanParkCloudLayer(
                                cloudArtwork,
                                UrbanParkCloudLayer.LAYER_1,
                                firstCity.selectedTimeLighting,
                                firstCity.weatherDecision.environmentalLighting.ambientIntensity?.value?.toFloat(),
                                firstCity.weatherDecision.reading.parkCloudTrackOffsets.layer1,
                            )
                            CatalogWorld3FixtureRole.CLOUD_2 -> drawUrbanParkCloudLayer(
                                cloudArtwork,
                                UrbanParkCloudLayer.LAYER_2,
                                firstCity.selectedTimeLighting,
                                firstCity.weatherDecision.environmentalLighting.ambientIntensity?.value?.toFloat(),
                                firstCity.weatherDecision.reading.parkCloudTrackOffsets.layer2,
                            )
                            CatalogWorld3FixtureRole.CLOUD_3 -> drawUrbanParkCloudLayer(
                                cloudArtwork,
                                UrbanParkCloudLayer.LAYER_3,
                                firstCity.selectedTimeLighting,
                                firstCity.weatherDecision.environmentalLighting.ambientIntensity?.value?.toFloat(),
                                firstCity.weatherDecision.reading.parkCloudTrackOffsets.layer3,
                            )
                            CatalogWorld3FixtureRole.MIDDLEGROUND -> drawRegisteredPlanePass(
                                registeredPlanes,
                                ScenePlane.MIDDLEGROUND,
                                planeTransform,
                                firstCity.selectedTimeLighting?.let {
                                    urbanParkPlaneGrade(UrbanParkLayer.MIDDLEGROUND, it)
                                },
                            )
                            CatalogWorld3FixtureRole.FOREGROUND -> {
                                drawRegisteredPlanePass(
                                    registeredPlanes,
                                    ScenePlane.FOREGROUND,
                                    planeTransform,
                                    firstCity.selectedTimeLighting?.let {
                                        urbanParkPlaneGrade(UrbanParkLayer.FOREGROUND, it)
                                    },
                                )
                                val lighting = firstCity.weatherDecision.environmentalLighting
                                val solarAnchors = firstCity.weatherDecision.reading.solarPathAnchors
                                val solarShadowProjection = resolveUrbanParkSolarShadowProjection(lighting, solarAnchors)
                                val lightPhase = firstCity.weatherDecision.reading.lightPhase
                                val lunarShadowProjection = resolveUrbanParkLunarShadowProjection(lighting, lightPhase)
                                resolveUrbanParkSolarResponse(
                                    lighting,
                                    solarAnchors,
                                    UrbanParkSolarReceiver.WALKWAY_TOP_FACING,
                                )?.let { response ->
                                    drawRegisteredDirectionalReceiverPass(
                                        receiver = walkwayReceiver,
                                        transform = planeTransform,
                                        tint = response.tint,
                                        intensity = response.intensity,
                                        cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                        shadowFootprints = directionalShadowFootprints,
                                        shadowProjection = solarShadowProjection,
                                        shadowContrastOpacityCap = 0.48f,
                                        shadowContrastSourceStrength = response.shadowContrastStrength,
                                        shadowFeatherRadiusPx = 12f,
                                    )
                                }
                                blueWallSolarMask?.let { mask ->
                                    resolveUrbanParkSolarResponse(
                                        lighting,
                                        solarAnchors,
                                        UrbanParkSolarReceiver.BLUE_WALL_SCENE_LEFT_FACING,
                                    )?.let { response ->
                                        drawScenePlaneDirectionalResponse(
                                            image = foreground,
                                            receiverMask = mask,
                                            receiverBounds = UrbanParkSolarMaskBounds.blueWall,
                                            transform = planeTransform,
                                            tint = response.tint,
                                            intensity = response.intensity,
                                            cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                        )
                                    }
                                }
                                resolveUrbanParkLunarResponse(
                                    lighting,
                                    lightPhase,
                                    UrbanParkSolarReceiver.WALKWAY_TOP_FACING,
                                )?.let { response ->
                                    drawRegisteredDirectionalReceiverPass(
                                        receiver = walkwayReceiver,
                                        transform = planeTransform,
                                        tint = response.tint,
                                        intensity = response.intensity,
                                        cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                        shadowFootprints = directionalShadowFootprints,
                                        shadowProjection = lunarShadowProjection,
                                        shadowContrastOpacityCap = 0.24f,
                                        shadowContrastSourceStrength = response.shadowContrastStrength,
                                        shadowFeatherRadiusPx = 12f,
                                    )
                                }
                                blueWallSolarMask?.let { mask ->
                                    resolveUrbanParkLunarResponse(
                                        lighting,
                                        lightPhase,
                                        UrbanParkSolarReceiver.BLUE_WALL_SCENE_LEFT_FACING,
                                    )?.let { response ->
                                        drawScenePlaneDirectionalResponse(
                                            image = foreground,
                                            receiverMask = mask,
                                            receiverBounds = UrbanParkSolarMaskBounds.blueWall,
                                            transform = planeTransform,
                                            tint = response.tint,
                                            intensity = response.intensity,
                                            cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                        )
                                    }
                                }
                            }
                            CatalogWorld3FixtureRole.CONTACT_SHADOWS -> drawRegisteredContactPass(
                                receiver = walkwayReceiver,
                                transform = planeTransform,
                                shadows = UrbanParkShadowArtwork.contactShadows,
                                featherRadiusPx = 4f,
                            )
                            CatalogWorld3FixtureRole.EMITTER_AIR_GLOW,
                            CatalogWorld3FixtureRole.EMITTER_BULBS,
                            CatalogWorld3FixtureRole.EMITTER_POOLS -> {
                                val drawAirGlow = role == CatalogWorld3FixtureRole.EMITTER_AIR_GLOW
                                val drawBulb = role == CatalogWorld3FixtureRole.EMITTER_BULBS
                                val drawReceiverPool = role == CatalogWorld3FixtureRole.EMITTER_POOLS
                                emitterStates.forEach { state ->
                                    val images = emitterArtwork[state.instance.id] ?: return@forEach
                                    val instance = state.instance
                                    val type = instance.type
                                    drawScenePlaneLocalEmitter(
                                        image = foreground,
                                        receiverMask = images.first,
                                        glassMask = images.second,
                                        receiverBounds = type.receiverBounds,
                                        glassBounds = type.glassBounds,
                                        transform = planeTransform,
                                        anchorX = instance.anchorX + type.bulbOffset.first,
                                        anchorY = instance.anchorY + type.bulbOffset.second,
                                        tint = type.tint,
                                        bulbIntensity = state.bulb,
                                        glowIntensity = state.glow,
                                        poolIntensity = state.pool,
                                        filamentLength = type.filamentLength,
                                        filamentWidth = type.filamentWidth,
                                        filamentAngleDegrees = type.filamentAngleDegrees,
                                        bulbGlowRadiusX = type.bulbGlowRadiusX,
                                        bulbGlowRadiusY = type.bulbGlowRadiusY,
                                        airGlowRadiusX = type.airGlowRadiusX,
                                        airGlowRadiusY = type.airGlowRadiusY,
                                        poolCenterX = type.poolCenterX,
                                        poolCenterY = type.poolCenterY,
                                        poolRadiusX = type.poolRadiusX,
                                        poolRadiusY = type.poolRadiusY,
                                        poolRotationDegrees = type.poolRotationDegrees,
                                        poolFalloffHeightFraction = type.poolFalloffHeightFraction,
                                        poolPeakAlpha = type.poolPeakAlpha,
                                        drawAirGlow = drawAirGlow,
                                        drawBulb = drawBulb,
                                        drawReceiverPool = drawReceiverPool,
                                    )
                                }
                            }
                            CatalogWorld3FixtureRole.PRECIPITATION_FAR,
                            CatalogWorld3FixtureRole.PRECIPITATION_NEAR -> {
                                val near = role == CatalogWorld3FixtureRole.PRECIPITATION_NEAR
                                when (firstCity.precipitation) {
                                    CityPrecipitation.RAIN -> {
                                        val input = firstCity.rainRenderInput()
                                        check(input.selectedInstant == composition.selectedInstant)
                                        check(input.id == FirstCityElementId.PRECIPITATION_FIELD)
                                        check(input.pass.layer == FirstCityLayer.PRECIPITATION)
                                        drawUrbanParkRainField(
                                            input = input,
                                            instantMillis = composition.selectedInstant.toEpochMilli(),
                                            near = near,
                                            reducedMotion = !ValueAnimator.areAnimatorsEnabled(),
                                            cloudLayers = precipitationCloudLayers,
                                            cloudOffsets = firstCity.weatherDecision.reading.parkCloudTrackOffsets,
                                        )
                                    }
                                    CityPrecipitation.SNOW -> {
                                        val input = firstCity.snowRenderInput()
                                        check(input.selectedInstant == composition.selectedInstant)
                                        check(input.id == FirstCityElementId.PRECIPITATION_FIELD)
                                        check(input.pass.layer == FirstCityLayer.PRECIPITATION)
                                        drawUrbanParkSnowField(
                                            input = input,
                                            instantMillis = composition.selectedInstant.toEpochMilli(),
                                            near = near,
                                            reducedMotion = !ValueAnimator.areAnimatorsEnabled(),
                                            cloudLayers = precipitationCloudLayers,
                                            cloudOffsets = firstCity.weatherDecision.reading.parkCloudTrackOffsets,
                                        )
                                    }
                                    CityPrecipitation.NONE, CityPrecipitation.STORM -> Unit
                                }
                            }
                            CatalogWorld3FixtureRole.DATE_SIGN -> Unit
                            CatalogWorld3FixtureRole.LOCATION_INSCRIPTION -> {
                                drawScenePaintedDataSurface(planes, planeTransform, locationValueSurface)
                                drawScenePaintedDataSurface(planes, planeTransform, welcomeSurface)
                                populationValueSurface?.let {
                                    drawScenePaintedDataSurface(planes, planeTransform, it)
                                }
                                precipitationChanceSurface?.let {
                                    drawScenePaintedDataSurface(planes, planeTransform, it)
                                }
                            }
                            CatalogWorld3FixtureRole.MURAL_READER ->
                                drawScenePaintedPathSurface(planes, planeTransform, muralReader)
                        }
                    }
                },
            )
            drawScene(sceneDescription)
            drawScenePaintedPathSurface(planes, planeTransform, windHeading)
            drawScenePaintedPathSurface(planes, planeTransform, windBanner)
            drawUrbanParkStarAmbient(firstCity.selectedTimeLighting)
        }

        Text(
            text = "OX-WORLD.3 · shared plane proof",
            color = Color.White,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.align(Alignment.TopStart).padding(12.dp)
                .testTag("world3CompositionProofLabel"),
        )
        val viewport = viewportSize.value
        if (onChooseLocation != null && viewport.width > 0 && viewport.height > 0) {
            val planeTransform = registeredPlanes.stack.centerCropTransform(
                Size(viewport.width.toFloat(), viewport.height.toFloat()),
            )
            val bounds = UrbanParkLocationSurface.board.projectedBounds(planeTransform)
            val targetWidthPx = bounds.width
            val targetHeightPx = bounds.height
            val targetOffset = IntOffset(
                (bounds.center.x - targetWidthPx / 2f).roundToInt(),
                (bounds.center.y - targetHeightPx / 2f).roundToInt(),
            )
            val locationLabel = selectedLocationDisplayLabel?.takeIf(String::isNotBlank)
                ?: selectedLocationName?.takeIf(String::isNotBlank) ?: "selected location"
            Box(
                modifier = Modifier.offset { targetOffset }
                    .size(
                        width = with(density) { targetWidthPx.toDp() },
                        height = with(density) { targetHeightPx.toDp() },
                    )
                    .semantics(mergeDescendants = true) {
                        contentDescription = "Choose location for $locationLabel"
                    }
                    .clickable(
                        role = Role.Button,
                        indication = null,
                        interactionSource = null,
                    ) { onChooseLocation() },
            )
        }
    }
}

/** Urban Park keeps First City's resolved weather inputs over its own declared Park composition. */
@Composable
internal fun CatalogUrbanParkScene(
    composition: UrbanParkComposition,
    selectedLocationName: String?,
    selectedLocationDisplayLabel: String?,
    selectedLocationPopulation: Int?,
    precipitationChancePercent: Double?,
    locationTimeZone: ZoneId,
    windReading: UrbanParkWindBannerReading,
    onChooseLocation: (() -> Unit)? = null,
    alternateSkyPalette: SelectedTimeSkyPalette? = null,
    modifier: Modifier = Modifier,
) {
    val background = loadRequiredUrbanParkBitmap(R.drawable.urban_park_background)
    val middleground = loadRequiredUrbanParkBitmap(R.drawable.urban_park_middleground)
    val foreground = loadRequiredUrbanParkBitmap(R.drawable.urban_park_foreground_matte)
    val walkwayMask = loadRequiredUrbanParkBitmap(R.drawable.urban_park_walkway_solar_mask)
    if (background == null || middleground == null || foreground == null || walkwayMask == null) {
        CatalogAtmosphericScene(composition.firstCity, modifier = modifier)
        return
    }
    val sceneResources = UrbanParkSceneResources.register(
        background = background,
        middleground = middleground,
        foreground = foreground,
        walkwayMask = walkwayMask,
        walkwayBounds = UrbanParkSolarMaskBounds.walkway,
    )
    if (sceneResources == null) {
        CatalogAtmosphericScene(composition.firstCity, modifier = modifier)
        return
    }
    val registeredPlanes = sceneResources.planes
    val planes = registeredPlanes.stack
    val backgroundDeclaration = sceneResources.background
    val walkwayReceiver = sceneResources.walkwayReceiver
    val cloudArtwork = listOf(
        UrbanParkCloudArtwork(
            ImageBitmap.imageResource(R.drawable.urban_park_cloud_v0),
            ImageBitmap.imageResource(R.drawable.urban_park_cloud_response_v0),
        ),
        UrbanParkCloudArtwork(
            ImageBitmap.imageResource(R.drawable.urban_park_cloud_v1),
            ImageBitmap.imageResource(R.drawable.urban_park_cloud_response_v1),
        ),
        UrbanParkCloudArtwork(
            ImageBitmap.imageResource(R.drawable.urban_park_cloud_v2),
            ImageBitmap.imageResource(R.drawable.urban_park_cloud_response_v2),
        ),
        UrbanParkCloudArtwork(
            ImageBitmap.imageResource(R.drawable.urban_park_cloud_v3),
            ImageBitmap.imageResource(R.drawable.urban_park_cloud_response_v3),
        ),
    )
    val blueWallSolarMask = ImageBitmap.imageResource(R.drawable.urban_park_blue_wall_solar_mask)
    val directionalShadowFootprints = UrbanParkShadowArtwork.directionalFootprints.map { artwork ->
        ScenePlaneDirectionalShadowFootprint(
            image = ImageBitmap.imageResource(artwork.maskResource),
            casterBounds = artwork.casterBounds,
            anchorX = artwork.anchorX,
            anchorY = artwork.anchorY,
            width = artwork.width,
        )
    }
    val emitterStates = resolveUrbanParkEmitters(
        composition.firstCity.weatherDecision.environmentalLighting.selectedTimeMode,
        if (com.oxygen.weather.timeline.BuildConfig.DEBUG) composition.debugDisabledEmitterIds else emptySet(),
    )
    val emitterMasks = emitterStates.associate { state ->
        state.instance.id to ImageBitmap.imageResource(state.instance.receiverMaskRes)
    }
    val emitterGlassMasks = emitterStates.associate { state ->
        state.instance.id to ImageBitmap.imageResource(state.instance.type.glassMaskRes)
    }
    val firstCity = composition.firstCity
    val fogHaze = resolveUrbanParkFogHaze(firstCity.weatherDecision.reading)
    val moonlightStrength = urbanParkMoonlightStrength(firstCity)
    val precipitationCloudLayers = composition.cloudLayers.takeIf { firstCity.clouds.visible } ?: emptyList()
    val precipitationCloudFallback = firstCity.clouds.visible && composition.cloudLayers.isEmpty() &&
        (firstCity.precipitation == ScenePrecipitation.RAIN ||
            firstCity.precipitation == ScenePrecipitation.SNOW)
    val lunarImage = rememberLunarPhaseImage(
        firstCity.lunarVisualState.takeIf { firstCity.moonCue.visible },
        urbanParkMaster = true,
    )
    val lunarGlow = ImageBitmap.imageResource(R.drawable.moon_glow)
    val windDebrisSprites = listOf(
        WindDebrisSprite(
            id = "park-wind-leaf-single",
            image = ImageBitmap.imageResource(R.drawable.urban_park_wind_debris_leaf_single),
        ),
        WindDebrisSprite(
            id = "park-wind-leaf-cluster",
            image = ImageBitmap.imageResource(R.drawable.urban_park_wind_debris_leaf_cluster),
        ),
        WindDebrisSprite(
            id = "park-wind-dust-wisp",
            image = ImageBitmap.imageResource(R.drawable.urban_park_wind_debris_dust_wisp),
        ),
    )
    val focusedInstant = composition.selectedInstant
    val dateSign = remember(focusedInstant, locationTimeZone) {
        UrbanParkDateSign(focusedInstant, locationTimeZone)
    }
    val locationSign = remember(
        selectedLocationDisplayLabel, selectedLocationPopulation, precipitationChancePercent,
        focusedInstant, locationTimeZone,
    ) {
        UrbanParkLocationSign(
            selectedLocationDisplayLabel ?: selectedLocationName,
            focusedInstant,
            locationTimeZone,
            selectedLocationPopulation,
            precipitationChancePercent,
        )
    }
    val locationTextIsNight = composition.firstCity.weatherDecision.environmentalLighting.selectedTimeMode ==
        SelectedTimeLightingMode.NIGHT
    val locationTextStyle = remember(middleground, locationTextIsNight) {
        urbanParkPlacardTextStyle(middleground, locationTextIsNight, 24f, 14f, 1f)
    }
    val locationValueSurface = remember(foreground, locationSign.locationText, locationTextStyle) {
        ScenePaintedDataSurface(
            locationSign.locationText, IntSize(foreground.width, foreground.height),
            UrbanParkLocationSurface.locationValue, locationTextStyle,
        )
    }
    val muralReader = remember(composition.wallReader, foreground, locationSign, dateSign) {
        createUrbanParkWallReaderSurface(
            composition.wallReader,
            foreground,
            locationSign.currentTimeLabel,
            dateSign.monthDayLabel,
        )
    }
    val context = LocalContext.current
    val windBanner = remember(windReading, foreground, context) {
        createUrbanParkWindBannerSurface(windReading, foreground)
    }
    val windHeading = remember(foreground, context) {
        createUrbanParkWindHeadingSurface(
            foreground,
            context.resources.getFont(R.font.unifrakturcook_bold),
        )
    }
    val welcomeSurface = remember(foreground, locationTextStyle) {
        ScenePaintedDataSurface(
            value = UrbanParkLocationSurface.WELCOME_LABEL,
            sourcePlaneSize = IntSize(foreground.width, foreground.height),
            geometry = UrbanParkLocationSurface.welcome,
            style = locationTextStyle,
        )
    }
    val populationValueSurface = remember(foreground, locationSign.populationText, locationTextStyle) {
        locationSign.populationText?.let { value -> ScenePaintedDataSurface(
            value,
            IntSize(foreground.width, foreground.height),
            UrbanParkLocationSurface.populationValue,
            locationTextStyle,
        ) }
    }
    val precipitationChanceSurface = remember(
        foreground, locationSign.precipitationChanceText, locationTextStyle,
    ) {
        locationSign.precipitationChanceText?.let { value -> ScenePaintedDataSurface(
            value,
            IntSize(foreground.width, foreground.height),
            UrbanParkLocationSurface.precipitationValue,
            locationTextStyle,
        ) }
    }
    val viewportSize = remember { mutableStateOf(IntSize.Zero) }
    val density = LocalDensity.current
    Box(modifier.fillMaxSize()) {
        Canvas(
            modifier = Modifier.fillMaxSize()
                .onSizeChanged { viewportSize.value = it }
                .semantics {
                    contentDescription = "${dateSign.accessibleDescription} " +
                        "${locationSign.accessibleDescription} " +
                        composition.wallReader.accessibleDescription + " " +
                        windReading.contentDescription
                }
                .testTag("catalogWindBanner"),
        ) {
            val windDebrisReducedMotion = !ValueAnimator.areAnimatorsEnabled()
            check(composition.wallReader.selectedInstant == composition.selectedInstant)
            val planeTransform = planes.centerCropTransform(size)
            val sceneDescription = SceneDescription(
                entries = composition.layerOrder
                    .sortedBy(UrbanParkLayer::backToFrontPosition)
                    .map { layer ->
                        SceneEntry {
                            when (layer) {
                                UrbanParkLayer.SKY_UNDERLAY -> {
                                    val sky = firstCity.sky
                                    if (sky == null) {
                                        drawCityWorld(firstCity.treatment)
                                    } else {
                                        val cloudiness = firstCity.clouds.coverFraction
                                        val storm = firstCity.precipitation == CityPrecipitation.STORM
                                        drawSkyPalette(sky.condition, sky.daylight, cloudiness, storm)
                                        if (alternateSkyPalette != null && firstCity.selectedTimeLighting != null) {
                                            drawSelectedTimeLighting(alternateSkyPalette)
                                        }
                                        if (firstCity.precipitation == CityPrecipitation.RAIN) {
                                            drawRect(Brush.verticalGradient(
                                                0f to Color(0xFF4B6072), .55f to Color(0xFF5F7385),
                                                1f to Color.Transparent,
                                            ))
                                        }
                                    }
                                    if (precipitationCloudFallback) {
                                        drawUrbanParkCloudLayer(
                                            cloudArtwork,
                                            UrbanParkCloudLayer.LAYER_1,
                                            firstCity.selectedTimeLighting,
                                            firstCity.weatherDecision.environmentalLighting.ambientIntensity
                                                ?.value?.toFloat(),
                                            firstCity.weatherDecision.reading.parkCloudTrackOffsets.layer1,
                                        )
                                    }
                                }
                                UrbanParkLayer.BACKGROUND -> {
                                    drawRegisteredPlanePass(
                                        planes = registeredPlanes,
                                        plane = backgroundDeclaration.plane,
                                        transform = planeTransform,
                                        grade = firstCity.selectedTimeLighting?.let {
                                            urbanParkPlaneGrade(UrbanParkLayer.BACKGROUND, it)
                                        },
                                    )
                                    firstCity.selectedTimeLighting?.let { drawSelectedTimeLighting(it.skyPalette) }
                                }
                                UrbanParkLayer.FOG_HAZE -> fogHaze?.let { treatment ->
                                    // A single distant skyline band belongs to the background
                                    // plane. Clouds, nearer Park planes, lighting, and UI are
                                    // drawn in their existing later/independent passes.
                                    drawRect(
                                        color = Color(0xFFDDE6E3).copy(alpha = treatment.ridgeBlend),
                                        topLeft = Offset(0f, size.height * .45f),
                                        size = Size(size.width, size.height * .11f),
                                    )
                                }
                                UrbanParkLayer.STARS -> drawCityStars(
                                    firstCity.treatment,
                                    firstCity.selectedTimeLighting?.mode,
                                )
                                UrbanParkLayer.SUN -> drawCityTimeCue(
                                    firstCity.sunCue,
                                    firstCity.treatment,
                                )
                                UrbanParkLayer.MOON -> {
                                    drawUrbanParkLunarCue(
                                        cue = firstCity.moonCue,
                                        referenceScale = firstCity.sunCue.scale,
                                        lunarImage = lunarImage,
                                        glowImage = lunarGlow,
                                        lightPhase = firstCity.weatherDecision.reading.lightPhase,
                                        illumination = firstCity.lunarVisualState?.illuminatedFraction,
                                    )
                                    drawUrbanParkMoonlightAmbient(
                                        moonPosition = firstCity.moonCue.position
                                            .takeIf { firstCity.moonCue.visible },
                                        strength = moonlightStrength,
                                    )
                                }
                                UrbanParkLayer.CLOUD_LAYER_1 -> drawUrbanParkCloudLayer(
                                    cloudArtwork,
                                    UrbanParkCloudLayer.LAYER_1,
                                    firstCity.selectedTimeLighting,
                                    firstCity.weatherDecision.environmentalLighting.ambientIntensity?.value?.toFloat(),
                                    firstCity.weatherDecision.reading.parkCloudTrackOffsets.layer1,
                                )
                                UrbanParkLayer.CLOUD_LAYER_2 -> drawUrbanParkCloudLayer(
                                    cloudArtwork,
                                    UrbanParkCloudLayer.LAYER_2,
                                    firstCity.selectedTimeLighting,
                                    firstCity.weatherDecision.environmentalLighting.ambientIntensity?.value?.toFloat(),
                                    firstCity.weatherDecision.reading.parkCloudTrackOffsets.layer2,
                                )
                                UrbanParkLayer.CLOUD_LAYER_3 -> drawUrbanParkCloudLayer(
                                    cloudArtwork,
                                    UrbanParkCloudLayer.LAYER_3,
                                    firstCity.selectedTimeLighting,
                                    firstCity.weatherDecision.environmentalLighting.ambientIntensity?.value?.toFloat(),
                                    firstCity.weatherDecision.reading.parkCloudTrackOffsets.layer3,
                                )
                                UrbanParkLayer.WIND_DEBRIS_BEHIND_MIDDLEGROUND ->
                                    drawParkWindDebrisBand(
                                        windDebrisSprites,
                                        WindDebrisDepthBand.BEHIND_MIDDLEGROUND,
                                        firstCity.weatherDecision.reading,
                                        windDebrisReducedMotion,
                                    )
                                UrbanParkLayer.MIDDLEGROUND -> {
                                    drawRegisteredPlanePass(
                                        planes = registeredPlanes,
                                        plane = ScenePlane.MIDDLEGROUND,
                                        transform = planeTransform,
                                        grade = firstCity.selectedTimeLighting?.let {
                                            urbanParkPlaneGrade(UrbanParkLayer.MIDDLEGROUND, it)
                                        },
                                    )
                                }
                                UrbanParkLayer.WIND_DEBRIS_BETWEEN_PLANES ->
                                    drawParkWindDebrisBand(
                                        windDebrisSprites,
                                        WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND,
                                        firstCity.weatherDecision.reading,
                                        windDebrisReducedMotion,
                                    )
                                UrbanParkLayer.LOCATION_INSCRIPTION -> {
                                    drawScenePaintedDataSurface(planes, planeTransform, locationValueSurface)
                                    drawScenePaintedDataSurface(planes, planeTransform, welcomeSurface)
                                    populationValueSurface?.let {
                                        drawScenePaintedDataSurface(planes, planeTransform, it)
                                    }
                                    precipitationChanceSurface?.let {
                                        drawScenePaintedDataSurface(planes, planeTransform, it)
                                    }
                                }
                                UrbanParkLayer.FOREGROUND -> {
                                    drawRegisteredPlanePass(
                                        planes = registeredPlanes,
                                        plane = ScenePlane.FOREGROUND,
                                        transform = planeTransform,
                                        grade = firstCity.selectedTimeLighting?.let {
                                            urbanParkPlaneGrade(UrbanParkLayer.FOREGROUND, it)
                                        },
                                    )
                                    val lighting = firstCity.weatherDecision.environmentalLighting
                                    val solarAnchors = firstCity.weatherDecision.reading.solarPathAnchors
                                    val solarShadowProjection = resolveUrbanParkSolarShadowProjection(
                                        lighting,
                                        solarAnchors,
                                    )
                                    val lightPhase = firstCity.weatherDecision.reading.lightPhase
                                    val lunarShadowProjection = resolveUrbanParkLunarShadowProjection(
                                        lighting,
                                        lightPhase,
                                    )
                                    resolveUrbanParkSolarResponse(
                                        lighting,
                                        solarAnchors,
                                        UrbanParkSolarReceiver.WALKWAY_TOP_FACING,
                                    )?.let { response ->
                                        drawRegisteredDirectionalReceiverPass(
                                            receiver = walkwayReceiver,
                                            transform = planeTransform,
                                            tint = response.tint,
                                            intensity = response.intensity,
                                            cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                            shadowFootprints = directionalShadowFootprints,
                                            shadowProjection = solarShadowProjection,
                                            shadowContrastOpacityCap = 0.48f,
                                            shadowContrastSourceStrength = response.shadowContrastStrength,
                                            shadowFeatherRadiusPx = 12f,
                                        )
                                    }
                                    resolveUrbanParkSolarResponse(
                                        lighting,
                                        solarAnchors,
                                        UrbanParkSolarReceiver.BLUE_WALL_SCENE_LEFT_FACING,
                                    )?.let { response ->
                                        drawScenePlaneDirectionalResponse(
                                            image = foreground,
                                            receiverMask = blueWallSolarMask,
                                            receiverBounds = UrbanParkSolarMaskBounds.blueWall,
                                            transform = planeTransform,
                                            tint = response.tint,
                                            intensity = response.intensity,
                                            cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                        )
                                    }
                                    resolveUrbanParkLunarResponse(
                                        lighting,
                                        lightPhase,
                                        UrbanParkSolarReceiver.WALKWAY_TOP_FACING,
                                    )?.let { response ->
                                        drawRegisteredDirectionalReceiverPass(
                                            receiver = walkwayReceiver,
                                            transform = planeTransform,
                                            tint = response.tint,
                                            intensity = response.intensity,
                                            cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                            shadowFootprints = directionalShadowFootprints,
                                            shadowProjection = lunarShadowProjection,
                                            shadowContrastOpacityCap = 0.24f,
                                            shadowContrastSourceStrength = response.shadowContrastStrength,
                                            shadowFeatherRadiusPx = 12f,
                                        )
                                    }
                                    resolveUrbanParkLunarResponse(
                                        lighting,
                                        lightPhase,
                                        UrbanParkSolarReceiver.BLUE_WALL_SCENE_LEFT_FACING,
                                    )?.let { response ->
                                        drawScenePlaneDirectionalResponse(
                                            image = foreground,
                                            receiverMask = blueWallSolarMask,
                                            receiverBounds = UrbanParkSolarMaskBounds.blueWall,
                                            transform = planeTransform,
                                            tint = response.tint,
                                            intensity = response.intensity,
                                            cloudAttenuation = lighting.cloudAttenuation?.value?.toFloat(),
                                        )
                                    }
                                }
                                UrbanParkLayer.CONTACT_SHADOWS -> drawRegisteredContactPass(
                                    receiver = walkwayReceiver,
                                    transform = planeTransform,
                                    shadows = UrbanParkShadowArtwork.contactShadows,
                                    featherRadiusPx = 4f,
                                )
                                UrbanParkLayer.DATE_SIGN -> Unit
                                UrbanParkLayer.ARTIFICIAL_EMITTER_AIR_GLOW,
                                UrbanParkLayer.ARTIFICIAL_EMITTER_BULBS,
                                UrbanParkLayer.ARTIFICIAL_EMITTER_POOLS -> {
                                    val airGlowPass = layer == UrbanParkLayer.ARTIFICIAL_EMITTER_AIR_GLOW
                                    val bulbPass = layer == UrbanParkLayer.ARTIFICIAL_EMITTER_BULBS
                                    val poolPass = layer == UrbanParkLayer.ARTIFICIAL_EMITTER_POOLS
                                    emitterStates.forEach { state ->
                                        val instance = state.instance
                                        val fixtureType = instance.type
                                        val bounds = fixtureType.receiverBounds
                                        drawScenePlaneLocalEmitter(
                                            image = foreground,
                                            receiverMask = requireNotNull(emitterMasks[instance.id]),
                                            glassMask = requireNotNull(emitterGlassMasks[instance.id]),
                                            receiverBounds = bounds,
                                            glassBounds = fixtureType.glassBounds,
                                            transform = planeTransform,
                                            anchorX = instance.anchorX + fixtureType.bulbOffset.first,
                                            anchorY = instance.anchorY + fixtureType.bulbOffset.second,
                                            tint = fixtureType.tint,
                                            bulbIntensity = state.bulb,
                                            glowIntensity = state.glow,
                                            poolIntensity = state.pool,
                                            filamentLength = fixtureType.filamentLength,
                                            filamentWidth = fixtureType.filamentWidth,
                                            filamentAngleDegrees = fixtureType.filamentAngleDegrees,
                                            bulbGlowRadiusX = fixtureType.bulbGlowRadiusX,
                                            bulbGlowRadiusY = fixtureType.bulbGlowRadiusY,
                                            airGlowRadiusX = fixtureType.airGlowRadiusX,
                                            airGlowRadiusY = fixtureType.airGlowRadiusY,
                                            poolCenterX = fixtureType.poolCenterX,
                                            poolCenterY = fixtureType.poolCenterY,
                                            poolRadiusX = fixtureType.poolRadiusX,
                                            poolRadiusY = fixtureType.poolRadiusY,
                                            poolRotationDegrees = fixtureType.poolRotationDegrees,
                                            poolFalloffHeightFraction = fixtureType.poolFalloffHeightFraction,
                                            poolPeakAlpha = fixtureType.poolPeakAlpha,
                                            drawAirGlow = airGlowPass,
                                            drawBulb = bulbPass,
                                            drawReceiverPool = poolPass,
                                        )
                                    }
                                }
                                UrbanParkLayer.WIND_DEBRIS_IN_FRONT ->
                                    drawParkWindDebrisBand(
                                        windDebrisSprites,
                                        WindDebrisDepthBand.IN_FRONT_OF_FOREGROUND,
                                        firstCity.weatherDecision.reading,
                                        windDebrisReducedMotion,
                                    )
                                UrbanParkLayer.PRECIPITATION_FAR,
                                UrbanParkLayer.PRECIPITATION_NEAR -> {
                                    val near = layer == UrbanParkLayer.PRECIPITATION_NEAR
                                    when (firstCity.precipitation) {
                                        CityPrecipitation.RAIN -> {
                                            val input = firstCity.rainRenderInput()
                                            check(input.selectedInstant == composition.selectedInstant)
                                            check(input.id == FirstCityElementId.PRECIPITATION_FIELD)
                                            check(input.pass.layer == FirstCityLayer.PRECIPITATION)
                                            drawUrbanParkRainField(
                                                input = input,
                                                instantMillis = composition.selectedInstant.toEpochMilli(),
                                                near = near,
                                                reducedMotion = !ValueAnimator.areAnimatorsEnabled(),
                                                cloudLayers = precipitationCloudLayers,
                                                cloudOffsets = firstCity.weatherDecision.reading.parkCloudTrackOffsets,
                                            )
                                        }
                                        CityPrecipitation.SNOW -> {
                                            val input = firstCity.snowRenderInput()
                                            check(input.selectedInstant == composition.selectedInstant)
                                            check(input.id == FirstCityElementId.PRECIPITATION_FIELD)
                                            check(input.pass.layer == FirstCityLayer.PRECIPITATION)
                                            drawUrbanParkSnowField(
                                                input = input,
                                                instantMillis = composition.selectedInstant.toEpochMilli(),
                                                near = near,
                                                reducedMotion = !ValueAnimator.areAnimatorsEnabled(),
                                                cloudLayers = precipitationCloudLayers,
                                                cloudOffsets = firstCity.weatherDecision.reading.parkCloudTrackOffsets,
                                            )
                                        }
                                        CityPrecipitation.NONE, CityPrecipitation.STORM -> Unit
                                    }
                                }
                                UrbanParkLayer.MURAL_READER -> drawScenePaintedPathSurface(
                                    planes, planeTransform, muralReader,
                                )
                            }
                        }
                    }
            )
            drawScene(sceneDescription)
            drawScenePaintedPathSurface(planes, planeTransform, windHeading)
            drawScenePaintedPathSurface(planes, planeTransform, windBanner)
            drawUrbanParkStarAmbient(
                frame = firstCity.selectedTimeLighting,
            )
        }

        val viewport = viewportSize.value
        if (onChooseLocation != null && viewport.width > 0 && viewport.height > 0) {
            val planeTransform = planes.centerCropTransform(
                Size(viewport.width.toFloat(), viewport.height.toFloat()),
            )
            val bounds = UrbanParkLocationSurface.board.projectedBounds(planeTransform)
            val targetWidthPx = bounds.width
            val targetHeightPx = bounds.height
            val targetOffset = IntOffset(
                (bounds.center.x - targetWidthPx / 2f).roundToInt(),
                (bounds.center.y - targetHeightPx / 2f).roundToInt(),
            )
            val locationLabel = selectedLocationDisplayLabel?.takeIf(String::isNotBlank)
                ?: selectedLocationName?.takeIf(String::isNotBlank) ?: "selected location"
            Box(
                modifier = Modifier.offset { targetOffset }
                    .size(
                        width = with(density) { targetWidthPx.toDp() },
                        height = with(density) { targetHeightPx.toDp() },
                    )
                    .semantics(mergeDescendants = true) {
                        contentDescription = "Choose location for $locationLabel"
                    }
                    .clickable(
                        role = Role.Button,
                        indication = null,
                        interactionSource = null,
                    ) { onChooseLocation() },
            )
        }
    }
}

private fun DrawScope.drawParkWindDebrisBand(
    sprites: List<WindDebrisSprite>,
    band: WindDebrisDepthBand,
    reading: SceneReading,
    reducedMotion: Boolean,
) {
    val pair = reading.windFixturePair
    drawWindDebrisBandPass(
        sprites = sprites,
        band = band,
        windSpeedKph = pair?.speedKph,
        windFromDegrees = pair?.windFromDegrees,
        windActive = pair != null,
        displacement = reading.windFixtureDisplacement,
        reducedMotion = reducedMotion,
    )
}

private fun urbanParkPlacardTextStyle(
    middleground: ImageBitmap,
    isNight: Boolean,
    maxTextSize: Float,
    minTextSize: Float,
    pigmentAlpha: Float,
) = ScenePaintedDataSurfaceStyle(
    typeface = Typeface.create("sans-serif-condensed", Typeface.BOLD),
    maxTextSize = maxTextSize,
    minTextSize = minTextSize,
    maxLines = 1,
    lineSpacingMultiplier = 1f,
    pigmentStrokeWidth = 1f,
    pigmentTexture = middleground,
    pigmentTint = Color(
        if (isNight) UrbanParkLocationSurface.NIGHT_TEXT_COLOR
        else UrbanParkLocationSurface.DAY_TEXT_COLOR,
    ),
    pigmentAlpha = pigmentAlpha,
    shadowColor = Color.Transparent,
    shadowOffset = Offset.Zero,
    highlightColor = Color.Transparent,
    highlightOffset = Offset.Zero,
    highlightWidth = 0f,
    textScaleX = .90f,
    preferFewerLines = true,
)

private fun com.oxygen.weather.scenecore.ScenePlaneQuadrilateral.projectedBounds(
    transform: ScenePlaneTransform,
): Rect {
    val points = listOf(topLeft, topRight, bottomRight, bottomLeft).map { point ->
        Offset(
            x = transform.destinationOffset.x + point.x * transform.destinationSize.width,
            y = transform.destinationOffset.y + point.y * transform.destinationSize.height,
        )
    }
    return Rect(
        left = points.minOf { it.x },
        top = points.minOf { it.y },
        right = points.maxOf { it.x },
        bottom = points.maxOf { it.y },
    )
}

/** Draw one stable Park cloud identity on its independent selected-time track. */
private data class UrbanParkCloudArtwork(
    val master: ImageBitmap?,
    val ambientResponseMask: ImageBitmap?,
)

private val cloudAmbientMaskAlphaFilter = ColorFilter.colorMatrix(
    ColorMatrix(
        floatArrayOf(
            0f, 0f, 0f, 0f, 0f,
            0f, 0f, 0f, 0f, 0f,
            0f, 0f, 0f, 0f, 0f,
            1f, 0f, 0f, 0f, 0f,
        ),
    ),
)

private fun DrawScope.drawUrbanParkCloudLayer(
    cloudArtwork: List<UrbanParkCloudArtwork>,
    layer: UrbanParkCloudLayer,
    lightingFrame: SelectedTimeLightingFrame?,
    ambientIntensity: Float?,
    trackOffset: Double,
) {
    if (size.width <= 0f || size.height <= 0f) return

    val tintStrength = ambientIntensity?.takeIf(Float::isFinite)?.coerceIn(0f, 1f)
        ?.takeIf { lightingFrame != null }
    clipRect(
        left = 0f,
        top = 0f,
        right = size.width,
        bottom = size.height * URBAN_PARK_CLOUD_REGION_FRACTION,
    ) {
        drawUrbanParkCloudTrack(trackOffset.toFloat()) {
            UrbanParkCloudPlacements.forLayer(layer).forEach { cloud ->
                drawUrbanParkCloud(
                    cloudArtwork, cloud.x, cloud.y, cloud.width, cloud.height,
                    lightingFrame, tintStrength, cloud.variation,
                )
            }
        }
    }
}

/** Each cloud type moves as its own repeating track from the authoritative selected instant. */
private fun DrawScope.drawUrbanParkCloudTrack(
    offsetFraction: Float,
    drawTrack: DrawScope.() -> Unit,
) {
    val offset = size.width * offsetFraction
    listOf(offset - size.width, offset, offset + size.width).forEach { translateX ->
        withTransform({ translate(left = translateX) }, drawTrack)
    }
}

/** A registered neutral master supplies coverage; its grayscale companion weights ambient tint. */
private fun DrawScope.drawUrbanParkCloud(
    cloudArtwork: List<UrbanParkCloudArtwork>,
    xFraction: Float,
    yFraction: Float,
    widthFraction: Float,
    heightFraction: Float,
    lightingFrame: SelectedTimeLightingFrame?,
    tintStrength: Float?,
    variation: Int,
) {
    val artwork = cloudArtwork.getOrNull(variation) ?: return
    val master = artwork.master ?: return
    val ambientResponseMask = artwork.ambientResponseMask ?: return
    val left = size.width * (xFraction - widthFraction * 32f / 960f)
    val top = size.height * (yFraction - heightFraction * 32f / 256f)
    val width = size.width * widthFraction * 1024f / 960f
    val height = size.height * heightFraction * 320f / 256f
    val destination = Rect(left, top, left + width, top + height)
    val destinationOffset = IntOffset(left.roundToInt(), top.roundToInt())
    val destinationSize = IntSize(width.roundToInt(), height.roundToInt())

    drawContext.canvas.saveLayer(destination, androidx.compose.ui.graphics.Paint())
    drawImage(
        image = master,
        dstOffset = destinationOffset,
        dstSize = destinationSize,
        filterQuality = FilterQuality.Medium,
    )

    if (lightingFrame != null && tintStrength != null && tintStrength > 0f) {
        val skyTint = Color(lightingFrame.skyTint)
        val horizonTint = Color(lightingFrame.horizonTint)
        drawContext.canvas.saveLayer(
            destination,
            androidx.compose.ui.graphics.Paint().apply { blendMode = BlendMode.SrcAtop },
        )
        drawRect(
            brush = Brush.verticalGradient(
                0f to skyTint,
                .42f to skyTint.copy(alpha = skyTint.alpha * .76f),
                .73f to lerp(skyTint, horizonTint, .55f),
                1f to horizonTint,
                startY = top + height * 51f / 320f,
                endY = top + height * 290f / 320f,
            ),
            topLeft = Offset(left, top),
            size = Size(width, height),
        )
        drawImage(
            image = ambientResponseMask,
            dstOffset = destinationOffset,
            dstSize = destinationSize,
            alpha = tintStrength,
            colorFilter = cloudAmbientMaskAlphaFilter,
            blendMode = BlendMode.DstIn,
            filterQuality = FilterQuality.Medium,
        )
        drawContext.canvas.restore()
    }
    drawContext.canvas.restore()
}

/** Wind facts are projected and textured as print on the actual flag face. */
private fun createUrbanParkWindBannerSurface(
    reading: UrbanParkWindBannerReading,
    foreground: ImageBitmap,
): ScenePaintedPathSurface {
    val geometry = urbanParkWindBannerGeometry()
    val style = ScenePaintedDataSurfaceStyle(
        typeface = Typeface.create("sans-serif-condensed", Typeface.BOLD),
        maxTextSize = 58f,
        minTextSize = 26f,
        maxLines = 1,
        lineSpacingMultiplier = 1f,
        pigmentStrokeWidth = 1.1f,
        pigmentTexture = foreground,
        pigmentTint = Color(0xFFEBD6A8),
        pigmentAlpha = .84f,
        shadowColor = Color.Transparent,
        shadowOffset = Offset.Zero,
        highlightColor = Color.Transparent,
        highlightOffset = Offset.Zero,
        highlightWidth = 0f,
        textScaleX = .84f,
    )

    val localWidth = 135f
    val localHeight = 220f
    val directionSpeed = createScenePaintedGlyphPath(
        value = reading.directionSpeedLabel,
        width = localWidth,
        height = 76f,
        style = style,
    )?.apply {
        val bounds = RectF()
        computeBounds(bounds, true)
        offset((localWidth - bounds.width()) / 2f - bounds.left - 12f, 97f - bounds.top)
    }

    return ScenePaintedPathSurface(
        sourcePlaneSize = IntSize(foreground.width, foreground.height),
        localWidth = localWidth,
        localHeight = localHeight,
        geometry = geometry,
        style = style,
        layers = listOf(
            ScenePaintedPathLayer(
                path = directionSpeed ?: android.graphics.Path(),
                pigmentTint = Color(0xFFEBD6A8),
                strokeWidth = .7f,
            ),
        ),
    )
}

private fun createUrbanParkWindHeadingSurface(
    foreground: ImageBitmap,
    typeface: Typeface,
): ScenePaintedPathSurface {
    val geometry = urbanParkWindBannerGeometry()
    val style = ScenePaintedDataSurfaceStyle(
        typeface = typeface,
        maxTextSize = 58f,
        minTextSize = 32f,
        maxLines = 1,
        lineSpacingMultiplier = 1f,
        pigmentStrokeWidth = 1.1f,
        pigmentTexture = foreground,
        pigmentTint = Color(0xFFEBD6A8),
        pigmentAlpha = .84f,
        shadowColor = Color.Transparent,
        shadowOffset = Offset.Zero,
        highlightColor = Color.Transparent,
        highlightOffset = Offset.Zero,
        highlightWidth = 0f,
        textScaleX = .92f,
    )
    val path = createScenePaintedGlyphPath("Wind", 135f, 66f, style)
        ?.apply { offset(-12f, 28f) }
        ?: android.graphics.Path()
    return ScenePaintedPathSurface(
        sourcePlaneSize = IntSize(foreground.width, foreground.height),
        localWidth = 135f,
        localHeight = 220f,
        geometry = geometry,
        style = style,
        layers = listOf(
            ScenePaintedPathLayer(path, Color(0xFFEBD6A8), strokeWidth = .7f),
        ),
    )
}

private fun urbanParkWindBannerGeometry() = ScenePaintedSurfaceGeometry(
    plane = ScenePlane.FOREGROUND,
    face = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.7678f, .3055f),
        topRight = ScenePlanePoint(.9211f, .2942f),
        bottomRight = ScenePlanePoint(.9211f, .4363f),
        bottomLeft = ScenePlanePoint(.7666f, .4464f),
    ),
    textRegion = ScenePlaneQuadrilateral(
        topLeft = ScenePlanePoint(.7813f, .3157f),
        topRight = ScenePlanePoint(.9076f, .3072f),
        bottomRight = ScenePlanePoint(.9064f, .4245f),
        bottomLeft = ScenePlanePoint(.7813f, .4341f),
    ),
)

/** Minimal open-landscape renderer; weather decisions remain owned by presentation. */
@Composable
fun CatalogOpenLandscapeScene(
    composition: MinimalOpenLandscapeComposition,
    modifier: Modifier = Modifier,
) {
    val weather = composition.weatherDecision
    val reducedMotion = !ValueAnimator.areAnimatorsEnabled()
    val sceneDescription = SceneDescription(
        entries = buildList<SceneEntry> {
            add(SceneEntry {
                val sky = weather.sky
                if (sky == null) {
                    drawRect(
                        brush = Brush.verticalGradient(
                            0f to Color(0xFF52697B),
                            .58f to Color(0xFF647B89),
                            1f to Color(0xFF82918A),
                        ),
                    )
                } else {
                    val cloudiness = weather.clouds.coverFraction
                    val storm = weather.precipitation == CityPrecipitation.STORM
                    drawSkyPalette(sky.condition, sky.daylight, cloudiness, storm)
                    if (weather.precipitation == CityPrecipitation.RAIN) {
                        drawRect(Brush.verticalGradient(
                            0f to Color(0xFF4B6072), .55f to Color(0xFF5F7385),
                            1f to Color.Transparent,
                        ))
                    }
                }
            })
            add(SceneEntry {
                val cloudInput = composition.cloudRenderInput()
                if (cloudInput.decision.visible) {
                    check(cloudInput.selectedInstant == composition.selectedInstant)
                    check(cloudInput.id == OpenLandscapeElementId.CLOUD_COVER)
                    check(cloudInput.pass == OpenLandscapePass.CLOUDS)
                    drawCloudRenderer(cloudInput, reducedMotion)
                }
            })
            add(SceneEntry {
                drawOpenLandscapeTerrain()
            })
            add(SceneEntry {
                val treeInput = composition.treeGroupRenderInput()
                check(treeInput.selectedInstant == composition.selectedInstant)
                check(treeInput.id == OpenLandscapeElementId.LEFT_TREE_GROUP)
                check(treeInput.pass == OpenLandscapePass.FIRST_TREE_GROUP)
                drawOpenLandscapeTreeGroup(centerX = treeInput.geometry.centerX,
                    scale = treeInput.geometry.scale)
            })
            add(SceneEntry {
                drawOpenLandscapeTreeGroup(centerX = .78f, scale = .92f)
            })
            add(SceneEntry {
                when (weather.precipitation) {
                    CityPrecipitation.RAIN -> {
                        val input = composition.rainRenderInput()
                        check(input.selectedInstant == composition.selectedInstant)
                        check(input.id == OpenLandscapeElementId.PRECIPITATION_FIELD)
                        check(input.pass == OpenLandscapePass.PRECIPITATION)
                        drawRainRenderer(input)
                    }
                    CityPrecipitation.SNOW -> {
                        val input = composition.snowRenderInput()
                        check(input.selectedInstant == composition.selectedInstant)
                        check(input.id == OpenLandscapeElementId.PRECIPITATION_FIELD)
                        check(input.pass == OpenLandscapePass.PRECIPITATION)
                        drawSnowRenderer(input)
                    }
                    CityPrecipitation.NONE, CityPrecipitation.STORM -> Unit
                }
            })
        },
    )
    Canvas(modifier.fillMaxSize()) {
        drawScene(sceneDescription)
    }
}

/** Living Urban Park keeps its authored elements while consuming the shared selected-time weather. */
@Composable
fun CatalogLivingUrbanParkScene(
    composition: LivingUrbanParkComposition,
    temperatureBinding: SelectedTemperatureBinding,
    locationTimeZone: ZoneId,
    modifier: Modifier = Modifier,
) {
    val weather = composition.weatherDecision
    val reducedMotion = !ValueAnimator.areAnimatorsEnabled()
    val sceneDescription = SceneDescription(
        entries = buildList<SceneEntry> {
            add(SceneEntry {
                check(composition.selectedInstant == weather.selectedInstant)
                check(temperatureBinding.selectedInstant == composition.selectedInstant)
                check(composition.elements.map { it.pass } == listOf(
                    LivingUrbanParkDepthPass.BACKGROUND,
                    LivingUrbanParkDepthPass.MURAL_WALL,
                    LivingUrbanParkDepthPass.PARK_LANDMARKS,
                    LivingUrbanParkDepthPass.PARK_LANDMARKS,
                    LivingUrbanParkDepthPass.PARK_LANDMARKS,
                    LivingUrbanParkDepthPass.PATH,
                    LivingUrbanParkDepthPass.FOREGROUND,
                    LivingUrbanParkDepthPass.FOREGROUND,
                    LivingUrbanParkDepthPass.FOREGROUND,
                ))

                val sky = weather.sky
                if (sky == null) {
                    drawRect(
                        brush = Brush.verticalGradient(
                            0f to Color(0xFF52697B),
                            .58f to Color(0xFF647B89),
                            1f to Color(0xFF82918A),
                        ),
                    )
                } else {
                    val cloudiness = weather.clouds.coverFraction
                    val storm = weather.precipitation == CityPrecipitation.STORM
                    drawSkyPalette(sky.condition, sky.daylight, cloudiness, storm)
                    if (weather.precipitation == CityPrecipitation.RAIN) {
                        drawRect(Brush.verticalGradient(
                            0f to Color(0xFF4B6072), .55f to Color(0xFF5F7385),
                            1f to Color.Transparent,
                        ))
                    }
                }
            })
            add(SceneEntry {
                if (weather.clouds.visible) {
                    clipRect(bottom = size.height * CLOUD_REGION_FRACTION) {
                        drawOpenLandscapeClouds(weather.clouds, reducedMotion)
                    }
                }
            })
            composition.elements.forEach { element ->
                add(SceneEntry {
                    when (val geometry = element.geometry) {
                        is LivingUrbanParkGeometry.MuralWall -> {
                            check(element.id == LivingUrbanParkElementId.MURAL_WALL)
                            check(element.role == LivingUrbanParkElementRole.MURAL_WALL)
                            check(element.pass == LivingUrbanParkDepthPass.MURAL_WALL)
                            val surface = requireNotNull(element.dataSurface)
                            check(surface.id == geometry.surfaceId)
                            drawParkMuralWall(surface, temperatureBinding, locationTimeZone)
                        }
                        is LivingUrbanParkGeometry.Tree -> {
                            check(element.id in setOf(
                                LivingUrbanParkElementId.TREE_LEFT,
                                LivingUrbanParkElementId.TREE_RIGHT,
                            ))
                            check(element.role == LivingUrbanParkElementRole.VEGETATION)
                            check(element.pass == LivingUrbanParkDepthPass.PARK_LANDMARKS)
                            check(element.dataSurface == null)
                            drawParkTree(geometry.frame)
                        }
                        is LivingUrbanParkGeometry.StreetcarShelter -> {
                            check(element.id == LivingUrbanParkElementId.STREETCAR_SHELTER)
                            check(element.role == LivingUrbanParkElementRole.STREETCAR_SHELTER)
                            check(element.pass == LivingUrbanParkDepthPass.PARK_LANDMARKS)
                            check(element.dataSurface == null)
                            drawParkStreetcarShelter(geometry.frame)
                        }
                        is LivingUrbanParkGeometry.Bench -> {
                            check(element.id in setOf(
                                LivingUrbanParkElementId.BENCH_LEFT,
                                LivingUrbanParkElementId.BENCH_RIGHT,
                            ))
                            check(element.role == LivingUrbanParkElementRole.BENCH)
                            check(element.pass == LivingUrbanParkDepthPass.FOREGROUND)
                            check(element.dataSurface == null)
                            drawParkBench(geometry.frame)
                        }
                        is LivingUrbanParkGeometry.Backdrop -> {
                            check(element.id == LivingUrbanParkElementId.DISTANT_BACKDROP)
                            check(element.role == LivingUrbanParkElementRole.DISTANT_BACKDROP)
                            drawParkBackdrop(geometry.horizon, geometry.skyline, weather.sky, weather.clouds.coverFraction,
                                weather.precipitation == CityPrecipitation.STORM)
                        }
                        is LivingUrbanParkGeometry.CurvedPath -> {
                            check(element.id == LivingUrbanParkElementId.CURVED_PATH)
                            check(element.role == LivingUrbanParkElementRole.PATH)
                            check(element.pass == LivingUrbanParkDepthPass.PATH)
                            drawParkCurvedPath(geometry.leftStart, geometry.leftEdge, geometry.rightStart, geometry.rightEdge)
                        }
                        is LivingUrbanParkGeometry.Entrance -> {
                            check(element.id == LivingUrbanParkElementId.ENTRANCE)
                            check(element.role == LivingUrbanParkElementRole.ENTRANCE)
                            check(element.pass == LivingUrbanParkDepthPass.FOREGROUND)
                            drawParkEntrance(geometry.leftTop, geometry.rightTop, geometry.rightBottom, geometry.leftBottom)
                        }
                    }
                })
            }
            add(SceneEntry {
                drawRect(Brush.verticalGradient(
                    0f to Color.Transparent,
                    .5f to Color(0x09091828),
                    1f to Color(0xDD081626),
                ))
                when (weather.precipitation) {
                    CityPrecipitation.RAIN -> drawCityRainField(startsAtCloudBase = weather.clouds.visible)
                    CityPrecipitation.SNOW -> drawCitySnowField()
                    CityPrecipitation.NONE, CityPrecipitation.STORM -> Unit
                }
            })
        },
    )
    Canvas(modifier.fillMaxSize()) {
        drawScene(sceneDescription)
    }
}

private fun DrawScope.drawParkBackdrop(
    horizonFraction: Float,
    skyline: List<ParkPoint>,
    sky: com.oxygen.weather.timeline.presentation.scene.SceneSkyDecision?,
    cloudiness: Double?,
    storm: Boolean,
) {
    val horizon = size.height * horizonFraction
    drawRect(
        brush = Brush.verticalGradient(
            0f to Color(0xFF7F9A79),
            1f to Color(0xFF526D57),
            startY = horizon,
            endY = size.height,
        ),
        topLeft = Offset(0f, horizon),
        size = Size(size.width, size.height - horizon),
    )
    val daylight = sky?.daylight?.toFloat() ?: .45f
    val farColor = lerp(Color(0xFF435D68), Color(0xFF80999A), daylight)
    val nearColor = lerp(Color(0xFF334D59), Color(0xFF617F82), daylight)
    val horizonColor = sky?.let { sceneHorizonColor(it.condition, it.daylight, cloudiness, storm) }
        ?: Color(0xFF8B9D91)
    drawRect(
        color = horizonColor.copy(alpha = .30f),
        topLeft = Offset(0f, horizon - size.height * .014f),
        size = Size(size.width, size.height * .05f),
    )

    val farSkyline = Path().apply {
        val first = skyline.first()
        moveTo(size.width * first.x, size.height * first.y)
        skyline.drop(1).forEach { lineTo(size.width * it.x, size.height * it.y) }
        close()
    }
    drawPath(farSkyline, farColor.copy(alpha = .82f))
    val nearSkyline = Path().apply {
        moveTo(0f, size.height * .62f)
        lineTo(0f, size.height * .58f)
        lineTo(size.width * .13f, size.height * .58f)
        lineTo(size.width * .13f, size.height * .55f)
        lineTo(size.width * .25f, size.height * .55f)
        lineTo(size.width * .25f, size.height * .60f)
        lineTo(size.width * .41f, size.height * .60f)
        lineTo(size.width * .41f, size.height * .54f)
        lineTo(size.width * .58f, size.height * .54f)
        lineTo(size.width * .58f, size.height * .59f)
        lineTo(size.width * .76f, size.height * .59f)
        lineTo(size.width * .76f, size.height * .56f)
        lineTo(size.width, size.height * .56f)
        lineTo(size.width, size.height * .62f)
        close()
    }
    drawPath(nearSkyline, nearColor.copy(alpha = .64f))
}

private fun DrawScope.drawParkCurvedPath(
    leftStart: ParkPoint,
    leftEdge: List<com.oxygen.weather.timeline.presentation.scene.ParkCubicSegment>,
    rightStart: ParkPoint,
    rightEdge: List<com.oxygen.weather.timeline.presentation.scene.ParkCubicSegment>,
) {
    fun ParkPoint.offset() = Offset(size.width * x, size.height * y)
    val path = Path().apply {
        moveTo(leftStart.offset().x, leftStart.offset().y)
        leftEdge.forEach { segment ->
            val control1 = segment.control1.offset()
            val control2 = segment.control2.offset()
            val end = segment.end.offset()
            cubicTo(control1.x, control1.y, control2.x, control2.y, end.x, end.y)
        }
        val right = rightStart.offset()
        lineTo(right.x, right.y)
        rightEdge.forEach { segment ->
            val control1 = segment.control1.offset()
            val control2 = segment.control2.offset()
            val end = segment.end.offset()
            cubicTo(control1.x, control1.y, control2.x, control2.y, end.x, end.y)
        }
        close()
    }
    drawPath(path, Color(0xFF6F614D).copy(alpha = .38f), style = Stroke(width = size.width * .008f))
    drawPath(
        path,
        brush = Brush.verticalGradient(
            0f to Color(0xFFB6A184).copy(alpha = .84f),
            1f to Color(0xFF89785F).copy(alpha = .88f),
        ),
    )
    drawPath(path, Color(0xFF655844).copy(alpha = .58f), style = Stroke(width = size.width * .003f))
}

private fun DrawScope.drawParkMuralWall(
    surface: LivingUrbanParkDataSurfaceDeclaration,
    temperatureBinding: SelectedTemperatureBinding,
    locationTimeZone: ZoneId,
) {
    fun ParkPoint.offset() = Offset(size.width * x, size.height * y)
    fun ParkQuadrilateral.path() = Path().apply {
        moveTo(topLeft.offset().x, topLeft.offset().y)
        lineTo(topRight.offset().x, topRight.offset().y)
        lineTo(bottomRight.offset().x, bottomRight.offset().y)
        lineTo(bottomLeft.offset().x, bottomLeft.offset().y)
        close()
    }

    val wall = surface.plane.path()
    drawPath(wall, Color(0xFFA6A99D))
    drawPath(wall, Color(0xFF6E7971), style = Stroke(width = size.width * .004f))

    val reservedRegion = surface.reservedRegion.path()
    drawPath(reservedRegion, Color(0xFFF4F3EA))
    drawPath(reservedRegion, Color(0xFFA07F5D), style = Stroke(width = size.width * .003f))

    val region = surface.reservedRegion
    val centerX = size.width * listOf(
        region.topLeft.x, region.topRight.x, region.bottomRight.x, region.bottomLeft.x,
    ).average().toFloat()
    val regionTop = size.height * min(region.topLeft.y, region.topRight.y)
    val regionBottom = size.height * maxOf(region.bottomLeft.y, region.bottomRight.y)
    val regionHeight = regionBottom - regionTop
    val regionWidth = size.width * min(
        region.topRight.x - region.topLeft.x,
        region.bottomRight.x - region.bottomLeft.x,
    )
    val maxTextWidth = regionWidth * .88f
    val validTimeFormat = DateTimeFormatter.ofPattern("h:mm a", Locale.US)

    fun drawLine(text: String, heightFraction: Float, sizeFraction: Float, color: Int) {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.color = color
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            textSize = regionWidth * sizeFraction
            val measured = measureText(text)
            if (measured > maxTextWidth) textSize *= maxTextWidth / measured
        }
        drawIntoCanvas { canvas ->
            canvas.nativeCanvas.drawText(
                text,
                centerX,
                regionTop + regionHeight * heightFraction,
                paint,
            )
        }
    }

    when (temperatureBinding.availability) {
        SelectedTemperatureAvailability.SUPPORTED -> {
            val measurement = requireNotNull(temperatureBinding.measurement)
            val sourceValidTime = requireNotNull(temperatureBinding.sourceValidTime)
            drawLine("TEMP", .20f, .17f, android.graphics.Color.rgb(75, 88, 79))
            drawLine(
                "${measurement.displayValue.roundToInt()}${measurement.displayUnit}",
                .46f,
                .31f,
                android.graphics.Color.rgb(42, 61, 54),
            )
            drawLine("VALID", .68f, .17f, android.graphics.Color.rgb(75, 88, 79))
            drawLine(
                sourceValidTime.atZone(locationTimeZone).format(validTimeFormat),
                .88f,
                .20f,
                android.graphics.Color.rgb(42, 61, 54),
            )
        }
        SelectedTemperatureAvailability.UNAVAILABLE -> {
            drawLine("TEMP", .28f, .17f, android.graphics.Color.rgb(75, 88, 79))
            drawLine("UNAVAILABLE", .56f, .22f, android.graphics.Color.rgb(42, 61, 54))
            drawLine("NO VALUE", .83f, .17f, android.graphics.Color.rgb(75, 88, 79))
        }
    }
}

private fun DrawScope.drawParkTree(frame: ParkElementGeometry) {
    val bounds = frame.bounds
    val left = size.width * bounds.topLeft.x
    val top = size.height * bounds.topLeft.y
    val width = size.width * (bounds.bottomRight.x - bounds.topLeft.x)
    val height = size.height * (bounds.bottomRight.y - bounds.topLeft.y)
    val centerX = left + width * .5f

    drawRect(
        color = Color(0xFF795D43),
        topLeft = Offset(centerX - width * .055f, top + height * .52f),
        size = Size(width * .11f, height * .48f),
    )
    drawCircle(Color(0xFF567661), radius = width * .30f, center = Offset(centerX, top + height * .31f))
    drawCircle(Color(0xFF6F8D6E), radius = width * .22f, center = Offset(left + width * .29f, top + height * .40f))
    drawCircle(Color(0xFF789573), radius = width * .22f, center = Offset(left + width * .71f, top + height * .40f))
    drawCircle(Color(0xFF789573), radius = width * .19f, center = Offset(centerX, top + height * .20f))
}

private fun DrawScope.drawParkBench(frame: ParkElementGeometry) {
    val bounds = frame.bounds
    val left = size.width * bounds.topLeft.x
    val top = size.height * bounds.topLeft.y
    val width = size.width * (bounds.bottomRight.x - bounds.topLeft.x)
    val height = size.height * (bounds.bottomRight.y - bounds.topLeft.y)
    val seatLeft = left + width * .12f
    val seatWidth = width * .76f
    val slatHeight = height * .12f

    drawRect(Color(0xFF805D3E), Offset(seatLeft, top + height * .27f), Size(seatWidth, slatHeight))
    drawRect(Color(0xFF805D3E), Offset(seatLeft, top + height * .43f), Size(seatWidth, slatHeight))
    drawRect(Color(0xFF805D3E), Offset(seatLeft, top + height * .59f), Size(seatWidth, slatHeight))
    drawRect(Color(0xFF5F5140), Offset(left + width * .20f, top + height * .68f), Size(width * .07f, height * .27f))
    drawRect(Color(0xFF5F5140), Offset(left + width * .73f, top + height * .68f), Size(width * .07f, height * .27f))
    drawRect(Color(0xFF5F5140), Offset(left + width * .13f, top + height * .91f), Size(width * .74f, height * .07f))
}

private fun DrawScope.drawParkStreetcarShelter(frame: ParkElementGeometry) {
    val bounds = frame.bounds
    val left = size.width * bounds.topLeft.x
    val top = size.height * bounds.topLeft.y
    val width = size.width * (bounds.bottomRight.x - bounds.topLeft.x)
    val height = size.height * (bounds.bottomRight.y - bounds.topLeft.y)
    fun point(x: Float, y: Float) = Offset(left + width * (x / 110f), top + height * (y / 100f))
    val roof = Path().apply {
        moveTo(point(5f, 30f).x, point(5f, 30f).y)
        lineTo(point(54f, 4f).x, point(54f, 4f).y)
        lineTo(point(105f, 30f).x, point(105f, 30f).y)
        lineTo(point(98f, 37f).x, point(98f, 37f).y)
        lineTo(point(12f, 37f).x, point(12f, 37f).y)
        close()
    }
    drawPath(roof, Color(0xFF846C52))
    drawPath(roof, Color(0xFF5E584B), style = Stroke(width = width * (2f / 110f)))

    val eaves = Path().apply {
        moveTo(point(13f, 37f).x, point(13f, 37f).y)
        lineTo(point(97f, 37f).x, point(97f, 37f).y)
        lineTo(point(94f, 43f).x, point(94f, 43f).y)
        lineTo(point(16f, 43f).x, point(16f, 43f).y)
        close()
    }
    drawPath(eaves, Color(0xFFC5AE81))
    val postWidth = width * (5f / 110f)
    listOf(20f, 52f, 89f).forEach { x ->
        val start = point(x, 43f)
        val end = point(x, 88f)
        drawLine(Color(0xFF6D6759), start, end, strokeWidth = postWidth)
    }
    drawRect(
        color = Color(0x7BD8E0D5),
        topLeft = point(18f, 53f),
        size = Size(width * (73f / 110f), height * (31f / 100f)),
    )
    drawRect(
        color = Color(0xFF8C8D7C),
        topLeft = point(18f, 53f),
        size = Size(width * (73f / 110f), height * (31f / 100f)),
        style = Stroke(width = width * (2f / 110f)),
    )
    val platform = Path().apply {
        moveTo(point(14f, 89f).x, point(14f, 89f).y)
        lineTo(point(96f, 89f).x, point(96f, 89f).y)
        lineTo(point(101f, 96f).x, point(101f, 96f).y)
        lineTo(point(9f, 96f).x, point(9f, 96f).y)
        close()
    }
    drawPath(platform, Color(0xFFA8997F))
}

private fun DrawScope.drawParkEntrance(
    leftTop: ParkPoint,
    rightTop: ParkPoint,
    rightBottom: ParkPoint,
    leftBottom: ParkPoint,
) {
    fun ParkPoint.offset() = Offset(size.width * x, size.height * y)
    val corners = listOf(leftTop, rightTop, rightBottom, leftBottom).map { it.offset() }
    val threshold = Path().apply {
        moveTo(corners[0].x, corners[0].y)
        corners.drop(1).forEach { lineTo(it.x, it.y) }
        close()
    }
    drawPath(threshold, Color(0xFF897558))
    drawPath(
        threshold,
        Color(0xFFE7D8BA),
        style = Stroke(width = size.width * .004f),
    )
    val left = corners[0]
    val right = corners[1]
    drawLine(
        color = Color(0xFFF0E5CC),
        start = Offset(left.x + size.width * .012f, left.y + size.height * .018f),
        end = Offset(right.x - size.width * .012f, right.y + size.height * .018f),
        strokeWidth = size.width * .006f,
        cap = androidx.compose.ui.graphics.StrokeCap.Round,
    )
}

/** First-city catalog route. A missing weather state omits all condition marks, never implying clear. */
@Composable
fun CatalogAtmosphericScene(
    reading: SceneReading,
    zone: ZoneId,
    state: SceneVisualState?,
    omitOptionalCityLayers: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val architecture = ImageBitmap.imageResource(R.drawable.sg2_city_architecture)
    val canopy = ImageBitmap.imageResource(R.drawable.sg2_city_canopy)
    val treatment = FirstCityTheme.treatment(reading, zone)
    val reducedMotion = !ValueAnimator.areAnimatorsEnabled()
    Canvas(modifier.fillMaxSize()) {
        if (state != null) {
            drawSkyPalette(state)
            if (state.depiction == DepictionKind.ILLUSTRATIVE_RAIN) {
                drawRect(Brush.verticalGradient(
                    0f to Color(0xFF4B6072), .55f to Color(0xFF5F7385),
                    1f to Color.Transparent,
                ))
            }
            drawCityDiffuseLight(reading, zone, treatment, state)
            when (state.preview) {
                AtmospherePreview.ILLUSTRATIVE_TURBULENCE,
                AtmospherePreview.ILLUSTRATIVE_HAZE_AND_TURBULENCE ->
                    drawPreviewTurbulence(state.previewStrengths.turbulence.toFloat())
                else -> Unit
            }
            drawLandscape(state.previewStrengths.haze.toFloat(), sceneHorizonColor(state), state)
        } else {
            drawCityWorld(treatment)
        }
        drawAlignedLayer(architecture)
        if (state != null) {
            clipRect(
                left = 0f,
                top = 0f,
                right = size.width,
                bottom = size.height * CLOUD_REGION_FRACTION,
            ) {
                drawCityCloudFields(
                    cloudiness = state.cloudFraction?.toFloat()?.coerceIn(0f, 1f) ?: 0f,
                    daylight = state.daylight,
                    localHour = reading.selectedInstant.atZone(zone).let {
                        it.hour + it.minute / 60.0 + it.second / 3600.0
                    },
                    isRain = state.depiction == DepictionKind.ILLUSTRATIVE_RAIN,
                    isSnow = state.depiction == DepictionKind.ILLUSTRATIVE_SNOW,
                    isStorm = state.hasStormVisual(),
                    reducedMotion = reducedMotion,
                )
            }
        }
        // Repaint the pixel-aligned lower city after the clouds. The upper skyline stays
        // behind the banks while the near buildings stay in front without altering the PNG.
        drawCityForegroundLayer(architecture)
        drawAlignedLayer(canopy)
        drawCityTimeWash(treatment)
        drawCityReadoutQuietZone()
        if (!omitOptionalCityLayers &&
            (treatment == CityTreatment.DUSK || treatment == CityTreatment.NIGHT)) drawCityWindowLights()
        if (state?.depiction != DepictionKind.ILLUSTRATIVE_RAIN) drawCityTimeCue(reading, zone, treatment)
        if (state != null) {
            drawRect(
                brush = Brush.verticalGradient(
                    0f to Color.Transparent,
                    .5f to Color(0x09091828),
                    1f to Color(0xDD081626),
                ),
            )
            when (state.depiction) {
                DepictionKind.ILLUSTRATIVE_RAIN -> drawCityRainField()
                DepictionKind.ILLUSTRATIVE_SNOW, DepictionKind.SYNTHETIC_SNOW_PREVIEW ->
                    drawCitySnowField()
                else -> Unit
            }
        }
    }
}

private fun DrawScope.drawCityDiffuseLight(
    reading: SceneReading,
    zone: ZoneId,
    treatment: CityTreatment,
    state: SceneVisualState,
) {
    drawCityDiffuseLight(
        FirstCityTheme.cuePosition(reading, zone, treatment),
        treatment,
        state.cloudFraction,
    )
}

private fun DrawScope.drawCityDiffuseLight(
    position: Pair<Float, Float>?,
    treatment: CityTreatment,
    cloudFraction: Double?,
) {
    if (treatment == CityTreatment.NIGHT || treatment == CityTreatment.UNAVAILABLE) return
    val (xFraction, yFraction) = position ?: return
    val center = Offset(size.width * xFraction, size.height * yFraction)
    val supportedCloudiness = cloudFraction?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val dusk = treatment == CityTreatment.DUSK
    val spread = size.width * (.70f + .24f * supportedCloudiness)
    val lightX = (center.x / size.width).coerceIn(.001f, .999f)
    val warmLight = if (dusk) Color(0xFFF1A98A) else Color(0xFFFFDDAA)
    val diffuseAlpha = (if (dusk) .40f else .44f) * (1f - .38f * supportedCloudiness)
    val sideAlpha = diffuseAlpha * (if (supportedCloudiness > .05f) .66f else .42f)
    val left = (lightX - .46f).coerceAtLeast(0f)
    val right = (lightX + .46f).coerceAtMost(1f)
    drawRect(
        brush = Brush.horizontalGradient(
            colorStops = arrayOf(
                0f to Color.Transparent,
                left to warmLight.copy(alpha = sideAlpha),
                lightX to warmLight.copy(alpha = diffuseAlpha),
                right to warmLight.copy(alpha = sideAlpha),
                1f to Color.Transparent,
            ),
            startX = 0f,
            endX = size.width,
        ),
        size = Size(size.width, size.height * .48f),
    )
    val centerAlpha = diffuseAlpha * if (supportedCloudiness > .05f) .34f else .42f
    drawCircle(
        brush = Brush.radialGradient(
            colorStops = arrayOf(
                0f to warmLight.copy(alpha = centerAlpha),
                .46f to warmLight.copy(alpha = centerAlpha * .58f),
                1f to Color.Transparent,
            ),
            center = center,
            radius = spread,
        ),
        radius = spread,
        center = center,
    )
}

/** Minimal decorative marks belong to the far Background, behind both celestial cues. */
private fun DrawScope.drawCityStars(
    treatment: CityTreatment,
    lightingMode: SelectedTimeLightingMode? = null,
) {
    val visibility = when (lightingMode) {
        SelectedTimeLightingMode.NIGHT -> .78f
        SelectedTimeLightingMode.DAWN_BLUE_HOUR,
        SelectedTimeLightingMode.DUSK_BLUE_HOUR -> .30f
        SelectedTimeLightingMode.SUNRISE_MORNING,
        SelectedTimeLightingMode.SUNSET_EVENING -> .08f
        SelectedTimeLightingMode.DAYLIGHT -> 0f
        null -> when (treatment) {
        CityTreatment.NIGHT -> .78f
        CityTreatment.DUSK -> .48f
        CityTreatment.MORNING -> .30f
        CityTreatment.DAY -> .22f
        CityTreatment.UNAVAILABLE -> .28f
        }
    }
    URBAN_PARK_STAR_POSITIONS.forEachIndexed { index, (x, y) ->
        val alpha = visibility * (.48f + (index % 3) * .14f)
        val radius = size.width * (.0018f + (index % 3) * .00045f)
        drawCircle(
            color = Color(0xFFE5F0FC).copy(alpha = alpha),
            radius = radius,
            center = Offset(size.width * x, size.height * y),
        )
    }
}

/** Dispatches a declared cloud pass with its shared decision and world-authored style. */
private fun DrawScope.drawCloudRenderer(
    input: SceneCloudRenderInput<*, *>,
    reducedMotion: Boolean,
) {
    when (val style = input.style) {
        is FirstCityCloudRenderStyle -> {
            check(input.id == FirstCityElementId.CLOUD_COVER)
            val pass = input.pass as? FirstCityPassReference
                ?: error("First City cloud rendering requires a declared First City pass")
            check(pass.layer == FirstCityLayer.BACKGROUND_CLOUDS ||
                pass.layer == FirstCityLayer.MIDDLE_GROUND_CLOUDS)
            check(pass.depthGroup == style.depthGroup)
            drawCityDepthCloudLayer(input.decision, style.depthGroup, reducedMotion)
        }
        is OpenLandscapeCloudRenderStyle -> {
            check(input.id == OpenLandscapeElementId.CLOUD_COVER)
            check(input.pass == OpenLandscapePass.CLOUDS)
            drawOpenLandscapeClouds(input.decision, reducedMotion, style)
        }
    }
}

/** Draws rain from a declared field while keeping its origin tied to the shared cloud decision. */
private fun DrawScope.drawRainRenderer(input: SceneRainRenderInput<*, *>) {
    check(input.decision.precipitation == CityPrecipitation.RAIN)
    when (input.style) {
        FirstCityRainRenderStyle -> {
            check(input.id == FirstCityElementId.PRECIPITATION_FIELD)
            val pass = input.pass as? FirstCityPassReference
                ?: error("First City rain rendering requires its declared precipitation pass")
            check(pass.layer == FirstCityLayer.PRECIPITATION)
            drawCityRainField(startsAtCloudBase = input.decision.clouds.visible)
        }
        OpenLandscapeRainRenderStyle -> {
            check(input.id == OpenLandscapeElementId.PRECIPITATION_FIELD)
            check(input.pass == OpenLandscapePass.PRECIPITATION)
            drawCityRainField(startsAtCloudBase = input.decision.clouds.visible)
        }
    }
}

/** Draws snow from its own declaration while leaving meaning in the shared weather decision. */
private fun DrawScope.drawSnowRenderer(input: SceneSnowRenderInput<*, *>) {
    check(input.decision.precipitation == CityPrecipitation.SNOW)
    when (input.style) {
        FirstCitySnowRenderStyle -> {
            check(input.id == FirstCityElementId.PRECIPITATION_FIELD)
            val pass = input.pass as? FirstCityPassReference
                ?: error("First City snow rendering requires its declared precipitation pass")
            check(pass.layer == FirstCityLayer.PRECIPITATION)
            drawCitySnowField()
        }
        OpenLandscapeSnowRenderStyle -> {
            check(input.id == OpenLandscapeElementId.PRECIPITATION_FIELD)
            check(input.pass == OpenLandscapePass.PRECIPITATION)
            drawCitySnowField()
        }
    }
}

/**
 * Draws one of First City's two owner-directed cloud depths from the shared typed decision.
 * The rain and snow poses use overlapping small-to-medium clusters within the top third.
 */
private fun DrawScope.drawCityDepthCloudLayer(
    clouds: CityCloudDecision,
    depth: FirstCityDepthGroup,
    reducedMotion: Boolean,
) {
    if (size.width <= 0f) return
    val cloudiness = clouds.coverFraction?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val precipitationClouds = clouds.appearance == CityCloudAppearance.RAIN ||
        clouds.appearance == CityCloudAppearance.SNOW
    if (cloudiness <= .01f && !precipitationClouds) return

    val background = depth == FirstCityDepthGroup.BACKGROUND
    val yFraction = if (background) .012f else .076f
    val heightFraction = if (background) .15f else .16f
    val widthFraction = when (clouds.appearance) {
        CityCloudAppearance.STORM -> .40f
        CityCloudAppearance.RAIN, CityCloudAppearance.SNOW -> .34f
        CityCloudAppearance.GENERAL -> .32f
    }
    val xFractions = when (clouds.appearance) {
        CityCloudAppearance.STORM -> listOf(-.05f, .28f, .61f)
        CityCloudAppearance.RAIN, CityCloudAppearance.SNOW -> listOf(-.04f, .21f, .46f, .71f)
        CityCloudAppearance.GENERAL -> listOf(-.025f, .23f, .485f, .74f)
    }
    val day = clouds.daylight.toFloat().coerceIn(0f, 1f)
    val skyTint = if (clouds.appearance == CityCloudAppearance.STORM) {
        Color(0xFF4E6075)
    } else {
        lerp(Color(0xFF7189A5), Color(0xFFE0EAF1), day)
    }
    val tint = if (background) {
        lerp(skyTint, Color(0xFFD4E1EB), .18f)
    } else {
        lerp(skyTint, Color(0xFF344B60), .27f)
    }
    val alpha = when (clouds.appearance) {
        CityCloudAppearance.RAIN, CityCloudAppearance.SNOW -> if (background) .70f else .78f
        CityCloudAppearance.STORM -> if (background) .56f else .68f
        CityCloudAppearance.GENERAL -> (cloudiness * if (background) .42f else .50f)
            .coerceIn(0f, .58f)
    }
    val hour = if (reducedMotion) 12.0 else clouds.localHour.takeIf(Double::isFinite) ?: 12.0
    val drift = (.025 * sin(((hour - 6.0) / 12.0) * PI)).toFloat()

    clipRect(left = 0f, top = 0f, right = size.width, bottom = size.height * CLOUD_REGION_FRACTION) {
        xFractions.forEachIndexed { index, x ->
            val sizeVariation = if (index % 2 == 0) 1f else .92f
            drawCityCloudBank(
                x = size.width * (x + drift),
                y = size.height * yFraction,
                width = size.width * widthFraction * sizeVariation,
                height = size.height * heightFraction,
                color = tint.copy(alpha = alpha * (if (index == 0 || index == xFractions.lastIndex) .90f else 1f)),
                mirrored = index % 2 == 1,
            )
        }
    }
}

/** Selected-time storyboard, bounded to 06:00–18:00 with no loops or wall-clock drift. */
private fun DrawScope.drawCityCloudFields(
    cloudiness: Float,
    daylight: Double?,
    localHour: Double,
    isRain: Boolean,
    isSnow: Boolean,
    isStorm: Boolean,
    reducedMotion: Boolean,
) {
    if (cloudiness <= .01f || size.width <= 0f) return
    val day = daylight?.toFloat()?.coerceIn(0f, 1f) ?: .35f
    val baseColor = if (isStorm) Color(0xFF4E6075)
    else lerp(Color(0xFF7189A5), Color(0xFFE0EAF1), day)
    val hour = if (reducedMotion) 12.0 else localHour.takeIf(Double::isFinite) ?: 12.0
    val t = ((hour - 6.0) / 6.0).coerceIn(0.0, 2.0)
    fun interpolate(first: Float, middle: Float, last: Float): Float {
        val segment = t.coerceIn(0.0, 1.0)
        val secondSegment = (t - 1.0).coerceIn(0.0, 1.0)
        fun smooth(value: Double) = value * value * (3.0 - 2.0 * value)
        return if (t <= 1.0) first + (middle - first) * smooth(segment).toFloat()
        else middle + (last - middle) * smooth(secondSegment).toFloat()
    }
    val alpha = (cloudiness * if (isStorm) .70f else .43f).coerceIn(0f, if (isStorm) .60f else .48f)
    val y = size.height * .025f
    val height = size.height * .24f
    if (isStorm) {
        val bankWidth = size.width * .82f
        val leftX = size.width * interpolate(-.58f, -.12f, .12f)
        val rightX = size.width * interpolate(1.12f, .54f, .25f)
        drawCityCloudBank(leftX, y, bankWidth, height, baseColor.copy(alpha = alpha), mirrored = false)
        drawCityCloudBank(rightX, y - height * .18f, bankWidth, height, baseColor.copy(alpha = alpha * .82f), mirrored = true)
    } else {
        if (isRain || isSnow) {
            drawCityCloudBank(-size.width * .25f, y - height * .16f, size.width * .88f,
                height * 1.15f, baseColor.copy(alpha = .76f), mirrored = false)
            drawCityCloudBank(size.width * .40f, y - height * .12f, size.width * .9f,
                height * 1.12f, baseColor.copy(alpha = .74f), mirrored = true)
            return
        }
        val bankWidth = size.width * if (isRain) 1.02f else .78f
        val left = if (isRain) -.36f else .08f
        val middle = if (isRain) -.02f else .14f
        val right = if (isRain) .34f else .22f
        val x = size.width * interpolate(left, middle, right)
        drawCityCloudBank(x, y, bankWidth, height, baseColor.copy(alpha = alpha), mirrored = false)
    }
}

private fun DrawScope.drawCityCloudBank(
    x: Float,
    y: Float,
    width: Float,
    height: Float,
    color: Color,
    mirrored: Boolean,
) {
    fun px(fraction: Float) = x + width * if (mirrored) 1f - fraction else fraction
    val bank = Path().apply {
        moveTo(px(.02f), y + height * .76f)
        cubicTo(px(.08f), y + height * .58f, px(.16f), y + height * .59f, px(.25f), y + height * .68f)
        cubicTo(px(.34f), y + height * .34f, px(.47f), y + height * .36f, px(.55f), y + height * .61f)
        cubicTo(px(.66f), y + height * .42f, px(.78f), y + height * .48f, px(.85f), y + height * .69f)
        cubicTo(px(.92f), y + height * .61f, px(.98f), y + height * .68f, px(.98f), y + height * .78f)
        cubicTo(px(.76f), y + height * .91f, px(.28f), y + height * .90f, px(.02f), y + height * .76f)
        close()
    }
    drawPath(bank, color)
}

private fun DrawScope.drawOpenLandscapeClouds(
    clouds: CityCloudDecision,
    reducedMotion: Boolean,
    style: OpenLandscapeCloudRenderStyle = OpenLandscapeCloudRenderStyle.DEFAULT,
) {
    val cover = clouds.coverFraction?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val precipitationClouds = clouds.appearance == CityCloudAppearance.RAIN ||
        clouds.appearance == CityCloudAppearance.SNOW
    if ((cover <= .01f && !precipitationClouds) || size.width <= 0f) return
    val day = clouds.daylight.toFloat().coerceIn(0f, 1f)
    val base = if (clouds.appearance == CityCloudAppearance.STORM) Color(0xFF4E6075)
    else lerp(Color(0xFF7189A5), Color(0xFFE0EAF1), day)
    val alpha = when (clouds.appearance) {
        CityCloudAppearance.RAIN, CityCloudAppearance.SNOW -> .78f
        CityCloudAppearance.STORM -> .66f
        CityCloudAppearance.GENERAL -> (cover * .62f).coerceIn(.18f, .58f)
    }
    val drift = if (reducedMotion) 0f else
        (style.driftAmplitude * sin(((clouds.localHour - 6.0) / 12.0) * PI)).toFloat()
    clipRect(left = 0f, top = 0f, right = size.width, bottom = size.height * CLOUD_REGION_FRACTION) {
        style.bankPlacements.forEach { placement ->
            drawCityCloudBank(
                x = size.width * (placement.xFraction + drift),
                y = size.height * placement.yFraction,
                width = size.width * placement.widthFraction,
                height = size.height * placement.heightFraction,
                color = base.copy(alpha = alpha * placement.opacityMultiplier),
                mirrored = placement.mirrored,
            )
        }
    }
}

private fun DrawScope.drawOpenLandscapeTerrain() {
    val back = Path().apply {
        moveTo(0f, size.height * .72f)
        cubicTo(size.width * .18f, size.height * .64f, size.width * .29f, size.height * .69f,
            size.width * .43f, size.height * .72f)
        cubicTo(size.width * .61f, size.height * .76f, size.width * .76f, size.height * .64f,
            size.width, size.height * .69f)
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    drawPath(back, Color(0xFF607D70))
    val front = Path().apply {
        moveTo(0f, size.height * .80f)
        cubicTo(size.width * .17f, size.height * .73f, size.width * .36f, size.height * .86f,
            size.width * .55f, size.height * .81f)
        cubicTo(size.width * .74f, size.height * .77f, size.width * .86f, size.height * .83f,
            size.width, size.height * .78f)
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    drawPath(front, Color(0xFF405F55))
}

private fun DrawScope.drawOpenLandscapeTreeGroup(centerX: Float, scale: Float) {
    fun tree(x: Float, baseY: Float, treeScale: Float) {
        val trunkHeight = size.height * .075f * scale * treeScale
        val trunkWidth = size.width * .012f * scale * treeScale
        val trunkLeft = size.width * x - trunkWidth / 2f
        val trunkTop = size.height * baseY - trunkHeight
        drawRect(
            color = Color(0xFF594B3F),
            topLeft = Offset(trunkLeft, trunkTop),
            size = Size(trunkWidth, trunkHeight),
        )
        val radius = size.width * .027f * scale * treeScale
        val canopyCenterY = trunkTop - radius * .63f
        drawCircle(Color(0xFF356A58), radius * 1.04f, Offset(size.width * x, canopyCenterY))
        drawCircle(Color(0xFF3E7862), radius * .74f, Offset(size.width * x - radius * .62f, canopyCenterY + radius * .2f))
        drawCircle(Color(0xFF2F604F), radius * .72f, Offset(size.width * x + radius * .62f, canopyCenterY + radius * .18f))
    }
    tree(centerX, .80f, 1f)
    tree(centerX + .052f, .805f, .73f)
}

private fun DrawScope.drawCityRainField(startsAtCloudBase: Boolean = false) {
    // Composition rain starts at the existing visible rain-cloud bank's lower edge.
    // Without supported visible clouds, preserve the established field placement.
    val originFraction = if (startsAtCloudBase) CITY_RAIN_CLOUD_BASE_FRACTION
    else CITY_RAIN_DEFAULT_START_FRACTION
    val fieldSpread = CITY_RAIN_FIELD_BOTTOM_FRACTION - originFraction
    repeat(1800) { i ->
        val x = ((i * 83L + i * i * 29L + 19) % 991) / 991f * size.width
        val y = size.height * (originFraction +
            ((i * 127L + i * i * 43L + 53) % 997) / 997f * fieldSpread)
        val quiet = inPrecipitationQuietZone(x, y)
        val length = size.height * (.003f + (i % 7) * .00065f)
        drawLine(Color(0xFFE4F3FF).copy(alpha = (.23f + (i % 5) * .075f) *
            if (quiet) .28f else 1f),
            Offset(x, y), Offset(x - length * .13f, y + length),
            strokeWidth = (.35f + (i % 3) * .16f) * density)
    }
}

private data class UrbanParkCloudPlacement(
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val variation: Int,
)

/** Shared placement source for cloud drawing and the precipitation cloud-base projection. */
private object UrbanParkCloudPlacements {
    val layer1 = listOf(
        UrbanParkCloudPlacement(.02f, .139f, .23f, .080f, 0),
        UrbanParkCloudPlacement(.33f, .151f, .19f, .074f, 1),
        UrbanParkCloudPlacement(.70f, .132f, .25f, .084f, 2),
    )
    val layer2 = listOf(
        UrbanParkCloudPlacement(-.06f, .178f, .50f, .088f, 3),
        UrbanParkCloudPlacement(.56f, .186f, .49f, .084f, 1),
    )
    val layer3 = listOf(
        UrbanParkCloudPlacement(-.18f, .151f, .43f, .106f, 2),
        UrbanParkCloudPlacement(.07f, .143f, .43f, .110f, 0),
        UrbanParkCloudPlacement(.32f, .153f, .43f, .105f, 1),
        UrbanParkCloudPlacement(.57f, .141f, .44f, .110f, 3),
        UrbanParkCloudPlacement(.82f, .152f, .43f, .105f, 2),
        UrbanParkCloudPlacement(-.04f, .205f, .45f, .122f, 2),
        UrbanParkCloudPlacement(.28f, .215f, .45f, .118f, 1),
        UrbanParkCloudPlacement(.56f, .205f, .45f, .125f, 2),
    )

    fun forLayer(layer: UrbanParkCloudLayer): List<UrbanParkCloudPlacement> = when (layer) {
        UrbanParkCloudLayer.LAYER_1 -> layer1
        UrbanParkCloudLayer.LAYER_2 -> layer2
        UrbanParkCloudLayer.LAYER_3 -> layer3
    }
}

private fun DrawScope.drawUrbanParkRainField(
    input: SceneRainRenderInput<FirstCityElementId, FirstCityPassReference>,
    instantMillis: Long,
    near: Boolean,
    reducedMotion: Boolean,
    cloudLayers: List<UrbanParkCloudLayer>,
    cloudOffsets: ParkCloudTrackOffsets,
) {
    check(input.decision.precipitation == CityPrecipitation.RAIN)
    drawUrbanParkPrecipitation(
        instantMillis = instantMillis,
        near = near,
        reducedMotion = reducedMotion,
        rain = true,
        cloudLayers = cloudLayers,
        cloudOffsets = cloudOffsets,
    )
}

private fun DrawScope.drawUrbanParkSnowField(
    input: SceneSnowRenderInput<FirstCityElementId, FirstCityPassReference>,
    instantMillis: Long,
    near: Boolean,
    reducedMotion: Boolean,
    cloudLayers: List<UrbanParkCloudLayer>,
    cloudOffsets: ParkCloudTrackOffsets,
) {
    check(input.decision.precipitation == CityPrecipitation.SNOW)
    drawUrbanParkPrecipitation(
        instantMillis = instantMillis,
        near = near,
        reducedMotion = reducedMotion,
        rain = false,
        cloudLayers = cloudLayers,
        cloudOffsets = cloudOffsets,
    )
}

private fun DrawScope.drawUrbanParkPrecipitation(
    instantMillis: Long,
    near: Boolean,
    reducedMotion: Boolean,
    rain: Boolean,
    cloudLayers: List<UrbanParkCloudLayer>,
    cloudOffsets: ParkCloudTrackOffsets,
) {
    val fieldSpec = urbanParkPrecipitationFieldSpec(
        if (rain) CityPrecipitation.RAIN else CityPrecipitation.SNOW,
        near,
    )
    val count = fieldSpec.markCount
    val depthScale = fieldSpec.scale
    val depthOpacity = fieldSpec.opacity
    repeat(count) { index ->
        val seedPhase = urbanParkPrecipitationPhase(index, 0L, fieldSpec.speed, reducedMotion = true)
        val phase = urbanParkPrecipitationPhase(index, instantMillis, fieldSpec.speed, reducedMotion)
        val xSeed = urbanParkSeedUnit(index, 83, 29, 19)
        val hasVisibleClouds = cloudLayers.isNotEmpty()
        val x = if (hasVisibleClouds) urbanParkCloudSourceX(xSeed, cloudLayers, cloudOffsets)
            else size.width * xSeed
        val sourceY = if (hasVisibleClouds) urbanParkCloudSourceY(xSeed, cloudLayers)
            else size.height * (
                fieldSpec.cloudlessSourceTop +
                    (fieldSpec.cloudlessSourceBottom - fieldSpec.cloudlessSourceTop) *
                    urbanParkSeedUnit(index, 127, 43, 53)
            )
        val y = sourceY + (size.height - sourceY) * phase.toFloat()
        val quietMultiplier = if (inPrecipitationQuietZone(x, y)) .28f else 1f
        if (rain) {
            val length = (4.5f + urbanParkSeedUnit(index, 41, 17, 31) * 4.5f) * density * depthScale
            val width = (.46f + urbanParkSeedUnit(index, 29, 11, 7) * .50f) * density * depthScale
            val alpha = (.52f + urbanParkSeedUnit(index, 37, 23, 13) * .25f) * depthOpacity * quietMultiplier
            val x2 = x - length * .07f
            val y2 = (y + length).coerceAtMost(size.height)
            val start = Offset(x, y)
            val midpoint = Offset((x + x2) * .5f, (y + y2) * .5f)
            val tip = Offset(x2, y2)
            drawLine(Color(0xFFDCEEFF).copy(alpha = alpha), start, midpoint, width, StrokeCap.Round)
            drawLine(Color(0xFFDCEEFF).copy(alpha = alpha), midpoint, tip, width * .42f, StrokeCap.Round)
            drawLine(Color(0xFFEAF5FF).copy(alpha = alpha * .35f), start, tip, width * .18f, StrokeCap.Round)
        } else {
            val drift = if (reducedMotion) 0f else
                kotlin.math.sin((phase + seedPhase) * (2.0 * Math.PI)).toFloat() * 8f * density
            val radius = (.72f + urbanParkSeedUnit(index, 31, 19, 5) * .82f) * density * depthScale
            val alpha = (.54f + urbanParkSeedUnit(index, 23, 7, 17) * .28f) * depthOpacity * quietMultiplier
            val center = Offset((x + drift).coerceIn(0f, size.width), y)
            if (index % 19 == 0) {
                repeat(3) { arm ->
                    val angle = arm * Math.PI / 3.0
                    val dx = kotlin.math.cos(angle).toFloat() * radius * 2.2f
                    val dy = kotlin.math.sin(angle).toFloat() * radius * 2.2f
                    drawLine(Color(0xFFDCEEFF).copy(alpha = alpha),
                        center - Offset(dx, dy), center + Offset(dx, dy), .48f * density * depthScale)
                }
            } else {
                drawCircle(Color(0xFFEAF5FF).copy(alpha = alpha), radius, center)
            }
        }
    }
}

private fun DrawScope.urbanParkCloudSourceX(
    sourceSeed: Float,
    cloudLayers: List<UrbanParkCloudLayer>,
    cloudOffsets: ParkCloudTrackOffsets,
): Float {
    var placementCount = 0
    cloudLayers.forEach { placementCount += UrbanParkCloudPlacements.forLayer(it).size }
    if (placementCount == 0) return size.width * sourceSeed
    var selectedOrdinal = (sourceSeed * placementCount).toInt().coerceAtMost(placementCount - 1)
    cloudLayers.forEach { layer ->
        val placements = UrbanParkCloudPlacements.forLayer(layer)
        if (selectedOrdinal < placements.size) {
            val cloud = placements[selectedOrdinal]
            val offset = when (layer) {
                UrbanParkCloudLayer.LAYER_1 -> cloudOffsets.layer1
                UrbanParkCloudLayer.LAYER_2 -> cloudOffsets.layer2
                UrbanParkCloudLayer.LAYER_3 -> cloudOffsets.layer3
            }.toFloat() * size.width
            val left = size.width * (cloud.x - cloud.width * 32f / 960f) + offset
            val width = size.width * cloud.width * 1024f / 960f
            var x = left + width * (.08f + sourceSeed * .84f)
            while (x < 0f) x += size.width
            while (x > size.width) x -= size.width
            return x
        }
        selectedOrdinal -= placements.size
    }
    return size.width * sourceSeed
}

private fun DrawScope.urbanParkCloudSourceY(
    sourceSeed: Float,
    cloudLayers: List<UrbanParkCloudLayer>,
): Float {
    var placementCount = 0
    cloudLayers.forEach { placementCount += UrbanParkCloudPlacements.forLayer(it).size }
    if (placementCount == 0) return 0f
    var selectedOrdinal = (sourceSeed * placementCount).toInt().coerceAtMost(placementCount - 1)
    cloudLayers.forEach { layer ->
        val placements = UrbanParkCloudPlacements.forLayer(layer)
        if (selectedOrdinal < placements.size) {
            val cloud = placements[selectedOrdinal]
            val top = size.height * (cloud.y - cloud.height * 32f / 256f)
            val height = size.height * cloud.height * 320f / 256f
            return top + height * URBAN_PARK_CLOUD_VISIBLE_BOTTOM_FRACTION
        }
        selectedOrdinal -= placements.size
    }
    return 0f
}

private fun urbanParkSeedUnit(index: Int, linear: Int, quadratic: Int, offset: Int): Float {
    val value = (index.toLong() * linear + index.toLong() * index * quadratic + offset) % 997L
    return value.toFloat() / 997f
}

private const val URBAN_PARK_CLOUD_VISIBLE_BOTTOM_FRACTION = 290f / 320f

private fun DrawScope.drawCityTimeWash(treatment: CityTreatment) {
    val color = when (treatment) {
        CityTreatment.MORNING -> Color(0x33E9A767)
        CityTreatment.DAY -> Color(0x075795C6)
        CityTreatment.DUSK -> Color(0x42B45E72)
        CityTreatment.NIGHT -> Color(0x8506152C)
        CityTreatment.UNAVAILABLE -> Color(0x181A2936)
    }
    drawRect(color)
}

private fun DrawScope.drawCityReadoutQuietZone() {
    val center = Offset(size.width * .5f, size.height * .53f)
    val radius = size.width * .82f
    drawCircle(
        brush = Brush.radialGradient(
            colorStops = arrayOf(
                0f to Color(0x24102031),
                .48f to Color(0x18102031),
                1f to Color.Transparent,
            ),
            center = center,
            radius = radius,
        ),
        radius = radius,
        center = center,
    )
}

private fun DrawScope.drawCityWorld(treatment: CityTreatment) {
    val colors = when (treatment) {
        CityTreatment.MORNING -> listOf(Color(0xFF6497C0), Color(0xFFB9CBD4), Color(0xFFE8C49C))
        CityTreatment.DAY -> listOf(Color(0xFF347EB1), Color(0xFF8DC2DC), Color(0xFFD5D9D0))
        CityTreatment.DUSK -> listOf(Color(0xFF25385F), Color(0xFF685B7B), Color(0xFFD08275))
        CityTreatment.NIGHT -> listOf(Color(0xFF08152E), Color(0xFF1D3150), Color(0xFF39465D))
        CityTreatment.UNAVAILABLE -> listOf(Color(0xFF455B6D), Color(0xFF738391), Color(0xFFA4ADB0))
    }
    drawRect(brush = Brush.verticalGradient(
        0f to colors[0], .42f to colors[1], .72f to colors[2], 1f to colors[2],
    ))
    // A restrained phase wash preserves the same city geometry at every selected instant.
    val tint = when (treatment) {
        CityTreatment.MORNING -> Color(0x22FFC77F)
        CityTreatment.DAY -> Color(0x102B7CC0)
        CityTreatment.DUSK -> Color(0x285C3769)
        CityTreatment.NIGHT -> Color(0x5A07152F)
        CityTreatment.UNAVAILABLE -> Color(0x160A1621)
    }
    drawRect(tint)
}

private fun DrawScope.drawAlignedLayer(bitmap: ImageBitmap) {
    if (size.width <= 0f || size.height <= 0f) return
    val sourceAspect = bitmap.width.toFloat() / bitmap.height
    val viewportAspect = size.width / size.height
    val topCrop = if (viewportAspect < .70f) (bitmap.height * .18f).toInt() else 0
    val availableHeight = bitmap.height - topCrop
    val sourceWidth = if (sourceAspect > viewportAspect) {
        (availableHeight * viewportAspect).toInt().coerceIn(1, bitmap.width)
    } else bitmap.width
    val sourceHeight = if (sourceAspect > viewportAspect) {
        availableHeight
    } else {
        (bitmap.width / viewportAspect).toInt().coerceIn(1, availableHeight)
    }
    val sourceX = (bitmap.width - sourceWidth) / 2
    val sourceY = topCrop + (availableHeight - sourceHeight) / 2
    drawImage(
        image = bitmap,
        srcOffset = androidx.compose.ui.unit.IntOffset(sourceX, sourceY),
        srcSize = androidx.compose.ui.unit.IntSize(sourceWidth, sourceHeight),
        dstOffset = androidx.compose.ui.unit.IntOffset.Zero,
        dstSize = androidx.compose.ui.unit.IntSize(size.width.toInt(), size.height.toInt()),
        filterQuality = FilterQuality.Medium,
    )
}

/** Exact repeat draw from the original bitmap, clipped to the near-city band. */
private fun DrawScope.drawCityForegroundLayer(bitmap: ImageBitmap) {
    clipRect(top = size.height * .54f) {
        drawAlignedLayer(bitmap)
    }
}

private fun DrawScope.drawCityWindowLights() {
    // Deliberate normalized positions stay within the foreground building facades in the master.
    val windows = listOf(
        .055f to .783f, .105f to .812f, .164f to .801f, .235f to .773f,
        .296f to .825f, .373f to .792f, .445f to .817f, .518f to .785f,
        .584f to .832f, .662f to .801f, .731f to .827f, .807f to .785f,
        .874f to .816f, .938f to .782f,
    )
    val width = size.width * .009f
    val height = size.height * .008f
    windows.forEach { (x, y) ->
        drawRect(
            color = Color(0xFFFFC76E).copy(alpha = .84f),
            topLeft = Offset(size.width * x, size.height * y),
            size = Size(width, height),
        )
    }
}

private fun DrawScope.drawCityTimeCue(
    reading: SceneReading,
    zone: ZoneId,
    treatment: CityTreatment,
) {
    val (x, y) = FirstCityTheme.cuePosition(reading, zone, treatment) ?: return
    val center = Offset(size.width * x, size.height * y)
    val radius = size.width * .052f * FirstCityTheme.cueScale(reading, zone, treatment)
    if (treatment == CityTreatment.NIGHT) {
        drawCircle(
            brush = Brush.radialGradient(
                colorStops = arrayOf(
                    0f to Color(0x44E7E7DE),
                    .52f to Color(0x20E7E7DE),
                    1f to Color.Transparent,
                ),
                center = center,
                radius = radius * 3.0f,
            ),
            radius = radius * 3.0f,
            center = center,
        )
        drawCircle(Color(0xFFF2EAD5), radius * .70f, center)
        drawCircle(Color(0xFF24334D), radius * .86f,
            center + Offset(radius * .42f, -radius * .30f))
    } else {
        val sun = if (treatment == CityTreatment.DUSK) Color(0xFFFFC9A1) else Color(0xFFFFE8BB)
        drawCircle(
            brush = Brush.radialGradient(
                colorStops = arrayOf(
                    0f to sun.copy(alpha = .24f),
                    .52f to sun.copy(alpha = .10f),
                    1f to Color.Transparent,
                ),
                center = center,
                radius = radius * 3.0f,
            ),
            radius = radius * 3.0f,
            center = center,
        )
        drawCircle(sun.copy(alpha = .98f), radius * .57f, center)
    }
}

private fun DrawScope.drawSelectedTimeLighting(palette: SelectedTimeSkyPalette) {
    val sky = Color(palette.skyTint)
    val horizon = Color(palette.horizonTint)
    drawRect(
        brush = Brush.verticalGradient(
            0f to sky,
            .42f to sky.copy(alpha = sky.alpha * .76f),
            .73f to lerp(sky, horizon, .55f),
            1f to horizon,
        ),
    )
}

/** Resolves only the migrated depth grade; the warm city glow remains a separate operation. */
private fun urbanParkPlaneGrade(
    layer: UrbanParkLayer,
    frame: SelectedTimeLightingFrame,
): Brush? {
    val depth = when (layer) {
        UrbanParkLayer.BACKGROUND -> .18f
        UrbanParkLayer.MIDDLEGROUND -> .34f
        UrbanParkLayer.FOREGROUND -> .48f
        else -> 0f
    }
    if (depth <= 0f) return null

    val sky = Color(frame.skyTint)
    val horizon = Color(frame.horizonTint)
    val night = frame.mode == SelectedTimeLightingMode.NIGHT
    val ambientDarkness = frame.ambientDarkness()
    val darknessByDepth = when (layer) {
        UrbanParkLayer.BACKGROUND -> .12f
        UrbanParkLayer.MIDDLEGROUND -> .18f
        UrbanParkLayer.FOREGROUND -> .25f
        else -> 0f
    }
    val nearDarkness = ambientDarkness * darknessByDepth
    val topAlpha = sky.alpha * depth * if (night) .34f else .22f
    val horizonAlpha = horizon.alpha * depth * if (night) .42f else .28f
    return Brush.verticalGradient(
        0f to sky.copy(alpha = topAlpha),
        .49f to sky.copy(alpha = topAlpha * .35f),
        .55f to horizon.copy(alpha = horizonAlpha),
        .62f to Color(0xFF19263A).copy(alpha = nearDarkness * .38f),
        .78f to Color(0xFF101B2C).copy(alpha = nearDarkness * .72f),
        1f to Color(0xFF091323).copy(alpha = nearDarkness),
    )
}

/** Existing star positions add only a trace of broad, soft sky fill at night. */
private fun DrawScope.drawUrbanParkStarAmbient(
    frame: SelectedTimeLightingFrame?,
) {
    if (frame?.mode != SelectedTimeLightingMode.NIGHT) return
    val radius = size.height * .52f
    val starlight = Color(0xFFCAD9F0)
    URBAN_PARK_STAR_POSITIONS.forEachIndexed { index, (x, y) ->
        val center = Offset(size.width * x, size.height * y)
        val alpha = .006f + (index % 3) * .0015f
        drawCircle(
            brush = Brush.radialGradient(
                colorStops = arrayOf(
                    0f to starlight.copy(alpha = alpha),
                    .45f to starlight.copy(alpha = alpha * .34f),
                    1f to Color.Transparent,
                ),
                center = center,
                radius = radius,
            ),
            radius = radius,
            center = center,
        )
    }
}

/** Adds a local Park sky fill with the Moon; later cloud layers occlude both together. */
private fun DrawScope.drawUrbanParkMoonlightAmbient(
    moonPosition: Pair<Float, Float>?,
    strength: Float,
) {
    if (strength <= 0f || moonPosition == null) return
    val (x, y) = moonPosition
    val center = Offset(size.width * x, size.height * y)
    val alpha = .90f * strength.coerceIn(0f, 1f)
    if (alpha <= 0f) return
    val radius = minOf(size.width * .42f, size.height * .30f)
    val moonlight = Color(0xFFDCE8FA)
    drawCircle(
        brush = Brush.radialGradient(
            colorStops = arrayOf(
                0f to moonlight.copy(alpha = alpha),
                .34f to moonlight.copy(alpha = alpha * .52f),
                1f to Color.Transparent,
            ),
            center = center,
            radius = radius,
        ),
        radius = radius,
        center = center,
    )
}

/** Interpolates plane darkening from the same continuous selected-time tint frame as the sky. */
/** Local Park Moonlight follows lunar illumination and geometric elevation at the selected time. */
private fun urbanParkMoonlightStrength(composition: FirstCityComposition): Float {
    if (composition.selectedTimeLighting?.mode != SelectedTimeLightingMode.NIGHT) return 0f
    if (composition.weatherDecision.reading.lightPhase != LightPhase.NIGHT) return 0f
    if (!composition.moonCue.visible) return 0f
    val lunarState = composition.lunarVisualState ?: return 0f
    val elevation = lunarState.position.geometricElevationDegrees
    if (!elevation.isFinite() || elevation <= 0.0) return 0f
    val illumination = lunarState.illuminatedFraction
    if (!illumination.isFinite()) return 0f
    val elevationStrength = kotlin.math.sin(Math.toRadians(elevation)).toFloat().coerceIn(0f, 1f)
    return illumination.toFloat().coerceIn(0f, 1f) * elevationStrength
}

private fun DrawScope.drawCityTimeCue(
    cue: com.oxygen.weather.timeline.presentation.scene.CityCueDecision,
    treatment: CityTreatment,
) {
    val (x, y) = cue.position ?: return
    val center = Offset(size.width * x, size.height * y)
    val radius = size.width * .052f * cue.scale
    if (cue.kind == com.oxygen.weather.timeline.presentation.scene.CityCueKind.MOON) {
        drawCircle(
            brush = Brush.radialGradient(
                colorStops = arrayOf(
                    0f to Color(0x44E7E7DE),
                    .52f to Color(0x20E7E7DE),
                    1f to Color.Transparent,
                ),
                center = center,
                radius = radius * 3.0f,
            ),
            radius = radius * 3.0f,
            center = center,
        )
        drawCircle(Color(0xFFF2EAD5), radius * .70f, center)
        drawCircle(Color(0xFF24334D), radius * .86f,
            center + Offset(radius * .42f, -radius * .30f))
    } else {
        val sun = if (treatment == CityTreatment.DUSK) Color(0xFFFFC9A1) else Color(0xFFFFE8BB)
        drawCircle(
            brush = Brush.radialGradient(
                colorStops = arrayOf(
                    0f to sun.copy(alpha = .24f),
                    .52f to sun.copy(alpha = .10f),
                    1f to Color.Transparent,
                ),
                center = center,
                radius = radius * 3.0f,
            ),
            radius = radius * 3.0f,
            center = center,
        )
        drawCircle(sun.copy(alpha = .98f), radius * .57f, center)
    }
}

private const val EXISTING_MOON_BODY_RADIUS = .86f
private const val MASTER_MOON_BODY_RADIUS = 236f / 256f

/** Urban Park uses the unchanged Sun disk as its fixed rendered Moon-size reference. */
private fun DrawScope.drawUrbanParkLunarCue(
    cue: com.oxygen.weather.timeline.presentation.scene.CityCueDecision,
    referenceScale: Float,
    lunarImage: ImageBitmap?,
    glowImage: ImageBitmap?,
    lightPhase: LightPhase,
    illumination: Double?,
) {
    val (x, y) = cue.position ?: return
    val center = Offset(size.width * x, size.height * y)
    val sunCueRadius = size.width * .052f * referenceScale
    val sunBodyRadius = sunCueRadius * .57f

    val imageHalfSize = sunBodyRadius / MASTER_MOON_BODY_RADIUS
    val imageSize = (imageHalfSize * 2f).roundToInt().coerceAtLeast(1)
    val glowSize = (imageSize * 2f).roundToInt()
    val glowAlpha = illumination?.toFloat()?.coerceIn(0f, 1f)
    if (
        lightPhase != LightPhase.DAY &&
        glowAlpha != null && glowAlpha > URBAN_PARK_NEW_MOON_GLOW_CUTOFF
    ) {
        glowImage?.let {
            drawImage(
                image = it,
                dstOffset = IntOffset(
                    (center.x - glowSize / 2f).roundToInt(),
                    (center.y - glowSize / 2f).roundToInt(),
                ),
                dstSize = IntSize(glowSize, glowSize),
                alpha = glowAlpha,
                filterQuality = FilterQuality.Medium,
            )
        }
    }

    lunarImage ?: return
    drawImage(
        image = lunarImage,
        dstOffset = IntOffset(
            (center.x - imageSize / 2f).roundToInt(),
            (center.y - imageSize / 2f).roundToInt(),
        ),
        dstSize = IntSize(imageSize, imageSize),
        alpha = if (lightPhase == LightPhase.DAY) {
            UrbanParkLunarOpacity.daylightAlpha(illumination)
        } else 1f,
        filterQuality = FilterQuality.Medium,
    )
}

private fun DrawScope.drawCityLunarCue(
    cue: com.oxygen.weather.timeline.presentation.scene.CityCueDecision,
    lunarImage: ImageBitmap?,
) {
    val (x, y) = cue.position ?: return
    val center = Offset(size.width * x, size.height * y)
    val radius = size.width * .052f * cue.scale
    drawCircle(
        brush = Brush.radialGradient(
            colorStops = arrayOf(
                0f to Color(0x44E7E7DE),
                .52f to Color(0x20E7E7DE),
                1f to Color.Transparent,
            ),
            center = center,
            radius = radius * 3.0f,
        ),
        radius = radius * 3.0f,
        center = center,
    )
    if (lunarImage == null) return
    // The transparent master is scaled so its 472 px body matches the existing .86 cue radius.
    val imageHalfSize = radius * EXISTING_MOON_BODY_RADIUS / MASTER_MOON_BODY_RADIUS
    val imageSize = (imageHalfSize * 2f).roundToInt().coerceAtLeast(1)
    drawImage(
        image = lunarImage,
        dstOffset = IntOffset(
            (center.x - imageSize / 2f).roundToInt(),
            (center.y - imageSize / 2f).roundToInt(),
        ),
        dstSize = IntSize(imageSize, imageSize),
        filterQuality = FilterQuality.Medium,
    )
}

/** Compatibility entry point for callers that still provide the original forecast frame. */
@Composable
fun AtmosphericScene(frame: SkyFrame, localHour: Double, modifier: Modifier = Modifier) {
    val input = remember(frame, localHour) {
        AtmosphereInput(sky = frame, precisionMode = false, localHour = localHour)
    }
    val state = remember(input) { SceneVisualStateMapper.map(input) }
    AtmosphericScene(state = state, localHour = localHour, selectedHour = 0.0, modifier = modifier)
}

@Composable
private fun AtmosphericScene(
    state: SceneVisualState,
    localHour: Double,
    selectedHour: Double,
    modifier: Modifier,
) {
    Canvas(modifier.fillMaxSize()) {
        drawSkyPalette(state)
        drawDiffuseLight(state)
        // Keep the existing daytime sun cue, but omit a night marker: this scene has no
        // celestial position, phase, or visibility model.
        drawIllustrativeSun(state, localHour)
        drawCloudFields(
            state.cloudFraction?.toFloat()?.coerceIn(0f, 1f) ?: 0f,
            state.daylight,
            selectedHour,
            isRain = state.precipitation == PrecipitationKind.RAIN,
            isSnow = state.precipitation == PrecipitationKind.SYNTHETIC_SNOW,
            isStorm = state.hasStormVisual(),
        )
        drawLandscape(state.previewStrengths.haze.toFloat(), sceneHorizonColor(state), state)
        when (state.preview) {
            AtmospherePreview.ILLUSTRATIVE_TURBULENCE,
            AtmospherePreview.ILLUSTRATIVE_HAZE_AND_TURBULENCE ->
                drawPreviewTurbulence(state.previewStrengths.turbulence.toFloat())
            else -> Unit
        }
        drawRect(
            brush = Brush.verticalGradient(
                0f to Color.Transparent,
                .5f to Color(0x09091828),
                1f to Color(0xDD081626),
            )
        )
        // Keep precipitation above the atmospheric wash, while leaving text and the tape clear.
        when (state.depiction) {
            DepictionKind.ILLUSTRATIVE_RAIN -> drawRain(
                state.precipitationChancePercent,
                state.precipitationAmount as? PrecipitationAmount.RainLiquidMm,
            )
            DepictionKind.ILLUSTRATIVE_SNOW, DepictionKind.SYNTHETIC_SNOW_PREVIEW ->
                drawSnow(state.precipitationChancePercent)
            else -> Unit
        }
    }
}

/** Abstract, symmetric air contours in the side sky; no arrow, bearing, or measured direction. */
private fun DrawScope.drawPreviewTurbulence(strength: Float) {
    if (strength <= 0f) return
    val w = size.width
    val h = size.height
    listOf(.335f, .355f, .375f).forEachIndexed { index, yFraction ->
        val amplitude = (.008f + index * .0015f) * strength
        val path = Path().apply {
            moveTo(w * .055f, h * yFraction)
            cubicTo(
                w * .12f, h * (yFraction - amplitude),
                w * .205f, h * (yFraction + amplitude),
                w * .29f, h * yFraction,
            )
            moveTo(w * .71f, h * yFraction)
            cubicTo(
                w * .795f, h * (yFraction + amplitude),
                w * .88f, h * (yFraction - amplitude),
                w * .945f, h * yFraction,
            )
        }
        val alpha = (.17f - index * .035f) * strength
        drawPath(
            path,
            Color(0xFFDDECF2).copy(alpha = alpha),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = (1.1f - index * .12f) * density),
        )
    }
}

private fun DrawScope.drawSkyPalette(state: SceneVisualState) {
    drawSkyPalette(state.condition, state.daylight, state.cloudFraction, state.hasStormVisual())
}

private fun DrawScope.drawSkyPalette(
    condition: SkyCondition,
    daylightValue: Double?,
    cloudFraction: Double?,
    storm: Boolean,
) {
    val daylight = daylightValue?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val cloudiness = cloudFraction?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val twilight = (1f - kotlin.math.abs(daylight - .259f) / .259f).coerceIn(0f, 1f)

    val nightTop = Color(0xFF142440)
    val nightMid = Color(0xFF34435D)
    val nightHorizon = Color(0xFF6F6572)
    val dayTop = Color(0xFF3479A8)
    val dayMid = Color(0xFF79B5D4)
    val dayHorizon = Color(0xFFE7B98D)
    val duskTop = Color(0xFF31466C)
    val duskMid = Color(0xFF786D88)
    val duskHorizon = Color(0xFFC58D91)

    fun skyColor(night: Color, twilightColor: Color, day: Color): Color =
        lerp(lerp(night, twilightColor, twilight), day, daylight)

    val cloudWash = when (condition) {
        SkyCondition.CLOUDY, SkyCondition.RAIN, SkyCondition.STORM -> .10f
        else -> .035f
    } * cloudiness
    val wash = Color(0xFF8293A8).copy(alpha = cloudWash)
    val stormTop = Color(0xFF3B526B)
    val stormMid = Color(0xFF697B8D)
    val stormHorizon = Color(0xFF8A8990)
    val topBase = skyColor(nightTop, duskTop, dayTop)
    val midBase = skyColor(nightMid, duskMid, dayMid)
    val top = lerp(
        lerp(topBase, stormTop, if (storm) .28f else 0f),
        wash,
        cloudiness * .30f,
    )
    val mid = lerp(
        lerp(midBase, stormMid, if (storm) .30f else 0f),
        wash,
        cloudiness * .34f,
    )
    val sceneHorizon = sceneHorizonColor(condition, daylightValue, cloudFraction, storm)
    val horizon = if (storm) lerp(sceneHorizon, stormHorizon, .24f) else sceneHorizon
    drawRect(brush = Brush.verticalGradient(0f to top, .58f to mid, 1f to horizon))
}

private fun sceneHorizonColor(state: SceneVisualState): Color =
    sceneHorizonColor(state.condition, state.daylight, state.cloudFraction, state.hasStormVisual())

private fun sceneHorizonColor(
    condition: SkyCondition,
    daylightValue: Double?,
    cloudFraction: Double?,
    storm: Boolean,
): Color {
    val daylight = daylightValue?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val cloudiness = cloudFraction?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val twilight = (1f - kotlin.math.abs(daylight - .259f) / .259f).coerceIn(0f, 1f)
    val night = Color(0xFF6F6572)
    val dusk = Color(0xFFC58D91)
    val day = Color(0xFFE7B98D)
    val cloudWash = when (condition) {
        SkyCondition.CLOUDY, SkyCondition.RAIN, SkyCondition.STORM -> .10f
        else -> .035f
    } * cloudiness
    val wash = Color(0xFF8293A8).copy(alpha = cloudWash)
    val base = lerp(lerp(night, dusk, twilight), day, daylight).let {
        lerp(it, wash, cloudiness * .38f)
    }
    return if (storm) lerp(base, Color(0xFF8A8990), .24f) else base
}

/** Storm styling follows the typed condition even when precipitation has its own depiction. */
private fun SceneVisualState.hasStormVisual(): Boolean =
    condition == SkyCondition.STORM || depiction == DepictionKind.STORM

private fun DrawScope.drawDiffuseLight(state: SceneVisualState) {
    val daylight = state.daylight?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val cloudiness = state.cloudFraction?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    if (daylight <= .01f) return
    val w = size.width
    val h = size.height
    val strength = daylight * (1f - .65f * cloudiness)
    val center = Offset(w * .5f, h * .34f)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0x88FFD9A0).copy(alpha = .42f * strength), Color.Transparent),
            center = center, radius = w * .48f,
        ),
        radius = w * .48f, center = center,
    )
}

private fun DrawScope.drawIllustrativeSun(state: SceneVisualState, localHour: Double) {
    val daylight = state.daylight?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val cloudiness = state.cloudFraction?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val w = size.width
    val h = size.height
    val hour = localHour.takeIf(Double::isFinite)?.rem(24.0)?.let { if (it < 0) it + 24 else it } ?: 12.0
    val arc = ((hour - 6.0) / 12.0).coerceIn(0.0, 1.0)
    val x = (w * (.12 + .76 * arc)).toFloat()
    // Keep the small marker in the open upper sky, above the forecast text block.
    val y = h * (.19f - .045f * sin(arc * PI).toFloat())
    val sunAlpha = daylight * (1f - .55f * cloudiness)
    if (sunAlpha > .025f) drawCircle(
        color = Color(0xFFFFE6B9).copy(alpha = .76f * sunAlpha),
        radius = w * .022f,
        center = Offset(x, y),
    )
}

private data class CloudShape(
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val fullness: Float,
)

private val farClouds = listOf(
    CloudShape(.02f, .150f, .24f, .038f, .42f),
    CloudShape(.76f, .160f, .23f, .040f, .48f),
    CloudShape(1.12f, .148f, .25f, .039f, .46f),
)

private val midClouds = listOf(
    CloudShape(.10f, .175f, .25f, .048f, .56f),
    CloudShape(.79f, .180f, .26f, .051f, .62f),
    CloudShape(1.22f, .168f, .24f, .047f, .60f),
)

/** Stable decorative groups. Their phase is a pure function of selected fixture time. */
private fun DrawScope.drawCloudFields(
    cloudiness: Float,
    daylight: Double?,
    selectedHour: Double,
    isRain: Boolean,
    isSnow: Boolean,
    isStorm: Boolean,
) {
    val visibleCloudiness = if ((isRain || isSnow) && cloudiness <= .01f) .32f else cloudiness
    if (visibleCloudiness <= 0f) return
    val daylight01 = daylight?.toFloat()?.coerceIn(0f, 1f) ?: 0f
    val farColor = if (isStorm) Color(0xFF8B98A8) else lerp(Color(0xFF91A7C1), Color(0xFFE2EDF4), daylight01)
    val midColor = if (isStorm) Color(0xFF596A7E) else lerp(Color(0xFF7189A5), Color(0xFFD3E1EB), daylight01)
    clipRect(
        left = 0f,
        top = 0f,
        right = size.width,
        bottom = size.height * CLOUD_REGION_FRACTION,
    ) {
        drawCloudGroup(
            shapes = farClouds,
            cloudiness = visibleCloudiness,
            selectedHour = selectedHour,
            rateDpPerHour = 2.0f,
            color = farColor,
            alpha = if (isStorm) .48f else .34f,
            detail = .58f,
        )
        drawCloudGroup(
            shapes = midClouds,
            cloudiness = visibleCloudiness,
            selectedHour = selectedHour,
            rateDpPerHour = 3.5f,
            color = midColor,
            alpha = if (isStorm) .62f else .50f,
            detail = .90f,
        )
    }
}

private fun DrawScope.drawCloudGroup(
    shapes: List<CloudShape>,
    cloudiness: Float,
    selectedHour: Double,
    rateDpPerHour: Float,
    color: Color,
    alpha: Float,
    detail: Float,
) {
    if (size.width <= 0f) return
    val hours = selectedHour.takeIf(Double::isFinite) ?: 0.0
    shapes.forEach { shape ->
        val cloudWidth = size.width * shape.width
        val cloudHeight = size.height * shape.height
        val edgeInset = size.width * .025f
        val minX = edgeInset
        val maxX = (size.width - cloudWidth - edgeInset).coerceAtLeast(minX)
        val travel = maxX - minX
        val baseFraction = shape.x.rem(1f).coerceIn(0f, 1f)
        val basePhase = kotlin.math.asin(baseFraction * 2f - 1f)
        val phase = if (travel > 0f) {
            basePhase + (hours * rateDpPerHour * density / (travel * .5f))
        } else basePhase.toDouble()
        // A bounded sinusoidal phase keeps clouds wholly inside the viewport
        // with smooth, deterministic movement as selected forecast time changes.
        val positionFraction = (.5 + .5 * sin(phase)).toFloat()
        val x = minX + travel * positionFraction
        val y = shape.y * size.height
        val shapeAlpha = (cloudiness * alpha * shape.fullness).coerceIn(0f, .62f)
        val tint = color.copy(alpha = shapeAlpha)
        drawOval(
            color = tint,
            topLeft = Offset(x, y + cloudHeight * .36f),
            size = Size(cloudWidth, cloudHeight * .62f),
        )
        drawCircle(
            color = tint.copy(alpha = shapeAlpha * detail),
            radius = cloudHeight * .45f,
            center = Offset(x + cloudWidth * .30f, y + cloudHeight * .48f),
        )
        drawCircle(
            color = tint.copy(alpha = shapeAlpha * detail),
            radius = cloudHeight * .58f,
            center = Offset(x + cloudWidth * .53f, y + cloudHeight * .34f),
        )
        drawCircle(
            color = tint.copy(alpha = shapeAlpha * detail),
            radius = cloudHeight * .39f,
            center = Offset(x + cloudWidth * .77f, y + cloudHeight * .49f),
        )
    }
}

private fun DrawScope.drawLandscape(hazeStrength: Float, horizon: Color, state: SceneVisualState) =
    drawLandscape(hazeStrength, horizon, state.daylight, state.hasStormVisual())

private fun DrawScope.drawLandscape(
    hazeStrength: Float,
    horizon: Color,
    daylight: Double?,
    isStorm: Boolean,
) {
    val w = size.width
    val h = size.height
    val distant = Path().apply {
        moveTo(0f, h * .82f)
        lineTo(w * .12f, h * .66f)
        lineTo(w * .23f, h * .77f)
        lineTo(w * .43f, h * .59f)
        lineTo(w * .68f, h * .81f)
        lineTo(w * .86f, h * .69f)
        lineTo(w, h * .77f)
        lineTo(w, h)
        lineTo(0f, h)
        close()
    }
    val isNight = daylight == 0.0
    val ridgeBase = when {
        isStorm && isNight -> Color(0xFF46566A)
        isStorm -> Color(0xFF557080)
        isNight -> Color(0xFF3E667D)
        else -> Color(0xFF4B7486)
    }
    val ridgeHaze = (hazeStrength.coerceIn(0f, 1f) * .30f).coerceIn(0f, .30f)
    drawPath(distant, lerp(ridgeBase, horizon, ridgeHaze).copy(alpha = 0x88 / 255f))
    val near = Path().apply {
        moveTo(0f, h * .88f)
        cubicTo(w * .25f, h * .78f, w * .44f, h * .89f, w * .65f, h * .84f)
        cubicTo(w * .79f, h * .80f, w * .89f, h * .83f, w, h * .86f)
        lineTo(w, h)
        lineTo(0f, h)
        close()
    }
    val nearColor = when {
        isStorm && isNight -> Color(0xFF1C3448)
        isStorm -> Color(0xFF244151)
        isNight -> Color(0xFF1E4355)
        else -> Color(0xFF244A58)
    }
    drawPath(near, nearColor)
}

private fun DrawScope.drawRain(chancePercent: Double, amount: PrecipitationAmount.RainLiquidMm?) {
    val coverage = precipitationCoverage(chancePercent)
    if (coverage <= 0f) return
    // Chance selects ambient coverage. Only an explicit liquid amount changes illustrative
    // streak length/weight; missing totals use a stable middle depiction without a data claim.
    val amountFactor = amount?.value?.div(3.0)?.toFloat()?.coerceIn(0f, 1f) ?: .2f
    val streakLength = (15f + amountFactor * 38f) * density
    val stroke = (1.5f + amountFactor * 1.4f) * density
    val alpha = .4f + amountFactor * .14f
    val count = (MAX_PRECIPITATION_PARTICLES * coverage).toInt().coerceAtLeast(12)
    repeat(count) { i ->
        val xSeed = (i * 73 + i * i * 19 + 31) % 997
        val ySeed = (i * 193 + i * i * 47 + 17) % 991
        val x = xSeed / 997f * size.width
        val y = ySeed / 991f * size.height * .82f
        val endX = x - streakLength * .30f
        val endY = y + streakLength
        if (inPrecipitationQuietZone(x, y) || inPrecipitationQuietZone(endX, endY)) return@repeat
        drawLine(
            Color(0xFFE4F3FF).copy(alpha = alpha), Offset(x, y), Offset(endX, endY),
            strokeWidth = stroke,
        )
    }
}

private fun DrawScope.drawSnow(chancePercent: Double) {
    val coverage = precipitationCoverage(chancePercent)
    val count = (MAX_SNOW_PARTICLES * coverage).toInt().coerceAtLeast(28)
    repeat(count) { i ->
        val xSeed = (i * 83 + i * i * 29 + 19) % 991
        val ySeed = (i * 127 + i * i * 43 + 53) % 997
        val x = xSeed / 991f * size.width
        val y = ySeed / 997f * size.height * .82f
        if (inPrecipitationQuietZone(x, y)) return@repeat
        val radius = (2.3f + (i % 3) * .45f) * density
        drawCircle(Color(0xFFF0F7FF).copy(alpha = .82f), radius, Offset(x, y))
    }
}

private fun DrawScope.drawCitySnowField() {
    repeat(2300) { i ->
        val x = ((i * 83L + i * i * 29L + 19) % 991) / 991f * size.width
        val y = size.height * (.52f + ((i * 127L + i * i * 43L + 53) % 997) / 997f * .35f)
        val quiet = inPrecipitationQuietZone(x, y)
        val radius = (.48f + (i % 7) * .24f) * density
        val center = Offset(x, y)
        if (i % 3 == 0) {
            repeat(3) { arm ->
                val angle = arm * Math.PI / 3.0
                val dx = kotlin.math.cos(angle).toFloat() * radius * 2.3f
                val dy = kotlin.math.sin(angle).toFloat() * radius * 2.3f
                drawLine(Color(0xCDEEF7FF).copy(alpha = if (quiet) .22f else .8f),
                    center - Offset(dx, dy), center + Offset(dx, dy),
                    strokeWidth = .48f * density)
            }
        } else drawCircle(Color(0xB8EEF7FF).copy(alpha = if (quiet) .2f else .72f), radius, center)
    }
}

private fun DrawScope.inPrecipitationQuietZone(x: Float, y: Float): Boolean {
    val headerText = y <= size.height * .21f
    val centralForecastText = y in (size.height * .28f)..(size.height * .68f) &&
        x in (size.width * .14f)..(size.width * .86f)
    val lowerFactLabels = y in (size.height * .73f)..(size.height * .87f) &&
        (x < size.width * .34f || x > size.width * .66f)
    val timeline = y >= size.height * .87f
    return headerText || centralForecastText || lowerFactLabels || timeline
}

private fun precipitationCoverage(chancePercent: Double): Float = when {
    !chancePercent.isFinite() || chancePercent <= 0.0 -> 0f
    chancePercent <= 20.0 -> .28f
    chancePercent <= 40.0 -> .44f
    chancePercent <= 60.0 -> .60f
    chancePercent <= 80.0 -> .78f
    else -> .94f
}

private const val MAX_PRECIPITATION_PARTICLES = 150
private const val MAX_SNOW_PARTICLES = 180
