package com.oxygen.weather.timeline.presentation

import com.oxygen.weather.timeline.data.PrecipitationAmount
import com.oxygen.weather.timeline.data.SkyCondition
import com.oxygen.weather.timeline.data.catalog.ActiveCatalogSelection
import com.oxygen.weather.timeline.data.catalog.CatalogActivationState
import com.oxygen.weather.timeline.data.catalog.CanonicalCatalog
import com.oxygen.weather.timeline.data.catalog.CanonicalWeatherFacts
import com.oxygen.weather.timeline.data.catalog.CatalogField
import com.oxygen.weather.timeline.data.catalog.CatalogWindow
import com.oxygen.weather.timeline.data.catalog.CatalogWindowResult
import com.oxygen.weather.timeline.data.catalog.ExpectedFieldSupport
import com.oxygen.weather.timeline.data.catalog.WeatherCondition
import com.oxygen.weather.timeline.data.catalog.WeatherEventId
import com.oxygen.weather.timeline.presentation.symbol.WeatherSymbolId
import com.oxygen.weather.timeline.presentation.atmosphere.AtmospherePreview
import com.oxygen.weather.timeline.presentation.atmosphere.DepictionKind
import com.oxygen.weather.timeline.presentation.atmosphere.EffectsLevel
import com.oxygen.weather.timeline.presentation.atmosphere.EnvironmentId
import com.oxygen.weather.timeline.presentation.atmosphere.PrecipitationKind
import com.oxygen.weather.timeline.presentation.atmosphere.PreviewEffectStrengths
import com.oxygen.weather.timeline.presentation.atmosphere.SceneVisualState
import com.oxygen.weather.timeline.presentation.scene.CityPrecipitation
import com.oxygen.weather.timeline.presentation.scene.FirstCityComposition
import com.oxygen.weather.timeline.presentation.scene.FirstCityTheme
import com.oxygen.weather.timeline.presentation.scene.SceneEvidence
import com.oxygen.weather.timeline.presentation.scene.RepresentativeCell
import com.oxygen.weather.timeline.presentation.scene.SceneReading
import com.oxygen.weather.timeline.presentation.scene.SemanticSceneGenerator
import com.oxygen.weather.timeline.presentation.scene.SemanticScenePlan
import com.oxygen.weather.timeline.presentation.scene.representativeCellForExpectedPoint
import java.time.Duration
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.roundToInt

data class CatalogHourView(
    val instant: Instant,
    val label: String,
    val details: String,
    val weatherSymbolId: WeatherSymbolId? = null,
)
data class CatalogDayView(
    val date: LocalDate,
    val overviewInstant: Instant,
    val label: String,
    val details: String,
    val hours: List<CatalogHourView>,
    val high: String? = null,
    val weatherSymbolId: WeatherSymbolId? = null,
    val hourlyEventMarkers: List<HourlyWeatherMarker<Instant, WeatherEventId>> = emptyList(),
)

private data class SupportedFieldPoint(
    val expectedSlot: Instant,
    val representativeCell: RepresentativeCell?,
    val fact: CanonicalWeatherFacts?,
)

/** Select a field's own supported point cell without borrowing another field's support. */
internal fun supportedPointFactAt(
    window: CatalogWindow,
    selected: Instant,
    field: CatalogField,
): CanonicalWeatherFacts? {
    val day = window.days.firstOrNull { selected >= it.localStart && selected < it.localEnd } ?: return null
    val expected = (day.expectedFieldSupport()[field] as? ExpectedFieldSupport.Points)
        ?.instants?.sorted() ?: return null
    val points = expected.mapIndexed { index, slot ->
        val fact = day.facts.firstOrNull { it.validTime == slot }
            ?.takeIf { it.supportsValue(field) }
        SupportedFieldPoint(
            expectedSlot = slot,
            representativeCell = representativeCellForExpectedPoint(
                day, expected, index, window.startInclusive, window.endExclusive,
                directlySupplied = fact != null,
            ),
            fact = fact,
        )
    }
    val point = points.firstOrNull { it.expectedSlot == selected }
        ?: points.firstOrNull { candidate ->
            candidate.representativeCell?.endExclusive == selected && points.any {
                it.representativeCell?.startInclusive == selected
            }
        }
        ?: points.firstOrNull { candidate ->
            candidate.representativeCell?.let { selected >= it.startInclusive && selected < it.endExclusive } == true
        }
    return point?.fact
}

