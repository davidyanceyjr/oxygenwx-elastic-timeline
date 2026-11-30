# Cycle 184-ox115-urban-park-artwork-refresh

Date: 2026-11-29
Roadmap items: OX-115

## Outcome

OX-115 installed the three supplied Urban Park scene planes byte-for-byte and passed the revised image-focused installed acceptance. The new crop, transparency, plane stack, supported Sun/Moon cues, cloud/banner depth, rain, wall reader, and selected-time timeline behavior were reviewed on device. As directed by the owner, the visible tower-label misregistration is accepted for separate label work and excluded from this slice; no renderer or label geometry changes were made.

## Slice outcomes

- **OX-115 — DONE:** Installed the three supplied Urban Park planes byte-for-byte and passed the revised image-focused acceptance on device, including supported Sun/Moon cues, clouds behind the Foreground banner, live rain, and a selected-time scrub that updated the wall reader and timeline. The owner accepted the visible tower-label misregistration for separate label work; OX-115 did not change label geometry. Evidence: .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/README.md, .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/04-chicago-urban-park.png, .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/05-sun-scrub-start.png, .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/06-sun-after-focused-scrub.png, .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/07-cloud-banner-overlap.png, .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/08-moon-visible.png, .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/09-rain-precipitation.png.

## Verification actually performed

- python scripts/dev.py workflow — passed after board reapproval/resume, after slice completion, at CLOSEOUT, and after archive.
- python scripts/dev.py contract — passed; transport, isolation, and projection contract reported OK.
- python3 scripts/dev.py run --serial 8AKY0M32X — debug build/install succeeded (57 actionable Gradle tasks: 8 executed, 49 up-to-date).
- cmp for Background-Layer.png, MiddleGround-Layer.png, and Foreground-Layer.png against their runtime drawables — all passed; files are 887x1774 RGBA and destination SHA-256 values equal the supplied sources.
- Stored Chicago LIVE forecast-44d dataset quick_check — ok; confirmed provider-supplied sunrise/sunset and moonrise/moonset intervals, Sunny/Clear, CLOUDY_OVERCAST, and RAIN facts used by the captured states.
- Installed Pixel 3 XL captures were reviewed for the Sun/Moon states, cloud/banner overlap, live rain, and selected-time scrub with wall-reader update; evidence is under .codex/test-artifacts/184-ox115-urban-park-artwork-refresh/.
- Revised behavior and UI artwork board packages were rendered, displayed with DISPLAY=:0 feh --auto-zoom, and reapproved by the product owner on 2026-11-29 with refreshed SHA-256 fingerprints.
- git diff --check — passed before archive; final post-archive diff check is recorded in the workspace verification.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/184-ox115-urban-park-artwork-refresh/`. Archived plan: `.codex/history/plans/184-ox115-urban-park-artwork-refresh.md`. See the plan for stage checkpoints and exact boundaries.
