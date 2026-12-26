# OX-PACK.1 versioned multi-plane contract — closeout

Date: 2026-12-26
Cycle: `239-ox-pack1-versioned-multiplane-contract`
Roadmap item: `OX-PACK.1`

## Outcome

Published a closed, design-time manifest v3 and renderer policy 2 for the registered three-plane fixture. The contract defines exact fields, capability bindings, validation dispositions, version compatibility, path and resource bounds, and the four-resource example. Existing v2/policy-1 behavior remains unchanged. No production builder, decoder, validator, installer, renderer, or timeline code changed.

`registered-multi-plane` is schema-valid but remains unavailable for runtime activation until RUN.3 proves its trusted mapping. The provisional budgets are estimates and do not claim measured runtime peaks.

## Slice outcome

- **OX-PACK.1 — DONE and published:** The owner-approved design-time contract, fixture example, compatibility/resource documentation, and behavior board are in commit `66d0ac2e3140ffc759c5428781ff09d218e03632` (`docs(scene-pack): define v3 multi-plane contract`) on `origin/main`. The user-selected 3-segment path bound reconciles the 16-entry archive ceiling: at most 8 ancestor directories + 4 assets + manifest = 13 entries, leaving 3 entries of headroom. No runtime support is claimed.

## Gate approvals and publication

- Gate 1: owner approved the exact FINAL plan before implementation on 2026-12-26.
- Gate 2: owner approved the complete documentation package on 2026-12-26. No UI artwork package applied.
- Gate 3: owner approved the exact 11-file candidate and message `docs(scene-pack): define v3 multi-plane contract` for `origin/main` on 2026-12-26. Commit `66d0ac2e3140ffc759c5428781ff09d218e03632` is verified on the remote branch.

## Verification actually performed

- Source/document review: PASS; production builder and decoder remain v2/policy 1.
- Four PNG source hashes and 887 × 1774 IHDR dimensions matched the example and provenance table: PASS.
- `python3 -m json.tool docs/scene-pack-examples/multi-plane-fixture-v3.json >/dev/null`: PASS.
- One-off design-time JSON cross-reference inspection: PASS for root shape, references, roles, receiver bounds, optional palette, hashes, paths, and budget arithmetic.
- Behavior board render and visual inspection: PASS.
- `git diff --cached --check`: PASS for the exact Gate 3 candidate.
- Gate 3 commit and remote verification: PASS; `origin/main` points to `66d0ac2e3140ffc759c5428781ff09d218e03632`.
- Automated tests, build, device run, and runtime checks: NOT RUN; not authorized by the approved plan.

## Evidence and limits

Cycle evidence is in `.codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/`. The README, contract/registry matrix, resource provenance, and inspection record remain local ignored evidence. Published artifacts are the contract and example under `docs/` plus the editable/rendered behavior board under `.codex/concepts/OX-PACK.1-versioned-contract/`.

Later PACK/RUN slices still own parser, archive, admission, runtime, and trusted-composition proof. No later slice was activated by this closeout.
