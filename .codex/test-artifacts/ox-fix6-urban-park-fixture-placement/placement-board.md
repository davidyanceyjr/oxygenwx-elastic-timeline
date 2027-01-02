# OX-FIX.6 source-derived Park placement board

The installed baseline below is the Pixel 3 XL capture from 2026-12-30. It shows the current mural reader, kiosk placard, wind banner, timeline, and weather elements. This slice adds a Park-owned source map and does not change the renderer inputs or visible composition.

The active Catalog Park and alternate Living Park carry their own placement declarations. The World3 proof screen reuses the Catalog composition type but has no Park placement declaration.

![Installed Urban Park baseline, 2026-12-30](../../../docs/evidence/urban-park-current-screen-2026-12-30/urban-park-current-screen.png)

The editable relationship diagram is [placement-board.dot](placement-board.dot); [placement-board.svg](placement-board.svg) and [placement-board.png](placement-board.png) are its rendered views.

## Catalog Urban Park route

| Existing surface or path | Current input and temporal support | Definition or typed source reference | Current text and accessibility | Owner/status |
|---|---|---|---|---|
| Mural weather symbol/description path (`createUrbanParkWallReaderSurface`) | `CatalogTimelineView.weatherSymbolName ?: condition`. The symbol uses the selected weather-event source hour; the fallback condition uses the selected hourly point slot. | Existing typed `SceneReading.weatherEvents` and `HourlyFixtureFields.CONDITIONS`. | Existing event/condition name; `UrbanParkWallReader.accessibleDescription` includes the visible description and its unavailable fallback. | OX-FIX.8 binding/presentation remains later work. |
| Mural current-temperature path | `CatalogTimelineView.temperature`, selected from the field's displayed representative cell. For example, 09:42 may display the 10:00 source row. | Matching OX-FIX.5 `weather.temperature` definition references `HourlyFixtureFields.TEMPERATURE_C`, whose binding resolves the hourly support slot containing the selected instant (09:42 uses 09:00). The definition is not a renderer input. | Existing imperial rounded degree string; wall accessibility copy says “Current temperature …”. | OX-FIX.8 family binding; OX-FIX.9 owns definition-driven wall presentation. |
| Mural feels-like path | `CatalogTimelineView.apparentTemperature`, selected from its displayed representative cell. | Existing typed `HourlyFixtureFields.APPARENT_TEMPERATURE_C`; exact field support remains the hourly point slot. | Existing imperial rounded degree string; wall accessibility copy says “Feels like …”. | OX-FIX.8/OX-FIX.9. |
| Mural local clock and date sign | Selected `Instant` formatted using the catalog location zone. | Selected-time and location-zone context, not weather measurements. | US 12-hour clock and uppercase month/day. The scene description includes the local clock and full accessible date. | Park context. |
| Kiosk Welcome region | Static `UrbanParkLocationSurface.WELCOME_LABEL`. | Static copy. | Existing “Welcome” text; the current combined scene description does not add a separate Welcome announcement. | Park-owned static copy. |
| Kiosk location and population regions | Selected location label and population metadata. | Location context, not weather-source definitions. | Normalized location label and `Pop. N`; `UrbanParkLocationSign.accessibleDescription` includes available location/population values. | Location metadata. |
| Kiosk precipitation region | `CatalogTimelineView.precipitationChancePercent` from the selected hourly probability binding. | `HourlyFixtureFields.PRECIPITATION_PROBABILITY_PERCENT`; support remains the exact selected hourly point slot. | `Precip. N%`; available text is included in the location sign's accessible description. | OX-FIX.11 definition/presentation work. |
| Wind banner text region | `CatalogTimelineView.wind` and `windDirectionDegrees`, each selected through its displayed representative cell. The banner combines the current speed label and compass conversion. | Existing `HourlyFixtureFields.WIND_SPEED_KPH` and `WIND_DIRECTION_DEGREES`; their exact binding contract is the selected hourly point slot. | Existing compass abbreviation and speed label. `UrbanParkWindBannerReading.contentDescription` calls direction “from” and reports speed separately; unavailable fields stay independent. No gust is shown. | OX-FIX.14/OX-FIX.15. |
| Sun path anchors and lighting phase | `SolarDayEvents` resolved for the selected location-local date; sunrise and sunset retain exact event instants. | OX-FIX.5 `sun.sunrise` definition matches `DailyFixtureFields.SUNRISE`; sunset remains `DailyFixtureFields.SUNSET`. | No provider event text is painted. The existing path/lighting projections consume the event pair without changing its source date or event instant. | OX-FIX.4 daily binding; OX-FIX.6 relationship declared. |
| Sun cue and Park solar response | Calculated `SceneReading.solarPosition` at selected instant and catalog coordinates, alongside the sunrise/sunset path anchors. | Derived astronomical position, distinct from the provider event pair. | Existing Sun cue, lighting stage, and directional response; no provider measurement is implied. | Existing solar scene projection. |
| Moon path and phase bitmap | `FirstCityComposition.lunarVisualState`, derived at selected instant and catalog coordinates. | Calculated lunar state. Provider daily `moonrise`, `moonset`, and `moon_phase` are not inputs to this path or bitmap. | Existing calculated position and bitmap; no new text or accessible copy is introduced. | Existing lunar scene projection. |

## Alternate Living Urban Park route

| Existing element/surface | Current input and temporal support | Definition reference | Current text and accessibility | Owner/status |
|---|---|---|---|---|
| `LivingUrbanParkElementId.MURAL_WALL` / `LivingUrbanParkDataSurfaceId.MURAL` reserved region | `SelectedTemperatureBinding` supplies the current displayed value and its source-valid time. The current value uses the presenter's representative-cell selection. | Matching OX-FIX.5 `weather.temperature` definition and exact selected-slot binding are recorded separately; neither replaces the existing `SelectedTemperatureBinding` input. | Existing `TEMP`, rounded display value, and `VALID` local time; `UNAVAILABLE`/`NO VALUE` when missing. The Canvas currently declares no combined accessibility description. | OX-FIX.8/OX-FIX.9. |

## Retained daily Moon fields

These entries remain in the Park declaration inventory with no surface assignment:

| Field | Typed source meaning | Current visual relationship |
|---|---|---|
| `MOONRISE` | Selected local source date plus exact event instant. | Retained by OX-FIX.4; does not drive the Moon path or bitmap. |
| `MOONSET` | Selected local source date plus exact event instant. | Retained by OX-FIX.4; does not drive the Moon path or bitmap. |
| `MOON_PHASE` | Selected local source date; no event instant. | Matching OX-FIX.5 `moon.phase` definition is retained but unplaced; the visible Moon uses calculated state. |

The placement declaration contains stable surface identities and typed source references only. It does not add geometry, source selection, formatting logic, accessible copy, or resolver behavior. Catalog provenance remains catalog-level.
