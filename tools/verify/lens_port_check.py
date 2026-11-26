#!/usr/bin/env python3
"""Checks the client's world lens shaders against the reference shaders, output for output.

The reference's kill effect (portal and tornado) and hit bubble fragment shaders, with their own
full-screen vertex shader, and the client's death_lens and bubble_lens with Minecraft's screenquad
are compiled on the same driver. Both read the same scene colour, the same depth (a floor, a wall
and open sky), the same matrices and the same events in each one's uniform layout, at several
progress values and clock readings. Every pixel is compared as RGBA32F, and once more as RGBA8.
The client's shaders are written in their own structure from the same formulas, so the compiler may
contract multiply-adds differently: a float error up to 1e-6 and an RGBA8 step of one are allowed,
and their counts are printed.

    python3 tools/verify/lens_port_check.py REFERENCE_SHADER_CORE_DIR CLIENT_SHADER_CORE_DIR SCREENQUAD_VSH
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")
STATS = []
FW, FH = 480, 270


def perspective(fov, aspect, near, far):
    f = 1.0 / np.tan(np.radians(fov) / 2.0)
    m = np.zeros((4, 4), dtype="f4")
    m[0, 0] = f / aspect
    m[1, 1] = f
    m[2, 2] = (far + near) / (near - far)
    m[2, 3] = 2 * far * near / (near - far)
    m[3, 2] = -1.0
    return m


def rotation(yaw, pitch):
    cy, sy = np.cos(np.radians(yaw)), np.sin(np.radians(yaw))
    cp, sp = np.cos(np.radians(pitch)), np.sin(np.radians(pitch))
    ry = np.array([[cy, 0, sy, 0], [0, 1, 0, 0], [-sy, 0, cy, 0], [0, 0, 0, 1]], dtype="f4")
    rx = np.array([[1, 0, 0, 0], [0, cp, -sp, 0], [0, sp, cp, 0], [0, 0, 0, 1]], dtype="f4")
    return (rx @ ry).astype("f4")


def column_major(m):
    return m.T.astype("f4").tobytes()


def scene(forward, inverse):
    """Colour and depth of a floor two blocks below the eye, a wall at z = -9 and sky beyond."""
    ys, xs = np.mgrid[0:FH, 0:FW].astype("f4")
    ndc = np.stack([(xs + 0.5) / FW * 2 - 1, (ys + 0.5) / FH * 2 - 1], axis=-1)
    far = np.concatenate([ndc, np.ones((FH, FW, 1), "f4"), np.ones((FH, FW, 1), "f4")], axis=-1)
    points = far @ inverse.T
    rays = points[..., :3] / points[..., 3:4]
    rays /= np.linalg.norm(rays, axis=-1, keepdims=True)
    t_floor = np.where(rays[..., 1] < -1e-4, -2.0 / np.minimum(rays[..., 1], -1e-4), np.inf)
    t_wall = np.where(rays[..., 2] < -1e-4, -9.0 / np.minimum(rays[..., 2], -1e-4), np.inf)
    t = np.minimum(t_floor, t_wall)
    hit = rays * np.where(np.isfinite(t), t, 1.0)[..., None]
    clip = np.concatenate([hit, np.ones((FH, FW, 1), "f4")], axis=-1) @ forward.T
    depth = np.where(np.isfinite(t), (clip[..., 2] / clip[..., 3]) * 0.5 + 0.5, 1.0).astype("f4")
    color = np.stack([0.3 + 0.4 * (xs / FW), 0.5 + 0.3 * np.sin(ys * 0.05), 0.2 + 0.6 * (ys / FH),
                      np.ones_like(xs)], axis=-1).astype("f4")
    color[~np.isfinite(t)] = (0.45, 0.62, 0.95, 1.0)
    return color, depth


def textures(color, depth):
    color_tex = CTX.texture((FW, FH), 4, color.tobytes(), dtype="f4")
    depth_tex = CTX.texture((FW, FH), 1, depth.tobytes(), dtype="f4")
    for tex, linear in ((color_tex, True), (depth_tex, False)):
        tex.filter = (moderngl.LINEAR, moderngl.LINEAR) if linear else (moderngl.NEAREST, moderngl.NEAREST)
        tex.repeat_x = tex.repeat_y = False
    return color_tex, depth_tex


def draw(vertex, fragment, samplers, block_name, data, color_tex, depth_tex):
    prog = CTX.program(vertex_shader=vertex, fragment_shader=fragment)
    prog[samplers[0]].value = 0
    prog[samplers[1]].value = 1
    prog[block_name].binding = 0
    buffer = CTX.buffer(data)
    buffer.bind_to_uniform_block(0)
    color_tex.use(0)
    depth_tex.use(1)
    out = CTX.texture((FW, FH), 4, dtype="f4")
    fbo = CTX.framebuffer(color_attachments=[out])
    fbo.use()
    CTX.clear(0, 0, 0, 0)
    vao = CTX.vertex_array(prog, [])
    vao.render(moderngl.TRIANGLES, vertices=3)
    return np.frombuffer(out.read(), dtype="f4").reshape(FH, FW, 4)


def pack(head, events, phases, slots, matrices):
    data = struct.pack("<4f", *head[0]) + struct.pack("<4f", *head[1])
    for i in range(slots):
        data += struct.pack("<4f", *(events[i] if i < len(events) else (0, 0, 0, 0)))
    for i in range(slots):
        data += struct.pack("<4f", *(phases[i] if i < len(phases) else (0, 0, 0, 0)))
    for m in matrices:
        data += column_major(m)
    return data


def pack_client(head, events, phases, slots, matrices):
    data = b"".join(column_major(m) for m in matrices)
    data += struct.pack("<4f", *head[0]) + struct.pack("<4f", *head[1])
    for i in range(slots):
        data += struct.pack("<4f", *(events[i] if i < len(events) else (0, 0, 0, 0)))
        data += struct.pack("<4f", *(phases[i] if i < len(phases) else (0, 0, 0, 0)))
    return data


def compare(name, reference, client, scene_color):
    exact = np.array_equal(reference.view("u4"), client.view("u4"))
    bytes_ref = np.clip(np.round(reference * 255), 0, 255).astype("i2")
    bytes_cli = np.clip(np.round(client * 255), 0, 255).astype("i2")
    eight = np.array_equal(bytes_ref, bytes_cli)
    eight_off = int(np.count_nonzero(np.any(bytes_ref != bytes_cli, axis=-1)))
    eight_max = int(np.max(np.abs(bytes_ref - bytes_cli)))
    lit = int(np.count_nonzero(np.any(np.abs(reference[..., :3] - scene_color[..., :3]) > 1e-6, axis=-1)))
    worst = float(np.max(np.abs(reference - client)))
    print(f"{name}: float32 {'equal' if exact else 'differ'}, max |d| {worst:.3g}; rgba8 "
          f"{'equal' if eight else f'{eight_off} px off by at most {eight_max}'}; effect on {lit} of {FW * FH} px")
    STATS.append((exact, eight_off, eight_max, worst))
    # The two are the same formulas; only the compiler's contraction of multiply-adds may round
    # differently, so a float error of a few units in the last place is tolerated.
    return worst <= 1.0e-6 and eight_max <= 1, lit


def main():
    ref_dir, client_dir, screenquad = Path(sys.argv[1]), Path(sys.argv[2]), Path(sys.argv[3]).read_text()
    ref_vertex = (ref_dir / "downsample.vsh").read_text()
    ok = True
    for yaw, pitch in ((0.0, 8.0), (25.0, -12.0)):
        view = rotation(yaw, pitch)
        projection = perspective(70.0, FW / FH, 0.05, 512.0)
        forward = (projection @ view).astype("f4")
        inverse = np.linalg.inv(forward).astype("f4")
        color, depth = scene(forward, inverse)
        color_tex, depth_tex = textures(color, depth)
        tint = (0.686, 0.776, 1.0, 1.0)
        for seconds in (0.0, 3.71, 41.2):
            death_events = [(1.5, -1.2, -6.0, 1.6), (-2.0, -2.0, -5.0, 1.1), (0.4, -2.0, -7.5, 1.4), (3.0, 0.0, -12.0, 2.0)]
            for progress in (0.05, 0.3, 0.55, 0.8):
                phases = [(progress, 0.0, 0.0, 0.0), (progress * 0.9, 1.0, 9.0, 0.0),
                          (min(0.99, progress + 0.1), 1.0, 6.5, 0.0), (progress, 0.0, 0.0, 0.0)]
                head = ((FW, FH, seconds, 4), tint)
                data = pack(head, death_events, phases, 4, [inverse])
                ref = draw(ref_vertex, (ref_dir / "kill_effect.fsh").read_text(), ("Sampler0", "Sampler1"),
                           "Uniforms", data, color_tex, depth_tex)
                cli = draw(screenquad, (client_dir / "death_lens.fsh").read_text(), ("SceneColor", "SceneDepth"),
                           "Lens", pack_client(head, death_events, phases, 4, [inverse]), color_tex, depth_tex)
                same, lit = compare(f"death yaw {yaw} t {seconds} p {progress}", ref, cli, color)
                ok &= same and lit > 0
            bubbles = [(0.2, -0.3, -2.5, 0.45), (-0.8, -0.6, -3.5, 0.3), (1.1, 0.2, -4.0, 0.2), (0.0, -1.5, -10.5, 0.5)]
            for age in (0.02, 0.4, 0.9):
                fade = 1.0 - max(0.0, min(1.0, (age - 0.72) / 0.28)) ** 2 * (3 - 2 * max(0.0, min(1.0, (age - 0.72) / 0.28)))
                phases = [(fade, 0.05 + fade * 0.03, age, 0.0)] * 4
                head = ((FW, FH, 0.0, 4), tint)
                data = pack(head, bubbles, phases, 8, [inverse, forward])
                ref = draw(ref_vertex, (ref_dir / "hit_bubble.fsh").read_text(), ("Sampler0", "Sampler1"),
                           "Uniforms", data, color_tex, depth_tex)
                cli = draw(screenquad, (client_dir / "bubble_lens.fsh").read_text(), ("SceneColor", "SceneDepth"),
                           "Lens", pack_client(head, bubbles, phases, 8, [inverse, forward]), color_tex, depth_tex)
                same, lit = compare(f"bubble yaw {yaw} age {age}", ref, cli, color)
                ok &= same and lit > 0
    exact = sum(1 for e, *_ in STATS if e)
    off = sum(o for _, o, _, _ in STATS)
    print(f"{len(STATS)} frames: {exact} bit-identical, {off} RGBA8 pixels off by one in all, "
          f"max float error {max(w for *_, w in STATS):.3g}")
    print("WITHIN TOLERANCE" if ok else "MISMATCH")
    sys.exit(0 if ok else 1)


if __name__ == "__main__":
    main()
