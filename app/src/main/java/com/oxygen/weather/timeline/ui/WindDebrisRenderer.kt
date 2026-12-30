package com.oxygen.weather.timeline.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.oxygen.weather.timeline.presentation.scene.WindPathDisplacement
import com.oxygen.weather.timeline.presentation.scene.drawRegisteredWindDebrisSprite
import kotlin.math.hypot

internal enum class WindDebrisDepthBand {
    BEHIND_MIDDLEGROUND,
    BETWEEN_MIDDLEGROUND_AND_FOREGROUND,
    IN_FRONT_OF_FOREGROUND,
}

internal data class WindDebrisPlacement(
    val centerX: Float,
    val centerY: Float,
    val maxWidthPx: Float,
    val alpha: Float,
)

private val registeredWindDebrisIds = listOf(
    "park-wind-leaf-single",
    "park-wind-leaf-cluster",
    "park-wind-dust-wisp",
)

internal fun windDebrisSpriteForBand(band: WindDebrisDepthBand): String = when (band) {
    WindDebrisDepthBand.BEHIND_MIDDLEGROUND -> "park-wind-leaf-single"
    WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND -> "park-wind-leaf-cluster"
    WindDebrisDepthBand.IN_FRONT_OF_FOREGROUND -> "park-wind-dust-wisp"
}

private data class WindDebrisBandStyle(
    val widthCapFraction: Float,
    val speedMultiplier: Float,
    val alpha: Float,
    val phaseX: Float,
    val phaseY: Float,
)

private fun style(band: WindDebrisDepthBand): WindDebrisBandStyle = when (band) {
    WindDebrisDepthBand.BEHIND_MIDDLEGROUND -> WindDebrisBandStyle(.075f, .55f, .68f, .88f, .30f)
    WindDebrisDepthBand.BETWEEN_MIDDLEGROUND_AND_FOREGROUND -> WindDebrisBandStyle(.115f, 1.0f, .84f, .70f, .78f)
    WindDebrisDepthBand.IN_FRONT_OF_FOREGROUND -> WindDebrisBandStyle(.15f, 1.45f, .94f, .67f, .75f)
}

private fun spriteSizeFactor(id: String): Float = when (id) {
    "park-wind-leaf-single" -> .55f
    "park-wind-leaf-cluster" -> .82f
    "park-wind-dust-wisp" -> 1f
    else -> 0f
}

internal fun windDebrisPassEligible(
    windSpeedKph: Double?,
    windActive: Boolean,
    reducedMotion: Boolean,
    registeredSpriteCount: Int,
): Boolean = windActive && !reducedMotion && windSpeedKph != null && windSpeedKph.isFinite() &&
    windSpeedKph > 0.0 && registeredSpriteCount == registeredWindDebrisIds.size

/** Pure selected-time placement for one sprite/depth combination. */
internal fun resolveWindDebrisPlacement(
    spriteId: String,
    band: WindDebrisDepthBand,
    viewportWidth: Float,
    viewportHeight: Float,
    spriteAspectRatio: Float,
    windSpeedKph: Double,
    displacement: WindPathDisplacement,
): WindDebrisPlacement? {
    if (spriteId !in registeredWindDebrisIds || viewportWidth <= 0f || viewportHeight <= 0f ||
        !viewportWidth.isFinite() || !viewportHeight.isFinite() ||
        !spriteAspectRatio.isFinite() || spriteAspectRatio <= 0f ||
        !windSpeedKph.isFinite() || windSpeedKph <= 0.0 ||
        !displacement.xViewportLengths.isFinite() || !displacement.yViewportLengths.isFinite()
    ) return null

    val bandStyle = style(band)
    val diagonal = hypot(viewportWidth, viewportHeight)
    val shiftScale = diagonal * bandStyle.speedMultiplier
    val sizeFactor = spriteSizeFactor(spriteId)
    val maxWidth = viewportWidth * bandStyle.widthCapFraction * sizeFactor
    if (maxWidth <= 0f) return null
    val halfWidth = maxWidth / 2f
    val halfHeight = halfWidth * spriteAspectRatio
    return WindDebrisPlacement(
        centerX = wrapViewportCoordinate(
            bandStyle.phaseX * viewportWidth + displacement.xViewportLengths.toFloat() * shiftScale,
            viewportWidth,
            halfWidth,
        ),
        centerY = wrapViewportCoordinate(
            bandStyle.phaseY * viewportHeight + displacement.yViewportLengths.toFloat() * shiftScale,
            viewportHeight,
            halfHeight,
        ),
        maxWidthPx = maxWidth,
        alpha = bandStyle.alpha,
    )
}

private fun wrapViewportCoordinate(value: Float, extent: Float, margin: Float): Float {
    val cycle = extent + margin * 2f
    val shifted = (value + margin) % cycle
    return (if (shifted < 0f) shifted + cycle else shifted) - margin
}

/** Draws exactly one registered sprite in this app-owned depth band. */
internal fun DrawScope.drawWindDebrisBandPass(
    sprites: List<WorldPackRegisteredWindDebrisSprite>,
    band: WindDebrisDepthBand,
    windSpeedKph: Double?,
    windActive: Boolean,
    displacement: WindPathDisplacement,
    reducedMotion: Boolean,
) {
    val speed = windSpeedKph ?: return
    if (!windDebrisPassEligible(speed, windActive, reducedMotion, sprites.size)) return
    val spriteId = windDebrisSpriteForBand(band)
    val sprite = sprites.singleOrNull { it.id == spriteId } ?: return
    val placement = resolveWindDebrisPlacement(
        spriteId = spriteId,
        band = band,
        viewportWidth = size.width,
        viewportHeight = size.height,
        spriteAspectRatio = sprite.image.height.toFloat() / sprite.image.width,
        windSpeedKph = speed,
        displacement = displacement,
    ) ?: return
    drawRegisteredWindDebrisSprite(
        image = sprite.image,
        center = Offset(placement.centerX, placement.centerY),
        maxWidthPx = placement.maxWidthPx,
        alpha = placement.alpha,
    )
}
