# PARITY_MATRIX — 50 фич Soup

> **Статус:** `ACTIVE` — Phase 0 infrastructure `INFRA-01/02/03/04/05/06/07/08/09/10/11/12/13/14/15` DONE; GUI Theme 1 shell DONE; `F001`/`F002`/`F003`/`F005`/`F006`/`F007`/`F008`/`F009`/`F010`/`F012`/`F013`/`F015`/`F016`/`F017`/`F018`/`F019`/`F020`/`F021`/`F022`/`F023`/`F025`/`F026`/`F027`/`F030`/`F031`/`F032`/`F033`/`F034`/`F035`/`F036`/`F037`/`F038`/`F039`/`F040`/`F041`/`F042`/`F043`/`F044`/`F045`/`F046`/`F047`/`F048` in progress; `F004`/`F024` blocked; 0/50 parity-proven.<br>
> **Правило:** статус фичи меняется только после golden screenshot + теста.<br>
> **Источник:** Soup Visuals `3.0.0-beta`; количества настроек — из аудита RECODE, помечены `~`, если приблизительны.

---

## 1. Легенда

| Статус | Значение |
|---|---|
| `NOT_STARTED` | Код ещё не начат |
| `IN_PROGRESS` | Реализация начата, паритет не доказан |
| `PARITY` | Golden diff = 0, тесты зелёные |
| `BLOCKED` | Нужна инфраструктура/миксин/ассет |
| `DESCoped` | Явно вырезано с ADR |

Приоритеты:

- `P0` — ядро идентичности, нужно для MVP.
- `P1` — важные HUD/world/other.
- `P2` — вторичные/сложные.
- `P3` — visuals, самый высокий риск.

---

## 2. Client

| ID | Фича | Настроек | Приоритет | Статус | Примечание |
|---|---|---:|---|---|---|
| F001 | FakePlayer | 4 | P2 | `IN_PROGRESS` | `kuruma-features-client`; all 4 Soup settings (`autototem=false`, `regen=true`, `invisibility=false`, empty armor multiselect); `FakePlayerEntity extends RemotePlayer` spawned client-side with a synthetic `[Fake]` profile, no gravity/physics, no pushing/projectiles; `AttackEntityCallback` cancels the real attack and applies Soup damage (item table, strength/weakness, crit), hurt animation, sounds, crit particles and offhand-totem pop; damage/regen/armor/invisibility tick; golden `tests/golden/kuruma-1.21.11/other/fakeplayer/default.png`; Soup disables the module on dummy death while Kuruma keeps it enabled with no dummy until toggled; Soup 1.21.4 golden diff pending |
| F002 | KeyBind | 1 | P2 | `IN_PROGRESS` | `kuruma-features-client`; Soup's single `openmenu` bind (default `0`/GLFW `0`) as the new `KEYBIND` setting type, always-on with no GUI checkbox; `KeyInputService` dispatches GLFW events and the `MenuService` opens `Theme1Screen` only from the world with no screen; the Theme 1 row captures a key press (Esc cancels) and shows its GLFW name; no Soup 1.21.4 keybind file comparison yet |
| F003 | Language | 1 | P0 | `IN_PROGRESS` | en/ru; settings/config/localization + GUI row готовы, golden diff pending |
| F004 | StyleSwitcher | 2 | P0 | `BLOCKED` | В Soup 3.0.0-beta исходник StyleSwitcher/GUI-HUD theme registry отсутствует: темы жёстко заданы, `Theme` управляет только палитрами. Нужен owner decision: ADR на вырезание или указание версии-источника |
| F005 | Theme | 12 | P0 | `IN_PROGRESS` | 12 настроек по факту Soup; palettes/ThemeService/config + GUI rows готовы; Theme 1 HSV color window (SV/hue/alpha/HEX/33 swatches) реализовано; Soup golden diff и полный text-editor selection/clipboard pending |

## 3. HUD Draggable

