# Experimental Urban Park wall reader placement

## Scope

Keep Current Temp, the weather icon, Feels Like, and forecast description as one projected group on the blue foreground mural. Increase the group's height by two brick-width units, then lower it so the description sits just above the shrubs. Preserve selected-time data and the existing painted scene pipeline.

## Reference and installed evidence

- `pre-implementation-pixel.png` — connected Pixel 3 XL capture before source edits; used as the placement reference.
- `stretch-down-final-preview.png` — settled installed capture after the final geometry and description spacing adjustments; Florence, AL, 46°, Feels Like 40°, partly cloudy.
- `stretch-down-selected-time.png` — capture after a direct timeline drag; the mural reader changed to 38°, Feels Like 33°, and Clear Night while remaining in the same wall placement.
- The approved artwork board includes crops from both final installed states at `.codex/concepts/experimental-wall-reader-stretch/`.
- The captured description glyphs appear compressed in both installed states; this is documented on the approved artwork board for follow-up review.

## Verification

- `python scripts/dev.py run --serial 8AKY0M32X` — build passed (`BUILD SUCCESSFUL`), followed by debug install and launch on Pixel 3 XL serial `8AKY0M32X`.
- `adb -s 8AKY0M32X shell input swipe 720 2530 850 2530 900` — selected a different timeline time; the resulting screenshot confirms the mural values and condition update without leaving the wall.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/experimental-wall-reader-containment/stretch-down-final-preview.png` — captured the settled wall placement.
- `git diff --check -- app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt` — passed.

These checks cover the connected Pixel's displayed mural state and selected-time interaction. No automated test suite or broader device/accessibility matrix was run. The product owner approved implementation before board preparation and approved the behavior and artwork boards on 2026-12-10. This is experimental workflow work without a canonical roadmap slice; no roadmap approval or cycle activation is asserted.
