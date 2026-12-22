# Cycle closeout 227-ox-atm3-cloud-lighting

Date: 2026-12-21
Roadmap item: OX-ATM.3

## Outcome

Implemented the approved selected-time ambient cloud response for the Urban Park scene. The renderer uses the accepted shared `SelectedTimeLightingFrame` and `EnvironmentalLightingState.ambientIntensity`; it no longer uses `clouds.daylight` for cloud lighting. Four approved OX-ATM.2 masters and four registered grayscale response masks now drive the original 13 cloud instances. Master alpha remains the only coverage channel; response masks weight ambient tint only. Existing role counts, layer order, top-40% clipping, selected-time offsets, track wrap, and timeline operation were preserved. No timeline control or selected-time authority changed.

The owner approved the installed day, twilight, and night evidence, the Gate 2 behavior/UI-artwork package, and the exact Gate 3 candidate. Commit `0fa2cb836ef456e375a4e9dc828c5858a0d4fda7` is verified on `origin/main`; OX-ATM.3 is closed.

## Verification actually performed

- PASS — `./gradlew :app:assembleDebug`; debug APK assembled.
- PASS — `adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk`; installed on Pixel 3 XL (`8AKY0M32X`, Android 12).
- PASS — `python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/inspect_cloud_masters.py`; approved masters passed dimensions, channel, bounds, and 5 MiB budget checks.
- PASS — `identify -format '%f: %wx%h, %z-bit %[channels], grayscale min=%[fx:minima], max=%[fx:maxima], encoded=%b\n' app/src/main/res/drawable-nodpi/urban_park_cloud_response_v*.png`; all four masks are 1024 × 320, 8-bit grayscale, uniformly 255, 802 bytes each.
- PASS — `rsvg-convert` rendered both behavior and UI/artwork boards; previews were visually inspected.
- PASS — final day, twilight, and night captures and UI metadata were recorded on the installed device; matched baseline comparisons and their small selected-minute differences are documented in the evidence README.
- PASS — `git diff --check`.
- NOT RUN — automated tests; the approved plan requires separate explicit owner authorization.

## Evidence and limits

Evidence package: `.codex/test-artifacts/227-ox-atm3-cloud-lighting/`. The archived plan is `.codex/history/plans/227-ox-atm3-cloud-lighting.md`. It includes initial, baseline, and final captures, UI metadata, editable/rendered boards, and capture/mask scripts. Final baseline captures match hourly fact samples and Phoenix location; selected minutes differ slightly, as recorded in the README. No broad device/accessibility matrix was run. The timeline operation was not changed.

## Publication state

- Remote: `origin` (`https://github.com/davidyanceyjr/oxygenwx-elastic-timeline.git`)
- Branch: `main` (upstream `origin/main`)
- Gate 3: PASS — owner-approved commit `0fa2cb836ef456e375a4e9dc828c5858a0d4fda7` (`feat(scene): integrate selected-time Park cloud lighting`) is present on `origin/main` (`https://github.com/davidyanceyjr/oxygenwx-elastic-timeline.git`).


## Closeout

Publication verification: `git ls-remote origin refs/heads/main` returned `0fa2cb836ef456e375a4e9dc828c5858a0d4fda7`; local `HEAD` matches. Timeline operation and selected-time authority are unchanged.
