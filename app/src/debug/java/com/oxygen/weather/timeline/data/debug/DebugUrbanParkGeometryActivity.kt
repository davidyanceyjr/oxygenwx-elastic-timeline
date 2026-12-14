package com.oxygen.weather.timeline.data.debug

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oxygen.weather.scenecore.ScenePlane
import com.oxygen.weather.scenecore.ScenePlaneStack
import com.oxygen.weather.scenecore.ScenePlaneTransform
import com.oxygen.weather.scenecore.drawScenePlane
import com.oxygen.weather.timeline.R
import com.oxygen.weather.timeline.presentation.scene.ParkUnitPoint
import com.oxygen.weather.timeline.presentation.scene.UrbanParkFeatureAnchor
import com.oxygen.weather.timeline.presentation.scene.UrbanParkCasterProxy
import com.oxygen.weather.timeline.presentation.scene.UrbanParkLightingGeometry
import com.oxygen.weather.timeline.presentation.scene.UrbanParkReceiverRegion
import com.oxygen.weather.timeline.presentation.scene.UrbanParkFixtureAnchor
import androidx.compose.ui.geometry.Offset

/** Debug-only registration review; it does not participate in the production Park screen. */
class DebugUrbanParkGeometryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContent {
            MaterialTheme {
                UrbanParkGeometryPreview()
            }
        }
    }
}

@Composable
private fun UrbanParkGeometryPreview() {
    val background = ImageBitmap.imageResource(R.drawable.urban_park_background)
    val middleground = ImageBitmap.imageResource(R.drawable.urban_park_middleground)
    val foreground = ImageBitmap.imageResource(R.drawable.urban_park_foreground_matte)
    val planes = remember(background, middleground, foreground) {
        ScenePlaneStack(background, middleground, foreground)
    }
    Box(Modifier.fillMaxSize().background(Color(0xFF111820))) {
        Canvas(Modifier.fillMaxSize()) {
            val transform = planes.centerCropTransform(size)
            drawScenePlane(planes, ScenePlane.BACKGROUND, transform)
            drawScenePlane(planes, ScenePlane.MIDDLEGROUND, transform)
            drawParkRegistration(transform, ScenePlane.MIDDLEGROUND)
            drawScenePlane(planes, ScenePlane.FOREGROUND, transform)
            drawParkRegistration(transform, ScenePlane.FOREGROUND)
        }
        Column(
            Modifier.align(Alignment.TopStart)
                .padding(10.dp)
                .background(Color(0xD9101B28))
                .padding(horizontal = 10.dp, vertical = 7.dp),
        ) {
            Text("OX-LGT.4 · Urban Park registration", color = Color.White, fontSize = 13.sp)
            Text("887 × 1774 source · shared center crop", color = Color(0xFFD3DEE8), fontSize = 11.sp)
        }
        Column(
            Modifier.align(Alignment.BottomStart)
                .padding(10.dp)
                .background(Color(0xD9101B28))
                .padding(horizontal = 10.dp, vertical = 7.dp),
        ) {
            Text("Color outlines: receiver regions · dashed: caster proxies", color = Color.White, fontSize = 11.sp)
            Text("Crosshair: fixture source and ground anchors", color = Color(0xFFD3DEE8), fontSize = 11.sp)
            Text("Green rings: vegetation group landmarks", color = Color(0xFFD3DEE8), fontSize = 11.sp)
        }
    }
}

private fun DrawScope.drawParkRegistration(
    transform: ScenePlaneTransform,
    plane: ScenePlane,
) {
    UrbanParkLightingGeometry.receiverRegions
        .filter { it.plane == plane }
        .forEach { drawReceiver(it, transform) }
    UrbanParkLightingGeometry.casterProxies
        .filter { it.plane == plane }
        .forEach { drawCaster(it, transform) }
    UrbanParkLightingGeometry.fixtureAnchors
        .filter { it.plane == plane }
        .forEach { drawFixtureAnchor(it, transform) }
    UrbanParkLightingGeometry.vegetationAnchors
        .filter { it.plane == plane }
        .forEach { drawFeatureAnchor(it, transform) }
}

private fun DrawScope.drawReceiver(region: UrbanParkReceiverRegion, transform: ScenePlaneTransform) {
    val color = Color(region.colorArgb)
    region.polygons.forEach { polygon ->
        val path = polygon.toPath(transform)
        drawPath(path, color.copy(alpha = .12f), style = Fill)
        drawPath(path, color.copy(alpha = .95f), style = Stroke(width = 2.dp.toPx()))
    }
}

private fun DrawScope.drawCaster(proxy: UrbanParkCasterProxy, transform: ScenePlaneTransform) {
    val color = Color(proxy.colorArgb)
    proxy.polygons.forEach { polygon ->
        drawPath(
            polygon.toPath(transform),
            color.copy(alpha = .98f),
            style = Stroke(
                width = 2.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(9.dp.toPx(), 5.dp.toPx())),
            ),
        )
    }
    drawAnchor(proxy.base, color, transform, radius = 5.dp.toPx())
}

private fun DrawScope.drawFixtureAnchor(anchor: UrbanParkFixtureAnchor, transform: ScenePlaneTransform) {
    val color = Color(0xFFFFFFFF)
    drawAnchor(anchor.source, color, transform, radius = 6.dp.toPx())
    drawAnchor(anchor.ground, Color(0xFFFFF176), transform, radius = 4.dp.toPx())
    val source = anchor.source.toOffset(transform)
    val ground = anchor.ground.toOffset(transform)
    drawLine(
        color = Color.White.copy(alpha = .75f),
        start = source,
        end = ground,
        strokeWidth = 1.5.dp.toPx(),
    )
}

private fun DrawScope.drawFeatureAnchor(anchor: UrbanParkFeatureAnchor, transform: ScenePlaneTransform) {
    val center = anchor.source.toOffset(transform)
    val radius = 4.dp.toPx()
    drawCircle(Color(0xDD101820), radius = radius + 2.dp.toPx(), center = center)
    drawCircle(Color(0xFFAED581), radius = radius, center = center, style = Stroke(width = 1.5.dp.toPx()))
}

private fun DrawScope.drawAnchor(
    point: ParkUnitPoint,
    color: Color,
    transform: ScenePlaneTransform,
    radius: Float,
) {
    val center = point.toOffset(transform)
    drawCircle(color = Color(0xDD101820), radius = radius + 2.dp.toPx(), center = center)
    drawCircle(color = color, radius = radius, center = center, style = Stroke(width = 2.dp.toPx()))
    drawLine(color, Offset(center.x - radius, center.y), Offset(center.x + radius, center.y), 1.dp.toPx())
    drawLine(color, Offset(center.x, center.y - radius), Offset(center.x, center.y + radius), 1.dp.toPx())
}

private fun com.oxygen.weather.timeline.presentation.scene.UrbanParkPolygon.toPath(
    transform: ScenePlaneTransform,
): Path {
    val path = Path()
    points.forEachIndexed { index, point ->
        val offset = point.toOffset(transform)
        if (index == 0) path.moveTo(offset.x, offset.y) else path.lineTo(offset.x, offset.y)
    }
    path.close()
    return path
}

private fun ParkUnitPoint.toOffset(transform: ScenePlaneTransform): Offset =
    Offset(
        x = transform.destinationOffset.x + x * transform.destinationSize.width,
        y = transform.destinationOffset.y + y * transform.destinationSize.height,
    )
