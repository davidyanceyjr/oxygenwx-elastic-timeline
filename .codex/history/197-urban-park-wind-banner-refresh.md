# Cycle 197-urban-park-wind-banner-refresh

Date: 2026-12-04
Roadmap items: OX-127

## Outcome

Completed OX-127 under the product-owner-authorized reverse sequence. The approved icon-free UnifrakturCook banner shows selected wind direction and formatted speed on one left-aligned line, excludes feels-like from display and accessibility description, and retains fixture data. Focused tests pass and Pixel 3 XL captures document the installed daily and hourly states and selected-time update. Approved boards, report, evidence index, and retrospective plan are archived; no broad system/accessibility matrix is claimed.

## Slice outcomes

- **OX-127 — DONE:** The approved icon-free UnifrakturCook heading and left-aligned selected direction/speed line are installed on the Urban Park flag. Focused tests pass; Pixel 3 XL daily/hourly captures show the intended banner, and hourly scrubbing changed the reading from S 6 mph at 7:00 AM to N 7 mph at 5:42 AM. Feels-like is absent from banner content and accessibility description; canonical fixtures are unchanged. Owner-approved boards and evidence are recorded. Evidence: .codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md, docs/reports/ox127-urban-park-wind-banner-refresh.md, .codex/test-artifacts/197-urban-park-wind-banner-refresh/before.png, .codex/test-artifacts/197-urban-park-wind-banner-refresh/after.png, .codex/test-artifacts/197-urban-park-wind-banner-refresh/hourly-before-scrub-final.png, .codex/test-artifacts/197-urban-park-wind-banner-refresh/hourly-after-scrub-final.png.

## Verification actually performed

- ./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.UrbanParkWindBannerReadingTest — BUILD SUCCESSFUL
- python scripts/dev.py run --serial 8AKY0M32X — build succeeded, APK installed, MainActivity started on Pixel 3 XL
- Pixel 3 XL daily capture — icon-free Wind heading and E 1 mph line
- Pixel 3 XL hourly capture — S 6 mph at 7:00 AM changed to N 7 mph at 5:42 AM after focused scrub
- git diff -- app/src/main/java/com/oxygen/weather/timeline/data — empty; fixture source unchanged
- python scripts/dev.py workflow — passed at CLOSEOUT
- git diff --check — passed

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/197-urban-park-wind-banner-refresh/`. Archived plan: `.codex/history/plans/197-urban-park-wind-banner-refresh.md`. See the plan for stage checkpoints and exact boundaries.
