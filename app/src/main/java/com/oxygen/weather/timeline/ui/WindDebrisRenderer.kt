package com.oxygen.weather.timeline.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import com.oxygen.weather.timeline.presentation.scene.WindPathDisplacement
import com.oxygen.weather.timeline.presentation.scene.drawRegisteredWindDebrisSprite
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.pow
import kotlin.math.sin

/** One app-owned sprite resource, whether bundled with Park or supplied by a registered pack. */
internal data class WindDebrisSprite(
    val id: String,
    val image: ImageBitmap,
)

internal enum class WindDebrisDepthBand {
    BEHIND_MIDDLEGROUND,
    BETWEEN_MIDDLEGROUND_AND_FOREGROUND,
    IN_FRONT_OF_FOREGROUND,
}

internal enum class WindDebrisVerticalZone(val topFraction: Float, val bottomFraction: Float) {
    /** Starts at the top of the tallest Park skyline building; never enters open upper sky. */
    SKYLINE(.46f, .50f),
    MIDGROUND(.50f, .62f),
    /** Ends above the overlaid hourly and daily forecast controls. */
    GROUND(.62f, .76f),
}

internal data class WindDebrisPlacement(
    val centerX: Float,
    val centerY: Float,
    val maxWidthPx: Float,
    val alpha: Float,
    val rotationDegrees: Float,
    val verticalZone: WindDebrisVerticalZone,
)

/** Screen-facing wind projection keeps the path horizontal even for north/south winds. */
internal data class WindDebrisFlow(
    val horizontalDirection: Int,
    val horizontalStrength: Float,
    val verticalStrength: Float,
)

private val registeredWindDebrisIds = listOf(
    "park-wind-leaf-single",
    "park-wind-leaf-cluster",
    "park-wind-dust-wisp",
)

internal const val WIND_DEBRIS_EVENT_THRESHOLD_KPH = 16.0

internal fun windDebrisEventActive(speedKph: Double?): Boolean =
    speedKph != null && speedKph.isFinite() && speedKph >= WIND_DEBRIS_EVENT_THRESHOLD_KPH

internal fun windDebrisSpriteForBand(band: WindDebrisDepthBand): String = when (band) {
    WindDebrisDepthBand.BEHIND_MIDDLEGROUND -> "park-wind-leaf-single"
    WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND -> "park-wind-dust-wisp"
    WindDebrisDepthBand.IN_FRONT_OF_FOREGROUND -> "park-wind-leaf-cluster"
}

private data class WindDebrisBandStyle(
    val widthCapFraction: Float,
    val speedMultiplier: Float,
    val alpha: Float,
    val phaseX: Float,
    val phaseY: Float,
    val particleCount: Int,
    val verticalZone: WindDebrisVerticalZone,
)

private fun style(band: WindDebrisDepthBand): WindDebrisBandStyle = when (band) {
    WindDebrisDepthBand.BEHIND_MIDDLEGROUND ->
        WindDebrisBandStyle(.024f, 1.28f, .62f, .88f, .31f, 3, WindDebrisVerticalZone.SKYLINE)
    WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND ->
        WindDebrisBandStyle(.039f, .92f, .72f, .70f, .78f, 6, WindDebrisVerticalZone.MIDGROUND)
    WindDebrisDepthBand.IN_FRONT_OF_FOREGROUND ->
        WindDebrisBandStyle(.060f, .62f, .88f, .67f, .65f, 6, WindDebrisVerticalZone.GROUND)
}

internal fun windDebrisMotionMultiplier(band: WindDebrisDepthBand): Float = style(band).speedMultiplier

internal fun windDebrisWindActivity(speedKph: Double): Float =
    (speedKph / 35.0).coerceIn(0.0, 1.35).toFloat()

internal fun windDebrisParticleCount(band: WindDebrisDepthBand): Int = style(band).particleCount

internal fun windDebrisTotalParticleCount(): Int =
    WindDebrisDepthBand.entries.sumOf(::windDebrisParticleCount)

private fun spriteSizeFactor(id: String): Float = when (id) {
    "park-wind-leaf-single" -> .68f
    "park-wind-leaf-cluster" -> .95f
    "park-wind-dust-wisp" -> .90f
    else -> 0f
}

