package com.oxygen.weather.timeline.presentation.scene

import com.oxygen.weather.timeline.presentation.DailyFixtureField
import com.oxygen.weather.timeline.presentation.HourlyFixtureField
import com.oxygen.weather.timeline.presentation.SceneDataFixtureDefinition
import com.oxygen.weather.timeline.presentation.SceneDataFixtureDefinitions
import com.oxygen.weather.timeline.presentation.DailyFixtureFields
import com.oxygen.weather.timeline.presentation.HourlyFixtureFields

/** Route identity for the installed Park composition and its separately authored alternate. */
internal enum class UrbanParkFixtureRoute { CATALOG_URBAN_PARK, LIVING_URBAN_PARK }

/** Stable identities for already existing surfaces/elements. This declaration carries no geometry. */
internal enum class UrbanParkFixtureSurface {
    CATALOG_MURAL_CONDITION_AND_SYMBOL,
    CATALOG_MURAL_TEMPERATURE,
    CATALOG_MURAL_FEELS_LIKE,
    CATALOG_MURAL_CLOCK,
    CATALOG_MURAL_DATE,
    CATALOG_KIOSK_WELCOME,
    CATALOG_KIOSK_LOCATION,
    CATALOG_KIOSK_POPULATION,
    CATALOG_KIOSK_PRECIPITATION_CHANCE,
    CATALOG_WIND_BANNER,
    CATALOG_SUN_PATH_AND_LIGHTING,
    CATALOG_SUN_CUE_AND_LIGHTING,
    CATALOG_MOON_PATH_AND_BITMAP,
    LIVING_MURAL_DATA_SURFACE,
}

internal enum class UrbanParkFixtureRole {
    MURAL_WEATHER_EVENT_SYMBOL,
    MURAL_CONDITION_FALLBACK,
    MURAL_CURRENT_TEMPERATURE,
    MURAL_APPARENT_TEMPERATURE,
    MURAL_LOCAL_TIME,
    MURAL_LOCAL_DATE,
    KIOSK_WELCOME_COPY,
    KIOSK_LOCATION_LABEL,
    KIOSK_POPULATION,
    KIOSK_PRECIPITATION_CHANCE,
    WIND_SPEED,
    WIND_FROM_DIRECTION,
    SUNRISE_PATH_ANCHOR,
    SUNSET_PATH_ANCHOR,
    SELECTED_TIME_SOLAR_POSITION_AND_LIGHTING,
    SELECTED_TIME_CALCULATED_LUNAR_VISUAL,
    LIVING_MURAL_TEMPERATURE,
    LIVING_MURAL_SOURCE_VALID_TIME,
    RETAINED_MOONRISE,
    RETAINED_MOONSET,
    RETAINED_MOON_PHASE,
}

/** Current renderer input identity, kept separate from a matching semantic definition. */
internal enum class UrbanParkRendererInput {
    CATALOG_VIEW_WEATHER_SYMBOL_OR_CONDITION,
    CATALOG_VIEW_TEMPERATURE,
    CATALOG_VIEW_APPARENT_TEMPERATURE,
    PARK_DATE_SIGN_CURRENT_TIME,
    PARK_DATE_SIGN_CURRENT_DATE,
    LOCATION_SIGN_WELCOME_STATIC_TEXT,
    LOCATION_SIGN_LABEL,
    LOCATION_SIGN_POPULATION_TEXT,
    LOCATION_SIGN_PRECIPITATION_TEXT,
    WIND_BANNER_READING,
    FIRST_CITY_SOLAR_EVENTS,
    FIRST_CITY_SOLAR_POSITION_AND_LIGHTING,
    FIRST_CITY_CALCULATED_LUNAR_STATE,
    LIVING_SELECTED_TEMPERATURE_BINDING,
    LIVING_SELECTED_TEMPERATURE_SOURCE_TIME,
}

/** Source time behavior of the current renderer input and its typed fixture binding. */
internal enum class UrbanParkFixtureSupport {
    SELECTED_HOURLY_POINT_SLOT,
    DISPLAYED_HOURLY_REPRESENTATIVE_CELL,
    SELECTED_WEATHER_EVENT_HOUR,
    DAILY_SOURCE_DATE_AND_EXACT_EVENT_INSTANT,
    DAILY_SOURCE_DATE_ONLY,
    SELECTED_INSTANT_AND_LOCATION_TIME_ZONE,
    SELECTED_INSTANT_AND_CATALOG_COORDINATES,
    CATALOG_LOCATION_METADATA,
    STATIC_COPY,
}

internal enum class UrbanParkFixtureOwner {
    OX_FIX_4,
    OX_FIX_5,
    OX_FIX_8,
    OX_FIX_11,
    OX_FIX_14,
}