| ID | Фича | Настроек | Приоритет | Статус | Примечание |
|---|---|---:|---|---|---|
| F006 | Armor | 0 | P0 | `IN_PROGRESS` | `kuruma-features-hud`, Soup hotbar-slice layout, 4 armor slots, persisted enable; `tests/golden/kuruma-1.21.11/hud/armor/default.png`; Soup 1.21.4 golden diff pending |
| F007 | BossBars | 0 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; no Soup settings, centred 156×3.5 bars with 18 px names and 22 px rows, Soup color table, track/20% wash/80% progress layers, right cap squared while growing; vanilla overlay suppressed through `VanillaHudElement.BOSS_BARS` + `BossBarHudMixin`, live events exposed by the `BossBarSource` accessor; default baseline `tests/golden/kuruma-1.21.11/hud/bossbars/default.png`; Soup 1.21.4 golden diff pending |
| F008 | Consumable | 5 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; Soup 5 settings (`itemtypes` multi-select of 13 items with four defaults, `layout` Line/Column/Table, `showcount=true`, `scale=1.0` in `[0.5,2.0]`, `showbackground=true`); live inventory counts with scaled item cells and stack overlays; default `400,200`; default baseline `tests/golden/kuruma-1.21.11/hud/consumable/default.png`, Table/1.5 baseline `.../consumable/table.png`; Soup 1.21.4 golden diff pending |
| F009 | CoolDowns | 2 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; Soup 2 settings (`showheader`, `darkenheader`), Potions-style panel at `120,10`, 11 px rows with half-scale item icons, names, right-aligned remaining time, 150 ms row fade and Soup's green blink at ≤5 s; cooldown packets flow through `CooldownFeedService` + `ClientPacketListenerMixin`, group resolved to an inventory stack; default baseline `tests/golden/kuruma-1.21.11/hud/cooldowns/default.png`; Soup 1.21.4 golden diff pending |
| F010 | HotBar | 5 | P0 | `IN_PROGRESS` | `kuruma-features-hud`; Soup 182×22 panel, 20×20 selection, 9 slots, offhand, exp level, Default/Bars status modes; default baseline `tests/golden/kuruma-1.21.11/hud/hotbar/default.png`; Soup 1.21.4 golden diff pending |
| F011 | HotKeys | 3 | P1 | `NOT_STARTED` | Active/All |
| F012 | Inventory | 2 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; Soup 2 settings (`showheader`, `darkenheader`), fixed 123×63 panel or 123×47 without header, 16 px header, 9×3 main-inventory grid (slots 9–35) at 13 px step and half-size items with stack decorations; default baseline `tests/golden/kuruma-1.21.11/hud/inventory/default.png`; Soup 1.21.4 golden diff pending |
| F013 | ModulesList | 6 | P0 | `IN_PROGRESS` | `kuruma-features-hud`; Soup 6 settings, enabled-module rows, HUD/World labels, Length/Settings Count sorting, 100 ms slide/fade, side-line gradient; default top-right `guiWidth-105,3`; default baseline `tests/golden/kuruma-1.21.11/hud/moduleslist/default.png`; Soup 1.21.4 golden diff pending |
| F014 | Notifications | 0 | P1 | `NOT_STARTED` | max 12 |
| F015 | PlayerInfo | 6 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; all 6 Soup settings, `Horizontal`/`Vertical` + `Mono`/`Split`, background, colored/gradient separators (horizontal Mono only), multi-select BPS/TPS/XYZ, 15 px text with 8 px animated client-color icons, 300 px greedy wrapping, 250 ms vertical chat fade; TPS measured from `ClientboundSetTimePacket` via `ServerTpsService` + `ClientPacketListenerMixin`; default baseline `tests/golden/kuruma-1.21.11/hud/playerinfo/default.png`; Soup 1.21.4 golden diff pending |
| F016 | Potions | 4 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; Soup 4 settings (`showheader`, `darkenheader`, `romannumerals`, `coloredeffects`), 80×23 minimum panel, 16 px header + 13 px rows, vanilla mob-effect sprites, `m:ss` duration with `**:**` over 60 min, beneficial/harmful colors, 150 ms row fade; default baseline `tests/golden/kuruma-1.21.11/hud/potions/default.png`; Soup 1.21.4 golden diff pending |
| F017 | ScoreBoard | 2 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; Soup 2 settings (`showheader`, `darkenheader`), 100 px minimum sidebar panel with 14 px centred title and 11 px rows sorted by score/name, team prefix/suffix and team colors, no score numbers, right-edge pinning; vanilla sidebar suppressed through `VanillaHudElement.SCOREBOARD` + `GuiMixin`; default baseline `tests/golden/kuruma-1.21.11/hud/scoreboard/default.png`; Soup 1.21.4 golden diff pending |
| F018 | TargetHud | 24 | P0 | `IN_PROGRESS` | `kuruma-features-hud`; source has 24 Soup settings, default `Default`/`2D` with skin face, HP bar/text, equipment row, 200 ms scale/fade, target retention, all 18 particle modes (textured, Glyph/Things variants, Cube/Pyramid wireframes, Network2D links), item-use progress arc; basic 3D projection; default baseline `tests/golden/kuruma-1.21.11/hud/targethud/default.png`; Soup 1.21.4 golden diff pending |
| F019 | Watermark | 6 | P0 | `IN_PROGRESS` | `kuruma-features-hud`; Soup Mono/Split, 9 components, 2 MultiSelect settings, persisted `10,10`; default Mono/FPS baseline `tests/golden/kuruma-1.21.11/hud/watermark/default.png`; Soup 1.21.4 golden diff pending |

## 4. HUD Static

