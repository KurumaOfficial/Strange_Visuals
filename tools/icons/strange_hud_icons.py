#!/usr/bin/env python3
"""Draws the Strange Legacy HUD icons that Strange Visuals did not ship (ADR-0026), and its globe.

The reference's own HUD icons are solid white glyphs with rounded corners (its person, eye,
category and arrow icons). These are drawn the same way - filled shapes, details cut out as
transparent holes - so every icon of the style reads as one set. The reference's own globe was a faded 16-pixel
picture unlike the rest of its set; it is redrawn here as a solid glyph too. Each is drawn 16 times larger
and scaled down, so its edges are smooth.

    python3 tools/icons/strange_hud_icons.py OUT_DIR
"""
import math
import sys
from pathlib import Path

from PIL import Image, ImageDraw

SS = 16  # supersampling


def canvas(size):
    s = size * SS
    mask = Image.new("L", (s, s), 0)
    return mask, ImageDraw.Draw(mask), s / 32.0  # shapes are laid out on a 32-unit grid


def save(mask, size, path):
    small = mask.resize((size, size), Image.LANCZOS)
    out = Image.new("RGBA", (size, size), (255, 255, 255, 0))
    out.putalpha(small)
    out.save(path)


def rrect(d, u, box, r, fill):
    x0, y0, x1, y1 = box
    d.rounded_rectangle((x0 * u, y0 * u, x1 * u, y1 * u), radius=r * u, fill=fill)


def ellipse(d, u, box, fill):
    x0, y0, x1, y1 = box
    d.ellipse((x0 * u, y0 * u, x1 * u, y1 * u), fill=fill)


def poly(d, u, points, fill):
    d.polygon([(x * u, y * u) for x, y in points], fill=fill)


def line(d, u, points, width, fill):
    d.line([(x * u, y * u) for x, y in points], width=int(width * u), fill=fill, joint="curve")
    for x, y in (points[0], points[-1]):
        ellipse(d, u, (x - width / 2, y - width / 2, x + width / 2, y + width / 2), fill)


def bell(size):
    m, d, u = canvas(size)
    # The dome, the body widening to the rim, the rim, the clapper.
    ellipse(d, u, (8, 4, 24, 20), 255)
    poly(d, u, [(8, 12), (24, 12), (26, 22), (6, 22)], 255)
    rrect(d, u, (3, 21, 29, 25), 2, 255)
    ellipse(d, u, (12.5, 25, 19.5, 30), 255)
    rrect(d, u, (14.5, 1.5, 17.5, 5), 1.5, 255)
    return m


def clock(size):
    m, d, u = canvas(size)
    ellipse(d, u, (2, 2, 30, 30), 255)
    line(d, u, [(16, 8.5), (16, 16), (21.5, 19.5)], 3, 0)
    return m


def cpu(size):
    m, d, u = canvas(size)
    for i in (10, 16, 22):
        rrect(d, u, (i - 1.25, 1.5, i + 1.25, 30.5), 1.2, 255)
        rrect(d, u, (1.5, i - 1.25, 30.5, i + 1.25), 1.2, 255)
    rrect(d, u, (6, 6, 26, 26), 4, 255)
    rrect(d, u, (11, 11, 21, 21), 2, 0)
    return m


def fps(size):
    """A film frame: the strip with its perforations cut out and a window in the middle."""
    m, d, u = canvas(size)
    rrect(d, u, (3, 3, 29, 29), 5, 255)
    for y in (7, 13.5, 20):
        rrect(d, u, (6, y, 9, y + 4.5), 1, 0)
        rrect(d, u, (23, y, 26, y + 4.5), 1, 0)
    rrect(d, u, (12, 7, 20, 25), 2, 0)
    return m


def ping(size):
    m, d, u = canvas(size)
    for i, top in enumerate((20, 14, 8, 2)):
        x = 3 + i * 7
        rrect(d, u, (x, top, x + 5, 30), 2, 255)
    return m


def ram(size):
    m, d, u = canvas(size)
    rrect(d, u, (1.5, 8, 30.5, 22), 3, 255)
    for x in (5, 9.5, 14, 18.5, 23):
        rrect(d, u, (x, 11, x + 3.5, 17), 1, 0)
    for x in (4, 8, 12, 18, 22, 26):
        rrect(d, u, (x, 21, x + 2, 27), 1, 255)
    return m


def server(size):
    m, d, u = canvas(size)
    for top in (3, 17):
        rrect(d, u, (2, top, 30, top + 12), 3.5, 255)
        ellipse(d, u, (6, top + 4, 10, top + 8), 0)
        rrect(d, u, (14, top + 5, 26, top + 7), 1, 0)
    return m



def badge(size):
    """A person on a card, for the role: the card filled, the person cut out of it."""
    m, d, u = canvas(size)
    rrect(d, u, (3, 2, 29, 30), 5, 255)
    ellipse(d, u, (11, 7, 21, 17), 0)
    rrect(d, u, (8, 19.5, 24, 30), 5, 0)
    rrect(d, u, (3, 26, 29, 30), 0, 255)
    rrect(d, u, (3, 24, 29, 30), 5, 255)
    return m


def globe(size):
    """The coordinates' globe, filled: the meridian and the parallels cut out as lines."""
    m, d, u = canvas(size)
    ellipse(d, u, (2, 2, 30, 30), 255)
    d.ellipse((10 * u, 4.5 * u, 22 * u, 27.5 * u), outline=0, width=int(2.4 * u))
    line(d, u, [(16, 6), (16, 26)], 2.4, 0)
    for y in (11, 21):
        half = math.sqrt(14 ** 2 - (y - 16) ** 2)
        line(d, u, [(16 - half + 3.5, y), (16 + half - 3.5, y)], 2.4, 0)
    return m


def pin(size):
    """A map pin with a round hole."""
    m, d, u = canvas(size)
    ellipse(d, u, (6, 2, 26, 22), 255)
    poly(d, u, [(6.6, 15.5), (25.4, 15.5), (16, 30.5)], 255)
    ellipse(d, u, (11.5, 7.5, 20.5, 16.5), 0)
    return m


def navigation(size, outline):
    """The way arrow: a rounded triangle with a notch at its base, filled or as an outline."""
    m, d, u = canvas(size)
    points = [(16, 3), (27, 28), (16, 22), (5, 28)]
    if outline:
        line(d, u, points + [points[0]], 3.2, 255)
    else:
        poly(d, u, points, 255)
        line(d, u, points + [points[0]], 2.4, 255)
    return m


ICONS = {
    "bell": (bell, 32),
    "clock": (clock, 32),
    "cpu": (cpu, 32),
    "fps": (fps, 32),
    "ping": (ping, 32),
    "ram": (ram, 32),
    "server": (server, 32),
    "role": (badge, 32),
    "coord": (globe, 32),
    "gps/pin": (pin, 128),
    "gps/arrow_fill": (lambda s: navigation(s, False), 128),
    "gps/arrow_outline": (lambda s: navigation(s, True), 128),
}


def main():
    out = Path(sys.argv[1])
    for name, (draw, size) in ICONS.items():
        path = out / (name + ".png")
        path.parent.mkdir(parents=True, exist_ok=True)
        save(draw(size), size, path)
        print(path)


if __name__ == "__main__":
    main()