/** Existing typed sources and derived/context inputs that the current surfaces already receive. */
internal sealed interface UrbanParkFixtureSourceReference {
    data class Definition(val definition: SceneDataFixtureDefinition<*>) : UrbanParkFixtureSourceReference
    data class HourlyField(val field: HourlyFixtureField<*>) : UrbanParkFixtureSourceReference
    data class DailyField(val field: DailyFixtureField<*>) : UrbanParkFixtureSourceReference
    data class SceneField(val field: UrbanParkSceneField) : UrbanParkFixtureSourceReference
    data class Context(val value: UrbanParkContextValue) : UrbanParkFixtureSourceReference
    data object StaticCopy : UrbanParkFixtureSourceReference
}

internal enum class UrbanParkSceneField { WEATHER_EVENT_FACTS, CALCULATED_SOLAR_POSITION, CALCULATED_LUNAR_STATE }
internal enum class UrbanParkContextValue { SELECTED_INSTANT, LOCATION_TIME_ZONE, LOCATION_LABEL, POPULATION }

/**
 * Typed relationship from an existing Park surface to its current source path.
 * `definition` references identify the matching canonical contract; `currentInput` and
 * `currentSupport` retain the existing renderer path and can differ from that contract's support.
 */
internal data class UrbanParkFixturePlacement(
    val route: UrbanParkFixtureRoute,
    val role: UrbanParkFixtureRole,
    val surface: UrbanParkFixtureSurface?,
    val source: UrbanParkFixtureSourceReference,
    val owner: UrbanParkFixtureOwner?,
    val currentInput: UrbanParkRendererInput?,
    val currentSupport: UrbanParkFixtureSupport,
    val bindingSupport: UrbanParkFixtureSupport? = null,
) {
    val isRetainedUnplaced: Boolean get() = surface == null

    init {
        require((surface == null) == (currentInput == null)) {
            "Retained unplaced facts have no surface or renderer input"
        }
        if (source is UrbanParkFixtureSourceReference.Definition) {
            require(bindingSupport != null) { "Definition references retain their typed binding support" }
        }
    }
}

/** Source-derived Park placement inventory; it does not select, format, or render values. */
internal data class UrbanParkFixturePlacementDeclaration(
    val route: UrbanParkFixtureRoute,
    val placements: List<UrbanParkFixturePlacement>,
    val retainedUnplaced: List<UrbanParkFixturePlacement>,
) {
    init {
        require(placements.isNotEmpty())
        require(placements.all { it.route == route && !it.isRetainedUnplaced })
        require(retainedUnplaced.all { it.route == route && it.isRetainedUnplaced })
    }
}

internal object UrbanParkFixturePlacements {
    private val retainedMoonData = listOf(
        UrbanParkFixturePlacement(
            route = UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
            role = UrbanParkFixtureRole.RETAINED_MOONRISE,
            surface = null,
            source = UrbanParkFixtureSourceReference.DailyField(DailyFixtureFields.MOONRISE),
            owner = UrbanParkFixtureOwner.OX_FIX_4,
            currentInput = null,
            currentSupport = UrbanParkFixtureSupport.DAILY_SOURCE_DATE_AND_EXACT_EVENT_INSTANT,
        ),
        UrbanParkFixturePlacement(
            route = UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
            role = UrbanParkFixtureRole.RETAINED_MOONSET,
            surface = null,
            source = UrbanParkFixtureSourceReference.DailyField(DailyFixtureFields.MOONSET),
            owner = UrbanParkFixtureOwner.OX_FIX_4,
            currentInput = null,
            currentSupport = UrbanParkFixtureSupport.DAILY_SOURCE_DATE_AND_EXACT_EVENT_INSTANT,
        ),
        UrbanParkFixturePlacement(
            route = UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
            role = UrbanParkFixtureRole.RETAINED_MOON_PHASE,
            surface = null,
            source = UrbanParkFixtureSourceReference.Definition(SceneDataFixtureDefinitions.DAILY_MOON_PHASE),
            owner = UrbanParkFixtureOwner.OX_FIX_4,
            currentInput = null,
            currentSupport = UrbanParkFixtureSupport.DAILY_SOURCE_DATE_ONLY,
            bindingSupport = UrbanParkFixtureSupport.DAILY_SOURCE_DATE_ONLY,
        ),
    )

