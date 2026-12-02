#!/usr/bin/env python3
"""Checks the culling of the style 8 hand outline (ADR-0390) and measures what it saves.

The outline fragment shader (style8_hand_outline.fsh) is the reference's text, byte for byte, and costs up to 96 to
128 samples of the trail buffer for every pixel of the screen, however far the pixel is from the hand. The client
skips the pixels the hand and its trail cannot reach, without touching that text:

  1. style8_hand_cull_reduce.fsh: one pixel of a target 1/8 the size says, per 8 x 8 block of the trail buffer,
     whether any pixel of the trail channel (red) and of the hand channel (green) is not zero.
  2. style8_hand_cull_grow.fsh, along x and along y: the hand channel is widened by as many blocks as the outline's
     furthest sample reaches (Style8HandFx.cullBlocks).
  3. style8_hand_cull_depth.fsh over the whole screen: depth 0.0 where nothing is near, 1.0 where something is, and as
     colour what the outline pass writes where it finds nothing (the scene, alpha 1).
  4. style8_hand_outline.fsh (with style8_screen_depth.vsh) over the whole screen, depth test "less": it runs only
     where the depth is 1.0.

This script runs the whole chain the way the Java drives it and compares its image with the plain outline pass,
every pixel and channel, as the raw bits of a 32-bit float target and as bytes of an 8-bit target (there against the
same four passes with nothing culled: the software rasteriser used here rounds one value on the edge between two bytes
differently in a pipeline with a depth test than in one without, with or without any culling); the target starts as
noise, so a pixel nothing wrote would show. The hands are a blob, a one-pixel line, single pixels (in
corners, on block edges, at the exact reach), one at the screen's edge and none; every look and trail; 640 x 360 and
the odd 601 x 347. Then it measures the passes at 1920 x 1080 (the least of several runs, the machine is shared and
renders in software: only the ratios mean anything).

    python3 -I tools/verify/style8_hands_cull_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR [--measure-only]
"""
import math
import struct
import sys
import time
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))

import moderngl
import numpy as np

import style8_hands_port_check as base

CTX = base.CTX
CTX.gc_mode = "auto"
MAX_BLOCKS = 16


def reach(look, strength):
    """Mirror of Style8HandFx.sampleReach: the furthest any sample of the outline shader lies from its pixel, in pixels."""
    width = 1.4 + strength * 1.1
    far = 10.0 + strength * 14.0
    if look == 0:
        return 0.0
    ring = width
    if look == 2:
        ring = max(ring, 1.12 * far)
    elif look == 3:
        ring = max(ring, 1.12 * 1.6 * far)
    elif look == 4:
        ring = max(1.2 * width, 1.12 * far)
    return ring * 1.001


def blocks(look, strength):
    """Mirror of Style8HandFx.cullBlocks."""
    return math.ceil((reach(look, strength) + 1.0) / 8.0) + 1


def small_texture(w, h):
    tex = CTX.texture((w, h), 4, bytes(w * h * 4))
    tex.filter = (moderngl.NEAREST, moderngl.NEAREST)
    tex.repeat_x = tex.repeat_y = False
    return tex


def pass_over(prog, block, uniforms, samplers, fbo, size):
    fbo.use()
    CTX.viewport = (0, 0) + size
    for unit, (name, tex) in enumerate(samplers):
        tex.use(unit)
        prog[name].value = unit
    buffer = None
    if block is not None:
        buffer = CTX.buffer(struct.pack(f"{len(uniforms)}f", *uniforms))
        buffer.bind_to_uniform_block(0)
        prog[block].binding = 0
    array = CTX.vertex_array(prog, [])
    array.render(moderngl.TRIANGLES, vertices=3)
    array.release()
    if buffer is not None:
        buffer.release()


