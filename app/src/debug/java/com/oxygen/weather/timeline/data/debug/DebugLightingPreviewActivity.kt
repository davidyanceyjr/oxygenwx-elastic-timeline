package com.oxygen.weather.timeline.data.debug

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.oxygen.weather.timeline.R
import com.oxygen.weather.timeline.presentation.scene.LightingPreviewProjection

/** Isolated OX-LGT.2 Canvas preview; not used by the production scene route. */
class DebugLightingPreviewActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LightingPreviewScreen() }
    }
}

@androidx.compose.runtime.Composable
private fun LightingPreviewScreen() {
    val background = ImageBitmap.imageResource(R.drawable.urban_park_background)
    val middleground = ImageBitmap.imageResource(R.drawable.urban_park_middleground)
    val foreground = ImageBitmap.imageResource(R.drawable.urban_park_foreground_matte)
    var sunAngle by remember { mutableFloatStateOf(25f) }
    var localLightEnabled by remember { mutableStateOf(true) }
    Box(Modifier.fillMaxSize().background(Color(0xFF102033))) {
        Canvas(Modifier.fillMaxSize()) {
            val target = IntSize(size.width.toInt(), size.height.toInt())
            drawImage(background, dstSize = target)
            drawImage(middleground, dstSize = target)
            drawImage(foreground, dstSize = target)

            // Establish a dim ambient baseline before drawing any independent sources.
            drawRect(Color(0x50071120), size = size)
            val receiver = Path().apply {
                moveTo(size.width * .28f, size.height)
                cubicTo(
                    size.width * .47f, size.height * .93f,
                    size.width * .43f, size.height * .84f,
                    size.width * .38f, size.height * .78f,
                )
                cubicTo(
                    size.width * .31f, size.height * .70f,
                    size.width * .42f, size.height * .64f,
                    size.width * .47f, size.height * .60f,
                )
                lineTo(size.width * .54f, size.height * .60f)
                cubicTo(
                    size.width * .58f, size.height * .66f,
                    size.width * .48f, size.height * .72f,
                    size.width * .54f, size.height * .78f,
                )
                cubicTo(
                    size.width * .62f, size.height * .86f,
                    size.width * .55f, size.height * .94f,
                    size.width * .72f, size.height,
                )
                close()
            }
            val localReceiver = Path().apply {
                addOval(
                    Rect(
                        left = size.width * .64f,
                        top = size.height * .55f,
                        right = size.width * 1.16f,
                        bottom = size.height * 1.12f,
                    ),
                )
            }

            val direction = LightingPreviewProjection.sunDirection(sunAngle)
            val sunShadowLength = .48f * (1f - direction.y)
            val sunCasterX = .86f
            val sunEndX = LightingPreviewProjection.shadowEndX(sunCasterX, direction, sunShadowLength)
            val sunShadow = Path().apply {
                moveTo(size.width * sunCasterX, size.height * .79f)
                lineTo(size.width * sunEndX, size.height * .98f)
                lineTo(size.width * (sunEndX + .045f), size.height * .985f)
                lineTo(size.width * (sunCasterX + .025f), size.height * .80f)
                close()
            }
            // Source A excludes only its own caster shadow from its receiver contribution.
            clipPath(receiver) {
                clipPath(sunShadow, clipOp = ClipOp.Difference) {
                    drawRect(
                        brush = Brush.linearGradient(
                            0f to Color(0x00FFE5A4),
                            .44f to Color(0x48FFE5A4),
                            1f to Color(0x1CFFE5A4),
                            start = Offset(size.width * (if (direction.x >= 0f) 0f else 1f), size.height * .58f),
                            end = Offset(size.width * (if (direction.x >= 0f) 1f else 0f), size.height),
                        ),
                        blendMode = BlendMode.Screen,
                    )
                }
            }

            if (localLightEnabled) {
                val lampShadow = Path().apply {
                    moveTo(size.width * .91f, size.height * .72f)
                    lineTo(size.width * .84f, size.height * .80f)
                    lineTo(size.width * .87f, size.height * .84f)
                    lineTo(size.width * .94f, size.height * .76f)
                    close()
                }
                // Source B is composited separately; the solar shadow cannot suppress it.
                clipPath(localReceiver) {
                    clipPath(lampShadow, clipOp = ClipOp.Difference) {
                        drawRect(
                            brush = Brush.radialGradient(
                                colors = listOf(Color(0x72FFD39A), Color(0x00FFD39A)),
                                center = Offset(size.width * .93f, size.height * .82f),
                                radius = size.height * .13f,
                            ),
                            blendMode = BlendMode.Screen,
                        )
                    }
                }
            }
        }
        Column(
            Modifier.align(Alignment.TopCenter).fillMaxWidth()
                .background(Color(0xD9112033)).padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text("EXPERIMENTAL LIGHTING · OX-LGT.2", color = Color.White, style = MaterialTheme.typography.titleSmall)
            Text("Compose / Canvas · API 26-compatible path · API 31 device", color = Color(0xFFC8D8E8), style = MaterialTheme.typography.bodySmall)
        }
        Surface(
            Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(12.dp),
            color = Color(0xE8112033),
            contentColor = Color.White,
        ) {
            Column(Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("SUN DIRECTION", style = MaterialTheme.typography.labelLarge)
                    Text("${sunAngle.toInt()}°", style = MaterialTheme.typography.labelLarge)
                }
                Slider(
                    value = sunAngle,
                    onValueChange = { sunAngle = it },
                    valueRange = 0f..180f,
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFFFFD98A),
                        activeTrackColor = Color(0xFFFFD98A),
                        inactiveTrackColor = Color(0xFF7890A7),
                    ),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Sunlight + its own caster shadow", style = MaterialTheme.typography.bodySmall)
                    TextButton(onClick = { localLightEnabled = !localLightEnabled }) {
                        Text(if (localLightEnabled) "LAMP ON" else "LAMP OFF")
                    }
                }
                Text("Lamp light and occlusion render independently of the solar shadow.", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
