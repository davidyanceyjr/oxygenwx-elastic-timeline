# Cycle 194-urban-park-inscription-style

Date: 2026-12-03
Roadmap items: OX-125

## Outcome

Cycle 194 completed OX-125 after the owner-authorized reverse sequence. The bundled Lora Italic inscription now follows the tower curve and uses warm umber on ivory. Installed Pixel 3 XL screenshots verify Florence, Winston-Salem, San Cristóbal de La Laguna, the selector handoff, and a selected-time scrub that updates the wall reader. Owner approval and fingerprints for both board packages are archived.

## Slice outcomes

- **OX-125 — DONE:** Installed Pixel 3 XL evidence confirms the Lora Italic inscription in muted umber on the curved ivory tower for Florence, Winston-Salem, and San Cristóbal de La Laguna. The long names fit on one line. Tapping the inscription opens Locations, and a focused timeline swipe updates selected time and wall-reader values. Evidence: .codex/test-artifacts/194-urban-park-inscription-style/README.md, .codex/test-artifacts/194-urban-park-inscription-style/device-current.png, .codex/test-artifacts/194-urban-park-inscription-style/winston-salem.png, .codex/test-artifacts/194-urban-park-inscription-style/san-cristobal-de-la-laguna.png, .codex/test-artifacts/194-urban-park-inscription-style/selector-after-inscription-tap.png, .codex/test-artifacts/194-urban-park-inscription-style/selected-time-scrub.png.

## Verification actually performed

- python scripts/dev.py workflow — passed after roadmap outcome update and before close.
- python scripts/dev.py run --serial 8AKY0M32X — passed earlier in the implementation pass; built, installed, and launched the app on the connected Pixel 3 XL.
- Five executions of `python scripts/dev.py screenshot --serial 8AKY0M32X --output <path>`, with `<path>` respectively `.codex/test-artifacts/194-urban-park-inscription-style/device-current.png`, `.codex/test-artifacts/194-urban-park-inscription-style/winston-salem.png`, `.codex/test-artifacts/194-urban-park-inscription-style/san-cristobal-de-la-laguna.png`, `.codex/test-artifacts/194-urban-park-inscription-style/selector-after-inscription-tap.png`, and `.codex/test-artifacts/194-urban-park-inscription-style/selected-time-scrub.png` — each capture completed and was inspected on-device.
- Device UI tree check — Choose location for San Cristóbal de La Laguna appeared on the inscription; after tap, Locations opened with San Cristóbal de La Laguna selected.
- Focused timeline swipe on Pixel — selected time changed from Thu Dec 3 around 9:02 PM GMT / 60° Cloudy or overcast to Sat Dec 5 around 3:58 PM GMT / 65° Mostly sunny; wall reader and timeline descriptions updated.
- git diff --check — passed before closeout.
- Not assessed: RTL, TalkBack, motion settings, other devices, or broad system acceptance.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/194-urban-park-inscription-style/`. Archived plan: `.codex/history/plans/194-urban-park-inscription-style.md`. See the plan for stage checkpoints and exact boundaries.
