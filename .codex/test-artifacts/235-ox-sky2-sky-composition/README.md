# OX-SKY.2 implementation evidence

Cycle: `235-ox-sky2-sky-composition` · device: Pixel 3 XL (`8AKY0M32X`) · Android 12 · Park: Killen, AL · 1440×2960.

## Actual result

A DEBUG-only Park sky profile control selects the default or fixed alternate palette. The active profile is visible in the installed UI hierarchy. The alternate values are passed only as the optional Park `alternateSkyPalette` argument and drawn after the weather sky base inside `SKY_UNDERLAY`, when both the sky and selected-time lighting frame exist. Existing rain wash, selected-time frame, receiver-grade inputs, cloud tint, celestial positions, ambient-light input, text surfaces, and non-Park routes remain outside this argument.

The optional argument defaults to null. The null/default branch leaves the existing selected-time draw and missing-sky fallback intact. No public schema or profile persistence/activation was added.

## Matched installed states

The owner clarified that exact one-minute matching is unnecessary: a tap within 15 minutes is sufficient for this proof. The existing hourly forecast browser was inspected, but its rows use recorded forecast instants and the noon row did not match the reference closely enough. Timeline taps therefore selected the recorded instants below. All offsets are within 15 minutes.

| State | OX-SKY.1 reference | Recorded selected instant | Offset | Matching weather facts |
| --- | --- | --- | ---: | --- |
| Daylight | 11:58:19 AM CST | 12:04:00 PM CST | +5m41s | 42°, Mostly sunny, precip 0%, feels 34°, W 9 mph |
| Dusk / blue hour | 5:38:09 PM CST | 5:33:08 PM CST | −4m59s | 38°, Partly cloudy night, precip 3%, feels 33°, W 5 mph |
| Night | 10:44:19 PM CST | 10:47:19 PM CST | +3m00s | 31°, Clear night, precip 0%, feels 25°, NW 3 mph |

An earlier dusk candidate at 5:40:37 PM CST was also within 15 minutes, but appeared to cross the Dusk Blue Hour/Night boundary. The final dusk evidence uses 5:33:08 PM, which is before the boundary. The UI hierarchy proves the selected instant, weather facts, and profile label. It does not expose semantic mode; the dusk/blue-hour mode is characterized from the recorded instant, the source projection boundary, and rendered state.

Default and alternate pairs, JSON metadata, and UI hierarchy XML are in [`captures/`](captures/). Reverse scrub XMLs are `reverse-dusk-533.xml` and `reverse-night-533.xml`; toggle evidence is `dusk-bluehour-default-toggle.xml` and `dusk-bluehour-alt-return.xml`; world switch/return evidence is `living-urban-park-533.xml` and `world-return-533.*`. Park return preserves 5:33:08 PM and alternate profile. `world-return-533.png` differs from the matched dusk alternate screenshot by normalized MAE 0.000194308, consistent with no stale palette after returning.

## Default and alternate comparison

Full-frame normalized MAE from `magick compare -metric MAE`:

| State | Default vs alternate |
| --- | ---: |
| Daylight | 0.016781 |
| Dusk / blue hour | 0.00588252 |
| Night | 0.0203142 |

The three default screenshots were also compared visually and by image metrics with accepted OX-SKY.1 captures. Small differences remain; the selected instants differ by the offsets above and the scene has dynamic content. This is evidence of close default appearance, not exact pixel equality at an identical instant.

## Source contract

- `CatalogTimeLabScreen.kt`: DEBUG control and Park-only handoff of `SelectedTimeSkyPalette(0x663D638E, 0x66C28368)`.
- `AtmosphericScene.kt`: optional `alternateSkyPalette` defaulting to null; weather sky base, guarded alternate draw, then existing rain wash; no-sky fallback remains `drawCityWorld(firstCity.treatment)`.
- `SelectedTimeLighting.kt`: existing selected-time mode and palette projection remain authoritative.
- `UrbanParkComposition.kt`: existing ordered layer roles remain the ordering contract.

The two finite packed-ARGB fields (`skyTint`, `horizonTint`) are recorded as candidate appearance fields for later PACK.1 consideration. They are a debug proof fixture, not external authoring or activation.

## Verification commands and results

- `python scripts/dev.py run --serial 8AKY0M32X` — **PASS**, debug build, install, and launch. Repeated after the top-left control adjustment — **PASS**.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output <path> --state <selected recorded instant and profile> --metadata <path>` — **PASS** for the six final matched captures. Each capture has matching device metadata and UI XML.
- Timeline selection, default/alternate toggle, alternate-active reverse scrub, Park → Living Urban Park → Park return — **PASS**; XML records selected instants and active profile labels. See files listed above.
- `magick compare -metric MAE` — **PASS**, values recorded above.
- `git diff --check` — **PASS** after source changes. Documentation files are reviewed below; final check is pending.
- Automated tests — **NOT RUN**; not authorized.

## Limits and gate state

The installed proof is DEBUG-only and uses archived forecast data on one device. It does not establish release behavior, LIVE-provider behavior, exact-instant equivalence, automated test coverage, or a perceptual threshold. The selected instants are within the owner-approved ±15-minute window. The semantic dusk mode is inferred from time/source/rendered state because UI XML does not expose it.

The implementation evidence and behavior/UI board package are prepared for Gate 2 owner review. This package records no board approval and makes no publication claim.
