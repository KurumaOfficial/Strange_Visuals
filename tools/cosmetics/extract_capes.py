"""Extracts the reference's picture capes into Kuruma's assets (ADR-0236).

Reads the cosmetic bundle of the reference snapshot and writes, for each of its capes except the three with the source's emblem, the picture
(the PNG from the bundle, byte for byte) and one catalog with the picture's size and, for the three
animated capes, how its frames are laid out. The names of the capes are ours and live in the lang
files; the script prints them as JSON.

    python3 -I tools/cosmetics/extract_capes.py <references dir> <repository dir>

Run it again after the table below changes; the output is deterministic.
"""

import base64
import json
import os
import struct
import sys

BUNDLE = "_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/cache/bundle.json"
CAPES = "modules/features-visuals/src/main/resources/assets/kuruma/textures/cosmetics/capes"

# Capes of the bundle that are not taken: pictures with the source's emblem (owner's decision 2026-12-04,
# ADR-0444). 122 is the pixel cardiogram, 23 and 18 are the two emblem pictures with the source's name and a QR code.
SKIPPED = {122, 23, 18}

# bundle id -> (our id, Russian name, English name). Order is the order in the cosmetics panel.
TABLE = [
    (131, "cape_jaguar", "Ягуар", "Jaguar"),
    (130, "cape_stone_beast", "Каменный зверь", "Stone Beast"),
    (87, "cape_potion", "Зелье", "Potion"),
    (72, "cape_easter_egg", "Пасхальное яйцо", "Easter Egg"),
    (58, "cape_sword", "Меч", "Sword"),
    (59, "cape_glyphs", "Иероглифы", "Glyphs"),
    (60, "cape_crosses", "Кресты", "Crosses"),
    (101, "cape_photo_1", "Фото 1", "Photo 1"),
    (102, "cape_photo_2", "Фото 2", "Photo 2"),
    (100, "cape_photo_3", "Фото 3", "Photo 3"),
    (83, "cape_photo_4", "Фото 4", "Photo 4"),
    (75, "cape_photo_5", "Фото 5", "Photo 5"),
    (76, "cape_photo_6", "Фото 6", "Photo 6"),
    (77, "cape_photo_7", "Фото 7", "Photo 7"),
    (78, "cape_photo_8", "Фото 8", "Photo 8"),
    (79, "cape_photo_9", "Фото 9", "Photo 9"),
]


def png_size(data):
    if data[:8] != b"\x89PNG\r\n\x1a\n":
        sys.exit("not a PNG")
    return struct.unpack(">II", data[16:24])


def dump(path, data):
    with open(path, "w", encoding="utf-8", newline="\n") as out:
        json.dump(data, out, ensure_ascii=False, separators=(",", ":"))
        out.write("\n")


def main(refs, repo):
    with open(os.path.join(refs, BUNDLE), encoding="utf-8") as src:
        bundle = {item["id"]: item for item in json.load(src)["data"] if item["type"] == "cape"}
    listed = {row[0] for row in TABLE}
    if listed | SKIPPED != set(bundle) or listed & SKIPPED:
        sys.exit("table and bundle differ: %s" % sorted(listed ^ set(bundle)))
    out_dir = os.path.join(repo, CAPES)
    os.makedirs(out_dir, exist_ok=True)
    catalog, ru, en = [], {}, {}
    for bundle_id, ident, ru_name, en_name in TABLE:
        item = bundle[bundle_id]
        data = base64.b64decode(item["image_base64"])
        width, height = png_size(data)
        with open(os.path.join(out_dir, ident + ".png"), "wb") as out:
            out.write(data)
        entry = {"id": ident, "width": width, "height": height}
        animation = item.get("cape_animation")
        if animation:
            frame_height = animation["frameHeight"]
            entry["frames"] = {"width": animation["frameWidth"], "height": frame_height,
                               "count": height // frame_height, "ticks": animation.get("frameTime", 4)}
        catalog.append(entry)
        ru["cosmetics.cape." + ident] = ru_name
        en["cosmetics.cape." + ident] = en_name
    dump(os.path.join(out_dir, "catalog.json"), {"capes": catalog})
    print(json.dumps({"ru_ru": ru, "en_us": en}, ensure_ascii=False, indent=2))


if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    main(sys.argv[1], sys.argv[2])
