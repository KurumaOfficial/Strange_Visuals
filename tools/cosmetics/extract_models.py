"""Extracts the reference's Bedrock cosmetic models into Kuruma's assets (ADR-0174).

Reads the cosmetic bundle of the reference snapshot (the Halloween set is a part of it, see
ADR-0174) and writes, for every model, its geometry, its animations and its texture, plus one
catalog of placements. The names of the items are ours and live in the lang files.

    python3 -I tools/cosmetics/extract_models.py <references dir> <repository dir>

Run it again after the table below changes; the output is deterministic.
"""

import base64
import json
import os
import struct
import sys

BUNDLE = "_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse/cache/bundle.json"
HALLOWEEN = "_pulse_ref/PulseVisuals_Halloween"
MODELS = "modules/features-visuals/src/main/resources/assets/kuruma/models/cosmetics"
TEXTURES = "modules/features-visuals/src/main/resources/assets/kuruma/textures/cosmetics/models"
SLOTS = {"hat": "hat", "wings": "wings", "pet": "pet", "bodywear": "back"}
ATTACH = {1: "body", 2: "head"}

# bundle id -> (our id, Russian name, English name). Order is the order in the cosmetics panel.
TABLE = [
    (175, "hat_pumpkin_warlock", "Тыквенный колдун", "Pumpkin Warlock"),
    (176, "hat_spider", "Паук", "Spider"),
    (177, "hat_undertaker", "Гробовщик", "Undertaker"),
    (125, "hat_dark", "Тёмная", "Dark"),
    (96, "hat_froggy", "Лягушонок", "Froggy"),
    (97, "hat_clover", "Четырёхлистник", "Lucky Clover"),
    (98, "hat_halo_model", "Нимб (модель)", "Halo (model)"),
    (80, "hat_vane", "Флюгер", "Weather Vane"),
    (85, "hat_mask", "Маска", "Mask"),
    (88, "hat_penguin", "Пингвин", "Penguin"),
    (92, "hat_bear", "Мишка", "Bear"),
    (68, "hat_bunny", "Зайка", "Bunny"),
    (69, "hat_chick", "Цыплёнок", "Chick"),
    (67, "hat_wreath", "Венок", "Wreath"),
    (48, "hat_armadillo", "Броненосец", "Armadillo"),
    (49, "hat_capybara", "Капибара", "Capybara"),
    (50, "hat_chicken", "Курица", "Chicken"),
    (51, "hat_cow", "Корова", "Cow"),
    (52, "hat_fox", "Лиса", "Fox"),
    (53, "hat_frog", "Лягушка", "Frog"),
    (54, "hat_goat", "Козёл", "Goat"),
    (55, "hat_panda", "Панда", "Panda"),
    (56, "hat_pig", "Свинка", "Pig"),
    (57, "hat_sheep", "Овечка", "Sheep"),
    (19, "hat_new_year", "Новогодняя шапка", "New Year Hat"),
    (184, "wings_mouth", "Пасть", "Mouth"),
    (185, "wings_pink_nightmare", "Розовый кошмар", "Pink Nightmare"),
    (181, "wings_bat", "Летучая мышь", "Bat"),
    (182, "wings_spider_eggs", "Паучья икра", "Spider Eggs"),
    (183, "wings_eye", "Глаз", "Eye"),
    (136, "wings_jaguar", "Ягуар", "Jaguar"),
    (123, "wings_dark", "Тёмные", "Dark"),
    (124, "wings_ghoul", "Гуль", "Ghoul"),
    (94, "wings_guard", "Страж", "Guard"),
    (99, "wings_rocker", "Рокер", "Rocker"),
    (82, "wings_vane", "Флюгер", "Weather Vane"),
    (86, "wings_trident", "Трезубец", "Trident"),
    (91, "wings_aqua", "Аква", "Aqua"),
    (73, "wings_radiant", "Сияние", "Radiant"),
    (65, "wings_easter", "Пасхальные", "Easter"),
    (61, "wings_angel", "Ангел", "Angel"),
    (62, "wings_baby_dragon", "Дракончик", "Baby Dragon"),
    (63, "wings_diamond_dragon", "Алмазный дракон", "Diamond Dragon"),
    (64, "wings_spider", "Паук", "Spider"),
    (25, "wings_aurum", "Аурум", "Aurum"),
    (192, "pet_death", "Смерть", "Death"),
    (193, "pet_scarecrow", "Пугало", "Scarecrow"),
    (194, "pet_spider_balloon", "Паучок", "Spider Balloon"),
    (195, "pet_undertaker_ghost", "Призрак гробовщика", "Undertaker Ghost"),
    (186, "pet_crow", "Ворон", "Crow"),
    (187, "pet_reaper", "Жнец", "Reaper"),
    (188, "pet_frankenstein", "Франкенштейн", "Frankenstein"),
    (189, "pet_ghost", "Привидение", "Ghost"),
    (190, "pet_witch", "Ведьма", "Witch"),
    (191, "pet_clown", "Клоун", "Clown"),
    (132, "pet_jaguar", "Ягуар", "Jaguar"),
    (133, "pet_buddy", "Дружок", "Buddy"),
    (134, "pet_sidekick", "Напарник", "Sidekick"),
    (135, "pet_creeper", "Крипер", "Creeper"),
    (126, "pet_cake", "Тортик", "Cake"),
    (93, "pet_bee", "Пчёлка", "Bee"),
    (81, "pet_door", "Дверь", "Door"),
    (84, "pet_diamond", "Алмаз", "Diamond"),
    (89, "pet_aqua", "Аква", "Aqua"),
    (90, "pet_aqua_two", "Аква 2", "Aqua 2"),
    (66, "pet_easter_egg", "Пасхальное яйцо", "Easter Egg"),
    (45, "pet_angel", "Ангел", "Angel"),
    (46, "pet_demon", "Демон", "Demon"),
    (47, "pet_radish", "Редиска", "Radish"),
    (179, "back_spider_legs", "Паучьи лапы", "Spider Legs"),
    (180, "back_coffin", "Гроб", "Coffin"),
    (178, "back_candy_pumpkin", "Тыква с конфетами", "Candy Pumpkin"),
    (137, "back_katana", "Катана", "Katana"),
    (95, "back_froggy", "Лягушонок", "Froggy"),
    (70, "back_bunny", "Зайка", "Bunny"),
    (36, "back_bag_1", "Рюкзак 1", "Backpack 1"),
    (37, "back_bag_2", "Рюкзак 2", "Backpack 2"),
    (38, "back_bag_3", "Рюкзак 3", "Backpack 3"),
    (39, "back_bag_4", "Рюкзак 4", "Backpack 4"),
    (40, "back_bag_5", "Рюкзак 5", "Backpack 5"),
    (41, "back_bag_6", "Рюкзак 6", "Backpack 6"),
    (42, "back_bag_7", "Рюкзак 7", "Backpack 7"),
    (43, "back_bag_8", "Рюкзак 8", "Backpack 8"),
    (44, "back_bag_9", "Рюкзак 9", "Backpack 9"),
]


