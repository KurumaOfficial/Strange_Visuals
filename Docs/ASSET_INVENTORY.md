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

### 1.2. TargetHud particle textures

| Куда Kuruma | Откуда Soup | Режим | Статус |
|---|---|---|---|
| `particles/star.png` | `textures/particles/star.png` | Stars | `PORTED` |
| `particles/hearts.png` | `textures/particles/heart.png` | Hearts | `PORTED` |
| `particles/bloom.png` | `textures/particles/firefly.png` | Bloom | `PORTED` |
| `particles/bloom_small.png` | `textures/particles/bloom/bloom_small.png` | Cube/Pyramid geometric glow | `PORTED` |
| `particles/blink.png` | `textures/particles/blink.png` | Blink | `PORTED` |
| `particles/coron.png` | `textures/particles/coron.png` | Coron | `PORTED` |
| `particles/dollar.png` | `textures/particles/dollar.png` | Dollar | `PORTED` |
| `particles/flame.png` | `textures/particles/flame.png` | Flame | `PORTED` |
| `particles/geometric.png` | `textures/particles/geometric.png` | Geometric | `PORTED` |
| `particles/snowflake.png` | `textures/particles/snowflake.png` | Snowflake | `PORTED` |
| `particles/logo.png` | `textures/particles/holo_3.png` | Logo | `PORTED` |
| `particles/virus.png` | `textures/particles/virus.png` | Virus | `PORTED` |
| `particles/legacy_logo.png` | `textures/vanilla/HOLO_OLD.png` | Legacy Logo | `PORTED` |
| `particles/sword.png` | `textures/vanilla/sword.png` | Sword | `PORTED` |
| `particles/trail.png` | `textures/particles/bloom/bloom.png` | Trinket screen trail | `PORTED` |
| `particles/glyph/*.png` | `textures/particles/glyph/*.png` | Glyph variants (11) | `PORTED` |
| `particles/glyph_alt/*.png` | `textures/particles/glyph_alt/*.png` | Things variants (14) | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/targethud/particles/`.

Soup draws these textures with additive blending (`SRC_ALPHA, ONE`). Kuruma converts each decoded
texture to RGBA (`alpha = a × max(r,g,b)`; grayscale masks become white RGB with luminance alpha) so
the same shape works through the vanilla `GUI_TEXTURED` alpha-blend path. Legacy Soup filenames
containing `holo` are renamed to `logo.png`/`legacy_logo.png`. Cube, Pyramid and Network2D are
geometry/line modes rendered through the `gui_solid` line primitive; they have no texture asset.

`bloom.png`, `star.png`, `logo.png`, `legacy_logo.png`, `sword.png` and the `glyph_alt/logo*.png`
variants were re-normalized to white RGB while preserving their alpha channel. They previously kept
the source grayscale RGB on top of the luminance alpha, which squared the glow under additive
blending. `TargetHudParticleAssetsTest` now pins the white-RGB convention for every textured mode.
`trail.png` is the separate opaque grayscale Soup `bloom.png` mask for Trinket's screen-blended trail;
it must stay opaque, because `ONE, ONE_MINUS_SRC_COLOR` reads RGB rather than alpha.
`bloom_small.png` is the separate white-RGB additive mask for Cube/Pyramid geometric glow, matching
Soup's `TargetHudParticle.renderBloomEffect`.

### 1.3. Potions header icon

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `potion.png` | `assets/minecraft/textures/potion.png` | Potions header icon | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/potions/`.

The source is the decoded 32×32 RGBA original from `texture_workdir/decoded/...`; effect icons are
not ported as assets and come from vanilla's `mob_effect` atlas through
`Gui.getMobEffectSprite`/`blitSprite`.

### 1.4. Inventory header icon

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `inv.png` | `assets/minecraft/textures/inv.png` | Inventory header icon | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/inventory/`.

The source is the decoded 32×32 RGBA original; the preview itself renders live inventory items, so no
item assets are ported for this feature.

### 1.5. PlayerInfo icons

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `bps.png` | `assets/minecraft/textures/bps.png` | BPS component icon | `PORTED` |
| `tps.png` | `assets/minecraft/textures/tps.png` | TPS component icon | `PORTED` |
| `xyz.png` | `assets/minecraft/textures/xyz.png` | XYZ component icon | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/playerinfo/`.

