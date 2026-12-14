# Experimental Urban Park Layer Refresh — Behavior Board

## Requested change

Use the three current `design_draft/` Urban Park exports as the runtime scene planes. The Background, Middleground, and Foreground source-to-resource pairs are byte-identical after replacement; all six files are 887×1774 RGBA PNGs.

## Preserved behavior and code

The existing drawable resource names and renderer remain in place. The scene continues to draw Background → Middleground → Foreground with the established shared viewport transform. Overlay geometry, weather and celestial interpretation, forecast values, selected time, and timeline behavior receive no code changes.

## Board boundary

This is an image-resource-only experiment. The board defines the exact mapping and retained behavior; it does not claim a behavior or code implementation change. The installed Pixel capture documents the resulting visual composition.