private fun CanonicalWeatherFacts.supportsValue(field: CatalogField): Boolean = when (field) {
    CatalogField.CONDITIONS -> conditions.isNotEmpty()
    CatalogField.PHENOMENA -> phenomena.isNotEmpty()
    CatalogField.TEMPERATURE_C -> temperatureC != null
    CatalogField.APPARENT_TEMPERATURE_C -> apparentTemperatureC != null
    CatalogField.PRECIPITATION_PROBABILITY_PERCENT -> precipitationProbabilityPercent != null
    CatalogField.THUNDERSTORM_PROBABILITY_PERCENT -> thunderstormProbabilityPercent != null
    CatalogField.RELATIVE_HUMIDITY_PERCENT -> relativeHumidityPercent != null
    CatalogField.CLOUD_COVER_PERCENT -> cloudCoverPercent != null
    CatalogField.WIND_SPEED_KPH -> windSpeedKph != null
    CatalogField.WIND_GUST_KPH -> windGustKph != null
    CatalogField.WIND_DIRECTION_DEGREES -> windDirectionDegrees != null
    CatalogField.RAIN_AMOUNT_MILLIMETERS -> rainAmountMillimeters != null
    CatalogField.TOTAL_PRECIPITATION_MILLIMETERS -> totalPrecipitationMillimeters != null
    CatalogField.PRECIPITATION_RATE -> precipitationRate != null
    CatalogField.SNOWFALL_CENTIMETERS -> snowfallCentimeters != null
    CatalogField.SNOW_DEPTH_CENTIMETERS -> snowDepthCentimeters != null
    CatalogField.SURFACE_PRESSURE_HPA -> surfacePressureHpa != null
    CatalogField.MEAN_SEA_LEVEL_PRESSURE_HPA -> meanSeaLevelPressureHpa != null
    CatalogField.VISIBILITY_KM -> visibilityKm != null
}

/** Project only exact expected condition samples; missing values and long support gaps restart events. */
internal fun catalogHourlyWeatherChangeMarkers(
    catalog: CanonicalCatalog,
    window: CatalogWindow,
    date: LocalDate,
): List<HourlyWeatherMarker<Instant, WeatherEventId>> {
    val day = window.days.firstOrNull { it.date == date } ?: return emptyList()
    val expected = (day.expectedFieldSupport()[CatalogField.CONDITIONS] as? ExpectedFieldSupport.Points)
        ?.instants?.sorted().orEmpty()
    if (expected.isEmpty()) return emptyList()

    var previousExpected: Instant? = null
    val candidates = expected.map { instant ->
        val previous = previousExpected
        previousExpected = instant
        val fact = supportedPointFactAt(window, instant, CatalogField.CONDITIONS)
        val event = fact?.let {
            CanonicalForecastProjection.project(
                catalog,
                window,
                instant,
                ForecastDisplayUnits.IMPERIAL,
                SelectedEventEvidence(it, instant, carried = false),
            ).selectedEvent
        }
        HourlyWeatherCandidate(
            time = instant,
            eventIdentity = event?.eventId,
            symbolId = event?.symbolId,
            startsNewSequence = previous != null && Duration.between(previous, instant) > Duration.ofHours(1),
        )
    }
    return hourlyWeatherChangeMarkers(candidates)
}

enum class SelectedTemperatureAvailability { SUPPORTED, UNAVAILABLE }

/** One authoritative selected time paired with its independent temperature sample evidence. */
data class SelectedTemperatureBinding(
    val selectedInstant: Instant,
    val availability: SelectedTemperatureAvailability,
    val measurement: PresentedMeasurement?,
    val sourceValidTime: Instant?,
) {
    init {
        require((measurement == null) == (sourceValidTime == null))
        require((availability == SelectedTemperatureAvailability.SUPPORTED) == (measurement != null))
    }
}

/** Values and labels that may cross into Compose. No catalog recording or source fact is exposed. */
data class CatalogTimelineView(
    val generation: Long,
    val selectedInstant: Instant,
    val interval: SupportedTimeInterval,
    val zone: ZoneId,
    val days: List<CatalogDayView>,
    val heading: String,
    val selectedTimeLabel: String,
    val factTimeLabel: String?,
    val conditionSourceDisclosure: String? = null,
    val sourceTimeDisclosure: String? = null,
    val temperature: String?,
    val apparentTemperature: String? = null,
    val humidity: String? = null,
    val condition: String?,
    val weatherSymbolId: WeatherSymbolId? = null,
    val weatherSymbolName: String? = null,
    val high: String?,
    val low: String?,
    val precipitationChance: String?,
    val precipitationFact: String?,
    val wind: String?,
    val windDirectionDegrees: Double?,
    val meaning: String,
    val source: String,
    val product: String,
    val selectedLocationName: String?,
    val selectedLocationDisplayLabel: String? = selectedLocationName,
    val selectedLocationPopulation: Int? = null,
    val status: String,
    val scene: SceneVisualState?,
    val localHour: Double,
    val loading: Boolean,
    val error: String?,
    val conditionEventSourceTime: Instant? = null,
    /** Null only for source-compatible manually constructed views outside the catalog presenter. */
    val selectedTemperatureBinding: SelectedTemperatureBinding? = null,
    val precipitationChancePercent: Double? = null,
)

