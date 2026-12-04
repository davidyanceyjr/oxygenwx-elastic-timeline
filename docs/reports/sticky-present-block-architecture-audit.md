# Sticky Present Block — architecture audit and concept proposal

Date: 2026-12-04
Status: **Proposed; owner review pending. No production implementation.**
Input: `sticky_now_block_roadmap.md` (local, untracked task brief).
Workflow: owner-authorized reverse-order experiment; repository cycle pointer remains `IDLE`.

## Summary

The successor has two timeline surfaces with separate state and coordinate owners:

1. The active catalog route in `MainActivity.kt` uses `CatalogTimeLabScreen.kt`, `CatalogActivationCoordinator`, absolute `Instant` selection, and `InstantTimeAxis`.
2. The fixture/debug route uses `TimeLabScreen.kt`, `ForecastSource`, fractional hour selection, and `ElasticTimeAxis` through `ElasticForecastTimeline.kt`.

The brief names live, recorded, simulated, and fixture time authority, so the proposal covers both routes. Keep their axis mappings and selection owners separate. Resolve the present interval from the route's existing time authority, project its bounds through that route's existing axis, and render the existing day/hour content once at either its natural or docked location. A block press returns through the existing callback; ordinary tape taps, double taps, drags, and the fixed selected-time playhead keep their current meanings outside the block.

The visual proposal uses an opaque deep-teal block with a mint outline to distinguish present time from the existing gold selected-time playhead. It adds no “Now” text, icon, visible button, or scene artwork. This is a concept for owner review, not an approved treatment.

## Repository findings

### Timeline surfaces and time ownership

| Surface | State owner and time source | Existing return target | Coordinate owner |
| --- | --- | --- | --- |
| Active catalog | `CatalogActivationCoordinator` owns `ActiveCatalogSelection.selectedInstant`; `selectInstant` rejects stale view generations and clamps to the active interval. | `MainActivity.kt` passes `clock.instant()` for `CatalogOrigin.LIVE`; SIMULATED and REPLAY use `recording.catalog.asOf`. | `CatalogTimeLabScreen.kt` maps `Instant` values through `InstantTimeAxis`. |
| Fixture/debug | `TimeLabScreen.kt` owns `selectedHour`, `focusDay`, and `precisionMode`. `ForecastSource` carries fixture hours and an optional reference index. | `resetToReference` uses `referenceIndex`; otherwise `returnToNow` maps `LocalDateTime.now()` relative to the first fixture hour, then clamps. | `ElasticForecastTimeline.kt` maps fractional hour offsets through `ElasticTimeAxis`. |

`CatalogActivationCoordinator.chooseSelectedInstant` uses the prior selected instant when retaining a selection across a data refresh; for a new activation it chooses live `Clock.instant()` or recording `asOf`, then clamps. The sticky block must be derived independently and must not update this selected instant as time advances.

`AppClock` and `MainActivity` supply an injected UTC `Clock`; `CatalogActivationCoordinator` also uses its injected clock for requests and selection reset. The current tree has no observable clock tick or lifecycle-aware current-time stream for the timeline. A future live block therefore needs an update trigger. Recommendation: update on the next relevant local-day/hour boundary and immediately when the active screen resumes. That keeps the current interval correct without high-frequency polling and does not create a second clock authority.

### Existing geometry and drawn content

- Active catalog daily geometry uses elapsed-time projection at `55 dp / 24 hours`; the hourly scale uses `48 dp / hour`. The daily local-date label is placed at local midnight and representative symbol/high content at the day's overview anchor (normally local noon). Hourly symbols are drawn at each supported hour's `:30` midpoint. The rail is at 73 dp inside a 148 dp Canvas. `InstantTimeAxis.localDayBounds` already models 23- and 25-hour local days; those real bounds must be projected rather than assuming every local day is exactly 55 dp.
- Active catalog axis mapping is anchored on the selected instant and fixed center playhead. The current `xFor` mirrors the result for RTL. Block geometry should use the existing mapper for both interval endpoints and clamp only the displayed block position; it must not alter axis mapping or selection.
- Fixture/debug uses compact day geometry and uniform hourly geometry from `ElasticTimeAxis`. Its selection is a fractional hour offset from the fixture's first record; the renderer has its own day labels, symbols, hour ticks, and selected-time cue. Preserve this separate mapping and current RTL behavior.
- The current renderers draw timeline content inside a Canvas. A docked interval that is partly or fully outside the viewport cannot be made correct by drawing only a border at the edge: the renderer must draw that interval's existing content at the displayed bounds, suppress its natural-position copy while docked, and provide an opaque backing so underlying content cannot show through it.

### Gesture and accessibility ownership

