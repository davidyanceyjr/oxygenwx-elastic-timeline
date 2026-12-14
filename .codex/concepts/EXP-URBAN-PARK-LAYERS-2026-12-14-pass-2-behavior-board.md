# Experimental Urban Park Layer Refresh — Pass 2 Behavior Board

## Change

The Foreground source was updated after the first experimental pass. This pass replaces only `app/src/main/res/drawable-nodpi/urban_park_foreground.png` with `design_draft/UrbanPark-Foreground-Layer.png` byte-for-byte. Background and Middleground source/runtime pairs remain unchanged and byte-identical.

## Preserved behavior and code

Existing drawable identities, renderer code, Background → Middleground → Foreground order, and the shared viewport transform are retained. Overlay geometry, weather and celestial interpretation, forecast values, selected time, and timeline behavior receive no code changes.

## Board boundary

This is a Foreground image-resource refresh. The board defines the exact change and retained behavior; it does not claim a behavior or code implementation change. The installed Pixel captures document the resulting visual composition.
