# Approved Plan: Moon Contrast and Urban Park Night Sky

**Status:** Owner-approved implementation completed for OX-LUN.10 (`215-oxlun9-moon-contrast-night-sky`). Gate 2 behavior and UI artwork packages were approved on 2026-12-16. The exact publication candidate is being prepared; Gate 3 approval is pending.

## Owner request and approval

On 2026-12-16, the owner reported that the Moon at **Wed Dec 16, 7:12 PM** on the connected Pixel has an acceptable dark side, but the reflected side is too dim to make the Moon and its effect on the night sky feel strong enough. The owner approved the bounded plan in chat and asked that it be saved for implementation in the next session.

## Objective

Improve the Moon's lit-side contrast across all phases and make its contribution to the Urban Park night sky more perceptible, while retaining the existing dark-side appearance, surface detail, correct phase geometry, and scene behavior.

## Approved scope

1. Create an Urban Park-only Moon master variant, derived deterministically from the existing source. Lift the lit surface tones while preserving the dark-side level, texture, orientation, and visible terminator. Keep First City on its current Moon master.
2. Keep using the existing phase renderer for all eight canonical phases and continuous intermediate phases. Confirm that the corrected lit-side treatment reads properly through the full phase range.
3. Tune the Urban Park selected-time night Moonlight so the sky fill is clearer at higher lunar illumination and responds appropriately to phase and elevation. Keep it local to the Moon and nearby sky; do not create a broad sky wash.
4. Prevent the added Moonlight from brightening daytime scenes or scenes where the Moon is below the horizon. Preserve cloud occlusion and existing new-Moon glow cutoff.

## Exclusions

- Changes to First City rendering, Moon geometry or size, phase calculations, weather facts, timeline behavior, solar lighting, or scene layout.
- A broad night-sky brightness change, a flat white Moon disk, or changes to the Moon's dark-side level.
- Automated tests. They are not authorized for this slice.
- Commit, push, or publication. Those require the separate publication gate.

## Acceptance evidence

- On the connected Pixel `8AKY0M32X`, capture a before/after comparison of the same Urban Park state at Wed Dec 16, 7:12 PM.
- Capture the installed Urban Park scene across all eight canonical phases, using suitable nighttime/elevation states where available. Confirm correct waxing/waning orientation and terminator, increased reflected-side brightness, preserved shadow and surface texture, and an appropriately stronger local sky effect.
- Inspect representative intermediate phases to ensure the transition remains continuous.
- Confirm that daylight and below-horizon states receive no added Moonlight, cloud occlusion remains effective, and the existing new-Moon glow cutoff remains intact.
- Run the deterministic lunar artwork generation/check workflow and record the actual command and result.
- Build and install the app on the connected Pixel, then capture full-resolution evidence from the installed product. Record each command and whether it passed, failed, or was not run.

## Relevant starting points

- `app/src/main/java/com/oxygen/weather/timeline/ui/LunarPhaseBitmapRenderer.kt` — loads the neutral Moon master and renders the phases.
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` — shared Moon rendering paths, Urban Park Moonlight ambient effect, and selected-time Moon draw call.
- `app/src/main/res/drawable-nodpi/moon_surface_neutral.png` — current neutral Moon master.
- `artwork/lunar/phase-reference-sheet.png` — current eight-phase visual reference.

## Implementation checkpoint

- **Scope/cycle:** Moon contrast and Urban Park night sky; stable slice OX-LUN.10, cycle `215-oxlun9-moon-contrast-night-sky`.
- **Stage:** Implementation and authorized verification are complete. The owner approved the behavior and UI artwork board packages at `.codex/concepts/OX-LUN.10-moon-contrast-night-sky/` on 2026-12-16. Gate 3 publication approval is pending.
- **Approval:** Gate 1 was approved by the owner on 2026-12-16. The implementation stayed within the approved scope. No automated tests were run because they were not authorized.
- **Implementation/evidence:** The Park-only master and local night fill are implemented. `python scripts/lunar_artwork.py` and `python scripts/lunar_artwork.py --check-only` passed. The installed app build/install command `python scripts/dev.py run --serial 8AKY0M32X --activity com.oxygen.weather.timeline.data.debug.DebugLunarProductionSceneActivity` passed (Gradle `BUILD SUCCESSFUL`, streamed install `Success`, activity launched). Full-resolution before/after and daylight captures, phase captures, and matching UI hierarchies are under `.codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/`.
- **Evidence limits:** The before/after main-app captures are 41 seconds apart; the after state is 12 seconds before 7:12:00 and the mural label rounds down to 7:11 PM. Dedicated installed below-horizon and cloud-occlusion frames were not captured; those behaviors are documented from the source guards and layer order. The debug phase harness uses synthetic scene data without solar events, so its backgrounds are not evidence of night lighting.
- **Next action:** Inspect the prepared Git candidate and request Gate 3 owner approval bound to its exact file set, commit message, remote, and branch. Do not commit or push before that approval.
- **Publication:** Not authorized; no commit, push, or publication has occurred.
