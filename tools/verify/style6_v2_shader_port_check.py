#!/usr/bin/env python3
"""Compares the client's sixth-style shaders taken from the reference's 2.0 snapshot with that
snapshot's own files, pixel for pixel (ADR-0201, ADR-0203).

The 2.0 files are written for Minecraft 26.3 (#version 330, explicit locations). Each pair is
compiled on one driver (moderngl, EGL) and drawn with the same inputs into float targets; every
channel of every pixel must be identical. The reference's fragment shaders get a vertex shader that
matches their explicit input locations and computes the same values as the client's vertex shader.

* the sky: all eight modes (Halloween is mode 7), five times, four camera orientations, two fields
  of view and aspect ratios;
* the frost jump print: one ground quad, progress 0 to 1, three times, three seeds and three colours.

    python3 tools/verify/style6_v2_shader_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR VANILLA_CORE_DIR

REFERENCE_SHADER_DIR is the 2.0 snapshot's assets/pulse/shaders, CLIENT_SHADER_DIR the client's
assets/kuruma/shaders/core, VANILLA_CORE_DIR the game's assets/minecraft/shaders/core (1.21.11).
Prints one line per case and ALL IDENTICAL, or the first difference.
"""
import math
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")
REFERENCE, CLIENT, VANILLA = (Path(p) for p in sys.argv[1:4])
FAILURES = []
CASES = []

# The vanilla screen quad with the location the 2.0 fragment shaders declare.
REFERENCE_SCREEN_QUAD = """#version 330
#extension GL_ARB_separate_shader_objects : require
layout(location = 0) out vec2 texCoord;
void main() {
    vec2 uv = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    gl_Position = vec4(uv * vec2(2, 2) + vec2(-1, -1), 0, 1);
    texCoord = uv;
}
"""

# A quad's position and texture coordinate passed straight through, as both vertex shaders do
# once the projection and model view are identities.
REFERENCE_QUAD = """#version 330
#extension GL_ARB_separate_shader_objects : require
layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;
layout(location = 0) out vec2 texCoord;
void main() {
    gl_Position = vec4(Position, 1.0);
    texCoord = UV0;
}
"""
CLIENT_QUAD = """#version 330
in vec3 Position;
in vec2 UV0;
out vec2 texCoord;
void main() {
    gl_Position = vec4(Position, 1.0);
    texCoord = UV0;
}
"""


def compare(name, a, b):
    CASES.append(name)
    if a.tobytes() != b.tobytes():
        diff = np.argwhere(a != b)
        FAILURES.append(name)
        print(f"{name}: DIFFERENT, {len(diff)} channels, first at {tuple(diff[0])}: {a[tuple(diff[0])]} vs {b[tuple(diff[0])]}")
    else:
        distinct = len(np.unique(a.reshape(-1, 4), axis=0))
        print(f"{name}: identical ({a.shape[1]}x{a.shape[0]}, {distinct} distinct pixels)")


def target(width, height, clear):
    fbo = CTX.framebuffer(color_attachments=[CTX.texture((width, height), 4, dtype="f4")])
    fbo.use()
    fbo.clear(*clear)
    return fbo


def read(fbo, width, height):
    return np.frombuffer(fbo.read(components=4, dtype="f4"), dtype="f4").reshape(height, width, 4).copy()


def ubo(prog, name, data, binding):
    if name not in prog:
        return None
    buffer = CTX.buffer(data)
    prog[name].binding = binding
    buffer.bind_to_uniform_block(binding)
    return buffer


def screen_draw(prog, width, height, blocks):
    keep = [ubo(prog, name, data, 3 + i) for i, (name, data) in enumerate(blocks)]
    vao = CTX.vertex_array(prog, [])
    fbo = target(width, height, (0.7, 0.1, 0.5, 0.25))
    vao.render(moderngl.TRIANGLES, vertices=3)
    image = read(fbo, width, height)
    for buffer in keep:
        if buffer is not None:
            buffer.release()
    vao.release()
    fbo.release()
    return image


def axes(yaw, pitch):
    cy, sy = math.cos(yaw), math.sin(yaw)
    cp, sp = math.cos(pitch), math.sin(pitch)
    forward = (-sy * cp, sp, -cy * cp)
    right = (cy, 0.0, -sy)
    up = (sy * sp, cp, cy * sp)
    return forward, right, up