/** Facts and the single catalog composition share the authoritative selected instant. */
data class CatalogTimelineScenePresentation(
    val timeline: CatalogTimelineView,
    val reading: SceneReading,
    val composition: FirstCityComposition,
    val diagnostics: CatalogDiagnosticPresentation,
)

/** Typed, read-only values for the optional variant-provided diagnostic overlay. */
data class CatalogDiagnosticPresentation(
    val catalog: List<String>,
    val selection: List<String>,
    val missingFields: List<String>,
    val symbolId: WeatherSymbolId? = null,
    val symbolName: String? = null,
    val sourceCode: Int? = null,
    val eventSourceTime: Instant? = null,
)

/** Construct once per published dataset; selected projections remain cheap during scrubbing. */
class CatalogTimelinePresenter(val selection: ActiveCatalogSelection) {
    private val active = selection
    private val catalog = active.recording.catalog
    private val window: CatalogWindow = (CatalogWindow.create(
        catalog, active.recording.expectedSupport,
        dailyExpectedSupport = active.recording.dailyExpectedSupport,
    ) as CatalogWindowResult.Success).window
    private val zone = window.zoneId
    private val interval = SupportedTimeInterval(window.startInclusive, window.endExclusive.minusNanos(1))
    private val scenePlan: SemanticScenePlan = SemanticSceneGenerator.generate(
        catalog, window, window.startInclusive, window.endExclusive,
    )
    private val dateFormat = DateTimeFormatter.ofPattern("EEE, MMM d", Locale.US)
    private val timeFormat = DateTimeFormatter.ofPattern("h:mm a z", Locale.US)
    private val selectedTimeFormat = DateTimeFormatter.ofPattern("h:mm:ss a z", Locale.US)
    private val updateFormat = DateTimeFormatter.ofPattern("MMM d, h:mm a z", Locale.US)
    private val diagnosticTimeFormat = DateTimeFormatter.ofPattern("MMM d, h:mm:ss a z", Locale.US)
    private val diagnosticSupportTimeFormat = DateTimeFormatter.ofPattern("h:mm a", Locale.US)
    private val hoursByDate = ConcurrentHashMap<LocalDate, List<CatalogHourView>>()
    private val eventMarkersByDate = ConcurrentHashMap<LocalDate, List<HourlyWeatherMarker<Instant, WeatherEventId>>>()
    private val days = window.days.map { day ->
        val anchor = interval.clamp(InstantTimeAxis.dailyOverviewAnchor(day.date, zone))
        val overviewFact = day.facts.firstOrNull { anchor >= it.validTime && anchor < it.validTime.plusSeconds(3600) }
        val overview = CanonicalForecastProjection.project(
            catalog, window, anchor, ForecastDisplayUnits.IMPERIAL,
            overviewFact?.let { SelectedEventEvidence(it, it.validTime, carried = false) },
        )
        CatalogDayView(
            date = day.date,
            overviewInstant = anchor,
            weatherSymbolId = overview.selectedEvent?.symbolId,
            high = overview.dailyHigh.displayTemperature?.displayValue?.rounded()?.let { "$it°" },
            label = "${day.date.format(dateFormat)}, ${overview.meaning.label()}",
            details = buildString {
                append("Coverage ${day.dayCoverage.name.lowercase(Locale.US)}")
                overview.factSample?.let { append("; sample ${formatTime(it.validTime)}") }
                append("; temperature ${overview.factSample?.temperature?.displayValue?.rounded()?.let { "$it degrees Fahrenheit" } ?: "unavailable"}")
                append("; high ${overview.dailyHigh.displayTemperature?.displayValue?.rounded()?.let { "$it degrees Fahrenheit" } ?: "unavailable"}")
                append("; low ${overview.dailyLow.displayTemperature?.displayValue?.rounded()?.let { "$it degrees Fahrenheit" } ?: "unavailable"}")
            },
            hours = emptyList(),
        )
    }

    fun view(state: CatalogActivationState): CatalogTimelineView {
        val selected = selectedInstant(state)
        val reading = scenePlan.evaluate(selected)
        val composition = FirstCityTheme.compose(reading, zone)
        return view(state, selected, reading, composition)
    }

