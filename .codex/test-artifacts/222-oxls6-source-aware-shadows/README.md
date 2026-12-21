# OX-LS.6 source-aware shadows — evidence package

**Status:** OX-LS.6 is closed and published. The behavior-board and UI-artwork packages were approved on 2026-12-20; commit `71b4989a95167a93d932ca3cdd414ce09ff25fe1` is verified on `origin/main`.

## Scope

The Park renderer projects two authored caster masks onto the existing walkway receiver: the lantern/post of the right streetlamp and the mural-wall/ivy edge on scene-left. The four-line stone-pillar location inscription remains unchanged and legible in the installed daylight and night captures. Local artificial-emitter pool occlusion is deferred and unassigned; OX-LS.5 emitter behavior remains unchanged.

The current receiver-space widths are 52 source pixels for the streetlamp and 58 for the mural edge. Both recorded anchors, source direction formulas, maximum projection length, contrast caps, cloud response, contact terms, eligibility, and layer order remain as approved.

## Installed build

- Device: Pixel 3 XL, serial `8AKY0M32X`, Android 12, screen capture 1440 × 2960.
- Package: `com.oxygen.weather.timeline`, version `0.1.0-prototype`.
- Build command: `./gradlew :app:assembleDebug` — **PASS**.
- Install command: `adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk` — **PASS**.
- Local and installed APK SHA-256: `c801baa9601dd926502e351f8ae31b79093d63cb89e884b93ef579f452a40d8b` — **MATCH**.
- Automated tests — **NOT RUN**, as required by the approved plan.

## Mask and receiver geometry

| Caster | Mask | Alpha bounds on 887 × 1774 source grid | Receiver anchor | Footprint width | SHA-256 |
|---|---|---:|---:|---:|---|
| Streetlamp lantern/post | `app/src/main/res/drawable-nodpi/urban_park_streetlamp_shadow_mask.png` | `(699,296)-(874,1203)` | `(585,1260)` | 52 px | `a6b3f8445485d5352cb535913f7225653e466f463cb149ff752f10e8aaf2da36` |
| Mural-wall/ivy edge | `app/src/main/res/drawable-nodpi/urban_park_mural_edge_shadow_mask.png` | `(301,870)-(400,1136)` | `(482,1226)` | 58 px | `4abeff7a2373a6d3bdc43cfc7f6250ee60b9cd3ba4eaa1392faa675b627de14e` |

Walkway receiver bounds are `(298,1208)-(698,1773)` on the same grid. Its SHA-256 is `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed`; the foreground matte SHA-256 is `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183`. The diagram shows declared bounds and centerlines; the renderer clips the actual alpha silhouettes to the exact walkway mask and foreground alpha.

See [receiver geometry](receiver-geometry.svg) and [source-state metadata](source-state-metadata.json).

## Installed captures

Each `*-final.png` is an unaltered capture from the final installed APK. Its paired `*-final-ui.xml` verifies the selected state, and the JSON sidecar records device and APK details.

| State | Capture | Result |
|---|---|---|
| Phoenix, Fri Dec 18, 10:07 AM MST, sunny | [morning](footprint-clear-morning-final.png) · [UI hierarchy](footprint-clear-morning-final-ui.xml) | Two separate receiver-anchored silhouettes are visible at normal full-screen scale. |
| Phoenix, Fri Dec 18, 12:39 PM MST, sunny | [high-midday](footprint-clear-midday-final.png) · [UI hierarchy](footprint-clear-midday-final-ui.xml) | Two separate silhouettes remain visible. |
| Phoenix, Fri Dec 18, 4:03 PM MST, sunny | [late afternoon](footprint-late-afternoon-final.png) · [UI hierarchy](footprint-late-afternoon-final-ui.xml) | Two separate silhouettes remain visible and follow the changed solar direction. |
| Chicago, Wed Dec 16, 10:31 AM CST, sunny, cloud fact 0% | [clear control](footprint-clear-cloud-control-final.png) · [UI hierarchy](footprint-clear-cloud-control-final-ui.xml) | Clear-source comparison frame. |
| Chicago, Thu Dec 17, 10:19 AM CST, cloudy/overcast, cloud fact 100% | [overcast](footprint-overcast-final.png) · [UI hierarchy](footprint-overcast-final-ui.xml) | Shadow contrast is visibly reduced relative to the clear control. |
| Phoenix, Thu Dec 17, 7:29 PM MST, clear night | [eligible bright Moon](footprint-bright-moon-final.png) · [UI hierarchy](footprint-bright-moon-final-ui.xml) | The Moon is visible; no strong natural shadow appears. This is permitted by the plan's “may show” language. The pillar inscription remains readable. |
| Phoenix, Tue Dec 8, 8:16 PM MST, clear night | [weak/below-horizon Moon](footprint-weak-moon-final.png) · [UI hierarchy](footprint-weak-moon-final-ui.xml) | No strong natural shadow appears. |

The final daylight and night captures also verify the four existing inscription lines at normal scale: `Welcome`, the selected location, its population, and precipitation percentage. Their text, placement, fit, and click target were not changed.

## Behavior and UI-artwork boards

- [Behavior board source](behavior-board.md) and [rendered behavior board](behavior-board.png).
- [UI-artwork board source](ui-artwork-board.md) and [rendered UI-artwork board](ui-artwork-board.png). It arranges original installed screenshots by state; the standalone captures remain the primary evidence.
- [Implementation review](footprint-implementation-review.md) records manual source review, exact commands and outcomes, state evidence, and limitations.

## Verification limits

The projection is a bounded 2D artwork convention, not measured 3D geometry. Coverage is limited to these two casters. Local artificial-emitter pool occlusion is **deferred and unassigned**. No automated tests were run, as required by the approved plan. Publication details are recorded in `.codex/approvals/222-oxls6-source-aware-shadows-publication.json`.
