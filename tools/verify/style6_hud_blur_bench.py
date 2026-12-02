#!/usr/bin/env python3
"""Costs the HUD blur cascade of style 6 (ADR-0383): the whole screen against only the cards' boxes.

Draws the seven passes of dev.kuruma.render.HudBlur with the client's own shaders (style6_blur_down.fsh and
style6_blur_up.fsh) on one driver (moderngl, EGL), at 1920x1080, first over the whole screen (what a cascade
without a scissor, like the style 7 one, does) and then inside the eight boxes of a typical style 6 HUD widened by
the passes' margins (the scissors dev.kuruma.render.HudBlurReach gives; the arithmetic is repeated here). Each
variant is timed with a finish after the last pass, 40 times after 5 to warm up; the median and the fastest are printed,
with the number of texels written. On a driver without a GPU (llvmpipe) the time follows the texels; a GPU is faster
on both, and the ratio is what carries over.

    python3 tools/verify/style6_hud_blur_bench.py CLIENT_SHADER_DIR
"""
import math
import struct
import sys
import time
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")
CLIENT = Path(sys.argv[1])
W, H = 1920, 1080
LEVELS = 4
PASSES = 7
OFFSET = min(max(0.75 * 1080 / H, 0.3), 1.5)
BOXES = [  # left, bottom, right, top in pixels: the cards of the screenshots, in style 6's two-pixel unit
    (40, 780, 370, 1010), (40, 560, 490, 800), (40, 400, 350, 520), (40, 200, 220, 380),
    (440, 520, 640, 600), (440, 380, 640, 460), (1600, 900, 1900, 1000), (1700, 700, 1900, 760),
]
BIG_VS = """#version 330
void main() {
    vec2 c = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    gl_Position = vec4(c * 2.0 - 1.0, 0.0, 1.0);
}
"""


def level_size(size, level):
    for _ in range(level):
        size = max((size + 1) // 2, 1)
    return size


def level_of(p):
    return p + 1 if p < LEVELS else PASSES - p


def margins():
    up, down = OFFSET + 2, 0.5 * OFFSET + 2
    t = lambda level: float(1 << level)
    m = [0.0] * PASSES
    m[6] = 2 * t(1)
    m[5] = m[6] + up * t(2)
    m[4] = m[5] + up * t(3)
    m[3] = m[4] + up * t(4)
    m[2] = m[3] + down * t(3)
    m[1] = m[2] + down * t(2)
    m[0] = m[1] + down * t(1)
    return m


def scissor(box, margin, lw, lh):
    x0 = max(0, math.floor((box[0] - margin) * lw / W))
    y0 = max(0, math.floor((box[1] - margin) * lh / H))
    x1 = min(lw, math.ceil((box[2] + margin) * lw / W))
    y1 = min(lh, math.ceil((box[3] + margin) * lh / H))
    return (x0, y0, x1 - x0, y1 - y0) if x1 > x0 and y1 > y0 else None


down = CTX.program(vertex_shader=BIG_VS, fragment_shader=(CLIENT / "style6_blur_down.fsh").read_text())
up = CTX.program(vertex_shader=BIG_VS, fragment_shader=(CLIENT / "style6_blur_up.fsh").read_text())
vao_down = CTX.vertex_array(down, [])
vao_up = CTX.vertex_array(up, [])
scene = CTX.texture((W, H), 4, np.random.default_rng(1).integers(0, 255, (H, W, 4), dtype=np.uint8).tobytes())
scene.filter = (moderngl.LINEAR, moderngl.LINEAR)
scene.repeat_x = scene.repeat_y = False
textures, fbos = [], []
for level in range(1, LEVELS + 1):
    lw, lh = level_size(W, level), level_size(H, level)
    tex = CTX.texture((lw, lh), 4, dtype="f1")
    tex.filter = (moderngl.LINEAR, moderngl.LINEAR)
    tex.repeat_x = tex.repeat_y = False
    textures.append(tex)
    fbos.append(CTX.framebuffer(color_attachments=[tex]))
blocks = []
for p in range(PASSES):
    level = level_of(p)
    data = struct.pack("4f", OFFSET, 1.0 / level_size(W, level), 1.0 / level_size(H, level), 0.0)
    buf = CTX.buffer(data)
    blocks.append(buf)
down["Style6Blur"].binding = 0
up["Style6Blur"].binding = 0
down["Sampler0"].value = 0
up["Sampler0"].value = 0
M = margins()


def run(whole):
    texels = 0
    for p in range(PASSES):
        level = level_of(p)
        fbo = fbos[level - 1]
        lw, lh = fbo.size
        inp = scene if p == 0 else textures[p - 1] if p < LEVELS else textures[level]
        inp.use(0)
        blocks[p].bind_to_uniform_block(0)
        fbo.use()
        vao = vao_down if p < LEVELS else vao_up
        regions = [(0, 0, lw, lh)] if whole else [s for s in (scissor(b, M[p], lw, lh) for b in BOXES) if s]
        for region in regions:
            fbo.scissor = region
            vao.render(moderngl.TRIANGLES, vertices=3)
            texels += region[2] * region[3]
    CTX.finish()
    return texels


def time_it(whole):
    for _ in range(5):
        texels = run(whole)
    samples = []
    for _ in range(40):
        start = time.perf_counter()
        run(whole)
        samples.append((time.perf_counter() - start) * 1000)
    samples.sort()
    return samples[len(samples) // 2], samples[0], texels


whole_ms, whole_min, whole_texels = time_it(True)
cut_ms, cut_min, cut_texels = time_it(False)
print(f"whole screen : median {whole_ms:7.2f} ms, fastest {whole_min:7.2f} ms, {whole_texels} texels written")
print(f"8 card boxes : median {cut_ms:7.2f} ms, fastest {cut_min:7.2f} ms, {cut_texels} texels written")
print(f"cut to {100 * cut_texels / whole_texels:.1f} % of the texels, {whole_ms / cut_ms:.1f}x faster by the median")