    fun scenePresentation(state: CatalogActivationState): CatalogTimelineScenePresentation {
        val selected = selectedInstant(state)
        val reading = scenePlan.evaluate(selected)
        val composition = FirstCityTheme.compose(reading, zone)
        val timeline = view(state, selected, reading, composition)
        val diagnostics = diagnostics(state, selected, timeline)
        return CatalogTimelineScenePresentation(
            timeline = timeline,
            reading = reading,
            composition = composition,
            diagnostics = diagnostics,
        )
    }

    private fun diagnostics(state: CatalogActivationState, selected: Instant, timeline: CatalogTimelineView): CatalogDiagnosticPresentation {
        val eventSource = timeline.conditionEventSourceTime?.let { time ->
            window.days.firstOrNull { selected.atZone(zone).toLocalDate() == it.date }
                ?.facts?.firstOrNull { it.validTime == time }
        }
        val projected = CanonicalForecastProjection.project(catalog, window, selected, ForecastDisplayUnits.IMPERIAL,
            SelectedEventEvidence(eventSource, eventSource?.validTime, carried = false))
        val sample = projected.factSample
        val product = projected.productSegment
        val provenance = projected.provenance
        val catalogLines = listOf(
            "Origin: ${active.origin.name}",
            "Product: ${product?.productId ?: provenance.productId ?: "unavailable"}",
            "Source: ${product?.sourceId ?: provenance.sourceId ?: "unavailable"}",
            "Delivery: ${active.delivery.name}",
            "Freshness: ${active.freshness?.name ?: "unavailable"}",
            "Loading: ${state.loading}",
            "Refresh status: ${state.refreshStatus?.name ?: "unavailable"}",
            "Error: ${state.lastError ?: "unavailable"}",
        )
        val day = sample?.let { candidate -> window.days.firstOrNull { it.date == candidate.validTime.atZone(zone).toLocalDate() } }
        val matched = if (sample == null || day == null) emptyList() else day.expectedFieldSupport()
            .mapNotNull { (field, support) ->
                when (support) {
                    is ExpectedFieldSupport.Points -> if (sample.validTime in support.instants)
                        field to "${field.name} point ${sample.validTime}" else null
                    is ExpectedFieldSupport.Intervals -> {
                        val interval = sampleInterval(sample.facts, field)
                        if (interval != null && interval in support.intervals && interval.end == sample.validTime)
                            field to "${field.diagnosticLabel()} ${diagnosticSupportTime(interval.start)}–${diagnosticSupportTime(interval.end)}" else null
                    }
                }
            }
        val pointFields = matched.filter { " point " in it.second }.map { it.first.diagnosticLabel() }
        val intervalSupport = matched.filter { it.second.contains("–") }.map { it.second }
        val selectionLines = listOf(
            "Selected ${diagnosticTime(selected)} · sample ${sample?.validTime?.let(::diagnosticTime) ?: "unavailable"}",
            if (pointFields.isEmpty()) "Point support: unavailable" else
                "Point fields @ ${sample?.validTime?.let(::diagnosticSupportTime)} · ${pointFields.joinToString()}",
            if (intervalSupport.isEmpty()) "Interval support: unavailable" else "Intervals: ${intervalSupport.joinToString("; ")}",
        )
        val missing = matched.mapNotNull { (field, _) ->
            if (sample?.facts?.supportsValue(field) == false) field.diagnosticLabel() else null
        }.let { fields -> when { sample == null -> listOf("unavailable"); fields.isEmpty() -> listOf("none"); else -> fields } }
        return CatalogDiagnosticPresentation(catalogLines, selectionLines, missing,
            timeline.weatherSymbolId, timeline.weatherSymbolName,
            projected.selectedEvent?.sourceCode ?: eventSource?.sourceWeatherCode ?: sample?.facts?.sourceWeatherCode,
            eventSource?.validTime)
    }

    private fun sampleInterval(facts: com.oxygen.weather.timeline.data.catalog.CanonicalWeatherFacts, field: CatalogField) = when (field) {
        CatalogField.RAIN_AMOUNT_MILLIMETERS -> facts.rainAmountMillimeters?.interval
        CatalogField.TOTAL_PRECIPITATION_MILLIMETERS -> facts.totalPrecipitationMillimeters?.interval
        CatalogField.SNOWFALL_CENTIMETERS -> facts.snowfallCentimeters?.interval
        else -> null
    }

    private fun pointFactAt(selected: Instant, field: CatalogField): CanonicalWeatherFacts? {
        return supportedPointFactAt(window, selected, field)
    }