| ID | Фича | Настроек | Приоритет | Статус | Примечание |
|---|---|---:|---|---|---|
| F020 | CrossHair | 31 | P0 | `IN_PROGRESS` | `kuruma-features-hud`; Soup 31 settings, default Cross 4×1 + black outline + Sync color + attack indent; Blob and Ring modes with SDF arc attack progress; default baseline `tests/golden/kuruma-1.21.11/hud/crosshair/default.png`, Ring baseline `.../crosshair/ring.png`; Soup 1.21.4 golden diff pending |
| F021 | Icons | 3 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; settings-only `icons` feature with Soup 3 settings (`showicons=true`, `coloredicons=true`, `icongradient=true`, gradient visible only with colored icons); shared `IconStyle` feeds Watermark/Potions/Inventory/PlayerInfo regardless of the feature enable state; `showicons=false` hides Watermark component and PlayerInfo icons while header icons stay; default baseline `tests/golden/kuruma-1.21.11/hud/icons/default.png` and `.../icons/noicons.png`; Soup 1.21.4 golden diff pending |
| F022 | ItemOverlay | 19 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; all 19 Soup settings (scale, durability bar/shadow/color mode/count/gradient/animation, stack count/font/prefix/color, cooldown style/number/color/alpha) with Soup defaults; `ItemOverlayService` + `GuiGraphicsMixin` hook the private 1.21.11 `renderItem`, `renderItemBar`, `renderItemCount` and `renderItemCooldown`; Bar and Ring cooldown styles, Soup wave palette, custom font/count prefix and themed alpha; default baseline `tests/golden/kuruma-1.21.11/hud/itemoverlay/default.png`, Ring baseline `.../itemoverlay/ring.png`; Soup 1.21.4 golden diff pending |
| F023 | NoFire | 3 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; Soup 3 settings (`hidefire=false`, `yoffset=-0.2` in `[-0.5,0]`, `firealpha=0.5` in `[0,1]`), sliders hidden while fire is fully hidden; `ScreenEffectRendererMixin` cancels `renderFire`, offsets the first pose translate and redirects the quad alpha through `FireOverlayService`; default baseline `tests/golden/kuruma-1.21.11/hud/nofire/default.png`; Soup 1.21.4 golden diff pending |
| F024 | TabList | 2 | P2 | `BLOCKED` | Soup's TabList only highlights friends through `FriendUtils` and renders client-user badges through `ClientUserRepository`/`BadgeRenderer`; Kuruma has no friend repository, friend list UI or client-user badge source yet. Settings-only implementation would be a no-op, so the feature stays blocked until that infrastructure is specified |
| F025 | TotemPop | 4 | P1 | `IN_PROGRESS` | `kuruma-features-client`; all 4 Soup settings (`size=0.4`, `alpha=0.9`, `volume=1.0`, `fakekey=P`); the key dispatcher plays the `F042` custom totem burst when TotemParticles is active (otherwise 30 vanilla `TOTEM_OF_UNDYING` particles), `TOTEM_USE` at the configured volume and the vanilla floating totem item; `size`/`alpha` are consumed by the totem-particle bridge; golden `tests/golden/kuruma-1.21.11/other/totempop/default.png`; Soup 1.21.4 golden diff pending |

## 5. Visuals

