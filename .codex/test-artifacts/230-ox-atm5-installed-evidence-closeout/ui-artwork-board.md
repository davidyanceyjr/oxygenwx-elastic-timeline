# OX-ATM.5 UI-artwork board — cycle 230

**Gate 2 documentation candidate · owner approval pending**  
**Capture source:** installed published debug build on Pixel 3 XL `8AKY0M32X`. Each original screenshot is paired with its accessibility XML and capture metadata. REPLAY means deterministic debug catalog data captured from SIMULATED, not live provider output.

![Four actual installed Park replay states](ui-artwork-board.png)

## Capture interpretation

- **Rain and snow:** the mural and condition banner show the selected 9:00 AM CDT event from their typed replay datasets. The visible scene field is the combined FAR and NEAR result; FAR/NEAR labels are placed outside each product screenshot and do not appear in the app.
- **Dry tie:** the exact 19:30 CDT SG4 tie shows 0% precipitation. The fixture’s 19:00 CLEAR and 20:00 RAIN facts establish the earlier-value tie rule. The visible scene condition says Fog, so this board does not label the screenshot clear sky.
- **Unknown midpoint:** the fixture omits the 11:00 hourly record. At selected 11:30 CDT, the UI reports temperature unavailable and “Condition from 10:00 AM CDT; selected hour unavailable.” The displayed Fog label is retained as an observed fallback condition; the selected hourly value remains unavailable.

The raw screenshots are retained unmodified: [rain](rain.png), [snow](snow.png), [dry tie](dry.png), [unknown midpoint](unknown.png). Their sidecars and accessibility captures are linked from [README](README.md). No mockup or inferred screenshot is used.
