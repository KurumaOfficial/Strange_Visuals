#!/usr/bin/env python3
"""Compares style 6's HUD blur shaders with the 2.0 reference's (ADR-0382).

Three pairs, each drawn on one driver (moderngl, EGL) into float targets and compared pixel by pixel:

* style6_blur_down.fsh and style6_blur_up.fsh with the reference's fragment/trail_kawase_down.fsh and
  trail_kawase_up.fsh (the dual-Kawase taps the reference's cascade is made of), on random textures, at several
  offsets and input/output sizes;
* style6_blur.vsh + style6_blur.fsh with the reference's fragment/ui_blur.fsh: the blurred frame cut by a rounded
  box. The client's vertex stage is the real one, fed as dev.kuruma.render.HudBlur writes it (box and radius in
  1/64 GUI unit steps, a pose that scales by 2, the opacity in the depth, the screen's size), the reference's has
  its uniforms. The reference's edgeFade is set to a hair (the client does not take that fade), the tint is
  varied. Where one shader discards, the other must too.

    python3 tools/verify/style6_hud_blur_port_check.py REFERENCE_FRAGMENT_DIR CLIENT_SHADER_DIR

REFERENCE_FRAGMENT_DIR is the reference's assets/pulse/shaders/fragment, CLIENT_SHADER_DIR the client's
assets/kuruma/shaders/core. Fails above 2e-5 in any channel (a 255th is 3.9e-3).
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")
REFERENCE = Path(sys.argv[1])
CLIENT = Path(sys.argv[2])
LIMIT = 2e-5
rng = np.random.default_rng(6)

PASSTHROUGH_VS = """#version 330
out vec2 uv;
void main() {
    vec2 c = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    uv = c;
    gl_Position = vec4(c * 2.0 - 1.0, 0.0, 1.0);
}
"""
# the client's down/up shaders take their place from the fragment coordinates, so any triangle that covers the target does
BIG_VS = """#version 330
void main() {
    vec2 c = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    gl_Position = vec4(c * 2.0 - 1.0, 0.0, 1.0);
}
"""


def noise_texture(w, h):
    data = rng.random((h, w, 4), dtype=np.float32)
    # a smooth part and a sharp part, so both taps' weights show
    data[:, : w // 2, :3] = data[:, : w // 2, :3] * 0.2 + 0.4
    tex = CTX.texture((w, h), 4, data.tobytes(), dtype="f4")
    tex.filter = (moderngl.LINEAR, moderngl.LINEAR)
    tex.repeat_x = tex.repeat_y = False
    return tex


def target(w, h):
    return CTX.framebuffer(color_attachments=[CTX.texture((w, h), 4, dtype="f4")])


def read(fbo, w, h):
    return np.frombuffer(fbo.read(components=4, dtype="f4"), dtype="f4").reshape(h, w, 4).copy()


def kawase(kind, offset, in_size, out_size):
    ref = CTX.program(vertex_shader=PASSTHROUGH_VS,
                      fragment_shader=(REFERENCE / f"trail_kawase_{kind}.fsh").read_text())
    ours_text = (CLIENT / f"style6_blur_{kind}.fsh").read_text()
    ours = CTX.program(vertex_shader=BIG_VS, fragment_shader=ours_text)
    src = noise_texture(*in_size)
    w, h = out_size
    results = []
    for program in (ref, ours):
        fbo = target(w, h)
        fbo.use()
        fbo.clear(0, 0, 0, 0)
        src.use(0)
        if program is ref:
            program["InSampler"].value = 0
            program["Offset"].value = offset
        else:
            program["Sampler0"].value = 0
            block = CTX.buffer(struct.pack("4f", offset, 1.0 / w, 1.0 / h, 0.0))
            block.bind_to_uniform_block(0)
            program["Style6Blur"].binding = 0
        CTX.vertex_array(program, []).render(moderngl.TRIANGLES, vertices=3)
        results.append(read(fbo, w, h))
    return np.abs(results[0] - results[1]).max()


def card(case):
    """One rounded box with a blurred-frame texture behind it; returns the largest difference and the pixel counts."""
    size = 192
    scale = 2.0  # GUI units to pixels, as style 6's unit
    x, y, w, h, radius, opacity, tint = case
    ref = CTX.program(vertex_shader=PASSTHROUGH_VS,
                      fragment_shader=(REFERENCE / "ui_blur.fsh").read_text())
    vsh = (CLIENT / "style6_blur.vsh").read_text()
    fsh = (CLIENT / "style6_blur.fsh").read_text()
    ours = CTX.program(vertex_shader=vsh, fragment_shader=fsh)
    frame = noise_texture(size, size)
    outputs = []
    for program in (ref, ours):
        fbo = target(size, size)
        fbo.use()
        fbo.clear(-1, -1, -1, -1)
        frame.use(0)
        if program is ref:
            program["screen"].value = 0
            program["screenSize"].value = (size, size)
            program["screenOffset"].value = (0.0, 0.0)
            # the box's bottom left corner from the bottom left of the target, in pixels
            program["location"].value = (x * scale, size - (y + h) * scale)
            program["rectSize"].value = (w * scale, h * scale)
            program["cornerRadius"].value = radius * scale
            program["edgeFade"].value = 1e-4
            program["opacity"].value = opacity
            program["tint"].value = tint
            CTX.vertex_array(program, []).render(moderngl.TRIANGLES, vertices=3)
        else:
            program["Sampler0"].value = 0
            # DynamicTransforms is unused by the fragment stage and the vertex stage reads only ModelViewMat
            ident = np.eye(4, dtype="f4")
            dyn = CTX.buffer(ident.tobytes() + struct.pack("4f", 1, 1, 1, 1) + struct.pack("3f", 0, 0, 0) + b"\0" * 4
                             + ident.tobytes())
            dyn.bind_to_uniform_block(0)
            program["DynamicTransforms"].binding = 0
            # a pose that scales by two, then the GUI's orthographic projection (y down)
            proj = np.array([[2 / (size / scale), 0, 0, 0], [0, -2 / (size / scale), 0, 0], [0, 0, -1, 0],
                             [-1, 1, 0, 1]], dtype="f4")
            pb = CTX.buffer(proj.tobytes())
            pb.bind_to_uniform_block(1)
            program["Projection"].binding = 1
            steps = lambda v: int(round(v * 64))
            quad = [(0, 0), (0, h), (w, h), (w, 0)]
            verts = []
            for dx, dy in quad:
                verts.append(struct.pack("3f4f2f2i2if", x + dx, y + dy, opacity, tint[0], tint[1], tint[2], tint[3],
                                         dx, dy, steps(w), steps(h), size, size, radius))
            vbo = CTX.buffer(b"".join(verts))
            ibo = CTX.buffer(np.array([0, 1, 2, 0, 2, 3], dtype="i4").tobytes())
            vao = CTX.vertex_array(program, [(vbo, "3f 4f 2f 2i 2i 1f", "Position", "Color", "UV0", "UV1", "UV2",
                                              "LineWidth")], ibo)
            vao.render(moderngl.TRIANGLES)
        outputs.append(read(fbo, size, size))
    a, b = outputs
    covered_a = a[..., 0] >= 0
    covered_b = b[..., 0] >= 0
    mismatch = int((covered_a != covered_b).sum())
    both = covered_a & covered_b
    worst = np.abs(a[both] - b[both]).max() if both.any() else 0.0
    return worst, mismatch, int(both.sum())


worst = 0.0
for kind in ("down", "up"):
    for offset in (0.4, 0.75, 1.0, 1.5):
        for in_size, out_size in (((128, 96), (64, 48)), ((129, 97), (65, 49)), ((33, 33), (66, 66)),
                                  ((64, 48), (128, 96))):
            if kind == "down" and out_size[0] > in_size[0] or kind == "up" and out_size[0] < in_size[0]:
                continue
            d = kawase(kind, offset, in_size, out_size)
            worst = max(worst, d)
print(f"kawase taps: largest difference {worst:.2e}")
failed = worst > LIMIT

cases = [
    (20.0, 30.0, 100.0, 40.0, 8.0, 1.0, (0, 0, 0, 0)),
    (20.5, 30.25, 64.75, 40.5, 8.0, 0.6, (0, 0, 0, 0)),
    (10.0, 10.0, 32.0, 32.0, 16.0, 1.0, (0, 0, 0, 0)),          # a circle, as Use Progress
    (30.0, 12.0, 24.0, 24.0, 6.0, 0.35, (0.2, 0.1, 0.9, 0.25)),  # a key with a tint
    (5.0, 5.0, 80.0, 14.0, 0.0, 1.0, (1.0, 0.0, 0.0, 0.5)),
]
card_worst = 0.0
mismatches = 0
pixels = 0
for case in cases:
    d, m, n = card(case)
    card_worst = max(card_worst, d)
    mismatches += m
    pixels += n
print(f"card cut: largest difference {card_worst:.2e} over {pixels} pixels, {mismatches} pixels covered by one only")
failed = failed or card_worst > LIMIT or mismatches > 0
print("DIFFERENT" if failed else "SAME FORMULAS")
sys.exit(1 if failed else 0)
