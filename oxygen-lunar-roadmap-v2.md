> **Superseded:** This proposal has been reconciled into `docs/ROADMAP.md`. OX-LUN.1–OX-LUN.5 are recorded as completed experimental outcomes, and OX-LUN.6 is the current `NEXT` slice under cycle `206-oxlun6-urban-park-lunar-glow`. Its scope is Urban Park only: daylight Moon visibility at reduced opacity with no glow, existing cloud occlusion, and a fixed 1:1 rendered Moon/Sun diameter while leaving the Sun unchanged. See the current plan and boards under `.codex/plans/` and `.codex/concepts/OX-LUN.6-urban-park-lunar-glow/` for review.

# Oxygen — Lunar Rendering Roadmap

**Status:** Superseded proposal retained for provenance; canonical slice status and scope are recorded in `docs/ROADMAP.md` and cycle 206.

**Objective:** Replace the placeholder lunar path and fixed crescent with a location-aware Moon that follows the selected forecast instant, exhibits the correct phase and apparent illumination orientation, and renders as one coherent physical body using transparent PNG artwork.

**Authority:** `AGENTS.md`, `docs/ROADMAP_SPECIFICATION.md`, `docs/ROADMAP.md`, and the established scene contracts. SG.8 supplies lunar catalog facts; SG.9 establishes shared scene composition; OX-131 provides the solar-position precedent; OX-109 establishes cloud/celestial ordering. This workstream extends those outcomes without reopening completed slices.

## Slice list

| Slice | Outcome | Depends on | Status |
| --- | --- | --- | --- |
| OX-LUN.1 | Location-aware lunar astronomical model | SG.8, SG.9, OX-131 | PLANNED |
| OX-LUN.2 | Correct lunar path mechanics | OX-LUN.1 | PLANNED |
| OX-LUN.3 | Transparent lunar master artwork | SG.8 | PLANNED |
| OX-LUN.4 | Experimental phase rendering | OX-LUN.1, OX-LUN.2, OX-LUN.3 | PLANNED |
| OX-LUN.5 | Production lunar phase rendering | OX-LUN.2, OX-LUN.3, OX-LUN.4 | PLANNED |
| OX-LUN.6 | Lunar atmospheric integration | OX-LUN.5, OX-109 | PLANNED |

Artwork may proceed independently of the first two slices. Correct the path before introducing production phase rendering. IDs are provisional until canonical intake; do not assign NEXT or a cycle ID independently of the repository's workflow.

## Requirements shared by all slices

- The selected catalog location and absolute selected `Instant` are authoritative. No device-clock, animation-clock, or zoom-dependent astronomical state.
- Keep astronomy in pure Kotlin presentation/model code, projection in shared scene decisions, and drawing in the renderer. Do not introduce provider DTOs into Compose.
- Preserve the existing provider-backed daily lunar facts and replay semantics. Calculated instant-specific values must not be mislabeled as provider observations.
- The Moon is one physical-looking body: one consistent disc, stable surface geography, naturally curved terminator, coherent shading and no pasted-on crescent or offset dark circle.
- All production lunar image assets are transparent RGBA PNGs. No baked sky, clouds, stars or atmosphere. Glow is independent.
- Support daytime and nighttime visibility, forward and reverse scrubbing and unchanged cloud/foreground depth ordering. No AGSL-only dependency: Pixel 3 XL runs API 31 and the inspected app minimum is API 26.
- No unrelated scene, timeline, weather-provider or catalog redesign. Eclipses, detailed libration and Moon-driven environmental lighting/shadows are outside this workstream.

## Lunar rendering workstream

### OX-LUN.1 — Location-aware lunar astronomical model — PLANNED

**Objective/scope:** Establish a deterministic, offline lunar model alongside `SolarPosition.kt`. Evaluate a maintained Kotlin/JVM-compatible astronomy implementation (Astronomy Engine is a candidate; not yet approved). Calculate topocentric azimuth and geometric elevation from catalog coordinates and selected instant; calculate lunar phase angle/cycle fraction, illuminated fraction, waxing/waning state and observer-relative bright-limb orientation. Define angle conventions, time scales, observer elevation assumption, precision limits and null handling. Carry typed selected-instant values into `SceneReading` through `SemanticScenePlan.kt`. Retain provider lunar facts independently. Do not change the drawing or path in this slice.

**Depends on:** SG.8, SG.9, OX-131.

**Exit:** Model outputs agree with independent astronomical references within owner-approved tolerances for position, illumination and orientation; the same coordinates/instant produce the same results regardless of timeline zoom or direction; representative waxing, waning, daytime and nighttime cases are covered. Library choice and time/angle conventions are documented. Existing catalog and renderer behavior remain unchanged.

**Evidence:** `.codex/test-artifacts/<cycle-id>/README.md` (reference values, model outputs, tolerances, dependency decision and authorized verification results); `.codex/history/<cycle-id>.md`.

**Slice board(s):** Pending behavior board `.codex/concepts/OX-LUN.1-lunar-model-behavior-board.{dot,svg,png}`.

### OX-LUN.2 — Correct lunar path mechanics — PLANNED

