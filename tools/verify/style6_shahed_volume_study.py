#!/usr/bin/env python3
"""Measures what the cheaper settings of the drone blast volume cost in looks (ADR-0376), on made-up frames (a ground, a
wall, a pillar, sky) at 960 x 540 with the blast scenario's own numbers (dumped by ShahedBlastTest) and the game's noise
atlas (dumped by NoiseVolumeTest).

For each frame (three cameras, five moments of the blast, two seeds) the image the settings give is compared with the image
a setting gives that is dearer in every way: full resolution, the reference's step rule, a float volume. The image is
compared as the game shows it: 8 bits a channel. A difference is reported as the mean over the frame, the 99.9th percentile of
the per-pixel largest channel difference, the largest, and the share of pixels that differ by more than 2 and by more than 8
levels (of 255).

    python3 tools/verify/style6_shahed_volume_study.py REFERENCE_CORE_DIR CLIENT_CORE_DIR NOISE_ATLAS BLAST_DIR OUT_DIR

A pixel's own grain (the march starts each ray at a jittered offset, so every setting has its own noise) would swamp any
comparison pixel by pixel, so the images are compared after a 4 x 4 box filter (what the eye makes of the grain), and every
table has a noise-floor row: the same setting drawn with another jitter pattern, which is the difference that exists for no
reason at all. A setting whose rows are not above the floor row cannot be told from the setting it is compared with.

Studies: the resolution of the volume (1, 2, 3, 4 times smaller; the reference's is 2), the volume held in 8 bits (the game
has no float format: clamped, and scaled by 1/2 and 1/4 so that values above 1 survive), and the march's steps.
"""
import sys
from pathlib import Path

import numpy as np

sys.path.insert(0, str(Path(__file__).resolve().parent))
import moderngl  # noqa: E402

import shahed_volume_lib as L  # noqa: E402

W, H = 960, 540
CAMERAS = {"near": ((2.8, 1.62, -4.6), (0.0, 2.5, 0.0)), "mid": ((6.0, 1.62, -9.0), (0.0, 3.0, 0.0)),
           "far": ((13.0, 2.0, -15.0), (0.0, 4.0, 0.0))}
MOMENTS = ["0012", "0030", "0120", "0300", "0480"]
SEEDS = ["031", "077"]


