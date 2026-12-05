"""Draws the still pictures of the Discord status (ADR-0421, ADR-0479) from the owner's New Year video.

    python tools/discord/season_art.py <video> <out folder>

The creeper face of the video is cut out of a few of its frames (each picture a different turn of the face),
recoloured for the season and set on a background that tells the frame's line:

  winter  1 snow falling      2 frost on the window   3 warm by the fireplace  4 long winter night
  spring  1 snow melting      2 first leaves          3 spring shower          4 flowers in bloom
  summer  1 sunny day         2 long summer noon      3 warm evening by a lake 4 fireflies at night
  autumn  1 golden leaves     2 autumn shower         3 harvest time           4 fog over the fields

Writes <season>_<1..4>.jpg (1024x1024) and the three small state pictures state_menu.png, state_single.png,
state_server.png (512x512). The name of a file without its extension is the key to upload it under.
ffmpeg comes from PATH or from the imageio_ffmpeg package; Pillow and numpy are needed.
"""
import math
import os
import random
import shutil
import subprocess
import sys
import tempfile

import numpy as np
from PIL import Image, ImageDraw, ImageFilter

SIZE = 1024
POSES = [0, 75, 150, 225, 300, 380, 460, 595]


def ffmpeg():
    found = shutil.which("ffmpeg")
    if found:
        return found
    import imageio_ffmpeg
    return imageio_ffmpeg.get_ffmpeg_exe()


def frame(video, index, folder):
    path = os.path.join(folder, f"pose{index}.png")
    subprocess.run([ffmpeg(), "-hide_banner", "-loglevel", "error", "-y", "-i", video, "-vf",
                    f"select=eq(n\\,{index}),scale={SIZE}:{SIZE}:flags=lanczos", "-frames:v", "1", path], check=True)
    return Image.open(path).convert("RGB")


def cut(picture):
    """The face's mask (0..1) and shading (0..1) out of a frame: green against a near-black background."""
    rgb = np.asarray(picture).astype(np.float32)
    r, g, b = rgb[..., 0], rgb[..., 1], rgb[..., 2]
    raw = ((g > 60) & (g > r * 1.3)).astype(np.uint8) * 255
    mask = Image.fromarray(raw).filter(ImageFilter.MinFilter(13)).filter(ImageFilter.MaxFilter(13))
    mask = mask.filter(ImageFilter.GaussianBlur(1.2))
    alpha = np.asarray(mask).astype(np.float32) / 255
    light = (0.3 * r + 0.59 * g + 0.11 * b)
    inside = light[alpha > 0.5]
    low, high = np.percentile(inside, 3), np.percentile(inside, 99)
    shade = np.clip((light - low) / max(1.0, high - low), 0, 1)
    return alpha, shade


def mix(a, b, t):
    return tuple(a[i] + (b[i] - a[i]) * t for i in range(3))


def gradient(top, bottom):
    t = np.linspace(0, 1, SIZE, dtype=np.float32)[:, None, None]
    top = np.array(top, np.float32)[None, None, :]
    bottom = np.array(bottom, np.float32)[None, None, :]
    return np.repeat(top + (bottom - top) * t, SIZE, axis=1)


def vignette(canvas, strength=0.55):
    y, x = np.mgrid[0:SIZE, 0:SIZE].astype(np.float32)
    d = np.sqrt((x - SIZE / 2) ** 2 + (y - SIZE / 2) ** 2) / (SIZE * 0.72)
    return canvas * (1 - strength * np.clip(d, 0, 1) ** 2)[..., None]


def layer():
    return Image.new("RGBA", (SIZE, SIZE), (0, 0, 0, 0))


def over(canvas, overlay, blur=0.0):
    if blur:
        overlay = overlay.filter(ImageFilter.GaussianBlur(blur))
    top = np.asarray(overlay).astype(np.float32)
    a = top[..., 3:4] / 255
    return canvas * (1 - a) + top[..., :3] * a


def glow(canvas, overlay, blur):
    top = np.asarray(overlay.filter(ImageFilter.GaussianBlur(blur))).astype(np.float32)
    return np.clip(canvas + top[..., :3] * (top[..., 3:4] / 255), 0, 255)


# --- things on the background ---------------------------------------------------------------------------------

def dots(rng, count, color, smallest, largest, alpha=(120, 255), area=(0, 0, SIZE, SIZE)):
    picture = layer()
    draw = ImageDraw.Draw(picture)
    for _ in range(count):
        x, y = rng.uniform(area[0], area[2]), rng.uniform(area[1], area[3])
        r = rng.uniform(smallest, largest)
        draw.ellipse((x - r, y - r, x + r, y + r), fill=color + (int(rng.uniform(*alpha)),))
    return picture


