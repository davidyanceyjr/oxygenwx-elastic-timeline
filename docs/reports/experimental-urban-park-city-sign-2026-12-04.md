# Experimental Urban Park city sign

**Date:** 2026-12-04
**Workflow:** Owner-authorized reverse sequence: implementation and focused verification, then behavior and UI boards. The implementation and exact board package were approved by the product owner. No roadmap slice or cycle was assigned because the workflow pointer was `IDLE` and the roadmap had no `NEXT` slice.

## Outcome

The selected city and compact administrative area now appear in the blue slate below the Urban Park sign's weekday and month/day boards. The current local time appears underneath the location. Country and visible `LOCATION` / `LOCAL TIME` headings are omitted. U.S. state and territory names and Canadian province names use postal abbreviations; provider labels such as `Parish of St. Andrew` compact to `St. Andrew, Par.`.

The location line uses the full modeled width of the slate and follows its upper-edge perspective. Its text region ends 3 reference pixels above the clock region at the 2960 px reference height. The clock region remains horizontal at its previous geometry. The selected forecast date remains on the upper boards.

The sign clock reads `LocalAppClock` in the selected place's time zone and refreshes by the minute. Timeline scrubbing changes the selected forecast date and weather facts, but not the location label or the current local clock. A transient **View** location can update the preview without saving it.

## Implementation areas

- `PlaceSearchCandidate.sceneDisplayLabel` builds a compact scene label independently of location identity and search-result display text.
- The selector and catalog activation path carry that label for both saved selection and transient **View** previews.
- `UrbanParkLocationSign` formats location text, current local time, and accessible description.
- `CatalogUrbanParkScene` updates the clock from `LocalAppClock`, renders both values on the blue slate, and keeps selected-date rendering on the upper sign.
- `UrbanParkLocationSurface` defines the projected location/time regions and their separation.

## Verification and installed evidence

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest --tests com.oxygen.weather.timeline.ui.LocationSelectorControllerTest --tests com.oxygen.weather.timeline.data.catalog.PlaceSearchSceneDisplayLabelTest` — passed.
- `python scripts/dev.py run --serial 8AKY0M32X` — built, installed, and launched on the connected Google Pixel 3 XL.
- Installed interaction — opened Florence with transient **View**, scrubbed the forecast, and observed the sign showing `Florence, Tuscany` and `8:35 PM` while the selected forecast time showed `4:42 PM`. The preview was not saved.
- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest` — passed after the final perspective/spacing adjustment.
- `python scripts/dev.py run --serial 8AKY0M32X` — rebuilt and reinstalled the final geometry adjustment; the final-position sign capture was inspected.
- `git diff --check` — passed after board creation and approval record.
- `python scripts/dev.py workflow` — `Workflow scaffold: OK`; state remains `IDLE`.

Device evidence and capture details are indexed in `.codex/test-artifacts/experimental-city-sign-2026-12-04/README.md`. The full installed captures are `before.png`, `pixel3xl-city-sign-after-scrub.png`, and `pixel3xl-location-box-after.png` in that directory. The scrub comparison capture predates only the last location-box angle adjustment; the final capture records that adjusted geometry.

The approved boards, rendered artifacts, evidence crops, and board fingerprints are in `.codex/concepts/experimental-urban-park-city-sign-2026-12-04/`. Board approval is recorded in that directory's `approval.md`.

## Limits

No full test suite, broad accessibility matrix, or broad system/environment matrix was run or claimed. The test report records the initial Canary clock expectation correction. Full captures remain in the local test-artifact directory; the checked-in boards embed a crop and a resized installed capture for review.