    private fun selectedInstant(state: CatalogActivationState): Instant =
        interval.clamp(checkNotNull(state.active).selectedInstant)

    private fun view(
        state: CatalogActivationState,
        selected: Instant,
        reading: SceneReading,
        composition: FirstCityComposition,
    ): CatalogTimelineView {
        val selectedDate = selected.atZone(zone).toLocalDate()
        val selectedDay = window.days.firstOrNull { it.date == selectedDate }
        val visibleDays = days.map { day ->
            val dayDistance = kotlin.math.abs(java.time.temporal.ChronoUnit.DAYS.between(selectedDate, day.date))
            if (dayDistance <= 1L) {
                day.copy(
                    hours = selectedDayHours(day.date),
                    hourlyEventMarkers = selectedDayEventMarkers(day.date),
                )
            } else day
        }
        val conditionEvidence = reading.conditions
        val eventSourceTime = conditionEvidence?.takeIf {
            it.evidence == SceneEvidence.SUPPLIED || it.evidence == SceneEvidence.EXPECTED_MISSING
        }?.sourceValidTime
        val conditionSourceFact = eventSourceTime?.let { time ->
            window.days.firstOrNull { selected.atZone(zone).toLocalDate() == it.date }
                ?.facts?.firstOrNull { it.validTime == time }
        }
        val sourceFact = conditionSourceFact?.takeIf { it.events.isNotEmpty() }
            ?: window.typedEventFactAt(selected) ?: conditionSourceFact
        val projected = CanonicalForecastProjection.project(catalog, window, selected, ForecastDisplayUnits.IMPERIAL,
            SelectedEventEvidence(sourceFact, sourceFact?.validTime,
                sourceFact === conditionSourceFact && conditionEvidence?.evidence == SceneEvidence.EXPECTED_MISSING))
        val conditionPoint = reading.conditions
        // Preserve the catalog text label selection exactly; scene category priorities are separate.
        val supportedCondition = conditionPoint?.value
            ?.takeIf { it.size == 1 }
            ?.single()
            ?.takeIf { it in DISPLAY_CONDITIONS }
        val carried = conditionPoint?.takeIf { it.evidence == SceneEvidence.EXPECTED_MISSING &&
            it.value != null && it.sourceValidTime != null }
        val temperatureFact = pointFactAt(selected, CatalogField.TEMPERATURE_C)
        val apparentTemperatureFact = pointFactAt(selected, CatalogField.APPARENT_TEMPERATURE_C)
        val humidityFact = pointFactAt(selected, CatalogField.RELATIVE_HUMIDITY_PERCENT)
        val windSpeedFact = pointFactAt(selected, CatalogField.WIND_SPEED_KPH)
        val windDirectionFact = pointFactAt(selected, CatalogField.WIND_DIRECTION_DEGREES)
        val temperatureBinding = temperatureFact?.let { source ->
            val measurement = requireNotNull(
                CanonicalForecastProjection.project(
                    catalog, window, source.validTime, ForecastDisplayUnits.IMPERIAL,
                ).factSample?.temperature,
            )
            SelectedTemperatureBinding(
                selectedInstant = selected,
                availability = SelectedTemperatureAvailability.SUPPORTED,
                measurement = measurement,
                sourceValidTime = source.validTime,
            )
        } ?: SelectedTemperatureBinding(
            selectedInstant = selected,
            availability = SelectedTemperatureAvailability.UNAVAILABLE,
            measurement = null,
            sourceValidTime = null,
        )
        val windPresentation = windSpeedFact?.let { source ->
            CanonicalForecastProjection.project(
                catalog, window, source.validTime, ForecastDisplayUnits.IMPERIAL,
            ).factSample
        }
        val apparentTemperaturePresentation = apparentTemperatureFact?.let { source ->
            CanonicalForecastProjection.project(
                catalog, window, source.validTime, ForecastDisplayUnits.IMPERIAL,
            ).factSample
        }
        val local = selected.atZone(zone)
        val sourceId = projected.productSegment?.sourceId ?: projected.provenance.sourceId ?: "Source unavailable"
        val status = buildString {
            append(active.origin.name.lowercase(Locale.US))
            append(" · ${active.delivery.name.lowercase(Locale.US)}")
            active.freshness?.let { append(" · ${it.name.lowercase(Locale.US)}") }
            active.storedAt?.let { append(" · saved ${formatTime(it)}") }
            (projected.productSegment?.issuedAt ?: projected.provenance.issuedAt)?.let {
                append(" · issued ${it.atZone(zone).format(updateFormat)}")
            }
            if (state.loading) append(" · updating")
            state.refreshStatus?.takeIf { it in setOf(
                com.oxygen.weather.timeline.data.catalog.CatalogRefreshStatus.NO_DATA,
                com.oxygen.weather.timeline.data.catalog.CatalogRefreshStatus.INVALID_REQUEST,
                com.oxygen.weather.timeline.data.catalog.CatalogRefreshStatus.TRANSPORT_FAILURE,
                com.oxygen.weather.timeline.data.catalog.CatalogRefreshStatus.INCOMPLETE_DATA,
            ) }?.let { append(" · refresh ${it.name.lowercase(Locale.US).replace('_', ' ')}") }
        }
        val conditionSourceDisclosure = carried?.let {
            "Condition from ${formatTime(requireNotNull(it.sourceValidTime))}; selected hour unavailable"
        }
        val pointSources = buildList {
            conditionPoint?.takeIf { it.evidence == SceneEvidence.SUPPLIED }
                ?.sourceValidTime?.let { add("Scene" to it) }
            projected.selectedEvent?.takeIf { !it.carried }?.sourceTime?.let { add("Condition event" to it) }
            temperatureFact?.let { add("Temperature" to it.validTime) }
            apparentTemperatureFact?.let { add("Apparent temperature" to it.validTime) }
            humidityFact?.let { add("Humidity" to it.validTime) }
            reading.precipitationChancePercent?.takeIf { it.evidence == SceneEvidence.PROBABILITY_ONLY }
                ?.sourceValidTime?.let { add("Chance" to it) }
            windSpeedFact?.let { add("Wind speed" to it.validTime) }
            windDirectionFact?.let { add("Wind direction" to it.validTime) }
        }.distinct()
        val selectedSourceLabel = selected.atZone(zone).format(DateTimeFormatter.ofPattern("h:mm a z", Locale.US))
        val differingPointSources = pointSources.filter { (_, sourceTime) ->
            formatTime(sourceTime) != selectedSourceLabel
        }
        val sourceTimeDisclosure = differingPointSources.takeIf { it.isNotEmpty() }?.let { sources ->
            sources.groupBy { it.second }
                .entries
                .sortedBy { it.key }
                .joinToString(" · ") { (sourceTime, fields) ->
                    "${fields.joinToString(", ") { it.first }} from ${formatTime(sourceTime)}"
                } + " · selected $selectedSourceLabel"
        }
        val sourceFactTime = pointSources.firstOrNull()?.second
        return CatalogTimelineView(
            generation = active.viewGeneration,
            selectedInstant = selected,
            interval = interval,
            zone = zone,
            days = visibleDays,
            heading = projected.selectedDate.format(dateFormat).uppercase(Locale.US),
            selectedTimeLabel = selected.atZone(zone).format(selectedTimeFormat),
            factTimeLabel = conditionSourceDisclosure ?: sourceFactTime?.let(::formatTime),
            conditionSourceDisclosure = conditionSourceDisclosure,
            sourceTimeDisclosure = sourceTimeDisclosure,
            temperature = temperatureBinding.measurement?.let { "${it.displayValue.rounded()}°" },
            apparentTemperature = apparentTemperaturePresentation?.apparentTemperature?.let { "${it.displayValue.rounded()}°" },
            humidity = humidityFact?.relativeHumidityPercent?.let { "${it.rounded()}%" },
            condition = projected.selectedEvent?.accessibleName
                ?: if (sourceFact?.sourceWeatherCode != null) null else
                    supportedCondition?.name?.lowercase(Locale.US)?.replace('_', ' ')
                        ?: conditionLabel(conditionSourceFact?.conditions)
                            .takeIf { conditionPoint?.evidence == SceneEvidence.SUPPLIED },
            weatherSymbolId = projected.selectedEvent?.symbolId,
            weatherSymbolName = projected.selectedEvent?.accessibleName,
            high = projected.dailyHigh.displayTemperature?.let { "${it.displayValue.rounded()}°" },
            low = projected.dailyLow.displayTemperature?.let { "${it.displayValue.rounded()}°" },
            precipitationChance = reading.precipitationChancePercent
                ?.takeIf { it.evidence == SceneEvidence.PROBABILITY_ONLY }
                ?.value?.let { "${it.rounded()}%" },
            precipitationChancePercent = reading.precipitationChancePercent
                ?.takeIf { it.evidence == SceneEvidence.PROBABILITY_ONLY }
                ?.value,
            precipitationFact = buildList {
                reading.rainAmount?.takeIf { it.evidence == SceneEvidence.SUPPLIED }?.let {
                    add("Rain ${it.value?.valueMillimeters} mm · ${formatTime(it.sourceBounds.start)}–${formatTime(it.sourceBounds.end)}")
                }
                reading.snowfall?.takeIf { it.evidence == SceneEvidence.SUPPLIED }?.let {
                    add("Snowfall ${it.value?.valueCentimeters} cm · ${formatTime(it.sourceBounds.start)}–${formatTime(it.sourceBounds.end)}")
                }
                reading.totalPrecipitation?.takeIf { it.evidence == SceneEvidence.SUPPLIED }?.let {
                    add("Total precipitation ${it.value?.valueMillimeters} mm · ${formatTime(it.sourceBounds.start)}–${formatTime(it.sourceBounds.end)}")
                }
                reading.precipitationRate?.takeIf { it.evidence == SceneEvidence.SUPPLIED }?.let {
                    val rate = requireNotNull(it.value)
                    add("Rate ${rate.valueMillimetersPerHour} mm/h" + (rate.meanInterval?.let { bounds ->
                        " · ${formatTime(bounds.start)}–${formatTime(bounds.end)}" } ?: " · ${formatTime(it.expectedSlot)}"))
                }
            }.takeIf { it.isNotEmpty() }?.joinToString("\n"),
            wind = windPresentation?.windSpeed?.let { "${it.displayValue.rounded()} ${it.displayUnit}" },
            windDirectionDegrees = windDirectionFact?.windDirectionDegrees,
            meaning = projected.meaning.label(),
            source = sourceId,
            product = projected.productSegment?.productId ?: projected.provenance.productId ?: "Product unavailable",
            selectedLocationName = state.selectedLocationName,
            selectedLocationDisplayLabel = state.selectedLocationDisplayLabel ?: state.selectedLocationName,
            selectedLocationPopulation = state.selectedLocationPopulation,
            status = status,
            scene = composition.compatibilitySceneState(reading),
            localHour = local.hour + local.minute / 60.0,
            loading = state.loading,
            error = state.lastError,
            conditionEventSourceTime = projected.selectedEvent?.sourceTime,
            selectedTemperatureBinding = temperatureBinding,
        )
    }

