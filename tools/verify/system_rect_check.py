#!/usr/bin/env python3
"""Renders a System panel with the reference's own shader and compares it with the client's pixels.

The reference's "rectangle" shader (System DLC, read only, never shipped) is compiled as it is,
given the uniforms the reference gives a 286 by 201 module card in its standard theme, and drawn at
one pixel per unit on the same GPU driver as the client (Mesa llvmpipe here). The client's screenshot
of the same card at 1920 pixels wide (one unit is one pixel) is then compared pixel by pixel over
the card's inside, where the card is opaque and nothing is blended under it.

    python3 tools/verify/system_rect_check.py REFERENCE_SHADER_DIR SCREENSHOT CARD_X CARD_Y X0 Y0 X1 Y1 [NOISE]

CARD_X, CARD_Y: the card's top-left pixel in the screenshot; X0..Y1: the card-local box compared.
"""
import sys
from pathlib import Path

import moderngl
import numpy as np
from PIL import Image

W, H, RADIUS, MARGIN = 286, 201, 8.0, 3.5
STANDARD_FILL = [0x2B2E32, 0x191A1D, 0x0F0F11, 0x040404]
STANDARD_BORDER = [(0x484C53, 255), (0x262626, 255), (0x101010, 0), (0x000000, 0)]


def rgba(rgb, a=255):
    return ((rgb >> 16 & 255) / 255.0, (rgb >> 8 & 255) / 255.0, (rgb & 255) / 255.0, a / 255.0)


def render(shader_dir, noise):
    ctx = moderngl.create_standalone_context(backend="egl")
    pad = 8
    fw, fh = W + 2 * pad, H + 2 * pad
    vsh = (shader_dir / "rectangle.vsh").read_text()
    fsh = (shader_dir / "rectangle.fsh").read_text()
    prog = ctx.program(vertex_shader=vsh, fragment_shader=fsh)
    ident = tuple(np.eye(4, dtype="f4").flatten())
    prog["ModelViewMat"].value = ident
    # Pixel space (y down) to clip space.
    proj = np.array([[2 / fw, 0, 0, -1], [0, -2 / fh, 0, 1], [0, 0, 1, 0], [0, 0, 0, 1]], dtype="f4")
    prog["ProjMat"].value = tuple(proj.T.flatten())
    values = {
        "Size": (W, H), "Offset": (MARGIN, MARGIN), "CornerRadius": RADIUS, "BlurRadius": 1.2,
        "ShadowOffset": -2.0, "ShadowStrength": 0.5, "BorderThickness": 1.0, "BorderSoftness": 0.3,
        "EdgeSoftness": 0.3, "DitherStrength": 0.003, "Margin": 0.0, "GlobalAlpha": 1.0, "NoiseStrength": noise,
        "RadialScale": (0.7, -0.4), "RadialRadius": 1.9, "RadialCenter": (1.0, 0.0), "RingMode": 0,
    }
    for name, value in values.items():
        if name in prog:
            prog[name].value = value
    for i, rgb in enumerate(STANDARD_FILL):
        prog[f"GradientColor{i + 1}"].value = rgba(rgb)
    for i, (rgb, a) in enumerate(STANDARD_BORDER):
        prog[f"BorderColor{i + 1}"].value = rgba(rgb, a)
    x0, y0 = pad - MARGIN, pad - MARGIN
    x1, y1 = pad + W + MARGIN, pad + H + MARGIN
    # The reference's vertex order: top-left, bottom-left, bottom-right, top-right.
    verts = np.array([[x0, y0, 0], [x0, y1, 0], [x1, y1, 0], [x1, y0, 0]], dtype="f4")
    colors = np.ones((4, 4), dtype="f4")
    vbo = ctx.buffer(np.hstack([verts, colors]).astype("f4").tobytes())
    ibo = ctx.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    vao = ctx.vertex_array(prog, [(vbo, "3f 16x", "Position")], ibo)
    fbo = ctx.simple_framebuffer((fw, fh), components=4)
    fbo.use()
    ctx.clear(0, 0, 0, 0)
    vao.render(moderngl.TRIANGLES)
    image = np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(fh, fw, 4)[::-1]
    return image[pad:pad + H, pad:pad + W]


