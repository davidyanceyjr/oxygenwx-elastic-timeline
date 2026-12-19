# OX-LS.5 — Installed release emitter comparison

**Gate 2 documentation candidate** · Cycle `221-oxls5-artificial-emitters` · Owner review pending

The left panel uses the owner-provided “Twin Lamps in a Quiet Brick Alley” image as the placement and light-cast reference. The center panel is the actual non-debuggable Pixel 3 XL release capture at Friday, December 18, 8:45 PM MST, before the layer-order correction; neither emitter contributed visible light. The right panel is the actual installed release at the same selected instant after the correction and the surface-light refinement. It shows the warm source in each fixture and a localized wall wash and walkway pool.

The board's images are optimized embedded previews derived from the preserved source image and device captures. Full-size captures and their JSON sidecars remain unchanged in the [cycle evidence directory](../../test-artifacts/221-oxls5-artificial-emitters/README.md). The original before-and-after screenshots are not crops or mockups.

The board also includes close views of the sconce and streetlamp, plus a summary of the selected daytime, evening, and night states. Android reported package flags without `DEBUGGABLE`; the release APK was locally signed for sideloading with the available debug keystore. This signing choice did not change the release variant or make the installed package debuggable.

Visual review is qualitative. It does not measure luminous output, establish exact real-world bulb technology, or claim a physically complete optical simulation. The editable [installed comparison](ui-artwork-board.svg) and rendered [UI artwork board](ui-artwork-board.png) are submitted for Gate 2 review; owner approval remains pending.