    /** Keep the selected and adjacent timeline days ready; farther hourly projections are created on demand. */
    private fun selectedDayHours(date: LocalDate): List<CatalogHourView> = hoursByDate.computeIfAbsent(date) {
        val day = window.days.firstOrNull { it.date == date } ?: return@computeIfAbsent emptyList()
        day.facts.asSequence().filter { it.validTime >= day.localStart && it.validTime < day.localEnd }
            .distinctBy { it.validTime }.sortedBy { it.validTime }.map { fact ->
                val projected = CanonicalForecastProjection.project(
                    catalog, window, fact.validTime, ForecastDisplayUnits.IMPERIAL,
                    SelectedEventEvidence(fact, fact.validTime, carried = false),
                )
                CatalogHourView(
                    instant = fact.validTime,
                    label = formatTime(fact.validTime),
                    weatherSymbolId = projected.selectedEvent?.symbolId,
                    details = buildString {
                        append(projected.meaning.label())
                        append("; temperature ${projected.factSample?.temperature?.displayValue?.rounded()?.let { "$it degrees Fahrenheit" } ?: "unavailable"}")
                        append("; condition ${conditionLabel(projected.factSample?.facts?.conditions) ?: "unavailable"}")
                        append("; precipitation chance ${projected.factSample?.facts?.precipitationProbabilityPercent?.rounded()?.let { "$it percent" } ?: "unavailable"}")
                        append("; wind ${projected.factSample?.windSpeed?.displayValue?.rounded()?.let { "$it miles per hour" } ?: "unavailable"}")
                    },
                )
            }.toList()
    }

