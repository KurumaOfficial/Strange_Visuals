#!/usr/bin/env python3
"""Compares the sixth style's progress ring with the 2.0 reference's progress_ring.fsh (ADR-0196).

The reference draws the ring with uniforms; the client draws it from parameters carried by the
vertex (style6_progress_ring.vsh/.fsh, written as dev.kuruma.render.Style6Ring writes them), the
inputs rounded as the client carries them (colours and opacity in 255ths, time in 1/1024 s,
progress and flash in 32767ths, sizes in 64ths) and given to both alike. Both are drawn on one driver
(moderngl, EGL) into float targets with the GUI's blending (colour SRC_ALPHA, ONE_MINUS_SRC_ALPHA;
alpha ONE, ONE_MINUS_SRC_ALPHA) over an opaque and a clear background, for progress, flash, time,
opacity, track alpha and two scales. The script prints the largest difference of any channel and
fails above 1e-4 (a 255th is 3.9e-3).

    python3 tools/verify/style6_ring_port_check.py REFERENCE_FRAGMENT CLIENT_SHADER_DIR

REFERENCE_FRAGMENT is the reference's assets/pulse/shaders/fragment/progress_ring.fsh, CLIENT_SHADER_DIR
the client's assets/kuruma/shaders/core.
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")
REFERENCE = Path(sys.argv[1])
CLIENT = Path(sys.argv[2])
LIMIT = 1e-4
SIZE = 128

REF_VSH = """#version 150
in vec2 corner;
out vec2 texCoord;
uniform vec4 quad;
void main() {
    texCoord = corner;
    vec2 pixel = quad.xy + corner * quad.zw;
    gl_Position = vec4(pixel / 64.0 - 1.0, 0.0, 1.0);
    gl_Position.y = -gl_Position.y;
}
"""


def target(clear):
    fbo = CTX.framebuffer(color_attachments=[CTX.texture((SIZE, SIZE), 4, dtype="f4")])
    fbo.use()
    fbo.clear(*clear)
    return fbo


def read(fbo):
    return np.frombuffer(fbo.read(components=4, dtype="f4"), dtype="f4").reshape(SIZE, SIZE, 4).copy()


def blend_on():
    CTX.enable(moderngl.BLEND)
    CTX.blend_func = (moderngl.SRC_ALPHA, moderngl.ONE_MINUS_SRC_ALPHA, moderngl.ONE, moderngl.ONE_MINUS_SRC_ALPHA)


def reach(radius, thickness):
    return radius + 4 * thickness + 1


def reference(prog, case, clear):
    scale, radius, thickness, progress, flash, time, opacity, color, track = case
    half = reach(radius, thickness) * scale
    centre = SIZE / 2
    prog["quad"].value = (centre - half, centre - half, 2 * half, 2 * half)
    prog["rectSize"].value = (2 * half, 2 * half)
    prog["radius"].value = radius * scale
    prog["thickness"].value = thickness * scale
    prog["progress"].value = progress
    prog["flash"].value = flash
    prog["time"].value = time
    prog["opacity"].value = opacity
    prog["color"].value = color
    prog["track"].value = track
    vbo = CTX.buffer(np.array([0, 0, 0, 1, 1, 1, 1, 0], dtype="f4").tobytes())
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    vao = CTX.vertex_array(prog, [(vbo, "2f", "corner")], ibo)
    fbo = target(clear)
    blend_on()
    vao.render(moderngl.TRIANGLES)
    image = read(fbo)
    for item in (vao, vbo, ibo, fbo):
        item.release()
    return image


def steps(value, per):
    return max(0, min(round(value * per), 32767))


def client(prog, case, clear):
    scale, radius, thickness, progress, flash, time, opacity, color, track = case
    # The GUI's projection: units of 1/scale of a pixel, y down.
    gui = SIZE / scale
    proj = np.array([[2 / gui, 0, 0, -1], [0, -2 / gui, 0, 1], [0, 0, -1, 0], [0, 0, 0, 1]], dtype="f4").T
    transforms = np.zeros(40, dtype="f4")
    transforms[0:16] = np.eye(4, dtype="f4").flatten()
    transforms[16:20] = (1, 1, 1, 1)
    transforms[24:40] = np.eye(4, dtype="f4").flatten()
    blocks = []
    for name, data, binding in (("DynamicTransforms", transforms.tobytes(), 1), ("Projection", proj.tobytes(), 2)):
        if name in prog:
            buffer = CTX.buffer(data)
            prog[name].binding = binding
            buffer.bind_to_uniform_block(binding)
            blocks.append(buffer)
    centre = gui / 2
    half = reach(radius, thickness)
    size = (steps(radius, 64), steps(thickness, 64))
    amount = (steps(progress, 32767), steps(flash, 32767))
    # As Style6Ring.timeAndOpacity and Element.set write them.
    packed = float(round(time * 1024) * 256 + round(opacity * 255))
    track_rgb = float(round(track[0] * 255) << 16 | round(track[1] * 255) << 8 | round(track[2] * 255))
    rgba = (color[0], color[1], color[2], track[3])
    fbo = target(clear)
    blend_on()
    rows = []
    for dx, dy in ((-half, -half), (-half, half), (half, half), (half, -half)):
        rows.append(struct.pack("3f4f2f2i2i3ff", centre + dx, centre + dy, track_rgb, *rgba, dx, dy, *size, *amount,
                                0.0, 0.0, 0.0, packed))
    vbo = CTX.buffer(b"".join(rows))
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    names = ("Position", "Color", "UV0", "UV1", "UV2", "Normal", "LineWidth")
    formats = ("3f", "4f", "2f", "2i", "2i", "3f", "1f")
    sizes = (12, 16, 8, 8, 8, 12, 4)
    parts, used = [], []
    for name, fmt, size_bytes in zip(names, formats, sizes):
        if name in prog:
            parts.append(fmt)
            used.append(name)
        else:
            parts.append(f"{size_bytes}x")
    vao = CTX.vertex_array(prog, [(vbo, " ".join(parts), *used)], ibo)
    vao.render(moderngl.TRIANGLES)
    for item in (vao, vbo, ibo):
        item.release()
    image = read(fbo)
    fbo.release()
    for buffer in blocks:
        buffer.release()
    return image


def quantised(case):
    """The case as the client can carry it: colours in bytes, progress and flash in 32767ths."""
    scale, radius, thickness, progress, flash, time, opacity, color, track = case
    q = lambda v: round(v * 255) / 255
    return (scale, steps(radius, 64) / 64, steps(thickness, 64) / 64, steps(progress, 32767) / 32767,
            steps(flash, 32767) / 32767, round(time * 1024) / 1024, q(opacity),
            tuple(q(c) for c in color[:3]) + (1.0,), tuple(q(c) for c in track[:3]) + (q(track[3]),))


def main():
    ref = CTX.program(vertex_shader=REF_VSH, fragment_shader=REFERENCE.read_text())
    new = CTX.program(vertex_shader=(CLIENT / "style6_progress_ring.vsh").read_text(),
                      fragment_shader=(CLIENT / "style6_progress_ring.fsh").read_text())
    accent = (115 / 255, 83 / 255, 1.0, 1.0)
    worst = 0.0
    count = 0
    for scale in (1.0, 2.0):
        for progress in (0.0, 0.01, 0.3, 0.5, 0.97, 1.0):
            for flash in (0.0, 0.2, 0.7):
                for time in (0.0, 1.7, 40.0, 62.8):
                    for opacity in (1.0, 0.5, 0.123):
                        for track_alpha in (38 / 255, 0.6):
                            case = quantised((scale, 13.0, 2.0, progress, flash, time, opacity, accent,
                                              (1.0, 1.0, 1.0, track_alpha)))
                            for clear in ((0.07, 0.07, 0.09, 1.0), (0.0, 0.0, 0.0, 0.0)):
                                a = reference(ref, case, clear)
                                b = client(new, case, clear)
                                diff = float(np.abs(a - b).max())
                                worst = max(worst, diff)
                                count += 1
                                if diff > LIMIT:
                                    print(f"DIFFERENT scale={scale} p={progress} f={flash} t={time} o={opacity}"
                                          f" track={track_alpha:.3f} clear={clear}: {diff}")
                                    sys.exit(1)
    print(f"{count} cases, largest channel difference {worst:.3g} (limit {LIMIT})")
    print("ALL WITHIN LIMIT")


main()
