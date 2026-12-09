# Experimental Urban Park current tower clock and date

**Owner approval:** The product owner approved the implementation first, then approved the exact behavior and UI artwork board packages on 2026-12-07. The implementation and board order follows the owner's explicitly authorized reverse workflow.

## Result

The Urban Park tower panel shows live local time, full weekday, then uppercase month and day. The live instant comes from `LocalAppClock` and is formatted in the selected location's time zone. Forecast scrubbing continues to drive the timeline and mural reader, while the tower remains anchored to now. The clock uses the shared bold condensed cream text style used by the mural and location sign. Lamp-post lettering was not changed.

This changes the selected-date semantics previously recorded for the tower in OX-122/OX-126, as directed by the owner. The change is scoped to this Urban Park tower display; selected forecast date and weather remain selected-time content elsewhere.

## Evidence and verification

- Device: connected Pixel 3 XL (`8AKY0M32X`), 1440 x 2960.
- Latest scrubbed capture: `.codex/test-artifacts/experimental-tower-now-date/pixel3xl-clock-larger-scrub.png`. It shows Friday at 12:11 PM selected while the tower remains at current time 5:34 PM, Monday, December 7.
- The UI artwork board includes before and after tower crops from Pixel captures.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build, install, and launch succeeded.
- Focused date tests passed (5):
  `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest.formatsTheCurrentLocationDateInTheReferenceStyle' --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest.spellsOutTheEntireMonthName' --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest.showsSaturdayAsTheFullWeekdayName' --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest.changesWhenTheCurrentInstantCrossesLocalMidnight' --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest.followsTheCurrentLocationZoneAcrossMonthAndYearBoundary'`
- `git diff --check` — passed.
- The full date test class's geometry case cannot run on the local JVM because Android `Matrix.setPolyToPoly` is not mocked. The layout was inspected in the installed Pixel captures. No broader accessibility or system acceptance is claimed.

## Approved boards

The owner-approved package is `.codex/concepts/experimental-tower-current-clock-date/`.

Behavior package fingerprints (SHA-256):

- `behavior.dot` — `db470ae7146f4c07a938de1cf82a88e885b944c608e258592165f18b30f480ae`
- `behavior.svg` — `2886a0c776f81fe03350aeb75bed1df45f74f730a8318e55e89b7090dae3b501`
- `behavior.png` — `9587d9974f053ff7da832c129bbfad6c372452ccd487279235ab536da5432aba`
- `behavior-contract.md` — `c22b4d6f7f68d6b4a5b0b936ae3819e92004d988a526e3435bb02c9bb372ee11`

UI artwork package fingerprints (SHA-256):

- `ui-artwork.svg` — `14e35f51f8fe1ef25264451cb6992b5c7f8408091716594d8534deffd8e070ee`
- `ui-artwork.png` — `8c8d303861481ecda1b8cc27c4e2569fc6ec3870a2f80a768c60ac0f01cb35fb`
- `ui-artwork.md` — `fe2f36c9af596518f3872481aa0133b0b800f39cf50cbc933b60a3e0436d7536`
- `tower-before-crop.png` — `88473e013ce8a09e72a847b0c1bdc03fea52ad33269f601b021c08b754a58ef5`
- `tower-after-scrub-crop.png` — `338d79d2b2a673347c3020713d8eb2d32c7bfaefc8efa534995b9f20908fbca9`

## Workflow note

This work remained in the repository's `IDLE` state with no roadmap `NEXT` slice. The cycle `approve-board` command therefore was not applicable; the owner's approval and fingerprints are recorded here without changing the roadmap or cycle pointer. No commit or push occurred before board approval.
