#!/usr/bin/env python3
"""Checks the client's style 7 skies against style 7's own sky shaders, pixel for pixel (ADR-0211).

Each of the four skies is compiled twice on the same driver: style 7's own "core/sky/<name>.fsh"
with its plain uniforms, and the client's "style7_sky_<name>.fsh" with the same values in its
std140 block "Style7Sky", written as Std140Builder writes them. Both draw style 7's screen
triangle ("sky.vsh" against "style7_sky.vsh") into a float target; every channel of every pixel
is compared. The cases cover day, sunset, night, rain, thunder, fog, four camera directions, two
fields of view and aspect ratios, and times from 0 to 99 999.

    python3 tools/verify/style7_sky_port_check.py STYLE7_SKY_DIR CLIENT_SHADER_DIR
"""
import itertools
import math
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")
W, H = 320, 180
NAMES = ["sky", "cinematic", "nightfall", "themed"]


def camera(yaw, pitch):
    # Mojang's Camera axes for a yaw and pitch, in degrees.
    y, p = math.radians(yaw), math.radians(pitch)
    forward = np.array([-math.sin(y) * math.cos(p), -math.sin(p), math.cos(y) * math.cos(p)], dtype="f4")
    up = np.array([-math.sin(y) * -math.sin(p), math.cos(p), math.cos(y) * -math.sin(p)], dtype="f4")
    left = np.cross(up, forward).astype("f4")
    return forward, left, up


def std140(values):
    # float, vec3 x5, float x5, vec3, float: the order of the block; vec3 aligns to 16.
    out = bytearray()
    for kind, value in values:
        if kind == "vec3":
            while len(out) % 16:
                out += b"\0"
            out += struct.pack("<3f", *value)
        else:
            out += struct.pack("<f", value)
    while len(out) % 16:
        out += b"\0"
    return bytes(out)


def draw(program):
    fbo = CTX.framebuffer(color_attachments=[CTX.texture((W, H), 4, dtype="f4")])
    fbo.use()
    CTX.clear(0, 0, 0, 0)
    CTX.vertex_array(program, []).render(moderngl.TRIANGLES, vertices=3)
    return np.frombuffer(fbo.read(components=4, dtype="f4"), dtype="f4")


def main():
    reference, client = Path(sys.argv[1]), Path(sys.argv[2])
    total = differing = 0
    cameras = [camera(0, 0), camera(90, -35), camera(200, -80), camera(315, 20)]
    for name in NAMES:
        ref = CTX.program(vertex_shader=(reference / "sky.vsh").read_text(),
                          fragment_shader=(reference / f"{name}.fsh").read_text())
        ours = CTX.program(vertex_shader=(client / "style7_sky.vsh").read_text(),
                           fragment_shader=(client / f"style7_sky_{name}.fsh").read_text())
        ours["Style7Sky"].binding = 0
        for (forward, left, up), sun_angle, (rain, thunder), (fog_strength, fog), time, (fov, aspect) in itertools.product(
                cameras, [0.3, 1.45, 3.1, 4.9], [(0.0, 0.0), (0.7, 0.0), (1.0, 0.85)],
                [(0.0, (0.0, 0.0, 0.0)), (1.0, (0.8, 0.3, 0.6))], [0.0, 37.25, 99999.9],
                [(70.0, 16 / 9), (110.0, 4 / 3)]):
            tan_half = float(np.float32(math.tan(math.radians(fov * 0.5))))
            sun = (-math.sin(sun_angle), math.cos(sun_angle), 0.0)
            day = (sun_angle % (2 * math.pi)) / (2 * math.pi)
            sky_color = (0.47, 0.65, 1.0)
            uniforms = [("uTime", "float", time), ("uSkyColor", "vec3", sky_color),
                        ("uCameraForward", "vec3", forward), ("uCameraLeft", "vec3", left),
                        ("uCameraUp", "vec3", up), ("uSunDirection", "vec3", sun),
                        ("uTanHalfFov", "float", tan_half), ("uAspect", "float", aspect),
                        ("uDayTime", "float", day), ("uRain", "float", rain), ("uThunder", "float", thunder),
                        ("uFogColor", "vec3", fog), ("uFogStrength", "float", fog_strength)]
            for uniform, kind, value in uniforms:
                if uniform in ref:
                    ref[uniform].value = tuple(float(v) for v in value) if kind == "vec3" else float(value)
            block = CTX.buffer(std140([(kind, value) for _, kind, value in uniforms]))
            block.bind_to_uniform_block(0)
            a, b = draw(ref), draw(ours)
            total += 1
            if not np.array_equal(a.view("u4"), b.view("u4")):
                differing += 1
                print(f"DIFF {name} sun={sun_angle} rain={rain} thunder={thunder} fog={fog_strength} time={time} fov={fov}: "
                      f"{int(np.count_nonzero(a != b))} values, max {float(np.max(np.abs(a - b)))}")
    print(f"{total} cases, {differing} differing")
    print("ALL IDENTICAL" if differing == 0 else "DIFFERENCES FOUND")
    return 0 if differing == 0 else 1


if __name__ == "__main__":
    sys.exit(main())