    val catalog = UrbanParkFixturePlacementDeclaration(
        route = UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
        placements = listOf(
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.MURAL_WEATHER_EVENT_SYMBOL,
                UrbanParkFixtureSurface.CATALOG_MURAL_CONDITION_AND_SYMBOL,
                UrbanParkFixtureSourceReference.SceneField(UrbanParkSceneField.WEATHER_EVENT_FACTS),
                UrbanParkFixtureOwner.OX_FIX_8,
                UrbanParkRendererInput.CATALOG_VIEW_WEATHER_SYMBOL_OR_CONDITION,
                UrbanParkFixtureSupport.SELECTED_WEATHER_EVENT_HOUR,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.MURAL_CONDITION_FALLBACK,
                UrbanParkFixtureSurface.CATALOG_MURAL_CONDITION_AND_SYMBOL,
                UrbanParkFixtureSourceReference.HourlyField(HourlyFixtureFields.CONDITIONS),
                UrbanParkFixtureOwner.OX_FIX_8,
                UrbanParkRendererInput.CATALOG_VIEW_WEATHER_SYMBOL_OR_CONDITION,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.MURAL_CURRENT_TEMPERATURE,
                UrbanParkFixtureSurface.CATALOG_MURAL_TEMPERATURE,
                UrbanParkFixtureSourceReference.Definition(SceneDataFixtureDefinitions.HOURLY_TEMPERATURE_C),
                UrbanParkFixtureOwner.OX_FIX_8,
                UrbanParkRendererInput.CATALOG_VIEW_TEMPERATURE,
                UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.MURAL_APPARENT_TEMPERATURE,
                UrbanParkFixtureSurface.CATALOG_MURAL_FEELS_LIKE,
                UrbanParkFixtureSourceReference.HourlyField(HourlyFixtureFields.APPARENT_TEMPERATURE_C),
                UrbanParkFixtureOwner.OX_FIX_8,
                UrbanParkRendererInput.CATALOG_VIEW_APPARENT_TEMPERATURE,
                UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
            ),
            context(
                UrbanParkFixtureRole.MURAL_LOCAL_TIME,
                UrbanParkFixtureSurface.CATALOG_MURAL_CLOCK,
                UrbanParkContextValue.SELECTED_INSTANT,
                UrbanParkRendererInput.PARK_DATE_SIGN_CURRENT_TIME,
                UrbanParkFixtureSupport.SELECTED_INSTANT_AND_LOCATION_TIME_ZONE,
            ),
            context(
                UrbanParkFixtureRole.MURAL_LOCAL_DATE,
                UrbanParkFixtureSurface.CATALOG_MURAL_DATE,
                UrbanParkContextValue.SELECTED_INSTANT,
                UrbanParkRendererInput.PARK_DATE_SIGN_CURRENT_DATE,
                UrbanParkFixtureSupport.SELECTED_INSTANT_AND_LOCATION_TIME_ZONE,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.KIOSK_WELCOME_COPY,
                UrbanParkFixtureSurface.CATALOG_KIOSK_WELCOME,
                UrbanParkFixtureSourceReference.StaticCopy,
                null,
                UrbanParkRendererInput.LOCATION_SIGN_WELCOME_STATIC_TEXT,
                UrbanParkFixtureSupport.STATIC_COPY,
            ),
            context(
                UrbanParkFixtureRole.KIOSK_LOCATION_LABEL,
                UrbanParkFixtureSurface.CATALOG_KIOSK_LOCATION,
                UrbanParkContextValue.LOCATION_LABEL,
                UrbanParkRendererInput.LOCATION_SIGN_LABEL,
                UrbanParkFixtureSupport.CATALOG_LOCATION_METADATA,
            ),
            context(
                UrbanParkFixtureRole.KIOSK_POPULATION,
                UrbanParkFixtureSurface.CATALOG_KIOSK_POPULATION,
                UrbanParkContextValue.POPULATION,
                UrbanParkRendererInput.LOCATION_SIGN_POPULATION_TEXT,
                UrbanParkFixtureSupport.CATALOG_LOCATION_METADATA,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.KIOSK_PRECIPITATION_CHANCE,
                UrbanParkFixtureSurface.CATALOG_KIOSK_PRECIPITATION_CHANCE,
                UrbanParkFixtureSourceReference.HourlyField(HourlyFixtureFields.PRECIPITATION_PROBABILITY_PERCENT),
                UrbanParkFixtureOwner.OX_FIX_11,
                UrbanParkRendererInput.LOCATION_SIGN_PRECIPITATION_TEXT,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.WIND_SPEED,
                UrbanParkFixtureSurface.CATALOG_WIND_BANNER,
                UrbanParkFixtureSourceReference.HourlyField(HourlyFixtureFields.WIND_SPEED_KPH),
                UrbanParkFixtureOwner.OX_FIX_14,
                UrbanParkRendererInput.WIND_BANNER_READING,
                UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.WIND_FROM_DIRECTION,
                UrbanParkFixtureSurface.CATALOG_WIND_BANNER,
                UrbanParkFixtureSourceReference.HourlyField(HourlyFixtureFields.WIND_DIRECTION_DEGREES),
                UrbanParkFixtureOwner.OX_FIX_14,
                UrbanParkRendererInput.WIND_BANNER_READING,
                UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.SUNRISE_PATH_ANCHOR,
                UrbanParkFixtureSurface.CATALOG_SUN_PATH_AND_LIGHTING,
                UrbanParkFixtureSourceReference.Definition(SceneDataFixtureDefinitions.DAILY_SUNRISE),
                UrbanParkFixtureOwner.OX_FIX_4,
                UrbanParkRendererInput.FIRST_CITY_SOLAR_EVENTS,
                UrbanParkFixtureSupport.DAILY_SOURCE_DATE_AND_EXACT_EVENT_INSTANT,
                UrbanParkFixtureSupport.DAILY_SOURCE_DATE_AND_EXACT_EVENT_INSTANT,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.SUNSET_PATH_ANCHOR,
                UrbanParkFixtureSurface.CATALOG_SUN_PATH_AND_LIGHTING,
                UrbanParkFixtureSourceReference.DailyField(DailyFixtureFields.SUNSET),
                UrbanParkFixtureOwner.OX_FIX_4,
                UrbanParkRendererInput.FIRST_CITY_SOLAR_EVENTS,
                UrbanParkFixtureSupport.DAILY_SOURCE_DATE_AND_EXACT_EVENT_INSTANT,
                UrbanParkFixtureSupport.DAILY_SOURCE_DATE_AND_EXACT_EVENT_INSTANT,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.SELECTED_TIME_SOLAR_POSITION_AND_LIGHTING,
                UrbanParkFixtureSurface.CATALOG_SUN_CUE_AND_LIGHTING,
                UrbanParkFixtureSourceReference.SceneField(UrbanParkSceneField.CALCULATED_SOLAR_POSITION),
                UrbanParkFixtureOwner.OX_FIX_4,
                UrbanParkRendererInput.FIRST_CITY_SOLAR_POSITION_AND_LIGHTING,
                UrbanParkFixtureSupport.SELECTED_INSTANT_AND_CATALOG_COORDINATES,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
                UrbanParkFixtureRole.SELECTED_TIME_CALCULATED_LUNAR_VISUAL,
                UrbanParkFixtureSurface.CATALOG_MOON_PATH_AND_BITMAP,
                UrbanParkFixtureSourceReference.SceneField(UrbanParkSceneField.CALCULATED_LUNAR_STATE),
                UrbanParkFixtureOwner.OX_FIX_4,
                UrbanParkRendererInput.FIRST_CITY_CALCULATED_LUNAR_STATE,
                UrbanParkFixtureSupport.SELECTED_INSTANT_AND_CATALOG_COORDINATES,
            ),
        ),
        retainedUnplaced = retainedMoonData,
    )

    val living = UrbanParkFixturePlacementDeclaration(
        route = UrbanParkFixtureRoute.LIVING_URBAN_PARK,
        placements = listOf(
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.LIVING_URBAN_PARK,
                UrbanParkFixtureRole.LIVING_MURAL_TEMPERATURE,
                UrbanParkFixtureSurface.LIVING_MURAL_DATA_SURFACE,
                UrbanParkFixtureSourceReference.Definition(SceneDataFixtureDefinitions.HOURLY_TEMPERATURE_C),
                UrbanParkFixtureOwner.OX_FIX_8,
                UrbanParkRendererInput.LIVING_SELECTED_TEMPERATURE_BINDING,
                UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
            ),
            UrbanParkFixturePlacement(
                UrbanParkFixtureRoute.LIVING_URBAN_PARK,
                UrbanParkFixtureRole.LIVING_MURAL_SOURCE_VALID_TIME,
                UrbanParkFixtureSurface.LIVING_MURAL_DATA_SURFACE,
                UrbanParkFixtureSourceReference.Definition(SceneDataFixtureDefinitions.HOURLY_TEMPERATURE_C),
                UrbanParkFixtureOwner.OX_FIX_8,
                UrbanParkRendererInput.LIVING_SELECTED_TEMPERATURE_SOURCE_TIME,
                UrbanParkFixtureSupport.DISPLAYED_HOURLY_REPRESENTATIVE_CELL,
                UrbanParkFixtureSupport.SELECTED_HOURLY_POINT_SLOT,
            ),
        ),
        retainedUnplaced = retainedMoonData.map { it.copy(route = UrbanParkFixtureRoute.LIVING_URBAN_PARK) },
    )

    private fun context(
        role: UrbanParkFixtureRole,
        surface: UrbanParkFixtureSurface,
        value: UrbanParkContextValue,
        currentInput: UrbanParkRendererInput,
        support: UrbanParkFixtureSupport,
    ) = UrbanParkFixturePlacement(
        route = UrbanParkFixtureRoute.CATALOG_URBAN_PARK,
        role = role,
        surface = surface,
        source = UrbanParkFixtureSourceReference.Context(value),
        owner = null,
        currentInput = currentInput,
        currentSupport = support,
    )
}
