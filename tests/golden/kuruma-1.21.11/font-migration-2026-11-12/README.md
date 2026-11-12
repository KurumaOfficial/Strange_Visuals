# Soup font-metric migration captures (2026-11-12)

These are runtime evidence captures for the Soup font-metric migration, not formal same-scene parity
goldens. They were taken on the secondary monitor at GUI scale 2 with sound off against the local
1.21.11 dedicated server.

| File | Scene |
|---|---|
| `hud-all-features.png` | all 49 features enabled, target + six end crystals, all-features HUD |
| `watermark.png` | only Watermark, ModulesList, HotBar and CrossHair; flat world, fixed time |
| `gui-theme1.png` | Theme1Screen opened in the same session |

The atlases now use Soup's integer string-bounds cells, nearest glyph sampling and cell-width
advances. `88 FPS` measures `25.5` GUI px, so the two-digit Watermark panel is `89×32` physical,
matching the Soup 1.21.4 reference. Steady-state all-features after warm-up measured
`1.8139 ms` / `551 FPS`; the first post-start window still contained warm-up, so no frame-time gain
is claimed.

The PNGs elsewhere under `tests/golden/kuruma-1.21.11` predate this migration and must be re-captured
before they are used for a formal diff.
