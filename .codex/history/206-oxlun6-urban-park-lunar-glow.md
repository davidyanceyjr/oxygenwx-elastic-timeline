# Cycle 206-oxlun6-urban-park-lunar-glow

Date: 2026-12-11
Roadmap items: OX-LUN.6

## Outcome

Executed OX-LUN.6: integrated the existing illumination-scaled glow and Sun-matched Moon body in Urban Park, with the owner-approved 0.5% New Moon cutoff. Installed Pixel 3 XL evidence is indexed in .codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md. The pre-existing debug manifest contract assertion and OX-05 debug fixture serializer failure are documented; no unrelated harness changes were made. Existing owner changes, including OX-132, were preserved.

## Slice outcomes

- **OX-LUN.6 — DONE:** Implemented the Urban Park-only lunar glow and Sun-matched opaque Moon diameter. Installed Pixel 3 XL evidence covers daytime, illuminated full Moon at night, New Moon with no glow, cloudy Moon occlusion, and selected-time hourly scrubbing with readable forecast facts. The owner-approved 0.5% New Moon cutoff is recorded. Workflow and build passed; contract failed on the pre-existing debug manifest allowlist entry documented in evidence. Automated tests were not run per authorization. See .codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md. Evidence: .codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md.

## Verification actually performed

- python scripts/dev.py workflow: passed. python scripts/dev.py contract: failed on pre-existing .data.debug.DebugLunarPhaseExperimentActivity manifest allowlist assertion in app/src/debug/AndroidManifest.xml. python scripts/dev.py build: passed (BUILD SUCCESSFUL). git diff --check: passed. No automated tests added or run per plan authorization. Installed evidence: Pixel 3 XL Android 12/API 31; see README for daylight, full Moon, New Moon, cloud occlusion, scrub captures and limits.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/`. Archived plan: `.codex/history/plans/206-oxlun6-urban-park-lunar-glow.md`. See the plan for stage checkpoints and exact boundaries.
