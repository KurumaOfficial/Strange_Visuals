# Third-party assets

## Caramel Frappuccino

- Creator: wasabi
- Source: https://blockbenchworkshop.com/model/wasabi/caramel-frappuccino
- Original format: Blockbench `.bbmodel`
- License: CC0 1.0 Universal (Public Domain)
- Changes: converted to the project's Bedrock geometry wrapper; embedded textures were packed into one atlas.

## MoreCosmetics legacy catalog

- Source: user-provided `Cosmetics-Fabric-1.21.4.jar` and its official model catalog.
- Permission: copied from the user's own legacy project with explicit authorization from the owner.
- Changes: excluded Halo, Cow Horns, Cowboy Hat, Hard-Hat, and the complete Wings category; converted the remaining model payloads to LinkenVisuals cosmetic resources.

## User-provided Blockbench cosmetics

- Source: `breda-m1935pg.bbmodel`, `kintsugi.bbmodel`, and `shrek-minecraft-model.bbmodel`, supplied by the repository owner.
- Permission: included at the owner's explicit request.
- Changes: converted embedded textures into atlases; Breda is attached to the right arm, while Kintsugi and Shrek are selectable companion models.


## Rudy character

- "chicken gun real rudy model" by [amogusstrikesback2](https://sketchfab.com/amogusstrikesback2).
- Source: https://sketchfab.com/3d-models/chicken-gun-real-rudy-model-5204609e47ee4c168911a6e311b3d1ec
- License: [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
- Imported from the user-supplied GLB. Changes: duplicate body removed, scene transforms baked,
  normalized to 1.8 blocks, split into rigid animated parts, hand/cosmetic anchors adapted.
- Reproduce with `python tools/import_rudy.py path/to/chicken_gun_real_rudy_model.glb` (numpy required).
- Asset files: `assets/linkenvisuals/characters/rudy.mesh`, `rudy_0.png`, `rudy_1.png`, `rudy.json`.
