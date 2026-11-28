#!/usr/bin/env python3
"""Compares the client's player glow with the program restored from the reference strings (ADR-0210).

Three checks, all on one driver (moderngl, EGL), drawn into float targets:

1. The glow program. The reference `glow` program is restored at run time from the DLL strings by
   strings_glsl.py (only the dropped top-level braces are put back) and drawn with plain uniforms;
   the client's player_glow.vsh/.fsh are drawn with the same values in their std140 block, over the
   same mask texture with the driver's own mip chain. Every channel of every pixel must be identical.
   Masks: noise, blobs and rectangles, coloured masks with alpha, the client's own binary visibility
   masks; sizes with and without power-of-two sides; tints and strengths from 0 to 3.
2. The mask pass. player_glow_mask.fsh against the same rule written in numpy: white where a player
   depth is below 1 and not behind the world depth (with the same epsilon), black elsewhere.
3. The mip chain. player_glow_down.fsh, applied level by level, against the driver's own
   glGenerateMipmap, per level, in 8-bit counts (a bilinear read at the texel centre is the box
   filter for even sizes; for odd sizes the driver and the pass differ by design, and the maximum is
   reported, not hidden).

    python3 -I tools/verify/player_glow_port_check.py STRINGS_FILE CLIENT_SHADER_DIR

Prints one line per case and ALL IDENTICAL for 1 and 2, or the first difference. Exit status 1 if
check 1 or 2 differ or the chain differs by more than 1 count on a power-of-two target.
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

sys.path.insert(0, str(Path(__file__).resolve().parent))
import strings_glsl  # noqa: E402

CTX = moderngl.create_standalone_context(backend="egl")
REFERENCE = strings_glsl.extract(sys.argv[1])
CLIENT = Path(sys.argv[2])
FAILURES = []
LEVELS = 7


def program(vertex, fragment):
    return CTX.program(vertex_shader=vertex, fragment_shader=fragment)


def client(name):
    return (CLIENT / name).read_text()


REF = program(REFERENCE["skyfx.vsh"], REFERENCE["glow.fsh"])
OURS = program(client("player_glow.vsh"), client("player_glow.fsh"))
MASK = program(client("player_glow.vsh"), client("player_glow_mask.fsh"))
DOWN = program(client("player_glow.vsh"), client("player_glow_down.fsh"))
UBO = CTX.buffer(reserve=16)
EMPTY = CTX.vertex_array(REF, [])  # gl_VertexID triangle, no attributes


def vao(prog):
    return CTX.vertex_array(prog, [])


def mip_texture(rgba8, size):
    w, h = size
    tex = CTX.texture((w, h), 4, rgba8.tobytes())
    tex.repeat_x = tex.repeat_y = False
    tex.build_mipmaps()
    tex.filter = (moderngl.LINEAR_MIPMAP_LINEAR, moderngl.LINEAR)
    return tex


def draw_glow(prog, mask, size, tint, strength, block):
    fbo = CTX.framebuffer(color_attachments=[CTX.texture(size, 4, dtype="f4")])
    fbo.use()
    fbo.clear(0.0, 0.0, 0.0, 0.0)
    mask.use(0)
    prog["mask"].value = 0
    if block:
        UBO.write(struct.pack("<3ff", *tint, strength))
        UBO.bind_to_uniform_block(0)
        prog["PlayerGlow"].binding = 0
    else:
        prog["tint"].value = tuple(tint)
        prog["strength"].value = strength
    vao(prog).render(moderngl.TRIANGLES, vertices=3)
    return np.frombuffer(fbo.read(components=4, dtype="f4"), dtype="f4").copy()


def masks(size, rng):
    w, h = size
    ys, xs = np.mgrid[0:h, 0:w]
    out = {}
    noise = rng.integers(0, 256, (h, w, 4), dtype=np.uint8)
    out["noise"] = noise
    coloured = rng.integers(0, 256, (h, w, 4), dtype=np.uint8)
    coloured[..., 3] = rng.integers(0, 256, (h, w))
    out["coloured-alpha"] = coloured
    blob = ((xs - w * 0.4) ** 2 + (ys - h * 0.5) ** 2 < (min(w, h) * 0.25) ** 2).astype(np.uint8) * 255
    visible = np.stack([blob, blob, blob, np.full_like(blob, 255)], axis=-1)
    out["blob-visibility"] = visible
    rect = np.zeros((h, w), dtype=np.uint8)
    rect[h // 4: h // 2, w // 3: w * 2 // 3] = 255
    rect[h * 2 // 3:, w // 8: w // 5] = 255
    out["rects-visibility"] = np.stack([rect, rect, rect, np.full_like(rect, 255)], axis=-1)
    out["empty"] = np.zeros((h, w, 4), dtype=np.uint8)
    full = np.full((h, w, 4), 255, dtype=np.uint8)
    out["full"] = full
    return out


def check_program(sizes, tints, strengths):
    rng = np.random.default_rng(210)
    cases = 0
    for size in sizes:
        for name, data in masks(size, rng).items():
            tex = mip_texture(data, size)
            for tint in tints:
                for strength in strengths:
                    cases += 1
                    a = draw_glow(REF, tex, size, tint, strength, block=False)
                    b = draw_glow(OURS, tex, size, tint, strength, block=True)
                    if not np.array_equal(a, b):
                        diff = np.abs(a - b)
                        FAILURES.append(f"glow {size} {name} tint={tint} strength={strength}: max {diff.max()}")
                        print(f"DIFF  glow {size} {name} tint={tint} strength={strength} max {diff.max():g}")
            tex.release()
        print(f"ok    glow program {size}: {len(masks(size, rng))} masks")
    return cases


def check_mask_pass():
    rng = np.random.default_rng(1021)
    cases = 0
    for size in ((160, 90), (97, 53), (1920 // 8, 1080 // 8)):
        w, h = size
        for variant in range(6):
            player = np.ones((h, w), dtype="f4")
            world = rng.random((h, w), dtype=np.float32)
            region = rng.random((h, w)) < 0.4
            if variant == 0:
                player[region] = world[region] * 0.5            # in front of the world
            elif variant == 1:
                player[region] = np.minimum(world[region] + 0.2, 0.99)  # behind the world
            elif variant == 2:
                player[region] = world[region]                  # exactly on it
            elif variant == 3:
                player[region] = np.minimum(world[region] + 0.0000009, 0.999)  # inside the epsilon
            elif variant == 4:
                player[region] = np.minimum(world[region] + 0.0000011, 0.999)  # just outside
            else:
                player[region] = rng.random(region.sum(), dtype=np.float32)
                world[: h // 2] = 1.0                           # sky above, walls below
            pt = CTX.texture(size, 1, player.tobytes(), dtype="f4")
            wt = CTX.texture(size, 1, world.tobytes(), dtype="f4")
            for t in (pt, wt):
                t.filter = (moderngl.NEAREST, moderngl.NEAREST)
            fbo = CTX.framebuffer(color_attachments=[CTX.texture(size, 4, dtype="f4")])
            fbo.use()
            pt.use(0)
            wt.use(1)
            MASK["PlayerDepth"].value = 0
            MASK["WorldDepth"].value = 1
            vao(MASK).render(moderngl.TRIANGLES, vertices=3)
            got = np.frombuffer(fbo.read(components=4, dtype="f4"), dtype="f4").reshape(h, w, 4)
            expect = ((player < 1.0) & (player <= world.astype("f4") + np.float32(0.000001))).astype("f4")
            cases += 1
            if not (np.array_equal(got[..., 0], expect) and np.array_equal(got[..., 1], expect)
                    and np.array_equal(got[..., 2], expect) and np.all(got[..., 3] == 1.0)):
                bad = np.count_nonzero(got[..., 0] != expect)
                FAILURES.append(f"mask {size} variant {variant}: {bad} pixels differ")
                print(f"DIFF  mask pass {size} variant {variant}: {bad} pixels")
            else:
                print(f"ok    mask pass {size} variant {variant}: {int(expect.sum())} visible of {w * h}")
    return cases


def level_size(size, level):
    return max(1, size[0] >> level), max(1, size[1] >> level)


def check_chain():
    rng = np.random.default_rng(7)
    for size in ((128, 128), (256, 144), (160, 90), (97, 53), (1920 // 4, 1080 // 4)):
        pow2 = all(s & (s - 1) == 0 for s in size)
        data = masks(size, rng)["rects-visibility"]
        data[..., :3] = np.where(rng.random(size[::-1] + (1,)) < 0.02, 255 - data[..., :3], data[..., :3])
        reference = mip_texture(data, size)
        level = CTX.texture(size, 4, data.tobytes())
        worst = []
        for n in range(1, LEVELS):
            dst = level_size(size, n)
            if min(level_size(size, n - 1)) == 1 and n > 1 and dst == level_size(size, n - 1):
                break
            target = CTX.texture(dst, 4)
            level.filter = (moderngl.LINEAR, moderngl.LINEAR)
            level.repeat_x = level.repeat_y = False
            fbo = CTX.framebuffer(color_attachments=[target])
            fbo.use()
            level.use(0)
            DOWN["Source"].value = 0
            vao(DOWN).render(moderngl.TRIANGLES, vertices=3)
            ours = np.frombuffer(target.read(), dtype=np.uint8).astype(int)
            theirs = np.frombuffer(reference.read(level=n), dtype=np.uint8).astype(int)
            worst.append(int(np.abs(ours - theirs).max()))
            level = target
        label = "power-of-two" if pow2 else "non-power-of-two"
        print(f"chain {size} ({label}): max difference per level, in 8-bit counts: {worst}")
        if pow2 and max(worst) > 1:
            FAILURES.append(f"chain {size}: {worst}")


cases = check_program(((160, 90), (97, 53), (256, 256), (33, 17), (1, 1)),
                      ((1.0, 1.0, 1.0), (0.2, 0.55, 1.0), (1.0, 0.0, 0.25)), (0.0, 0.35, 1.0, 3.0))
cases += check_mask_pass()
check_chain()
if FAILURES:
    print(f"FAILED {len(FAILURES)}:")
    for f in FAILURES:
        print("  " + f)
    sys.exit(1)
print(f"ALL IDENTICAL ({cases} cases)")
