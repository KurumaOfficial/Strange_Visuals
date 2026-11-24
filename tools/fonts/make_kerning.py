#!/usr/bin/env python3
"""Writes the pair-kerning table of a style 2 face for the render module.

style 2 shapes text with HarfBuzz, which reads the font's GPOS pair adjustments. stb_truetype
cannot read every GPOS layout (Rubik's, for one), so the pairs are taken from HarfBuzz itself, once,
for every pair of characters the client draws, and shipped next to the font.

Usage: make_kerning.py FONT.ttf OUT.kern

Output (big-endian): int count, then count entries of (int first << 16 | second, short value in
font units), sorted by key. Pairs HarfBuzz turns into a ligature are skipped: the client draws one
glyph per character.
"""
import struct
import sys

import uharfbuzz as hb

RANGES = [(0x20, 0x7F), (0xA0, 0x100), (0x400, 0x460), (0x2010, 0x2028), (0x2030, 0x203B),
          (0x20AC, 0x20AD), (0x2116, 0x2117), (0x2122, 0x2123)]


def main(font_path, out_path):
    blob = hb.Blob.from_file_path(font_path)
    face = hb.Face(blob)
    font = hb.Font(face)
    font.scale = (face.upem, face.upem)
    chars = [cp for first, end in RANGES for cp in range(first, end)]
    cmap = {cp for cp in chars if font.get_nominal_glyph(cp)}
    chars = [cp for cp in chars if cp in cmap]
    nominal = {cp: font.get_glyph_h_advance(font.get_nominal_glyph(cp)) for cp in chars}
    entries = []
    for a in chars:
        for b in chars:
            buf = hb.Buffer()
            buf.add_codepoints([a, b])
            buf.guess_segment_properties()
            hb.shape(font, buf, {})
            if len(buf.glyph_positions) != 2:
                continue
            total = sum(p.x_advance for p in buf.glyph_positions)
            value = total - nominal[a] - nominal[b]
            if value != 0:
                entries.append((a << 16 | b, value))
    entries.sort()
    with open(out_path, "wb") as out:
        out.write(struct.pack(">i", len(entries)))
        for key, value in entries:
            out.write(struct.pack(">ih", key, value))
    print(f"{out_path}: {len(entries)} pairs")


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