The decoded sources are 32×32 LA masks. They are converted to RGBA with white RGB and
`alpha = a × luminance` so the animated client color can tint them through `GUI_TEXTURED`, using the
same alpha-normalization rule as the TargetHud particle atlases.

### 1.6. CoolDowns header icon

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `clock.png` | `assets/minecraft/textures/clock.png` | CoolDowns header icon | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/cooldowns/`.

The decoded source is a 32×32 RGBA texture, tinted by the shared `IconStyle` through
`GUI_TEXTURED`.

`F022 ItemOverlay` ports no assets: the durability/cooldown bars are solid `GuiGraphics` fills,
the cooldown ring uses the shared SDF arc pipeline and the stack count uses the bundled Inter font
or the vanilla font.

`F035 Fog` ports no assets: it only rewrites the vanilla fog uniform.

`F043 AspectRatio` ports no assets: it only rewrites the vanilla projection matrix element.

`F034 Bright` ports no assets: it only rewrites the vanilla lightmap gamma.

`F037 Light` ports no assets: it only rewrites the vanilla lightmap color vectors.

`F038 Time` ports no assets: it only rewrites the vanilla client day-time value.

`F026 BlockHighLight` ports no assets: it reuses the vanilla block outline shape and the world
`debug_quads`/`lines` render types.

`F030 Hitboxes` ports no assets: it draws entity bounding boxes with the world
`debug_quads`/`lines` render types.

`F001 FakePlayer` ports no assets: it reuses the vanilla player model and a default/synthetic
profile skin.

### 1.8. EndCrystal texture

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `alt_crystal.png` | `assets/minecraft/textures/entity/alt_crystal.png` | End-crystal model texture | `PORTED` |

Location: `modules/features-client/src/main/resources/assets/kuruma_features_client/textures/entity/`.

The decoded source is a 256×128 LA mask and is used as-is through the vanilla `beaconBeam` render
type; the model's white glass/cube regions take the per-part color from the EndCrystal service.

### 1.7. Gps arrow and marker textures

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `arrow_fill.png` | `assets/minecraft/textures/arrows/arrow_fill.png` | Fill arrow | `PORTED` |
| `arrow_outline.png` | `assets/minecraft/textures/arrows/arrow_outline.png` | Outline arrow | `PORTED` |
| `loc.png` | `assets/minecraft/textures/loc.png` | World location marker | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/gps/`.

The decoded white RGBA masks are 512×512 (arrows) and 256×256 (marker); they are resampled to
128×128 and 64×64 with Lanczos before packaging, then tinted per vertex through `GUI_TEXTURED`.
The reduction keeps the 16–32 px on-screen sizes crisp and avoids the large-texture GUI blit path
that did not render on 1.21.11.

The Soup copies ship with a corrupted PNG signature in `assets/minecraft/textures/*.png`; the
decoded originals from the same Soup distribution (`texture_workdir/decoded/...`) are used instead.
Kuruma-owned file names avoid the forbidden legacy `Holo` identifier.

License: the Soup source distribution does not declare a per-asset license. The assets are ported
under constitution §4.1 (visual parity assets) as an owner-approved port scope; a formal license
line for the final distribution remains an owner decision.

### 1.9. HitSounds / KillEffect sounds

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `assets/minecraft/sounds.json` | `assets/minecraft/sounds.json` | 16 hit + 7 kill + 2 module entries | `PORTED` |
| `assets/minecraft/sounds/*.ogg` | `assets/minecraft/sounds/*.ogg` | 16 hit sounds | `PORTED` |
| `assets/minecraft/sounds/kill_sounds/*.ogg` | `assets/minecraft/sounds/kill_sounds/*.ogg` | 7 kill sounds | `PORTED` |
| `assets/minecraft/sounds/module_*.ogg` | `assets/minecraft/sounds/module_*.ogg` | 2 module toggle sounds | `PORTED` |

