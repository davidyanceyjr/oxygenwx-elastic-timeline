# OX-132 selected-time Sun-stage behavior contract

**Status:** Revised board package pending product-owner reapproval after the owner selected Option 3 on 2026-12-09.

## Source behavior and boundaries

OX-131 controls all solar meaning. It supplies the absolute selected `Instant`, geometric solar elevation, semantic phase, optional sunrise/sunset pair for the catalog location local date, and the existing path geometry. OX-132 selects visual-only sky tint from that selected reading. It does not classify solar phase, infer events, move the path, add inputs, or read wall-clock time.

The owner-directed Urban Park layer order is `SKY_UNDERLAY → BACKGROUND → STARS → SUN → MOON → CLOUDS → MIDDLEGROUND → FOREGROUND` (with existing overlays at their defined positions). The Sun pass is the first pass above BACKGROUND and remains below MIDDLEGROUND and FOREGROUND. Buildings may fully occlude the Sun disk. Disk visibility is not an OX-132 acceptance criterion; the six sky tints are the visible stage cue. Do not move the Sun pass above buildings or alter OX-131 coordinates to make the disk visible.

A missing or invalid event pair keeps OX-131 `UNAVAILABLE` behavior and does not select an OX-132 treatment or infer a Sun path. Scene color is illustrative, not an atmospheric observation or forecast.

## Proposed visual-stage rules

All comparisons use the selected `Instant` and typed OX-131 values.

| Stage | Exact selection rule | Accepted visible cue |
|---|---|---|
| Blue hour | Outside supplied interval with valid events: before sunrise at `−12° ≤ elevation < −6°`; after sunset at `−12° ≤ elevation < 0°` | Cool, restrained sky tint |
| Dawn | Before supplied sunrise and `−6° ≤ elevation ≤ 0°` | Restrained warm horizon tint |
| Sunrise | Inside event interval, normalized progress `0 ≤ u < 0.15` | Peach-tinted sky |
| Midday | `0.15 ≤ u < 0.70` | Subtle cool/blue sky tint |
| Evening | `0.70 ≤ u < 0.90` | Warm sky tint |
| Sunset | `0.90 ≤ u ≤ 1` | Deeper warm/red sky tint |

For in-interval stages, `u = (selectedInstant − sunrise) / (sunset − sunrise)`, clamped to `[0, 1]`. Cross-fade neighboring in-interval tints linearly in a daylight-progress band 4% wide centered on `u = 0.15`, `0.70`, and `0.90`. These visual boundaries do not alter OX-131 `DAY`, `DAWN`, `DUSK`, `NIGHT`, or `UNAVAILABLE` meanings. Before sunrise, Blue Hour spans `−12°…<−6°` and Dawn spans `−6°…0°`. After sunset, Blue Hour spans `−12°…<0°`. Below `−12°`, existing night art remains.

The selected Sun path and supplied sunrise/sunset endpoint coordinates remain exactly as OX-131 defines them. The scene composition can conceal the disk behind foreground architecture; OX-132 does not require the disk to be visible at any selected instant. The stage acceptance is based on sky tint alone.

## Appearance and transitions

Use the six tints from the current OX-132 selected-time projection, blended as specified above, in the existing sky underlay. Keep the six stage interiors distinguishable while preserving the ordinary scene gradient and all readable forecast facts. Do not use disk opacity or disk/glow asset visibility as a stage cue. No new weather or atmospheric claims are made.

## Preserved behavior

- Same selected-time reading yields the same scene tint; no wall-clock drift.
- OX-131 events remain the only path anchors; OX-132 adds no visibility/path rules.
- OX-131 location, selected-instant, solar-position, phase, event, path, and unavailable semantics remain unchanged.
- Keep the Sun pass between BACKGROUND and MIDDLEGROUND; no Sun disk in front of buildings.
- Limit rendering changes to Urban Park's nearby sky treatment. Preserve lunar/weather artwork, other themes, forecast facts, labels, controls, and timeline behavior.
- Static presentation carries the same selected-time scene meaning.
- Installed captures establish visible tint and readability, not disk visibility.

## Owner review points

1. Confirm the six selected-time stage rules and sky tint as the only accepted visible stage cue.
2. Confirm the Sun pass remains between BACKGROUND and MIDDLEGROUND and that architectural occlusion of the disk is accepted.
3. Confirm OX-131 path coordinates and exact sunrise/sunset endpoints remain unchanged.
4. Confirm 4% in-interval cross-fade bands and unchanged OX-131 semantics.

The companion UI artwork board `.codex/concepts/OX-132-sun-stage-visuals/ui-artwork.svg` shows six tint states with the Sun occluded by architecture. The prior exploratory mock-up and source assets remain design history only and do not define visible-disk acceptance.
