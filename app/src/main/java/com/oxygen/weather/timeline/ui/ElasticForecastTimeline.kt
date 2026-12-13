package com.oxygen.weather.timeline.ui

import android.animation.ValueAnimator
import android.graphics.Paint
import android.graphics.Rect
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.LayoutDirection
import com.oxygen.weather.timeline.presentation.ElasticTimeAxis
import com.oxygen.weather.timeline.presentation.FixedLocalDayAxis
import com.oxygen.weather.timeline.presentation.TimelineModeTransition
import com.oxygen.weather.timeline.presentation.ForecastProjection
import com.oxygen.weather.timeline.presentation.ForecastSource
import com.oxygen.weather.timeline.presentation.PresentedCondition
import com.oxygen.weather.timeline.presentation.HourlyWeatherMarker
import com.oxygen.weather.timeline.presentation.fixtureHourlyWeatherChangeMarkers
import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolId
import com.oxygen.weather.timeline.presentation.symbol.drawWeatherSymbol
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.Duration
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.roundToInt

internal class TimelineDoubleTapDetector(
    private val timeoutMillis: Long = 300L,
) {
    private var previousTapTime = Long.MIN_VALUE
    private var previousTapX = Float.NaN

    fun registerTap(x: Float, uptimeMillis: Long, touchSlop: Float): Boolean {
        val elapsed = uptimeMillis - previousTapTime
        val isDoubleTap = elapsed in 1..timeoutMillis &&
            abs(x - previousTapX) <= touchSlop * 2f
        if (isDoubleTap) {
            clear()
        } else {
            previousTapTime = uptimeMillis
            previousTapX = x
        }
        return isDoubleTap
    }

    fun clear() {
        previousTapTime = Long.MIN_VALUE
        previousTapX = Float.NaN
    }
}

/**
 * One gesture owner, not two competing recognizers.
 * Daily double-tap selects the completing tap's date at the current local time before entering hourly
 * scale. Hourly double-tap returns to daily while preserving selection. Drag moves
 * the tape beneath the fixed playhead. Single taps and holds do nothing.
 * State always stores absolute hour offsets, never screen coordinates.
 */
