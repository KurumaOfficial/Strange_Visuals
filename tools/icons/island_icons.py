#!/usr/bin/env python3
"""Draws the dynamic island's two connection icons from style 5's icon font (ADR-0186).

Style 5 shows the connection right of its island with two glyphs of its multi-channel distance
field font `iconsnew`: "O" (a signal: a dot and two arcs) while the latency is good, "I" (an
aeroplane) otherwise. They are taken as pictures, as the owner allows for the references' assets
(Docs/THIRD_PARTY_NOTICES.md). Each glyph is resolved from the atlas at 128 pixels over the plane
box from -0.08 to 1.08 of its em: the median of the three channels is the signed distance, its
range in output pixels is the atlas range scaled by the output size, white with that coverage.

    python3 tools/icons/island_icons.py REFERENCES_DIR OUT_DIR
"""
import json
import sys
from pathlib import Path

from PIL import Image

SIZE = 128
LOW, HIGH = -0.08, 1.08
GLYPHS = {"connected": "O", "offline": "I"}
FONT = "_linken_ref/linkenvisuals-2.0/src/main/resources/assets/linkenvisuals/fonts/iconsnew"


def sample(pixels, width, height, x, y):
    """Bilinear sample of the atlas at pixel centres, edges clamped."""
    x -= 0.5
    y -= 0.5
    x0 = max(0, min(width - 1, int(x // 1)))
    y0 = max(0, min(height - 1, int(y // 1)))
    x1 = min(width - 1, x0 + 1)
    y1 = min(height - 1, y0 + 1)
    fx = min(1.0, max(0.0, x - x0))
    fy = min(1.0, max(0.0, y - y0))
    out = []
    for c in range(3):
        top = pixels[x0, y0][c] * (1 - fx) + pixels[x1, y0][c] * fx
        bottom = pixels[x0, y1][c] * (1 - fx) + pixels[x1, y1][c] * fx
        out.append((top * (1 - fy) + bottom * fy) / 255.0)
    return out


def draw(atlas, meta, glyph):
    info = meta["atlas"]
    em = info["size"]
    distance_range = info["distanceRange"]
    height = info["height"]
    entry = next(g for g in meta["glyphs"] if g["unicode"] == ord(glyph))
    plane = entry["planeBounds"]
    bounds = entry["atlasBounds"]
    pixels = atlas.load()
    out = Image.new("RGBA", (SIZE, SIZE), (255, 255, 255, 0))
    px_range = distance_range * SIZE / ((HIGH - LOW) * em)
    for oy in range(SIZE):
        for ox in range(SIZE):
            u = LOW + (ox + 0.5) / SIZE * (HIGH - LOW)
            v = HIGH - (oy + 0.5) / SIZE * (HIGH - LOW)
            if not (plane["left"] <= u <= plane["right"] and plane["bottom"] <= v <= plane["top"]):
                continue
            ax = bounds["left"] + (u - plane["left"]) / (plane["right"] - plane["left"]) * (bounds["right"] - bounds["left"])
            ay = bounds["bottom"] + (v - plane["bottom"]) / (plane["top"] - plane["bottom"]) * (bounds["top"] - bounds["bottom"])
            r, g, b = sample(pixels, atlas.width, atlas.height, ax, height - ay)
            median = max(min(r, g), min(max(r, g), b))
            alpha = min(1.0, max(0.0, (median - 0.5) * px_range + 0.5))
            out.putpixel((ox, oy), (255, 255, 255, round(alpha * 255)))
    return out


def main():
    refs, target = Path(sys.argv[1]), Path(sys.argv[2])
    meta = json.loads((refs / (FONT + ".json")).read_text(encoding="utf-8"))
    atlas = Image.open(refs / (FONT + ".png")).convert("RGB")
    target.mkdir(parents=True, exist_ok=True)
    for name, glyph in GLYPHS.items():
        draw(atlas, meta, glyph).save(target / (name + ".png"), optimize=True)


if __name__ == "__main__":
    main()
