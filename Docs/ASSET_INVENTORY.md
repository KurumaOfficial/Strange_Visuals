# ASSET_INVENTORY — визуальные ассеты

> **Статус:** `ACTIVE`  
> **Правило:** каждый ассет, перенесённый из Soup, фиксируется с источником и назначением.

---

## 1. Watermark icons

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `frame.png` | `assets/minecraft/textures/frame.png` | FPS component icon | `PORTED` |
| `user.png` | `assets/minecraft/textures/user.png` | User component icon | `PORTED` |
| `server.png` | `assets/minecraft/textures/server.png` | Server IP component icon | `PORTED` |
| `ping.png` | `assets/minecraft/textures/ping.png` | Ping component icon | `PORTED` |
| `ram.png` | `assets/minecraft/textures/ram.png` | Memory component icon | `PORTED` |
| `cpu.png` | `assets/minecraft/textures/cpu.png` | CPU component icon | `PORTED` |
| `role_user.png` | `assets/minecraft/textures/role/user.png` | Default role icon | `PORTED` |
| `client_icon.png` | `assets/minecraft/textures/particles/holo_3.png` | ClientIcon component | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/watermark/`.

### 1.1. HotBar status icons

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `hp.png` | `assets/minecraft/textures/hotbar/hp.png` | Health bar icon | `PORTED` |
| `armor.png` | `assets/minecraft/textures/hotbar/armor.png` | Armor bar icon | `PORTED` |
| `food.png` | `assets/minecraft/textures/hotbar/food.png` | Hunger bar icon | `PORTED` |
| `air.png` | `assets/minecraft/textures/hotbar/air.png` | Air bar icon | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/hotbar/`.

### 1.2. TargetHud particle texture

| Куда Kuruma | Откуда Soup | Назначение | Статус |
|---|---|---|---|
| `star.png` | `assets/minecraft/textures/particles/star.png` | TargetHud Stars particle | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/targethud/`.

The Soup star texture is an RGB glow drawn with additive blending (`SRC_ALPHA, ONE`). Kuruma
normalizes it to RGBA (`alpha = max(r,g,b)`) so the same shape works through the vanilla
`GUI_TEXTURED` alpha-blend path. This is a generated alpha conversion of the ported asset, not a
redraw. The other 17 Soup TargetHud particle textures are not ported yet.

The Soup copies ship with a corrupted PNG signature in `assets/minecraft/textures/*.png`; the
decoded originals from the same Soup distribution (`texture_workdir/decoded/...`) are used instead.
Kuruma-owned file names avoid the forbidden legacy `Holo` identifier.

License: the Soup source distribution does not declare a per-asset license. The assets are ported
under constitution §4.1 (visual parity assets) as an owner-approved port scope; a formal license
line for the final distribution remains an owner decision.

---

## 2. Fonts

Inter/Inter Bold atlases are generated offline from the bundled OFL-licensed Inter fonts by
`tools/FontAtlasGenerator.java`. No AWT is used at runtime.

---

## 3. Generated textures

The HSV picker hue/alpha strips are generated offline by `tools/ColorStripGenerator.java`; they are
Kuruma-generated rather than Soup asset copies.