def frost(rng):
    picture = layer()
    draw = ImageDraw.Draw(picture)

    def branch(x, y, angle, length, width, depth):
        if depth == 0 or length < 6:
            return
        x2, y2 = x + math.cos(angle) * length, y + math.sin(angle) * length
        draw.line((x, y, x2, y2), fill=(225, 245, 255, 200), width=max(1, int(width)))
        for turn in (-0.7, 0.7):
            branch(x + (x2 - x) * 0.55, y + (y2 - y) * 0.55, angle + turn + rng.uniform(-0.2, 0.2),
                   length * 0.45, width * 0.7, depth - 1)
        branch(x2, y2, angle + rng.uniform(-0.3, 0.3), length * 0.72, width * 0.8, depth - 1)

    for cx, cy, base in ((0, 0, 0.8), (SIZE, 0, 2.35), (0, SIZE, -0.8), (SIZE, SIZE, -2.35)):
        for _ in range(7):
            branch(cx, cy, base + rng.uniform(-0.6, 0.6), rng.uniform(90, 170), 5, 6)
    return picture


def moon():
    picture = layer()
    draw = ImageDraw.Draw(picture)
    draw.ellipse((730, 90, 900, 260), fill=(240, 240, 220, 255))
    draw.ellipse((780, 70, 950, 240), fill=(0, 0, 0, 0))
    return picture


def drops(rng, count, color):
    picture = layer()
    draw = ImageDraw.Draw(picture)
    for _ in range(count):
        x, y, r = rng.uniform(0, SIZE), rng.uniform(0, SIZE), rng.uniform(6, 14)
        draw.ellipse((x - r, y - r, x + r, y + r), fill=color + (200,))
        draw.polygon(((x - r * 0.8, y - r * 0.4), (x + r * 0.8, y - r * 0.4), (x, y - r * 2.6)), fill=color + (200,))
    return picture


def leaves(rng, count, colors, smallest=14, largest=30):
    picture = layer()
    for _ in range(count):
        size = rng.uniform(smallest, largest)
        leaf = Image.new("RGBA", (int(size * 3), int(size * 3)), (0, 0, 0, 0))
        d = ImageDraw.Draw(leaf)
        c = rng.choice(colors)
        d.ellipse((size * 0.5, size * 1.1, size * 2.5, size * 1.9), fill=c + (235,))
        d.line((size * 0.3, size * 1.5, size * 2.6, size * 1.5), fill=tuple(int(v * 0.6) for v in c) + (235,), width=2)
        leaf = leaf.rotate(rng.uniform(0, 360), resample=Image.BICUBIC, expand=True)
        picture.alpha_composite(leaf, (int(rng.uniform(0, SIZE - leaf.width)), int(rng.uniform(0, SIZE - leaf.height))))
    return picture


def streaks(rng, count, color, slant=0.25, alpha=110):
    picture = layer()
    draw = ImageDraw.Draw(picture)
    for _ in range(count):
        x, y, length = rng.uniform(-200, SIZE), rng.uniform(-100, SIZE), rng.uniform(40, 110)
        draw.line((x, y, x + length * slant, y + length), fill=color + (alpha,), width=2)
    return picture


def flowers(rng, count, colors):
    picture = layer()
    draw = ImageDraw.Draw(picture)
    for _ in range(count):
        x, y, r = rng.uniform(0, SIZE), rng.uniform(0, SIZE), rng.uniform(10, 22)
        c = rng.choice(colors)
        turn = rng.uniform(0, math.tau)
        for petal in range(5):
            a = turn + petal * math.tau / 5
            px, py = x + math.cos(a) * r, y + math.sin(a) * r
            draw.ellipse((px - r * 0.7, py - r * 0.7, px + r * 0.7, py + r * 0.7), fill=c + (230,))
        draw.ellipse((x - r * 0.45, y - r * 0.45, x + r * 0.45, y + r * 0.45), fill=(255, 220, 90, 255))
    return picture


def rays(center, count, color, alpha):
    picture = layer()
    draw = ImageDraw.Draw(picture)
    cx, cy = center
    for ray in range(count):
        a = ray * math.tau / count
        w = math.tau / count * 0.28
        points = [(cx, cy)]
        for s in (a - w, a + w):
            points.append((cx + math.cos(s) * SIZE * 1.6, cy + math.sin(s) * SIZE * 1.6))
        draw.polygon(points, fill=color + (alpha,))
    return picture


def disc(center, radius, color, alpha=255):
    picture = layer()
    ImageDraw.Draw(picture).ellipse((center[0] - radius, center[1] - radius, center[0] + radius, center[1] + radius),
                                    fill=color + (alpha,))
    return picture


