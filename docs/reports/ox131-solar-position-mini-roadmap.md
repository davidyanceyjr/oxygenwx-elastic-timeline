# OX-131 — Location-aware Sun path and civil twilight

**Status:** This intake mini-roadmap fed canonical roadmap slice OX-131 and cycle `202-ox131-solar-position`. The owner selected the canonical workflow, approved both complete board packages, and accepted the recommended geometric-versus-apparent NREL reference resolution on 2026-12-09. Final plan review, activation, implementation, focused verification, and installed review are complete; see `docs/reports/ox131-solar-position-experimental-closeout.md` and `.codex/test-artifacts/202-ox131-solar-position/README.md`.
**Workflow:** Canonical roadmap slice OX-131; bounded plan `.codex/plans/202-ox131-solar-position.md`; evidence `.codex/test-artifacts/202-ox131-solar-position/`.
**Input reference:** `.codex/test-artifacts/202-ox131-solar-panorama/OX-131/preimplementation-pixel-reference.png`.

## Proposed slice

**Objective:** Use the selected location and absolute selected instant to calculate a typed solar position, use the supplied sunrise/sunset instants as event anchors, and replace fixed 45-minute dawn/dusk windows with civil twilight boundaries. Render the Sun along the scene's left-to-right easterly-to-westerly path without claiming that the artwork is a compass-accurate photograph.

**Dependencies:** Existing canonical location coordinates/timezone, daily Open-Meteo sunrise/sunset instants, and the shared selected-time scene reading. No new provider field is needed.

**Scope and constraints:**

- Keep provider sunrise and sunset as the only cue visibility anchors. Do not infer a missing event or move the selected instant.
- Calculate azimuth and geometric elevation from location coordinates and the selected `Instant`; use the IANA timezone only for local-date event selection and display.
- Carry the typed position in the shared scene reading. Keep astronomy calculations out of Compose/rendering and provider DTOs out of presentation.
- Use geometric elevation −6° as the civil twilight boundary. Between the supplied sunrise and sunset, retain DAY; before sunrise, classify DAWN down to −6°; after sunset, classify DUSK down to −6°; below −6° classify NIGHT. If either supplied event is absent or the pair is invalid, retain the existing unavailable/no-inferred-event behavior.
- Defer Blue Hour and any claim that authored sky color predicts atmospheric conditions.
- Use the documented NREL Solar Position Algorithm (SPA) as the proposed calculation, with published reference cases as focused validation points. Its precision is more than the artwork displays, but it gives a stable, reviewable reference model. [NREL SPA report](https://docs.nrel.gov/docs/fy08osti/34302.pdf). NOAA defines civil twilight as solar elevation −6° and distinguishes apparent rise/set from geometric horizon crossing. [NOAA glossary](https://www.gml.noaa.gov/grad/solcalc/glossary.html), [NOAA sunrise/sunset calculation](https://www.gml.noaa.gov/grad/solcalc/solareqns.PDF).

## Proposed implementation plan

1. Completed: prepare and obtain owner approval of the objective-specific behavior and UI artwork boards; finish the bounded plan, pass final review, and activate cycle 202 before implementation.
2. Add a pure solar-position model that accepts validated coordinates and an absolute `Instant`, returns typed geometric azimuth/elevation, and documents UTC/UT1/TT handling. Compare representative outputs with NREL's published SPA reference case, including its angle convention and time-scale inputs.
3. Carry canonical coordinates and the selected solar position into the shared scene reading without adding provider types to presentation. Continue selecting daily event anchors by the catalog's IANA local date.
4. Replace the fixed ±45-minute light intervals with the stated event-plus-elevation phase rules. Keep incomplete/missing event behavior unchanged.
5. Replace the fixed daytime sine arc with the owner-approved azimuth/elevation-to-scene mapping. Keep supplied rise/set instants as exact event anchors, preserve current cue visibility rules, and do not imply a compass-accurate camera bearing.
6. Add focused tests for published solar-position references, civil-twilight thresholds, local-date/DST event selection, missing events, and exact supplied rise/set anchors. Run the authorized focused tests and build; install on the connected Pixel 3 XL and capture the affected scene states.
7. Record actual commands/results, model/reference values, device and capture details, limitations, and final diff review in `.codex/test-artifacts/202-ox131-solar-position/README.md` and `docs/reports/ox131-solar-position-experimental-closeout.md`.

## Visual mapping decision

**Owner decision (2026-12-09):** The screen maps left-to-right from easterly to westerly. For each date with valid supplied sunrise and sunset events, calculate azimuth at those exact instants. Normalize azimuth to `[0°, 360°)` and unwrap the clockwise sunrise-to-sunset sweep across 0° as needed. Map that daily sweep to the artwork's left and right Sun-path endpoints, so the supplied events anchor the cue at those endpoints. Map geometric elevation linearly from the scene horizon to the top of the sky and clamp to the artwork bounds. This lets location and season shape the path while defining a scene projection rather than a real-world camera bearing. The two alternatives are closed and are not part of the proposed implementation.

This resolves the projection decision for the proposed implementation. The existing input capture's timeline selection reads **8:44 AM** on December 9 (the tower clock reads 9:36 AM); it is a pre-implementation composition reference, not an 11:57 AM capture or acceptance evidence.

## Exit and evidence target

**Proposed exit:** Focused solar-position reference checks pass; selected-time scene readings preserve canonical coordinates, selected `Instant`, local-date event selection, and supplied event anchors; installed Pixel evidence shows the selected mapping at dawn, midday, dusk, and night while preserving the existing missing-event behavior. The approved behavior/UI board package and the recorded evidence make the delivered behavior and appearance reviewable.

**Evidence target:** `.codex/test-artifacts/ox131-solar-position/`; retrospective report: `docs/reports/ox131-solar-position-experimental-closeout.md`.

**Approval outcome:** The product owner approved the behavior and UI artwork packages on 2026-12-09. Final plan review and cycle activation passed before implementation. The implementation outcome, exact checks, device evidence, and limitations are recorded in the linked cycle closeout report. This roadmap intake does not authorize a commit or push.