**Objective/scope:** Replace `FirstCityTheme.lunarPosition()`'s fixed sinusoidal arc with an approved azimuth/elevation-to-scene projection. Use the scene horizon and variable lunar culmination rather than a fixed peak. Define horizontal mapping that handles azimuth wrap, northern/southern transits and cross-midnight progression without silently applying the Sun's clockwise-sweep assumption. Preserve the existing artistic horizon scale emphasis, distinguishing it from physical angular diameter. Use the existing placeholder Moon for installed review so path correctness is assessed independently of artwork.

Resolve the visibility/event contract before implementation: SG.8 currently requires a supported rise/set pair. Choose explicitly whether to retain that conservative rule or adopt calculated topocentric visibility for unpaired events and high-latitude cases, with a documented horizon/refraction convention. Provider event times remain available as supplied facts. Do not silently invent missing provider events or force disagreement between event anchors and calculated elevation into a misleading position. If event anchors are retained, define how they affect the projected endpoints and what happens when they disagree with the model. Handle catalog boundaries, local midnight, DST, no-rise/no-set cases and daytime visibility according to the approved rule.

**Depends on:** OX-LUN.1.

**Exit:** The placeholder Moon follows a deterministic variable-height path driven by calculated position, without unexplained midnight jumps, azimuth-wrap discontinuities or dependence on scrubbing direction. Rise/set, upper transit, daytime visibility and high-latitude behavior match the approved projection and event contract. Unavailable states are honest. Existing Sun, cloud order and forecast semantics remain intact.

**Evidence:** `.codex/test-artifacts/<cycle-id>/README.md`, installed Pixel 3 XL captures and reference comparisons for high/low transit, rise/set, daytime and cross-midnight selections; record any unreachable installed states separately; `.codex/history/<cycle-id>.md`.

**Slice board(s):** Pending behavior board `.codex/concepts/OX-LUN.2-lunar-path-behavior-board.{dot,svg,png}` and UI artwork board `.codex/concepts/OX-LUN.2-lunar-path-ui-board.png`.

### OX-LUN.3 — Transparent lunar master artwork — PLANNED

**Objective/scope:** Prepare an approved 512 × 512 square RGBA PNG lunar master with a centered disc, neutral grayscale tone, recognizable and consistent near-side surface geography, and painterly realism appropriate to Oxygen. Keep lighting suitable for later phase generation: no baked directional terminator, atmospheric color or glow. Produce a separate transparent `moon_glow.png`, matching the body center; document its independent bounds. Produce an eight-phase reference sheet from the same source and record the reproducible offline generation method, source provenance and asset reuse terms. The phase reference sheet guides appearance rather than prescribing a runtime implementation. Verify true alpha transparency and absence of background-colored edge halos.

**Depends on:** SG.8.

**Exit:** `moon_surface_neutral.png`, `moon_glow.png`, and phase references are approved; all production PNGs have the specified dimensions, RGBA transparency and documented registration. All references depict the same Moon, with stable landmarks and a convincing terminator, against both light and dark representative scene backgrounds. No runtime rendering technology is chosen here.

**Evidence:** `.codex/test-artifacts/<cycle-id>/README.md`, source/provenance record, alpha/dimension checks, neutral master and phase comparison sheet; `.codex/history/<cycle-id>.md`. Production asset paths are selected through the repository's existing asset conventions during planning.

**Slice board(s):** Pending behavior board `.codex/concepts/OX-LUN.3-lunar-artwork-behavior-board.{dot,svg,png}` and UI artwork board `.codex/concepts/OX-LUN.3-lunar-artwork-ui-board.png`.

### OX-LUN.4 — Experimental phase rendering — PLANNED

**Objective/scope:** Compare two bounded techniques on the actual target device, using the same approved master and calculated phase/orientation: (A) offline-generated transparent PNG sequences (evaluate 64 and 128 phases as candidates); (B) runtime illumination of the PNG with a calculated curved terminator and surface shading using an API-compatible bitmap/mask approach. Neither approach may rely exclusively on API 33+ RuntimeShader. Compare whole-body appearance, waxing/waning, near-new and full Moon, transition quality, edge compositing, bright-limb orientation and preservation of surface geography when orientation changes. A pre-rendered approach must document any whole-sprite rotation compromise and assess whether it meets the approved artwork contract. Evaluate faint earthshine as an optional treatment, not a prerequisite. Compare decoded bitmap memory, cache behavior, frame timing and scrub responsiveness with a reproducible baseline; agree measurement limits and visual acceptance before execution.

**Depends on:** OX-LUN.1, OX-LUN.2, OX-LUN.3.

**Exit:** An owner-approved rendering technique meets the unified-body and transparent PNG requirements and the agreed visual/performance criteria on the installed Pixel 3 XL. Record tradeoffs, compatibility with min API 26, and the selected caching/phase-resolution strategy. If neither technique meets acceptance, record the incomplete outcome and replan; do not silently choose one. Experimental code is not production authorization.

**Evidence:** `.codex/test-artifacts/<cycle-id>/README.md`, side-by-side installed captures, measured frame/memory results with device and method, and decision record; `.codex/history/<cycle-id>.md`.

