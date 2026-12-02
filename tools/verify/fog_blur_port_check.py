#!/usr/bin/env python3
"""Checks the client's distance blur (fog_gaussian + fog_depth_mask) against the reference's, frame for frame.

Both draw the same made-up scene: a colour image with fine detail and a depth image that runs from the near plane to
the sky. The reference runs its own chain (copy of the frame, tint pass, two Gaussian passes, depth-mask pass into a
texture, pass-through composite with alpha blending); the client runs its chain (two Gaussian passes straight from the
frame, one composite that masks by depth, tints and blends at once). Every pixel of the frame the effect leaves behind
is compared. The rainbow tint is the client's own and is not compared.

The reference's paired-sample mode (linear sampling) reads one tap beyond its support when the support is odd, so it
is a slightly wider blur than its plain mode, by up to two levels at a hard edge; the client's paired taps keep the
weights of the plain kernel. Where the support is even, and with linear sampling off, the two chains are held to the
strict limit; where it is odd and sampling is paired, the reference's extra tap is expected and the limit is looser.

The chains are compared twice. With float textures between the passes nothing is rounded, so the two chains must give
the same image to within float noise: that proves the formulas, the kernels, the mask and the blend are the same. With
8-bit textures, as the game has them, the reference rounds after its tint and after its mask and the client does not,
so the two images may differ by a few levels where a pixel was rounded differently; the largest difference and how
many pixels are off by more than one level are reported, and more than three levels fails.

    python3 tools/verify/fog_blur_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR

REFERENCE_SHADER_DIR is the reference's shaders/impl, CLIENT_SHADER_DIR the client's shaders/core.
"""
import math
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")

SCREENQUAD = """#version 330

out vec2 texCoord;

void main() {
    vec2 uv = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    vec4 pos = vec4(uv * vec2(2, 2) + vec2(-1, -1), 0, 1);

    gl_Position = pos;
    texCoord = uv;
}
"""

W, H = 480, 270
FLOAT = False
LIVE = []


def track(thing):
    LIVE.append(thing)
    return thing


def release_all():
    while LIVE:
        LIVE.pop().release()
NEAR = 0.05
MAX_TAPS = 20


def scene_color():
    return scene_color_at(W, H)