| ID | Фича | Настроек | Приоритет | Статус | Примечание |
|---|---|---:|---|---|---|
| F026 | BlockHighLight | 0 | P3 | `IN_PROGRESS` | `kuruma-features-client`; no settings; `BEFORE_BLOCK_OUTLINE` cancels the vanilla outline and draws Soup's shape highlight (theme color, fill alpha `0.1`, line width `2.0`, depth on) through the vanilla `debug_quads` and `lines` render types; crosshair must be a `BlockHitResult` of type `BLOCK`; box list cached per `VoxelShape`; goldens `tests/golden/kuruma-1.21.11/world/blockhighlight/default.png` (full block) and `partial.png` (stairs); Soup 1.21.4 golden diff pending |
| F027 | ChinaHat | 7 | P3 | `IN_PROGRESS` | `kuruma-features-client`; all 7 Soup settings (`colormode=Sync`, `colorcount=Quartet`, theme gradient palette, `centeralpha=1.0`, `edgealpha=0.4`, `renderonfriends=true`, `rotationspeed=-0.2` in `[-3,3]`); world-space cone renderer (apex `y=0.3`, brim radius `0.65`, 9° segments) with head yaw/pitch tracking, darker underside and 4 px brim outline; `debugQuads` + `lines` because 1.21.11 exposes no player feature renderer; `renderOnFriends` wired through `FriendService`; first-person self-hidden; golden `tests/golden/kuruma-1.21.11/world/chinahat/default.png` uses the `F001` fake player as the target; Soup 1.21.4 golden diff pending |
| F028 | FriendsTargetRender | ~20 | P3 | `NOT_STARTED` | entity render |
| F029 | HandsShader | 43 | P3 | `NOT_STARTED` | 9 режимов + dual |
| F030 | Hitboxes | 5 | P3 | `IN_PROGRESS` | `kuruma-features-client`; all 5 Soup settings (`rendermode=Both`, `eyesline=false`, `colormode=Sync`, `color=0xFFFFFFFF`, `friendcolor=0xFF00FF00`); `HitboxesFeature` renders Soup-style fill/outline boxes in `WorldRenderEvents.AFTER_ENTITIES` with extraction-frustum culling, damage tint, optional red eyes square and the theme/friend colors; `FriendService`/`EmptyFriendService` provides the friend lookup (empty list until friend management lands); Soup styles vanilla `F3+B` hitboxes, while Kuruma renders whenever the feature is enabled because 1.21.11 no longer exposes `EntityRenderDispatcher.renderHitbox`; goldens `tests/golden/kuruma-1.21.11/world/hitboxes/default.png` and `eyesline.png`; Soup 1.21.4 golden diff pending |
| F031 | JumpCircles | 13 | P3 | `IN_PROGRESS` | `kuruma-features-client`; 13 Soup settings (`colormode=Sync`, `colorcount=Solo`, gradient palette, `coloranimation=Wave`, `circlestyle=Default`, `animationtype=Both`, stage durations `1.0/1.5/1.0`, Bounce/Smooth interpolation, `rotatespeed=2.0` in `[0.5,5]`, `circlescale=1.0` in `[0.5,3]`); tick-based jump detection replaces Soup's `LivingEntity.jump` mixin (`onGround` transition + `deltaY > 0.1`, no passengers); ground-plane XZ decal equivalent to Soup's camera-relative X90 quad, per-circle random angular velocity, three-stage fade/scale; shared `default`/`bold`/`portal`/`aura` circle masks; golden `tests/golden/kuruma-1.21.11/world/jumpcircles/default.png` (third-person); Soup 1.21.4 golden diff pending |
| F032 | TargetRender | 20 | P3 | `IN_PROGRESS` | `kuruma-features-client`; all 20 Soup settings (Sync/Custom palette, Legacy/Circle/Ghosts, ten legacy textures, optimal aim, static mode, legacy size, Bloom/Soft + Smoke/Plasma ghosts, three trajectories, radius/start/end sizes, count/subdivision, follow time, speed modifier, max distance); crosshair target tracking with last-target follow and a 500 ms fade; Legacy/Ghosts use `entityTranslucentEmissive`, Circle uses `lines` with per-vertex color and width; goldens `tests/golden/kuruma-1.21.11/world/targetrender/default.png`, `circle.png`, `ghosts.png`; Soup 1.21.4 golden diff pending |
| F033 | Trails | 16 | P3 | `IN_PROGRESS` | `kuruma-features-client`; all 16 Soup settings (`colormode=Sync`, `colorcount=Solo`, `coloranimation=Wave`, `players=Trail`, `friends=false`, `onlyf5=false`, `style=Solid`, `renderhalf=false`, `alphafactor=50`, `alpha=100`, `down=0`, `height=100`, `duration=1.5`, `debuglines=false`, `linewidth=3`); per-player tick history with `distance × 3` subdivision (max 10), `1.5` s lifetime, vertical ribbon style Solid/Faded/Invert, optional debug lines and additive Tail billboards with the ported firefly texture; rendering reuses `debugQuads`/`lines`/`entityTranslucentEmissive`; golden `tests/golden/kuruma-1.21.11/world/trails/default.png`; Soup 1.21.4 golden diff pending |

## 6. World

