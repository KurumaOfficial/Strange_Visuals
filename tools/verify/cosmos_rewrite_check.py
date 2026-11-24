#!/usr/bin/env python3
"""Proves that the rewritten cosmos paint draws exactly what the earlier text drew (ADR-0130).

The earlier `cosmos.fsh` is read from git at a given revision, the new one from the working tree;
both are compiled on the same driver with the game's full-screen triangle (`screenquad.vsh`) and
drawn with the same textures and uniform block. Every theme number (each theme, the numbers
between and on the edges of the theme ranges, a negative and a large one) is drawn in a few
dozen states: times from 0 to a day and past the starfield's 3311 s turn, star densities, speeds,
field strengths, border glow off and on, pattern scales, sparkles, star shares, additive
strengths, "additive only", mask alphas, the screen mode and the marker mode (shape boxes partly
off the texture, other texture sizes), scenes of the framebuffer's size and of another. Every
pixel is compared twice: as bytes of an 8-bit target and as the raw bits of a 32-bit float
target, so not one bit of the shader's result may differ.

    python3 tools/verify/cosmos_rewrite_check.py [REVISION [SHADER]]

REVISION defaults to fb3e1f18 (the text before the rewrite); SHADER to the module's cosmos.fsh.
Prints one line per case and ALL IDENTICAL or the largest difference.
"""
import struct
import subprocess
import sys
from pathlib import Path

import moderngl
import numpy as np

ROOT = Path(__file__).resolve().parents[2]
SHADER = "modules/render/src/main/resources/assets/kuruma/shaders/core/cosmos.fsh"
CTX = moderngl.create_standalone_context(backend="egl")

# The game's full-screen triangle (Minecraft's core/screenquad.vsh).
SCREENQUAD = """#version 330

out vec2 texCoord;

void main() {
    vec2 uv = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    vec4 pos = vec4(uv * vec2(2, 2) + vec2(-1, -1), 0, 1);

    gl_Position = pos;
    texCoord = uv;
}
"""

# (primary, accent, theme number) of the shader themes, after the tint mix the outline applies.
THEMES = [(0xFF6C3BFF, 0xFFFF87E8, 23), (0xFF2E68FF, 0xFFBFE6FF, 24), (0xFFEEE9FF, 0xFFA27BFF, 25),
          (0xFFFF7A42, 0xFFFFF17A, 26), (0xFF6A0DAD, 0xFFB45CFF, 0), (0xFF2DE1C2, 0xFFB2FFF2, 1),
          (0xFF0E6BFF, 0xFF68F3FF, 3), (0xFF73FF2F, 0xFFE2FF74, 5), (0xFF436CFF, 0xFFE6F2FF, 6),
          (0xFFFF6B6B, 0xFFFFD36E, 8), (0xFF140A2A, 0xFF6A3DFF, 11), (0xFFFFA100, 0xFFFFF0A6, 15),
          (0xFF6D4CFF, 0xFFFF7CE8, 16), (0xFF2F68C7, 0xFFBCE8FF, 21), (0xFFFF74C6, 0xFFFFF4A8, 22)]
NUMBERS = sorted({t for _, _, t in THEMES} | {2, 4, 7, 9, 10, 12, 13, 14, 17, 18, 19, 20, 0.49, 0.5, 0.51, 1.5,
                                              3.5, 5.5, 6.5, 8.5, 11.5, 15.5, 16.5, 21.5, 22.5, 23.5, 24.5,
                                              25.5, 23.49, -3.0, 40.0})


def program(fragment):
    return CTX.program(vertex_shader=SCREENQUAD, fragment_shader=fragment)


def texture_of(data):
    texture = CTX.texture((data.shape[1], data.shape[0]), 4, np.ascontiguousarray(data).tobytes())
    texture.filter = (moderngl.LINEAR, moderngl.LINEAR)
    texture.repeat_x = texture.repeat_y = False
    return texture


