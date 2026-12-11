# Experimental slice closeout: OX-LUN.7 — Phase-aware daytime Moon opacity

Date: 2026-12-11

## Workflow record

The owner authorized the experimental reverse sequence: discuss the outcome,
implement, run focused verification, prepare behavior and UI artwork boards,
record evidence, obtain board approval, then commit and push. Standard board-
before-implementation ordering was intentionally not enforced. No conventional
cycle was created; `.codex/current.md` remains `IDLE`.

The product owner approved the complete behavior and UI artwork package
in-session on 2026-12-11. The approved package and fingerprints are recorded
below and on the OX-LUN.7 roadmap entry.

## Outcome

**OX-LUN.7 — DONE in this experimental record.** Urban Park daytime Moon body
opacity now follows the selected lunar state's illuminated fraction using
`0.05 + 0.10 × fraction`, clamped to the 5–15% range. The existing phase
renderer continues to determine the crescent or gibbous shape. Non-daytime
body opacity, phase-scaled glow, New Moon glow cutoff, lunar position, size,
cloud occlusion, and all other scenes remain unchanged.

## Approved board package

Behavior board and companion contract:

| File | SHA-256 |
| --- | --- |
| `.codex/concepts/OX-LUN.7-daytime-phase-opacity/behavior.dot` | `0979afa34e507aa1d683929606e92f8b313430adf2a59c3dca4dc259c5671880` |
| `.codex/concepts/OX-LUN.7-daytime-phase-opacity/behavior.svg` | `7b226757a04f8654ae389fe7f81fed600de1669dd0b92567a81bec38c46fc612` |
| `.codex/concepts/OX-LUN.7-daytime-phase-opacity/behavior.png` | `469a803e24d06e0e053756e8f390e178eb18efc9d6367df29cfc1b7c1858700e` |
| `.codex/concepts/OX-LUN.7-daytime-phase-opacity/behavior-contract.md` | `d1284b5015b072d4c101f09e7f7728feaa114a9e996e750a563f4e0951f95ea6` |

UI artwork board and its review input:

| File | SHA-256 |
| --- | --- |
| `.codex/concepts/OX-LUN.7-daytime-phase-opacity/ui-artwork.svg` | `4c95b7389d31f8958a2b8eac9b001cbebf251ff8b1842d1518e3c8d7befa8113` |
| `.codex/concepts/OX-LUN.7-daytime-phase-opacity/ui-artwork.png` | `074d1ec2c5c51bd5400e8fe9f7a6316c8e96b03bce5201148411688a26e87e87` |
| `.codex/concepts/OX-LUN.7-daytime-phase-opacity/moon-reference-crop.png` | `f25ea19e6a31c24a10228908ed83a91d1ee01d22c702bb094ff7bd5ac0bf4f0e` |

The behavior board records the linear phase-to-alpha rule and unchanged
nighttime behavior. The UI board includes the installed thin-phase daytime
result and illustrative 5.47% and 15% states. Approval applies to the exact
fingerprinted files above.

## Evidence

Pixel 3 XL before and after captures, commands, and scope limits are indexed
in `.codex/test-artifacts/OX-LUN.7-daytime-phase-opacity/README.md`. The
installed comparison uses a clear/sunny Urban Park scene in Killen, Alabama.

## Verification performed

- `./gradlew :app:testDebugUnitTest --rerun-tasks --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLunarOpacityTest'` — passed, 3 tests, 0 failures.
- `python scripts/dev.py run --serial 8AKY0M32X` — passed; debug APK built and installed on the Pixel 3 XL.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/OX-LUN.7-daytime-phase-opacity/installed-daytime-phase-opacity.png` — passed.
- `python scripts/dev.py workflow` — passed with the cycle pointer `IDLE`.
- `git diff --check` — passed before closeout; repeated against the scoped staged and unstaged changes before commit.

## Limits

Installed visual evidence covers the thin daytime crescent state. Midpoint and
full-phase alpha values are covered by the focused unit test; the full-phase
daytime state is illustrated in the approved board rather than installed on
device. No broad accessibility, RTL, TalkBack, or system/environment matrix
is claimed.