Location: `modules/features-client/src/main/resources/assets/minecraft/`.

Hit files: `trinket_hit`, `8bit`, `glass`, `drum_bass`, `aimbooster_hit`, `plastic_ball`, `blip`,
`pop`, `bell`, `bonk`, `bubble`, `get`, `magic_pok`, `off`, `on`, `squish`. Kill files:
`abmiss`, `critow`, `final_blink`, `final_pok`, `neptune`, `rust_headshot`, `whii`. Module files:
`module_enable`, `module_disable`. The JSON keeps only these entries; Minecraft merges it with the
vanilla `sounds.json` from other resource packs. `KillSoundType` recreates Soup's
`minecraft:kill_sounds/*` identifiers and registers them once from
`KillEffectFeature.onRegister`; `NotificationSound` recreates the two `minecraft:module_*`
identifiers for `NotificationsFeature`.

### 1.10. HitBubbles / JumpCircles circle masks

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `default.png` | `assets/minecraft/textures/circles/circle.png` | Default bubble/circle | `PORTED` |
| `bold.png` | `assets/minecraft/textures/circles/circle_bold.png` | Bold bubble/circle | `PORTED` |
| `portal.png` | `assets/minecraft/textures/circles/portal.png` | Portal bubble/circle | `PORTED` |
| `aura.png` | `assets/minecraft/textures/circles/holo.png` | Aura bubble/circle | `PORTED` |

Location: `modules/features-client/src/main/resources/assets/kuruma_features_client/textures/circles/`.

The decoded Soup sources are 512×512 white-on-black masks. Kuruma stores them as white RGB with
luminance alpha and consumes them through `kuruma:pipeline/particle_additive`, so the white core
accumulates like Soup's grayscale-opaque originals without a black background. `F040 HitBubbles` and
`F031 JumpCircles` share the same four masks and the shared `WorldBillboard` helpers; JumpCircles
defaults to `default.png`. The Soup `Holo` filename/style is renamed `Aura` under the Kuruma naming
rule.

`F027 ChinaHat` ports no texture assets: the cone, gradient and brim outline are generated geometry.
`F048 NameProtect` ports no assets; it rewrites rendered strings through the existing text pipeline.
`F045 HandTweaks` ports no assets; it only transforms the vanilla first-person item pose.

### 1.11. Trails tail texture

Trails Tail reuses `firefly.png` with the same additive textured pipeline as the AmbientParticles
firefly trail. Soup also uses `assets/minecraft/textures/particles/firefly.png` for both, so no
separate Kuruma tail copy is shipped. The ribbon itself is untextured: `trail_ribbon` draws
`POSITION_COLOR` quads through the texture-free `core/gui_solid` shader.

### 1.12. TargetRender textures

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `legacy/amongus.png` | `textures/legacy/amongus.png` | Amogus | `PORTED` |
| `legacy/bo.png` | `textures/legacy/bo.png` | Bo | `PORTED` |
| `legacy/capture.png` | `textures/legacy/capture.png` | Capture (default) | `PORTED` |
| `legacy/jeka.png` | `textures/legacy/jeka.png` | Jeka | `PORTED` |
| `legacy/marker.png` | `textures/legacy/marker.png` | Marker | `PORTED` |
| `legacy/scifi.png` | `textures/legacy/scifi.png` | Scifi | `PORTED` |
| `legacy/simple.png` | `textures/legacy/simple.png` | Simple | `PORTED` |
| `legacy/skull.png` | `textures/legacy/skull.png` | Skull | `PORTED` |
| `legacy/vegas.png` | `textures/legacy/vegas.png` | Vegas | `PORTED` |
| `legacy/rockfly.png` | `textures/legacy/rockfly.png` | Rockfly | `PORTED` |
| `ghost/bloom.png` | `textures/particles/bloom/bloom.png` | Ghost Bloom | `PORTED` |
| `ghost/bloom_soft.png` | `textures/particles/bloom/bloom_soft.png` | Ghost Soft (default) | `PORTED` |

