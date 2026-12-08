# Experimental Closeout: Urban Park Sign Arrangement

**Prepared:** 2026-12-08 17:56:28 UTC
**Implementation authorized:** 2026-12-08 (owner: “yes, proceed”)
**Board package approved:** 2026-12-08 21:07 UTC (owner: “approved”)
**Workflow:** Owner-authorized experimental sequence. The standard cycle pointer and roadmap statuses were not advanced.

## Accepted behavior

- `Welcome To` appears on the upper wooden face.
- The full city/state display label appears on the wooden crosspiece.
- `Pop. <integer>` and `Precip. <nearest whole percent>%` appear in ordered bands on the blue board. The accepted precipitation prefix is `Precip.`.
- Population and probability lines are omitted when their values are absent. A supplied probability of zero displays `0%`. No probability is inferred from rain depiction, amount, or condition.
- The source probability remains typed in the scene presentation. The accessible description includes displayed location, population and probability when present, and existing tower time.
- Four interior corners of the blue board define the shared local plane for its text bands. The existing quad renderer is reused.
- Existing sign tap target, selected location/time, tower date/time, weather layers, and other themes are preserved.

## Scope delivered

Implementation files:

- `app/src/main/java/com/oxygen/weather/timeline/presentation/CatalogTimelinePresentation.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSign.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt`
- `app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSignTest.kt`
- `app/src/androidTest/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLongCityNameFitTest.kt`

Approved board package: `.codex/concepts/urban-park-sign-arrangement/`. It includes editable DOT and SVG sources and their required PNG/SVG renders. Board package notes and evidence mapping are in its `README.md`.

## Verification and evidence

Exact focused commands, outcomes, device/capture details, and limitations are in `.codex/test-artifacts/20261208-urban-park-sign-arrangement/verification.md`. The pre-change capture remains at `.codex/test-artifacts/201-ox130-pop-readability/captures/after-pixel.png`; the installed Chicago capture is `.codex/test-artifacts/20261208-urban-park-sign-arrangement/captures/installed-chicago.png`.

Focused unit and connected long-label fit tests passed on the final implementation. The installed capture shows Chicago, population 2,664,452, and supplied precipitation probability 0%. Nonzero and absent-probability installed states were not reached. Selected-instant probability changes were not confirmed on device. The final two-line fit allowance was added after the capture; Chicago remains a one-line label, and the connected fit test passed after that change. `git diff --check` passed.

## Board approval record

Owner approval was received in conversation on 2026-12-08 (“approved”). Approval covers this complete board package and the implementation represented by it.

SHA-256 fingerprints at approval:

| Board artifact | SHA-256 |
| --- | --- |
| `behavior.dot` | `37008d4219c8420daa0e632e66e6a5b4417755e0e59eaf261548dcf9852ff1e6` |
| `behavior.svg` | `2e0cf7709f45094475100139436075de8ebb726212c035f53d04c6b044aa7b6c` |
| `behavior.png` | `44f9566883200e19077711334695aaf23977db21f4ecc4c17b9acc2d5cd3fc1e6` |
| `ui-artwork.svg` | `9c9cd578bb721efa179ff370ec6c377d02248a8177f747728fb474c357372a4a` |
| `ui-artwork.png` | `a1f89c8c04ee68ffc593bfcf271691d0a94607979caed033cfb94e993ed32659` |

## Closeout state

Evidence and approved boards are complete. Commit and push are authorized by the owner's experimental workflow and explicit approval of the complete boards. Preserve `.codex/current.md` and unrelated roadmap state.
