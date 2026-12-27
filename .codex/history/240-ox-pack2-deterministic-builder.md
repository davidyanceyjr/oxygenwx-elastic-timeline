# Prepared closeout 240-ox-pack2-deterministic-builder

Date: 2026-12-26
Roadmap items: OX-PACK.2

## Outcome

Prepared OX-PACK.2 closeout: the deterministic v3 builder, reusable fixture, exact v2 routing, documentation, and Gate 2 behavior package are complete. Gate 3 publication remains pending.

## Slice outcomes

- **OX-PACK.2 — DONE:** The developer builder produces deterministic non-executable v3 multi-asset ZIPs from the approved fixture and routes top-level v2 signatures through the existing validator; the v2 baseline result is preserved. Evidence: .codex/test-artifacts/240-ox-pack2-deterministic-builder/README.md, docs/SCENE_PACK_BUILDER.md, .codex/test-artifacts/240-ox-pack2-deterministic-builder/behavior-board.svg.

## Publication state

This is a prepared three-gate closeout. It does not establish successful publication. Gate 3 remains unresolved until the approved commit is verified on its approved remote branch. The portable approval record is the exact commit message and verified Git ancestry.

## Verification actually performed

- Two v3 fixture builds exited 0 and produced identical 3919130-byte ZIPs with SHA-256 e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075 and OX-54 identity sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e.
- The v2 baseline build exited 0 with OX-54 identity sha256:38a4b402d8a997e2c248c52b342bace98bb5553ae15142c072d1524fd9e65e1 and an archive byte-identical to the OX-30 reference.
- The selected invalid v3 source exited 2 for undeclared unexpected.py and left no output archive or temporary file.
- Standard-library archive inspection confirmed five sorted stored members, exact source payload bytes, fixed 1980 timestamp, Unix 0644 modes, zero extra fields/comments, and an archive below its cap.
- Source review confirmed immediate oversized top-level v2 signature routing to the existing validator. Automated tests, Android builds, and device runs were not run because the approved plan did not authorize them.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/240-ox-pack2-deterministic-builder/`. Archived plan: `.codex/history/plans/240-ox-pack2-deterministic-builder.md`. See the plan for stage checkpoints and exact boundaries.