| ID | Фича | Настроек | Приоритет | Статус | Примечание |
|---|---|---:|---|---|---|
| F034 | Bright | 1 | P2 | `IN_PROGRESS` | `kuruma-features-client`; Soup's single setting `bright=1.0` in `[0,1]`; `BrightService` + `LightTextureMixin` raise the gamma used in `LightTexture.updateLightTexture` to `max(vanillaGamma, bright × 10)` via `@ModifyVariable(index=16, at=STORE)`; disabling restores the vanilla gamma; night baseline `tests/golden/kuruma-1.21.11/world/bright/default.png`; Soup 1.21.4 golden diff pending |
| F035 | Fog | 3 | P1 | `IN_PROGRESS` | `kuruma-features-client`; all 3 Soup settings (`fogdistance=100` in `[20,200]`, `customfogcolor=false`, `fogcolor=0xFFD97757` visible only with custom color); `FogService` + `FogRendererMixin` modify the 1.21.11 `FogData` uniform via `@ModifyArgs` on `updateBuffer`; atmospheric-only gating skips water/lava/powder-snow, blindness and darkness; custom terrain fog starts at 2 blocks, ends at the configured distance and disables cylindrical render-distance fog, matching Soup's spherical replacement; sky/cloud fog ends stay vanilla while the shared fog color is synced; default baseline `tests/golden/kuruma-1.21.11/world/fog/default.png`; Soup 1.21.4 golden diff pending |
| F036 | Gps | 12 | P1 | `IN_PROGRESS` | `kuruma-features-hud`; all 12 Soup settings (`anchor=Point`, `arrowtype=Fill`, `arrowsize=16` in `[8,32]`, `arrowradius=50` in `[30,100]`, `showbeam=true`, `markersize=16` in `[8,32]`, `showdistance=false`, `distanceposition=Arrow`, `distancetextposition=Bottom`, `distancecolor=0xFFFFFFFF`, `autodelete=false`, `autodeletedistance=5` in `[1,10]`) with Soup visibility; client `/gps clear`, `/gps x y z` and `/gps x z` commands via Fabric client command API; Point/Crosshair anchors, Fill/Outline arrows, sprint radius animation (0→12 over 150 ms), world-projected location marker, distance label on arrow/marker, auto-delete and localized feedback; `GpsTextureQuad` reuses `GUI_TEXTURED` for Soup's per-vertex dark-bottom gradient; default baseline `tests/golden/kuruma-1.21.11/world/gps/default.png`; Soup 1.21.4 golden diff pending |
| F037 | Light | 2 | P2 | `IN_PROGRESS` | `kuruma-features-client`; both Soup settings (`customlightcolor=false`, `lightcolor=0xFFD97757` visible only with custom color); `LightService` + `LightTextureMixin` replace both `Std140Builder.putVec3` light colors (`SkyLightColor`/`AmbientColor`) with the theme primary or custom ARGB color; disabling restores vanilla white; day baseline `tests/golden/kuruma-1.21.11/world/light/default.png`; Soup 1.21.4 golden diff pending |
| F038 | Time | 1 | P2 | `IN_PROGRESS` | `kuruma-features-client`; Soup's single `time=12.0` in `[0,24]`; `TimeService` + `ClientLevelDataMixin` replace the `ClientLevel.ClientLevelData.setDayTime` argument with `(long) hours × 1000` via `@ModifyVariable(argsOnly, HEAD)`; disabling restores server-driven time; raw day-time mapping (0=sunrise, 6=noon, 12=sunset, 18=midnight), matching Soup's `getInt() * 1000`; default baseline `tests/golden/kuruma-1.21.11/world/time/default.png`; Soup 1.21.4 golden diff pending |

## 7. Particles

| ID | Фича | Настроек | Приоритет | Статус | Примечание |
|---|---|---:|---|---|---|
| F039 | AmbientParticles | 17 | P1 | `IN_PROGRESS` | `kuruma-features-client`; all 17 Soup settings (`colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`, 19 modes with `Stars` default and Firefly, `Fall`/`Fly`/`Emerge` physics with `Fly` default, `regularcount=100`, `regularscale=2.5`, `fireflycount=30`, `fireflyscale=1`, firefly `traillength=20`, `geometricscount=50`, `geometricsscale=2`, `linkdistance=5`, `maxlinks=5`, `spawnradius=25`, `spawnheight=4`); shared `WorldParticle` engine with Soup base motion and a random 100–200 tick ambient lifetime, a separate `FireflyParticle` fading trail rendered through `entityTranslucentEmissive`, Cube/Pyramid through `lines`, Network links capped by `maxlinks`; goldens `tests/golden/kuruma-1.21.11/particles/ambientparticles/default.png`, `firefly.png` and `network.png`; Soup 1.21.4 golden diff pending |
| F040 | HitBubbles | 14 | P1 | `IN_PROGRESS` | `kuruma-features-client`; all 14 Soup settings (`colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`, `bubblestyle=Portal`, `animationtype=Both`, `0.3/0.5/0.5` durations, `Bounce`/`Smooth`, `rotatespeed=2.0`, `scale=0.75`, `onlycrits=false`); shared `AnimationInterpolation`/`ThreeStageAnimation`, `AttackEntityCallback` spawns a billboard at the hit point, `entityTranslucentEmissive` renders the alpha-converted Soup circle masks; `Holo` style renamed `Aura`; golden `tests/golden/kuruma-1.21.11/world/hitbubbles/default.png` (audio/visual smoke: all four styles and custom color); Soup 1.21.4 golden diff pending |
| F041 | HitParticles | 17 | P1 | `IN_PROGRESS` | `kuruma-features-client`; all 17 Soup settings (`colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`, `mode=Stars+Hearts+Bloom` out of 18 modes, `physics=Fly`, `scale=3`, `healcolor=0xFF2FD940`, `damagecolor=0xFFF12733`, `linkdistance=3`, `spawnloc=Hit Loc`, `showself=true`, `onlycrits=false`, `amount=2`, `spawnfrequency=1`, `lifetime=2`, `speed=2`); `AttackEntityCallback` stores the Soup crit state and adds an emitter at the hit location or entity center, each tick spawning `amount` particles through the shared engine with `0.05 × speed` gaussian motion; Text mode is absent from Soup's mode list so the Heal/Damage colors stay hidden; golden `tests/golden/kuruma-1.21.11/particles/hitparticles/default.png`; Soup 1.21.4 golden diff pending |
| F042 | TotemParticles | 12 | P1 | `IN_PROGRESS` | `kuruma-features-client`; all 12 source settings (`colormode=Vanilla`, `colorcount=Solo`, palette, `coloranimation=Wave`, 18 modes with `Bloom` default, `Fall`/`Fly` physics with `Fly` default, `particlecount=30`, `emitterduration=30`, `lifetime=3`, `speed=0.5`, `scale=1.5`, `linkdistance=1.0`); shared `WorldParticle` engine with Soup physics, emitter burst + per-tick spawn, textured modes through `entityTranslucentEmissive`, Cube/Pyramid/Network through `lines`; real totem status 35 hook cancels vanilla particles/sound and replays them; `TotemPop` fake key uses the same service and now consumes `size`/`alpha`; golden `tests/golden/kuruma-1.21.11/particles/totemparticles/default.png`; Soup 1.21.4 golden diff pending |