def f32(value):
    return struct.unpack("<f", struct.pack("<f", value))[0]


def dump(path, data):
    with open(path, "w", encoding="utf-8", newline="\n") as out:
        json.dump(data, out, ensure_ascii=False, separators=(",", ":"))
        out.write("\n")


def halloween_ids(refs):
    """Model ids of the Halloween snapshot, to check they are all in the bundle."""
    ids = set()
    root = os.path.join(refs, HALLOWEEN)
    for kind in sorted(os.listdir(root)):
        for name in sorted(os.listdir(os.path.join(root, kind))):
            model = os.path.join(root, kind, name, "model.json")
            if os.path.isfile(model):
                with open(model, encoding="utf-8") as src:
                    ids.add(json.load(src)["id"])
    return ids


def main(refs, repo):
    with open(os.path.join(refs, BUNDLE), encoding="utf-8") as src:
        bundle = {item["id"]: item for item in json.load(src)["data"] if item.get("model_json")}
    listed = {row[0] for row in TABLE}
    if listed != set(bundle):
        sys.exit("table and bundle differ: %s" % sorted(listed ^ set(bundle)))
    missing = halloween_ids(refs) - {item["model_json"]["id"] for item in bundle.values()}
    if missing:
        sys.exit("Halloween models missing from the bundle: %s" % sorted(missing))
    models = os.path.join(repo, MODELS)
    textures = os.path.join(repo, TEXTURES)
    os.makedirs(models, exist_ok=True)
    os.makedirs(textures, exist_ok=True)
    catalog, ru, en = [], {}, {}
    for bundle_id, ident, ru_name, en_name in TABLE:
        item = bundle[bundle_id]
        source = item["model_json"]
        geometry = source["model"]
        geometry["minecraft:geometry"][0]["description"]["identifier"] = "geometry." + ident
        dump(os.path.join(models, ident + ".geo.json"), geometry)
        animation = source.get("animation") or {}
        if animation.get("animations"):
            dump(os.path.join(models, ident + ".animation.json"),
                 {"format_version": animation.get("format_version", "1.8.0"), "animations": animation["animations"]})
        with open(os.path.join(textures, ident + ".png"), "wb") as out:
            out.write(base64.b64decode(source["texture"]))
        attach = ATTACH[source["pos"]]
        y = source.get("y", 0.0)
        if source.get("category") == 3 and attach == "head":
            y = f32(f32(y) + f32(0.5))
        entry = {
            "id": ident,
            "slot": SLOTS[item["type"]],
            "attach": attach,
            "offset": [source.get("x", 0), y, source.get("z", 0)],
            "rotation": [source.get("pitch", 0), source.get("yaw", 0), source.get("roll", 0)],
            "scale": source.get("scale", 1),
            "animated": bool(animation.get("animations")),
        }
        frames = source.get("textureAnimation")
        if frames and frames.get("frameCount", 0) > 1:
            entry["frames"] = {"count": frames["frameCount"], "height": frames["frameHeight"],
                               "total": frames["totalHeight"], "ticks": frames.get("frameTime", 3)}
        catalog.append(entry)
        ru["cosmetics.model." + ident] = ru_name
        en["cosmetics.model." + ident] = en_name
    dump(os.path.join(models, "catalog.json"), {"models": catalog})
    print(json.dumps({"ru_ru": ru, "en_us": en}, ensure_ascii=False, indent=2))


if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    main(sys.argv[1], sys.argv[2])
