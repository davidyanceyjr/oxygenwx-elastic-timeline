# Blue mural reader stretch — behavior contract

## Review scope

This board package documents the implementation diff approved for review after implementation. It is an experimental, diff-derived package: `.codex/current.md` remains `IDLE`, so the boards do not assert a selected roadmap slice, dependency resolution, cycle intake, or a canonical roadmap approval record.

## Proposed behavior represented by the diff

- Current Temp, Feels Like, forecast icon, and forecast description are built from the existing selected-time reader and painted as paths on the foreground scene surface.
- The current group bounds are measured. The common vertical scale adds `2/5` of the local wall width to the group's height (the code treats the mural inset as five brick widths across) and anchors that increase at the lower group edge.
- All four fixtures receive the shared downward offset. The description receives an additional 170 local units so it clears Feels Like and sits near the shrub line. Multi-line descriptions use a taller path box and 1.5 line spacing.
- The wall face clip extends to normalized y `.700`; the text-region quad used to size/project the painted inset remains separately defined.
- A timeline scrub continues to replace the displayed values, symbol, and description from the selected instant. It does not change forecast-time or zoom semantics.

## Boundaries

Preserve the typed reader inputs, selected-instant ownership, foreground scene layer, and existing painted pigment pipeline. Do not add forecast values, modify timeline interactions, change scene composition outside the mural face, or claim broader system/accessibility acceptance from the Pixel captures.

## Evidence attached to this review

- `.codex/test-artifacts/experimental-wall-reader-containment/stretch-down-final-preview.png` — Florence, AL, 46°, Feels Like 40°, partly cloudy.
- `.codex/test-artifacts/experimental-wall-reader-containment/stretch-down-selected-time.png` — after a direct timeline scrub: 38°, Feels Like 33°, Clear Night.
- Both installed captures keep the mural group on the blue face and the description above the shrubs. They are implementation evidence, not approval of this board package.
- The captured description glyphs appear compressed in both states; this is visible in the artwork board and remains an explicit owner review point.

## Owner review

Pending. No board approval, plan finalization, cycle activation, commit, or push is asserted.
