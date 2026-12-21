# OX-LS.7 — Production lighting composition behavior

**Gate 2 approved** · Cycle `223-oxls7-production-lighting-integration` · Owner approval 2026-12-20 · Package SHA-256 `5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12`

## Actual Park draw path

`CatalogUrbanParkScene` consumes the active catalog's selected-time lighting state and the existing Park composition. The `layerOrder` declaration in `UrbanParkComposition.kt` drives the pass sequence. The background retains its plate/sky treatment, and the isolated background, middleground, and foreground planes retain their selected-time grades. The foreground retains the accepted solar and lunar directional responses. Contact shadows and the three OX-LS.5 emitter passes follow the physical-plane work.

The OX-LS.7 migration removes two broad Park-only operations: the low city-glow gradient and full-viewport `NIGHT_FALLOFF`. The former was explicitly awaiting the OX-LS.5 emitter review; the accepted air glow, bulb, and receiver-pool passes now provide localized fixture output. The latter covered physical planes already receiving selected-time plate grades and had no separate sky-only role. The bright-Moon pair shows the resulting overall brightness increase while the Park remains visibly nocturnal. These are source ownership and qualitative appearance findings, not photometric measurements.

Precipitation now precedes the date sign, location inscription, and mural reader passes. Those painted data surfaces therefore draw over the rain/snow wash and particles. First City and the retained non-Park seams are unchanged.

## Preserved boundaries

- OX-LS.1–6 lighting, directional response, shadows, and emitter contracts remain unchanged.
- Sky, stars, celestial visuals, cloud behavior, OX-LUN.10 Moon-local sky fill, and weather semantics remain in their established paths.
- Shared `scene-core` calls take bitmap, mask, geometry, lighting, and drawing values. The API boundary review found no app weather types, theme identity, or Park resource IDs in those declarations; dependency direction is `app → scene-core`.
- No device interaction, new installation/capture, performance measurement, world switch, timeline scrub, or broad test suite is part of this slice.

## Verification represented in the package

The candidate debug build passed. `UrbanParkLocationSignTest` (5 tests), `FirstCityThemeTest` (10), and `FirstCityThemeSolarPathTest` (4) passed in separate class-filtered runs. Three previously collected exact-anchor baseline/candidate pairs are presented on the UI artwork board as qualitative evidence only.

The [editable behavior diagram](behavior-board.svg) shows the source-derived pass order and retained/removed treatments. Source anchors are [UrbanParkComposition.kt](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt) and [AtmosphericScene.kt](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt). The [rendered behavior board](behavior-board.png), [contribution inventory](../../test-artifacts/223-oxls7-production-lighting-integration/contribution-inventory.md), [scene-core boundary review](../../test-artifacts/223-oxls7-production-lighting-integration/common-api-boundary.md), and [implementation record](../../test-artifacts/223-oxls7-production-lighting-integration/README.md) are part of the owner-approved Gate 2 package.

## Limits

Installed comparisons are limited to the collected clear-day, cloudy-day, and bright-Moon states. They do not establish performance or all-state device behavior. The accepted natural caster silhouettes remain difficult to distinguish at full-screen scale, an inherited OX-LS.6 evidence limit. Device and performance testing are explicitly excluded by the owner-approved plan.
