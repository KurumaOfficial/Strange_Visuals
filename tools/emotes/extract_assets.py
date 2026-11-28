"""Extracts the emote and graffiti assets of the reference snapshot into the features-visuals module.

Run from the repository root with the references checked out next to it:
    python3 -I tools/emotes/extract_assets.py <refs>/_pulse_ref/PulseVisuals-1.21.11/src/main/resources/assets/pulse

Emotes: the two rigs are copied, each emote's action text, icon, props (mesh and texture) and
sound (mp3 converted to Ogg Vorbis by ffmpeg) are written out with an index; the sounds are
played by file, without a sounds.json. Graffiti: every
image is decoded (animated WebP frame by frame, as composited by the decoder), cropped to the
union of the pixels whose alpha is above 8 over all frames, scaled down to at most 256 pixels
on the long side with bilinear filtering, as the reference does at load, and saved as PNG
frames with their delays (20 ms at least, 100 ms when unset).
"""
import base64
import io
import json
import os
import subprocess
import sys
import tempfile

from PIL import Image

OUT = "modules/features-visuals/src/main/resources/assets/kuruma"
# Reference id -> stable key of the emote, its English name.
EMOTES = {
    162: ("mog", "I'll mog you"), 160: ("nowkie", "Nowkie"), 159: ("topless", "Topless"),
    158: ("scuba", "Scuba"), 157: ("floss", "Flexin"), 156: ("griddy", "Griddy"),
    121: ("twerk", "Twerk"), 120: ("squatkick", "Hopak"), 119: ("orangejustice", "2017"),
    118: ("gangnam", "Gangnam Style"), 117: ("crying", "Crying"), 116: ("sixseven", "67"),
    115: ("ldance", "L Dance"), 114: ("hype", "Victory Dance"),
}
GRAFFITI = {
    146: ("w", "W"), 147: ("barrier", "Barrier"), 148: ("question", "?"), 149: ("sword", "Sword"),
    150: ("crown", "Crown"), 151: ("ghost", "Ghost"), 152: ("newlogo", "New logo"),
    153: ("oldlogo", "Old logo"), 154: ("rap", "+RAP"), 155: ("fivesec", "5 SEC"),
    138: ("chinazes", "Chinazes"), 139: ("doubler", "Double R"), 140: ("ez", "EZ"),
    141: ("kawaii", "Kawaii"), 142: ("chotko", "Iba chotko"), 143: ("homelander", "Homelander"),
    144: ("meow", "Meow"), 145: ("sigma", "Sigma"), 129: ("owl", "Owl on a skipping rope"),
    128: ("sixseven", "67"), 127: ("rooster", "Rooster"),
}


def write(path, data):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "wb") as f:
        f.write(data)


def name_ru(raw, prefix):
    try:
        raw = raw.encode("latin-1").decode("utf-8")
    except (UnicodeEncodeError, UnicodeDecodeError):
        pass
    return raw[len(prefix):] if raw.startswith(prefix) else raw


def emotes(src, lang):
    for rig in ("default", "slim"):
        with open(os.path.join(src, "emotes/bobj", rig + ".bobj"), "rb") as f:
            write(f"{OUT}/emotes/rig/{rig}.bobj", f.read())
    bundle = json.load(open(os.path.join(src, "cache/emote_bundle.json"), encoding="utf-8"))
    index = []
    for entry in bundle["data"]:
        key, english = EMOTES[entry["id"]]
        write(f"{OUT}/emotes/clips/{key}.bobj", entry["bobj"].encode("utf-8"))
        write(f"{OUT}/textures/emote/icon/{key}.png", base64.b64decode(entry["icon_base64"]))
        props = []
        for n, prop in enumerate(entry.get("props") or []):
            write(f"{OUT}/emotes/props/{key}_{n}.bobj", prop["obj"].encode("utf-8"))
            write(f"{OUT}/textures/emote/prop/{key}_{n}.png", base64.b64decode(prop["texture"]))
            props.append(f"{key}_{n}")
        sound = None
        if entry.get("audio_base64"):
            with tempfile.TemporaryDirectory() as tmp:
                mp3 = os.path.join(tmp, "in." + entry.get("audio_ext", "mp3"))
                ogg = os.path.join(tmp, "out.ogg")
                write(mp3, base64.b64decode(entry["audio_base64"]))
                subprocess.run(["ffmpeg", "-loglevel", "error", "-i", mp3, "-map_metadata", "-1",
                                "-c:a", "libvorbis", "-q:a", "8", ogg], check=True)
                write(f"{OUT}/sounds/emote/{key}.ogg", open(ogg, "rb").read())
            sound = key
        index.append({"key": key, "action": entry["action"], "duration": entry["duration"],
                      "loop": bool(entry["looping"]), "props": props, "sound": sound})
        lang["ru"][f"emote.kuruma.{key}"] = name_ru(entry["name"], "Эмоция - ")
        lang["en"][f"emote.kuruma.{key}"] = english
    write(f"{OUT}/emotes/index.json", (json.dumps(index, indent=2) + "\n").encode("utf-8"))



def frames(data, ext):
    image = Image.open(io.BytesIO(data))
    out = []
    for i in range(getattr(image, "n_frames", 1)):
        image.seek(i)
        delay = image.info.get("duration", 0) if getattr(image, "n_frames", 1) > 1 else 0
        out.append((image.convert("RGBA").copy(), 100 if delay <= 0 else max(20, int(delay))))
    return out


def graffiti(src, lang):
    bundle = json.load(open(os.path.join(src, "cache/graffiti_bundle.json"), encoding="utf-8"))
    index = []
    for entry in bundle["data"]:
        key, english = GRAFFITI[entry["id"]]
        decoded = frames(base64.b64decode(entry["image_base64"]), entry.get("ext", "png"))
        box = None
        for image, _ in decoded:
            mask = image.getchannel("A").point(lambda a: 255 if a > 8 else 0).getbbox()
            if mask:
                box = mask if box is None else (min(box[0], mask[0]), min(box[1], mask[1]),
                                                max(box[2], mask[2]), max(box[3], mask[3]))
        delays = []
        for n, (image, delay) in enumerate(decoded):
            image = image.crop(box)
            longest = max(image.size)
            if longest > 256:
                scale = 256 / longest
                image = image.resize((max(1, round(image.width * scale)), max(1, round(image.height * scale))),
                                     Image.BILINEAR)
            buffer = io.BytesIO()
            image.save(buffer, "PNG", optimize=True)
            write(f"{OUT}/textures/graffiti/{key}/{n}.png", buffer.getvalue())
            delays.append(delay)
            size = image.size
        index.append({"key": key, "frames": len(decoded), "delays": delays if len(decoded) > 1 else [],
                      "width": size[0], "height": size[1]})
        lang["ru"][f"graffiti.kuruma.{key}"] = name_ru(entry["name"], "Граффити - ")
        lang["en"][f"graffiti.kuruma.{key}"] = english
    write(f"{OUT}/graffiti/index.json", (json.dumps(index, indent=2) + "\n").encode("utf-8"))


def main():
    src = sys.argv[1]
    lang = {"ru": {}, "en": {}}
    emotes(src, lang)
    graffiti(src, lang)
    print(json.dumps(lang, ensure_ascii=False, indent=2))


if __name__ == "__main__":
    main()
