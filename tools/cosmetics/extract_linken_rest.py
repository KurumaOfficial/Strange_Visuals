"""Adds the four Bedrock models the second reference's catalog had been left without (ADR-0423, ADR-0424).

ADR-0224 took 21 of the snapshot's 25 models and left out a halo, horns and two wings. The owner
has since decided that every cosmetic of every reference goes into the one shared menu, so the four
are added here by the same rules as there: geometry as it is (identifier renamed), the texture
byte for byte, the anchor lifts folded into the offset (0.5 on the head). The two wings carry
animation files (idle and moving), which are written beside the geometry as for the first set.
The names of the items are ours and live in the lang files.

    python3 -I tools/cosmetics/extract_linken_rest.py <references dir> <repository dir>

Run it again after the table below changes; it replaces its own entries and leaves the rest.
"""

import json
import os
import shutil
import sys

SOURCE = "_linken_ref/linkenvisuals-2.0/src/main/resources/assets/linkenvisuals"
MODELS = "modules/features-visuals/src/main/resources/assets/kuruma/models/cosmetics"
TEXTURES = "modules/features-visuals/src/main/resources/assets/kuruma/textures/cosmetics/models"
ATTACH = {"head": ("head", 0.5), "body": ("body", 0.0)}

# source file -> (our id, slot, Russian name, English name)
TABLE = [
    ("hat_halo", "hat_halo_white", "hat", "Нимб белый", "White Halo"),
    ("hat_horns", "hat_cow_horns", "hat", "Бычьи рога", "Cow Horns"),
    ("wings_angel", "wings_mecha", "wings", "Механические крылья", "Mechanical Wings"),
    ("wings_demon", "wings_dragon_spiked", "wings", "Шипастые драконьи крылья", "Spiked Dragon Wings"),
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
    for source_id, ident, slot, ru_name, en_name in TABLE:
        with open(os.path.join(refs, SOURCE, "cosmetics/models", source_id + ".json"), encoding="utf-8") as src:
            source = json.load(src)
        geometry = source["geometry"]
        geometry["minecraft:geometry"][0]["description"]["identifier"] = "geometry." + ident
        dump(os.path.join(models, ident + ".geo.json"), geometry)
        shutil.copyfile(os.path.join(refs, SOURCE, "textures/cosmetics/models", source_id + ".png"),
                        os.path.join(textures, ident + ".png"))
        animation = source.get("animation") or {}
        animated = bool(animation.get("animations"))
        if animated:
            dump(os.path.join(models, ident + ".animation.json"),
                 {"format_version": animation.get("format_version", "1.8.0"), "animations": animation["animations"]})
        attach, lift_y = ATTACH[source["anchor"]]
        catalog.append({
            "id": ident,
            "slot": slot,
            "attach": attach,
            "offset": [number(source["x"]), number(source["y"] + lift_y), number(source["z"])],
            "rotation": [number(source["pitch"]), number(source["yaw"]), number(source["roll"])],
            "scale": number(source["scale"]),
            "animated": animated,
        })
        ru["cosmetics.model." + ident] = ru_name
        en["cosmetics.model." + ident] = en_name
    dump(os.path.join(models, "catalog.json"), {"models": catalog})
    print(json.dumps({"ru_ru": ru, "en_us": en}, ensure_ascii=False, indent=2))


if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    main(sys.argv[1], sys.argv[2])
