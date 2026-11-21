#!/usr/bin/env python3
"""Draws the System GUI style's icons from Lucide (ISC licence, see Docs/THIRD_PARTY_NOTICES.md).

System's own icons are an atlas of outline glyphs (a person, a gear, a crown, a wand...) with a few
filled ones (its logo sparkle, the favourite star, the slider's triangles). Its atlas is not ours to
ship and it lacks icons for our categories, so the whole set is taken from Lucide, whose 24-unit,
2-unit-stroke outline icons are of the same kind; the icons System fills are filled here too. Each
is drawn white at 128 pixels on a clear background; the style mipmaps them.

The slider's two triangles are System's own shape rather than an icon: narrow solid triangles, as
tall as 0.833 and as wide as 0.375 of their em, with rounded corners. They are drawn here at that
aspect (72 by 160 pixels, the ink filling the picture), sixteen times larger and scaled down.

    python3 tools/icons/system_icons.py LUCIDE_ICONS_DIR OUT_DIR [gui|hud]

The menu (gui-system, "gui", the default) and the HUD (hud-system, "hud") each keep their own
set: a style does not use another style's assets. The HUD's set is the category and watermark
glyphs it shows, the icons of its own elements, and the GPS arrow (filled and outline) and pin.
"""
import re
import subprocess
import sys
from pathlib import Path

SIZE = 128

# our name: (lucide name, filled, rotation in degrees)
ICONS = {
    "logo": ("sparkle", True, 0),
    "all": ("layout-grid", False, 0),
    "friends": ("users", False, 0),
    "visuals": ("wand-sparkles", False, 0),
    "world": ("earth", False, 0),
    "particles": ("sparkles", False, 0),
    "client": ("vector-square", False, 0),
    "hud": ("layout-dashboard", False, 0),
    "other": ("shapes", False, 0),
    "mctiers": ("crown", False, 0),
    "configs": ("settings", False, 0),
    "favourite": ("star", False, 0),
    "favourite_on": ("star", True, 0),
    "power": ("power", False, 0),
    "keyboard": ("keyboard", False, 0),
    "search": ("search", False, 0),
    "add": ("plus", False, 0),
    "add_friend": ("user-plus", False, 0),
    "remove": ("x", False, 0),
    "delete": ("trash-2", False, 0),
    "save": ("save", False, 0),
    "load": ("download", False, 0),
    "check": ("check", False, 0),
    "dropdown": ("chevron-down", False, 0),
    "items": ("palette", False, 0),
    "user": ("user", False, 0),
}

HUD_ICONS = {
    "logo": ("sparkle", True, 0),
    "visuals": ("wand-sparkles", False, 0),
    "world": ("earth", False, 0),
    "particles": ("sparkles", False, 0),
    "client": ("vector-square", False, 0),
    "hud": ("layout-dashboard", False, 0),
    "other": ("shapes", False, 0),
    "mctiers": ("crown", False, 0),
    "user": ("user", False, 0),
    "potion": ("flask-conical", False, 0),
    "armor": ("shield", False, 0),
    "clock": ("clock", False, 0),
    "fps": ("activity", False, 0),
    "server": ("server", False, 0),
    "ping": ("wifi", False, 0),
    "memory": ("memory-stick", False, 0),
    "cpu": ("cpu", False, 0),
    "role": ("crown", False, 0),
    "bell": ("bell", False, 0),
    "inventory": ("backpack", False, 0),
    "cooldown": ("hourglass", False, 0),
    "scoreboard": ("list-ordered", False, 0),
    "boss": ("skull", False, 0),
    "speed": ("gauge", False, 0),
    "position": ("locate", False, 0),
    "arrow": ("navigation-2", True, 0),
    "arrow_outline": ("navigation-2", False, 0),
    "pin": ("map-pin", False, 0),
}


def triangle(path, pointing_left):
    from PIL import Image, ImageDraw
    ss = 16
    w, h = 72 * ss, 160 * ss
    r = 6 * ss  # corner rounding
    mask = Image.new("L", (w, h), 0)
    draw = ImageDraw.Draw(mask)
    tip = (r, h / 2) if pointing_left else (w - r, h / 2)
    back = w - r if pointing_left else r
    points = [tip, (back, r), (back, h - r)]
    draw.polygon(points, fill=255)
    draw.line(points + [points[0]], fill=255, width=2 * r, joint="curve")
    for px, py in points:
        draw.ellipse((px - r, py - r, px + r, py + r), fill=255)
    small = mask.resize((72, 160), Image.LANCZOS)
    out = Image.new("RGBA", (72, 160), (255, 255, 255, 0))
    out.putalpha(small)
    out.save(path)


def main(source, out, which):
    out.mkdir(parents=True, exist_ok=True)
    for name, (lucide, filled, rotation) in (HUD_ICONS if which == "hud" else ICONS).items():
        svg = (source / f"{lucide}.svg").read_text()
        svg = re.sub(r"<!--.*?-->", "", svg, flags=re.S)
        svg = svg.replace('stroke="currentColor"', 'stroke="#ffffff"')
        if filled:
            svg = svg.replace('fill="none"', 'fill="#ffffff"')
        if rotation:
            svg = re.sub(r"(<svg[^>]*>)", r'\1<g transform="rotate(%d 12 12)">' % rotation, svg, count=1, flags=re.S)
            svg = svg.replace("</svg>", "</g></svg>")
        target = out / f"{name}.png"
        subprocess.run(["rsvg-convert", "-w", str(SIZE), "-h", str(SIZE), "-o", str(target)],
                       input=svg.encode(), check=True)
    if which != "hud":
        triangle(out / "left.png", True)
        triangle(out / "right.png", False)


if __name__ == "__main__":
    main(Path(sys.argv[1]), Path(sys.argv[2]), sys.argv[3] if len(sys.argv) > 3 else "gui")
