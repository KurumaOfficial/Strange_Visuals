# Bundled font sources

`inter.otf` and `inter_bold.otf` are Inter by Rasmus Andersson, licensed under the SIL Open Font
License 1.1. Source: https://rsms.me/inter/

These OTF files are generator inputs only; the runtime ships the pre-baked PNG + JSON atlases under
`modules/render/src/main/resources/assets/kuruma/fonts`.

## Regenerating atlases

`FontAtlasGenerator` mirrors Soup's `GlyphMap`: fractional metrics are disabled, each glyph occupies
its `ceil(getStringBounds)` cell, the baseline is the cell top plus the font ascent, and the cell
width is the advance. Run from the repository root:

```text
java tools/FontAtlasGenerator.java tools/fonts modules/render/src/main/resources/assets/kuruma/fonts 8 10 11 12 13 14 15 16 18 20 24
```

`FontMetricsTest` pins the resulting cell, advance, height and offset contract. Update that test and
the goldens only as part of a deliberate metric change.
