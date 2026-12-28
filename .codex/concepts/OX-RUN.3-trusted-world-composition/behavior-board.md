# OX-RUN.3 — Trusted world composition

**Gate 2 behavior board candidate** · Source-derived behavior with installed proof · Owner approval pending.

![OX-RUN.3 behavior flow](behavior-board.png)

The board follows the implemented request and ownership path. A debug-only
exact-time request first reloads the pinned LIVE catalog row and applies the
selected instant. The internal reference and installed candidate then enter
the same host through existing registered world operations. The candidate
path admits only the named fixture identity in this cycle's proof. Candidate
registration failure stays closed; replacing or leaving an accepted candidate
detaches its draw node before closing its owner.

## Installed evidence

- The Sun portrait and landscape reference/candidate pairs use the same
  pinned Phoenix LIVE record and selected instant. The landscape route
  survives Activity recreation with zero provider source loads and storage
  writes.
- The FOG pair uses the existing debug REPLAY route and retains Chicago's
  saved name and display label with its replay facts.
- Candidate B is rejected as `CLOSED_OWNER`; candidate A remains visible and
  selected. The later lifecycle trace records `detach-requested`, `detached`,
  `closed:detached`, and zero loader slots and decoded bytes.

## Evidence and source references

- [Cycle evidence README](../../test-artifacts/246-ox-run3-trusted-world-composition/README.md)
- [World mapping matrix](../../test-artifacts/246-ox-run3-trusted-world-composition/world-mapping-matrix.md)
- [Ownership trace](../../test-artifacts/246-ox-run3-trusted-world-composition/world-ownership-trace.md)
- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionPolicy.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionAdapter.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackHostOwnership.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt`
- `app/src/debug/java/com/oxygen/weather/timeline/data/debug/CatalogPickerDelegate.kt`

The proof is debug-only and covers the named installed fixture and internal
reference. It does not establish general or release pack activation, trusted
origin, entitlement, different-art acceptance, or process-wide memory use.
The captures demonstrate the recorded visible roles and facts only; optional
Moon and stars roles are not claimed as installed proof.
