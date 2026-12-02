# Experimental verification: neutral Urban Park layers

## Scope

This raster-only experiment neutralizes the three Urban Park base planes, makes the sky renderer visible through the background plane, and enlarges/repositions the blank water tower so the foreground mural greenery and the hanging banner overlap its sides. It also addresses the lamp-shaped sky patch seen on the connected Pixel.

The city inscription, label placement, fixture placement, renderer code, and plane draw order were not changed. The existing order remains background, middleground, foreground.

## Artwork result

- All four exported plane resources remain 887 × 1774 RGBA PNGs. The middle plane contains the modern wide tank at 410 × 300 source pixels, offset to (325, 553).
- The background plane no longer bakes the clear-day blue sky into the upper region. Transparent sky reveals the existing renderer palette continuously around the lamp.
- The foreground matte retains the lamp, banner, mural, and other foreground objects. The previously visible blue sky-shaped patch around the lamp loop is absent in the final installed capture.
- Saturation and contrast were reduced and the tonal range was softened across the base art. Local artificial glow and warm reflection strength were lowered. No separate shadow or surface-illumination mask was added in this pass.
- The layered GIMP file is design_draft/UrbanPark_NeutralAtmosphere_Experimental.xcf; the original working copy was left untouched.

## Installed check

Command: python scripts/dev.py run --serial 8AKY0M32X

Result: Gradle BUILD SUCCESSFUL, streamed install succeeded, and the app launched on the connected Pixel 3 XL (serial 8AKY0M32X). The final capture is 1440 × 2960.

The first installed revision still showed the lamp-shaped sky patch. Inspection traced it to the background plane’s baked sky around a transparent lamp-shaped cutout. After removing the static sky pixels in that plane, the app was rebuilt and recaptured. The final screenshot shows one continuous renderer sky around the lamp and the wide tank behind the mural greenery and wind banner.

Evidence:

- Before the sky-mask correction: pixel-before-sky-mask-fix.png
- Final installed screen: pixel-neutral-final.png
- Lamp close-up: pixel-before-lamp.png, pixel-neutral-final-lamp.png
- Tower close-ups: pixel-before-tower.png, pixel-final-tower.png
- Earlier Pixel reference: pixel-reference-before.png

## Review boards

- Behavior board source and renders: .codex/concepts/193-neutral-park-layers/behavior-board.dot, behavior-board.svg, and behavior-board.png.
- UI artwork board source and render: .codex/concepts/193-neutral-park-layers/ui-artwork-board.svg and ui-artwork-board.png.

git diff --check completed with no output. No unit tests were run for this raster-only change; the scoped verification was the successful build/install and inspection of the installed scene and affected lamp/tower regions.

## Boundaries

The final screenshot uses the app’s sunny renderer palette, so its sky remains blue at runtime; the base background no longer supplies that blue. The underlying park illustration still contains its established material shading. This experiment does not add new renderer-controlled shadow or surface-lighting channels.