    private fun selectedDayEventMarkers(date: LocalDate): List<HourlyWeatherMarker<Instant, WeatherEventId>> =
        eventMarkersByDate.computeIfAbsent(date) {
            catalogHourlyWeatherChangeMarkers(catalog, window, date)
        }

    private fun formatTime(instant: Instant): String = instant.atZone(zone).format(timeFormat)

    private fun diagnosticTime(instant: Instant): String = instant.atZone(zone).format(diagnosticTimeFormat)

    private fun diagnosticSupportTime(instant: Instant): String = instant.atZone(zone).format(diagnosticSupportTimeFormat)

    private fun CatalogField.diagnosticLabel(): String = when (this) {
        CatalogField.CONDITIONS -> "conditions"
        CatalogField.PHENOMENA -> "phenomena"
        CatalogField.TEMPERATURE_C -> "temp"
        CatalogField.APPARENT_TEMPERATURE_C -> "apparent temp"
        CatalogField.PRECIPITATION_PROBABILITY_PERCENT -> "precip%"
        CatalogField.THUNDERSTORM_PROBABILITY_PERCENT -> "thunder%"
        CatalogField.RELATIVE_HUMIDITY_PERCENT -> "humidity"
        CatalogField.CLOUD_COVER_PERCENT -> "cloud%"
        CatalogField.WIND_SPEED_KPH -> "wind"
        CatalogField.WIND_GUST_KPH -> "gust"
        CatalogField.WIND_DIRECTION_DEGREES -> "wind dir"
        CatalogField.RAIN_AMOUNT_MILLIMETERS -> "rain"
        CatalogField.TOTAL_PRECIPITATION_MILLIMETERS -> "total precip"
        CatalogField.PRECIPITATION_RATE -> "precip rate"
        CatalogField.SNOWFALL_CENTIMETERS -> "snowfall"
        CatalogField.SNOW_DEPTH_CENTIMETERS -> "snow depth"
        CatalogField.SURFACE_PRESSURE_HPA -> "surface pressure"
        CatalogField.MEAN_SEA_LEVEL_PRESSURE_HPA -> "sea level pressure"
        CatalogField.VISIBILITY_KM -> "visibility"
    }

