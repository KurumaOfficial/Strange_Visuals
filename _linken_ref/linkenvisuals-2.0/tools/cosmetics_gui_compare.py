#!/usr/bin/env python3
"""Compare in-game Cosmetics GUI screenshot against reference mockup (1120x700).

Usage:
  python tools/cosmetics_gui_compare.py <capture.png> [--ref path/to/reference.png]

Outputs:
  - SSIM score and mean absolute error
  - tools/cosmetics-bench/diff.png (red = mismatch)
  - tools/cosmetics-bench/overlay.png (50% blend)
"""

from __future__ import annotations

import argparse
import sys
from pathlib import Path

try:
    from PIL import Image, ImageChops, ImageEnhance, ImageStat
except ImportError:
    print("Install Pillow: pip install pillow", file=sys.stderr)
    raise

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_REF = ROOT / "assets" / "reference" / "cosmetics-mockup.png"
FALLBACK_REF = Path(
    r"C:\Users\danse\.cursor\projects\c-Users-danse-OneDrive-LinkenVisuals-linken-visuals"
    r"\assets\c__Users_danse_AppData_Roaming_Cursor_User_workspaceStorage_empty-window_images"
    r"_image-7438b57a-92e2-4fce-93e1-7236c9353c11.png"
)
OUT_DIR = ROOT / "tools" / "cosmetics-bench"
DESIGN = (1120, 700)


def load_rgb(path: Path, size: tuple[int, int]) -> Image.Image:
    img = Image.open(path).convert("RGB")
    if img.size != size:
        img = img.resize(size, Image.Resampling.LANCZOS)
    return img


def ssim_simple(a: Image.Image, b: Image.Image) -> float:
    """Lightweight SSIM approximation via luminance correlation."""
    a_g = a.convert("L")
    b_g = b.convert("L")
    stat_a = ImageStat.Stat(a_g)
    stat_b = ImageStat.Stat(b_g)
    mean_a, mean_b = stat_a.mean[0], stat_b.mean[0]
    var_a, var_b = stat_a.var[0], stat_b.var[0]
    cov = ImageStat.Stat(ImageChops.multiply(a_g, b_g)).mean[0] - mean_a * mean_b
    c1, c2 = (0.01 * 255) ** 2, (0.03 * 255) ** 2
    num = (2 * mean_a * mean_b + c1) * (2 * cov + c2)
    den = (mean_a ** 2 + mean_b ** 2 + c1) * (var_a + var_b + c2)
    return float(num / den) if den else 0.0


def main() -> int:
    parser = argparse.ArgumentParser(description="Compare Cosmetics GUI to reference")
    parser.add_argument("capture", type=Path, help="In-game screenshot PNG")
    parser.add_argument("--ref", type=Path, default=None, help="Reference mockup PNG")
    parser.add_argument("--crop", action="store_true", help="Center-crop capture to 1120x700")
    args = parser.parse_args()

    ref_path = args.ref
    if ref_path is None:
        ref_path = DEFAULT_REF if DEFAULT_REF.exists() else FALLBACK_REF
    if not ref_path.exists():
        print(f"Reference not found: {ref_path}", file=sys.stderr)
        return 1
    if not args.capture.exists():
        print(f"Capture not found: {args.capture}", file=sys.stderr)
        return 1

    ref = load_rgb(ref_path, DESIGN)
    cap = Image.open(args.capture).convert("RGB")

    if args.crop or cap.size != DESIGN:
        # Center crop to design aspect if screenshot is full window
        target_w, target_h = DESIGN
        scale = max(target_w / cap.width, target_h / cap.height)
        nw, nh = int(cap.width * scale), int(cap.height * scale)
        cap = cap.resize((nw, nh), Image.Resampling.LANCZOS)
        left = (nw - target_w) // 2
        top = (nh - target_h) // 2
        cap = cap.crop((left, top, left + target_w, top + target_h))

    cap = cap.resize(DESIGN, Image.Resampling.LANCZOS)

    diff = ImageChops.difference(ref, cap)
    diff_stat = ImageStat.Stat(diff)
    mae = sum(diff_stat.mean) / 3.0
    score = ssim_simple(ref, cap)

    OUT_DIR.mkdir(parents=True, exist_ok=True)
    diff.save(OUT_DIR / "diff.png")
    overlay = Image.blend(ref, cap, 0.5)
    overlay.save(OUT_DIR / "overlay.png")
    cap.save(OUT_DIR / "capture-normalized.png")

    print(f"Reference : {ref_path}")
    print(f"Capture   : {args.capture}")
    print(f"Size      : {DESIGN[0]}x{DESIGN[1]}")
    print(f"SSIM      : {score:.4f}  (1.0 = identical)")
    print(f"MAE       : {mae:.2f}    (lower = closer)")
    print(f"Outputs   : {OUT_DIR}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
