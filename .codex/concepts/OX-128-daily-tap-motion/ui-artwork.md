# OX-128 daily timeline tap motion — UI artwork notes

The board preserves the current atmospheric scene and daily timeline. It depicts three affected states:

1. The selection travels from the central playhead toward the tapped time, and the selected-time weather follows it.
2. A tap anywhere on the timeline pauses at the current instant and does not use that tap's coordinate.
3. The next tap starts a new trip from the paused instant.

The board introduces no visible pause control, panel, or new overlay. Manual dragging remains the direct, faster navigation path. Hourly tap behavior is unchanged.

The live installed Pixel 3 XL screenshots under .codex/test-artifacts/timeline-tap-motion-experiment/ are implementation evidence, not substitutes for this appearance board. The product owner approved this board with the behavior board on 2026-12-05; exact package fingerprints are recorded in `owner-approval.md`.
