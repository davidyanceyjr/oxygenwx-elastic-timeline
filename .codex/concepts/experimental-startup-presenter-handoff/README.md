# Experimental startup presenter handoff

## Scope

Keep the currently prepared timeline visible while a replacement presenter is built for an active catalog with the same location, dataset, origin, and replay identity. Project the current selected instant and generation over the prepared recording during that short handoff, then swap to the new presenter and recording together. When the selected catalog identity differs, use the existing startup summary while the matching presenter is prepared.

The change affects the catalog startup and same-catalog refresh states in `MainActivity` and the presenter selection exposed by `CatalogTimelinePresenter`. It does not change catalog loading, source refresh policy, or timeline time-selection rules.

## Approved board package

Product owner approved both boards on 2026-12-14 after review of their rendered forms.

- Behavior: [`startup-presenter-handoff.dot`](boards/startup-presenter-handoff.dot), with SVG and PNG renders.
- UI artwork: [`startup-presenter-handoff-artwork.svg`](boards/startup-presenter-handoff-artwork.svg) and PNG render. The SVG embeds the installed Pixel capture used as the intended timeline appearance.

SHA-256 fingerprints of the approved files:

```text
842937387c8a9d231339abb66e60a5fe4892ca331c9e67bcd801be6d107b0b3f  boards/startup-presenter-handoff.dot
9b22e472296ca5fd6a3341f8b3100cee99622f8335725b96ce25c8895d97b28d  boards/startup-presenter-handoff.svg
263079095430db206c39abfeef323f2e7207dc35ca2e0f38b2191544c415e18b  boards/startup-presenter-handoff.png
e57d76673dcee39e926c3c067ff100e8feb7326d3951869ff7263cec3d47bd80  boards/startup-presenter-handoff-artwork.svg
deac823b08f8fd1d93008c4120c7bf734b0a9c71d7a65ab855c44ff2c039147b  boards/startup-presenter-handoff-artwork.png
```

## Acceptance and evidence

- Initial startup may show the weather summary until the first presenter is ready.
- Once the timeline is visible, replacement of a same-identity presenter must not show the startup summary again.
- The replacement catalog and presenter must be used after preparation completes.
- Different location or catalog identities must not reuse the old presenter.

Verification passed with:

```text
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.catalog.CatalogActivationCoordinatorTest' :app:assembleDebug --console=plain
BUILD SUCCESSFUL
```

Installed Pixel 3 XL evidence, UI hierarchy captures, and detailed limits are in the local ignored artifact directory `.codex/test-artifacts/experimental-startup-readiness-recheck/post-handoff/`. A pre-change cold-launch reference is in `.codex/test-artifacts/experimental-startup-readiness-recheck/`. The original second-summary flash was not captured before the change; the source flow identified it as a generation-triggered presenter reset, and the post-change same-location reselection showed the scene remaining visible through catalog preparation.

The device review was limited to cold startup and same-location reselection on the connected Pixel. No RTL, TalkBack, broad accessibility, or system matrix was run.
