# Experimental Urban Park mural focus

## Outcome

The mural date and tower clock now use the timeline composition's selected instant. Both labels format it in the active location's time zone. Weather reader values remain tied to their existing selected forecast facts.

## Pixel reference and result

- `pixel-before.png` — pre-implementation Pixel 3 XL capture. The mural reads `1:30 PM · DECEMBER 13` while the timeline focus badge reads `12:52 PM`.
- `pixel-focused-scrub.png` — installed debug build after timeline scrub. The mural clock and timeline badge both read `1:36 PM`; the selected date remains December 13 in both locations.

The selected focus was scrubbed on the installed app. The device capture shows time synchronization within one local date. A local-midnight focus transition is covered by the focused unit test and illustrated in the UI board; no installed cross-midnight capture is claimed.

## Verification

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest'` — passed.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build, install, and launch passed.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/experimental-mural-focus/pixel-focused-scrub.png` — captured the installed scrubbed state.
- `python scripts/dev.py test` — 342 tests completed, 3 failed, 2 skipped. The mural test passed. Failures: `DebugOx05AstronomySidecarTest.authored sidecar is fixture scoped and recomposes both approved selected states` (assertion at line 57); `OpenMeteoCatalogSourceTest.captured response is published as partial catalog` (expected 1056, was 672); `ScenePackResourceValidatorTest.acceptsBaselineAndOliveBuilderArtifactsAndMatchesBuilderIdentity` (required `OX91_PACK_BASELINE_ARTIFACT` environment variable missing). These failures are outside this change; no fix is claimed.

## Scope and limits

- No forecast fact, weather meaning, timeline selection, or location behavior changed.
- No broad accessibility or system/environment acceptance is claimed.
- The existing shared worktree contains unrelated uncommitted work. This experiment's commit must include only its own code/test hunk and the named board/evidence files.