def images(w, h, rng):
    y, x = np.mgrid[0:h, 0:w]
    scene = np.zeros((h, w, 4), dtype=np.uint8)
    scene[..., 0] = (x * 255 // max(w - 1, 1)).astype(np.uint8)
    scene[..., 1] = (y * 255 // max(h - 1, 1)).astype(np.uint8)
    scene[..., 2] = rng.integers(0, 256, size=(h, w)).astype(np.uint8)
    scene[..., 3] = 255
    after = rng.integers(0, 256, size=(h, w, 4), dtype=np.uint8)
    cx, cy = w * 0.45, h * 0.55
    r = np.hypot((x - cx) / (w * 0.35), (y - cy) / (h * 0.35))
    soft = np.clip((1.0 - r) * 3.0, 0, 1)
    mask = np.zeros((h, w, 4), dtype=np.uint8)
    mask[..., 0] = (soft * 255).astype(np.uint8)
    mask[..., 0][(x // 7 + y // 5) % 9 == 0] = 3
    mask[..., 1] = rng.integers(0, 256, size=(h, w)).astype(np.uint8)
    mask[..., 3] = ((1 - soft) * 255).astype(np.uint8)
    mask[..., 3][(x + y) % 11 == 0] = 1
    return scene, after, mask


def unit(color):
    return ((color >> 16 & 255) / 255.0, (color >> 8 & 255) / 255.0, (color & 255) / 255.0, 1.0)


def block(values):
    return struct.pack("<32f", *[float(v) for row in values for v in row])


def render(prog, w, h, textures, uniform, floating):
    buffer = CTX.buffer(uniform)
    prog["Cosmos"].binding = 0
    buffer.bind_to_uniform_block(0)
    for unit_index, name in enumerate(("SceneSampler", "SceneAfterSampler", "MaskSampler")):
        if name in prog:
            prog[name].value = unit_index
        textures[unit_index].use(unit_index)
    if floating:
        colour = CTX.texture((w, h), 4, dtype="f4")
        fbo = CTX.framebuffer(color_attachments=[colour])
    else:
        fbo = CTX.simple_framebuffer((w, h), components=4)
    fbo.use()
    CTX.clear(0.1, 0.2, 0.3, 0.4)
    vao = CTX.vertex_array(prog, [])
    vao.render(moderngl.TRIANGLES, vertices=3)
    raw = fbo.read(components=4, dtype="f4" if floating else "f1")
    out = np.frombuffer(raw, dtype=np.uint32 if floating else np.uint8).reshape(h, w, 4).copy()
    for item in (vao, fbo, buffer):
        item.release()
    if floating:
        colour.release()
    return out


def compare(label, a, b, floating):
    if floating:
        fa = a.view(np.float32)
        fb = b.view(np.float32)
        same = np.all(a == b, axis=2)
        worst = 0.0 if same.all() else float(np.nanmax(np.abs(fa.astype(np.float64) - fb.astype(np.float64))))
        bits_differ = int((~same).sum())
    else:
        diff = np.abs(a.astype(int) - b.astype(int))
        worst = float(diff.max())
        same = diff.max(axis=2) == 0
        bits_differ = int((~same).sum())
    print(f"{label} [{'float bits' if floating else 'bytes'}]: {int(same.sum())} of {same.size} pixels identical"
          + ("" if bits_differ == 0 else f", largest difference {worst}"))
    return bits_differ


def main():
    revision = sys.argv[1] if len(sys.argv) > 1 else "fb3e1f18"
    new_path = Path(sys.argv[2]) if len(sys.argv) > 2 else ROOT / SHADER
    old_text = subprocess.run(["git", "-C", str(ROOT), "show", f"{revision}:{SHADER}"], check=True, capture_output=True,
                              text=True).stdout
    old = program(old_text)
    new = program(new_path.read_text())
    rng = np.random.default_rng(1124)
    sizes = ((128, 80), (96, 96), (61, 37))
    image_sets = {}
    differing = 0
    pixels = 0
    cases = 0
    for number in NUMBERS:
        theme = min(THEMES, key=lambda t: abs(t[2] - number))
        for variant in range(6):
            w, h = sizes[(cases + variant) % len(sizes)]
            other = variant == 4
            tw, th = (w + 23, h + 11) if other else (w, h)
            key = (tw, th)
            if key not in image_sets:
                image_sets[key] = [texture_of(i) for i in images(tw, th, np.random.default_rng(tw * 131 + th))]
            textures = image_sets[key]
            time = [0.0, 1.5, 123.456, 3311.0, 86400.25, 7777.77][variant]
            density = [140.0, 60.0, 0.0005, 400.0, 0.0, 222.2][variant]
            speed = [1.0, 0.3, 2.5, 0.0, 1.7, 0.75][variant]
            strength = [0.8, 0.5, 1.6, 0.92, 0.3, 1.0][variant]
            glow = [0.3, 0.0, 1.2, 0.05, 0.0, 0.6][variant]
            scale = [1.0, 0.34, 1.68, 1.2, 0.75, 1.1][variant]
            sparkle = [1.0, 0.0, 1.3, 0.5, 0.9, 0.22][variant]
            stars = [1.0, 0.1, 1.68, 0.0, 1.2, 0.6][variant]
            pulse = [1.0, 0.45, 1.7, 0.0, 0.8, 1.25][variant]
            only = 1.0 if variant in (1, 5) else 0.0
            mask_alpha = [1.0, 0.3, 1.4, 0.75, 1.0, 0.55][variant]
            marker = variant in (2, 3)
            base = unit(theme[0])
            accent = unit(theme[1])
            if variant == 5:
                base = tuple(rng.uniform(0, 1.2, 3)) + (1.0,)
                accent = tuple(rng.uniform(0, 1.2, 3)) + (1.0,)
            if marker:
                rect = (rng.uniform(-10, 30), rng.uniform(-8, 20), rng.uniform(20, 120), rng.uniform(10, 90))
                painted = (rng.uniform(-5, 15), rng.uniform(-5, 15), rng.uniform(30, 140), rng.uniform(20, 100))
            else:
                rect = (0, 0, 1, 1)
                painted = (0, 0, 1, 1)
            screen_w, screen_h = (w, h) if not marker else (w * 4.0, h * 3.0)
            uniform = block([(screen_w, screen_h, time, density), (speed, strength, glow, number), base, accent,
                             (scale, sparkle, stars, pulse), (only, mask_alpha, 1.0 if marker else 0.0, 0.0), rect,
                             painted])
            for floating in (False, True):
                a = render(old, w, h, textures, uniform, floating)
                b = render(new, w, h, textures, uniform, floating)
                pixels += w * h
                differing += compare(f"theme {number} variant {variant} {w}x{h} textures {tw}x{th} time {time}"
                                     f" marker {marker}", a, b, floating)
            cases += 1
    print(f"{cases} cases, {pixels} pixels compared")
    print("ALL IDENTICAL" if differing == 0 else f"DIFFERENCES FOUND in {differing} pixels")
    sys.exit(0 if differing == 0 else 1)


if __name__ == "__main__":
    main()