Location: `modules/features-client/src/main/resources/assets/kuruma_features_client/textures/targetrender/`.

The decoded Soup sources are opaque black-background masks. Kuruma keeps the original grayscale RGB
and restores opaque alpha, so the masks match Soup's luminance under the additive
`particle_additive` and screen `particle_smoke` pipelines. No Soup `legacy` filename contains the
forbidden legacy name. `F028 FriendsTargetRender` reuses the same Legacy and Ghost texture set
through the shared style renderer; it adds no assets of its own.

### 1.13. World particle masks

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `star.png` | `textures/particles/star.png` | Stars | `PORTED` |
| `heart.png` | `textures/particles/heart.png` | Hearts | `PORTED` |
| `bloom_small.png` | `textures/particles/bloom/bloom_small.png` | Bloom | `PORTED` |
| `firefly.png` | `textures/particles/firefly.png` | Firefly | `PORTED` |
| `blink.png` | `textures/particles/blink.png` | Blink | `PORTED` |
| `coron.png` | `textures/particles/coron.png` | Coron | `PORTED` |
| `dollar.png` | `textures/particles/dollar.png` | Dollar | `PORTED` |
| `flame.png` | `textures/particles/flame.png` | Flame | `PORTED` |
| `geometric.png` | `textures/particles/geometric.png` | Geometric | `PORTED` |
| `snowflake.png` | `textures/particles/snowflake.png` | Snowflake | `PORTED` |
| `logo.png` | `textures/particles/holo_3.png` | Logo | `PORTED` |
| `virus.png` | `textures/particles/virus.png` | Virus | `PORTED` |
| `legacy_logo.png` | `textures/vanilla/holo_old.png` | Legacy Logo | `PORTED` |
| `sword.png` | `textures/vanilla/sword.png` | Sword | `PORTED` |
| `glyph/*.png` | `textures/particles/glyph/*.png` | Glyph (11) | `PORTED` |
| `glyph_alt/*.png` | `textures/particles/glyph_alt/*.png` | Things (14) | `PORTED` |

Location: `modules/features-client/src/main/resources/assets/kuruma_features_client/textures/particles/`.

The masks are stored as white RGB + alpha, except `firefly.png`, which keeps Soup's grayscale RGB
with opaque alpha. The shared `ParticleRenderer` consumes them through the additive
`kuruma:pipeline/particle_additive`; Cube/Pyramid/Network are geometry and have no textures.
`F042 TotemParticles`, `F041 HitParticles`, `F039 AmbientParticles` and `F047 KillEffect` use this
texture set and the shared Glyph/Things pools. `star.png`, `bloom_small.png`, `logo.png`,
`sword.png`, `glyph_alt/logo.png` and `glyph_alt/logo_2.png` were normalized to white RGB so the
additive blend matches Soup's grayscale-opaque originals. Soup's `glyph_alt/holo.png` and
`glyph_alt/holo_2.png` are packaged as `logo.png` and `logo_2.png` to keep Kuruma naming; the
`ParticleGlyphs` pools reference only the packaged names and a test verifies every file exists.

### 1.14. Notifications bell

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `bell.png` | `assets/minecraft/textures/bell.png` | Notification icon | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/notifications/`.

The decoded source is a 32×32 RGBA icon. It is drawn through `RenderPipelines.GUI_TEXTURED` at 8×8
and tinted by the shared `IconStyle`, matching Soup's `textures/bell.png` notification icon.

### 1.15. HotKeys icon

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `keys.png` | `assets/minecraft/textures/keys.png` | HotKeys header icon | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/hotkeys/`.

The decoded source is a 32×32 RGBA keyboard icon, drawn at 8×8 through `RenderPipelines.GUI_TEXTURED`
and tinted by `IconStyle`.