def sky_cases():
    ref = CTX.program(vertex_shader=REFERENCE_SCREEN_QUAD,
                      fragment_shader=(REFERENCE / "post/skybox.fsh").read_text(encoding="utf-8"))
    new = CTX.program(vertex_shader=(VANILLA / "screenquad.vsh").read_text(encoding="utf-8"),
                      fragment_shader=(CLIENT / "style6_sky.fsh").read_text(encoding="utf-8"))
    width, height = 192, 108
    views = [(0.0, 0.0), (1.1, 0.5), (-2.4, 1.2), (3.0, -0.2)]
    lenses = [(math.tan(math.radians(35)), 16 / 9), (math.tan(math.radians(55)), 4 / 3)]
    for mode in range(8):
        for time in (0.0, 1.5, 123.456, 4321.0, 99999.9):
            for view_index, (yaw, pitch) in enumerate(views):
                for lens_index, (tan_half, aspect) in enumerate(lenses):
                    forward, right, up = axes(yaw, pitch)
                    sky = struct.pack("16f", time, mode, tan_half, aspect, *forward, 0.0, *right, 0.0, *up, 0.0)
                    images = [screen_draw(prog, width, height, [("Sky", sky)]) for prog in (ref, new)]
                    compare(f"sky mode {mode} t={time} view {view_index} lens {lens_index}", *images)


def quad_draw(prog, width, height, block_name, block):
    keep = ubo(prog, block_name, block, 4)
    rows = []
    for (x, y, u, v) in ((-0.9, -0.9, 0.0, 0.0), (0.9, -0.9, 1.0, 0.0), (0.9, 0.9, 1.0, 1.0), (-0.9, 0.9, 0.0, 1.0)):
        rows.append(struct.pack("3f2f", x, y, 0.0, u, v))
    vbo = CTX.buffer(b"".join(rows))
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    vao = CTX.vertex_array(prog, [(vbo, "3f 2f", "Position", "UV0")], ibo)
    fbo = target(width, height, (0.2, 0.3, 0.4, 0.6))
    vao.render(moderngl.TRIANGLES)
    image = read(fbo, width, height)
    for buffer in (keep, vbo, ibo):
        if buffer is not None:
            buffer.release()
    vao.release()
    fbo.release()
    return image


def frost_cases():
    ref = CTX.program(vertex_shader=REFERENCE_QUAD,
                      fragment_shader=(REFERENCE / "core/jump_frost.fsh").read_text(encoding="utf-8"))
    new = CTX.program(vertex_shader=CLIENT_QUAD,
                      fragment_shader=(CLIENT / "style6_jump_frost.fsh").read_text(encoding="utf-8"))
    # The client's own pair must compile and link as the game loads it (no #moj_import there).
    CTX.program(vertex_shader=(CLIENT / "style6_jump_frost.vsh").read_text(encoding="utf-8"),
                fragment_shader=(CLIENT / "style6_jump_frost.fsh").read_text(encoding="utf-8")).release()
    print("frost: the client's vertex and fragment shaders link")
    width, height = 256, 256
    colours = [(0.62, 0.86, 1.0, 1.0), (1.0, 1.0, 1.0, 0.5), (0.95, 0.27, 0.53, 0.8)]
    for progress in (0.0, 0.05, 0.2, 0.45, 0.7, 0.9, 1.0):
        for time in (0.0, 0.7, 2.9):
            for seed in (0.0, 0.37, 0.99):
                for colour in colours:
                    # std140: three floats, then the vec4 aligned to 16 bytes.
                    block = struct.pack("3f4x4f", progress, time, seed, *colour)
                    images = [quad_draw(prog, width, height, "FrostParams", block) for prog in (ref, new)]
                    compare(f"frost p={progress} t={time} seed={seed} colour={colour}", *images)


sky_cases()
if (CLIENT / "style6_jump_frost.fsh").exists():
    frost_cases()
if FAILURES:
    print(f"{len(FAILURES)} of {len(CASES)} DIFFERENT")
    sys.exit(1)
print(f"{len(CASES)} cases, ALL IDENTICAL")
