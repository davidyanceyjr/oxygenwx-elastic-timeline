# Cycle 250 — OX-OBJ.2 bounded wind debris

Date: 2026-12-30
Roadmap item: OX-OBJ.2

## Outcome

OX-OBJ.2 is complete. Registered Park v5 adds three transparent sprite assets
while retaining byte-identical v4 plane and receiver resources. App-owned
selected-time wind motion draws exactly one single leaf behind Middleground,
one leaf cluster between Middleground and Foreground, and one dust wisp in
front of Foreground. Existing clouds and their motion remain unchanged.

The user resolved the draw-count ambiguity in favor of three total instances.
The v5 schema accepts seven references when the optional capability is present;
v2–v4 records and fixture identities remain unchanged. The Release fixture was
installed and observed on Pixel 3 XL `8AKY0M32X`. Two captures at different
selected instants share the same active `[20:00Z,21:00Z)` pair and report three
sprite assets / three instances with different selected-time displacement.

## Verification actually performed

- Focused Debug suite: 83 tests; 82 passed, one optional artifact-backed test
  assumption-skipped because `OX26_PACK_ARTIFACT` was not supplied; zero
  failures or errors.
- Focused Release suite: 12 passed; zero skips, failures, or errors.
- `:app:assembleRelease` passed.
- Signed non-debuggable Release installed in place on Pixel 3 XL Android 12;
  exact v5 content identity restored and retained decoded-resource accounting
  was 25,347,488 bytes. Two matched hourly captures and scoped trace rows show
  the same wind pair, speed 8.4 km/h, wind-from bearing 86°, and 1440 × 2733
  scene viewport.
- `git diff --check` passed after final documentation reconciliation.

Exact commands, fixture measurements, APK and signer fingerprints, source
artwork, trace rows, screenshots, XML hierarchies, limitations, and the full
selected test commands are recorded in
`.codex/test-artifacts/250-ox-obj2-bounded-wind-debris/README.md`. Editable and
rendered source-derived behavior/UI boards are in
`.codex/concepts/OX-OBJ.2-bounded-wind-debris/`. The implementation plan and
completion record remain at
`.codex/plans/drafts/ox-obj2-bounded-wind-debris.md`.

## Limits

Installed visual evidence covers one non-debuggable Release, one Pixel 3 XL,
one supported wind pair, and two selected instants. It does not establish a
device matrix or a broad performance benchmark. Cloud redesign remains a later
slice. No commit or publication was requested.

## Publication

After the implementation closeout, the user authorized publication. Commit
`41c401b19f503b52dde640f70b3200aefaeeb735` was pushed to `origin/main` and
verified against the remote branch.
