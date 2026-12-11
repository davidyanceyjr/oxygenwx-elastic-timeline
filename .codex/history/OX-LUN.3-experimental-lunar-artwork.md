# Experimental slice closeout: OX-LUN.3 — Transparent lunar master artwork

Date: 2026-12-10

## Workflow record

The owner authorized the experimental reverse sequence: implementation, focused verification, boards, evidence, board approval, then commit and push. The standard board-before-implementation order was intentionally not enforced. No conventional cycle was created; `.codex/current.md` remains `IDLE`. The approval and package fingerprints are recorded here because `scripts/codex_cycle.py approve-board` accepts approvals only for a planned cycle at its BOARDS stage.

The owner approved the complete OX-LUN.3 implementation before work began, and approved the exact behavior and UI board package on 2026-12-10 after review. Approver: **User (product owner, in-session)**.

## Outcome

**OX-LUN.3 — DONE in this experimental record.** Added a transparent, centered neutral-grayscale near-side lunar master, an independently bounded transparent glow, and a two-background eight-phase art-direction reference sheet. The same committed source image drives all offline derivations. The selected Pixel capture informed painterly tone and approximate on-screen scale only; no pixels, scene elements, text, or assets were copied from it.

The production master is 512 × 512 RGBA with a 472 × 472 centered body bound. The separate glow is 1024 × 1024 RGBA with a 960 × 960 centered alpha bound. The phase sheet uses one registered surface for New Moon through waxing and waning phases on dark and light backgrounds. Its side lighting is illustrative and makes no observer-relative orientation claim. No runtime renderer was selected and no lunar scene integration, drawing, or path behavior was added.

## Approved board package

The behavior board records the source-to-output pipeline, independent dimensions and bounds, deterministic validation, retry loop, SG.8 provider-fact boundary, and exclusion of runtime integration. The UI artwork board includes the installed Pixel baseline, master and glow previews, and the two-background phase sheet. The complete package was displayed for owner review. The owner's approval applies to these exact files:

| File | SHA-256 |
| --- | --- |
| `.codex/concepts/OX-LUN.3-lunar-artwork-behavior-board.dot` | `e2778429f6568b0d68a75808541c2596c35389f298532c61f73aa426292fa97b` |
| `.codex/concepts/OX-LUN.3-lunar-artwork-behavior-board.svg` | `2deb0132d5fa1f89ed33d5facff82d5b3125cdec4915aa076960ac18fc2ffca2` |
| `.codex/concepts/OX-LUN.3-lunar-artwork-behavior-board.png` | `f3267456ad6046bcb598f9a6746e4bc4aeaf0f50356e870c3f7c3fe5317bc188` |
| `.codex/concepts/OX-LUN.3-lunar-artwork-ui-board.svg` | `dd64cc0586fa224e0735941e2d15b92ff28a2360cf2935d8cde3498845ab5f71` |
| `.codex/concepts/OX-LUN.3-lunar-artwork-ui-board.png` | `8650bb3f1cefaac39b25411978979cb4d1f566ca4354267c4d301ea586302c20` |

## Evidence

Detailed generation contract, validation results, output hashes, device details, and limits are preserved at `.codex/test-artifacts/OX-LUN.3-lunar-artwork/README.md`.

The pre-implementation capture was taken from Pixel 3 XL, Android API 31, serial `8AKY0M32X`, at 1440 × 2960. It shows Killen, AL, with the selected timeline chip at 4:53 PM and the existing lunar placeholder partly obscured by the foreground wind sign. It is scale and composition context only, not post-change installed acceptance evidence. Capture SHA-256: `8596117baf96f42fc346b2a4de64897fb184d1ac98b4e4b3fad4b5901f59f63c`.

The committed source is `artwork/lunar/moon-master-source.png`; `artwork/lunar/SOURCE.md` preserves the exact prompt, reference-input role, provenance, and reuse record. The recorded terms review does not claim exclusivity. No third-party image or texture was used.

| Output/source | SHA-256 |
| --- | --- |
| `artwork/lunar/moon-master-source.png` | `3242eefc5ffca3d42e28f234161befcff90c874f8d4d63d9fab7d807163377e8` |
| `artwork/lunar/SOURCE.md` | `634e294ae975defefa8321270581a279a2da7b53cf94b678e1dddff3f1dfd163` |
| `scripts/lunar_artwork.py` | `346389b4cf9006d11f1fb614f250acd7ae5db01a82408d82b1d75a58089cf14a` |
| `app/src/main/res/drawable-nodpi/moon_surface_neutral.png` | `36d21b06dfb6b7bb1faef0e68245f732a96cc16d5a128b6463a25ab691a1362b` |
| `app/src/main/res/drawable-nodpi/moon_glow.png` | `1935b9e225061f097071304a53812d7cfcf484a6e197078e75176c146f6bad59` |
| `artwork/lunar/phase-reference-sheet.svg` | `8f11b11557310222a16dc6339797a50ad701808ad070cf532e7f2aace9d8100f` |
| `artwork/lunar/phase-reference-sheet.png` | `91c826a7bf46056a40f350154f2c14d4d0285f288401abe40192892651fcedca` |

## Verification performed

- `python scripts/lunar_artwork.py` — passed; generated and internally validated the master, separate glow, phase sheet, and light/dark composites.
- `python scripts/lunar_artwork.py --check-only` — passed after board approval; regenerated outputs matched saved artifacts byte for byte. Validation covers PNG dimensions and RGBA color type, alpha bounds and normalized centers, grayscale surface and transparent edge pixels, common phase silhouette, illumination progression, and both scene-background composites.
- `./gradlew :app:processDebugResources` — passed; 24 tasks, 7 executed and 17 up to date. Android resource processing accepted both production PNGs.
- Visual review of the neutral master, separate glow, light/dark composites, phase sheet, and both board renders found no background-colored halo and retained common lunar landmark registration.
- `git diff --check` and source/board whitespace checks — passed before commit.

Build tools used for verified outputs: ImageMagick 7.1.2-37 Q16-HDRI and `rsvg-convert` 2.63.4.

## Limits

The lunar assets are not wired into the application. The Pixel capture is pre-implementation context, so no post-change installed visual acceptance is claimed. No independent astronomy comparison is relevant to this artwork-only slice. Accessibility, RTL, TalkBack, and broad system acceptance are outside its scope. The experimental lunar workstream has not been migrated into the canonical roadmap or assigned a conventional cycle ID.
