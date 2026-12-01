# Mural painted forecast reader — review package

**Status:** Owner-approved 2026-12-01 as a post-completion supplement to OX-120. No new cycle was opened.

## Scope represented

- Keep the temperature display and underlying forecast values unchanged.
- Center the forecast description in the open brick area beneath the temperature/icon pair; use larger sans-serif medium glyphs, up to two lines, with a 3° counter-clockwise adjustment around the lower line's start.
- Restore the weather symbol's native per-layer colors while sampling the wall's pigment texture at 0.82 layer alpha.
- Keep source-over compositing. The visual trials with Multiply, Overlay, and Screen were less legible or less faithful to the icon color.

## Evidence and source

- Before screenshot: `.codex/test-artifacts/mural-description-discussion/urban-park-current-screen.png`
- Result screenshot captured from the installed device: `.codex/test-artifacts/mural-description-discussion/paint-texture-results-evidence.png`
- Alternatives: `paint-texture-multiply.png`, `paint-texture-overlay.png`, and `paint-texture-screen.png`
- Changed code: `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt`
- UI board's before/result panels are crops of the cited full-screen captures. The captures show different selected forecast moments; weather values and condition artwork are not part of the proposed visual change.

## Approval boundary

Owner approval applies to the exact behavior and UI board files listed in the OX-120 roadmap addendum. It records the one-off experiment without reopening OX-120's closed cycle, changing its acceptance, or claiming additional installed interaction checks.
