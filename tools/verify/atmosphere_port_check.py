#!/usr/bin/env python3
"""Compares the client's atmosphere pass with the program restored from the reference strings (ADR-0208).

The reference program is restored at run time from the DLL strings by strings_glsl.py (only the
dropped top-level braces are put back) and drawn with plain uniforms; the client's
atmosphere.vsh/.fsh are drawn with the same values in their std140 block. Both are compiled on one
driver (moderngl, EGL) and drawn into float targets; every channel of every pixel must be identical.

Cases: all ten sky looks; day, dusk, night and below-horizon suns; sky amount, wetness, aurora,
clouds and fog off, partly and fully on; fog height, texture, rays and distance; four camera
orientations; a ground plane with steps (sky, ground, reflections that hit and miss) and a noise
depth; times 0, 12.5 and 3599.9.

    python3 -I tools/verify/atmosphere_port_check.py STRINGS_FILE CLIENT_SHADER_DIR

Prints one line per case and ALL IDENTICAL, or the first difference.
"""
import math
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
W, H = 160, 90
FAILURES = []


def perspective(fov, aspect, near, far):
    f = 1.0 / math.tan(fov / 2)
    return np.array([[f / aspect, 0, 0, 0], [0, f, 0, 0],
                     [0, 0, (far + near) / (near - far), 2 * far * near / (near - far)], [0, 0, -1, 0]], dtype=np.float64)


def rotation(yaw, pitch):
    cy, sy, cp, sp = math.cos(yaw), math.sin(yaw), math.cos(pitch), math.sin(pitch)
    ry = np.array([[cy, 0, sy, 0], [0, 1, 0, 0], [-sy, 0, cy, 0], [0, 0, 0, 1]])
    rx = np.array([[1, 0, 0, 0], [0, cp, -sp, 0], [0, sp, cp, 0], [0, 0, 0, 1]])
    return rx @ ry


def ground_depth(vp, inv, height, steps):
    """Depth of a camera-relative ground plane at y = -height, raised by steps every 6 blocks."""
    ys, xs = np.mgrid[0:H, 0:W]
    u = (xs + 0.5) / W * 2 - 1
    v = (ys + 0.5) / H * 2 - 1
    far = np.stack([u, v, np.ones_like(u), np.ones_like(u)], axis=-1) @ inv.T
    d = far[..., :3] / far[..., 3:4]
    d /= np.linalg.norm(d, axis=-1, keepdims=True)
    depth = np.ones((H, W))
    for t_scale in (1.0,):
        with np.errstate(divide="ignore", invalid="ignore"):
            t = -height / d[..., 1] * t_scale
        p = d * t[..., None]
        if steps:
            lift = np.floor(p[..., 0] / 6.0) % 2
            t = np.where(lift > 0, -(height - 1.0) / d[..., 1], t)
            p = d * t[..., None]
        hit = (t > 0) & (t < 400)
        clip = np.concatenate([p, np.ones((H, W, 1))], axis=-1) @ vp.T
        z = clip[..., 2] / clip[..., 3] * 0.5 + 0.5
        depth = np.where(hit, np.clip(z, 0, 0.999989), depth)
    return depth.astype("f4")


def textures(seed, depth):
    rng = np.random.default_rng(seed)
    scene = rng.random((H, W, 4), dtype=np.float32)
    scene[..., 3] = 1
    st = CTX.texture((W, H), 4, scene.tobytes(), dtype="f4")
    st.filter = (moderngl.LINEAR, moderngl.LINEAR)
    st.repeat_x = st.repeat_y = False
    dt = CTX.texture((W, H), 1, depth.tobytes(), dtype="f4")
    dt.filter = (moderngl.NEAREST, moderngl.NEAREST)
    dt.repeat_x = dt.repeat_y = False
    return st, dt


def program(vertex, fragment):
    return CTX.program(vertex_shader=vertex, fragment_shader=fragment)


REF = program(REFERENCE["skyfx.vsh"], REFERENCE["skyfx.fsh"])
OURS = program((CLIENT / "atmosphere.vsh").read_text(), (CLIENT / "atmosphere.fsh").read_text())
UBO = CTX.buffer(reserve=224)


def column_major(m):
    return m.T.astype("f4").tobytes()


