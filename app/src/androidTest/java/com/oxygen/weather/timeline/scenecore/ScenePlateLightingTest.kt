package com.oxygen.weather.timeline.scenecore

import android.graphics.Bitmap
import androidx.activity.ComponentActivity
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlaneStack
import com.oxygen.weather.scenecore.drawScenePlane
import com.oxygen.weather.scenecore.drawScenePlaneWithGrade
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class ScenePlateLightingTest {
    @get:Rule val compose = createAndroidComposeRule<ComponentActivity>()

    @Test fun gradeRespectsSourceAlphaAndDoesNotTintTransparentPixels() {
        val source = syntheticAlphaPlate()
        val stack = ScenePlaneStack(source, source, source)
        compose.setContent {
            Canvas(Modifier.size(90.dp).testTag("plate")) {
                drawRect(Color.Blue)
                drawScenePlaneWithGrade(
                    image = source,
                    transform = stack.centerCropTransform(size),
                    grade = Brush.verticalGradient(
                        0f to Color.White.copy(alpha = .5f),
                        1f to Color.White.copy(alpha = .5f),
                    ),
                )
            }
        }

        val pixels = compose.onNodeWithTag("plate").captureToImage().toPixelMap()
        val transparent = sampleCell(pixels, 0)
        val partial = sampleCell(pixels, 1)
        val opaque = sampleCell(pixels, 2)

        assertEquals(Color.Blue, transparent)
        assertColorNear(.50f, partial.red)
        assertColorNear(.25f, partial.green)
        assertColorNear(.75f, partial.blue)
        assertEquals(1f, partial.alpha, .01f)
        assertEquals(1f, opaque.red, .01f)
        assertColorNear(.50f, opaque.green)
        assertColorNear(.50f, opaque.blue)
        assertEquals(1f, opaque.alpha, .01f)
    }

    @Test fun transparentGradePreservesTheOriginalPlanePixels() {
        val source = syntheticAlphaPlate()
        val stack = ScenePlaneStack(source, source, source)
        val graded = mutableStateOf(true)
        compose.setContent {
            Canvas(Modifier.size(90.dp).testTag("plate")) {
                drawRect(Color.Blue)
                val transform = stack.centerCropTransform(size)
                if (graded.value) {
                    drawScenePlaneWithGrade(
                        image = source,
                        transform = transform,
                        grade = Brush.verticalGradient(
                            0f to Color.Transparent,
                            1f to Color.Transparent,
                        ),
                    )
                } else {
                    drawScenePlane(stack, ScenePlane.BACKGROUND, transform)
                }
            }
        }

        val withIdentity = compose.onNodeWithTag("plate").captureToImage().toPixelMap()
        graded.value = false
        compose.waitForIdle()
        val original = compose.onNodeWithTag("plate").captureToImage().toPixelMap()
        for (cell in 0..2) {
            assertEquals(sampleCell(original, cell), sampleCell(withIdentity, cell))
        }
    }

    private fun syntheticAlphaPlate() = Bitmap.createBitmap(3, 3, Bitmap.Config.ARGB_8888).also { bitmap ->
        for (y in 0 until bitmap.height) {
            bitmap.setPixel(0, y, android.graphics.Color.TRANSPARENT)
            bitmap.setPixel(1, y, android.graphics.Color.argb(128, 255, 0, 0))
            bitmap.setPixel(2, y, android.graphics.Color.RED)
        }
    }.asImageBitmap()

    private fun sampleCell(pixels: androidx.compose.ui.graphics.PixelMap, cell: Int): Color {
        val x = ((cell + .5f) * pixels.width / 3f).toInt()
        val y = pixels.height / 2
        return pixels[x, y]
    }

    private fun assertColorNear(expected: Float, actual: Float) {
        assertTrue("expected $expected, got $actual", kotlin.math.abs(expected - actual) < .025f)
    }
}
