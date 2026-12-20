# OX-LS.6 behavior board

**Gate 2 candidate · owner approval pending**

This board documents the installed implementation and its source-derived behavior. See [receiver geometry](receiver-geometry.svg), [source-state metadata](source-state-metadata.json), and the full [implementation review](footprint-implementation-review.md).

![Source-to-receiver flow and behavior](behavior-board.png)

## Implemented behavior

1. The Park receives the selected Sun and Moon directions and the existing source eligibility state.
2. Solar direction uses sunrise-to-sunset progress; lunar direction uses the existing east-left/west-right convention. The normalized projection points opposite the source horizontal component and toward image-down, with finite length capped at 280 source pixels.
3. The streetlamp lantern/post and mural-wall/ivy masks project from two fixed receiver anchors. Their widths are 52 and 58 source pixels, leaving visibly separate forms across the verified morning, high-midday, and late-afternoon samples.
4. The directional response is isolated to the selected natural source. Response is removed only beneath those two silhouettes, then a single neutral-contrast layer is applied to their union. The walkway receiver and foreground matte clip both response and silhouette.
5. Solar contrast keeps the `.48` cap and existing cloud multiplier. Lunar contrast keeps the `.24` cap, is proportional to illumination, and is absent below horizon, outside night eligibility, or at/below `.005` illumination.
6. Fixed contact shadows remain at the two bases, at most `.12` opacity with 4 px feathering. Directional silhouettes use 12 px feathering. Later Moonlight, `NIGHT_FALLOFF`, OX-LS.5 bulb, air-glow and pool contributions retain their established ordering.

## Installed evidence summary

- Phoenix 10:07 AM: two distinct silhouettes, attached to the recorded anchors.
- Phoenix 12:39 PM: both silhouettes remain distinct.
- Phoenix 4:03 PM: both silhouettes remain discernible as source direction turns left.
- Chicago 0% cloud fact versus 100% cloud fact: the overcast frame has visibly weaker direct-shadow contrast.
- Eligible bright Moon: no strong natural shadow; the Moon and pillar inscription remain visible. This is allowed by the approved plan.
- Weak/below-horizon Moon: no strong natural shadow.
- Four-line pillar inscription: readable in daylight and at night.

The final APK SHA is `c801baa9601dd926502e351f8ae31b79093d63cb89e884b93ef579f452a40d8b`. Automated tests were not run. The local-emitter occlusion capability remains deferred and unassigned.