def ripples(rng, color):
    picture = layer()
    draw = ImageDraw.Draw(picture)
    for _ in range(60):
        y = rng.uniform(SIZE * 0.72, SIZE)
        x, length = rng.uniform(0, SIZE), rng.uniform(40, 180)
        draw.line((x, y, x + length, y), fill=color + (int(rng.uniform(60, 160)),), width=3)
    return picture


def wheat(rng, color):
    picture = layer()
    draw = ImageDraw.Draw(picture)
    for _ in range(46):
        x = rng.uniform(0, SIZE)
        top = rng.uniform(SIZE * 0.66, SIZE * 0.8)
        lean = rng.uniform(-30, 30)
        draw.line((x, SIZE, x + lean, top), fill=color + (230,), width=4)
        for k in range(6):
            t = k / 6
            px, py = x + lean * (1 - t * 0.1), top + t * 70
            draw.ellipse((px - 9, py - 5, px + 9, py + 7), fill=color + (240,))
    return picture


def mist(rng, color):
    picture = layer()
    draw = ImageDraw.Draw(picture)
    for _ in range(14):
        y = rng.uniform(SIZE * 0.25, SIZE)
        h = rng.uniform(40, 110)
        draw.ellipse((rng.uniform(-400, 200), y, rng.uniform(800, 1400), y + h), fill=color + (int(rng.uniform(40, 90)),))
    return picture


# --- the seasons ------------------------------------------------------------------------------------------------

# Per season: the face's dark and light colour, its glow, and per frame the background's top and bottom colours.
SEASONS = {
    "winter": ((40, 90, 120), (215, 245, 255), (120, 200, 255),
               [((10, 22, 40), (30, 60, 90)), ((14, 30, 52), (40, 80, 110)),
                ((30, 12, 8), (110, 45, 15)), ((2, 4, 16), (10, 18, 44))]),
    "spring": ((30, 95, 40), (190, 255, 170), (150, 255, 160),
               [((40, 60, 80), (80, 110, 90)), ((25, 55, 30), (70, 120, 60)),
                ((30, 42, 55), (55, 75, 85)), ((60, 35, 60), (120, 80, 110))]),
    "summer": ((90, 110, 20), (255, 250, 170), (255, 230, 120),
               [((40, 120, 200), (150, 210, 250)), ((200, 160, 60), (250, 220, 120)),
                ((90, 40, 90), (240, 120, 60)), ((4, 10, 30), (16, 30, 50))]),
    "autumn": ((110, 45, 10), (255, 200, 90), (255, 150, 60),
               [((60, 30, 10), (150, 80, 20)), ((35, 32, 38), (70, 60, 55)),
                ((90, 50, 10), (190, 120, 40)), ((70, 70, 72), (120, 118, 112))]),
}


def scenery(season, index, rng, canvas):
    """The background things of one frame, drawn onto the background before the face; returns canvas and the
    things to put in front of the face (or None)."""
    front = None
    if season == "winter":
        if index == 0:
            canvas = over(canvas, dots(rng, 260, (255, 255, 255), 2, 6), 1.2)
            front = dots(rng, 70, (255, 255, 255), 5, 11)
        elif index == 1:
            canvas = over(canvas, frost(rng), 0.8)
            canvas = glow(canvas, frost(rng), 6)
        elif index == 2:
            canvas = glow(canvas, disc((SIZE / 2, SIZE * 1.15), SIZE * 0.6, (255, 120, 30), 150), 120)
            front = dots(rng, 90, (255, 170, 60), 2, 6, area=(0, SIZE * 0.45, SIZE, SIZE))
        else:
            canvas = over(canvas, dots(rng, 300, (255, 255, 240), 1, 3, alpha=(80, 255)), 0.4)
            canvas = glow(canvas, moon(), 18)
            canvas = over(canvas, moon())
    elif season == "spring":
        if index == 0:
            canvas = over(canvas, drops(rng, 70, (170, 220, 255)), 0.8)
        elif index == 1:
            canvas = over(canvas, leaves(rng, 60, [(120, 210, 90), (90, 180, 70), (160, 230, 110)]), 0.6)
        elif index == 2:
            canvas = over(canvas, streaks(rng, 420, (190, 220, 255), 0.18, 120), 0.6)
            front = streaks(rng, 90, (210, 235, 255), 0.18, 150)
        else:
            canvas = over(canvas, flowers(rng, 55, [(255, 170, 210), (255, 255, 255), (250, 130, 180)]), 0.5)
    elif season == "summer":
        if index == 0:
            canvas = over(canvas, rays((SIZE * 0.12, SIZE * 0.1), 18, (255, 250, 210), 45), 6)
            canvas = glow(canvas, disc((SIZE * 0.12, SIZE * 0.1), 120, (255, 240, 170), 255), 40)
        elif index == 1:
            canvas = glow(canvas, disc((SIZE / 2, -SIZE * 0.1), SIZE * 0.55, (255, 245, 200), 200), 140)
            canvas = over(canvas, dots(rng, 120, (255, 255, 230), 2, 5, alpha=(60, 160)), 1)
        elif index == 2:
            canvas = glow(canvas, disc((SIZE / 2, SIZE * 0.74), 150, (255, 160, 70), 220), 60)
            canvas = over(canvas, ripples(rng, (255, 200, 140)), 1.5)
        else:
            canvas = glow(canvas, dots(rng, 70, (255, 230, 90), 4, 9), 10)
            front = dots(rng, 25, (255, 245, 150), 4, 8)
    else:
        if index == 0:
            canvas = over(canvas, leaves(rng, 70, [(240, 180, 40), (220, 120, 20), (250, 210, 80)]), 0.6)
            front = leaves(rng, 16, [(250, 190, 50), (230, 110, 20)], 22, 40)
        elif index == 1:
            canvas = over(canvas, streaks(rng, 460, (170, 170, 190), 0.3, 110), 0.6)
            canvas = over(canvas, leaves(rng, 18, [(180, 90, 30), (150, 70, 20)]), 0.8)
        elif index == 2:
            canvas = glow(canvas, disc((SIZE * 0.8, SIZE * 0.2), 110, (255, 190, 90), 230), 50)
            canvas = over(canvas, wheat(rng, (230, 180, 70)), 0.6)
        else:
            canvas = over(canvas, mist(rng, (220, 220, 220)), 24)
            front = mist(rng, (230, 230, 230))
    return canvas, front


