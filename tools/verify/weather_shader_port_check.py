#!/usr/bin/env python3
"""Runs the reference's weather shaders (Pulse 2.0 for 26.3, reversed depth) and the client's (usual depth) on one driver, offscreen
(moderngl, EGL), on the same synthetic world, and compares what they draw (ADR-0369).

The world: a lit ground with a wall, a pillar and a roofed hut, a column map of it, a noise atlas, a track map of footprints. It is
seen from one camera. The reference gets the depth as 1 - d (reversed) and the view-projection of a reversed projection; the client's
files get the usual depth and projection; the column map is two float channels for the reference and the client's RGBA8 packing for
the client; the track maps are floats for the reference and their four bytes for the client. Everything else is the same: the same
uniform blocks, spelled as the shaders spell them, filled by the same numbers. Cases cover rain, storm, snow with footprints, the
blizzard, Halloween and autumn, so every branch of the four fragment shaders runs.

    python3 tools/verify/weather_shader_port_check.py REFERENCE_ASSETS_PULSE_DIR CLIENT_SHADER_DIR

REFERENCE_ASSETS_PULSE_DIR is the snapshot's assets/pulse (shaders/core and shaders/include below it), CLIENT_SHADER_DIR the client's
assets/kuruma/shaders/core. First the client's files are checked to be the reference's text with the listed edits only
(weather_shader_port.py), then the images are compared. Prints one line per case and a verdict.
"""
import math
import os
import re
import struct
import subprocess
import sys
from pathlib import Path

import moderngl
import numpy as np

W, H = (int(v) for v in os.environ.get("KV_SIZE", "320x180").split("x"))
SCALE, FOG_DOWN = 2, 4
HERE = Path(__file__).resolve().parent
REFERENCE_ROOT = Path(sys.argv[1])
CLIENT = Path(sys.argv[2])
CORE = REFERENCE_ROOT / "shaders" / "core"
INCLUDE = REFERENCE_ROOT / "shaders" / "include"
CTX = moderngl.create_standalone_context(backend="egl")
VERTEX_REFERENCE = """#version 330
#extension GL_ARB_separate_shader_objects : require
layout(location = 0) out vec2 texCoord;
void main() {
    vec2 c = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    texCoord = c;
    gl_Position = vec4(c * 2.0 - 1.0, 0.0, 1.0);
}
"""
VERTEX = """#version 330
out vec2 texCoord;
void main() {
    vec2 c = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    texCoord = c;
    gl_Position = vec4(c * 2.0 - 1.0, 0.0, 1.0);
}
"""
NEAR, FAR = 0.05, 256.0
CAM = np.array([2.3, 66.4, 1.7])
YAW, PITCH = math.radians(20.0), math.radians(-14.0)


# ---------------------------------------------------------------- std140 from the shader's own block
def block_layout(source, name):
    m = re.search(r"uniform\s+" + name + r"\s*\{", source)
    end = source.index("}", m.end())
    at, offsets = 0, {}
    for line in source[m.end():end].split("\n"):
        mm = re.match(r"\s*(float|int|vec2|vec3|vec4|ivec2|ivec3|ivec4|mat4)\s+(\w+)(?:\[(\d+)\])?\s*;", line.split("//")[0])
        if not mm:
            continue
        t, n, c = mm.group(1), mm.group(2), int(mm.group(3) or 1)
        align = {"float": 4, "int": 4, "vec2": 8, "ivec2": 8}.get(t, 16)
        size = {"float": 4, "int": 4, "vec2": 8, "ivec2": 8, "vec3": 12, "ivec3": 12, "vec4": 16, "ivec4": 16, "mat4": 64}[t]
        if c > 1:
            align, size = 16, (size + 15) // 16 * 16
        at = (at + align - 1) // align * align
        offsets[n] = (at, t, size)
        at += size * c
    return offsets, (at + 15) // 16 * 16


ALIASES = {"Rain": "Downpour", "RainLight": "DownpourLight"}      # the client's names of the reference's uniform members (ADR-0369)