- The active catalog readout uses a horizontal drag and double tap; double tap calls `onReturnToNow`.
- The active catalog timeline Canvas owns horizontal scrubbing and the daily/hourly double-tap contract. P.2.17 makes ordinary timeline single taps a no-op. P.2.22 uses daily double tap to choose the touched date's 7 AM and enter hourly; hourly double tap returns to daily while preserving the selected instant.
- The fixture/debug timeline has parallel scale and scrub mechanics on `ElasticForecastTimeline`; its main display owns the existing return-to-now double tap.
- The active timeline exposes one merged Button semantic node with selected forecast content, current scale, “Browse forecast values”, and scale/browse custom actions. It does not currently expose “Return to now” there. A custom action on this existing semantic node is the narrowest proposed non-gesture route; no visible button is needed.

A single tap on the present block conflicts with the existing timeline single-tap no-op and must be an explicit, block-scoped exception. The proposal delays single-tap completion until the existing double-tap window resolves: a recognized double tap keeps the established scale behavior and does not also reset selection; a completed single tap on the block invokes return-to-present; a drag continues to scrub. Single taps elsewhere remain no-ops.

## Behavior contract reconciliation

- **Selection is authoritative and absolute.** `docs/SPECIFICATION.md` requires the selected instant to remain independent of scale/zoom. The block is a separate present-time reference; moving or refreshing it never changes selection.
- **Reset source is origin-specific.** The experience specification's T07 contract targets current time for LIVE, including stale LIVE data, and `catalog.asOf` for SIMULATED/REPLAY; fixture behavior retains its `ForecastSource` reference/current-time rule.
- **Gesture changes are bounded.** The block's completed single tap is a new exception only inside the displayed block. Preserve P.2.17 timeline single-tap no-op elsewhere, P.2.22 daily/hourly double taps, continuous drag scrubbing, and the main-view return gesture.
- **Accessibility remains non-visual.** Add a “Return to now” custom action to the existing timeline semantic surface; do not add a visible row or button. The current timeline lacks this action despite the experience-level T12 non-gesture return criterion, so the work should close that narrow gap.
- **Out-of-range discrepancy needs an owner decision.** The specification requires an adjustment notice when a live return target lies outside the catalog interval. The current `MainActivity` callback calls `CatalogActivationCoordinator.selectInstant`, which clamps silently; the coordinator does not report whether clamping occurred. The proposal hides the present block when its exact interval is unsupported rather than mislabeling a boundary day/hour. The return action should remain available, but a slice must resolve the notice gap rather than claim it already exists.
- **No scene or forecast changes.** Do not change weather meaning, data, themes, the selected-time source, layer order, or scene artwork. Contrast must keep block content legible against the current timeline background.

## Proposed implementation ownership

| Concern | Proposed owner | Boundary |
| --- | --- | --- |
| Resolve current interval identity | New pure presentation helper, with explicit inputs for source, instant/reference, zone, scale, and supported range | No clock reads, selection writes, UI state, or weather projection inside the helper. Daily catalog bounds use `InstantTimeAxis.localDayBounds`; hourly identity uses absolute start/end instants. Fixture identity uses its existing fractional-hour source. |
| Project interval and docked display bounds | New pure geometry helper beside the presentation axes | Call existing axis mappers; preserve natural time mapping, fixed playhead, and selection. Return natural vs left/right-docked bounds and whether the natural copy is suppressed. |
| Update live present source | Existing owner that already has the injected `Clock`, with lifecycle-aware state exposed to the screen | Read the existing Clock. Update at the next local day/hour boundary and on resume; don't add a second clock or continuous polling. |
| Draw/relocate block | `CatalogTimeLabScreen.kt`'s `CatalogForecastTimeline` and `ElasticForecastTimeline.kt` | Keep each renderer's current day/hour content and mapping. Render the present block once; use an opaque dock backing and prevent source/underlay overlap. No scene-layer changes. |
| Tap/drag arbitration and accessibility | Existing timeline pointer handlers and semantics in `CatalogTimeLabScreen.kt` / `ElasticForecastTimeline.kt`; existing callback path in `MainActivity.kt` / `TimeLabScreen.kt` | Block single tap returns after double-tap arbitration; recognized double taps and drags keep existing behavior. Add a custom return action, not a visible control. Handle clamping notice as a distinct, observable result. |

Avoid a shared renderer abstraction initially: the two surfaces have different state models and time axes. Share only a pure interval/geometry contract if it accepts each surface's explicit mapping inputs without weakening either axis owner.

## Candidate implementation slices and traceability

These are proposed roadmap slices derived from the sticky task brief. They are not yet added to `docs/ROADMAP.md`, and no cycle is active.

