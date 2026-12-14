# OX-LGT.1 — Urban Park lighting integration audit

**Status:** audit evidence is prepared and the behavior board is owner-approved. This is a read-only renderer and device audit. No production source or UI behavior was changed.

## Result

The normal catalog route uses `CatalogUrbanParkScene`, an ordered Canvas renderer over three aligned image planes. The same installed route was captured at a sunny day and clear night on the Pixel 3 XL. At night, stars and the selected-time celestial cues change, while the park surfaces retain their daytime appearance. The sampled open-sky color changes only from RGB `134,161,178` at day to `136,162,178` at night. The background plane itself is opaque and holds a static pale-blue sky; the sky palette underlay is drawn behind it.

The image plates already contain detailed shading and reflective appearance on the kiosk, wall, plants, path, water, fixtures, and other surfaces. They are useful as registered artwork, but they are not neutral albedo plus per-surface lighting data. The current production route has no registered receiver masks, material normals, caster proxies, or production lighting-backend call site. OX-LGT.4 should establish those shapes in the existing shared plane transform and keep the existing celestial projection separate from the proposed virtual light-direction mapping.

## Scope and repository state

- The inspected proposal is `~/Downloads/OXYGEN_LIGHTING_ROADMAP.md`, OX-LGT.1. Its declared dependencies OX-111A, OX-131, and OX-LUN.8 are `DONE` in `docs/ROADMAP.md`.
- `.codex/current.md` remains `IDLE`. OX-LGT is still a proposed workstream outside the canonical `docs/ROADMAP.md`; this audit did not admit roadmap entries or create a cycle plan.
- `python scripts/dev.py workflow` returned `Workflow scaffold: OK` at audit start.
- Repository HEAD and `origin/main` were both `34375de5a7290ae23f4947dde43308692db94253` at audit start. The shared worktree already had unrelated dirty changes, including the in-progress OX-132 Sun-stage files and a modified Park middleground. Those files were not edited by this audit.
- The installed package APK was pulled from the Pixel and compared byte-for-byte with `app/build/outputs/apk/debug/app-debug.apk`; both SHA-256 values were `6fa5849ddc0b1f45886c252a69d2f94705f87169f62cd2eaa6b9e08f0501ef71`. The active Background, Middleground, and Foreground-matte PNG entries also match the corresponding source assets by SHA-256. The capture therefore reflects the installed debug APK and the same three image resources inspected here.
- No build or automated tests were run for this no-code audit.

## Device and capture route

- Device: Pixel 3 XL (`crosshatch`, serial `8AKY0M32X`), Android API 31, physical display 1440 × 2960, 560 dpi, 60 Hz.
- App: `com.oxygen.weather.timeline`, debug APK, version `0.1.0-prototype`, min SDK 26. API 31 exercises the Canvas/Skia OpenGL baseline. This device cannot verify the API 33+ AGSL path, and no API 26 device was available.
- Normal route: `MainActivity` → `CatalogTimeLabScreen` → `CatalogUrbanParkScene` with the active catalog and selected forecast instant.
- Alternate routes: `DebugLightingPreviewActivity` is a debug-only isolated lighting canvas with art controls; it does not resolve production forecast lighting. `DebugLunarProductionSceneActivity` can call the production Park scene with its synthetic lunar sample set. `CatalogLivingUrbanParkScene` is a separate vector-composed world and is not the image-backed Urban Park renderer audited here.
- The two reference captures use the same installed APK, location (`Florence, AL`), date (Wednesday, Dec 16), viewport, and main scene route:
  - [clear-day.png](clear-day.png) — 12:44 PM CST, Sunny, 45°F.
  - [clear-night.png](clear-night.png) — 8:56 PM CST, Clear night, 35°F.
- Matching UI trees are [clear-day.xml](clear-day.xml) and [clear-night.xml](clear-night.xml). They preserve the selected time and weather facts shown in each screenshot.

## Renderer integration map

The production path is:

1. `MainActivity` builds `CatalogTimeLabScreen` from the active catalog presentation.
2. `CatalogTimeLabScreen` resolves `FirstCityTheme` / `FirstCityComposition` and creates `UrbanParkComposition` for the `URBAN_PARK` world.
3. `UrbanParkComposition.layerOrder` supplies Park-owned entries to `SceneDescription`; `:scene-core` executes those callbacks in order and does not interpret weather or lighting.
4. `CatalogUrbanParkScene` loads the three plane images and applies one `ScenePlaneStack.centerCropTransform` to all image-backed layers and painted data surfaces.