def render_control(shader_dir, width, height, radius, colors, frac_x, frac_y):
    """The reference's "white_rectangle" for a light control, its top-left at a fraction of a pixel."""
    ctx = moderngl.create_standalone_context(backend="egl")
    pad = 20
    fw, fh = int(width) + 2 * pad, int(height) + 2 * pad
    prog = ctx.program(vertex_shader=(shader_dir / "white_rectangle.vsh").read_text(),
                       fragment_shader=(shader_dir / "white_rectangle.fsh").read_text())
    prog["ModelViewMat"].value = tuple(np.eye(4, dtype="f4").flatten())
    proj = np.array([[2 / fw, 0, 0, -1], [0, -2 / fh, 0, 1], [0, 0, 1, 0], [0, 0, 0, 1]], dtype="f4")
    prog["ProjMat"].value = tuple(proj.T.flatten())
    margin = 5 + 6 + 1 + 2
    values = {"Size": (width, height), "Offset": (margin, margin), "CornerRadius": radius, "BlurRadius": 6.0,
              "ShadowOffset": 5.0, "ShadowStrength": 0.3, "BorderThickness": 0.3, "BorderSoftness": 2.5,
              "EdgeSoftness": 1.0, "DitherStrength": 0.008, "Margin": 0.0, "NoiseStrength": 1.5, "GlobalAlpha": 1.0,
              "BorderColor": (1.0, 1.0, 1.0)}
    for name, value in values.items():
        if name in prog:
            prog[name].value = value
    for i, rgb in enumerate(colors):
        prog[f"GradientColor{i + 1}"].value = rgba(rgb)
    x0, y0 = pad + frac_x - margin, pad + frac_y - margin
    x1, y1 = pad + frac_x + width + margin, pad + frac_y + height + margin
    verts = np.array([[x0, y0, 0], [x0, y1, 0], [x1, y1, 0], [x1, y0, 0]], dtype="f4")
    vbo = ctx.buffer(np.hstack([verts, np.ones((4, 4), dtype="f4")]).astype("f4").tobytes())
    ibo = ctx.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    vao = ctx.vertex_array(prog, [(vbo, "3f 16x", "Position")], ibo)
    fbo = ctx.simple_framebuffer((fw, fh), components=4)
    fbo.use()
    ctx.clear(0, 0, 0, 0)
    vao.render(moderngl.TRIANGLES)
    image = np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(fh, fw, 4)[::-1]
    return image, pad


def main():
    if sys.argv[1] == "control":
        # control SHADER_DIR SCREENSHOT X Y (float pixels of the control's top-left) WIDTH HEIGHT RADIUS
        shader_dir = Path(sys.argv[2])
        shot = np.array(Image.open(sys.argv[3]).convert("RGB")).astype(int)
        x, y, width, height, radius = map(float, sys.argv[4:9])
        image, pad = render_control(shader_dir, width, height, radius,
                                    [0x1F1F1F, 0x181818, 0x1F1F1F, 0x1C1C1C], x % 1, y % 1)
        ix, iy = int(x), int(y)
        reference = image[..., :3].astype(int)
        alpha = image[..., 3]
        diffs = []
        means = [[], []]
        for row in range(image.shape[0]):
            for col in range(image.shape[1]):
                if alpha[row, col] == 255:
                    ours = shot[iy - pad + row, ix - pad + col]
                    diffs.append(np.abs(ours - reference[row, col]).max())
                    means[0].append(reference[row, col].mean())
                    means[1].append(ours.mean())
        diffs = np.array(diffs)
        print(f"opaque control pixels compared: {diffs.size}, exact: {np.count_nonzero(diffs == 0)}, "
              f"largest difference: {diffs.max()}, mean difference: {diffs.mean():.3f}")
        print(f"  mean reference {np.mean(means[0]):.3f}, ours {np.mean(means[1]):.3f}")
        return
    shader_dir = Path(sys.argv[1])
    shot = np.array(Image.open(sys.argv[2]).convert("RGB")).astype(int)
    cx, cy, bx0, by0, bx1, by1 = map(int, sys.argv[3:9])
    noise = float(sys.argv[9]) if len(sys.argv) > 9 else 1.0
    reference = render(shader_dir, noise)[..., :3].astype(int)
    ours = shot[cy:cy + H, cx:cx + W]
    diff = np.abs(reference[by0:by1, bx0:bx1] - ours[by0:by1, bx0:bx1])
    total = diff.size
    print(f"pixels compared: {diff.shape[0] * diff.shape[1]}")
    for d in range(0, 4):
        print(f"  channel values off by {d}: {np.count_nonzero(diff == d)} of {total}")
    print(f"  off by more than 3: {np.count_nonzero(diff > 3)}; largest {diff.max()}")
    print(f"  mean reference {reference[by0:by1, bx0:bx1].mean():.4f}, ours {ours[by0:by1, bx0:bx1].mean():.4f}")
    Image.fromarray(reference.astype(np.uint8)).save("/tmp/reference_card.png")


if __name__ == "__main__":
    main()