**Slice board(s):** Pending behavior board `.codex/concepts/OX-LUN.4-phase-experiment-behavior-board.{dot,svg,png}` and UI artwork board `.codex/concepts/OX-LUN.4-phase-experiment-ui-board.png`.

### OX-LUN.5 — Production lunar phase rendering — PLANNED

**Objective/scope:** Replace the fixed crescent in the shared First City/Urban Park lunar cue path with the owner-accepted CPU-light renderer from OX-LUN.4. Carry the calculated instant's phase angle, illumination, cycle fraction, and bright-limb orientation through typed composition values sourced from `SceneReading.calculatedLunarState`; do not duplicate astronomy in Compose or use provider lunar facts as instantaneous rendering inputs. Shade the same transparent OX-LUN.3 master on a cancellable background worker, preserve its alpha and fixed surface geography, and retain the selected cue's corrected position, scale, horizon visibility, and layer order. Preserve the tested near-new illumination floor, support continuous phase changes from the selected instant, and keep bitmap retention within the approved 8 MiB cap (the OX-LUN.4 CPU candidate measured 6 MiB). Keep supplied daily lunar facts separate from calculated instant-specific values. Restrict production integration to the existing First City/Urban Park shared cue path; leave unrelated themes and the separate atmospheric glow to OX-LUN.6. **Owner selection (2026-12-10):** CPU light accepted for production integration; the production code change still requires its own implementation-stage approval.

**Depends on:** OX-LUN.2, OX-LUN.3, OX-LUN.4.

**Exit:** Installed scenes show the approved appearance across the lunar cycle, with correct waxing/waning and bright-limb orientation, a single coherent body, and deterministic phase changes during timeline scrubbing. The placeholder crescent is removed from the affected production path. Approved performance limits and missing-data behavior are preserved; no unrelated theme or timeline changes.

**Evidence:** `.codex/test-artifacts/<cycle-id>/README.md`, installed captures of eight named phase states and intermediate phases, orientation/daylight examples, scoped interaction and authorized verification results; `.codex/history/<cycle-id>.md`.

**Slice board(s):** Pending behavior board `.codex/concepts/OX-LUN.5-phase-renderer-behavior-board.{dot,svg,png}` and UI artwork board `.codex/concepts/OX-LUN.5-phase-renderer-ui-board.png`.

### OX-LUN.6 — Lunar atmospheric integration — PLANNED

**Objective/scope:** Add the independent transparent glow asset to the completed Moon. Drive its opacity and treatment from the approved lunar illumination, daylight and atmospheric inputs; suppress inappropriate daytime or new-Moon glow. Apply bounded atmospheric attenuation and horizon tint without modifying the master PNG or phase geometry. Preserve existing back-to-front ordering: sky/star field, celestial cues and their glow, clouds, skyline/middle-ground, foreground. Ensure occlusion of both body and glow by the scene's cloud and structural layers; no duplicate opacity reductions that undermine established cloud composition. Integrate only applicable scenes.

**Depends on:** OX-LUN.5, OX-109.

**Exit:** Installed clear, cloudy, overcast, daytime, nighttime and horizon scenes demonstrate appropriate glow, attenuation, color grading and occlusion. Astronomical position and phase do not change when weather treatment changes. The neutral lunar body remains coherent and forecast readability and scrubbing performance are preserved.

**Evidence:** `.codex/test-artifacts/<cycle-id>/README.md`, installed atmospheric comparison captures and scoped verification results; `.codex/history/<cycle-id>.md`.

**Slice board(s):** Pending behavior board `.codex/concepts/OX-LUN.6-lunar-atmosphere-behavior-board.{dot,svg,png}` and UI artwork board `.codex/concepts/OX-LUN.6-lunar-atmosphere-ui-board.png`.

## Pending owner decisions

| Decision | Resolution point |
| --- | --- |
| Astronomy dependency and reference tolerances | OX-LUN.1 board/plan |
| Provider rise/set anchors versus calculated visibility; projection and horizon convention | OX-LUN.2 board/plan |
| Lunar master appearance and provenance | OX-LUN.3 artwork review |
| CPU-light production integration; near-new treatment and performance in the installed scene | OX-LUN.5 implementation and acceptance |
| Final production orientation, new-Moon treatment and applicable theme scope | OX-LUN.5 board/plan |
| Glow, horizon tint and atmospheric attenuation | OX-LUN.6 board/plan |

## Workflow and handoff

This is roadmap intake, not a finalized implementation plan. Reconcile provisional IDs and ordering against `docs/ROADMAP.md` and `.codex/current.md` before insertion. Use the existing workflow to select the eligible NEXT slice, assign chronological cycle IDs, replace `<cycle-id>` and proposed board-path placeholders with concrete paths, and obtain objective-specific board approvals before plan finalization or activation. Each slice retains its own exit and evidence. Run only owner-authorized verification and record actual results/limitations; no installed acceptance claims without installed evidence. No repository edits, tests, device measurements or artwork approvals are asserted by this document.