## 8. Other

| ID | Фича | Настроек | Приоритет | Статус | Примечание |
|---|---|---:|---|---|---|
| F043 | AspectRatio | 3 | P1 | `IN_PROGRESS` | `kuruma-features-client`; all 3 Soup settings (`usepreset=false`, `preset=16:9`, `factor=1.0` in `[0.5,1.5]`, mutually exclusive preset/factor visibility); `AspectRatioService` + `GameRendererMixin` rewrite the level projection at `GameRenderer.getProjectionMatrix` RETURN by replacing `m00 = m11 / ratio`, preserving the vanilla near plane and depth-far distance with no extra allocation; Soup presets `16:9=1.7777778`, `5:4=1.25`, `4:3=1.3333334`, `21:9=2.3333333`; 1.21.11 has no separate zoom fields on this path, so Soup's zoom translation is not applicable; default baseline `tests/golden/kuruma-1.21.11/other/aspectratio/default.png`; Soup 1.21.4 golden diff pending |
| F044 | EndCrystal | 10 | P2 | `IN_PROGRESS` | `kuruma-features-client`; all 10 Soup settings (`colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`, all three model parts, `yoffset=0` in `[-2,2]`, `size=2` in `[0.5,3]`, `animationspeed=1` in `[0.1,3]`, `breakduration=1` in `[0.1,3]`, `breakscalemultiplier=0.5` in `[0,2]`); `EndCrystalService` + `EndCrystalRendererMixin` replaces the 1.21.11 submit pass with custom geometry using `alt_crystal` and model pose snapshots; `ClientLevelMixin` starts break phantoms, `WorldRenderEvents.AFTER_ENTITIES` renders them with fade/scale; default baseline `tests/golden/kuruma-1.21.11/world/endcrystal/default.png`; Soup 1.21.4 golden diff pending |
| F045 | HandTweaks | 26 | P2 | `IN_PROGRESS` | `kuruma-features-client`; all 26 Soup settings (swing toggle, six presets plus Custom, swing speed `0.5..2`, custom translate/rotate/swing-rotate, independent main/off-hand position, rotation and scale); `HandTweakService` + `ItemInHandRendererMixin` apply offsets after `pushPose`, scale inside the `renderItem` wrap and replace the main-hand `swingArm` call; `LivingEntityMixin` scales `getCurrentSwingDuration`; crossbow main hand keeps the vanilla offset; golden `tests/golden/kuruma-1.21.11/other/handtweaks/offset.png` uses a shifted/scaled diamond sword; Soup 1.21.4 golden diff pending |
| F046 | HitSounds | 8 | P1 | `IN_PROGRESS` | `kuruma-features-client`; all 8 Soup settings (`enablecustomsound=false`, `soundtype=Hit`, 16-entry palette, `volume=1.0` in `[0.1,2]`, `pitch=1.0` in `[0.5,2]`, `onlycrits=false`, `sweepvolume`/`critvolume`/`knockbackvolume=1.0` in `[0,2]`); `AttackEntityCallback` plays the selected client sound on hit, `HitSoundService` + `ClientLevelSoundMixin @ModifyVariable` scale the three vanilla attack sounds; 16 Soup ogg assets and `assets/minecraft/sounds.json` ported; no visual golden (audio-only feature), attack smoke verified all 16 types with no missing-sound errors; Soup 1.21.4 audio comparison pending |
| F047 | KillEffect | 19 | P2 | `IN_PROGRESS` | `kuruma-features-client`; all 19 Soup settings (`effecttype=Particles`, `friendeffecttype=Thunder`, `showforfriends=true`, `targettype=Both`, `colormode=Sync`, `colorcount=Solo`, Soup four-color palette, `coloranimation=Wave`, `mode=Stars+Hearts+Bloom`, `physics=Emerge`, `scale=1.5`, `lifetime=3`, `speed=1`, `amount=30`, `linkdistance=1`, `enablesound=false`, `soundtype=Neptune`, `soundvolume=1`, `soundpitch=1`); a per-tick tracker stores local/friend attacks for 5 s and detects death/removal, then spawns the Soup particle burst through the shared engine or a visual-only `LightningBolt` at the last entity center, respecting the Both/Mobs/Player filter; the seven Soup `minecraft:kill_sounds/*` oggs are ported and registered when sound is enabled; the friend path uses `FriendService` (empty until friend management lands); goldens `tests/golden/kuruma-1.21.11/particles/killeffect/default.png` and `thunder.png`; Soup 1.21.4 golden diff pending |
| F048 | NameProtect | 2 | P2 | `IN_PROGRESS` | `kuruma-features-client`; both Soup settings (`name=Protect`, 16-character limit, `friends=true`); `NameProtectionService` + `StringDecomposerMixin` replace every whole-word, case-insensitive occurrence in rendered text, including chat, tab list, nametags, scoreboard and HUD strings; friend names come from `FriendService.friendNames()` (empty until the friend repository lands); no-match strings keep the original instance; golden `tests/golden/kuruma-1.21.11/other/nameprotect/default.png`; Soup 1.21.4 golden diff pending |
| F049 | Trinket | 28 | P1 | `NOT_STARTED` | физика |
| F050 | Balancer | 1 | P1 | `NOT_STARTED` | MCTiers |