def draw(prog, values, scene, depth, block):
    fbo = CTX.framebuffer(color_attachments=[CTX.texture((W, H), 4, dtype="f4")])
    fbo.use()
    fbo.clear(0.25, 0.5, 0.75, 1.0)
    scene.use(0)
    depth.use(1)
    prog["scene"].value = 0
    prog["depthTex"].value = 1
    if block:
        v = values
        data = (column_major(v["invVP"]) + column_major(v["VP"])
                + struct.pack("<3ff3ff3ff3ff", *v["cam"], v["time"], *v["sunDir"], v["skyAmt"],
                              *v["customHor"], v["wetAmt"], *v["customZen"], v["auroraAmt"])
                + struct.pack("<ffiffff", v["cloudAmt"], v["fogAmt"], v["skyMode"], v["fogHeight"],
                              v["fogTexture"], v["fogRays"], v["fogDist"]))
        data += b"\0" * (224 - len(data))
        UBO.write(data)
        UBO.bind_to_uniform_block(0)
        prog["Atmosphere"].binding = 0
    else:
        for name, value in values.items():
            if name in ("invVP", "VP"):
                prog[name].write(column_major(value))
            elif name == "skyMode":
                prog[name].value = int(value)
            elif isinstance(value, tuple):
                prog[name].value = value
            elif name in prog:
                prog[name].value = float(value)
    CTX.vertex_array(prog, []).render(moderngl.TRIANGLES, vertices=3)
    out = np.frombuffer(fbo.color_attachments[0].read(), dtype="f4").reshape(H, W, 4).copy()
    fbo.color_attachments[0].release()
    fbo.release()
    return out


def compare(name, a, b):
    if a.tobytes() == b.tobytes():
        distinct = len(np.unique(a.reshape(-1, 4), axis=0))
        print(f"{name}: identical ({distinct} distinct pixels)")
    else:
        diff = np.argwhere(a != b)
        FAILURES.append(name)
        print(f"{name}: DIFFERENT, {len(diff)} channels, first at {tuple(diff[0])}: {a[tuple(diff[0])]} vs {b[tuple(diff[0])]}")


def sun(angle):
    # vanilla's sun: rotated -90 degrees about Y, then by the sun angle about X, from straight up
    return (-math.sin(angle), math.cos(angle), 0.0)


def main():
    proj = perspective(math.radians(70), W / H, 0.05, 512.0)
    cameras = [(0.0, 0.0), (1.2, -0.35), (2.6, 0.5), (-0.8, -1.1)]
    suns = [0.0, math.radians(80), math.radians(95), math.radians(180), math.radians(-60)]
    amounts = [
        dict(skyAmt=1.0, wetAmt=0.0, auroraAmt=0.0, cloudAmt=0.0, fogAmt=0.0),
        dict(skyAmt=0.6, wetAmt=1.0, auroraAmt=1.0, cloudAmt=0.7, fogAmt=0.0),
        dict(skyAmt=1.0, wetAmt=0.4, auroraAmt=0.5, cloudAmt=1.0, fogAmt=1.0),
        dict(skyAmt=0.0, wetAmt=0.0, auroraAmt=0.0, cloudAmt=0.0, fogAmt=0.5),
    ]
    fogs = [(24.0, 1.0, 1.0, 160.0), (8.0, 0.0, 3.0, 400.0), (60.0, 0.5, 0.0, 32.0)]
    times = [0.0, 12.5, 3599.9]
    case = 0
    for mode in range(10):
        for ci, (yaw, pitch) in enumerate(cameras):
            view = rotation(yaw, pitch)
            vp = proj @ view
            inv = np.linalg.inv(vp)
            depth = ground_depth(vp, inv, 2.0 + ci, ci % 2 == 1) if ci < 3 else \
                np.where(np.random.default_rng(ci).random((H, W)) < 0.3, 1.0,
                         np.random.default_rng(ci + 9).uniform(0.95, 0.99999, (H, W))).astype("f4")
            scene, depth_tex = textures(mode * 7 + ci, depth)
            for si in range(len(suns)):
                amount = amounts[(si + ci) % len(amounts)]
                fog = fogs[(si + mode) % len(fogs)]
                values = dict(invVP=inv, VP=vp, cam=(12.5, 70.0 + ci * 9, -340.25), sunDir=sun(suns[si]),
                              time=times[(si + ci + mode) % len(times)], skyMode=mode,
                              customHor=(0.9, 0.4, 0.2), customZen=(0.1, 0.2, 0.6),
                              fogHeight=fog[0], fogTexture=fog[1], fogRays=fog[2], fogDist=fog[3], **amount)
                compare(f"mode {mode} camera {ci} sun {si}", draw(REF, values, scene, depth_tex, False),
                        draw(OURS, values, scene, depth_tex, True))
                case += 1
            scene.release()
            depth_tex.release()
    print(f"{case} cases")
    print("ALL IDENTICAL" if not FAILURES else f"{len(FAILURES)} DIFFERENT")
    sys.exit(1 if FAILURES else 0)


if __name__ == "__main__":
    main()
