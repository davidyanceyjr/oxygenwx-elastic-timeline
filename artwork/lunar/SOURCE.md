# Lunar artwork source and reuse record

Created: 2026-12-10

## Source image

- File: `moon-master-source.png`
- SHA-256: `3242eefc5ffca3d42e28f234161befcff90c874f8d4d63d9fab7d807163377e8`
- Dimensions/mode: 1254 × 1254, RGBA, transparent background.
- Origin: generated with the built-in Codex `image_gen.imagegen` tool on 2026-12-10. This exact source file is kept in the repository; offline outputs do not require another generation call.
- Reference input: the user's connected Pixel 3 XL capture at `.codex/test-artifacts/OX-LUN.3-lunar-artwork/pre-implementation-pixel-reference.png`, used only for painterly tone and approximate on-screen scale. No image pixels, scene elements, text, or assets were copied from the capture.
- No third-party image, texture, or stock source was used.

## Generation prompt

```text
Use case: stylized-concept
Asset type: source artwork for a transparent mobile-app lunar master image
Primary request: Create one centered, complete full Moon disc viewed straight on, using the familiar near-side lunar face with stable, recognizable maria and crater geography. This neutral source master will be lit later by deterministic offline processing and must not imply any phase.
Input images: Image 1, the Pixel 3 XL app screenshot, is for painterly tone and approximate on-screen scale only. Do not copy its sky, clouds, scene objects, text, colors, or composition; create only the isolated Moon disc.
Style/medium: restrained painterly realism suited to a detailed illustrated weather scene; crisp but subtle lunar surface detail; neutral charcoal-to-silver grayscale.
Composition/framing: square canvas; one complete circular lunar disc centered precisely, north-up, with a small even transparent margin and clean silhouette.
Lighting/mood: flat neutral diffuse illumination across the whole disc so all regions remain similarly visible; no directional sunlight or phase terminator. Only soft nondirectional relief.
Color palette: grayscale only, no blue, cream, gold, atmosphere, or color grading.
Constraints: genuinely transparent background; stable recognizable near-side landmarks; leave phase appearance to later offline processing.
Avoid: crescents, partial phase, dark hemisphere, cast shadow, glow, halo outside the limb, stars, sky, clouds, text, watermark, rings, multiple moons, exaggerated craters, dramatic side lighting.
```

## Reuse terms checked at creation

The current [OpenAI Terms of Use](https://openai.com/policies/terms-of-use/) state that, as between the user and OpenAI and to the extent permitted by applicable law, the user owns the output. They also say that generated output may not be unique and that the user is responsible for input and use. Checked 2026-12-10. This record does not claim exclusivity or a guarantee against third-party similarity or infringement; the image was reviewed for this app's intended use.

## Offline derivation

Run `python scripts/lunar_artwork.py` with ImageMagick 7 and `rsvg-convert` available on `PATH`. The committed source and script deterministically produce the shared neutral 512 × 512 RGBA surface, an Urban Park-only 512 × 512 surface, the separate 1024 × 1024 RGBA radial glow, and independent eight-phase comparison sheets. The Park master uses a monotonic tone lift on the neutral surface; the phase renderer applies it only to direct-lit pixels, leaving the dark hemisphere on the shared neutral tones. Both masters retain the same alpha silhouette and surface registration. First City continues to use `moon_surface_neutral.png`. The phase sheets use the same pixel-aligned surface in every phase; only the computed illumination field and, in the Park sheet, lit-surface tone change. Each sheet has a second row composited over a light scene background. See `scripts/lunar_artwork.py` for dimensions, tone curve, registration, lighting equations, and validation checks.