---

## 9. Сводка

| Категория | Всего | P0 | P1 | P2 | P3 |
|---|---:|---:|---:|---:|---:|
| Client | 5 | 3 | 0 | 2 | 0 |
| HUD Draggable | 14 | 5 | 9 | 0 | 0 |
| HUD Static | 6 | 1 | 4 | 1 | 0 |
| Visuals | 8 | 0 | 0 | 0 | 8 |
| World | 5 | 0 | 2 | 3 | 0 |
| Particles | 4 | 0 | 4 | 0 | 0 |
| Other | 8 | 0 | 4 | 4 | 0 |
| **Итого** | **50** | **9** | **23** | **10** | **8** |

> `Other` в этой таблице включает F043–F050 (8 фич), в то время как в исходном реестре категория OTHER — 7 фич + MCTIERS 1. Для планирования они объединены.

---

## 10. Правило обновления

1. Взять фичу из Soup.
2. Снять golden screenshot.
3. Реализовать.
4. Добавить тест.
5. Поставить `PARITY` только после зелёного diff.
6. Любое отклонение — ADR.

---

## 11. Инфраструктура

| ID | Элемент | Статус | Доказательство |
|---|---|---|---|
| INFRA-01 | Gradle 9.8.1 + Loom 1.15.5 + Java 21, модульные JAR, bundle, FeatureManager, client tick hook | `DONE` | `gradlew build`; 8 unit tests; `verifyBundle` (3 modules, 3 nested JARs); dev-client log; clean-client bundle smoke log |
| INFRA-02 | Settings DSL + атомарный JSON-конфиг (`config/kuruma/client.json`, `schemaVersion` 1, debounce, сохранение неизвестных ключей) | `DONE` | 24 unit tests total (8 lifecycle, 6 settings, 10 config); реальный dev-клиент создал `config/kuruma/client.json`; bundle smoke |
| INFRA-03 | `kuruma-render`, `kuruma:pipeline/gui_solid`, `GuiGraphics.fill`, devtools smoke overlay | `DONE` | 3 render tests; clean-client bundle smoke (5 modules incl. devtools); `Kuruma render pipeline warmed up`; `tests/golden/kuruma-1.21.11/infra/gui_solid.png` |
| INFRA-04 | SDF rounded rectangle (`kuruma:pipeline/sdf_rect`), hooks `GuiRenderBridge`, scissor via access widener | `DONE` | 6 render tests; bridge installed; both pipelines warmed up; clean-client 5-module bundle smoke; `tests/golden/kuruma-1.21.11/infra/gui_pipelines.png` |
| INFRA-05 | Batched Inter text pipeline, pre-baked 2x atlases, snapped glyphs, `kuruma-themes-gui` Theme 1 shell, settings rows, color editor | `DONE` | 59 tests; 6-module release smoke; devtools GUI smoke; `tests/golden/kuruma-1.21.11/gui/theme1/*.png` |
| INFRA-06 | Debug/release bundle split: `kuruma-<version>.jar` (6 modules) and `kuruma-<version>-debug.jar` (7 modules) | `DONE` | `bundleJar` + `bundleDebugJar`; `verifyBundle` + `verifyDebugBundle`; ADR-0003 |
| INFRA-07 | Debug per-frame log, HTTP API, MCP JSON-RPC, screenshot/setting/input commands | `DONE` | `config/kuruma/debug/frames.log` at 60 fps; `/state`, `/command`, `/mcp`; `Docs/005__DEBUG_API.md` |
| INFRA-08 | Four-corner gradient SDF rectangle (`SdfGradientRectangleRenderState`, `KurumaRender.gradientRoundedRect`) and Theme 1 HSV color window | `DONE` | 14 themes-gui tests + render tests; `tests/golden/kuruma-1.21.11/gui/theme1/color-picker.png`; devtools click/SV/preset smoke |
| INFRA-09 | HUD element API (`HudElement`, `HudRenderService`), persisted `hudPositions`, Fabric `HudElementRegistry` bridge, failure isolation | `DONE` | `HudRenderServiceImplTest` + config position tests; dev-client log `Kuruma HUD bridge registered`; `tests/golden/kuruma-1.21.11/infra/hud_smoke.png` |
| INFRA-10 | Persisted feature enable state (`features.<id>.enabled`), startup apply before default resolution, toggle listener | `DONE` | `FeatureManagerTest` (initial state/listener) + `ConfigServiceTest` (read/write/invalid); `set_feature` debug command; clean-client smoke |
| INFRA-11 | `MULTI_SELECT` setting type (`MultiSelect`, `MultiSelectSetting`), JSON array persistence, config/GUI/debug support | `DONE` | `MultiSelectSettingTest`, `ConfigServiceTest` round-trip + invalid fallback, Theme 1 checkbox dropdown; feature `F019` consumes it |
| INFRA-12 | SDF rounded-outline primitive (`kuruma:pipeline/sdf_outline`), real border ring so panel fill keeps its alpha | `DONE` | `SdfOutlineRectangleRenderStateTest`, pipeline/shader tests, Watermark/Armor panels |
| INFRA-13 | `VanillaHudService` + narrow `GuiMixin`: per-layer suppression of vanilla hotbar, experience level and status rows | `DONE` | `VanillaHudServiceImplTest`; dev-client `GuiMixin` apply; HotBar enable/disable smoke (vanilla hotbar restored) |
| INFRA-14 | Float `GuiSolidRenderState`/`solidQuad` + `gui_invert` pipeline (Blaze3D `INVERT` blend) for half-pixel crosshair lines | `DONE` | `GuiSolidRenderStateTest`, `PipelinesTest`; dev-client crosshair enable/disable smoke |
| INFRA-15 | SDF arc primitive (`SdfArcRenderState`, `KurumaRender.arc`, `kuruma:pipeline/sdf_arc`) with fixed-point UV params, normal-coded second color and 0..360° sweep | `DONE` | `PipelinesTest`, `KurumaRenderTest`; dev-client `crosshair/ring.png` and devtools arc smoke |

