"""Draws the calendar glyph of the activity page (ADR-0237) as a 32 by 32 white LA texture.

Usage: python3 tools/icons/activity_icon.py <output.png> [line]
With "line" the glyph is drawn as a 128 by 128 white outline on a 24 unit grid (two rings, a header
line and a frame, in a 2 unit stroke), the weight of the line icons of style 4.
The glyph is drawn at four times the size and reduced, so its edges are smooth.
"""
import sys

from PIL import Image, ImageDraw

SCALE = 4
SIZE = 32 * SCALE


def main(target):
    mask = Image.new("L", (SIZE, SIZE), 0)
    pen = ImageDraw.Draw(mask)
    s = SCALE
    # The page: a rounded frame with a thick header bar.
    pen.rounded_rectangle([3 * s, 6 * s, 29 * s, 29 * s], radius=4 * s, outline=255, width=2 * s)
    pen.rectangle([3 * s, 6 * s, 29 * s, 12 * s], fill=255)
    # The two rings the page hangs on.
    for x in (10, 22):
        pen.rounded_rectangle([(x - 1) * s, 2 * s, (x + 1) * s, 9 * s], radius=1 * s, fill=255)
    # Days: three rows of three cells.
    for row in range(3):
        for column in range(3):
            left = (8 + column * 6) * s
            top = (16 + row * 4.4) * s
            pen.rectangle([left, top, left + 3.6 * s, top + 2.8 * s], fill=255)
    mask = mask.resize((32, 32), Image.LANCZOS)
    image = Image.new("LA", (32, 32), (255, 0))
    image.putdata([(255, value) for value in mask.tobytes()])
    image.save(target)


def line(target):
    big = 128 * SCALE
    unit = big / 24
    mask = Image.new("L", (big, big), 0)
    pen = ImageDraw.Draw(mask)
    width = round(2 * unit)
    pen.rounded_rectangle([3 * unit, 4 * unit, 21 * unit, 22 * unit], radius=2 * unit, outline=255, width=width)
    for x in (8, 16):
        pen.rounded_rectangle([x * unit - width / 2, 2 * unit, x * unit + width / 2, 6 * unit],
                              radius=width / 2, fill=255)
    pen.rectangle([3 * unit, 10 * unit - width / 2, 21 * unit, 10 * unit + width / 2], fill=255)
    mask = mask.resize((128, 128), Image.LANCZOS)
    image = Image.new("RGBA", (128, 128), (255, 255, 255, 0))
    image.putdata([(255, 255, 255, value) for value in mask.tobytes()])
    image.save(target)


if __name__ == "__main__":
    if len(sys.argv) > 2 and sys.argv[2] == "line":
        line(sys.argv[1])
    else:
        main(sys.argv[1])
