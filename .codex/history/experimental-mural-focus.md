# Experimental Urban Park mural focus

**Outcome:** PASS for the bounded focus change. Urban Park's mural date and tower clock now use the timeline composition's selected `Instant` and selected location time zone. The user approved the implementation on 2026-12-13, then approved the displayed behavior and UI artwork boards on 2026-12-13.

**Implementation:** `CatalogUrbanParkScene` now derives `UrbanParkDateSign` and `UrbanParkLocationSign` from `composition.selectedInstant`; the wall clock's real-time minute ticker was removed. Forecast weather values and source-valid-time behavior remain unchanged. A focused unit test verifies that the date and clock format the same focused instant across the Chicago local-midnight boundary.

**Verification:**

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest'` — PASS.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build, device install, and app launch PASS.
- Installed Pixel 3 XL scrub — mural clock and timeline both showed `1:36 PM`; selected date remained December 13.
- `python scripts/dev.py test` — 342 tests completed, 3 failed, 2 skipped. The focused mural test passed. Failures: `DebugOx05AstronomySidecarTest.authored sidecar is fixture scoped and recomposes both approved selected states` (assertion at line 57); `OpenMeteoCatalogSourceTest.captured response is published as partial catalog` (expected 1056, actual 672); `ScenePackResourceValidatorTest.acceptsBaselineAndOliveBuilderArtifactsAndMatchesBuilderIdentity` (`OX91_PACK_BASELINE_ARTIFACT` unset). No unrelated test failures were modified.
- `git diff --check` — PASS.

**Evidence:** `.codex/test-artifacts/experimental-mural-focus/README.md`, `pixel-before.png`, and `pixel-focused-scrub.png`. The captures show the pre-change mismatch (`1:30 PM` mural vs `12:52 PM` timeline) and the focused scrub result (`1:36 PM` on both). The device run did not capture a cross-midnight selection; that edge is covered by the focused unit test and illustrated in the approved board.

**Approved behavior board package:** `.codex/concepts/EXP-2026-12-mural-focus/behavior.dot`, `behavior.svg`, `behavior.png`, `behavior-contract.md`.

**Approved UI artwork package:** `.codex/concepts/EXP-2026-12-mural-focus/ui-artwork.svg`, `ui-artwork.png`.

SHA-256 fingerprints:

- `behavior.dot` — `2b65870ba5c49d6fa9f6e9473930cedfa03163d716e2c7457bf1179563566b93`
- `behavior.svg` — `44f3e6279673fcd2e4fb035505b9df8b6b146350ce63239c713aede563c89dfe`
- `behavior.png` — `3dab58d10ec79196a1e33de12c5acae602d344d245f813315ea23836213f22ea`
- `behavior-contract.md` — `ce342f30d139e4feaedce4954268312c0bb8defa8859e26b82a510d6e4d8d871`
- `ui-artwork.svg` — `5ef2994eaaeef929224106ccb09a57f0356245623921946f098b40b7dfb5ca3d`
- `ui-artwork.png` — `5470c88bafbddc1e65035b3cf6fc16fbe38a111037fc95128bfa343ce707c382`

**Workflow note:** This experiment used the owner-authorized reverse order. It did not allocate a roadmap slice or change `.codex/current.md`. The worktree contained unrelated uncommitted work; the experiment commit includes only its code hunk, focused test, board package, and evidence.