private fun particleRandom(band: WindDebrisDepthBand, particleIndex: Int, stream: Int): Float {
    var value = ((band.ordinal + 1) * 0x45d9f3b) xor
        ((particleIndex + 1) * 0x119de1f3) xor
        ((stream + 1) * 0x3449d)
    value = (value xor (value ushr 16)) * 0x45d9f3b
    value = (value xor (value ushr 16)) * 0x45d9f3b
    value = value xor (value ushr 16)
    return (value ushr 1).toFloat() / Int.MAX_VALUE.toFloat()
}

internal fun windDebrisFlowForDirection(windFromDegrees: Double): WindDebrisFlow? {
    if (!windFromDegrees.isFinite() || windFromDegrees < 0.0 || windFromDegrees >= 360.0) return null
    val towardRadians = Math.toRadians((windFromDegrees + 180.0) % 360.0)
    val eastward = sin(towardRadians)
    val northward = cos(towardRadians)
    // A slight north/south projection means the on-screen path never becomes rain-like.
    val horizontal = eastward + northward * 0.35
    return WindDebrisFlow(
        horizontalDirection = if (horizontal >= 0.0) 1 else -1,
        horizontalStrength = abs(horizontal).coerceIn(0.35, 1.0).toFloat(),
        verticalStrength = (northward * 0.10).toFloat(),
    )
}

internal fun windDebrisPassEligible(
    windSpeedKph: Double?,
    windActive: Boolean,
    reducedMotion: Boolean,
    registeredSpriteCount: Int,
): Boolean = windActive && !reducedMotion && windSpeedKph != null && windSpeedKph.isFinite() &&
    windDebrisEventActive(windSpeedKph) && registeredSpriteCount == registeredWindDebrisIds.size

/** Deterministic placements for one selected timeline instant, with a distinct path per copy. */
internal fun resolveWindDebrisPlacements(
    spriteId: String,
    band: WindDebrisDepthBand,
    viewportWidth: Float,
    viewportHeight: Float,
    spriteAspectRatio: Float,
    windSpeedKph: Double,
    windFromDegrees: Double,
    displacement: WindPathDisplacement,
): List<WindDebrisPlacement> {
    if (spriteId !in registeredWindDebrisIds || viewportWidth <= 0f || viewportHeight <= 0f ||
        !viewportWidth.isFinite() || !viewportHeight.isFinite() ||
        !spriteAspectRatio.isFinite() || spriteAspectRatio <= 0f ||
        !windDebrisEventActive(windSpeedKph) ||
        !displacement.xViewportLengths.isFinite() || !displacement.yViewportLengths.isFinite()
    ) return emptyList()
    val flow = windDebrisFlowForDirection(windFromDegrees) ?: return emptyList()

    val bandStyle = style(band)
    val diagonal = hypot(viewportWidth, viewportHeight)
    val pathLength = (abs(displacement.xViewportLengths) + abs(displacement.yViewportLengths)).toFloat()
    val windActivity = windDebrisWindActivity(windSpeedKph)
    val visibleWind = windActivity.coerceIn(0f, 1f).pow(.75f)
    val windSizeScale = .68f + windActivity.coerceAtMost(1f) * .58f
    val sizeFactor = spriteSizeFactor(spriteId)
    val maxWidth = viewportWidth * bandStyle.widthCapFraction * sizeFactor * windSizeScale
    if (maxWidth <= 0f) return emptyList()

    return List(bandStyle.particleCount) { particleIndex ->
        val phaseOffset = particleRandom(band, particleIndex, 0) * 2f * PI.toFloat()
        val particleSpeed = .68f + particleRandom(band, particleIndex, 2) * .64f
        val selectedPathPhase = pathLength * (7.2f + particleRandom(band, particleIndex, 12) * 5.4f) *
            bandStyle.speedMultiplier * particleSpeed * (.78f + windActivity * .38f)
        val phase = selectedPathPhase + phaseOffset
        val verticalZone = bandStyle.verticalZone
        val particleScale = .80f + particleRandom(band, particleIndex, 3) * .40f
        val halfWidth = maxWidth * particleScale / 2f
        val halfHeight = halfWidth * spriteAspectRatio
        val baseX = wrapUnit(bandStyle.phaseX + particleRandom(band, particleIndex, 4)) * viewportWidth
        val yRange = verticalZone.topFraction..verticalZone.bottomFraction
        val ySpread = wrapUnit(bandStyle.phaseY + particleRandom(band, particleIndex, 5))
        val baseY = (yRange.start + ySpread * (yRange.endInclusive - yRange.start)) * viewportHeight
        val selectedPathTravel = pathLength * diagonal * bandStyle.speedMultiplier * particleSpeed *
            flow.horizontalStrength
        val travel = selectedPathTravel
        val gustPhase = phase + particleRandom(band, particleIndex, 6) * 2f * PI.toFloat()
        val flutterPhase = phase * (1.61f + particleRandom(band, particleIndex, 7) * .72f) +
            particleRandom(band, particleIndex, 8) * 2f * PI.toFloat()
        val eddyPhase = phase * (2.43f + particleRandom(band, particleIndex, 9) * 1.16f) +
            particleRandom(band, particleIndex, 10) * 2f * PI.toFloat()
        val xChaos = sin(gustPhase.toDouble()).toFloat() * .55f +
            sin(flutterPhase.toDouble()).toFloat() * .30f +
            cos(eddyPhase.toDouble()).toFloat() * .15f
        val xAmplitude = viewportWidth * (.010f + .12f * windActivity) * bandStyle.speedMultiplier
        val gust = xChaos * xAmplitude
        val zoneHeight = (yRange.endInclusive - yRange.start) * viewportHeight
        val verticalAmplitude = zoneHeight * (.08f + .42f * windActivity)
        val yChaos = sin((gustPhase * .83f).toDouble()).toFloat() * .55f +
            cos((flutterPhase * 1.13f).toDouble()).toFloat() * .30f +
            sin((eddyPhase * .91f).toDouble()).toFloat() * .15f
        val flutterY = yChaos * verticalAmplitude
        val centerX = wrapViewportCoordinate(
            baseX + flow.horizontalDirection * travel + gust,
            viewportWidth,
            halfWidth,
        )
        val rotatedBoundsRadius = hypot(halfWidth, halfHeight)
        val minCenterY = yRange.start * viewportHeight + rotatedBoundsRadius
        val maxCenterY = (yRange.endInclusive * viewportHeight - rotatedBoundsRadius).coerceAtLeast(minCenterY)
        val centerY = (baseY + pathLength * diagonal * bandStyle.speedMultiplier * flow.verticalStrength + flutterY)
            .coerceIn(minCenterY, maxCenterY)
        val rotation = (
            sin((phase * .73f + gustPhase).toDouble()).toFloat() * 22f +
                sin((phase * 1.61f + flutterPhase).toDouble()).toFloat() * 14f +
                cos((phase * 2.43f + eddyPhase).toDouble()).toFloat() * 8f
            ) * (.55f + visibleWind * .45f) * bandStyle.speedMultiplier
        WindDebrisPlacement(
            centerX = centerX,
            centerY = centerY,
            maxWidthPx = maxWidth * particleScale,
            alpha = bandStyle.alpha * visibleWind * (0.70f + particleRandom(band, particleIndex, 11) * .30f),
            rotationDegrees = rotation,
            verticalZone = verticalZone,
        )
    }
}