### 1.16. Trinket icons

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `atom.png` | `assets/minecraft/textures/trinket/atom.png` | Atom (default) | `PORTED` |
| `ball.png` | `assets/minecraft/textures/trinket/ball.png` | Ball | `PORTED` |
| `banana.png` | `assets/minecraft/textures/trinket/banana.png` | Banana | `PORTED` |
| `cat.png` | `assets/minecraft/textures/trinket/cat.png` | Cat | `PORTED` |
| `donut.png` | `assets/minecraft/textures/trinket/donut.png` | Donut | `PORTED` |
| `flame.png` | `assets/minecraft/textures/trinket/flame.png` | Flame | `PORTED` |
| `flower.png` | `assets/minecraft/textures/trinket/flower.png` | Flower | `PORTED` |
| `gem.png` | `assets/minecraft/textures/trinket/gem.png` | Gem | `PORTED` |
| `ghost.png` | `assets/minecraft/textures/trinket/ghost.png` | Ghost | `PORTED` |
| `mctiers.png` | `assets/minecraft/textures/trinket/mctiers.png` | MCTiers | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/trinket/`.

The nine regular icons are 64×64 RGBA; the MCTiers icon is 32×32 `LA`. `F049 Trinket` draws them
through `RenderPipelines.GUI_TEXTURED` at the configured 8–32 px icon size and tints them with the
active client color or the custom icon color. The bounce trail and particle modes reuse the TargetHud
atlases in section 1.2; no additional Trinket particle assets are shipped. Soup's 3D Bloom glow uses
`textures/particles/bloom/bloom_small.png`; the shared `bloom_small.png` atlas is drawn behind
Cube/Pyramid particles at Soup's `5 × size` scale. The screen-blended trail uses the separate
opaque `trail.png` mask, so the additive glow and screen trail do not fight over one asset. The blend
and render order now follow Soup's additive particles, screen trail and deferred Cube/Pyramid passes.

### 1.17. TabList client-user badge

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `badge.png` | `assets/minecraft/textures/holo.png` | Client-user badge | `PORTED` |

Location: `modules/features-hud/src/main/resources/assets/kuruma_features_hud/textures/hud/tablist/`.

The 256×256 RGBA badge is drawn at 10×10 px through `RenderPipelines.GUI_TEXTURED` and tinted by the
active theme color with `0.9` alpha. Soup's role-specific `role/rat.png` badge and animated role
gradient are not ported yet; the local client-user list is the badge source.

---

### 1.18. HandsShader shaders

| Файл Kuruma | Источник Soup | Назначение | Статус |
|---|---|---|---|
| `solid.fsh` | `assets/holo/shaders/hand/solid.fsh` | Solid gradient | `PORTED` |
| `chroma.fsh` | `assets/holo/shaders/hand/chroma.fsh` | Chroma | `PORTED` |
| `balatro.fsh` | `assets/holo/shaders/hand/balatro.fsh` | Balatro | `PORTED` |
| `smoke.fsh` | `assets/holo/shaders/hand/smoke.fsh` | Smoke | `PORTED` |
| `stripes.fsh` | `assets/holo/shaders/hand/stripes.fsh` | Stripes | `PORTED` |
| `snow.fsh` | `assets/holo/shaders/hand/snow.fsh` | Snow | `PORTED` |
| `glow.fsh` | `assets/holo/shaders/hand/glow.fsh` | Glow | `PORTED` |
| `glass.fsh` | `assets/holo/shaders/hand/glass.fsh` | Glass | `PORTED` |
| `blend.fsh` | `assets/holo/shaders/hand/blend.fsh` | Dual blend | `PORTED` |
| `composite.fsh` | Kuruma composite pass | Alpha composite | `PORTED` |

Location: `modules/features-client/src/main/resources/assets/kuruma_features_client/shaders/hand/`.
The ports share a std140 `HandUniforms` block, use `#moj_import <minecraft:globals.glsl>` for
time/screen size and rely on the vanilla `core/screenquad` vertex shader. The Soup `.vsh` files are
not copied.

---

## 2. Fonts

Inter/Inter Bold atlases are generated offline from the bundled OFL-licensed Inter fonts by
`tools/FontAtlasGenerator.java`. No AWT is used at runtime.

---

## 3. Generated textures

The HSV picker hue/alpha strips are generated offline by `tools/ColorStripGenerator.java`; they are
Kuruma-generated rather than Soup asset copies.
