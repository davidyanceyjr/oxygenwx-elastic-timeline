# Draft Plan: Moon Asset Illumination in the Urban Park Scene

**Status:** Draft for owner review. This is a future, inactive slice. No implementation is authorized by this draft.

## Problem

The Dec 21, 8:27 PM connected-device state shows a highly illuminated Moon, but the lunar disk still reads as dark and does not appear to reflect the clear night sky. Scene-wide ambient Moonlight is a separate effect and does not correct the Moon asset's own apparent illumination.

## Proposed bounded scope

Inspect and adjust only the Urban Park Moon rendering path and its Moon artwork so the disk's apparent luminance tracks the selected lunar illuminated fraction. Keep the current weather facts, lunar phase calculations, other scenes, and scene layout unchanged. Preserve surface detail and a visible terminator at partial phases; avoid a flat white disk or a broad sky wash.

Relevant starting points:

- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`: `drawUrbanParkLunarCue` and the selected Moon cue.
- `app/src/main/res/drawable-nodpi/moon_surface_neutral.png`
- `app/src/main/res/drawable-nodpi/moon_glow.png`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLunarOpacity.kt`

## Acceptance evidence

- Capture the installed Urban Park scene on a clear night at a new/low, quarter, and full/high-illumination Moon state.
- The disk itself is visibly bright at high illumination, retains realistic texture, and shows the correct illuminated side at partial phase.
- Low illumination remains dim, and the effect does not brighten the Moon during daylight or when it is below the horizon.
- Review the exact asset and code diff before deciding whether to authorize implementation.

## Gate

This draft does not select a stable slice ID, activate work, approve implementation, or authorize publication. The owner must review and approve a bounded plan before that future slice begins.
