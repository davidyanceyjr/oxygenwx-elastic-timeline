# OX-LS.5 implementation and installed evidence

Cycle: `221-oxls5-artificial-emitters`
Slice: `OX-LS.5`
Gate: Gate 2 approved by owner; Gate 3 publication approval pending
Device: Pixel 3 XL (`8AKY0M32X`), Android 12
Build fingerprint: `google/crosshatch/crosshatch:12/SP1A.210812.016.C1/8029091:user/release-keys`
Capture size: 1440 × 2960 px at 560 dpi

## Reference and implementation

The owner-provided image `Twin Lamps in a Quiet Brick Alley.png` (copied here as [`owner-reference-twin-lamps.png`](owner-reference-twin-lamps.png)) was used as the visual guide for source placement, a tight warm center under each fixture, nearby brick illumination, and a separate surface pool that fades across the paving. Additional photographic references reviewed were [a night street light on a brick building](https://unsplash.com/photos/a-street-light-on-a-brick-building-at-night-gLtDiNRgzQI) and [a wall sconce on brick](https://unsplash.com/photos/black-and-yellow-wall-sconce-eomLWSJphQA). They informed visual comparison only; no external photo is included in the app or board.

`UrbanParkArtificialEmitter.kt` declares `streetlamp-east` at `(760, 435)` and `wall-sconce-west` at `(211, 870)` in the unchanged 887 × 1774 foreground matte. Their independent local surface pools are centered at `(535, 1325)` on the walkway and `(230, 922)` on the brick below the sconce. The shared scene-plane center-crop transform registers fixtures, glass masks, and receiver pools.

Each emitter resolves separate normalized bulb, air-glow, and receiver-pool strengths. The selected-time policy activates all three for `NIGHT`, `DAWN_BLUE_HOUR`, and `DUSK_BLUE_HOUR`; it zeros them for `DAYLIGHT`, `SUNRISE_MORNING`, `SUNSET_EVENING`, or a missing mode. Cloud and weather values are not inputs. Debug-only disabled IDs affect only the matching emitter; the release path uses an empty disabled-ID set.

The bulb pass draws a small warm gradient and narrow filament through a glass mask. A separate local radial air glow surrounds the source. The surface pool uses a flattened ellipse and height-dependent inverse-square/incidence falloff, then clips to that emitter's mask and the original foreground alpha. The pool therefore follows the authored wall or walkway areas and leaves underlying material detail visible. The scene draws foreground and natural response, night falloff, air glow, bulbs, pools, then readable date/location/mural content and precipitation.

The original foreground artwork was not modified. The earlier 8:45 PM release capture exposed the defect that night falloff drew above the emitters and erased their output. The corrected order fixed that failure. The later v3 refinement narrowed the sconce receiver area below its shade and changed the pool falloff/placement to follow the brick and walkway surfaces more closely to the supplied photo reference.

## Installed release captures

The owner-requested final review state is Friday, December 18, 8:45 PM MST. The before/after captures use the same installed release activity, device, screen size, and selected instant. The system clock, status-bar icons, and some displayed forecast values differ between captures because they were taken at different wall-clock times; these are not pixel-identical frames.

| State | Capture | Result |
| --- | --- | --- |
| Before layer-order correction, Friday Dec 18, 8:45 PM | [`release-night-2045-failure.png`](release-night-2045-failure.png) | Fail — neither fixture showed visible artificial contribution |
| Current v3 release, Friday Dec 18, 8:45 PM | [`release-night-2045-lightfield-v3.png`](release-night-2045-lightfield-v3.png) | Qualitative visual check — warm sources and local wall/walkway response are visible; texture and readable mural remain visible |
| Current v3 release, Friday Dec 18, 5:58 PM | [`release-dusk-1758-lightfield-v3.png`](release-dusk-1758-lightfield-v3.png) | Evening sample — local emitter appearance is visible in the selected scene |
| Current v3 release, Friday Dec 18, 11:06 AM | [`release-day-1106-lightfield-v3.png`](release-day-1106-lightfield-v3.png) | Qualitative visual check — no artificial bulb, air-glow, or receiver-pool contribution is visible |

The corresponding `.json` sidecars record selected state, capture time, device/build details, variant, package flags, and the observed result. The three detail crops (`release-night-sconce-detail-v3.png`, `release-night-streetlamp-detail-v3.png`, and `release-night-walkway-detail-v3.png`) come from the current full-size release capture. They are derived views only; use the full-screen PNG as primary evidence.

Earlier `release-night-2045-reordered.png` and `release-day-1107-reordered.png` are from the preceding release candidate and are superseded by the v3 captures for current visual review. `night-both-on.png` and the individual `board-night-*-off.png` captures are from the debug-only synthetic preview; they are supplementary isolation evidence, not production timeline screenshots.

## Build and install record

| Command or check | Result |
| --- | --- |
| `./gradlew :app:assembleRelease` | PASS — v3 release assembled (85 tasks; 17 executed) |
| `apksigner verify --verbose /tmp/OX-LS.5-release-lightfield-v3.apk` | PASS — signature verified |
| `adb -s 8AKY0M32X install --no-incremental -r /tmp/OX-LS.5-release-lightfield-v3.apk` | PASS — installed on Pixel 3 XL |
| `adb -s 8AKY0M32X shell am start -n com.oxygen.weather.timeline/.MainActivity` | PASS — release activity launched |
| `adb -s 8AKY0M32X shell dumpsys package com.oxygen.weather.timeline` | PASS — package flags were `[HAS_CODE, ALLOW_CLEAR_USER_DATA]`; no `DEBUGGABLE` flag |
| `uiautomator` selected-time inspection | PASS for the v3 night capture — `8:45:00 PM MST`, mural shows Dec 18 at 8:45 PM |
| `adb -s 8AKY0M32X exec-out screencap -p` | PASS — original release PNGs preserved above |
| `rsvg-convert --width 1800 --height 1250 .../ui-artwork-board.svg` | PASS — embedded source captures render in the editable board |
| `DISPLAY=:0 feh --fullscreen --auto-zoom --draw-filename behavior-board.png ui-artwork-board.png` | PASS — both approved boards displayed in one full-screen sequence; Space advances to the second board |
| Automated tests | NOT RUN — not authorized |

The release APK is `/tmp/OX-LS.5-release-lightfield-v3.apk`, SHA-256 `a83950f8fda60dbb4ca70e5f802788f80eac864fb7fdc164ed9369c1a9f86b63`. The project has no release signing configuration, so the APK was signed locally with the available Android debug keystore to allow sideloading. This is a release build and Android reports it without `DEBUGGABLE`. The non-debuggable release remains installed for owner review at the Friday 8:45 PM selection.

## Source and derived asset hashes

| Asset | Dimensions / format | SHA-256 |
| --- | --- | --- |
| `urban_park_foreground_matte.png` (unchanged) | 887 × 1774 RGBA | `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183` |
| `urban_park_streetlamp_glass_mask.png` | 887 × 1774 PNG | `758fbc78ee50d6300c1a83acb64c8f3227f4474fd1695cd8743772550316c69a` |
| `urban_park_streetlamp_pool_mask.png` | 887 × 1774 8-bit grayscale PNG | `be8c11bb1546846f1dc0022681baf78871fa59b79f53ec38eb85d270fe979d3a` |
| `urban_park_wall_sconce_glass_mask.png` | 887 × 1774 PNG | `8374d80f6d612bccdfe5e693cc526f47fc53e8c986ab94f602fbd3d1012d4eed` |
| `urban_park_wall_sconce_pool_mask.png` | 887 × 1774 16-bit grayscale PNG | `09b571be6e633efb817c43a27423691218ff94284c9f6b55c3026972e0970b38` |
| `owner-reference-twin-lamps.png` | 1536 × 1024 RGB PNG | `70b9a3e601a63b5f94e488d95d77b9f1149fcf917dfe2c37f5faa01ccd0376b1` |

## Source review and limitations

Source review covered the selected-time mode table, null/off behavior, normalized strength bounds, fixture anchors and receiver bounds, shared transform use, per-instance debug isolation, and draw order. No automated or instrumented tests were run. The release screenshots verify only qualitative appearance on this Pixel 3 XL and do not measure luminous output, model actual bulb temperature, or claim a complete physical light simulation. No broad device matrix was run.

The editable and rendered boards are in [`../../concepts/OX-LS.5-artificial-emitters/`](../../concepts/OX-LS.5-artificial-emitters/). Their embedded previews are derived from the originals in this folder. The owner approved both Gate 2 boards on 2026-12-18. Gate 3 publication remains pending approval of the exact Git change set, commit message, remote, and branch.