@Composable
fun ElasticForecastTimeline(
    source: ForecastSource = ForecastSource.sample,
    selectedHour: Double,
    focusDay: Int,
    expanded: Boolean,
    onSelectedHour: (Double) -> Unit,
    onTogglePrecision: () -> Unit,
    onDailyDoubleTap: (Int) -> Unit,
    onBrowseForecasts: () -> Unit,
    onGestureEnded: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val animation by animateFloatAsState(
        targetValue = if (expanded) 1f else 0f,
        animationSpec = if (ValueAnimator.areAnimatorsEnabled()) {
            tween(durationMillis = TimelineModeTransition.DURATION_MILLIS)
        } else {
            snap()
        },
        label = "Hourly precision scale",
    )
    val targetAnimation = if (expanded) 1f else 0f
    val isTransitioning = abs(animation - targetAnimation) > 0.001f
    val hourlyOwnsTimeline = expanded || animation > 0.001f
    val density = LocalDensity.current
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val compactDayPx = with(density) { 55.dp.toPx().toDouble() }
    val maxHour = source.lastIndex.toDouble()
    val expandedPx = with(density) { 48.dp.toPx().toDouble() }
    val latestSelected by rememberUpdatedState(selectedHour)
    val latestExpanded by rememberUpdatedState(expanded)
    val latestAnimation by rememberUpdatedState(animation)
    val latestSetHour by rememberUpdatedState(onSelectedHour)
    val latestTogglePrecision by rememberUpdatedState(onTogglePrecision)
    val latestDailyDoubleTap by rememberUpdatedState(onDailyDoubleTap)
    val latestBrowseForecasts by rememberUpdatedState(onBrowseForecasts)
    val latestEnded by rememberUpdatedState(onGestureEnded)
    val motionScope = rememberCoroutineScope()
    var motionJob by remember { mutableStateOf<Job?>(null) }
    var motionSelection by remember { mutableStateOf<Double?>(null) }
    LaunchedEffect(selectedHour) {
        if (motionJob?.isActive != true) motionSelection = selectedHour
    }
    val latestMotionJob by rememberUpdatedState(motionJob)
    val latestMotionSelection by rememberUpdatedState(motionSelection)
    val startTapMotion: (Double) -> Unit = { target ->
        motionJob?.cancel()
        val start = motionSelection ?: latestSelected
        motionSelection = start
        val durationMillis = TimelineTapMotion.durationMillis(abs(target - start))
        motionJob = motionScope.launch {
            if (durationMillis == 0) {
                motionSelection = target
                latestSetHour(target)
            } else {
                val fraction = Animatable(0f)
                fraction.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis, easing = LinearEasing),
                ) {
                    val frame = TimelineTapMotion.hourAtFraction(start, target, value)
                    motionSelection = frame
                    latestSetHour(frame)
                }
                motionSelection = target
                latestSetHour(target)
            }
            motionJob = null
        }
    }
    val latestStartTapMotion by rememberUpdatedState(startTapMotion)
    val pauseTapMotion: () -> Unit = {
        motionJob?.cancel()
        motionJob = null
    }
    val latestPauseTapMotion by rememberUpdatedState(pauseTapMotion)
    val accessibleView = ForecastProjection.fromHourOffset(selectedHour, expanded, source)
    val hourlyEventMarkers = remember(source) { fixtureHourlyWeatherChangeMarkers(source) }

    fun widthForHour(zoom: Float): Double =
        compactDayPx / 24.0 + (expandedPx - compactDayPx / 24.0) * zoom
    Box(
        modifier
            .fillMaxWidth()
            .height(84.dp + 28.dp * animation) // interpolate the gesture target with the artwork
            .testTag("elasticTimeline")
            .semantics {
                contentDescription = "Forecast timeline. ${accessibleView.heading}, " +
                    "${accessibleView.timeLabel}. ${accessibleView.temperatureF} degrees, " +
                    "${accessibleView.conditionsLabel}. Activate to browse forecast values."
                role = Role.Button
                stateDescription = when {
                    isTransitioning && expanded -> "Entering hourly scale"
                    isTransitioning -> "Returning to daily scale"
                    hourlyOwnsTimeline -> "Hourly scale"
                    else -> "Daily scale"
                }
                onClick(label = "Browse forecast values") {
                    latestBrowseForecasts()
                    true
                }
                customActions = listOf(
                    CustomAccessibilityAction(
                        label = if (expanded) "Show daily timeline" else "Show hourly timeline",
                        action = {
                            latestTogglePrecision()
                            true
                        },
                    ),
                    CustomAccessibilityAction(
                        label = "Browse forecast values",
                        action = {
                            latestBrowseForecasts()
                            true
                        },
                    ),
                )
            }
            .pointerInput(isRtl, isTransitioning) {
                if (isTransitioning) {
                    awaitEachGesture {
                        awaitFirstDown(requireUnconsumed = false).consume()
                        while (true) {
                            val event = awaitPointerEvent()
                            event.changes.forEach { it.consume() }
                            if (event.changes.none { it.pressed }) break
                        }
                    }
                } else {
                val doubleTapDetector = TimelineDoubleTapDetector()
                var pendingSingle: (() -> Unit)? = null
                var pendingSingleJob: Job? = null
                coroutineScope {
                    awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    val playhead = size.width / 2.0
                    val touchSlop = viewConfiguration.touchSlop
                    var previousX = down.position.x
                    val wasTapMotionActive = latestMotionJob?.isActive == true
                    if (wasTapMotionActive) {
                        latestPauseTapMotion()
                        doubleTapDetector.clear()
                    }
                    var gestureSelection = latestMotionSelection ?: latestSelected
                    var peakDistance = 0f
                    var dragging = false
                    var inPrecision = latestExpanded
                    var finished = false
                    while (!finished) {
                        val event = awaitPointerEvent()
                        val change = event.changes.firstOrNull { it.id == down.id }
                        if (change == null) {
                            doubleTapDetector.clear()
                            finished = true
                        } else if (!change.pressed) {
                            if (!dragging) {
                                if (wasTapMotionActive) {
                                    doubleTapDetector.clear()
                                    pendingSingleJob?.cancel()
                                    pendingSingleJob = null
                                    pendingSingle = null
                                } else if (doubleTapDetector.registerTap(
                                        down.position.x, change.uptimeMillis,
                                        touchSlop,
                                    )
                                ) {
                                    pendingSingleJob?.cancel()
                                    pendingSingleJob = null
                                    pendingSingle = null
                                    if (latestExpanded) {
                                        latestTogglePrecision()
                                    } else {
                                        val logicalX = if (isRtl) size.width - down.position.x
                                            else down.position.x
                                        val touchedHour = ElasticTimeAxis.hourAtX(
                                            logicalX.toDouble(), latestSelected, size.width / 2.0,
                                            null, compactDayPx, widthForHour(latestAnimation),
                                        )
                                        val touchedDay = floor(
                                            touchedHour / ElasticTimeAxis.HOURS_PER_DAY,
                                        ).toInt()
                                        val targetDay = touchedDay.takeIf { it in source.days.indices } ?: 0
                                        latestDailyDoubleTap(targetDay)
                                    }
                                } else if (!latestExpanded) {
                                    val logicalX = if (isRtl) size.width - down.position.x
                                        else down.position.x
                                    val tappedHour = ElasticTimeAxis.hourAtX(
                                        logicalX.toDouble(), gestureSelection, playhead,
                                        null, compactDayPx, widthForHour(latestAnimation),
                                    ).coerceIn(0.0, maxHour)
                                    val action: () -> Unit = { latestStartTapMotion(tappedHour) }
                                    pendingSingle?.invoke()
                                    pendingSingleJob?.cancel()
                                    pendingSingle = action
                                    pendingSingleJob = launch {
                                        delay(300L)
                                        if (pendingSingle === action) {
                                            pendingSingle = null
                                            pendingSingleJob = null
                                            doubleTapDetector.clear()
                                            action()
                                        }
                                    }
                                }
                            } else {
                                doubleTapDetector.clear()
                            }
                            finished = true
                        } else {
                            val x = change.position.x
                            val dx = (x - previousX).toDouble()
                            previousX = x
                            peakDistance = maxOf(peakDistance, abs(x - down.position.x))
                            if (peakDistance > touchSlop) {
                                dragging = true
                                doubleTapDetector.clear()
                            }
                            if (dragging && dx != 0.0) {
                                // Once hourly precision is active, keep its drag mapping fixed
                                // while the visual scale animation settles. Otherwise identical
                                // pointer deltas produce different time changes from frame to frame.
                                val scrubZoom = if (inPrecision) 1f else latestAnimation
                                val logicalDelta = if (isRtl) -dx else dx
                                val next = if (inPrecision) {
                                    val dayStart = FixedLocalDayAxis.fixtureDayStart(gestureSelection)
                                    val currentX = FixedLocalDayAxis.xForFixtureHour(
                                        gestureSelection, dayStart, size.width.toDouble(),
                                    )
                                    FixedLocalDayAxis.fixtureHourAtX(
                                        currentX + logicalDelta, dayStart, size.width.toDouble(), maxHour,
                                    )
                                } else {
                                    ElasticTimeAxis.scrub(
                                        gestureSelection, logicalDelta, null,
                                        compactDayPx, widthForHour(scrubZoom), maxHour,
                                    )
                                }
                                // Keep sub-hour movement so small pointer events accumulate;
                                // labels and ticks continue to use the nearest-hour convention.
                                gestureSelection = next
                                motionSelection = next
                                latestSetHour(next)
                            }
                            change.consume()
                        }
                    }
                    if (dragging) latestEnded(inPrecision)
                    }
                }
                }
            },
    ) {
        Canvas(
            Modifier.matchParentSize().graphicsLayer {
                val viewportWidth = size.width.toDouble()
                val dayStart = FixedLocalDayAxis.fixtureDayStart(selectedHour)
                val dailyPixelsPerHour = compactDayPx / 24.0
                val dayCenterLogical = viewportWidth / 2.0 + (dayStart + 12.0 - selectedHour) * dailyPixelsPerHour
                val dayCenter = if (isRtl) viewportWidth - dayCenterLogical else dayCenterLogical
                val transform = TimelineModeTransition.expandTouchedDay(
                    animation.toDouble(), viewportWidth, compactDayPx, dayCenter,
                )
                alpha = 1f - animation
                scaleX = transform.scaleX.toFloat()
                translationX = transform.translationX.toFloat()
            },
        ) {
        val animation = 0f
        val w = size.width
        val h = size.height
        val playhead = w / 2.0
        val zoom = animation
        // Precision mode changes the whole tape to an hourly scale. No single day
        // expands into a local focus window; the selected label carries the focus.
        val dayFocus: Int? = null
        val pixelPerHour = compactDayPx / 24.0 + (expandedPx - compactDayPx / 24.0) * zoom
        val stroke = 1.dp.toPx()
        val baseY = h * .60f - 5.dp.toPx() * zoom
        val weekdayLabelProgress = (zoom / .5f).coerceIn(0f, 1f)
        val weekdayLabelY = baseY - 17.dp.toPx() - 15.dp.toPx() * weekdayLabelProgress
        val selectedDayIndex = (if (zoom > .8f) focusDay else ElasticTimeAxis.dayIndex(selectedHour))
            .coerceIn(0, source.days.lastIndex)
        val hourlyWeekdayLabelVisible = zoom > .5f
        val selectedWeekday = source.days[selectedDayIndex].date.dayOfWeek.name.take(3)
        val focusedWeekdayPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = 15.dp.toPx()
            isFakeBoldText = true
        }
        val focusedWeekdayWidth = focusedWeekdayPaint.measureText(selectedWeekday)
        val focusedWeekdayLeft = playhead.toFloat() - focusedWeekdayWidth / 2f
        val focusedWeekdayRight = playhead.toFloat() + focusedWeekdayWidth / 2f

        drawRect(
            Brush.verticalGradient(
                0f to Color.Transparent,
                .28f to Color(0x22071628),
                1f to Color(0xB7081628),
            )
        )
        drawLine(Color(0x33D7EBF7), Offset(0f, baseY), Offset(w, baseY), stroke)

        fun mapHour(hour: Double): Float {
            val logicalX = ElasticTimeAxis.xForHour(
                hour, selectedHour, playhead, dayFocus, compactDayPx, pixelPerHour,
            )
            return (if (isRtl) w - logicalX else logicalX).toFloat()
        }
        val firstSampleTime = source.hours.first().time
        fun mapTime(time: LocalDateTime): Float {
            val hourOffset = Duration.between(firstSampleTime, time).toMillis() / 3_600_000.0
            return mapHour(hourOffset)
        }

        for (day in source.days.indices) {
            val startX = mapHour(day * 24.0)
            val dayNoon = source.days[day].date.atTime(12, 0)
            val dayLabelX = mapTime(dayNoon)
            if (startX >= -8f && startX <= w + 8f) {
                drawLine(Color(0xA6E0EDF6), Offset(startX, baseY - 9.dp.toPx()),
                    Offset(startX, baseY + 10.dp.toPx()), stroke)
            }
            if (dayLabelX >= -60f && dayLabelX <= w + 60f) {
                val text = source.days[day].date.dayOfWeek.name.take(3)
                val selectedDay = day == selectedDayIndex
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = android.graphics.Color.argb(
                        if (selectedDay) 245 else 175,
                        244, 250, 255,
                    )
                    textAlign = Paint.Align.CENTER
                    textSize = (if (selectedDay) 15.dp else 11.dp).toPx()
                    isFakeBoldText = selectedDay
                }
                val labelWidth = paint.measureText(text)
                val labelLeft = dayLabelX - labelWidth / 2f
                val labelRight = dayLabelX + labelWidth / 2f
                val overlapsFocusedWeekday = hourlyWeekdayLabelVisible &&
                    labelLeft < focusedWeekdayRight && labelRight > focusedWeekdayLeft
                if (!(hourlyWeekdayLabelVisible && selectedDay) && !overlapsFocusedWeekday) {
                    drawIntoCanvas { canvas ->
                        canvas.nativeCanvas.drawText(text, dayLabelX, weekdayLabelY, paint)
                    }
                }
                if (zoom < .5f) {
                    val dateText = source.days[day].date.dayOfMonth.toString()
                    val datePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = if (selectedDay) android.graphics.Color.rgb(255, 210, 126)
                            else android.graphics.Color.argb(
                                (220 * (1f - zoom * 2f)).roundToInt(),
                                244, 250, 255,
                            )
                        textAlign = Paint.Align.CENTER
                        textSize = 11.dp.toPx()
                    }
                    val dateMetrics = datePaint.fontMetrics
                    val dateBaseline = baseY - (dateMetrics.ascent + dateMetrics.descent) / 2f
                    drawIntoCanvas { canvas ->
                        canvas.nativeCanvas.drawText(dateText, dayLabelX, dateBaseline, datePaint)
                    }
                }
            }
        }
        // Draw over daily date glyphs so the axis appears to cross their center.
        if (zoom < .5f) {
            drawLine(Color(0x33D7EBF7), Offset(0f, baseY), Offset(w, baseY), stroke)
        }
        if (hourlyWeekdayLabelVisible) {
            drawIntoCanvas { canvas ->
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = android.graphics.Color.argb(245, 244, 250, 255)
                    textAlign = Paint.Align.CENTER
                    textSize = 15.dp.toPx()
                    isFakeBoldText = true
                }
                canvas.nativeCanvas.drawText(selectedWeekday, playhead.toFloat(), weekdayLabelY, paint)
            }
        }
        if (zoom > .01f) {
            // Keep the full fixture on one uniform hourly axis; only nearby marks render.
            val hourLabelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.argb((225 * zoom).roundToInt(), 238, 247, 255)
                textSize = 16.dp.toPx()
                textAlign = Paint.Align.CENTER
            }
            val hourLabelBounds = Rect()
            val hourLabelTop = baseY + 10.dp.toPx()
            for (hour in 0..source.lastIndex) {
                val sourceHour = source.hours[hour]
                val midpointTime = sourceHour.time.plusMinutes(30)
                val midpointX = mapTime(midpointTime)
                if (midpointX >= -30f && midpointX <= w + 30f) {
                    drawLine(Color.White.copy(alpha = zoom * .36f),
                        Offset(midpointX, baseY),
                        Offset(midpointX, baseY + 5.dp.toPx()), stroke)
                }
                val x = mapHour(hour.toDouble())
                if (x < -30f || x > w + 30f) continue
                val localHour = sourceHour.time.hour
                val isMajor = localHour % 3 == 0
                val alpha = (zoom * (if (isMajor) .82f else .48f)).coerceIn(0f, 1f)
                drawLine(Color.White.copy(alpha = alpha), Offset(x, baseY - if (isMajor) 8.dp.toPx() else 3.dp.toPx()),
                    Offset(x, baseY + if (isMajor) 9.dp.toPx() else 5.dp.toPx()), stroke)
                if (isMajor) {
                    val hourText = when (localHour) {
                        0 -> "12 AM"
                        12 -> "12 PM"
                        else -> (localHour % 12).toString()
                    }
                    hourLabelPaint.getTextBounds(hourText, 0, hourText.length, hourLabelBounds)
                    val labelWidth = hourLabelPaint.measureText(hourText)
                    val labelBaseline = hourLabelTop - hourLabelBounds.top
                    val labelBottom = labelBaseline + hourLabelBounds.bottom
                    val labelFits = x - stroke / 2f >= 0f && x + stroke / 2f <= w &&
                        x - labelWidth / 2f >= 0f && x + labelWidth / 2f <= w &&
                        hourLabelTop >= 0f && labelBottom <= h
                    if (labelFits) {
                        drawIntoCanvas { canvas ->
                            canvas.nativeCanvas.drawText(hourText, x, labelBaseline, hourLabelPaint)
                        }
                    }
                }
                if (zoom > .5f && midpointX in -6f..(w + 6f)) {
                    sourceHour.condition.timelineSymbol()?.let { symbol ->
                        drawWeatherSymbol(symbol, Offset(midpointX, baseY - 8.dp.toPx()), 24.dp.toPx())
                    }
                }
            }
            // Keep the chosen hour label on the fixed playhead and magnify it
            // against the regular neighboring three-hour labels.
            val selectedMoment = source.hours[selectedHour.roundToInt().coerceIn(0, source.lastIndex)].time
            val selectedTime = selectedMoment
                .format(java.time.format.DateTimeFormatter.ofPattern("h:mm a", java.util.Locale.US))
                .replace(":00 ", " ")
            drawIntoCanvas { canvas ->
                val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = android.graphics.Color.argb((245 * zoom).roundToInt(), 255, 226, 167)
                    textAlign = Paint.Align.CENTER
                    textSize = 13.dp.toPx()
                    isFakeBoldText = true
                }
                val focusedTimeBounds = Rect()
                paint.getTextBounds(selectedTime, 0, selectedTime.length, focusedTimeBounds)
                val focusedTimeBaseline = h - 2.dp.toPx() - focusedTimeBounds.bottom
                canvas.nativeCanvas.drawText(selectedTime, playhead.toFloat(), focusedTimeBaseline, paint)
            }
        }
        }
        Canvas(Modifier.matchParentSize().graphicsLayer { alpha = animation }) {
            drawFixedFixtureHourlyTimeline(
                source = source,
                selectedHour = selectedHour,
                markers = hourlyEventMarkers,
                rtl = isRtl,
                drawSelectedCue = !isTransitioning,
            )
        }
        if (isTransitioning) {
            Canvas(Modifier.matchParentSize()) {
                val w = size.width
                val h = size.height
                val dayStart = FixedLocalDayAxis.fixtureDayStart(selectedHour)
                val logicalTargetX = FixedLocalDayAxis.xForFixtureHour(selectedHour, dayStart, w.toDouble()).toFloat()
                val targetX = if (isRtl) w - logicalTargetX else logicalTargetX
                val selectorX = w / 2f + (targetX - w / 2f) * animation
                val badgeWidth = 66.dp.toPx()
                val badgeHeight = 19.dp.toPx()
                val badgeLeft = (selectorX - badgeWidth / 2f).coerceIn(0f, (w - badgeWidth).coerceAtLeast(0f))
                val badgeTop = h - badgeHeight - 1.dp.toPx()
                drawLine(
                    Color(0xFFFFD27E), Offset(selectorX, 25.dp.toPx()),
                    Offset(selectorX, badgeTop - 2.dp.toPx()), 1.5.dp.toPx(),
                )
                val selectedTime = FixedLocalDayAxis.fixtureDateTimeAtHour(
                    selectedHour.coerceIn(0.0, source.lastIndex.toDouble()), source.hours.first().time,
                ).format(
                    DateTimeFormatter.ofPattern("h:mm a", Locale.US),
                ).replace(":00 ", " ")
                drawIntoCanvas { canvas ->
                    val native = canvas.nativeCanvas
                    val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = android.graphics.Color.argb(232, 26, 42, 57)
                    }
                    val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = android.graphics.Color.rgb(255, 240, 201)
                        textAlign = Paint.Align.CENTER
                        textSize = 10.dp.toPx()
                        isFakeBoldText = true
                    }
                    native.drawRoundRect(
                        badgeLeft, badgeTop, badgeLeft + badgeWidth, badgeTop + badgeHeight,
                        9.dp.toPx(), 9.dp.toPx(), badgePaint,
                    )
                    native.drawText(selectedTime, badgeLeft + badgeWidth / 2f, badgeTop + 13.dp.toPx(), textPaint)
                }
            }
        }
    }
}

