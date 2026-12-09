package com.oxygen.weather.timeline.presentation.scene

import android.graphics.Bitmap
import android.graphics.RectF
import android.graphics.Typeface
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.IntSize
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.oxygen.weather.scenecore.ScenePaintedDataSurfaceStyle
import com.oxygen.weather.scenecore.ScenePlanePoint
import com.oxygen.weather.scenecore.createScenePaintedGlyphPath
import java.time.Instant
import java.time.ZoneId
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UrbanParkLongCityNameFitTest {
    @Test
    fun longLocationLabelsStayInsideTheWoodenCrosspieceRegion() {
        val sourceSize = IntSize(887, 1774)
        val region = UrbanParkLocationSurface.locationValue.textRegion
        val topWidth = distance(region.topLeft, region.topRight, sourceSize)
        val bottomWidth = distance(region.bottomLeft, region.bottomRight, sourceSize)
        val leftHeight = distance(region.topLeft, region.bottomLeft, sourceSize)
        val rightHeight = distance(region.topRight, region.bottomRight, sourceSize)
        val style = ScenePaintedDataSurfaceStyle(
            typeface = Typeface.create("sans-serif-condensed", Typeface.BOLD),
            maxTextSize = 26f,
            minTextSize = 12f,
            maxLines = 2,
            lineSpacingMultiplier = 1f,
            pigmentStrokeWidth = .5f,
            pigmentTexture = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888).asImageBitmap(),
            pigmentTint = Color(0xFFF0E5C9),
            pigmentAlpha = .94f,
            shadowColor = Color.Transparent,
            shadowOffset = Offset.Zero,
            highlightColor = Color.Transparent,
            highlightOffset = Offset.Zero,
            highlightWidth = 0f,
            textScaleX = .92f,
            preferFewerLines = true,
        )
        val places = listOf(
            "San Francisco, California, United States",
            "Puerto Rico, Puerto Rico",
            "San Cristóbal de La Laguna, Canarias, Spain",
            "Santa Cruz de Tenerife, Canary Islands, Spain",
            "Ho Chi Minh City, Vietnam",
            "Rio de Janeiro, Brazil",
            "Buenos Aires, Argentina",
            "Thiruvananthapuram, Kerala, India",
            "St Petersburg, St. Petersburg, Russia",
            "San Sebastian, San Sebastián Barrio-Pueblo, PR",
        )

        (places + "Llanfairpwllgwyngyll, Wales").forEach { label ->
            val location = UrbanParkLocationSign(
                label,
                Instant.parse("2026-12-04T19:04:00Z"),
                ZoneId.of("UTC"),
            ).locationText
            val width = minOf(topWidth, bottomWidth)
            val height = minOf(leftHeight, rightHeight)
            val path = createScenePaintedGlyphPath(
                location,
                width,
                height,
                style,
            )
            assertNotNull("Expected a fitted full location label for '$location'", path)
            val pathBounds = RectF().also { path?.computeBounds(it, true) }
            assertTrue("Expected '$location' to stay inside the crosspiece region", pathBounds.left >= 0f &&
                pathBounds.top >= 0f && pathBounds.right <= width && pathBounds.bottom <= height)
        }
    }

    private fun distance(
        first: ScenePlanePoint,
        second: ScenePlanePoint,
        sourceSize: IntSize,
    ): Float {
        val dx = (second.x - first.x) * sourceSize.width
        val dy = (second.y - first.y) * sourceSize.height
        return kotlin.math.hypot(dx, dy)
    }
}
