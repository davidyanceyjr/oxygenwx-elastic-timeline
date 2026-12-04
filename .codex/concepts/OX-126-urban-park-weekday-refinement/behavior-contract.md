# OX-126 behavior board contract

**Review state:** Proposal for owner review; implementation is already approved and installed under the owner-authorized reverse sequence.

## Changed behavior

- Urban Park's arch line uses the complete English weekday (`EEEE`) in title case, such as `Thursday`, instead of an uppercase three-letter abbreviation such as `THU`.
- The lower sign line remains the uppercase spelled-out month and day, such as `DECEMBER 3`.
- Both lines continue to derive from the same authoritative selected instant resolved in the selected location's time zone. The selected date and accessible date description continue to use that date.
- The full weekday is centered over the month/day line with the approved final optical adjustment: 9 px left and 11 px down from the prior reference placement, with a 2-degree counterclockwise slope matching the sign's perspective.

## Preserved scope

Date changes during selection and local-midnight transitions, month/year boundaries, timeline gestures and selection semantics, weather facts, sign artwork, and all other worlds retain their existing behavior. No forecast data or year label is added.

## Evidence boundary

The focused `UrbanParkDateSignTest` verifies full-name formatting, local-date derivation, date boundaries, accessibility text, and final text-region geometry. The connected Pixel capture verifies the installed appearance for Thursday / December 3. The before and after captures show different selected dates; they are a visual comparison, not a controlled same-date interaction test. Daily/hourly scrub behavior was not re-exercised after this refinement.