private fun DrawScope.drawFixedFixtureHourlyTimeline(
    source: ForecastSource,
    selectedHour: Double,
    markers: List<HourlyWeatherMarker<LocalDateTime, PresentedCondition>>,
    rtl: Boolean,
    drawSelectedCue: Boolean = true,
) {
    val w = size.width
    val h = size.height
    val dayIndex = ElasticTimeAxis.dayIndex(selectedHour).coerceIn(0, source.days.lastIndex)
    val dayStart = dayIndex * 24.0
    val date = source.days[dayIndex].date
    val railY = 61.dp.toPx()
    val stroke = 1.dp.toPx()
    val screenX: (Double) -> Float = { logical -> (if (rtl) w - logical else logical).toFloat() }
    val xForHour: (Double) -> Float = { hour ->
        screenX(FixedLocalDayAxis.xForFixtureHour(hour, dayStart, w.toDouble()))
    }

    drawRect(
        Brush.verticalGradient(
            0f to Color.Transparent,
            .28f to Color(0x22071628),
            1f to Color(0xB7081628),
        ),
    )
    drawLine(Color(0x4DD7EBF7), Offset(0f, railY), Offset(w, railY), stroke)
    drawLine(Color(0x9AD7EBF7), Offset(screenX(0.0), railY - 10.dp.toPx()),
        Offset(screenX(0.0), railY + 9.dp.toPx()), stroke)
    drawLine(Color(0x9AD7EBF7), Offset(screenX(w.toDouble()), railY - 10.dp.toPx()),
        Offset(screenX(w.toDouble()), railY + 9.dp.toPx()), stroke)

    val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.rgb(244, 250, 255)
        textAlign = Paint.Align.CENTER
        textSize = 13.dp.toPx()
        isFakeBoldText = true
    }
    drawIntoCanvas { canvas ->
        canvas.nativeCanvas.drawText(
            date.format(DateTimeFormatter.ofPattern("EEEE, MMM d", Locale.US)).uppercase(Locale.US),
            w / 2f, 15.dp.toPx(), headerPaint,
        )
    }

    val hourPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.argb(225, 238, 247, 255)
        textAlign = Paint.Align.CENTER
        textSize = 10.dp.toPx()
    }
    for (hour in 0..23) {
        val x = xForHour(dayStart + hour)
        val major = hour % 3 == 0
        drawLine(
            Color.White.copy(alpha = if (major) .78f else .42f),
            Offset(x, railY - if (major) 8.dp.toPx() else 3.dp.toPx()),
            Offset(x, railY + if (major) 8.dp.toPx() else 4.dp.toPx()),
            stroke,
        )
        if (major) {
            val label = when (hour) {
                0 -> "12 AM"
                12 -> "12 PM"
                else -> "${hour % 12} ${if (hour < 12) "AM" else "PM"}"
            }
            val labelWidth = hourPaint.measureText(label)
            if (x - labelWidth / 2f >= 0f && x + labelWidth / 2f <= w) {
                drawIntoCanvas { canvas -> canvas.nativeCanvas.drawText(label, x, railY + 19.dp.toPx(), hourPaint) }
            }
        }
    }

    markers.asSequence()
        .filter { it.time.toLocalDate() == date }
        .forEachIndexed { index, marker ->
            val hourOffset = marker.time.toLocalTime().toSecondOfDay() / 3600.0
            val x = xForHour(dayStart + hourOffset)
            val centerY = (34 + (index % 2) * 14).dp.toPx()
            drawFixedDayWeatherMarker(x, centerY, railY, marker.symbolId, 14.dp.toPx(), stroke)
        }

    if (drawSelectedCue) {
        val selectedX = xForHour(selectedHour)
        val badgeWidth = 66.dp.toPx()
        val badgeHeight = 19.dp.toPx()
        val badgeLeft = (selectedX - badgeWidth / 2f).coerceIn(0f, (w - badgeWidth).coerceAtLeast(0f))
        val badgeTop = h - badgeHeight - 1.dp.toPx()
        drawLine(Color(0xFFFFD27E), Offset(selectedX, 25.dp.toPx()), Offset(selectedX, badgeTop - 2.dp.toPx()), 1.5.dp.toPx())
        val selectedTime = FixedLocalDayAxis.fixtureDateTimeAtHour(
            selectedHour.coerceIn(0.0, source.lastIndex.toDouble()), source.hours.first().time,
        ).format(DateTimeFormatter.ofPattern("h:mm a", Locale.US))
            .replace(":00 ", " ")
        drawIntoCanvas { canvas ->
            val native = canvas.nativeCanvas
            val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.argb(232, 26, 42, 57)
            }
            val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.rgb(255, 240, 201)
                textAlign = Paint.Align.CENTER
                textSize = 10.dp.toPx()
                isFakeBoldText = true
            }
            native.drawRoundRect(
                badgeLeft, badgeTop, badgeLeft + badgeWidth, badgeTop + badgeHeight,
                9.dp.toPx(), 9.dp.toPx(), badgePaint,
            )
            native.drawText(selectedTime, badgeLeft + badgeWidth / 2f, badgeTop + 13.dp.toPx(), textPaint)
        }
    }
}

private val timelineSymbolsByCondition = mapOf(
    PresentedCondition.CLEAR to WeatherSymbolId.SUNNY,
    PresentedCondition.PARTLY_CLOUDY to WeatherSymbolId.PARTLY_SUNNY_CLOUDY,
    PresentedCondition.CLOUDY to WeatherSymbolId.CLOUDY_OVERCAST,
    PresentedCondition.RAIN to WeatherSymbolId.RAIN,
    PresentedCondition.SNOW to WeatherSymbolId.SNOW,
    PresentedCondition.STORM to WeatherSymbolId.THUNDERSTORM,
)

private fun PresentedCondition.timelineSymbol(): WeatherSymbolId? = timelineSymbolsByCondition[this]
