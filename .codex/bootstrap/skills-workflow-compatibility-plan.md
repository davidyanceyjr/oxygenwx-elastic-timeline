# Skills and workflow compatibility bootstrap plan

Date: 2026-12-15
Workstream ID: None (bootstrap compatibility task; not an OX-PERF slice)

## Approved objective

Decouple repository-local Oxygen skills from roadmap orchestration while preserving their bounded capabilities. Add a compatible three-gate workflow profile, independent device-capture inputs, and a durable bootstrap record. Keep legacy schema-version-1 behavior and completed records readable and unchanged. Do not adopt the proposed OX-PERF roadmap, activate an application slice, change application code, or run automated tests.

## Scope

- Restore the supplied root instructions, skill inventory, and persistent workflow directory at canonical paths without discarding their supplied contents.
- Give all eight applicable skills bounded I/O contracts and remove board, cycle-state, mandatory-chain, and self-approval prerequisites.
- Reconcile roadmap/UI workflow documentation while preserving the legacy board-first profile for older records.
- Extend the cycle tracker with an explicit three-gate profile: exact plan approval before activation; post-implementation board approval before publication; exact message, file scope, remote, and branch approval before publication. Preserve fingerprints, checkpoints, dependencies, and pending-publication state. Do not automatically start another slice.
- Update `scripts/dev.py workflow` to validate canonical skill contracts, the current workflow profile, and Gate 3 publication approval when requested.
- Adapt existing run/capture commands for device/variant/activity selection and actual image output plus available metadata.
- Record this bootstrap task with Gate 1 approved, Gate 2 pending, and Gate 3 pending. After implementation, create a behavior board from actual changes and verification evidence.

## Verification and exclusions

Use workflow validation, skill-contract inspection, diff review, and authorized contract checks. Do not add or run automated tests. No application, forecast, artwork, rendering, roadmap-adoption, OX-PERF slice, commit, or push changes are authorized by this plan.
