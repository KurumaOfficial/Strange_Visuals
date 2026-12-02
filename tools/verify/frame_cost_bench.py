#!/usr/bin/env python3
"""Times the client's distance-blur chain against the reference's at 1920x1080 on an offscreen (EGL) context, and the
cost of one depth snapshot (ADR-0359, ADR-0360).

Every program, texture and block is made before the clock starts; what is timed is the draw work of one frame's
chain, the context finished after each run. The context is this machine's software renderer, so the numbers are not a
graphics card's: they compare two chains on the same context.

    python3 tools/verify/frame_cost_bench.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR
"""
import statistics
import struct
import sys
import time
from pathlib import Path

import moderngl
import numpy as np

sys.path.insert(0, str(Path(__file__).resolve().parent))
import fog_blur_port_check as chk  # noqa: E402

CTX = chk.CTX
W, H = 1920, 1080
chk.W, chk.H = W, H
RUNS = 9
NEAR = chk.NEAR


def timed(work):
    """Median milliseconds of work(), the context finished after each run."""
    work()
    CTX.finish()
    samples = []
    for _ in range(RUNS):
        started = time.perf_counter()
        work()
        CTX.finish()
        samples.append((time.perf_counter() - started) * 1000.0)
    return statistics.median(samples)


def client_chain(client, color, depth_tex, far, strength, distance, tint):
    """The client's passes: two Gaussians from the frame, one masked composite onto the frame."""
    scale = chk.scale_for(min(strength, 14))
    bw, bh = max(1, round(W * scale)), max(1, round(H * scale))
    weights, offsets, center = chk.client_kernel(min(strength, 14), bw / W, True)

    def block(ax, ay):
        taps = [(offsets[i], weights[i], 0.0, 0.0) if i < len(offsets) else (0.0,) * 4 for i in range(chk.MAX_TAPS)]
        return struct.pack("<4f", ax, ay, center, float(len(offsets))) + b"".join(struct.pack("<4f", *t) for t in taps)

    gaussian = CTX.program(vertex_shader=chk.SCREENQUAD, fragment_shader=client["fog_gaussian.fsh"])
    gaussian["Source"].value = 0
    gaussian["FogKernel"].binding = 0
    ping, ping_fbo = chk.target(bw, bh)
    pong, pong_fbo = chk.target(bw, bh)
    horizontal, vertical = CTX.buffer(block(1.0 / bw, 0.0)), CTX.buffer(block(0.0, 1.0 / bh))
    mask = CTX.program(vertex_shader=chk.SCREENQUAD, fragment_shader=client["fog_depth_mask.fsh"])
    mask["Blurred"].value = 0
    mask["SceneDepth"].value = 1
    mask["FogMask"].binding = 1
    rgba = (0, 0, 0, 0) if tint is None else tuple(c / 255.0 for c in tint)
    ubo = CTX.buffer(struct.pack("<20f", NEAR, far, 0.10 * distance / 100.0, 0.28 * distance / 100.0, *rgba, *([0] * 12)))
    frame, frame_fbo = chk.target(W, H, chk.scene_color())

    def run():
        horizontal.bind_to_uniform_block(0)
        color.use(0)
        chk.draw(gaussian, ping_fbo, [])
        vertical.bind_to_uniform_block(0)
        ping.use(0)
        chk.draw(gaussian, pong_fbo, [])
        ubo.bind_to_uniform_block(1)
        pong.use(0)
        depth_tex.use(1)
        chk.draw(mask, frame_fbo, [], blend=True)

    return run


