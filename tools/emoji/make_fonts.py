#!/usr/bin/env python3
"""Writes the three emoji font definitions (one per picture size) from the emoji catalogue.

Usage: python3 tools/emoji/make_fonts.py  (from the repository root)

Reads  modules/features-client/src/main/resources/assets/kuruma/emoji/catalog.txt
Writes modules/features-client/src/main/resources/assets/kuruma/font/emoji_<size>.json

Entry i of the catalogue (counting from 0, comments and blank lines skipped) is the private-use
character U+E000 + i in every font; the picture is textures/emoji/<size>/<code>.png, drawn 9 high with
its top 8 above the baseline, which is what vanilla text of the chat line is. EmojiCatalogTest
checks the committed files against this rule.
"""
import json
import os

ROOT = "modules/features-client/src/main/resources/assets/kuruma"
SIZES = (12, 14, 19)
FIRST = 0xE000


def catalogue():
    codes = []
    with open(os.path.join(ROOT, "emoji", "catalog.txt"), encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if line and not line.startswith("#"):
                codes.append(line.split()[0])
    return codes


def main():
    codes = catalogue()
    os.makedirs(os.path.join(ROOT, "font"), exist_ok=True)
    for size in SIZES:
        providers = [
            {"type": "bitmap", "file": "kuruma:emoji/%d/%s.png" % (size, code), "ascent": 8, "height": 9,
             "chars": [chr(FIRST + i)]}
            for i, code in enumerate(codes)
        ]
        path = os.path.join(ROOT, "font", "emoji_%d.json" % size)
        with open(path, "w", encoding="utf-8", newline="\n") as out:
            json.dump({"providers": providers}, out, indent=1, ensure_ascii=True)
            out.write("\n")


if __name__ == "__main__":
    main()
