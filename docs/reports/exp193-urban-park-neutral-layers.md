# EXP-193 — Urban Park neutral base layers

## Purpose

Install the supplied neutral Background, MiddleGround, and Foreground layer exports as the three planes used by the Urban Park scene.

## Result

The three supplied PNGs replaced the runtime background, middleground, and foreground matte resources. The scene composition code and forecast behavior were unchanged. Source and installed hashes matched. The app built, installed, launched, and rendered on the connected Pixel 3 XL; before/after captures and the behavior/UI boards are retained under `.codex/test-artifacts/193-urban-park-neutral-layers/` and `.codex/concepts/`.

## Verification

`python scripts/dev.py build` passed. `python scripts/dev.py run --serial 8AKY0M32X` installed and launched the APK. `python scripts/dev.py test` completed 274 tests (2 skipped) with 6 failures. They concern a missing `OX91_PACK_BASELINE_ARTIFACT` variable and catalog/fixture expectations unrelated to these drawable replacements. The full test suite therefore remains red; details are recorded in the evidence README.

## Limits

Only the installed main screen was captured. No timeline gestures or location selector interactions were part of this artwork-only task. The app was installed on the connected device; no release build was produced.

## Visual observation

The installed capture shows the new water tower larger than the baseline, with the right-side lamp/banner close to the crop edge. The screenshot and comparison board preserve this for product-owner review; this capture records rendering and placement, not visual sign-off.
