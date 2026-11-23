#!/usr/bin/env python3

"""Convert MoreCosmetics Bedrock models into LinkenVisuals cosmetic assets."""



from __future__ import annotations



import base64

import json

from pathlib import Path



ROOT = Path(__file__).resolve().parents[1]

SOURCE_DIR = ROOT / "run" / "MoreCosmetics" / "data" / "models"

OUT_MODELS = ROOT / "src" / "main" / "resources" / "assets" / "linkenvisuals" / "cosmetics" / "models"

OUT_TEXTURES = ROOT / "src" / "main" / "resources" / "assets" / "linkenvisuals" / "textures" / "cosmetics" / "models"



MAPPING: dict[str, str] = {

    "hat_crown": "1.json",

    "hat_halo": "21.json",

    "hat_horns": "7.json",

    "hat_cap": "3.json",

    "wings_angel": "24.json",

    "wings_demon": "23.json",

}





def convert_one(target_name: str, source_file: Path) -> None:

    data = json.loads(source_file.read_text(encoding="utf-8"))

    category = data.get("category", 1)

    anchor = "body" if category == 5 else "head"



    payload = {

        "source": "morecosmetics",

        "texture": f"linkenvisuals:cosmetics/models/{target_name}.png",

        "anchor": anchor,

        "category": category,

        "x": float(data.get("x", 0.0) or 0.0),

        "y": float(data.get("y", 0.0) or 0.0),

        "z": float(data.get("z", 0.0) or 0.0),

        "scale": float(data.get("scale", 1.0) or 1.0),

        "yaw": float(data.get("yaw", 0.0) or 0.0),

        "pitch": float(data.get("pitch", 0.0) or 0.0),

        "roll": float(data.get("roll", 0.0) or 0.0),

        "previewY": float(data.get("previewY", 0.5) or 0.5),

        "previewScale": float(data.get("previewScale", 1.0) or 1.0),

        "geometry": data.get("model") or {},

    }



    animation = data.get("animation")

    if animation:

        payload["animation"] = animation



    texture_b64 = data.get("texture")

    if texture_b64:

        OUT_TEXTURES.mkdir(parents=True, exist_ok=True)

        (OUT_TEXTURES / f"{target_name}.png").write_bytes(base64.b64decode(texture_b64))



    OUT_MODELS.mkdir(parents=True, exist_ok=True)

    (OUT_MODELS / f"{target_name}.json").write_text(

        json.dumps(payload, ensure_ascii=False, indent=2),

        encoding="utf-8",

    )

    print(f"Converted {source_file.name} -> {target_name}")





def main() -> None:

    if not SOURCE_DIR.is_dir():

        raise SystemExit(f"MoreCosmetics models not found: {SOURCE_DIR}")



    for target_name, source_name in MAPPING.items():

        source_file = SOURCE_DIR / source_name

        if not source_file.is_file():

            raise SystemExit(f"Missing source model: {source_file}")

        convert_one(target_name, source_file)



    print("Done.")





if __name__ == "__main__":

    main()

