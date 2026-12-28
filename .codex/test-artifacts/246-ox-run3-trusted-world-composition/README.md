# OX-RUN.3 cycle evidence

**Cycle:** `246-ox-run3-trusted-world-composition`  
**Slice:** OX-RUN.3  
**Gate 1:** Revision 10 approved by owner on 2026-12-28  
**Gate 2:** Documentation package and status addendum approved by owner on 2026-12-28  
**Installed APK:** Debug APK SHA-256
`94beebd32b8fbb008deda0444d8aaaf51d32fa1cb2f92a4edf800a5bb008c992`

## Result

On Pixel 3 XL `8AKY0M32X`, the debug proof compares the app-owned internal
reference with the installed OX-WORLD.3 fixture candidate through the same
host, selected facts, canvas geometry, and existing registered scene
operations. Sun portrait and landscape pairs use one pinned cache-only LIVE
record. The FOG portrait pair uses the existing debug REPLAY path and confirms
that Chicago remains the saved host label. A typed `CLOSED_OWNER` rejection
keeps candidate A visible while candidate B remains unpublished. The later
owner trace records draw-node detachment before close and then zero loader
slots and decoded bytes.

This is debug-only evidence for the named fixture and reference. It does not
establish general or release pack activation, trusted origin, entitlement,
different-art loading, or a process-wide memory measurement.

## Documentation and boards

- Contract and proof record: [trusted composition](../../../docs/SCENE_PACK_TRUSTED_COMPOSITION.md)
- Narrow contract status reconciliations: [manifest v3](../../../docs/SCENE_PACK_MANIFEST_V3.md) and [renderer compatibility](../../../docs/SCENE_PACK_RENDERER_COMPATIBILITY.md)
- [Behavior board](../../concepts/OX-RUN.3-trusted-world-composition/behavior-board.md), [UI artwork board](../../concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.md), and their editable/rendered DOT, SVG, and PNG files
- [World mapping matrix](world-mapping-matrix.md)
- [Ownership trace](world-ownership-trace.md)
- [Verification results](verification-results.md)

The complete documentation file inventory for this cycle is:

| Directory | Files |
| --- | --- |
| `docs/` | `ROADMAP.md`, `SCENE_PACK_MANIFEST_V3.md`, `SCENE_PACK_RENDERER_COMPATIBILITY.md`, `SCENE_PACK_TRUSTED_COMPOSITION.md` |
| `.codex/concepts/OX-RUN.3-trusted-world-composition/` | `behavior-board.md`, `behavior-board.dot`, `behavior-board.svg`, `behavior-board.png`, `ui-artwork-board.md`, `ui-artwork-board.svg`, `ui-artwork-board.png` |
| `.codex/test-artifacts/246-ox-run3-trusted-world-composition/` | `README.md`, `fog-post-label-fix-evidence.md`, `fog-post-label-fix-install-verification.md`, `world-mapping-matrix.md`, `world-ownership-trace.md`, `verification-results.md` |

The cycle plan/checkpoint at `.codex/plans/246-ox-run3-trusted-world-composition.md`
and `.codex/current.md` are workflow records also changed in this cycle.

## Installed capture index

Every image below is an original device screenshot. Its JSON sidecar names the
PNG, hierarchy XML, trace log, installed APK digest, device state, catalog and
world identity, selected reading, measured Canvas and transform, and content
digests.

| Pair | Reference | Candidate or retained state |
| --- | --- | --- |
| Sun portrait | `captures/sun-reference-post-proof-entry-portrait.png` | `captures/sun-candidate-post-proof-entry-portrait.png` |
| Sun landscape after Activity recreation | `captures/sun-reference-final-apk-landscape.png` | `captures/sun-candidate-final-apk-landscape.png` |
| FOG portrait | `captures/fog-reference-post-proof-entry-portrait.png` | `captures/fog-candidate-post-proof-entry-portrait.png` |
| Typed rejection | `captures/sun-rejection-post-proof-entry-before.png` | `captures/sun-rejection-post-proof-entry-after.png` |

All eight capture JSON/XML sidecars are adjacent to the PNGs. Older capture
sets and APK digest files remain preserved. The final post-proof-entry digest
is stored in `debug-apk-post-proof-entry.sha256`.

## Verification

- The focused Debug unit suite passed; see `focused-test-post-proof-entry.log`.
- `:app:assembleDebug` passed; see `debug-build-post-proof-entry.log`.
- The final digest verified with `sha256sum -c`; see `debug-apk-post-proof-entry.sha256`.
- Installed captures, hierarchies, and traces corroborate the reported states and geometry.
- A read-only integrity check passed for all eight final JSON sidecars, their
  common installed APK identity, and 25 linked PNG, hierarchy, and trace digests.
- `dot -Tsvg` and `dot -Tpng` rendered the behavior board; `rsvg-convert`
  rendered the UI board PNG from a temporary copy with its linked screenshots
  embedded. The editable SVG retains relative links to the original captures.
  Both PNG boards opened in `feh` and were visually reviewed.
- `python scripts/dev.py workflow`, `git diff --check`, and the final APK
  `sha256sum -c` check passed. A local Markdown/SVG reference check found all
  49 reviewed links present. A separate whitespace scan of all 15 text source
  files in the documentation inventory found no issues.

## Limits

Only the exact internal reference and installed PACK.5 fixture candidate were
proven. The debug proof route pins the exact cached LIVE row by `asOf` and
payload SHA-256 and rejects invalid proof-mode combinations. It performs no
provider source load or storage write. The FOG route is a separate debug
REPLAY activation. This cycle adds no new byte budget and proves no different
art or arbitrary third-party pack. The v2 route and policy-2 contract remain
unchanged. No broad device matrix, release install, performance sweep,
provider/network test, or process/GPU memory profile was run.
