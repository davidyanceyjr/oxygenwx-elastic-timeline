# Urban Park Sign Arrangement Board Package

Status: owner approved 2026-12-08. Approval applies to this complete behavior and UI artwork package.

## Board files

- `behavior.dot` is the editable behavior-flow source; `behavior.svg` and `behavior.png` are its review renders.
- `ui-artwork.svg` is the artwork source with embedded installed captures, sign-plane annotations, and review notes; `ui-artwork.png` is the rendered review image.

## Agreed behavior represented

The implemented reading order is `Welcome To` on the upper wooden face, the complete city/state label on the wooden crosspiece, then `Pop. <integer>` and `Precip. <rounded whole percent>%` on the blue board. The board's common four-corner plane supplies the projected population and precipitation bands. Population is omitted when unavailable. Precipitation is shown only when the selected reading has probability evidence; an actual supplied zero displays as `0%`. The source probability remains a typed value, and rain art, amount, or condition is not used to infer a chance.

The UI board compares the existing installed reference with the installed Chicago capture and shows the board-local geometry. It reports the installed state that was actually captured: Chicago, population 2,664,452, and supplied precipitation probability 0%.

## Implementation and evidence map

- `app/src/main/java/com/oxygen/weather/timeline/presentation/CatalogTimelinePresentation.kt` carries the selected reading's probability value and evidence.
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSign.kt` formats sign text and accessible description.
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt` defines the local faces and projected sign bands.
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` draws the sign lines in the approved order.
- `app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSignTest.kt` covers formatting, optional values, and geometry.
- `app/src/androidTest/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLongCityNameFitTest.kt` checks long-label fit on the connected device.
- Exact commands, outcomes, captures, and limitations are recorded in `.codex/test-artifacts/20261208-urban-park-sign-arrangement/verification.md`.

## Evidence limits

The connected capture documents the installed Chicago state. The final UI fit allowance was added after that image was captured; Chicago remains a one-line label, and the connected fit test passed against final code. Installed nonzero and absent-probability states were not reached. Selected-instant probability changes were not confirmed on device. The unit test checks rounding of 74.6 to 75% and a supplied zero to 0%.

The owner approved the complete board package in conversation on 2026-12-08. Package fingerprints are recorded in `.codex/plans/sign_arrangement_20261208T175628Z.md`. The implementation and approved boards are now ready for evidence closeout and commit/push.
