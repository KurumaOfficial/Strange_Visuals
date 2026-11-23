#!/usr/bin/env python3
from __future__ import annotations

import struct
import zlib
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
OUT_DIR = ROOT / "src" / "main" / "resources" / "assets" / "linkenvisuals" / "textures" / "cosmetics" / "capes"


def png_bytes(width: int, height: int, pixel_fn) -> bytes:
    raw = bytearray()
    for y in range(height):
        raw.append(0)
        for x in range(width):
            raw.extend(pixel_fn(x, y))

    def chunk(tag: bytes, data: bytes) -> bytes:
        return struct.pack(">I", len(data)) + tag + data + struct.pack(">I", zlib.crc32(tag + data) & 0xFFFFFFFF)

    ihdr = struct.pack(">IIBBBBB", width, height, 8, 6, 0, 0, 0)
    return b"".join([
        b"\x89PNG\r\n\x1a\n",
        chunk(b"IHDR", ihdr),
        chunk(b"IDAT", zlib.compress(bytes(raw), 9)),
        chunk(b"IEND", b""),
    ])


def cape_pixel(painter):
    def pixel(x: int, y: int) -> bytes:
        r, g, b, a = painter(x, y)
        return bytes((r, g, b, a))

    return pixel


def in_cape_body(x: int, y: int) -> bool:
    return 1 <= x <= 10 and 1 <= y <= 16


def in_cape_fold(x: int, y: int) -> bool:
    return 11 <= x <= 22 and 1 <= y <= 16


def write_cape(name: str, body_color, fold_color):
    def painter(x, y):
        if in_cape_body(x, y):
            return (*body_color, 255)
        if in_cape_fold(x, y):
            return (*fold_color, 255)
        return (0, 0, 0, 0)

    OUT_DIR.mkdir(parents=True, exist_ok=True)
    path = OUT_DIR / f"{name}.png"
    path.write_bytes(png_bytes(64, 32, cape_pixel(painter)))
    print(f"wrote {path}")


def main() -> None:
    write_cape("classic", (184, 48, 48), (132, 28, 28))
    write_cape("aurora", (88, 168, 255), (48, 210, 190))
    write_cape("shadow", (42, 46, 58), (24, 26, 34))


if __name__ == "__main__":
    main()
