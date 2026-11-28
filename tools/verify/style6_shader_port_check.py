#!/usr/bin/env python3
"""Compares the client's sixth-style hand and sky shaders with the reference's, pixel for pixel (ADR-0178, ADR-0179).

Each pair is compiled on one driver (moderngl, EGL) and drawn with the same inputs into float
targets; every channel of every pixel (cleared and discarded pixels included) must be identical.

* the hand silhouette vertex shader with the nebula, stars, cobweb, plasma, solid and mask
  fragments: two item quads with an atlas texture whose alpha crosses the 0.1 cut, tints and
  alphas, 16-bit times packed into the light coordinates (0, 1, 255, 256, 30000, 65535) and two
  target sizes (the patterns read gl_FragCoord);
* the hand outline pass: masks with shapes, edges and empty areas, colours and two sizes;
* the sky: all seven modes, five times (0 to 99 999.9), four camera orientations, two fields of
  view and aspect ratios;
* the black hole bloom passes (bright, down, up, composite): noise and gradient inputs.

    python3 tools/verify/style6_shader_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR VANILLA_CORE_DIR

REFERENCE_SHADER_DIR is the reference's assets/pulse/shaders, CLIENT_SHADER_DIR the client's
assets/kuruma/shaders/core, VANILLA_CORE_DIR the game's assets/minecraft/shaders/core (for
screenquad.vsh). Prints one line per case and ALL IDENTICAL, or the first difference.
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

HAND = [("core/hand_silhouette_nebula.fsh", "style6_hand_nebula.fsh"),
        ("core/hand_silhouette_starfield.fsh", "style6_hand_stars.fsh"),
        ("core/hand_silhouette_cobweb.fsh", "style6_hand_web.fsh"),
        ("core/hand_silhouette_plasma.fsh", "style6_hand_plasma.fsh"),
        ("core/hand_silhouette_solid.fsh", "style6_hand_solid.fsh"),
        ("core/hand_silhouette_mask.fsh", "style6_hand_mask.fsh")]


def compare(name, a, b):
    same = a.tobytes() == b.tobytes()
    if not same:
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


def atlas():
    rng = np.random.default_rng(7)
    pixels = rng.random((64, 64, 4), dtype=np.float32)
    pixels[..., 3] = np.where(rng.random((64, 64)) < 0.3, rng.random((64, 64)) * 0.1, pixels[..., 3])
    pixels[:8, :8, 3] = 0.0999
    pixels[8:16, :8, 3] = 0.1
    texture = CTX.texture((64, 64), 4, (pixels * 255).astype("u1").tobytes())
    texture.filter = (moderngl.NEAREST, moderngl.NEAREST)
    return texture


def hand_cases():
    sizes = [(480, 270), (640, 360)]
    times = [0, 1, 255, 256, 30000, 65535]
    tints = [((1.0, 1.0, 1.0, 0.5), "white"), ((0.95, 0.27, 0.53, 1.0), "accent"), ((0.1, 0.9, 0.4, 0.05), "faint")]
    vsh_ref = (REFERENCE / "core/hand_silhouette.vsh").read_text()
    vsh_new = (CLIENT / "style6_hand_silhouette.vsh").read_text()
    texture = atlas()
    for ref_name, new_name in HAND:
        ref = CTX.program(vertex_shader=vsh_ref, fragment_shader=(REFERENCE / ref_name).read_text())
        new = CTX.program(vertex_shader=vsh_new, fragment_shader=(CLIENT / new_name).read_text())
        for width, height in sizes:
            for time in times:
                for color, label in tints:
                    images = [hand_draw(prog, texture, width, height, time, color) for prog in (ref, new)]
                    compare(f"hand {new_name} {width}x{height} t={time} {label}", *images)


def hand_draw(prog, texture, width, height, time, color):
    transforms = np.zeros(40, dtype="f4")
    transforms[0:16] = np.eye(4, dtype="f4").flatten()
    transforms[16:20] = (1, 1, 1, 1)
    transforms[24:40] = np.eye(4, dtype="f4").flatten()
    keep = [ubo(prog, "DynamicTransforms", transforms.tobytes(), 1),
            ubo(prog, "Projection", np.eye(4, dtype="f4").tobytes(), 2)]
    light = (time & 255, time >> 8 & 255)
    rows = []
    for (x0, y0, x1, y1, u0, v0, u1, v1) in ((-0.9, -0.8, 0.3, 0.7, 0.0, 0.0, 1.0, 1.0),
                                              (0.1, -0.5, 0.95, 0.9, 0.25, 0.0, 0.75, 0.5)):
        for (x, y, u, v) in ((x0, y0, u0, v1), (x1, y0, u1, v1), (x1, y1, u1, v0), (x0, y1, u0, v0)):
            rows.append(struct.pack("3f4f2f2i2i3f", x, y, 0.25, *color, u, v, 0, 10, *light, 0.0, 0.0, 1.0))
    vbo = CTX.buffer(b"".join(rows))
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0, 4, 5, 6, 6, 7, 4], dtype="i4").tobytes())
    fmt = {"Position": "3f", "Color": "4f", "UV0": "2f", "UV1": "2i", "UV2": "2i", "Normal": "3f"}
    names = ("Position", "Color", "UV0", "UV1", "UV2", "Normal")
    # Attributes the driver optimised away are skipped with padding of the same size.
    parts = []
    used = []
    for name in names:
        size = {"3f": 12, "4f": 16, "2f": 8, "2i": 8}[fmt[name]]
        if name in prog:
            parts.append(fmt[name])
            used.append(name)
        else:
            parts.append(f"{size}x")
    vao = CTX.vertex_array(prog, [(vbo, " ".join(parts), *used)], ibo)
    fbo = target(width, height, (0.2, 0.3, 0.4, 0.6))
    texture.use(0)
    if "Sampler0" in prog:
        prog["Sampler0"].value = 0
    vao.render(moderngl.TRIANGLES)
    image = read(fbo, width, height)
    for buffer in keep + [vbo, ibo]:
        if buffer is not None:
            buffer.release()
    vao.release()
    fbo.release()
    return image


def screen_program(directory, name):
    return CTX.program(vertex_shader=(VANILLA / "screenquad.vsh").read_text(),
                       fragment_shader=(directory / name).read_text())


def screen_draw(prog, width, height, textures=(), blocks=()):
    keep = [ubo(prog, name, data, 3 + i) for i, (name, data) in enumerate(blocks)]
    for unit, (name, texture) in enumerate(textures):
        texture.use(unit)
        if name in prog:
            prog[name].value = unit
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


def float_texture(pixels, linear=True):
    height, width = pixels.shape[:2]
    texture = CTX.texture((width, height), 4, pixels.astype("f4").tobytes(), dtype="f4")
    texture.filter = (moderngl.LINEAR, moderngl.LINEAR) if linear else (moderngl.NEAREST, moderngl.NEAREST)
    texture.repeat_x = False
    texture.repeat_y = False
    return texture


def masks(width, height):
    y, x = np.mgrid[0:height, 0:width]
    disc = ((x - width * 0.6) ** 2 + (y - height * 0.45) ** 2 < (height * 0.3) ** 2).astype("f4")
    square = ((abs(x - width * 0.25) < width * 0.1) & (abs(y - height * 0.6) < height * 0.2)).astype("f4")
    soft = np.clip(1.0 - np.hypot(x - width * 0.8, y - height * 0.8) / (height * 0.15), 0, 1).astype("f4")
    out = []
    for alpha in (disc, np.maximum(disc, square), soft, np.zeros_like(disc)):
        pixels = np.zeros((height, width, 4), dtype="f4")
        pixels[..., 3] = alpha
        pixels[..., 0] = alpha
        out.append(pixels)
    return out


def outline_cases():
    ref = screen_program(REFERENCE, "post/hand_outline.fsh")
    new = screen_program(CLIENT, "style6_hand_outline.fsh")
    for width, height in ((480, 270), (320, 240)):
        for index, mask in enumerate(masks(width, height)):
            texture = float_texture(mask)
            for color in ((1.0, 1.0, 1.0), (0.9, 0.3, 0.55), (0.0, 0.6, 1.0)):
                params = struct.pack("8f", *color, 1.0, width, height, 0.0, 0.0)
                images = [screen_draw(prog, width, height, [("InSampler", texture)], [("OutlineParams", params)])
                          for prog in (ref, new)]
                compare(f"outline {width}x{height} mask {index} colour {color}", *images)
            texture.release()


def axes(yaw, pitch):
    cy, sy, cp, sp = math.cos(yaw), math.sin(yaw), math.cos(pitch), math.sin(pitch)
    forward = (-sy * cp, sp, -cy * cp)
    right = (cy, 0.0, -sy)
    up = (sy * sp, cp, cy * sp)
    return forward, right, up


def sky_cases():
    ref = screen_program(REFERENCE, "post/skybox.fsh")
    new = screen_program(CLIENT, "style6_sky.fsh")
    width, height = 192, 108
    views = [(0.0, 0.0), (1.1, 0.5), (-2.4, 1.2), (3.0, -0.2)]
    lenses = [(math.tan(math.radians(35)), 16 / 9), (math.tan(math.radians(55)), 4 / 3)]
    for mode in range(7):
        for time in (0.0, 1.5, 123.456, 4321.0, 99999.9):
            for view_index, (yaw, pitch) in enumerate(views):
                for lens_index, (tan_half, aspect) in enumerate(lenses):
                    forward, right, up = axes(yaw, pitch)
                    sky = struct.pack("16f", time, mode, tan_half, aspect, *forward, 0.0, *right, 0.0, *up, 0.0)
                    images = [screen_draw(prog, width, height, (), [("Sky", sky)]) for prog in (ref, new)]
                    compare(f"sky mode {mode} t={time} view {view_index} lens {lens_index}", *images)


def bloom_cases():
    rng = np.random.default_rng(11)
    width, height = 160, 96
    noise = rng.random((height, width, 4)).astype("f4") * 1.4
    y, x = np.mgrid[0:height, 0:width]
    gradient = np.stack([x / width, y / height, (x + y) / (width + height), np.ones_like(x)], axis=-1).astype("f4")
    small = rng.random((height // 2, width // 2, 4)).astype("f4")
    pairs = [("post/bh_bloom_bright.fsh", "style6_sky_bright.fsh"),
             ("post/bh_bloom_downsample.fsh", "style6_sky_down.fsh"),
             ("post/bh_bloom_upsample.fsh", "style6_sky_up.fsh"),
             ("post/bh_bloom_composite.fsh", "style6_sky_composite.fsh")]
    for ref_name, new_name in pairs:
        ref = screen_program(REFERENCE, ref_name)
        new = screen_program(CLIENT, new_name)
        for label, first, second in (("noise", noise, small), ("gradient", gradient, noise)):
            textures = [float_texture(first), float_texture(second)]
            bound = [("InSampler", textures[0]), ("BloomSampler", textures[1]), ("LowSampler", textures[1]),
                     ("HighSampler", textures[0])]
            used = []
            unit_names = set()
            for name, texture in bound:
                if name in ref and name not in unit_names:
                    used.append((name, texture))
                    unit_names.add(name)
            params = struct.pack("4f", 0.85, 0.0, 0.0, 0.0)
            images = [screen_draw(prog, width, height, used, [("Params", params)]) for prog in (ref, new)]
            compare(f"bloom {new_name} {label}", *images)
            for texture in textures:
                texture.release()


hand_cases()
outline_cases()
sky_cases()
bloom_cases()
if FAILURES:
    print(f"{len(FAILURES)} DIFFERENT")
    sys.exit(1)
print("ALL IDENTICAL")