Статусы F001–F050 остаются без `PARITY`: `F003`/`F005`/`F006`/`F010`/`F013`/`F018`/`F019`/`F020` — `IN_PROGRESS`, `F004` — `BLOCKED`, остальные — `NOT_STARTED`; INFRA-01..15 не доказывают визуальный паритет Soup.

`kuruma-render` содержит сплошной, float-сплошной, invert-blend, SDF-скруглённый, четырёхугловой градиентный и SDF-outline, SDF-arc и line GUI-примитивы; hooks-side bridge и scissor propagation готовы. HUD-инфраструктура готова: элементы регистрируются в `onEnable`, позиции сохраняются в `hudPositions`, enable-state фич сохраняется в `features.<id>.enabled`, Fabric-слой `kuruma:hud` вызывает core-рендерер, `hideGui` соблюдается. `F006 Armor` реализован как первая HUD-фича (Soup hotbar-slice path, 4 слота, persisted enable). `F019 Watermark` реализован для дефолтного пути Soup (Mono/FPS, 6 настроек, 9 компонентов, persisted position). `F010 HotBar` реализован для дефолтного пути Soup (182×22 panel, 9 слотов, selection, offhand, exp level), плюс `Default`/`Bars` status modes и `VanillaHudService` для скрытия vanilla-слоёв. `F020 CrossHair` реализован для дефолтного Cross (31 настройка, Sync-цвет, attack-indent, black outline), плюс Blob/Ring и invert-blend; Ring attack-progress реализован через SDF arc, Soup golden остаётся. `F013 ModulesList` реализован для дефолтного пути Soup (6 настроек, enabled-module rows, HUD/World labels, Length/Settings Count, slide/fade, side-line gradients, persisted top-right position); Soup golden остаётся. `F018 TargetHud` реализован для дефолтного 2D-пути Soup (24 настройки, Default/Round, skin face, HP bar/text, equipment row, scale/fade, target retention, Stars particles, базовая 3D-проекция); все particle modes реализованы, Soup golden остаётся. Следующий шаг — Soup golden для `F006`/`F010`/`F013`/`F018`/`F019`/`F020`, затем оставшиеся P1-фичи. ADR-0002 имеет статус `PROPOSED` и требует подписи владельца перед релизом.