def pack(source, name, values):
    offsets, size = block_layout(source, name)
    data = bytearray(size)
    for key, value in values.items():
        at, t, stride = offsets[key if key in offsets else ALIASES[key]]
        if t == "mat4":
            data[at:at + 64] = np.asarray(value, dtype="<f4").T.tobytes()  # column-major
        elif t in ("int", "ivec2", "ivec3", "ivec4"):
            vals = np.atleast_1d(np.asarray(value, dtype="<i4"))
            data[at:at + 4 * len(vals)] = vals.tobytes()
        elif isinstance(value, list) and value and isinstance(value[0], (list, tuple, np.ndarray)):
            for i, row in enumerate(value):
                r = np.asarray(row, dtype="<f4")
                data[at + 16 * i:at + 16 * i + 4 * len(r)] = r.tobytes()
        else:
            vals = np.atleast_1d(np.asarray(value, dtype="<f4"))
            data[at:at + 4 * len(vals)] = vals.tobytes()
    return bytes(data)


# ---------------------------------------------------------------- the world
def matrices():
    cy, sy, cp, sp = math.cos(YAW), math.sin(YAW), math.cos(PITCH), math.sin(PITCH)
    forward = np.array([-sy * cp, sp, cy * cp])
    right = np.cross(forward, [0, 1, 0]); right /= np.linalg.norm(right)
    up = np.cross(right, forward)
    view = np.eye(4)
    view[0, :3], view[1, :3], view[2, :3] = right, up, -forward
    f = 1.0 / math.tan(math.radians(35.0))
    proj = np.zeros((4, 4))
    proj[0, 0], proj[1, 1] = f / (W / H), f
    proj[2, 2] = (FAR + NEAR) / (NEAR - FAR)
    proj[2, 3] = 2 * FAR * NEAR / (NEAR - FAR)
    proj[3, 2] = -1
    return view, proj, forward, right, up


BOXES = [  # min xyz, max xyz (world), kind: 0 stone wall, 1 roof slab of the hut
    ((6, 64, 4), (7, 68, 12), 0), ((-6, 64, 8), (-4, 72, 10), 0),
    ((-2, 69, 14), (6, 70, 22), 1), ((-2, 64, 14), (-1, 69, 22), 0), ((5, 64, 14), (6, 69, 22), 0),
]


def render_world(view, proj, forward, right, up):
    ys, xs = np.mgrid[0:H, 0:W]
    ndc_x = (xs + 0.5) / W * 2 - 1
    ndc_y = (ys + 0.5) / H * 2 - 1
    f = proj[1, 1]
    dirs = forward[None, None] + right[None, None] * (ndc_x[..., None] * (H / W) / f * (W / H) * 1.0)[..., :1] \
        + up[None, None] * (ndc_y[..., None] / f)
    dirs = forward[None, None] + right[None, None] * (ndc_x[..., None] / proj[0, 0]) + up[None, None] * (ndc_y[..., None] / proj[1, 1])
    best = np.full((H, W), np.inf)
    kind = np.full((H, W), -1, dtype=int)
    hit_y = np.zeros((H, W))
    pos = np.zeros((H, W, 3))
    with np.errstate(divide="ignore", invalid="ignore"):
        t = (64.0 - CAM[1]) / dirs[..., 1]
        ok = (t > 0) & (t < 400)
        best[ok], kind[ok] = t[ok], 9
        for lo, hi, k in BOXES:
            lo, hi = np.array(lo, float), np.array(hi, float)
            t0 = (lo - CAM) / dirs
            t1 = (hi - CAM) / dirs
            tn = np.minimum(t0, t1).max(axis=-1)
            tf = np.maximum(t0, t1).min(axis=-1)
            ok = (tn < tf) & (tn > 0) & (tn < best)
            best[ok], kind[ok] = tn[ok], k
    ray = np.where(np.isfinite(best), best, 0.0)
    point = CAM[None, None] + dirs * ray[..., None]
    zview = ray * (dirs @ forward)
    z_ndc = (FAR + NEAR) / (FAR - NEAR) - 2 * FAR * NEAR / ((FAR - NEAR) * np.maximum(zview, 1e-6))
    depth = np.where(kind >= 0, (z_ndc + 1) / 2, 1.0)
    # colour: a checker ground, grey walls, a sky gradient
    check = (np.floor(point[..., 0] * 2) + np.floor(point[..., 2] * 2)) % 2
    ground = np.stack([0.25 + 0.1 * check, 0.42 + 0.1 * check, 0.2 + 0.05 * check], axis=-1)
    wall = np.stack([0.5 + 0.05 * check, 0.5 + 0.05 * check, 0.52 + 0.05 * check], axis=-1)
    roof = np.stack([0.4, 0.28, 0.16], axis=-1) * np.ones((H, W, 3))
    sky_t = np.clip(dirs[..., 1] * 1.5, 0, 1)[..., None]
    sky = (1 - sky_t) * np.array([0.7, 0.8, 0.95]) + sky_t * np.array([0.35, 0.55, 0.9])
    color = np.where((kind == 9)[..., None], ground, np.where((kind == 0)[..., None], wall, np.where((kind == 1)[..., None], roof, sky)))
    terrain = np.where(kind == 0, depth, np.where(kind == 9, depth, 1.0))   # the roof is a "block entity": not in the terrain pass
    return color.astype("<f4"), depth.astype("<f4"), terrain.astype("<f4")


