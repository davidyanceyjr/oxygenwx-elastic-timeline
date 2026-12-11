# Experimental outcome record: OX-LUN.4 — Lunar phase rendering comparison

Date: 2026-12-10

## Outcome

The installed Pixel comparison covered 64-frame and 128-frame PNG sequences and API-compatible CPU bitmap lighting, using the OX-LUN.3 Moon master and deterministic selected-instant phase samples. The owner approved CPU lighting for production integration because it preserves stable surface geography while meeting the recorded renderer-only frame and bitmap limits. This closes the technique comparison; it does not by itself authorize or implement production integration.

## Evidence and verification

The complete methodology, installed comparison captures, benchmark logs, and focused experiment test results are preserved in `.codex/test-artifacts/OX-LUN.4-phase-rendering/README.md`. The approved behavior and UI artwork packages are under `.codex/concepts/OX-LUN.4-phase-rendering-*`.

On the tested Pixel 3 XL / API 31, CPU light measured pooled frame p95 of 13.52 ms, 0.11% of frames over 33.3 ms, and 6 MiB peak retained bitmaps against the approved limits of 16.7 ms, under 1%, and 8 MiB. Evidence is limited to that device and the stated renderer-only protocol; it does not claim full-scene or broad system performance acceptance.

## Workflow limitation

This was an owner-authorized experimental sequence. No conventional cycle was created and `.codex/current.md` remained `IDLE`. This outcome is now recorded in the canonical roadmap to preserve the dependency chain for OX-LUN.5 and OX-LUN.6.