private fun wrapUnit(value: Float): Float = ((value % 1f) + 1f) % 1f

private fun wrapViewportCoordinate(value: Float, extent: Float, margin: Float): Float {
    val cycle = extent + margin * 2f
    val shifted = (value + margin) % cycle
    return (if (shifted < 0f) shifted + cycle else shifted) - margin
}

/** Draws small, scattered bundled or registered sprites along a gusty wind path. */
internal fun DrawScope.drawWindDebrisBandPass(
    sprites: List<WindDebrisSprite>,
    band: WindDebrisDepthBand,
    windSpeedKph: Double?,
    windFromDegrees: Double?,
    windActive: Boolean,
    displacement: WindPathDisplacement,
    reducedMotion: Boolean,
) {
    val speed = windSpeedKph ?: return
    val windFrom = windFromDegrees ?: return
    if (!windDebrisPassEligible(speed, windActive, reducedMotion, sprites.size)) return
    val spriteId = windDebrisSpriteForBand(band)
    val sprite = sprites.singleOrNull { it.id == spriteId } ?: return
    val placements = resolveWindDebrisPlacements(
        spriteId = spriteId,
        band = band,
        viewportWidth = size.width,
        viewportHeight = size.height,
        spriteAspectRatio = sprite.image.height.toFloat() / sprite.image.width,
        windSpeedKph = speed,
        windFromDegrees = windFrom,
        displacement = displacement,
    )
    placements.forEach { placement ->
        val center = Offset(placement.centerX, placement.centerY)
        rotate(placement.rotationDegrees, center) {
            drawRegisteredWindDebrisSprite(
                image = sprite.image,
                center = center,
                maxWidthPx = placement.maxWidthPx,
                alpha = placement.alpha,
            )
        }
    }
}
