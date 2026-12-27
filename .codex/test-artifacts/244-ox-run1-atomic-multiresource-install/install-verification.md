# OX-RUN.1 installed v3 generation evidence

- Fixture: `registered-park-fixture-v3.zip`
- Pack ID: `registered-park-fixture-v3`
- OX-54 identity: `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`
- App-managed registration: `Registered Park fixture` / `run1-v3-test` / `COMPATIBLE`
- Pointer bytes: 90 (existing schema 1 format)
- Install record: `install-4a3be7e419c947c98d5790cfd6487f78.bin`, schema 2, 2367 bytes
- Exact manifest bytes: 1736
- Resource total: 3916742 bytes
- Expanded generation: 3919109 bytes
- Candidate plus two pointer copies: 3951877 bytes
- Replacement peak for this fresh install (old generation 0): 3951877 bytes
- Installer-owned working data estimate: 3935493 bytes
- Materialized nodes: 8 (preflight 8)

## Stored resources

- `assets/world/background.png`: 1176132 bytes; SHA-256 `518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85`
- `assets/world/middleground.png`: 1000733 bytes; SHA-256 `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd`
- `assets/world/foreground.png`: 1726943 bytes; SHA-256 `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183`
- `assets/world/walkway-mask.png`: 12934 bytes; SHA-256 `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed`

## Result

The selected JUnit test installed the four declared files and one record under one generation, resolved the same typed set with a fresh installer, and verified defensive copies. Resource and identity digests were checked from the installed files. This evidence comes from the test's temporary app-private filesystem; it is not device evidence and does not claim a decoded bitmap or scene activation.
