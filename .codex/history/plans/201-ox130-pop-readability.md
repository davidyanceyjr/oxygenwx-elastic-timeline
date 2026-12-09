# Cycle 201 / OX-130 — POP readability on the Urban Park sign

## Retrospective scope and sequence

The owner authorized the experimental reverse sequence: implement and verify first, then obtain approval of the implementation, prepare boards, and obtain board approval before evidence closeout. The owner approved the implementation and then both complete board packages. `.codex/current.md` remains IDLE; no prior open cycle or roadmap NEXT status was replaced.

## Objective

Improve readability and centering of the existing optional selected-location population line on the Urban Park sign. Keep `POP: <integer>` above “Welcome To,” within the projected upper foreground face. Preserve optional omission and all existing population data/selection semantics and other sign content.

Dependency: OX-129 (DONE).

## Implementation and acceptance

- Increase the POP text size while keeping the complete value readable within the upper sign face.
- Center the projected text region and keep it inside the face so the foreground-plane projection remains visible without clipping.
- When population is absent, omit the line. Keep “Welcome To,” city, and state as they are.
- Preserve location selection, forecast selection, weather facts, date/time, and other themes.
- The connected Pixel 3 XL shows the full, larger `POP: 2664452` line centered above “Welcome To.”

## Authorized verification and results

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest' --console=plain` — passed, 6 tests.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build/install/launch passed.
- Force-stop and relaunch on the Pixel 3 XL; final after capture shows the installed result.
- `git diff --check` — passed.
- Retained evidence and exact limits: `.codex/test-artifacts/201-ox130-pop-readability/README.md`.

## Approved board packages

Both packages were shown on display `:0` and approved by the owner on 2026-12-08.

Behavior package:

- `.codex/concepts/EXP-2026-12-pop-readability/behavior.dot` — `b184c5cf512b3a2fdaf46cd5098707e148a6b7dab2ac1803d0632c7a0791e829`
- `.codex/concepts/EXP-2026-12-pop-readability/behavior.svg` — `dfb3b57c7dd7df9498ab146337652d3a9bc3a3153c698cfb566461a301e1e271`
- `.codex/concepts/EXP-2026-12-pop-readability/behavior.png` — `89a7c09704b36ddf0276c70b5b30e9477a3fc6cb59aadbe17b1b5a27ea5a6cf4`
- `.codex/concepts/EXP-2026-12-pop-readability/behavior-contract.md` — `5ed49f230b0da987114e9b5d6ee576353e80dcea90703fb045aaa01893703602`

UI artwork package:

- `.codex/concepts/EXP-2026-12-pop-readability/ui-artwork.svg` — `b609ebcb22dacf6c6f930faf9106ffc1bd7138cb8e4d0b0e026bee04730269cd`
- `.codex/concepts/EXP-2026-12-pop-readability/ui-artwork.png` — `b72e3f8743035502cd4128ae1ccc795021adc90c6c76d10f1c387123abcfa0fc`
- `.codex/concepts/EXP-2026-12-pop-readability/before-pixel.png` — `cddcbb82b797745453930f1a8a36cb40f42195f97574e4f9b56b4e54db45efab`
- `.codex/concepts/EXP-2026-12-pop-readability/after-pixel.png` — `6bb68c4b9bc8ecee3f7d66f5b8ccb4f291ffaadc7c9101b36c06f684918bfefa`

## Closeout

Cycle 201 / OX-130 is complete with the result and verification limitations recorded in `.codex/history/201-ox130-pop-readability.md` and `.codex/test-artifacts/201-ox130-pop-readability/README.md`. OX-129 remains DONE. The cycle pointer remains IDLE.
