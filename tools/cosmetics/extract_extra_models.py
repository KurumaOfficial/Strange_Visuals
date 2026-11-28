"""Adds the second reference's Bedrock cosmetic models to Kuruma's catalog (ADR-0224).

Reads the models of the reference snapshot (geometry, texture, placement) and appends them to the
catalog of ADR-0174: a model's placement is stored there as the shared engine takes it, so the
anchor lifts the reference adds (0.5 on the head, 0.1 more on the arm) are folded into the offset.
Four models of the snapshot are left out (a halo, horns and two wings): Kuruma already has halos,
horns-like hats and twenty wings, and the snapshot's own notes put them outside what was authorised.
The names of the items are ours and live in the lang files.

    python3 -I tools/cosmetics/extract_extra_models.py <references dir> <repository dir>

Run it again after the table below changes; it replaces its own entries and leaves the rest.
"""

import json
import os
import shutil
import sys

SOURCE = "_linken_ref/linkenvisuals-2.0/src/main/resources/assets/linkenvisuals"
MODELS = "modules/features-visuals/src/main/resources/assets/kuruma/models/cosmetics"
TEXTURES = "modules/features-visuals/src/main/resources/assets/kuruma/textures/cosmetics/models"
SLOT_OF_PREFIX = {"hat": "hat", "back": "back", "shield": "shield"}
ATTACH = {"head": ("head", 0.5, 0.0), "body": ("body", 0.0, 0.0), "left_arm": ("left_arm", 0.0, -0.10)}

# source file -> (our id, Russian name, English name). Order is the order in the cosmetics panel.
TABLE = [
    ("hat_crown", "hat_crown", "Корона", "Crown"),
    ("hat_cap", "hat_cap", "Кепка", "Cap"),
    ("hat_caramel_frappuccino", "hat_caramel_drink", "Карамельный напиток", "Caramel Drink"),
    ("hat_straw_hat", "hat_straw", "Соломенная шляпа", "Straw Hat"),
    ("hat_top_hat", "hat_top_hat", "Цилиндр", "Top Hat"),
    ("head_bunny_ears", "hat_bunny_ears", "Заячьи уши", "Bunny Ears"),
    ("head_gas_mask", "hat_gas_mask", "Противогаз", "Gas Mask"),
    ("head_headlamp", "hat_headlamp", "Налобный фонарь", "Headlamp"),
    ("head_headphones", "hat_headphones", "Наушники", "Headphones"),
    ("head_satellite_dish", "hat_satellite_dish", "Спутниковая тарелка", "Satellite Dish"),
    ("head_ski_goggles", "hat_ski_goggles", "Лыжные очки", "Ski Goggles"),
    ("body_backpack", "back_backpack", "Рюкзак", "Backpack"),
    ("body_kevler_vest", "back_armored_vest", "Бронежилет", "Armoured Vest"),
    ("body_quiver", "back_quiver", "Колчан", "Quiver"),
    ("body_safety_vest", "back_safety_vest", "Сигнальный жилет", "Safety Vest"),
    ("body_shark_fin", "back_shark_fin", "Акулий плавник", "Shark Fin"),
    ("body_tactical_belt", "back_tactical_belt", "Тактический ремень", "Tactical Belt"),
    ("shield_edgy_shield", "shield_edgy", "Угловатый щит", "Edgy Shield"),
    ("shield_knight_shield", "shield_knight", "Рыцарский щит", "Knight Shield"),
    ("shield_rounded_shield", "shield_round", "Круглый щит", "Round Shield"),
    ("shield_tactical_shield", "shield_tactical", "Тактический щит", "Tactical Shield"),
]


def dump(path, data):
    with open(path, "w", encoding="utf-8", newline="\n") as out:
        json.dump(data, out, ensure_ascii=False, separators=(",", ":"))
        out.write("\n")


def number(value):
    value = round(value, 4)
    return int(value) if value == int(value) else value


def main(refs, repo):
    models = os.path.join(repo, MODELS)
    textures = os.path.join(repo, TEXTURES)
    with open(os.path.join(models, "catalog.json"), encoding="utf-8") as src:
        catalog = json.load(src)["models"]
    ours = {row[1] for row in TABLE}
    catalog = [entry for entry in catalog if entry["id"] not in ours]
    ru, en = {}, {}
    for source_id, ident, ru_name, en_name in TABLE:
        with open(os.path.join(refs, SOURCE, "cosmetics/models", source_id + ".json"), encoding="utf-8") as src:
            source = json.load(src)
        if "animation" in source:
            sys.exit(source_id + " has animations; this script does not carry them")
        geometry = source["geometry"]
        geometry["minecraft:geometry"][0]["description"]["identifier"] = "geometry." + ident
        dump(os.path.join(models, ident + ".geo.json"), geometry)
        shutil.copyfile(os.path.join(refs, SOURCE, "textures/cosmetics/models", source_id + ".png"),
                        os.path.join(textures, ident + ".png"))
        attach, lift_y, shift_x = ATTACH[source["anchor"]]
        catalog.append({
            "id": ident,
            "slot": SLOT_OF_PREFIX[ident.split("_")[0]],
            "attach": attach,
            "offset": [number(source["x"] + shift_x), number(source["y"] + lift_y), number(source["z"])],
            "rotation": [number(source["pitch"]), number(source["yaw"]), number(source["roll"])],
            "scale": number(source["scale"]),
            "animated": False,
        })
        ru["cosmetics.model." + ident] = ru_name
        en["cosmetics.model." + ident] = en_name
    dump(os.path.join(models, "catalog.json"), {"models": catalog})
    print(json.dumps({"ru_ru": ru, "en_us": en}, ensure_ascii=False, indent=2))


if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    main(sys.argv[1], sys.argv[2])
