# Builds the trailer: the owner's intro, a title card, the recorded clips with captions and crossfades, an end card,
# the intro's sound and then the generated music. Frames at 30 fps, 1280x720, H.264 + AAC.
import os, sys, shutil, subprocess, bisect
from PIL import Image, ImageDraw, ImageFont, ImageFilter, ImageEnhance
import imageio_ffmpeg
FF = imageio_ffmpeg.get_ffmpeg_exe()
REPO = 'C:/Users/gameg/Desktop/WeTTeA_Projects/Kuruma_Visuals'
CLIPS = 'C:/Users/gameg/AppData/Local/Temp/claude/s/724906727580/scratchpad/qa/clips'
HERE = os.path.dirname(os.path.abspath(__file__))
FRAMES = os.path.join(HERE, 'frames')
FPS = 30
W, H = 1280, 720
FONT_BOLD = REPO + '/modules/render/src/main/resources/assets/kuruma/fonts/inter_bold.ttf'
FONT_MED = REPO + '/modules/render/src/main/resources/assets/kuruma/fonts/inter_medium.ttf'
ACCENT = (125, 220, 90)

# name, from, to (seconds of the recording), caption
SHOTS = [
    ('title', 0.5, 4.5, 'Главное меню Strange Vanilla'),
    ('raven', 2.2, 11.6, 'Сцена ворона — новинка 2.1.0'),
    ('rudy', 0.5, 5.5, 'Персонаж «Руди»'),
    ('ninja', 0.5, 4.5, 'Поза «Бег ниндзя»'),
    ('cape', 0.5, 4.5, 'Волновой плащ и круги прыжка'),
    ('autumn', 0.5, 4.5, 'Шейдерная погода: осень'),
    ('halloween', 0.5, 4.5, 'Небо «Хэллоуин»'),
    ('menu3', 0.5, 3.5, 'Девять стилей меню'),
    ('menu5', 0.5, 3.5, 'Девять стилей меню'),
    ('menu6', 1.6, 4.6, 'Девять стилей меню'),
    ('menu7', 0.5, 3.5, 'Девять стилей меню'),
    ('wardrobe', 0.5, 3.5, 'Новый гардероб'),
    ('wardrobe2', 0.5, 3.5, 'Примерка без надевания'),
    ('trident', 0.5, 4.5, 'Анимации рук по клипам'),
    ('notify', 0.5, 3.5, 'Остров уведомлений'),
]
FADE = 8

def font(path, size):
    return ImageFont.truetype(path, size)

def caption(im, text):
    d = ImageDraw.Draw(im, 'RGBA')
    f = font(FONT_MED, 30)
    w = d.textlength(text, font=f)
    x, y = (W - w) / 2, H - 150
    d.rounded_rectangle((x - 18, y - 12, x + w + 22, y + 46), radius=26, fill=(10, 10, 14, 175))
    d.rounded_rectangle((x - 6, y + 4, x - 1, y + 30), radius=3, fill=ACCENT + (255,))
    d.text((x + 8, y), text, font=f, fill=(255, 255, 255, 255))
    return im

def card(background, lines, sub=None):
    im = background.filter(ImageFilter.GaussianBlur(14)) if background else Image.new('RGB', (W, H), (12, 12, 16))
    im = ImageEnhance.Brightness(im).enhance(0.45)
    d = ImageDraw.Draw(im, 'RGBA')
    big = font(FONT_BOLD, 92)
    total = sum(big.getbbox(l)[3] + 18 for l in lines)
    y = (H - total) // 2 - (30 if sub else 0)
    for l in lines:
        w = d.textlength(l, font=big)
        d.text(((W - w) / 2, y), l, font=big, fill=(255, 255, 255))
        y += big.getbbox(l)[3] + 18
    if sub:
        f = font(FONT_MED, 34)
        w = d.textlength(sub, font=f)
        d.text(((W - w) / 2, y + 12), sub, font=f, fill=ACCENT)
    return im