def column_map():
    top = np.full((256, 256), 64.0)
    flags = np.full((256, 256), 16.0)
    known = np.ones((256, 256), bool)
    for lo, hi, k in BOXES:
        for x in range(int(lo[0]), int(hi[0])):
            for z in range(int(lo[2]), int(hi[2])):
                top[z & 255, x & 255] = hi[1]
                flags[z & 255, x & 255] = 4.0 if k == 1 and (x + z) % 3 == 0 else 0.0
    top[0:3, 0:3] = 63.5     # a step
    flags[0:3, 0:3] = 64.0
    known[100:140, 100:140] = False
    return top, flags, known


def noise_atlas():
    rng = np.random.default_rng(7)
    grid = rng.random((4, 8, 8, 8, 2))
    vol = np.zeros((64, 64, 64, 2))
    coords = np.arange(64) / 64.0
    for octave, cells in enumerate((4, 8, 8, 8)):
        g = grid[octave][:cells, :cells, :cells] if cells < 8 else grid[octave]
        f = coords * cells
        i0 = np.floor(f).astype(int) % cells
        i1 = (i0 + 1) % cells
        w = f - np.floor(f)
        w = w * w * (3 - 2 * w)
        for ch in range(2):
            a = g[..., ch]
            x = a[i0][:, None, None, :, :] if False else None
        # separable trilinear periodic interpolation
        for ch in range(2):
            a = g[..., ch]
            a = a[i0] * (1 - w)[:, None, None] + a[i1] * w[:, None, None]
            a = a[:, i0] * (1 - w)[None, :, None] + a[:, i1] * w[None, :, None]
            a = a[:, :, i0] * (1 - w)[None, None, :] + a[:, :, i1] * w[None, None, :]
            vol[..., ch] += a / (2 ** octave)
    vol = vol / vol.max(axis=(0, 1, 2), keepdims=True)
    vol[..., 0] = 0.46 + (vol[..., 0] - vol[..., 0].mean()) * 0.5
    vol[..., 1] = 0.475 + (vol[..., 1] - vol[..., 1].mean()) * 0.5
    vol = np.clip(vol, 0, 1)
    atlas = np.zeros((528, 528, 4), dtype=np.uint8)
    atlas[..., 3] = 255
    b = (np.round(vol * 255)).astype(np.uint8)
    for z in range(64):
        ox, oy = (z % 8) * 66, (z // 8) * 66
        for v in range(66):
            for u in range(66):
                pass
        idx = (np.arange(66) - 1) % 64
        tile = b[z][np.ix_(idx, idx)]       # [y, x, ch]
        atlas[oy:oy + 66, ox:ox + 66, 0] = tile[..., 0]
        atlas[oy:oy + 66, ox:ox + 66, 1] = tile[..., 1]
    return atlas


def track_maps():
    tracks = np.zeros((1024, 1024), dtype="<f4")
    coarse = np.zeros((64, 64), dtype="<f4")
    rng = np.random.default_rng(3)
    for _ in range(150):
        x, z = rng.integers(0, 64 * 16 // 4), rng.integers(0, 64 * 16 // 4)
        x, z = x + 0, z + 0
        tracks[z:z + 4, x:x + 3] = 120.0 * (1 if rng.random() < 0.8 else -1)
        coarse[z // 16, x // 16] = 130.0
    return tracks, coarse


# ---------------------------------------------------------------- GL helpers
def tex(data, comps, dtype="f4", size=None, linear=False):
    arr = np.ascontiguousarray(data)
    t = CTX.texture((arr.shape[1], arr.shape[0]) if size is None else size, comps, arr.tobytes(), dtype=dtype)
    t.filter = (moderngl.LINEAR, moderngl.LINEAR) if linear else (moderngl.NEAREST, moderngl.NEAREST)
    t.repeat_x = t.repeat_y = False
    return t


def target(w, h):
    t = CTX.texture((w, h), 4, dtype="f4")
    t.filter = (moderngl.NEAREST, moderngl.NEAREST)
    return t, CTX.framebuffer([t])


def reference_source(name):
    text = (CORE / name).read_text(encoding="utf-8")
    for inc in ("depth.glsl", "pulse_noise3d.glsl"):
        text = text.replace(f"#include <pulse:{inc}>", (INCLUDE / inc).read_text(encoding="utf-8"))
    return text


_PROGRAMS = {}


def program(source):
    """One compiled program per source: compiling the scene shader costs seconds and memory on the software renderer."""
    prog = _PROGRAMS.get(source)
    if prog is None:
        vertex = VERTEX_REFERENCE if "GL_ARB_separate_shader_objects" in source else VERTEX
        prog = _PROGRAMS[source] = (CTX.program(vertex_shader=vertex, fragment_shader=source), None)
    return prog[0]


def run(source, block_name, block_bytes, samplers, out_size, as_texture=False):
    """Draws one full-screen pass; returns the float RGBA image, or the texture itself with as_texture (the caller releases it)."""
    prog = program(source)
    buf = CTX.buffer(block_bytes)
    prog[block_name].binding = 0
    buf.bind_to_uniform_block(0)
    for unit, (name, texture) in enumerate(samplers.items()):
        if name in prog:
            prog[name].value = unit
        texture.use(unit)
    expected = block_layout(source, block_name)[1]
    if prog[block_name].size != expected:
        print(f"BLOCK SIZE {block_name}: driver {prog[block_name].size}, layout {expected}")
    out, fbo = target(*out_size)
    fbo.use()
    CTX.viewport = (0, 0, *out_size)
    CTX.clear(0, 0, 0, 0)
    vao = CTX.vertex_array(prog, [])
    vao.render(moderngl.TRIANGLES, vertices=3)
    CTX.finish()
    vao.release()
    fbo.release()
    buf.release()
    if as_texture:
        return out
    image = np.frombuffer(out.read(), dtype="<f4").reshape(out_size[1], out_size[0], 4).copy()
    out.release()
    return image


DUMP = os.environ.get("KV_DUMP")


def dump(label, a, b):
    if not DUMP:
        return
    from PIL import Image
    Path(DUMP).mkdir(parents=True, exist_ok=True)
    safe = re.sub(r"[^a-z0-9]+", "_", label.lower())
    for tag, img in (("ref", a), ("cli", b)):
        Image.fromarray((np.nan_to_num(np.clip(img[..., :3], 0, 1)) * 255).astype(np.uint8)[::-1]).save(f"{DUMP}/{safe}_{tag}.png")


def compare(label, a, b, gate, channels=3):
    dump(label, a, b)
    d = np.abs(a[..., :channels] - b[..., :channels])
    levels = d * 255.0
    over = int((levels.max(axis=-1) > 1.0).sum())
    line = f"{label:34s} max {levels.max():8.3f}/255  mean {levels.mean():7.4f}  pixels >1: {over:6d} of {a.shape[0] * a.shape[1]}"
    live = float((np.abs(a[..., :channels]).max(axis=-1) > 1e-4).mean())
    line += f"  lit {live * 100:5.1f}%"
    verdict = levels.max() <= gate[0] and over <= gate[1] * a.shape[0] * a.shape[1]
    print(line, "ok" if verdict else "OUTSIDE (gate %.1f levels, %.2f%% pixels)" % (gate[0], gate[1] * 100))
    return verdict, levels


# ---------------------------------------------------------------- cases
def base_scene_values():
    return dict(Time=37.25, DeckScroll=[3.1, 7.2], Rain=0, Wet=0, Snow=0, Cover=0, Storm=0, Blizzard=0, Spooky=0, Autumn=0, AutumnSky=0,
                Foliage=0, Litter=0, AutumnGlow=0, Surface=1, AutumnDeck=[0.4, 0.9], AutumnCover=0, CloudHeight=180,
                SunLight=[0.9, 0.75, 0.5], FogScale=1, Puddles=1, Reflections=1, Clouds=1, Indoor=0, SkyColor=[0.45, 0.55, 0.7],
                FogColor=[0.7, 0.75, 0.82], SunDir=[-0.3, 0.8, 0.2], MoonDir=[0.3, -0.8, -0.2], Daylight=1, SkyLight=1, Flash=0,
                FlashPos=[40, 90, 60], FlashColor=[0.72, 0.8, 1.0], FlashDeck=[0.3, 0.2], Wisps=[], WispTints=[], WispCount=0,
                Splashes=[], SplashCount=0, Wind=[3.0, 1.0], TrackMin=[0, 0], TrackDepth=0.12, Footprints=0, TrackClock=100.0,
                TrackFill=60.0, Masked=1)


CASES = {
    "rain": dict(Rain=1, Wet=0.85, Splashes=[[1.0, -2.4, 3.0, 0.3], [-2.0, -2.4, 2.0, 0.9]], SplashCount=2),
    "storm": dict(Rain=1, Storm=1, Wet=1, Flash=0.8, SkyColor=[0.25, 0.3, 0.38], FogColor=[0.35, 0.38, 0.44], SkyLight=0.7),
    "snow": dict(Snow=1, Cover=0.9, Footprints=1, SkyColor=[0.6, 0.65, 0.72], FogColor=[0.7, 0.74, 0.8], Wind=[2.0, 0.5]),
    "thin snow": dict(Snow=1, Cover=0.25, Footprints=1, Wind=[2.0, 0.5]),
    "blizzard": dict(Snow=1, Blizzard=1, Cover=1, Wind=[9.0, 4.0], SkyLight=0.8, Daylight=0.6),
    "night rain": dict(Rain=1, Wet=1, Daylight=0, SkyLight=0.2, SkyColor=[0.01, 0.01, 0.03], FogColor=[0.02, 0.02, 0.04],
                       SunDir=[0.3, -0.8, 0.0], MoonDir=[-0.3, 0.8, 0.0]),
    "halloween": dict(Spooky=1, Wisps=[[3, -1.5, 5, 1.0], [-2, -1.8, 7, 0.8]], WispTints=[[1, 0.5, 0.2, 0], [0.6, 0.3, 1.0, 0]],
                      WispCount=2, Daylight=0.4, SkyLight=0.5),
    "autumn": dict(Autumn=1, AutumnSky=1, Foliage=1, Litter=1, AutumnGlow=1, AutumnCover=0.5, CloudHeight=180,
                   AutumnDeck=[0.6, 1.2], Wet=0.0),
    # the light tone of autumn (ADR-0449): the scene pass keeps no face light and no warm sky (AutumnGlow 0), the post pass
    # tones the frame by brightness (AutumnLite 1, AutumnLight is how much the sun is up)
    "autumn lite": dict(Autumn=1, AutumnSky=1, Foliage=1, Litter=1, AutumnGlow=0, AutumnCover=0.5, CloudHeight=180,
                        AutumnDeck=[0.6, 1.2], Wet=0.0),
    "indoor rain": dict(Rain=1, Wet=1, Indoor=1),
}


# autumn with no paint, no litter and no face light: the scene pass has nothing to change, so the client may skip the surface work
# (ADR-0450); main() compares Surface = 1 with Surface = 0 on it
BARE_AUTUMN = dict(Autumn=1, AutumnSky=1, Foliage=0, Litter=0, AutumnGlow=0, AutumnCover=0.5, CloudHeight=180,
                   AutumnDeck=[0.6, 1.2], Wet=0.0)

# what only the post pass reads, by case (the scene's block has no such members)
POST_ONLY = {"autumn lite": dict(AutumnLite=1.0, AutumnLight=0.8)}


def volume_values(scene, passnumber, scale, inv_view_proj, cam_block, cam_frac, cam_wrap, hmin):
    rain, snow = scene.get("Rain", 0), scene.get("Snow", 0)
    values = dict(InvViewProj=inv_view_proj, CamBlock=cam_block, CamFrac=cam_frac, CamWrap=cam_wrap, HeightMin=hmin, Scale=scale,
                  Pass=passnumber, Time=scene["Time"], PixelAngle=2 * math.atan(math.tan(math.radians(35)) / (H / 2)) / 1.0,
                  LayerCell=[[1.5, 2.6, 1.5, 0.42], [1.2, 1.2, 1.2, 0.30], [1, 1, 1, 0], [1, 1, 1, 0]],
                  LayerOrigin=[[12.3, 40.1, 7.7, 26], [3.3, 9.9, 4.4, 22], [0, 0, 0, 1], [0, 0, 0, 1]],
                  LayerVel=[[1.4, -13, 0.5, 0.014], [2.0, -1.35, 0.8, 0.028], [0, 0, 0, 0], [0, 0, 0, 0]],
                  LayerShape=[[0.05, 0, 0.55, rain], [0.07, 0.3, 0.9, snow], [0, 0, 0, 0], [0, 0, 0, 0]],
                  RainLight=[0.75, 0.8, 0.9], SnowLight=[0.85, 0.9, 1.0], EmberColor=[1, 0.45, 0.12], Flash=scene["Flash"],
                  FlashColor=scene["FlashColor"], Spooky=scene["Spooky"], Blizzard=scene["Blizzard"], Cover=scene["Cover"],
                  FogScale=1, Daylight=scene["Daylight"], Wind=scene["Wind"], Sweep=[100.5, 40.25], AutumnSky=scene["AutumnSky"],
                  Shafts=1.0 if scene["AutumnSky"] > 0 else 0.0, AutumnDeck=scene["AutumnDeck"], AutumnCover=scene["AutumnCover"],
                  CloudHeight=scene["CloudHeight"], SunDir=scene["SunDir"], SunLight=scene["SunLight"], AirLight=[0.5, 0.55, 0.65],
                  Wisps=scene["Wisps"], WispTints=scene["WispTints"], WispCount=scene["WispCount"])
    return values


def main():
    # 1. the client's files are the reference's text with the listed edits only
    port = HERE / "weather_shader_port.py"
    verdict = subprocess.run([sys.executable, str(port), str(CORE), str(CLIENT)], capture_output=True, text=True)
    print(verdict.stdout.strip())
    if verdict.returncode != 0:
        print("THE CLIENT'S FILES ARE NOT THE REFERENCE'S TEXT WITH THE LISTED EDITS")
        sys.exit(1)

    view, proj, forward, right, up = matrices()
    flip = np.diag([1.0, 1.0, -1.0, 1.0])
    vp_std = proj @ view
    vp_rev = flip @ proj @ view
    inv_std, inv_rev = np.linalg.inv(vp_std), np.linalg.inv(vp_rev)
    # the shaders work relative to the camera: `view` has no translation, so these already map "world relative to the camera" to clip
    inv_std_rel, inv_rev_rel = inv_std, inv_rev
    vp_std_rel, vp_rev_rel = vp_std, vp_rev
    color, depth_std, terrain_std = render_world(view, proj, forward, right, up)
    depth_rev, terrain_rev = (1.0 - depth_std).astype("<f4"), (1.0 - terrain_std).astype("<f4")
    top, flags, known = column_map()
    # the reference: R, G floats (UNKNOWN for a column outside what is known); the client: R, G the height code, B the flags
    ref_heights = np.zeros((256, 256, 2), dtype="<f4")
    ref_heights[..., 0] = np.where(known, top, -20000.0)
    ref_heights[..., 1] = np.where(known, flags, 0.0)
    code = np.where(known, np.clip(np.round((top + 256.0) * 64.0), 1, 65535), 0).astype(np.uint32)
    cli_heights = np.zeros((256, 256, 4), dtype=np.uint8)
    cli_heights[..., 0], cli_heights[..., 1] = code >> 8, code & 255
    cli_heights[..., 2] = np.where(known, flags, 0).astype(np.uint8)
    cli_heights[..., 3] = 255
    atlas = noise_atlas()
    atlas_ref = atlas[..., :2].copy()
    tracks, coarse = track_maps()
    ref_tracks = tracks.reshape(1024, 1024, 1)
    cli_tracks = np.frombuffer(tracks.tobytes(), dtype=np.uint8).reshape(1024, 1024, 4)
    ref_coarse = coarse.reshape(64, 64, 1)
    cli_coarse = np.frombuffer(coarse.tobytes(), dtype=np.uint8).reshape(64, 64, 4)

    cam_block = [int(math.floor(c)) for c in CAM]
    cam_frac = [float(c - math.floor(c)) for c in CAM]
    cam_wrap = [float(c % 2048.0) for c in CAM]
    hmin = [-100, -100]

    color_tex = tex(np.concatenate([color, np.ones((H, W, 1), dtype="<f4")], axis=-1), 4)
    ref_samplers_common = dict(SceneColor=color_tex)
    ok_all = True
    ref_scene = {n: reference_source(n) for n in ("weather_scene.fsh", "weather_volume.fsh", "weather_merge.fsh", "weather_post.fsh")}
    cli_scene = {n: (CLIENT / n).read_text(encoding="utf-8") for n in ref_scene}
    ref_depth_tex, ref_terrain_tex = tex(depth_rev.reshape(H, W, 1), 1), tex(terrain_rev.reshape(H, W, 1), 1)
    cli_depth_tex, cli_terrain_tex = tex(depth_std.reshape(H, W, 1), 1), tex(terrain_std.reshape(H, W, 1), 1)
    if os.environ.get("KV_CONTROL"):      # a deliberate error: the client's files get the reference's reversed depth. The run must fail.
        cli_depth_tex, cli_terrain_tex = ref_depth_tex, ref_terrain_tex
    ref_h_tex, cli_h_tex = tex(ref_heights, 2), tex(cli_heights, 4, dtype="f1")
    ref_h_tex = tex(ref_heights, 2)
    cli_h_tex = CTX.texture((256, 256), 4, cli_heights.tobytes(), dtype="f1")
    cli_h_tex.filter = (moderngl.NEAREST, moderngl.NEAREST)
    noise_ref = CTX.texture((528, 528), 2, atlas_ref.tobytes(), dtype="f1")
    noise_cli = CTX.texture((528, 528), 4, atlas.tobytes(), dtype="f1")
    for t in (noise_ref, noise_cli):
        t.filter = (moderngl.LINEAR, moderngl.LINEAR)
        t.repeat_x = t.repeat_y = False
    ref_tr, cli_tr = tex(ref_tracks, 1), CTX.texture((1024, 1024), 4, cli_tracks.tobytes(), dtype="f1")
    ref_co, cli_co = tex(ref_coarse, 1), CTX.texture((64, 64), 4, cli_coarse.tobytes(), dtype="f1")
    for t in (cli_tr, cli_co):
        t.filter = (moderngl.NEAREST, moderngl.NEAREST)
    lightmap = tex(np.tile(np.array([0.9, 0.92, 1.0, 1.0], dtype="<f4"), (16, 16, 1)), 4)

    for name, extra in CASES.items():
        scene = base_scene_values()
        scene.update(extra)
        scene.update(ViewProj=None)
        common = dict(CamBlock=cam_block, CamFrac=cam_frac, CamWrap=cam_wrap, HeightMin=hmin)
        sv_ref = dict(scene, **common, ViewProj=vp_rev_rel, InvViewProj=inv_rev_rel)
        sv_cli = dict(scene, **common, ViewProj=vp_std_rel, InvViewProj=inv_std_rel)
        out_ref = run(ref_scene["weather_scene.fsh"], "WeatherScene", pack(ref_scene["weather_scene.fsh"], "WeatherScene", sv_ref),
                      dict(SceneColor=color_tex, SceneDepth=ref_depth_tex, TerrainDepth=ref_terrain_tex, Heights=ref_h_tex,
                           Tracks=ref_tr, TrackCoarse=ref_co, NoiseAtlas=noise_ref), (W, H))
        out_cli = run(cli_scene["weather_scene.fsh"], "WeatherScene", pack(cli_scene["weather_scene.fsh"], "WeatherScene", sv_cli),
                      dict(SceneColor=color_tex, SceneDepth=cli_depth_tex, TerrainDepth=cli_terrain_tex, Heights=cli_h_tex,
                           Tracks=cli_tr, TrackCoarse=cli_co, NoiseAtlas=noise_cli), (W, H))
        ok, _ = compare(f"scene / {name}", out_ref, out_cli, GATE_SCENE)
        ok_all &= ok
        if name in ("rain", "storm", "snow", "blizzard", "halloween", "autumn", "autumn lite", "night rain"):
            vols = {}
            for passnumber, scale in ((0, SCALE), (1, FOG_DOWN)):
                size = (W // scale, H // scale)
                vr = volume_values(scene, passnumber, scale, inv_rev_rel, cam_block, cam_frac, cam_wrap, hmin)
                vc = volume_values(scene, passnumber, scale, inv_std_rel, cam_block, cam_frac, cam_wrap, hmin)
                a = run(ref_scene["weather_volume.fsh"], "WeatherVolume", pack(ref_scene["weather_volume.fsh"], "WeatherVolume", vr),
                        dict(SceneDepth=ref_depth_tex, Heights=ref_h_tex, Lightmap=lightmap, NoiseAtlas=noise_ref), size)
                b = run(cli_scene["weather_volume.fsh"], "WeatherVolume", pack(cli_scene["weather_volume.fsh"], "WeatherVolume", vc),
                        dict(SceneDepth=cli_depth_tex, Heights=cli_h_tex, Lightmap=lightmap, NoiseAtlas=noise_cli), size)
                label = "particles" if passnumber == 0 else "haze"
                if passnumber == 1 and not (scene["Spooky"] > 0 or scene["Blizzard"] > 0 or scene["AutumnSky"] > 0):
                    continue
                ok, _ = compare(f"volume {label} / {name}", a, b, GATE_VOLUME, 4)
                ok_all &= ok
                vols[passnumber] = a
            if 0 in vols:
                mv = dict(InvViewProj=inv_rev_rel, Scale=SCALE, FogDown=FOG_DOWN, FogPass=1.0 if 1 in vols else 0.0, Rain=scene["Rain"])
                mc = dict(mv, InvViewProj=inv_std_rel)
                vol_tex = tex(vols[0], 4, linear=False)
                fog_tex = tex(vols.get(1, vols[0]), 4)
                a = run(ref_scene["weather_merge.fsh"], "WeatherMerge", pack(ref_scene["weather_merge.fsh"], "WeatherMerge", mv),
                        dict(SceneColor=color_tex, SceneDepth=ref_depth_tex, Volume=vol_tex, Fog=fog_tex), (W, H))
                b = run(cli_scene["weather_merge.fsh"], "WeatherMerge", pack(cli_scene["weather_merge.fsh"], "WeatherMerge", mc),
                        dict(SceneColor=color_tex, SceneDepth=cli_depth_tex, Volume=vol_tex, Fog=fog_tex), (W, H))
                ok, _ = compare(f"merge / {name}", a, b, GATE_SCENE)
                ok_all &= ok
        post = dict(Time=scene["Time"], Rain=scene["Rain"], Storm=scene["Storm"], Snow=scene["Snow"], Blizzard=scene["Blizzard"],
                    Spooky=scene["Spooky"], AutumnSky=scene["AutumnSky"], AutumnGlow=scene["AutumnGlow"],
                    AutumnLite=POST_ONLY.get(name, {}).get("AutumnLite", 0.0),
                    AutumnLight=POST_ONLY.get(name, {}).get("AutumnLight", 0.0), Flash=scene["Flash"], FlashColor=scene["FlashColor"], Lens=0.9 if scene["Rain"] > 0 else 0.0)
        a = run(ref_scene["weather_post.fsh"], "WeatherPost", pack(ref_scene["weather_post.fsh"], "WeatherPost", post),
                dict(SceneColor=tex(np.concatenate([color, np.ones((H, W, 1), dtype="<f4")], axis=-1), 4, linear=True)), (W, H))
        b = run(cli_scene["weather_post.fsh"], "WeatherPost", pack(cli_scene["weather_post.fsh"], "WeatherPost", post),
                dict(SceneColor=tex(np.concatenate([color, np.ones((H, W, 1), dtype="<f4")], axis=-1), 4, linear=True)), (W, H))
        ok, _ = compare(f"post / {name}", a, b, (0.01, 0.0))
        ok_all &= ok
    # the client may leave the surface work out when autumn has nothing to paint or light: the image must not change (ADR-0450)
    bare = base_scene_values()
    bare.update(BARE_AUTUMN)
    common = dict(CamBlock=cam_block, CamFrac=cam_frac, CamWrap=cam_wrap, HeightMin=hmin, ViewProj=vp_std_rel, InvViewProj=inv_std_rel)
    outs = []
    for surface in (1, 0):
        outs.append(run(cli_scene["weather_scene.fsh"], "WeatherScene",
                        pack(cli_scene["weather_scene.fsh"], "WeatherScene", dict(bare, Surface=surface, **common)),
                        dict(SceneColor=color_tex, SceneDepth=cli_depth_tex, TerrainDepth=cli_terrain_tex, Heights=cli_h_tex,
                             Tracks=cli_tr, TrackCoarse=cli_co, NoiseAtlas=noise_cli), (W, H)))
    ok, _ = compare("scene / bare autumn Surface 1 vs 0", outs[0], outs[1], (0.0, 0.0))
    ok_all &= ok
    print("SAME FORMULAS, WITHIN THE GATES" if ok_all else "SOME CASE IS OUTSIDE ITS GATE")
    sys.exit(0 if ok_all else 1)


# Gates: at most one level of 255 on any pixel, no pixel beyond it. The runs so far give exactly 0.000: with this world (near 0.05,
# far 256) the usual and the reversed depth round to the same normals; ADR-0369 keeps the note about the 3e-7 planarity test, which
# is the one place where the rounding of 1 - d could show on a far, grazing surface.
GATE_SCENE = (1.0, 0.0)
GATE_VOLUME = (1.0, 0.0)


if __name__ == "__main__":
    main()
