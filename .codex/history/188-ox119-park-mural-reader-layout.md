# Cycle 188-ox119-park-mural-reader-layout

Date: 2026-11-30
Roadmap items: OX-119

## Outcome

Completed OX-119 by placing the Park reader temperature and smaller matching icon at the wall upper-left and the description in the lowest unobstructed wall band above the fixed precipitation marker. The selected-time data path, reader face, projection, clipping, shared renderer, artwork, and fact positions remain unchanged. Installed Pixel 3 XL evidence covers supported, long-description, unavailable, and focused scrub states. The 12:00 to 12:51 PM scrub changed the icon and description; temperature remained 48°F across those adjacent samples. Scoped accessibility readings and limitations are recorded. No automated tests or broad system/device matrices were run.

## Slice outcomes

- **OX-119 — DONE:** Implemented the Park-owned reader layout with the temperature and smaller matching icon in the upper-left wall band and the description in the lowest unobstructed full-width band above the fixed precipitation marker. The existing face, projection, clipping, renderer, artwork, selected-time data path, and forecast fact positions remain unchanged. Pixel 3 XL captures show a supported state, complete two-line long label with visible separation from the marker, explicit unavailable treatment, and one focused scrub that changed the selected icon and description from the same selected instant; temperature remained 48°F across the adjacent samples. Scoped accessible readings and exact verification results are recorded in the evidence README. Workflow, contract, build/install, and git diff --check passed; no automated tests or broad system matrices were run. Evidence: .codex/test-artifacts/188-ox119-park-mural-reader-layout/README.md, .codex/test-artifacts/188-ox119-park-mural-reader-layout/normal-supported-urban-park.png, .codex/test-artifacts/188-ox119-park-mural-reader-layout/long-description.png, .codex/test-artifacts/188-ox119-park-mural-reader-layout/unavailable-state.png, .codex/test-artifacts/188-ox119-park-mural-reader-layout/scrub-before.png, .codex/test-artifacts/188-ox119-park-mural-reader-layout/scrub-after.png.

## Verification actually performed

- python scripts/dev.py workflow — Workflow scaffold: OK at CLOSEOUT.
- python scripts/dev.py contract — Transport contract passed: isolated package, approved Internet only, no location/background/cleartext/release debug exposure, pure projection.
- python scripts/dev.py build — BUILD SUCCESSFUL in 1s.
- python scripts/dev.py run --serial 8AKY0M32X — BUILD SUCCESSFUL; streamed install succeeded; MainActivity launched.
- adb devices -l — Pixel 3 XL 8AKY0M32X connected.
- adb shell wm size — Physical size: 1440x2960; adb shell wm density — Physical density: 560.
- Scoped Pixel 3 XL screenshots and uiautomator hierarchy inspection confirmed the supported, long-description, unavailable, selected-time scrub, and accessible-reading evidence documented in .codex/test-artifacts/188-ox119-park-mural-reader-layout/README.md.
- git diff --check — passed.
- No automated tests were added or run; no RTL, TalkBack, or broad system/device matrix was performed.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/188-ox119-park-mural-reader-layout/`. Archived plan: `.codex/history/plans/188-ox119-park-mural-reader-layout.md`. See the plan for stage checkpoints and exact boundaries.
