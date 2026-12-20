# OX-LS.6 receiver-footprint implementation review

**Result:** approved-scope implementation verified on the final installed APK. The footprint-width correction produces distinct daylight silhouettes in the required morning, high-midday, and late-afternoon samples. Gate 2 behavior and UI-artwork approval remain pending.

## Change reviewed

The two receiver-space footprint widths in `UrbanParkComposition.kt` changed from 92/108 px to 52/58 px. The approved anchors stay at `(585,1260)` and `(482,1226)`. Narrowing the footprints opens a source-space gap between the caster centerlines across the morning and late-afternoon source angles, where the earlier wider forms nearly met. No caster contour, source formula, anchor, cap, source strength, cloud multiplier, contact-shadow term, receiver mask, eligibility rule, or contribution order changed.

## Installed visual results

All listed screenshots below came from the final APK SHA-256 `c801baa9601dd926502e351f8ae31b79093d63cb89e884b93ef579f452a40d8b` on Pixel 3 XL `8AKY0M32X` (Android 12, 1440 × 2960). Paired accessibility XML confirms each selected state.

| Acceptance evidence | Capture and state | Result |
|---|---|---|
| Clear morning | [capture](footprint-clear-morning-final.png), [UI hierarchy](footprint-clear-morning-final-ui.xml), [metadata](footprint-clear-morning-final-metadata.json); Phoenix Fri Dec 18, 10:07:55 AM MST, sunny | **PASS.** Two separate silhouettes are visible at normal full-screen scale and extend away from the Sun direction. |
| High midday | [capture](footprint-clear-midday-final.png), [UI hierarchy](footprint-clear-midday-final-ui.xml), [metadata](footprint-clear-midday-final-metadata.json); Phoenix Fri Dec 18, 12:39:07 PM MST, sunny | **PASS.** Both caster shapes remain separate and attached. |
| Late afternoon | [capture](footprint-late-afternoon-final.png), [UI hierarchy](footprint-late-afternoon-final-ui.xml), [metadata](footprint-late-afternoon-final-metadata.json); Phoenix Fri Dec 18, 4:03:34 PM MST, sunny | **PASS.** Both shapes remain discernible as the projected direction turns across the walkway. |
| Cloud attenuation | [clear control](footprint-clear-cloud-control-final.png) and [overcast](footprint-overcast-final.png), each with paired UI XML and JSON metadata; Chicago Dec 16 10:31 CST (0% cloud fact) and Dec 17 10:19 CST (100% cloud fact) | **PASS.** The clear frame shows stronger direct-shadow contrast; the overcast frame is visibly weaker. The selected hours differ by 12 minutes and dates by one day; both states use the same Chicago scene and the same source formula. |
| Eligible bright Moon | [capture](footprint-bright-moon-final.png), [UI hierarchy](footprint-bright-moon-final-ui.xml), [metadata](footprint-bright-moon-final-metadata.json); Phoenix Thu Dec 17, 7:29:37 PM MST | **PASS.** Moon state is above horizon and above the illumination cutoff. No strong natural shadow is visible; the plan allows restrained or absent visible shadowing for this eligible state. |
| Weak/ineligible Moon | [capture](footprint-weak-moon-final.png), [UI hierarchy](footprint-weak-moon-final-ui.xml), [metadata](footprint-weak-moon-final-metadata.json); Phoenix Tue Dec 8, 8:16:34 PM MST | **PASS.** Moon is below horizon and below the `0.005` illumination cutoff; no strong shadow appears. |
| Stone-pillar inscription | Visible in all daylight/night full-screen captures, including the morning and bright-Moon states above | **PASS.** All four existing lines remain legible at normal scale without clipping or overlap. No wording or placement changed. |

## Source-derived behavior checks

- Solar source direction remains `h = (2 × sunrise-to-sunset progress − 1) × cos(elevation)`. Lunar source direction remains `h = −sin(azimuth) × cos(elevation)`. The shared projection points along normalized `(-h, 1)` and uses `280 × (1 − sin(elevation))`, clamped to `[0,280]` source pixels.
- The same two mask assets are used for solar and lunar passes. Each directional response is isolated; the current response is removed only inside the two projected silhouettes, then one capped neutral-contrast layer is applied to their union. The exact walkway receiver mask and foreground alpha clip the result.
- Solar contrast stays capped at `0.48`; its existing cloud multiplier remains `.35 + .65 × cloudAttenuation`. At the selected Chicago samples, solar source strength is about `.384` clear and `.370` overcast, so computed contrast alpha is about `.184` clear and `.062` overcast, roughly 66% lower under the 100% cloud fact.
- Lunar contrast stays capped at `0.24`, proportional to illumination, and is omitted at or below `0.005`, below horizon, or outside nighttime eligibility. At the bright-Moon sample the source metadata is azimuth `195.95478°`, elevation `61.04523°`, illumination `.58784154`; its projected length is about 35 source pixels and its capped source-conditioned contrast alpha is about `.123`. The weak sample is azimuth `258.94790°`, elevation `−37.94017°`, illumination `.00184091`, so no lunar shadow response is resolved.
- Contact shadows remain fixed at the two receiver anchors, opacity at most `.12`, feather radius 4 px. Directional silhouettes retain 12 px feathering.
- `UrbanParkArtificialEmitter.kt` is unmodified. `UrbanParkComposition.kt` still places `NIGHT_FALLOFF`, contact shadows, emitter air glow, bulbs, and pools in the same order. Natural shadow response remains in the existing foreground solar/lunar path before the later OX-LS.5 emitter contributions. OX-LS.5 source contribution behavior is therefore unchanged by this slice.
- The projection function is pure for the same source state, and validates finite inputs and a maximum length of 280 px. Mask clipping is implemented with the exact receiver and foreground masks; installed captures show no spill onto the pillar, banner, sky, Moon, or water.

## Exact commands and results

- `./gradlew :app:assembleDebug` — **PASS**, final build.
- `adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk` — **PASS**, final APK installed.
- `adb -s 8AKY0M32X pull /data/app/~~BH55LmgNj6q8TiIWj0hQRg==/com.oxygen.weather.timeline-kJac7d2A-ACQk__S9W3c-w==/base.apk /tmp/oxls6-installed-final.apk` — **PASS**.
- `sha256sum app/build/outputs/apk/debug/app-debug.apk /tmp/oxls6-installed-final.apk` — **PASS**, both equal `c801baa9601dd926502e351f8ae31b79093d63cb89e884b93ef579f452a40d8b`.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output <capture> --metadata <sidecar> --state <verified state>` — **PASS** for every `*-final.png` capture listed in the evidence README.
- `adb -s 8AKY0M32X shell uiautomator dump /sdcard/<state>.xml` and corresponding `adb pull` — **PASS** for every `*-final-ui.xml`; sidecars quote the paired accessibility evidence.
- `git diff --check` — **PASS**.
- Automated tests — **NOT RUN**, as required by the approved plan.
- Commit/push — **NOT RUN**; Gate 3 has not been approved.

## Limits and outstanding gates

The renderer covers exactly the two approved natural casters. It does not implement local artificial-emitter pool occlusion; that capability is **deferred and unassigned**. Geometry is illustrative 2D artwork projection. Gate 2 requires owner approval of the complete behavior and UI-artwork package. Gate 3 requires separate approval bound to the exact Git change set, commit message, remote, and branch.
