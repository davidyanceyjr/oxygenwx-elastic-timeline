# OX-RUN.1 implementation evidence

Cycle: `244-ox-run1-atomic-multiresource-install`  
Slice: `OX-RUN.1` — Install validated multi-resource generations atomically

## Implemented result

The installer accepts a complete validated v3 result and stores its exact
manifest bytes, OX-54 identity, app-managed registration, four explicit
references, and all four resources in a schema 2 record and one generation.
It checks exact persisted membership, per-resource SHA-256, and OX-54 identity
before atomic pointer publication and on v3 catalog/resolver reads. Schema 1
v2 record bytes and the legacy single-resource resolver shape remain
supported. The current-pointer format is unchanged.

The actual fixture record, file inventory, resource digests, node count, and
measured storage arithmetic are in
[install-verification.md](install-verification.md). The rendered logic board
is [behavior-board.png](../../concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.png),
with editable [DOT](../../concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.dot)
and [SVG](../../concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.svg)
sources.

## Verification performed

After correcting the initial schema 1 decoder compile error, the same
approved focused command passed on subsequent runs. The final run includes the
per-file v3 read bound, final resolver-copy assertions, and installed inventory
capture:

```bash
OX91_PACK_BASELINE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-baseline-v2.zip" \
OX91_PACK_OLIVE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-olive-v2.zip" \
OX_PACK3_ARCHIVE="$PWD/.codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip" \
./gradlew :app:testDebugUnitTest --rerun-tasks --no-build-cache \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest' \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest.acceptsTheRealV3FixtureAsAnImmutableCompleteResourceSet'
```

The final run exited `0` with `BUILD SUCCESSFUL`: 10 installer tests and 1
selected validator test, 0 skipped, 0 failures, and 0 errors. It covered the
registered fixture install and fresh-instance typed resolution, defensive
manifest/resource copies, missing, corrupt, and symlinked v3 members, and both
pre-pointer failure seams across v2-to-v3 and v3-to-v2 replacement. The first
attempted run failed at compile time because the schema 1 decoder needed
an explicit return; that was corrected before successful reruns. No broader
test suite was run.

Selected JUnit XML reports are retained in this directory. The rendered board
was generated from the editable DOT source and visually inspected on display
`:0`. No device interaction, bitmap decode, scene activation, or power-loss
test was run. The installed-generation measurements came from the test's
temporary app-private filesystem; they are not heap measurements or device
evidence.

Documentation and workflow checks:

- `dot -Tsvg .codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.dot -o .codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.svg` — exit `0` after removing a conflicting cross-cluster rank constraint. The first render attempt exited `139` with a Graphviz rank-set warning; no board content was lost.
- `dot -Tpng .codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.dot -o .codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.png` — exit `0` after the same correction; first attempt also exited `139`.
- `DISPLAY=:0 feh --auto-zoom .codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.png` — displayed and visually inspected; the viewer was closed after review.
- `git diff --check` — final exit `0`. An earlier pass found one trailing space in the new generation-ID helper, which was removed.
- `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py workflow` — exit `0`, workflow scaffold valid; at the time of this check the cycle was ACTIVE at DOCUMENT and awaiting Gate 2 approval.

## Scope limits

V3 resource lifetime after resolution, bitmap decode, candidate admission,
trusted composition, selection UI, release activation, and end-to-end
power-loss recovery remain outside OX-RUN.1. The resolver returns the complete
verified v3 set as RUN.2 input but does not decode or activate it. At evidence
assembly, Gate 2 documentation approval and Gate 3 publication were pending.
Those are historical status notes; current gate state is recorded in
`.codex/current.md` and the cycle plan at
`.codex/plans/244-ox-run1-atomic-multiresource-install.md`.