class Chain:
    """The client's four passes and the plain one, compiled once."""

    def __init__(self, ours):
        vertex = (ours / "style8_screen.vsh").read_text()
        depth_vertex = (ours / "style8_screen_depth.vsh").read_text()
        self.reduce = base.program(ours / "style8_hand_cull_reduce.fsh", vertex)
        self.grow = base.program(ours / "style8_hand_cull_grow.fsh", vertex)
        self.depth = base.program(ours / "style8_hand_cull_depth.fsh", vertex)
        self.plain = base.program(ours / "style8_hand_outline.fsh", vertex)
        self.culled = base.program(ours / "style8_hand_outline.fsh", depth_vertex)

    def masks(self, trail_tex, w, h, count):
        bw, bh = (w + 7) // 8, (h + 7) // 8
        a, b, c = small_texture(bw, bh), small_texture(bw, bh), small_texture(bw, bh)
        for program, block, uniforms, source, target in (
                (self.reduce, None, [], trail_tex, a), (self.grow, "Uniforms", [count, 1.0, 0.0, 0.0], a, b),
                (self.grow, "Uniforms", [count, 0.0, 1.0, 0.0], b, c)):
            fbo = CTX.framebuffer(color_attachments=[target])
            pass_over(program, block, uniforms, [("Sampler0", source)], fbo, (bw, bh))
            fbo.release()
        a.release()
        b.release()
        return c

    def run_culled(self, scene_tex, trail_tex, uniforms, w, h, dtype, count, junk, keep_all=False):
        """The four passes; returns the target and the depth they left, and the block mask (all to be released).
        With keep_all the mask says "something is near" everywhere: the same passes and state, nothing culled."""
        if keep_all:
            mask = CTX.texture(((w + 7) // 8, (h + 7) // 8), 4, b"\xff" * ((w + 7) // 8 * ((h + 7) // 8) * 4))
            mask.filter = (moderngl.NEAREST, moderngl.NEAREST)
        else:
            mask = self.masks(trail_tex, w, h, count)
        out = CTX.texture((w, h), 4, junk, dtype=dtype)
        depth = CTX.depth_texture((w, h))
        CTX.framebuffer(depth_attachment=depth).clear(depth=1.0)
        fbo = CTX.framebuffer(color_attachments=[out], depth_attachment=depth)
        CTX.enable(moderngl.DEPTH_TEST)
        CTX.depth_func = "<="
        fbo.depth_mask = True
        pass_over(self.depth, None, [], [("Sampler0", mask), ("Sampler1", scene_tex)], fbo, (w, h))
        CTX.depth_func = "<"
        fbo.depth_mask = False
        pass_over(self.culled, "Uniforms", uniforms, [("Sampler0", scene_tex), ("Sampler1", trail_tex)], fbo, (w, h))
        CTX.disable(moderngl.DEPTH_TEST)
        fbo.depth_mask = True
        fbo.release()
        return out, depth, mask

    def culled_image(self, scene_tex, trail_tex, uniforms, w, h, dtype, count, junk, keep_all=False):
        out, depth, mask = self.run_culled(scene_tex, trail_tex, uniforms, w, h, dtype, count, junk, keep_all)
        data = np.frombuffer(out.read(), dtype=np.uint8 if dtype == "f1" else np.uint32).copy()
        kept = np.frombuffer(depth.read(), dtype=np.float32).copy()
        for item in (mask, out, depth):
            item.release()
        return data, kept

    def plain_image(self, scene_tex, trail_tex, uniforms, w, h, dtype):
        out = CTX.texture((w, h), 4, dtype=dtype)
        base.draw(self.plain, "Uniforms", uniforms, [("Sampler0", scene_tex), ("Sampler1", trail_tex)], out)
        data = np.frombuffer(out.read(), dtype=np.uint8 if dtype == "f1" else np.uint32).copy()
        out.release()
        return data


def hands(kind, w, h, count):
    """Depth pairs (world, hand) of the frames of a kind of hand; the hand is where its depth is nearer."""
    y, x = np.mgrid[0:h, 0:w].astype(np.float32)
    rng = np.random.default_rng(11)
    world = np.minimum(1.0, 0.25 + 0.75 * (x / w) * (0.6 + 0.4 * rng.random((h, w)))).astype(np.float32)
    world[: h // 5] = 1.0
    for frame in range(count):
        hand = np.ones((h, w), np.float32)
        if kind == "blob":
            cx, cy = w * (0.7 - 0.04 * frame), h * (0.8 - 0.03 * frame)
            hand[((x - cx) / (w * 0.07)) ** 2 + ((y - cy) / (h * 0.15)) ** 2 < 1.0] = 0.1
        elif kind == "finger":
            hand[int(h * 0.55): int(h * 0.9), int(w * 0.5) + frame] = 0.1
        elif kind == "dot":
            spots = [(0, 0), (w - 1, h - 1), (8 * 20 + 7, 8 * 11), (w // 2 + 1, h // 2 + 3), (8 * 30, 8 * 20 + 7)]
            px, py = spots[frame % len(spots)]
            hand[py, px] = 0.1
        elif kind == "edge":
            cx, cy = w * 1.0, h * (0.5 + 0.05 * frame)
            hand[((x - cx) / (w * 0.06)) ** 2 + ((y - cy) / (h * 0.2)) ** 2 < 1.0] = 0.1
        yield world, hand


def depth_texture(data):
    h, w = data.shape
    tex = CTX.texture((w, h), 1, np.ascontiguousarray(data[::-1]).tobytes(), dtype="f4")
    tex.filter = (moderngl.LINEAR, moderngl.LINEAR)
    tex.repeat_x = tex.repeat_y = False
    return tex


def check(chain, trail_prog, w, h, kind, look, trail, strength, trail_strength, tint, frames=4):
    decay, spread, rise, wander = base.TRAILS[trail]
    back = base.texture((w, h), 4, "f1", bytes(w * h * 4))
    front = base.texture((w, h), 4, "f1", bytes(w * h * 4))
    count = blocks(look, strength)
    rng = np.random.default_rng(3)
    junk = {dtype: rng.integers(0, 255, w * h * 16 if dtype == "f4" else w * h * 4, dtype=np.uint8).tobytes()
            for dtype in ("f1", "f4")}
    # a float target's junk must not be NaN patterns that compare oddly: only compared as bits, which is fine
    same, culled_share = True, []
    for frame, (world, hand) in enumerate(hands(kind, w, h, frames)):
        world_tex, hand_tex = depth_texture(world), depth_texture(hand)
        clock = 0.0173 * (frame + 1) * 7.0
        base.draw(trail_prog, "Uniforms", [w, h, decay, spread, rise, wander, clock, 0.0],
                  [("Sampler0", world_tex), ("Sampler1", hand_tex), ("Sampler2", back)], front)
        scene_tex = base.texture((w, h), 4, "f1", base.scene(w, h, frame).tobytes())
        uniforms = [w, h, clock, float(look), 1.4 + strength * 1.1, strength, trail_strength,
                    10.0 + strength * 14.0, *base.rgb(tint), *base.rgb(base.shift_hue(tint, 30.0))] + [0.0] * 8
        # 32-bit target: the raw bits of the plain pass. 8-bit target: the same four passes with nothing culled (the
        # software rasteriser rounds a float to a byte differently, by one step, in a pipeline with a depth test than in
        # one without, for a value that lies on the edge: seen with no culling at all, so it is not the culling's).
        expected = chain.plain_image(scene_tex, front, uniforms, w, h, "f4")
        got, kept = chain.culled_image(scene_tex, front, uniforms, w, h, "f4", count, junk["f4"])
        same &= bool(np.array_equal(expected, got))
        expected, _ = chain.culled_image(scene_tex, front, uniforms, w, h, "f1", count, junk["f1"], keep_all=True)
        got, _ = chain.culled_image(scene_tex, front, uniforms, w, h, "f1", count, junk["f1"])
        same &= bool(np.array_equal(expected, got))
        culled_share.append(float((kept == 0.0).mean()))
        for t in (world_tex, hand_tex, scene_tex):
            t.release()
        back, front = front, back
    back.release()
    front.release()
    return same, sum(culled_share) / len(culled_share)


def verify(ref, ours):
    if (ref / "hand_outline.fsh").read_bytes() != (ours / "style8_hand_outline.fsh").read_bytes():
        print("style8_hand_outline.fsh is not the reference's hand_outline.fsh byte for byte")
        return False
    print("the outline fragment shader is the reference's, byte for byte, and is not touched by the culling")
    chain = Chain(ours)
    trail_prog = base.program(ours / "style8_hand_trail.fsh", (ours / "style8_screen.vsh").read_text())
    ok, cases = True, 0
    for w, h in ((640, 360), (601, 347)):
        for kind in ("blob", "finger", "dot", "edge", "none"):
            for look in range(5):
                for trail in ("none", "soft", "smoke"):
                    for strength, trail_strength, tint in ((2.5, 1.2, base.TINTS[0]), (0.2, 3.0, base.TINTS[1])):
                        same, share = check(chain, trail_prog, w, h, kind, look, trail, strength, trail_strength, tint)
                        ok &= same
                        cases += 1
                        print(f"{w}x{h} {kind:6} look {look} trail {trail:5} strength {strength}: "
                              f"{'identical' if same else 'DIFFERENT'}, {share * 100:5.1f}% of the pixels culled", flush=True)
    print(f"{cases} cases:", "ALL IDENTICAL" if ok else "DIFFERENCES FOUND")
    return ok


def best(callable_, repeats=3):
    callable_()
    CTX.finish()
    least = 1e9
    for _ in range(repeats):
        start = time.perf_counter()
        callable_()
        CTX.finish()
        least = min(least, time.perf_counter() - start)
    return least * 1000.0


def measure(ours):
    """Time of the outline pass alone and of the four passes, 1920 x 1080, for a hand of the size the game draws."""
    chain = Chain(ours)
    w, h = 1920, 1080
    y, x = np.mgrid[0:h, 0:w].astype(np.float32)
    trail_bytes = np.zeros((h, w, 4), np.uint8)
    hand = ((x - w * 0.78) / (w * 0.12)) ** 2 + ((y - h * 0.85) / (h * 0.28)) ** 2 < 1.0
    trail_bytes[..., 1] = hand * 255
    trail_bytes[..., 0] = np.maximum(((x - w * 0.74) ** 2 / (w * 0.15) ** 2 + (y - h * 0.8) ** 2 / (h * 0.3) ** 2 < 1.0) * 120,
                                     hand * 255)
    trail_bytes[..., 3] = 255
    trail = base.texture((w, h), 4, "f1", trail_bytes.tobytes())
    scene = base.texture((w, h), 4, "f1", base.scene(w, h, 0).tobytes())
    empty = base.texture((w, h), 4, "f1", bytes(w * h * 4))
    print(CTX.info["GL_RENDERER"])
    print("1920 x 1080, ms (the least of 3 runs): outline pass alone / the four passes; share of the pixels culled")
    for look, name in enumerate(("none", "line", "glow", "aura", "energy")):
        if look == 0:
            continue
        for strength in (1.2, 2.5):
            uniforms = [w, h, 10.0, float(look), 1.4 + strength * 1.1, strength, 1.2, 10.0 + strength * 14.0,
                        0.68, 0.78, 1.0, 1.0, 0.9, 0.7, 0.5, 1.0] + [0.0] * 8
            count = blocks(look, strength)
            row = []
            for label, source in (("hand", trail), ("no hand", empty)):
                out = CTX.texture((w, h), 4)
                plain = best(lambda: base.draw(chain.plain, "Uniforms", uniforms,
                                               [("Sampler0", scene), ("Sampler1", source)], out))
                out.release()
                junk = bytes(w * h * 4)
                culled = best(lambda: [item.release() for item in
                                       chain.run_culled(scene, source, uniforms, w, h, "f1", count, junk)])
                _, kept = chain.culled_image(scene, source, uniforms, w, h, "f1", count, junk)
                row.append(f"{label}: {plain:6.0f} / {culled:5.0f} ({(kept == 0.0).mean() * 100:4.1f}% culled)")
            print(f"  {name:6} strength {strength}: " + "   ".join(row), flush=True)


def main():
    ref, ours = Path(sys.argv[1]), Path(sys.argv[2])
    print(CTX.info["GL_RENDERER"])
    if "--measure-only" not in sys.argv:
        if not verify(ref, ours):
            sys.exit(1)
    measure(ours)


if __name__ == "__main__":
    main()
