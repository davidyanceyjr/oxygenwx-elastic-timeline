# OX-126 — Urban Park weekday refinement

## Outcome

The Urban Park wooden date sign now displays the complete title-case weekday, such as `Thursday`, on the arch. The uppercase spelled-out month and day remain on the crossboard, such as `DECEMBER 3`. The weekday is positioned over the lower line and follows the sign's counterclockwise perspective.

Final placement uses a 9 px left and 11 px down adjustment from the prior reference position, with a 2-degree counterclockwise slope. Date derivation remains tied to the authoritative selected instant in the selected location's IANA time zone. The accessible date description remains full weekday plus month/day.

Implementation is in `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkDateSign.kt`; focused coverage is in `app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkDateSignTest.kt`.

## Approval and boards

The product owner approved the implementation stage before board creation, then approved the exact behavior and UI artwork package on 2026-12-03. The UI artwork board was corrected to embed its Pixel captures directly after an initial display showed empty image panels; the corrected PNG was verified and displayed on `DISPLAY=:0` before approval.

Behavior package: `.codex/concepts/OX-126-urban-park-weekday-refinement/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`.

UI artwork package: `.codex/concepts/OX-126-urban-park-weekday-refinement/ui-artwork.svg`, `.png`, and `ui-artwork.md`, with before/after detail crops. Package fingerprints are recorded in `docs/ROADMAP.md` under OX-126.

## Verification and evidence

- Focused tests: `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest` — passed.
- Device build/install/launch: `python scripts/dev.py run --serial 8AKY0M32X` — debug build succeeded, installed, and launched on Pixel 3 XL serial `8AKY0M32X` at 1440 × 2960.
- Installed result: `.codex/test-artifacts/195-ox126-weekday-refinement/pixel-after.png` shows `Thursday` above `DECEMBER 3`.
- Pre-refinement reference: `.codex/test-artifacts/195-ox126-weekday-refinement/pixel-before.png` shows `SAT` above `DECEMBER 5`.
- The before/after captures use different selected dates and moments; they demonstrate the label treatment and placement, not identical forecast states. `pixel-after-saturday-check.png` is an intermediate placement capture and is not the final-position evidence.
- `git diff --check` — passed.

## Limits

Focused tests cover date formatting, local date boundaries, accessible date text, and final geometry. The device check inspected the installed Thursday state. Daily and hourly scrubbing were not re-exercised after the final position adjustment. No broad RTL, TalkBack, accessibility, alternate-device, or system matrix was run. Full-resolution device captures remain local under `.codex/test-artifacts/195-ox126-weekday-refinement/`; the board package contains embedded detail crops for review.
