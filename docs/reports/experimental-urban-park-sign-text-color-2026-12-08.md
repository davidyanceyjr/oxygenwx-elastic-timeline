# Experimental Urban Park sign text color

**Date:** 2026-12-08
**Workflow:** The owner authorized implementation first, approved the implementation after focused verification, and approved the behavior and UI artwork boards. This experimental change stayed outside a roadmap cycle. The `.codex/current.md` pointer remains `IDLE`; no roadmap status or cycle record changed.

## Outcome

The four text lines on the Urban Park wooden sign below the lamp post now share
the clock tower's ivory pigment, `#F0E5C9`: `Welcome To`, population, selected
location, and precipitation. The location line already had this tint. Content,
values, optional-line behavior, typography, geometry, texture, and surrounding
scene remain unchanged.

## Implementation

In `AtmosphericScene.kt`, the population style tint changed from `#393936` to
`#F0E5C9`; this style is shared by the optional population and precipitation
lines. The `Welcome To` style tint changed from `#292B2D` to `#F0E5C9`. The
location style already uses `#F0E5C9` through `urbanParkSlateTextStyle`.

## Verification and evidence

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest' --console=plain`
  — passed, 6 tests; 0 skipped, 0 failures, 0 errors.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build succeeded,
  installed, and launched on the connected Pixel 3 XL.
- `git diff --check` — passed.
- Before and after full-screen Pixel captures and sign-detail crops:
  `.codex/test-artifacts/2026-12-08-sign-text-color/`. These local artifacts
  are gitignored; the approved UI artwork board embeds the detail crops.
- Approved board package and fingerprints:
  `.codex/concepts/EXP-2026-12-sign-text-color/approval.md`.

## Limits

The installed visual check covers the captured Urban Park screen on one Pixel
3 XL. No alternate-location interaction, RTL, TalkBack, broad accessibility,
or broader system/environment acceptance is claimed. The focused sign test
covers existing sign content, optionality, and geometry; the installed capture
is the visual check for the pigment change.