def grain_filter(image):
    """4 x 4 box mean of an image (the frame is cropped to a multiple of 4)."""
    h, w = image.shape[0] // 4 * 4, image.shape[1] // 4 * 4
    return image[:h, :w].reshape(h // 4, 4, w // 4, 4, -1).mean(axis=(1, 3))


def stats(a, b, filtered=True):
    """Differences between two float images, as 8-bit images (after the grain filter unless told not to)."""
    if filtered:
        a, b = grain_filter(a), grain_filter(b)
    x, y = L.to_bytes(a).astype(np.int16), L.to_bytes(b).astype(np.int16)
    d = np.abs(x - y).max(axis=-1)
    return {"mean": float(np.abs(x - y).mean()), "p999": float(np.percentile(d, 99.9)), "max": int(d.max()),
            "gt2": float((d > 2).mean() * 100.0), "gt8": float((d > 8).mean() * 100.0)}


def quantiser(scale):
    """The volume as an 8-bit RGBA texture holds it: premultiplied colour divided by `scale`, clamped, rounded to 1/255."""
    def apply(volume):
        out = volume.copy()
        out[..., :3] = np.clip(out[..., :3] / scale, 0.0, 1.0)
        out[..., 3] = np.clip(out[..., 3], 0.0, 1.0)
        out = np.rint(out * 255.0) / 255.0
        out[..., :3] *= scale
        return out.astype("f4")
    return apply


def steps_edit(length, low, high):
    def edit(text):
        old = "int steps = int(clamp(ceil((t1 - t0) / 0.16), 10.0, 48.0));"
        assert old in text
        return text.replace(old, f"int steps = int(clamp(ceil((t1 - t0) / {length}), {low}.0, {high}.0));")
    return edit


def jitter_edit(text):
    """The same shader with another jitter pattern: a shifted coordinate in the hash."""
    old = "dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))"
    assert old in text
    return text.replace(old, "dot(gl_FragCoord.xy + vec2(37.0, 11.0), vec2(0.06711056, 0.00583715))")


def main():
    reference_dir, client_dir, noise_path, blast_dir, out_dir = sys.argv[1:6]
    out = Path(out_dir)
    out.mkdir(parents=True, exist_ok=True)
    ctx = moderngl.create_standalone_context(backend="egl")
    noise = L.noise_texture(ctx, noise_path)
    base = L.programs(ctx, reference_dir, client_dir)
    variants = {"reference rule 0.16 / 10..48": base}
    for label, edit in (("step 0.24 / 8..36", steps_edit(0.24, 8, 36)), ("step 0.32 / 8..28", steps_edit(0.32, 8, 28)),
                        ("step 0.16 / 10..32", steps_edit(0.16, 10, 32)), ("step 0.16 / 6..48", steps_edit(0.16, 6, 48)),
                        ("step 0.20 / 8..40", steps_edit(0.20, 8, 40))):
        variants[label] = L.programs(ctx, reference_dir, client_dir, edit)
    other = L.programs(ctx, reference_dir, client_dir, jitter_edit)
    rows = {}

    def add(study, label, a, b):
        rows.setdefault((study, label), []).append(stats(a, b))

    samples = []
    for camera, (position, target) in CAMERAS.items():
        frame = L.Frame(W, H, position, target)
        depth = L.depth_texture(ctx, frame.depth)
        for seed in SEEDS:
            for moment in MOMENTS:
                template = L.load_block(f"{blast_dir}/blast_{seed}_{moment}.bin")
                # the dearer image: the client's shader at full resolution, float volume, the reference's step rule
                _, truth = L.chain(ctx, base, "client", frame, template, noise, 1, depth_tex=depth)
                images = {}
                for scale in (2, 3, 4):
                    images[scale] = L.chain(ctx, base, "client", frame, template, noise, scale, depth_tex=depth)
                for scale in (2, 3, 4):
                    add("resolution (vs full)", f"1/{scale}", images[scale][1], truth)
                half = images[2][1]
                _, again = L.chain(ctx, other, "client", frame, template, noise, 2, depth_tex=depth)
                add("noise floor (other jitter, same setting)", "1/2", again, half)
                _, again_full = L.chain(ctx, other, "client", frame, template, noise, 1, depth_tex=depth)
                add("noise floor (other jitter, same setting)", "1/1", again_full, truth)
                for scale in (3, 4):
                    add("resolution (vs half)", f"1/{scale}", images[scale][1], half)
                for divisor in (1.0, 2.0, 4.0):
                    _, q = L.chain(ctx, base, "client", frame, template, noise, 2, quantise=quantiser(divisor), depth_tex=depth)
                    add("8-bit volume at 1/2 (vs float)", f"colour/{divisor:g}", q, half)
                for label, progs in variants.items():
                    if progs is base:
                        continue
                    _, img = L.chain(ctx, progs, "client", frame, template, noise, 2, depth_tex=depth)
                    add("steps at 1/2 (vs reference rule)", label, img, half)
                if camera == "mid" and seed == "031" and moment in ("0030", "0300"):
                    samples.append((f"{camera}_{seed}_{moment}", truth, half, images[3][1], images[4][1]))
        depth.release()
    print(f"{'study':36s} {'setting':30s} {'mean':>7s} {'p99.9':>7s} {'max':>5s} {'>2 %':>7s} {'>8 %':>7s}  (worst frame in brackets)")
    for (study, label), items in rows.items():
        mean = np.mean([i["mean"] for i in items])
        p999 = max(i["p999"] for i in items)
        mx = max(i["max"] for i in items)
        gt2 = np.mean([i["gt2"] for i in items])
        gt8 = np.mean([i["gt8"] for i in items])
        worst = max(i["gt2"] for i in items)
        print(f"{study:36s} {label:30s} {mean:7.3f} {p999:7.1f} {mx:5d} {gt2:7.3f} {gt8:7.3f}  (worst >2: {worst:.3f} %)")
    try:
        from PIL import Image
    except ImportError:
        return
    for name, truth, half, third, quarter in samples:
        tiles = [L.to_bytes(x)[::-1] for x in (truth, half, third, quarter)]
        diff = [np.clip(np.abs(L.to_bytes(x).astype(np.int16) - L.to_bytes(truth).astype(np.int16)) * 8, 0, 255).astype(np.uint8)[::-1]
                for x in (half, third, quarter)]
        top = np.concatenate(tiles, axis=1)
        bottom = np.concatenate([np.zeros_like(tiles[0])] + diff, axis=1)
        Image.fromarray(np.concatenate([top, bottom], axis=0)).save(out / f"study_{name}.png")


if __name__ == "__main__":
    main()
