# Experimental outcome record: OX-LUN.5 — Production lunar phase renderer

Date: 2026-12-11

## Outcome

The CPU-light renderer and OX-LUN.3 neutral master are integrated into the shared First City and Urban Park lunar cue path. The typed selected-instant lunar state drives phase rendering; the provider daily facts remain separate. The existing calculated path, visibility, layer order, and Sun behavior are preserved. The implementation is present in commit `47af3ee`.

## Evidence and verification

`.codex/test-artifacts/OX-LUN.5-phase-renderer/README.md` records the installed phase captures, selected-instant round-trip comparison, focused tests, debug assembly, renderer-only Pixel performance, and limitations. Its captures show eight named phase states plus an intermediate phase in First City and waxing-crescent/full-Moon states in Urban Park. Renderer-only pooled frame p95 was 15.505 ms with 0% over 33.3 ms and 6.25 MiB peak retained renderer bitmaps against the OX-LUN.4 limits. The separate full-scene stress fixture did not meet those limits and is explicitly not claimed as passing app-wide performance acceptance.

The approved behavior and UI artwork packages are under `.codex/concepts/OX-LUN.5-phase-renderer-*`.

## Workflow limitation

The implementation and evidence were completed through an owner-authorized experimental sequence; no conventional cycle was created and `.codex/current.md` remained `IDLE`. This record preserves the actual outcome and limits for canonical roadmap intake. It does not claim broad accessibility or system acceptance.