The relevant ordered Park entries and their current responsibilities are:

| Order | Entry | Current drawing |
| ---: | --- | --- |
| 0 | `SKY_UNDERLAY` | Weather sky palette and rain gradient. It is behind the opaque Background image in this asset set. |
| 1 | `BACKGROUND` | Static pale-blue gradient image; selected Sun-stage tint is drawn over it when a `sunVisual` exists. |
| 2–4 | `STARS`, `SUN`, `MOON` | Celestial cues. Moon body/glow retains its existing phase, opacity, and horizon-clip behavior; the glow is a Moon cue, not ground illumination. |
| 5–7 | `CLOUD_LAYER_1..3` | Selected-weather cloud artwork when the current symbol maps to visible cloud layers. |
| 8 | `MIDDLEGROUND` | Skyline, grass, kiosk, and plants from the Middleground plate. |
| 9 | `FOREGROUND` | Wall/mural, lamppost and banner, path, vegetation, rocks, water, and waterfall from the Foreground matte. |
| 10 | `DATE_SIGN` | Reserved entry; currently a no-op. |
| 11–12 | `LOCATION_INSCRIPTION`, `MURAL_READER` | Dynamic painted values. The kiosk placard uses normalized geometry on the Middleground plane; mural/time values use paths registered to the Foreground plane. |
| 13 | `PRECIPITATION` | Rain/snow field and lower scene gradient when enabled. Wind heading and banner paths are drawn after `drawScene`. |

Candidate OX-LGT.4 insertion areas are the sky/background entry for sky treatment, and receiver-scoped overlays registered to the existing Background, Middleground, and Foreground planes before later occluding passes. Painted values need to remain aligned with and readable over their host surfaces. Forecast controls and settings are separate UI siblings and should stay outside scene lighting. These are audit recommendations, not approved geometry decisions.

## Asset inventory and baked appearance

All plates are 8-bit sRGBA PNGs and share the same 887 × 1774 source dimensions. Each decodes to about 6.00 MiB at RGBA8888 before GPU copies or intermediates.

| Asset | Runtime use | Alpha | Compressed file size | Decoded RGBA size |
| --- | --- | --- | ---: | ---: |
| `urban_park_background.png` | Background | fully opaque | 9,344 B | 6,294,152 B |
| `urban_park_middleground.png` | Middleground | 0–255 | 1,000,733 B | 6,294,152 B |
| `urban_park_foreground_matte.png` | Foreground | 0–255 | 1,726,943 B | 6,294,152 B |
| `urban_park_foreground.png` | Not loaded by `CatalogUrbanParkScene` | 0–255 | 1,158,751 B | 6,294,152 B |
| `moon_glow.png` | Moon cue glow | alpha max 0.1647 | 30,094 B | 4,194,304 B |
| `moon_surface_neutral.png` | Input to the phase image rasterizer | 0–255 | 189,757 B | 1,048,576 B |

The common transform is scale-to-cover center crop. On the Pixel's scene Canvas viewport (1440 × 2215 px), the 887 × 1774 planes map to approximately 1440 × 2879 px with about 332 px cropped from both the top and bottom. The existing kiosk placard provides one exact normalized host-face quad in `UrbanParkLocationSurface`; no general Park receiver registry is present. The full Foreground alpha matte preserves silhouette coverage but does not separate wall, lamp, path, plants, or water into material receivers. No Park normal maps, depth maps, or dedicated lighting masks/caster assets were found.

Visual inspection of the plates shows existing highlights, shaded edges, path sheen/reflection, and depth shading painted into the artwork. The day/night screenshots show those ground and fixture treatments remain fixed. Avoid applying physically scaled lighting over these details without a bounded visual comparison; the plates are not a neutral albedo set.

## Current lighting and state contract

- Park sky handling draws `drawSkyPalette` in `SKY_UNDERLAY`, before the fully opaque Background plate. `drawSunStageSkyTint` is the existing selected-time sky treatment over the Background. The sampled day/night open-sky pixels are nearly the same, and the ground plates are unchanged between captures.
- Park draws no production diffuse ground illumination or source-specific surface lighting. The `drawDiffuseLight` helper belongs to the older illustrative `AtmosphericScene(SkyFrame, …)` path; it is not called by `CatalogUrbanParkScene`.
- The Sun/Moon visual paths continue to use existing typed selected-time inputs, OX-131's Sun event/path rules, and OX-LUN cue/phase rules. Do not change those paths as a side effect of geometry work.
- OX-LGT.3's `SceneLightingStateAdapter` and `SceneLightingBackend` seam exist. A source search found no call site from the production Park route. The state carries the selected instant, natural-source directions, solar events/phase, lunar state, cloud-cover availability, preview label, and theme-owned light identities; the adapter does not calculate astronomy or infer weather.
- The existing diffuse helper is not the Park lighting backend. AGSL/`RuntimeShader` remains unverified on this API 31 Pixel.

