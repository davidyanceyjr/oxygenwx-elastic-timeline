# OX-LS.7 Park contribution inventory

Date: 2026-12-20  
Baseline: `71b4989a95167a93d932ca3cdd414ce09ff25fe1`  
Candidate: OX-LS.7 working tree; candidate APK SHA-256 `6f1bb6daa5f6340793b50c13fdd4e8378570018db39712fe9717ee48f53cca54`

This inventory derives from `UrbanParkComposition.kt`, `AtmosphericScene.kt`, the accepted OX-LS.1–6 contracts, the scene-core API review, and the existing exact-anchor clear-day, cloudy-day, and bright-Moon pairs. It records the final source dispositions within the owner-approved scope. Installed comparisons are qualitative and do not claim every time/weather state.

| Contribution | Receiver and pass | Origin or role | Final OX-LS.7 disposition | Evidence and limit |
|---|---|---|---|---|
| Selected-time plate grade | Alpha-isolated background, middleground, foreground via `drawUrbanParkPlane` | OX-LS.2 selected-time environmental grade | **Retain** | All three Park depth planes continue through the grade path. Clear-day and cloudy-day pairs remain visually near baseline, with painted data readable. |
| Selected-time sky tint | Park background pass, separate from physical-plane grading | Existing selected-time sky treatment | **Retain** | Source path is unchanged. It fills the sky role while OX-LS.2 grades the physical planes. |
| Broad city glow | Low warm gradient over the Park background | Legacy contribution with a source comment awaiting OX-LS.5 review | **Retire** | OX-LS.5 supplies accepted localized air glow, bulbs, and receiver pools. The source has no additional distinct role for this broad fixture glow. |
| Solar directional response and projected silhouettes | Walkway and blue-wall receiver masks in the foreground | OX-LS.3 / OX-LS.6 | **Retain unchanged** | Accepted source contract and two-caster limit remain. OX-LS.6 reported that silhouettes are not clearly identifiable at full-screen scale; OX-LS.7 does not change geometry or contrast. |
| Lunar directional response and projected silhouettes | Same masked physical receivers | OX-LS.4 / OX-LS.6 | **Retain unchanged** | Accepted response remains. The eligible-Moon silhouette is not clearly distinguishable at full-screen scale in the inherited evidence. |
| Broad `NIGHT_FALLOFF` gradient | Full viewport after physical planes/natural response, before contact shadows and emitters | Legacy full-scene darkness treatment | **Retire** | It covered the physical planes already receiving OX-LS.2 grades and did not encode a separate sky-only role. At the matched bright-Moon anchor the candidate is brighter overall while remaining visibly nocturnal. This is qualitative evidence, not an all-night claim. |
| Fixed contact shadows | Walkway receiver mask in the contact-shadow pass | OX-LS.6 | **Retain unchanged** | The two accepted fixed contact shadows remain in the declared pass. |
| Emitter air glow, bulbs, and pools | Declared foreground fixtures and their receiver/glass masks | OX-LS.5 | **Retain unchanged** | Existing per-emitter calls and pass ordering remain. Deferred local pool occlusion is outside this slice. |
| Moon-local sky fill, clouds, stars, Sun/Moon visuals | Existing sky/celestial passes | Accepted Park sky/weather behavior and OX-LUN.10 | **Retain unchanged** | Source calls and semantics remain. The bright-Moon pair visibly retains the Moon and cloud presentation; no broader celestial-state claim is made. |
| Precipitation | Park weather wash and particle renderer | Existing weather behavior | **Retain; moved earlier** | The new pass order draws precipitation before painted date, location, and mural surfaces. The existing cloudy-day pair shows the cloud/precipitation scene and readable painted data. |
| Date, location/readout, and mural data | Painted Park inscriptions and placards | Existing product data surfaces | **Retain; render after precipitation** | Readable data are present in the clear-day, cloudy-day, and bright-Moon candidate captures. |
| First City and other non-Park paths | Existing theme-specific compositions and calls | Outside Park migration scope | **Retain unchanged** | No First City or other non-Park source call was modified. The focused First City theme and solar-path test classes pass. |

## Candidate pass order

The active Park sequence is sky underlay; background; stars; visible Sun; visible Moon; cloud layers; middleground; foreground and accepted natural response; contact shadows; emitter air glow; emitter bulbs; emitter pools; precipitation; date sign; location inscription; mural reader. The former `NIGHT_FALLOFF` pass is absent. Precipitation now draws before the painted data surfaces.

## Scope and evidence limit

The approved Gate 1 scope excludes new device interaction, installation/capture, scrubbing, world/location switches, and performance measurements. It keeps the three already collected matched pairs as qualitative documentation. No twilight or dark-night capture is an acceptance requirement. The two broad Park retirements have source-backed, distinct-role dispositions; the night comparison documents the selected bright-Moon anchor only. The owner approved this complete documentation package on 2026-12-20, bound to package SHA-256 `5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12`. Commit `e7db9b7a79a71f860d11c592068b5f5547bccc4e` is verified on `origin/main`; publication is complete.