| Slice | Objective and exit | Requirements / evidence |
| --- | --- | --- |
| SPB-01 Present temporal identity | Deterministically resolve the containing daily or hourly interval for live, recorded, simulated, and fixture sources; handle active-zone DST, repeated hours, and unsupported now without changing selection. | Unit tests for ordinary intervals, exact boundaries, local midnight, other zones, DST gaps/overlaps, source-specific reset targets, and out-of-range behavior. Owners: new pure helper; `InstantTimeAxis`; `ForecastSource`. |
| SPB-02 Sticky geometry | Calculate natural and displayed interval bounds for both existing axes; clamp the whole block at left/right edges and preserve the original mapping. | Unit tests for undocked, exact contact, left/right dock, undock, rapid movement, both scales, RTL, narrow widths, and invalid geometry. Owners: new pure geometry helper; both axis APIs. |
| SPB-03 Block rendering | Render the approved complete day/hour content at natural or docked bounds, once, with a backing layer that hides underlying content. | Installed captures for daily/hourly natural and both dock sides; verify no duplicate block, lost content, overlap, or illegible text. Owners: the two existing timeline renderers. Depends on SPB-01/02 and approved UI board. |
| SPB-04 Gesture and return | Add block-only single-tap return, preserve drags/double taps, expose non-gesture return, and communicate out-of-range clamping. | Focused tests for block tap at center/edges, drag from/through block, recognized double taps, repeated/canceled gestures, already-present tap, stale generation, accessible action, and clamp notice. Owners: existing timeline handlers, semantics, coordinator callback. Depends on SPB-01/02/03. |
| SPB-05 Runtime transitions | Keep current interval and hit bounds correct across local hour/day boundaries, scale changes, location/zone changes, catalog replacement, lifecycle resume, and gesture-time clock advance. | Deterministic clock tests for boundary transitions, daylight-saving changes, active-location/catalog generation changes, and callback immediately around a boundary. Update only at needed boundaries and on resume. Depends on SPB-01/02/04. |
| SPB-06 Integration audit | Reconcile every approved requirement to implementation and evidence; verify regressions and installed states. | Requirement trace, focused automated tests, build/install, Pixel 3 XL daily/hourly and interactions, performance and supported themes, exact limitations. No unconditional acceptance while requirements remain unverified. Depends on prior slices. |

The shared behavior board makes each SPB slice independently reviewable. The UI board covers SPB-03 and shows proposed natural and docked appearances. Every formal roadmap entry will need the approved package fingerprints recorded separately before a plan is finalized.

## Risks and open decisions

1. **Out-of-coverage return:** Recommended behavior is no present block when the exact present day/hour is outside the active interval. Keep return available and show the required clamp adjustment. The current callback clamps silently; decide whether that notice repair belongs in SPB-04 or a preceding bounded slice.
2. **Double tap on block:** Recommended behavior is that a recognized double tap preserves current scale semantics; only a completed single tap returns. Confirm the recognition delay on the block is acceptable.
3. **Visual styling:** Review the proposed opaque deep-teal fill and mint outline against the gold selected-time cue. The no-label/no-visible-button constraint is inherited from the task brief.
4. **Surface coverage:** The sticky brief names all time authorities, and the product specification defines both active-catalog and fixture/debug surfaces. Recommendation: include both active and fixture/debug renderers, while preserving their separate state/axis owners.
5. **Clock/lifecycle updates:** There is no current timeline clock stream. Confirm boundary-only updates plus resume are sufficient; this supports hour/day identity without high-frequency polling.

## Baseline verification and evidence

The baseline is the committed tree after the neutral base-layer update (`8d35ad4`), before any sticky-block production changes:

- `python scripts/dev.py workflow` — passed, `IDLE`.
- `python scripts/dev.py test` — 275 tests completed, 2 skipped, 6 failed. Failures: three `SimulatedCatalogSourceTest` assertions, one `DebugOx05AstronomySidecarTest` assertion, one `OpenMeteoCatalogMapperTest` class cast, and `ScenePackResourceValidatorTest` due unset `OX91_PACK_BASELINE_ARTIFACT`. These failures are outside this feature audit; no tests were modified.
- `python scripts/dev.py build` — passed.
- `python scripts/dev.py run --serial 8AKY0M32X` — passed on Pixel 3 XL (`crosshatch`).
- Existing installed reference: `.codex/test-artifacts/experimental-neutral-layers-2026-12-04/pixel-after.png`; timeline crop used by the concept board: `.codex/test-artifacts/experimental-sticky-present-block-2026-12-04/oxygen-timeline-reference-crop.png`.
- No sticky-block behavior has been installed or accepted; no interaction or accessibility checks for this proposal are claimed.

## Review package

- Behavior contract proposal: `.codex/concepts/sticky-present-block/behavior-board.dot` with SVG and PNG renders.
- UI concept proposal: `.codex/concepts/sticky-present-block/ui-artwork-board.svg` with PNG render.
- The package is proposed and not yet owner-approved. Workflow remains `IDLE`; the canonical roadmap and the local sticky task brief have not been changed.