## Baseline timing and memory

Measurement method: warm the installed main route at a fixed Park state; reset Android `dumpsys gfxinfo`; scrub the actual daily timeline forward for 8 seconds and back for 8 seconds; collect `dumpsys gfxinfo`, its `framestats`, and `dumpsys meminfo`. Two additional 4-pair forward/reverse scrub runs were collected as repeat observations. Raw output is under `raw/`; Android dump logs are gzip-compressed byte-for-byte to preserve their original padding.

| Metric | Controlled 16-second scrub result |
| --- | ---: |
| Display interval | 16.67 ms at 60 Hz |
| Frames rendered | 343 |
| `dumpsys gfxinfo` frame p50 / p90 / p95 / p99 | 93 / 101 / 101 / 105 ms |
| Janky frames | 341 / 343 (99.42%) |
| Missed vsync / slow UI thread / slow draw commands | 337 / 341 / 341 |
| GPU p95 | 18 ms |
| Skia image texture / scratch texture / total GPU cache | 22.26 / 6.71 / 29.85 MiB |

The two shorter repeat runs reported p95 values of 121 ms and 109 ms. `dumpsys meminfo` total PSS snapshots ranged from 256,217 kB at the initial warm clear-day state to 285,523 kB after scrubbing; the clear-night snapshot was 267,775 kB. The controlled-scrub snapshot reported 127,335 kB in the Graphics category and 47,160 kB Native Heap. These are whole-process/activity readings, not renderer-only allocations.

The high scrub-frame times are an observed baseline for the complete catalog screen, including timeline, presentation recomputation, and scene rendering. This audit does not assign a cause or call the readings an isolated renderer benchmark. The Pixel already exceeds its 16.67 ms refresh interval in these scrub samples. No numeric performance budget is approved here.

## Proposed targets for later lighting experiments

These targets are for owner review and are not approved budgets:

1. **Fallback:** Compose/Canvas is the required path for API 26+. AGSL may be an optional API 33+ optimization; never raise min SDK for it. The Pixel validates API 31 only.
2. **Visual quality:** compare matched selected-instant screenshots against the captures here; retain source registration and texture detail, independent per-source visibility, current celestial occlusion, readable painted facts, and unchanged forecast chrome.
3. **Performance:** reuse the same warmup and 16-second timeline-scrub method, report frame percentiles and process/GPU memory beside this baseline, and avoid one persistent full-resolution buffer per light by default. The owner must choose absolute p95 and memory limits after reviewing these measurements; the audit does not invent them.

## Limits and outputs

- One physical device/API was available. API 26 and API 33+ device behavior was not verified.
- No renderer-only microbenchmark, allocation trace, or repeated memory-retention test was run. PSS variation is recorded without a causal or leak conclusion.
- No installed lighting state beyond the normal Park route was changed. The debug preview remains an isolated route.
- UI artwork is not applicable: this audit makes no visible production change. The two screenshots are baseline evidence, not a proposed UI design.
- Behavior board: `.codex/concepts/OX-LGT.1-baseline-audit/behavior.dot`, `.svg`, `.png` (owner-approved; exact fingerprints recorded below).
- Evidence: this README, matched Pixel screenshots and UI trees, and raw `gfxinfo`/`framestats`/`meminfo` records in this directory.

## Board approval record

The owner approved the OX-LGT.1 behavior board on 2026-12-14. These are the exact approved files and SHA-256 fingerprints:

| Board file | SHA-256 |
| --- | --- |
| `.codex/concepts/OX-LGT.1-baseline-audit/behavior.dot` | `9c68abdd8892d5f9a6fb53ec255ee00ae31db4dd10236e924f16639eed166c11` |
| `.codex/concepts/OX-LGT.1-baseline-audit/behavior.svg` | `e02695f5b7935143475578690b904784807748a15a237a93aa29834f17a5f4b8` |
| `.codex/concepts/OX-LGT.1-baseline-audit/behavior.png` | `7dedea66a62d4491a0dfd1b1b842368c3a2a1a05805a345c12a749e33799b343` |
