# Experimental record 212 — SIMULATED event-marker inputs

**Date:** 2026-12-13

**Outcome:** Focused source/projection checks passed; installed SIMULATED hourly capture shows the expected event changes. P.2.36 remains incomplete.

The owner-authorized experimental workflow remained outside the standard cycle pointer; `.codex/current.md` remains `IDLE`. This is a correction to the previously implemented P.2.32 presentation projection, not a new claim of slice or system acceptance.

## Change

The deterministic SIMULATED catalog supplied supported condition and phenomenon values but no typed `WeatherEventFact` records, while the active-catalog marker projection consumes those typed event identities. SIMULATED samples now map their existing supplied categories to the corresponding event IDs and source identity, including the simulator's existing local day/night categories. The catalog product version and debug dataset ID were advanced so a cached markerless recording is not reused.

Sparse debug fixtures that are based on the SIMULATED source clear its generated baseline events outside their authored samples. Fixture overrides recompute their typed event identity so these reviews continue to represent their authored weather only. LIVE mapping, provider behavior, selected-time authority, and the shared marker renderer are unchanged.

## Evidence and checks

- Focused tests passed: 39 tests, 0 failures, 0 skipped. Exact command and suite scope are in `.codex/test-artifacts/212-simulated-event-markers/README.md`.
- `python3 scripts/dev.py run --serial 8AKY0M32X` built, installed, and launched the debug app on Pixel 3 XL `8AKY0M32X`.
- The installed `SIMULATED · wx22-debug-simulated-v4` hourly view showed the DEMO DATA label and three Dec 13 symbols at midnight, 9 AM, and 9 PM on the stationary local-day axis. The unmodified capture and SHA-256 are retained in `.codex/test-artifacts/212-simulated-event-markers/`.
- `python scripts/dev.py workflow` reported `Workflow scaffold: OK`; `git diff --check` passed.

## Limits

No app-wide or cross-cutting system test was run. The LIVE source and renderer were not changed or re-verified in this correction. RTL and TalkBack acceptance were not part of this scoped SIMULATED check. P.2.36 remains incomplete as recorded in cycle 210; this evidence does not close it.