def season_picture(season, index, pose):
    dark, light, halo, backs = SEASONS[season]
    rng = random.Random(f"{season}-{index}")
    canvas = gradient(*backs[index])
    canvas, front = scenery(season, index, rng, canvas)
    alpha, shade = cut(pose)
    halo_layer = Image.fromarray((alpha * 255).astype(np.uint8)).filter(ImageFilter.GaussianBlur(30))
    h = np.asarray(halo_layer).astype(np.float32)[..., None] / 255
    canvas = np.clip(canvas + np.array(halo, np.float32) * h * 0.55, 0, 255)
    dark_a, light_a = np.array(dark, np.float32), np.array(light, np.float32)
    face = dark_a + (light_a - dark_a) * shade[..., None]
    canvas = canvas * (1 - alpha[..., None]) + face * alpha[..., None]
    if front is not None:
        canvas = over(canvas, front, 1.0 if season != "autumn" or index != 3 else 30)
    canvas = vignette(canvas, 0.45)
    return Image.fromarray(np.clip(canvas, 0, 255).astype(np.uint8))


# --- the small state pictures -----------------------------------------------------------------------------------

def state_picture(kind):
    s = 512
    picture = Image.new("RGBA", (s, s), (0, 0, 0, 0))
    draw = ImageDraw.Draw(picture)
    draw.ellipse((8, 8, s - 8, s - 8), fill=(10, 26, 18, 255), outline=(60, 220, 120, 255), width=22)
    ink = (170, 255, 200, 255)
    if kind == "menu":
        for row in range(3):
            y = 170 + row * 78
            draw.rounded_rectangle((140, y, 372, y + 36), radius=18, fill=ink)
    elif kind == "single":
        draw.ellipse((196, 120, 316, 240), fill=ink)
        draw.rounded_rectangle((136, 262, 376, 400), radius=70, fill=ink)
        draw.rectangle((120, 360, 392, 420), fill=(10, 26, 18, 255))
    else:
        for row in range(3):
            y = 140 + row * 82
            draw.rounded_rectangle((136, y, 376, y + 64), radius=14, fill=ink)
            draw.ellipse((160, y + 22, 180, y + 42), fill=(10, 26, 18, 255))
            draw.rounded_rectangle((250, y + 26, 350, y + 38), radius=6, fill=(10, 26, 18, 255))
    return picture


def main():
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    video, out = sys.argv[1], sys.argv[2]
    os.makedirs(out, exist_ok=True)
    with tempfile.TemporaryDirectory() as folder:
        poses = {index: frame(video, index, folder) for index in POSES}
        for number, season in enumerate(SEASONS):
            for index in range(4):
                pose = poses[POSES[(number * 2 + index) % len(POSES)]]
                name = f"{season}_{index + 1}.jpg"
                season_picture(season, index, pose).save(os.path.join(out, name), quality=90, optimize=True)
                print(name)
    for kind in ("menu", "single", "server"):
        state_picture(kind).save(os.path.join(out, f"state_{kind}.png"), optimize=True)
        print(f"state_{kind}.png")


if __name__ == "__main__":
    main()