def scene_color_at(W, H):
    y, x = np.mgrid[0:H, 0:W]
    rng = np.random.default_rng(5)
    data = np.zeros((H, W, 4), dtype=np.uint8)
    data[..., 0] = ((np.sin(x / 9.0) * 0.5 + 0.5) * 255).astype(np.uint8)
    data[..., 1] = (y * 255 // (H - 1)).astype(np.uint8)
    data[..., 2] = rng.integers(0, 256, size=(H, W)).astype(np.uint8)
    data[..., 3] = 255
    data[40:90, 60:120, :3] = 255
    data[150:230, 300:420, :3] = (10, 20, 30)
    return data


def scene_depth(far):
    return scene_depth_at(far, W, H)


def scene_depth_at(far, W, H):
    """Stored depth: the distance runs from 0.2 blocks to the far plane across the image, with the sky above."""
    y, x = np.mgrid[0:H, 0:W]
    distance = 0.2 * np.power(far / 0.2, x / (W - 1)) * (1.0 + 0.3 * np.sin(y / 14.0))
    distance = np.clip(distance, 0.2, far)
    stored = (far - NEAR * far / distance) / (far - NEAR)
    stored[:30, :] = 1.0
    return np.clip(stored, 0.0, 1.0).astype(np.float32)


def texture(data, filt=moderngl.LINEAR):
    if FLOAT:
        data = data.astype(np.float32) / 255.0
    tex = CTX.texture((data.shape[1], data.shape[0]), 4, data.tobytes(), dtype="f4" if FLOAT else "f1")
    tex.filter = (filt, filt)
    tex.repeat_x = tex.repeat_y = False
    return tex


def depth_texture(depth):
    tex = CTX.depth_texture((W, H), depth.tobytes())
    tex.filter = (moderngl.NEAREST, moderngl.NEAREST)
    tex.repeat_x = tex.repeat_y = False
    tex.compare_func = ""
    return tex


def target(width, height, data=None):
    if FLOAT and data is not None:
        data = data.astype(np.float32) / 255.0
    tex = CTX.texture((width, height), 4, None if data is None else data.tobytes(), dtype="f4" if FLOAT else "f1")
    tex.filter = (moderngl.LINEAR, moderngl.LINEAR)
    tex.repeat_x = tex.repeat_y = False
    return track(tex), track(CTX.framebuffer(color_attachments=[tex]))


def uniform(prog, name, value):
    if name in prog:
        prog[name].value = value


def draw(prog, fbo, vao_args, blend=False):
    fbo.use()
    if blend:
        CTX.enable(moderngl.BLEND)
        CTX.blend_func = moderngl.SRC_ALPHA, moderngl.ONE_MINUS_SRC_ALPHA, moderngl.ONE, moderngl.ZERO
    else:
        CTX.disable(moderngl.BLEND)
    CTX.viewport = (0, 0) + fbo.size
    vao = track(CTX.vertex_array(prog, vao_args))
    vao.render(moderngl.TRIANGLES if not vao_args else moderngl.TRIANGLE_FAN, vertices=3 if not vao_args else 4)


def scale_for(strength):
    if strength >= 14:
        return 0.45
    if strength >= 10:
        return 0.55
    return 0.7 if strength >= 6 else 0.85


def support(strength):
    scale = scale_for(min(strength, 14))
    sigma = max(1.0, min(strength, 14) * scale + (1.0 - scale) * 4.0)
    return min(20, int(math.ceil(sigma * 2.2)))


def ref_kernel(strength, scale):
    """What the reference passes to its Gaussian shader."""
    sigma = max(1.0, strength * scale + (1.0 - scale) * 4.0)
    safe = max(0.2, sigma)
    y = float(np.float32(math.exp(-0.5 / (safe * safe))))
    return (1.0 / (2.50662 * safe), y, y * y), min(20, int(math.ceil(sigma * 2.2)))


def client_kernel(strength, scale, paired):
    """The client's FogBlurKernel.compute, as the Java does it: offsets, weights, centre weight, tap count."""
    sigma = max(1.0, strength * scale + (1 - scale) * 4)
    radius = min(MAX_TAPS, int(math.ceil(sigma * 2.2)))
    exponent = -0.5 / (sigma * sigma)
    mass = 1.0
    offsets, weights = [], []
    i = 1
    while i <= radius:
        first = math.exp(exponent * i * i)
        weight, offset = first, float(i)
        if paired and i < radius:
            second = math.exp(exponent * (i + 1) * (i + 1))
            weight += second
            offset += second / weight
            i += 1
        offsets.append(offset)
        weights.append(weight)
        mass += 2 * weight
        i += 1
    center = 1.0 / mass
    return [w * center for w in weights], offsets, center


def run_reference(ref, color, depth_tex, far, strength, distance, paired, tint):
    scale = scale_for(min(strength, 14))
    bw, bh = max(1, round(W * scale)), max(1, round(H * scale))
    quad = track(CTX.buffer(np.array([[-1, -1, 0], [1, -1, 0], [1, 1, 0], [-1, 1, 0]], dtype="f4").tobytes()))
    args = [(quad, "3f", "Position")]
    source = color
    if tint is not None:
        tint_tex, tint_fbo = target(W, H)
        prog = track(CTX.program(vertex_shader=ref["tint.vsh"], fragment_shader=ref["tint.fsh"]))
        uniform(prog, "Tex0", 0)
        uniform(prog, "RGBPuke", False)
        uniform(prog, "UseCustomColor", True)
        uniform(prog, "CustomColor", tuple(c / 255.0 for c in tint[:3]))
        uniform(prog, "Opacity", tint[3] / 255.0)
        color.use(0)
        draw(prog, tint_fbo, args)
        source = tint_tex
    gauss, support = ref_kernel(min(strength, 14), scale)
    prog = track(CTX.program(vertex_shader=ref["gaussian.vsh"], fragment_shader=ref["gaussian.fsh"]))
    uniform(prog, "Tex0", 0)
    uniform(prog, "Alpha", False)
    uniform(prog, "Gaussian", gauss)
    uniform(prog, "Support", support)
    uniform(prog, "LinearSampling", paired)
    ping, ping_fbo = target(bw, bh)
    pong, pong_fbo = target(bw, bh)
    uniform(prog, "Direction", (1.0, 0.0))
    uniform(prog, "TexelSize", (1.0 / bw, 1.0 / bh))
    source.use(0)
    draw(prog, ping_fbo, args)
    uniform(prog, "Direction", (0.0, 1.0))
    ping.use(0)
    draw(prog, pong_fbo, args)
    prog = track(CTX.program(vertex_shader=ref["depth.vsh"], fragment_shader=ref["depth.fsh"]))
    uniform(prog, "Tex0", 0)
    uniform(prog, "Tex1", 1)
    uniform(prog, "Near", NEAR)
    uniform(prog, "Far", far)
    uniform(prog, "MinThreshold", 0.10 * distance / 100.0)
    uniform(prog, "MaxThreshold", 0.28 * distance / 100.0)
    mask, mask_fbo = target(W, H)
    mask_fbo.use()
    CTX.clear(0, 0, 0, 0)
    pong.use(0)
    depth_tex.use(1)
    draw(prog, mask_fbo, args)
    prog = track(CTX.program(vertex_shader=ref["passthrough.vsh"], fragment_shader=ref["passthrough.fsh"]))
    uniform(prog, "Tex0", 0)
    uniform(prog, "Alpha", True)
    out, out_fbo = target(W, H, scene_color())
    mask.use(0)
    draw(prog, out_fbo, args, blend=True)
    return read(out_fbo)


def read(fbo):
    if FLOAT:
        return np.frombuffer(fbo.read(components=4, dtype="f4"), dtype=np.float32).reshape(H, W, 4) * 255.0
    return np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(H, W, 4).astype(np.float32)


def run_client(client, color, depth_tex, far, strength, distance, paired, tint):
    scale = scale_for(min(strength, 14))
    bw, bh = max(1, round(W * scale)), max(1, round(H * scale))
    weights, offsets, center = client_kernel(min(strength, 14), bw / W, paired)

    def kernel_block(axis_x, axis_y):
        taps = [(offsets[i], weights[i], 0.0, 0.0) if i < len(offsets) else (0.0, 0.0, 0.0, 0.0) for i in range(MAX_TAPS)]
        return struct.pack("<4f", axis_x, axis_y, center, float(len(offsets))) + b"".join(
            struct.pack("<4f", *t) for t in taps)

    gaussian = track(CTX.program(vertex_shader=SCREENQUAD, fragment_shader=client["fog_gaussian.fsh"]))
    gaussian["Source"].value = 0
    gaussian["FogKernel"].binding = 0
    ping, ping_fbo = target(bw, bh)
    pong, pong_fbo = target(bw, bh)
    horizontal = track(CTX.buffer(kernel_block(1.0 / bw, 0.0)))
    vertical = track(CTX.buffer(kernel_block(0.0, 1.0 / bh)))
    horizontal.bind_to_uniform_block(0)
    color.use(0)
    draw(gaussian, ping_fbo, [])
    vertical.bind_to_uniform_block(0)
    ping.use(0)
    draw(gaussian, pong_fbo, [])

    mask_prog = track(CTX.program(vertex_shader=SCREENQUAD, fragment_shader=client["fog_depth_mask.fsh"]))
    mask_prog["Blurred"].value = 0
    mask_prog["SceneDepth"].value = 1
    mask_prog["FogMask"].binding = 1
    rgba = (0, 0, 0, 0) if tint is None else tuple(c / 255.0 for c in tint)
    block = struct.pack("<20f", NEAR, far, 0.10 * distance / 100.0, 0.28 * distance / 100.0,
                        rgba[0], rgba[1], rgba[2], rgba[3], 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0)
    ubo = track(CTX.buffer(block))
    ubo.bind_to_uniform_block(1)
    out, out_fbo = target(W, H, scene_color())
    pong.use(0)
    depth_tex.use(1)
    draw(mask_prog, out_fbo, [], blend=True)
    return read(out_fbo)


def compare(label, limit):
    reference_dir, client_dir = Path(sys.argv[1]), Path(sys.argv[2])
    ref = {}
    for sub in ("blurs", "effects"):
        for path in (reference_dir / sub).iterdir():
            ref[path.name] = path.read_text()
    client = {name: (client_dir / name).read_text() for name in ("fog_gaussian.fsh", "fog_depth_mask.fsh")}
    color = texture(scene_color())
    base = scene_color()[..., :3].astype(np.float32)
    ok = True
    worst = 0.0
    total = 0
    off_by_two = 0
    pixels = 0
    wider_worst = 0.0
    strict_worst = 0.0
    for far in (256.0, 768.0):
        depth_tex = depth_texture(scene_depth(far))
        for strength in (1, 4, 6, 9, 12, 14, 20):
            for distance in (0, 25, 50, 100, 200):
                for paired in (False, True):
                    for tint in (None, (120, 170, 255, 65), (255, 0, 0, 255), (10, 200, 60, 128)):
                        a = run_reference(ref, color, depth_tex, far, strength, distance, paired, tint)
                        b = run_client(client, color, depth_tex, far, strength, distance, paired, tint)
                        diff = np.abs(a[..., :3] - b[..., :3])
                        worst = max(worst, float(diff.max()))
                        off_by_two += int(np.count_nonzero(diff.max(axis=2) > 1.5))
                        pixels += W * H
                        release_all()
                        total += 1
                        if np.abs(a[..., :3] - base).max() == 0:
                            print(f"  case far {far:g} strength {strength} distance {distance} left the frame alone")
                        wider = paired and support(strength) % 2 == 1
                        allowed = limit + (3.0 if wider else 0.0)
                        if wider:
                            wider_worst = max(wider_worst, float(diff.max()))
                        else:
                            strict_worst = max(strict_worst, float(diff.max()))
                        if diff.max() > allowed:
                            ok = False
                            print(f"  far {far:g} strength {strength} distance {distance} paired {paired} tint {tint}: "
                                  f"largest difference {diff.max():.4f}  <-- over {allowed}")
    print(f"{label}: {total} cases; plain kernel and even support: largest difference {strict_worst:.4f} of 255 levels; "
          f"paired, odd support (the reference's extra tap): {wider_worst:.2f}; "
          f"{off_by_two} of {pixels} pixels off by more than one level")
    return ok


def main():
    global FLOAT
    FLOAT = True
    exact = compare("float textures", 0.25)
    FLOAT = False
    rounded = compare("8-bit textures", 3.0)
    print("SAME FORMULAS, WITHIN ROUNDING" if exact and rounded else "DIFFERENCES FOUND")
    sys.exit(0 if exact and rounded else 1)


if __name__ == "__main__":
    main()