def clip_frames(name, start, end):
    folder = os.path.join(CLIPS, name)
    times = [float(x.replace(',', '.')) for x in open(os.path.join(folder, 'times.txt')).read().split()]
    out = []
    t = start
    while t < end and t <= times[-1]:
        i = min(bisect.bisect_left(times, t), len(times) - 1)
        out.append(os.path.join(folder, f'{i:05d}.jpg'))
        t += 1 / FPS
    return out

def main():
    shutil.rmtree(FRAMES, ignore_errors=True)
    os.makedirs(FRAMES)
    n = [0]
    def put(im):
        im.convert('RGB').save(os.path.join(FRAMES, f'{n[0]:05d}.jpg'), quality=93)
        n[0] += 1
    # 1. the owner's intro, 50 fps resampled to 30
    intro_dir = REPO + '/modules/features-client/src/main/resources/assets/kuruma/intro/frames'
    count = len([f for f in os.listdir(intro_dir) if f.endswith('.png')])
    k = 0.0
    last = None
    while int(k) < count:
        im = Image.open(os.path.join(intro_dir, f'{int(k):03d}.png')).convert('RGB').resize((W, H), Image.LANCZOS)
        put(im); last = im; k += 50 / FPS
    intro_frames = n[0]
    # hold the intro's last frame until its sound ends (8 s)
    while n[0] < 8 * FPS:
        put(last)
    # 2. title card over the first shot
    first = Image.open(clip_frames(SHOTS[0][0], SHOTS[0][1], SHOTS[0][1] + 0.1)[0])
    title = card(first, ['STRANGE VISUALS'], 'Версия 2.1.0 · Minecraft 1.21.11 · Fabric')
    for i in range(int(2.6 * FPS)):
        a = min(1.0, i / FADE)
        put(Image.blend(last, title, a) if a < 1 else title)
    previous = title
    # 3. the shots, each fading in from the last frame of the one before
    for name, start, end, text in SHOTS:
        frames = clip_frames(name, start, end)
        for i, path in enumerate(frames):
            im = caption(Image.open(path).convert('RGB'), text)
            if i < FADE:
                im = Image.blend(previous, im, (i + 1) / FADE)
            put(im)
            if i == len(frames) - 1:
                previous = im
    # 4. end card
    end_card = card(previous, ['STRANGE VISUALS 2.1.0'], 'Уже доступно')
    for i in range(int(4 * FPS)):
        a = min(1.0, (i + 1) / FADE)
        put(Image.blend(previous, end_card, a) if a < 1 else end_card)
    total = n[0] / FPS
    print('frames', n[0], 'seconds', round(total, 2))
    music_len = total - 7.6
    subprocess.run([sys.executable, os.path.join(HERE, 'music.py'), os.path.join(HERE, 'music.wav'), f'{music_len:.2f}'], check=True)
    out = sys.argv[1]
    cmd = [FF, '-y', '-framerate', str(FPS), '-i', os.path.join(FRAMES, '%05d.jpg'),
           '-i', REPO + '/modules/features-client/src/main/resources/assets/kuruma/intro/intro.ogg',
           '-i', os.path.join(HERE, 'music.wav'),
           '-filter_complex', '[2:a]adelay=7600|7600[m];[1:a][m]amix=inputs=2:duration=longest:normalize=0,afade=t=out:st=%.2f:d=2.5[a]' % (total - 2.6),
           '-map', '0:v', '-map', '[a]', '-vf', 'scale=in_range=pc:out_range=tv,format=yuv420p', '-c:v', 'libx264', '-preset', 'slow', '-crf', '19', '-pix_fmt', 'yuv420p',
           '-c:a', 'aac', '-b:a', '192k', '-t', f'{total:.2f}', '-movflags', '+faststart', out]
    subprocess.run(cmd, check=True, capture_output=True)
    print('written', out, os.path.getsize(out))

main()