    private companion object {
        val DISPLAY_CONDITIONS = setOf(
            WeatherCondition.CLEAR,
            WeatherCondition.PARTLY_CLOUDY,
            WeatherCondition.CLOUDY,
            WeatherCondition.RAIN,
            WeatherCondition.SNOW,
        )
    }
}

private fun Double.rounded() = roundToInt()

private fun ForecastMeaning.label(): String = when (this) {
    ForecastMeaning.FORECAST -> "Forecast"
    ForecastMeaning.ARCHIVED_MODEL_FORECAST -> "Archived model forecast"
    ForecastMeaning.REANALYSIS -> "Reanalysis"
    ForecastMeaning.OBSERVATION -> "Observation"
    ForecastMeaning.SYNTHETIC_PRODUCT -> "DEMO DATA · Synthetic forecast"
    ForecastMeaning.MIXED -> "Mixed product"
    ForecastMeaning.UNSPECIFIED -> "Product unspecified"
}

private fun conditionLabel(conditions: Set<WeatherCondition>?): String? =
    conditions?.takeIf { it.isNotEmpty() }?.joinToString(", ") {
        it.name.lowercase(Locale.US).replace('_', ' ')
    }

/** Compatibility value for callers that still accept the existing SceneVisualState input. */
private fun FirstCityComposition.compatibilitySceneState(reading: SceneReading): SceneVisualState? {
    if (!hasWeatherState) return null
    val depiction = when (precipitation) {
        CityPrecipitation.NONE -> DepictionKind.NONE
        CityPrecipitation.RAIN -> DepictionKind.ILLUSTRATIVE_RAIN
        CityPrecipitation.SNOW -> DepictionKind.ILLUSTRATIVE_SNOW
        CityPrecipitation.STORM -> DepictionKind.STORM
    }
    val precipitationKind = when (precipitation) {
        CityPrecipitation.NONE -> PrecipitationKind.NONE
        CityPrecipitation.RAIN -> PrecipitationKind.RAIN
        CityPrecipitation.SNOW -> PrecipitationKind.SYNTHETIC_SNOW
        CityPrecipitation.STORM -> PrecipitationKind.UNKNOWN
    }
    val amount = when (precipitation) {
        CityPrecipitation.RAIN -> reading.rainAmount?.value?.let { PrecipitationAmount.RainLiquidMm(it.valueMillimeters) }
        CityPrecipitation.SNOW -> reading.snowfall?.value?.let { PrecipitationAmount.SnowDepthCm(it.valueCentimeters) }
        CityPrecipitation.NONE, CityPrecipitation.STORM -> null
    }
    return SceneVisualState(
        condition = sky?.condition ?: SkyCondition.CLOUDY,
        precipitation = precipitationKind,
        depiction = depiction,
        precipitationChancePercent = reading.precipitationChancePercent?.value ?: 0.0,
        precipitationAmount = amount,
        cloudFraction = clouds.coverFraction,
        daylight = sky?.daylight ?: clouds.daylight,
        precisionMode = true,
        environment = EnvironmentId.NEUTRAL,
        effects = EffectsLevel.NONE,
        preview = AtmospherePreview.NONE,
        previewStrengths = PreviewEffectStrengths(0.0, 0.0),
    )
}