def reference_chain(ref, color, depth_tex, far, strength, distance, tint):
    """The reference's passes: copy of the frame, tint, two Gaussians, mask into a texture, pass-through composite."""
    scale = chk.scale_for(min(strength, 14))
    bw, bh = max(1, round(W * scale)), max(1, round(H * scale))
    quad = CTX.buffer(np.array([[-1, -1, 0], [1, -1, 0], [1, 1, 0], [-1, 1, 0]], dtype="f4").tobytes())
    args = [(quad, "3f", "Position")]
    copy_tex, copy_fbo = chk.target(W, H)
    frame, frame_fbo = chk.target(W, H, chk.scene_color())
    tint_tex, tint_fbo = chk.target(W, H)
    tint_prog = CTX.program(vertex_shader=ref["tint.vsh"], fragment_shader=ref["tint.fsh"])
    if tint is not None:
        chk.uniform(tint_prog, "Tex0", 0)
        chk.uniform(tint_prog, "RGBPuke", False)
        chk.uniform(tint_prog, "UseCustomColor", True)
        chk.uniform(tint_prog, "CustomColor", tuple(c / 255.0 for c in tint[:3]))
        chk.uniform(tint_prog, "Opacity", tint[3] / 255.0)
    gauss, support = chk.ref_kernel(min(strength, 14), scale)
    prog = CTX.program(vertex_shader=ref["gaussian.vsh"], fragment_shader=ref["gaussian.fsh"])
    chk.uniform(prog, "Tex0", 0)
    chk.uniform(prog, "Alpha", False)
    chk.uniform(prog, "Gaussian", gauss)
    chk.uniform(prog, "Support", support)
    chk.uniform(prog, "LinearSampling", True)
    ping, ping_fbo = chk.target(bw, bh)
    pong, pong_fbo = chk.target(bw, bh)
    depth_prog = CTX.program(vertex_shader=ref["depth.vsh"], fragment_shader=ref["depth.fsh"])
    chk.uniform(depth_prog, "Tex0", 0)
    chk.uniform(depth_prog, "Tex1", 1)
    chk.uniform(depth_prog, "Near", NEAR)
    chk.uniform(depth_prog, "Far", far)
    chk.uniform(depth_prog, "MinThreshold", 0.10 * distance / 100.0)
    chk.uniform(depth_prog, "MaxThreshold", 0.28 * distance / 100.0)
    mask, mask_fbo = chk.target(W, H)
    pass_prog = CTX.program(vertex_shader=ref["passthrough.vsh"], fragment_shader=ref["passthrough.fsh"])
    chk.uniform(pass_prog, "Tex0", 0)
    chk.uniform(pass_prog, "Alpha", True)

    def run():
        CTX.copy_framebuffer(copy_fbo, frame_fbo)  # the reference blits colour and depth into its own copy first
        source = copy_tex
        if tint is not None:
            copy_tex.use(0)
            chk.draw(tint_prog, tint_fbo, args)
            source = tint_tex
        chk.uniform(prog, "Direction", (1.0, 0.0))
        chk.uniform(prog, "TexelSize", (1.0 / bw, 1.0 / bh))
        source.use(0)
        chk.draw(prog, ping_fbo, args)
        chk.uniform(prog, "Direction", (0.0, 1.0))
        ping.use(0)
        chk.draw(prog, pong_fbo, args)
        mask_fbo.use()
        CTX.clear(0, 0, 0, 0)
        pong.use(0)
        depth_tex.use(1)
        chk.draw(depth_prog, mask_fbo, args)
        mask.use(0)
        chk.draw(pass_prog, frame_fbo, args, blend=True)

    return run


def main():
    reference_dir, client_dir = Path(sys.argv[1]), Path(sys.argv[2])
    ref = {}
    for sub in ("blurs", "effects"):
        for path in (reference_dir / sub).iterdir():
            ref[path.name] = path.read_text()
    client = {name: (client_dir / name).read_text() for name in ("fog_gaussian.fsh", "fog_depth_mask.fsh")}
    chk.FLOAT = False
    color = chk.texture(chk.scene_color())
    far = 768.0
    depth_tex = chk.depth_texture(chk.scene_depth(far))
    print(f"context: {CTX.info['GL_RENDERER']}, {W}x{H}, median of {RUNS} runs")
    for strength, distance, tint, label in ((6, 50, None, "strength 6, distance 50, no tint"),
                                            (6, 50, (120, 170, 255, 65), "strength 6, distance 50, tinted"),
                                            (14, 100, (120, 170, 255, 65), "strength 14, distance 100, tinted")):
        mine = timed(client_chain(client, color, depth_tex, far, strength, distance, tint))
        theirs = timed(reference_chain(ref, color, depth_tex, far, strength, distance, tint))
        print(f"  {label}: client {mine:7.1f} ms, reference {theirs:7.1f} ms ({mine / theirs * 100:5.1f} % of the reference)")
    # moderngl has no texture-to-texture copy for depth; a full-screen pass that writes the depth again is the
    # dearer way to do the same (the game uses a plain copy), so this is an upper bound.
    src = chk.depth_texture(chk.scene_depth(far))
    dst = CTX.depth_texture((W, H), np.zeros((H, W), dtype="f4").tobytes())
    dst.compare_func = ""
    out = CTX.framebuffer(depth_attachment=dst)
    prog = CTX.program(vertex_shader=chk.SCREENQUAD, fragment_shader="""#version 330
uniform sampler2D Source;
in vec2 texCoord;
out vec4 fragColor;
void main() {
    gl_FragDepth = texelFetch(Source, ivec2(gl_FragCoord.xy), 0).r;
    fragColor = vec4(0.0);
}
""")
    prog["Source"].value = 0

    def snapshot():
        out.use()
        CTX.enable(moderngl.DEPTH_TEST)
        CTX.depth_func = "1"
        src.use(0)
        CTX.vertex_array(prog, []).render(moderngl.TRIANGLES, vertices=3)
        CTX.disable(moderngl.DEPTH_TEST)

    print(f"  one 32-bit depth snapshot at {W}x{H}, as a full-screen pass (upper bound): {timed(snapshot):.2f} ms")


if __name__ == "__main__":
    main()
