# OX-127 behavior contract

## Approved scope

In Urban Park, the banner presents a `Wind` heading using bundled Google Fonts **UnifrakturCook Bold**, followed by one left-aligned line: the selected direction abbreviation, one space, and the already formatted speed with its unit (for example `NE 7 mph`). The wind glyph and feels-like temperature are absent from the visual banner and its accessible description. The banner continues to reflect the authoritative selected forecast instant.

## Reading rules

- Direction comes from the selected-time typed wind projection and uses the existing eight-point compass abbreviation.
- Speed is already formatted for the active display unit before it reaches the banner.
- Missing direction and speed are independently represented as `—` in the visual line and as unavailable in the accessible description.
- The accessible description identifies wind, the spoken direction when available, and speed when available. It does not include feels-like temperature.
- The original fixture code, canonical values, and fixture units are unchanged; only the rendered projection is reformatted.

## Preserved scope

The existing flag, lower precipitation and humidity facts, selected-time behavior, and non-Urban-Park layouts remain as before. No wind icon is part of the approved treatment; the owner reviewed a black-icon iteration and selected the icon-free version.

## Implementation evidence

Implementation and focused verification preceded these boards under the owner-authorized reverse workflow. The owner approved the icon-free implementation on 2026-12-04. The focused `UrbanParkWindBannerReadingTest` passed, and the installed Pixel 3 XL hourly captures show `S 6 mph` at 7:00 AM changing to `N 7 mph` at 5:42 AM. This board package is a post-implementation design record, not a claim that boards preceded implementation.
