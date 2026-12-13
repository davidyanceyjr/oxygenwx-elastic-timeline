# Urban Park mural focus behavior

## Approved outcome

The mural date and tower clock represent the same timeline-focused `Instant`, rendered in the selected location's IANA time zone. Advancing focus across local midnight changes both the mural date and time. The mural's accessible description follows the same instant.

## Preserved behavior

- The selected timeline instant remains authoritative; zoom and scene animation do not select a different time.
- Temperature, weather icon, description, and other weather facts retain their existing selected-fact and source-valid-time behavior.
- The selected location, location time zone, forecast interval, and timeline gesture ownership are unchanged.
- No new data is derived from meteorological facts; only the clock/date fixture source changes.

## Evidence boundary

The installed Pixel capture verifies the initial mismatch and a same-date focused scrub. The local-midnight date change is verified by the focused unit test and shown as an illustrative state transition in `ui-artwork.svg`; no installed cross-midnight capture is claimed.
