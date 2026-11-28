# Historical stable-ID reconciliation proposal — superseded

This document records a 2026-11-24 intake proposal, not the current roadmap state or an implementation instruction. Its proposed reuse of OX-99 and OX-100–OX-107 sequence was not adopted. The canonical `docs/ROADMAP.md` now records OX-99 as DONE under a different approved scope, followed by later Urban Park and shared scene-core outcomes. The generator and dependency edits described below are obsolete for the current roadmap. The earlier boards in `prior-drafts/` remain superseded, unapproved references. Retain the owner-supplied source and content directions below as dated proposal context; use the current roadmap and cycle evidence for implementation status.

**Owner source disposition (2026-11-24):** Preserve all three supplied PNGs byte-for-byte, including the middleground alpha profile. The owner identified `design_draft/OxygenWX_Living_Urban_Park_Concept_01_Visual_Reference.png` as the full-scene public-Park placement mockup with mock visual data. It is available and establishes intended visual-data placement; OX-41 limits its sample values to conceptual reference, not literal forecast/UI. The owner confirmed ownership of the three transparent PNGs and authorized review-board reproduction, asset derivation, in-app display, and distribution. Creator/source and any separate terms or attribution requirements for those PNGs were not provided. The three source layers share the mockup's 1024×1536 canvas, but exact layer-to-mockup registration has not been measured and no layer-separated original or exact source lineage is identified. Composition approval still gates source derivation and app integration.

**Owner content directions (2026-11-24):** Water tower = location surface; mural = selected current temperature, wind chill, and condition icon; banner = wind; separate board = daily date, HI/LO, and precipitation; bottom strip = daily forecast cards. The owner selected the `OxygenWX Streetcar Stop at Golden Hour.png` allocation: the shelter shows hourly NEXT HOURS values while the separate board keeps the daily summary. This supersedes the earlier three-day HI/LO shelter assignment and the earlier undecided/nonduplicate separate-board direction. Mock times/values remain illustrative. The Streetcar mockup depicts three hourly rows, but exact count/range is not separately confirmed. The supplied three PNGs contain no shelter; the existing app has a procedural shelter draw but no forecast sign. Its source/disposition and sign treatment remain open.

**Owner composition direction (2026-11-24):** The owner selected the recommended gated path: keep OX-99/OX-102 gated until the owner mapping and state matrix are completed and approved on the draft boards. This does not approve a board or supply element-to-plane assignments, reading placement, or fixed-art state choices.

## Proposed roadmap IDs at intake — not adopted as this sequence

| ID | Outcome | Position |
|---|---|---|
| OX-100 | Inventory and register the supplied Urban Park artwork sources | 1 |
| OX-101 | Specify the reusable three-plane world/layer ordering contract | 2 |
| OX-102 | Prepare owner-approved Park three-plane source assets | 3 |
| OX-99 | Integrate owner-approved Park base planes on Compose Canvas | 4 |
| OX-106 | Author a Park drawable-element artwork reference board | 5 |
| OX-103 | Draw one bounded Kotlin/Compose Park element in a supplemental layer | 6 |
| OX-104 | Bind first Park element motion to deterministic selected-time state | 7 |
| OX-105 | Prove the three-plane contract is world-independent | 8 |
| OX-107 | Reconcile existing Park polish slices with the artwork-first architecture | 9 |


## Proposed dependency changes at intake — not adopted

The following already-planned IDs retain their historical identity, names and original acceptance intent, but receive explicit reconciliation dependencies and notes: `OX-21`, `OX-22`, `OX-48`, `OX-63`, `OX-64`, `OX-65`, `OX-66`, `OX-67`, `OX-68`, `OX-86`, `OX-87`, `OX-88`, `OX-89`, `OX-90`. OX-48 and OX-86 are included because the supplied artwork overlaps the wall/signage and mural-material surface their outcomes address.

No DONE/ACTIVE/NEXT/DEFERRED slice is retitled, renumbered or declared complete. No IDs are recycled. `OX-107` is the explicit gate to determine future KEEP / REVISE / SPLIT / DEFER dispositions. Every audited slice receives a direct OX-107 dependency, including OX-21 and OX-22, so none can proceed while reconciliation is pending. The script retains existing outcomes rather than guessing that baked art satisfies them; its dependency changes require cycle/order validation against the canonical roadmap before adoption.

## Adoption warnings

- Roadmap specification: leaf IDs are stable, cycle IDs independent, sole NEXT must remain sole NEXT.
- The generator requires the repository's **actual current** `docs/ROADMAP.md`; it refuses existing IDs and mismatched headings. Do not overwrite a diverged roadmap blindly.
- A dependency is not an implementation authorization. Prior board approval fingerprints do not automatically cover modified scopes.
- OX-99 old boards are superseded, unapproved references. New draft behavior/UI boards are in `.codex/concepts/ox-99-park-behavior-board.*` and `ox-99-park-ui-board.*`; the owner selected the gated path. The nine-ID plane/disposition matrix, shelter source/sign treatment, exact hourly range, relation between the MURAL surface and center reading, reading order, and fixed-art state policy are still open. The content roles themselves are recorded above. Resolve the remaining choices, revise as needed, and obtain fresh owner approval.
- Concept 01 is the available owner-designated visual-data-placement mockup: tower location, mural current conditions (with owner-directed wind chill), wind banner, daily HI/LO/precipitation board, and bottom daily strip. Its mock values are not forecast truth. Use it for visual composition comparison; do not call it absent. Exact source-layer registration and source lineage are not yet established. The Streetcar Stop variant shows the selected hourly shelter and daily-board allocation, but its three displayed rows and sample times/values are not runtime inputs.
- The owner reports ownership and authorized use of all three supplied images for the planned scope; creator/source and separate terms or attribution remain unspecified. Exact live selected-time placement/order, row-level element-to-plane dispositions, shelter art/sign treatment, and static-art behavior across selected-time/weather/unavailable states remain owner decisions. The owner has resolved alpha handling by directing preservation as supplied. Keep derivation/integration gated until composition approval is recorded.
- OX-106's board gate is separated from its outcome: behavior and UI-artwork scope boards are pre-plan inputs; the drawable-element reference board is authored and approved as the slice output. Do not use the output board as its own prerequisite.
- If the canonical roadmap changes, reconcile with Codex instead of bypassing checks.
