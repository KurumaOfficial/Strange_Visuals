# Kuruma

Minecraft `1.21.11` Fabric client. Clean-room port of Soup Visuals 3.0.0-beta visual identity.

## Status

Pre-alpha. Phase 0 infrastructure is in place:

- Gradle `9.8.1`, Loom `1.15.5` (ADR-0001 fallback), Java `21`, Mojang mappings.
- Modules: `kuruma-api`, `kuruma-core`, `kuruma-hooks`, `kuruma-render`, `kuruma-features-client`, `kuruma-features-hud`, `kuruma-themes-gui`; debug-only `kuruma-devtools`.
- Two bundles: release (`kuruma-<version>.jar`) without devtools, and debug (`kuruma-<version>-debug.jar`) with per-frame logs, HTTP API and MCP.
- Single release bundle with nested module JARs (`META-INF/jars/*`).
- Settings DSL and atomic JSON config (`config/kuruma/client.json`, `schemaVersion` 1).
- Modern GUI pipelines: `kuruma:pipeline/gui_solid`, SDF rounded `kuruma:pipeline/sdf_rect`, SDF outline `kuruma:pipeline/sdf_outline`, and batched text `kuruma:pipeline/gui_text`.
- Bundled pre-baked Inter/Inter Bold atlases (PNG + JSON metrics) at 2x raster resolution with Soup-compatible sizes (`14` = 7 GUI pixels, plus `11`/`13` for the color window); no AWT at runtime, snapped glyph positions, one render state per string, one quad per glyph.
- Hooks-side `GuiRenderBridge` with GUI scissor propagation via access widener.
- GUI Theme 1 menu shell: `322x233` panel, category rail, feature cards, enum/boolean/number rows, scrolling, drag, open/close animation, and a floating HSV color editor; open with `0`.
- Theme 1 HSV color window follows Soup `ColorWindow` geometry: `138x50` SV square, hue and alpha rulers, focusable eight-digit ARGB hex field, alpha-percent scroll box and the 33 default Soup swatches. Rendering uses the four-corner gradient extension of `kuruma:pipeline/sdf_rect`.
- HUD foundation: `HudElement`/`HudRenderService` API, persisted `hudPositions` in the atomic config, Fabric `HudElementRegistry` bridge at `kuruma:hud`, `hideGui` handling and three-failure isolation. A debug-only `kuruma_devtools:hud_smoke` element proves the path in a world.
- Feature enable states are persisted as `features.<id>.enabled`; startup applies them before default-enable resolution, and user toggles are written through the same debounced atomic config.
- `F006 Armor` is implemented in `kuruma-features-hud`: Soup hotbar-slice layout with four armor slots, hotbar-relative positioning, hotbar-enabled panel path and persisted enable state; golden `tests/golden/kuruma-1.21.11/hud/armor/default.png`, Soup golden diff pending.
- `F019 Watermark` is implemented for the Soup default path in `kuruma-features-hud`: six Soup settings (`Mono`/`Split`, background, separators, client info, system info), all nine components, Soup line balancing, persisted `10,10` position and the animated client-color icon. Golden `tests/golden/kuruma-1.21.11/hud/watermark/default.png`; Soup golden diff, animated `Client Name` gradient and icon-filter parity are pending.
- `F010 HotBar` is implemented in `kuruma-features-hud`: Soup 182×22 panel, 20×20 selection ring, nine slots, offhand panel, experience level, `Default`/`Bars` status modes and `Bars Glow`/`Bars Text`/`Experience Bar` settings. `VanillaHudService` and narrow mixins suppress the vanilla hotbar/experience/status rows plus the selected-item name, action-bar message and spectator hotbar only while the feature is enabled; Soup's custom overlay rows are redrawn at `guiHeight-75` and `guiHeight-92`. Goldens `tests/golden/kuruma-1.21.11/hud/hotbar/default.png`, `item.png`, `actionbar.png`, `spectator.png`; the Soup 1.21.4 golden diff is pending.
- `F020 CrossHair` is implemented in `kuruma-features-hud`: all 31 Soup settings, default `Cross` (4×1 arms, black outline, Sync color, attack indent), `Blob` fill/outline, `Ring` SDF-arc attack-progress mode, dynamic drift, custom color wave and Blaze3D `INVERT` blend. Golden `tests/golden/kuruma-1.21.11/hud/crosshair/default.png` and `.../crosshair/ring.png`; the Soup 1.21.4 golden diff is pending.
- `F013 ModulesList` is implemented in `kuruma-features-hud`: all six Soup settings, enabled-module rows with `HUD`/`World` category labels, `Length`/`Settings Count` sorting, 100 ms slide/fade, index-based side-line/text gradients and the default `guiWidth-105,3` top-right position. Goldens `tests/golden/kuruma-1.21.11/hud/moduleslist/default.png` and `categories.png` (KeyBind + Theme + HUD, compared with the Soup `1.21.4` reference). The cached width uses the longest non-HUD name, so Soup's AWT font metric and Kuruma's atlas advances leave a `3` GUI px right-edge difference; row geometry matches. The automated same-version golden diff is pending.
- `F018 TargetHud` is implemented for the Soup default 2D path: all 24 settings from the source, `Default`/`Round` panels, skin face with hurt tint, 61 px animated HP bar and HP string, equipment row, 200 ms `Decelerate`/`Both` animation, live-time target retention, all 18 particle modes (15 textured modes plus Glyph/Things variants, Cube/Pyramid wireframes and Network2D links), item-use progress arc, Soup's 60 px name scissor and a basic 3D anchor projection. Goldens `tests/golden/kuruma-1.21.11/hud/targethud/default.png` (live `[Fake]` target), `round.png` (Round style), `3d_head.png`/`3d_body.png` (3D projection), `particles.png` (`Stars` on a hit), `particles_cube.png`/`particles_pyramid.png`/`particles_network.png` (geometry particles) and `equipment.png` (equipment row via the chat-target path); all were compared with the Soup `1.21.4` references, which caught the equipment icons rendering 13 px too low and the Round HP glow needing its wider 5 GUI softness. The 3D HEAD/BODY HP bar lands on the same screen pixels as Soup; the Stars sprite, Cube/Pyramid wireframes and Network2D link web match too. The automated same-version golden diff is pending.
- `F016 Potions` is implemented in `kuruma-features-hud`: all four Soup settings, 80×23 minimum panel with a 16 px header and 13 px rows, vanilla effect sprites, level suffix with optional Roman numerals, `m:ss` duration (`**:**` above 60 min), beneficial/harmful colors, Soup blink curve and 150 ms row fade. The header uses top-only corners and the body bottom-only corners through the SDF corner mask. Golden `tests/golden/kuruma-1.21.11/hud/potions/default.png`; the Soup 1.21.4 golden diff is pending.
- `F012 Inventory` is implemented in `kuruma-features-hud`: both Soup settings, fixed 123×63 panel (123×47 without header), 16 px header with `inv.png`, and a 9×3 preview of main-inventory slots 9–35 at a 13 px step with half-size items and stack decorations. The header uses top-only corners and the body bottom-only corners through the SDF corner mask. Golden `tests/golden/kuruma-1.21.11/hud/inventory/default.png`; the Soup 1.21.4 golden diff is pending.
- `F017 ScoreBoard` is implemented in `kuruma-features-hud`: both Soup settings, 100 px minimum panel with a 14 px centred Inter Bold title and one 9 px row per sidebar entry, score/name sorting, team prefix/suffix, per-span component colors and bold, no score numbers and right-edge pinning. The vanilla sidebar is suppressed through `VanillaHudElement.SCOREBOARD` and a narrow `GuiMixin` cancellation. Goldens `tests/golden/kuruma-1.21.11/hud/scoreboard/default.png` and `spans.png`; the Soup 1.21.4 golden diff is pending.
- `F015 PlayerInfo` is implemented in `kuruma-features-hud`: all six Soup settings, `Horizontal`/`Vertical` and `Mono`/`Split` layouts, background toggle, colored/gradient separators in horizontal Mono, BPS/TPS/XYZ multi-select, 300 px greedy wrapping, smooth width interpolation and the 250 ms vertical chat fade. TPS comes from a new `ServerTpsService` measured from the vanilla time-packet cadence through `ClientPacketListenerMixin`; BPS uses the per-tick position delta. Golden `tests/golden/kuruma-1.21.11/hud/playerinfo/default.png`; the Soup 1.21.4 golden diff is pending.
- `F007 BossBars` is implemented in `kuruma-features-hud`: Soup's zero-setting centred layout (156×3.5 bars, 18 px names, 22 px rows), track/20% wash/80% progress layers, Soup's named color table (PINK `0xFF5AB4`, PURPLE `0x813CFF`, RED `0xFF3737`, BLUE `0x00A0FF`, GREEN `0x55FF55`) plus formatting defaults for YELLOW/WHITE, and a squared growing edge. The vanilla overlay is suppressed through `VanillaHudElement.BOSS_BARS`; `BossBarHudMixin` also exposes the live event map via `BossBarSource`. Golden `tests/golden/kuruma-1.21.11/hud/bossbars/default.png`; the Soup 1.21.4 golden diff is pending.
- `F023 NoFire` is implemented in `kuruma-features-hud`: all three Soup settings (`hidefire`, `yoffset=-0.2` in `[-0.5,0]`, `firealpha=0.5` in `[0,1]`), slider visibility tied to `hidefire`, and a `ScreenEffectRendererMixin` that cancels the fire overlay, offsets the first pose translate and redirects the quad alpha through the new `FireOverlayService`. Golden `tests/golden/kuruma-1.21.11/hud/nofire/default.png`; the Soup `1.21.4` reference `tests/golden/soup-1.21.4/nofire.png` matches the default `-0.2` placement and `0.5` alpha (tint below the stone target), with an automated same-version pixel diff still pending.
- `F021 Icons` is implemented in `kuruma-features-hud`: settings-only feature with Soup's three settings (`showicons`, `coloredicons`, `icongradient`) backed by a shared `IconStyle`. Watermark component icons, Potions/Inventory header icons and PlayerInfo component icons all follow the same tint; `showicons=false` hides Watermark/PlayerInfo component icons and their width offsets, while header icons stay visible as in Soup. Goldens `tests/golden/kuruma-1.21.11/hud/icons/default.png` and `.../icons/noicons.png`; the Soup 1.21.4 golden diff is pending.
- `F008 Consumable` is implemented in `kuruma-features-hud`: all five Soup settings, 13 selectable item types with golden/enchanted golden apple, totem and ender pearl selected by default, `Line`/`Column`/`Table` layouts, live inventory counts, configurable count overlay, `0.5..2.0` item scale and background. Goldens `tests/golden/kuruma-1.21.11/hud/consumable/default.png` and `.../consumable/table.png`; the Soup 1.21.4 golden diff is pending.
- `F009 CoolDowns` is implemented in `kuruma-features-hud`: both Soup settings, Potions-style panel at `120,10`, half-scale item icons, names and right-aligned timers, 150 ms row fade and Soup's green blink at five seconds. Cooldown packets arrive through `ClientPacketListenerMixin` → `CooldownFeedService`; the group is resolved to an inventory stack and rows live while the vanilla cooldown manager cools. Golden `tests/golden/kuruma-1.21.11/hud/cooldowns/default.png`; the Soup 1.21.4 golden diff is pending.
- `F022 ItemOverlay` is implemented in `kuruma-features-hud`: all 19 Soup settings (item scale, custom durability bar/shadow/color mode/color count/gradient/wave, stack count/font/prefix/custom color, cooldown style/number/color/alpha) with Soup defaults. `GuiGraphicsMixin` hooks the private 1.21.11 `renderItem`, `renderItemBar`, `renderItemCount` and `renderItemCooldown`; the `ItemOverlayService` bridge is registered by the HUD provider. Bar and Ring cooldown styles, Soup's two-/multi-color wave, custom-font count and themed alpha are supported. Goldens `tests/golden/kuruma-1.21.11/hud/itemoverlay/default.png` and `.../itemoverlay/ring.png`; the Soup 1.21.4 golden diff is pending.
- `F035 Fog` is implemented in `kuruma-features-client`: all three Soup settings (`fogdistance=100` in `[20,200]`, `customfogcolor=false`, `fogcolor=0xFFD97757` visible only with custom color) and a `FogService` bridge. `FogRendererMixin` rewrites the 1.21.11 `FogData` upload through `@ModifyArgs`: atmospheric terrain fog starts at 2 blocks, ends at the configured distance, disables cylindrical render-distance fog and uses the theme or custom ARGB color; water/lava/powder-snow, blindness and darkness fall back to vanilla. Golden `tests/golden/kuruma-1.21.11/world/fog/default.png`; the Soup `1.21.4` reference `tests/golden/soup-1.21.4/fog.png` matches the pink terrain fog, horizon tint and cloud tint. The automated same-version diff is pending.
- `F043 AspectRatio` is implemented in `kuruma-features-client`: all three Soup settings (`usepreset=false`, `preset=16:9`, `factor=1.0` in `[0.5,1.5]`), Soup's four ratios (`16:9`, `5:4`, `4:3`, `21:9`) and the custom factor. `GameRendererMixin` rewrites the level projection at `getProjectionMatrix` RETURN by replacing `m00 = m11 / ratio`, preserving the vanilla near plane and depth-far distance without an extra matrix allocation. Golden `tests/golden/kuruma-1.21.11/other/aspectratio/default.png`; the Soup 1.21.4 golden diff and the missing 1.21.11 zoom path are pending parity items.
- `F036 Gps` is implemented in `kuruma-features-hud`: all 12 Soup settings, client `/gps clear`, `/gps x y z` and `/gps x z` commands through the Fabric client command API, Point/Crosshair anchors, Fill/Outline arrows, the 150 ms sprint radius animation, world-projected location marker, arrow/marker distance labels, auto-delete and localized feedback. `GpsTextureQuad` reuses `GUI_TEXTURED` with per-vertex colors for Soup's dark-bottom gradient. Golden `tests/golden/kuruma-1.21.11/world/gps/default.png`; the Soup 1.21.4 golden diff is pending.
- `F034 Bright` is implemented in `kuruma-features-client`: Soup's single `bright` slider (`1.0` in `[0,1]`) and a `BrightService` bridge. `LightTextureMixin` replaces the gamma local in `LightTexture.updateLightTexture` with `max(vanillaGamma, bright × 10)`, so night terrain becomes fully lit while the sky stays dark; disabling restores vanilla gamma. Golden `tests/golden/kuruma-1.21.11/world/bright/default.png`; the Soup `1.21.4` reference `tests/golden/soup-1.21.4/bright.png` matches the fully lit night terrain and dark sky. The automated same-version diff is pending.
- `F037 Light` is implemented in `kuruma-features-client`: both Soup settings (`customlightcolor=false`, `lightcolor=0xFFD97757` visible only with custom color) and a `LightService` bridge. Two `@ModifyArg` hooks in `LightTextureMixin` replace the `SkyLightColor` and `AmbientColor` vectors in the vanilla lightmap UBO with the theme primary or custom color; disabling restores vanilla white. Golden `tests/golden/kuruma-1.21.11/world/light/default.png`; the Soup 1.21.4 golden diff is pending.
- `F038 Time` is implemented in `kuruma-features-client`: Soup's single `time` slider (`12.0` in `[0,24]`) and a `TimeService` bridge. `ClientLevelDataMixin` replaces the `ClientLevel.ClientLevelData.setDayTime` argument with `(long) hours × 1000`, so the client time stays fixed at the selected raw day-time value (0 sunrise, 6 noon, 12 sunset, 18 midnight); disabling restores server time. Golden `tests/golden/kuruma-1.21.11/world/time/default.png`; the Soup `1.21.4` reference `tests/golden/soup-1.21.4/time.png` confirms the `hours × 1000` sunset mapping, while 1.21.11's sky renders cooler than 1.21.4. The automated same-version diff is pending.
- `F044 EndCrystal` is implemented in `kuruma-features-client`: all 10 Soup settings (Sync/Custom colors, Solo–Quartet palette, Wave/Vertex animation, three model parts, y-offset, size, animation speed, break duration and break scale). `EndCrystalRendererMixin` replaces the 1.21.11 submit pass through `EndCrystalService`, with per-crystal `ModelPart` pose snapshots and the Soup `alt_crystal` texture; `ClientLevelMixin` starts break phantoms and `WorldRenderEvents.AFTER_ENTITIES` renders them with fade/scale. Golden `tests/golden/kuruma-1.21.11/world/endcrystal/default.png`; the Soup 1.21.4 golden diff is pending.
- `F026 BlockHighLight` is implemented in `kuruma-features-client`: no settings; `BEFORE_BLOCK_OUTLINE` cancels the vanilla outline and draws the Soup shape highlight in the same pass with the theme color, `0.1` fill alpha, `2.0` line width and depth testing. The crosshair must be a `BlockHitResult` of type `BLOCK`, and the per-shape box list is cached. Goldens `tests/golden/kuruma-1.21.11/world/blockhighlight/default.png` and `partial.png`; the Soup `1.21.4` reference `tests/golden/soup-1.21.4/blockhighlight.png` matches the block fill, outline and pink color. The automated same-version pixel diff is pending.
- `F028 FriendsTargetRender` is implemented in `kuruma-features-client`: all 21 Soup settings, per-friend crosshair raycasts over level entities, a 16-block line-of-sight gate against the friend, 500 ms fades, the 5 s follow time, friend priority versus the local TargetRender target, and the reworked shared `TargetRenderRenderer` style path for Legacy/Circle/Ghosts. Golden `tests/golden/kuruma-1.21.11/world/friendstargetrender/default.png` uses the `F001` fake player as the friend and a husk target; the Soup 1.21.4 golden diff is pending.
- `F030 Hitboxes` is implemented in `kuruma-features-client`: all 5 Soup settings (`rendermode=Both`, `eyesline=false`, `colormode=Sync`, white custom color and Soup's green friend color). `HitboxesFeature` draws Soup-style fill/outline boxes in `WorldRenderEvents.AFTER_ENTITIES`, uses the extraction frustum, tints living boxes red by `hurtTime`, and can draw the red eyes square. `FriendService` uses the persistent friend repository (empty by default; add names with `/kuruma friend add`). Soup styles vanilla `F3+B` hitboxes, while Kuruma renders whenever the feature is enabled. Goldens `tests/golden/kuruma-1.21.11/world/hitboxes/default.png` and `eyesline.png`; the Soup `1.21.4` reference `tests/golden/soup-1.21.4/hitboxes.png` matches the box fill, outline and pink color. The automated same-version pixel diff is pending.
- `F046 HitSounds` is implemented in `kuruma-features-client`: all 8 Soup settings, the 16-entry hit-sound palette and the 16 Soup ogg assets. `AttackEntityCallback` plays the selected client sound on hit, `HitSoundService`/`ClientLevelSoundMixin` scale the vanilla sweep/crit/knockback sounds, and the crit gate mirrors Soup. Audio-only feature, so there is no visual golden; the attack smoke exercised all 16 sound types without missing-sound errors. The Soup 1.21.4 audio comparison is pending.
- `F040 HitBubbles` is implemented in `kuruma-features-client`: all 14 Soup settings, the shared `AnimationInterpolation`/`ThreeStageAnimation`, four alpha-converted Soup circle masks (Soup `Holo` renamed `Aura`), billboard spawning at the hit point from `AttackEntityCallback`, and `entityTranslucentEmissive` rendering with one batch per frame. Golden `tests/golden/kuruma-1.21.11/world/hitbubbles/default.png`; all four styles and the custom color were smoke-tested. The Soup 1.21.4 golden diff and additive-glow parity remain pending.
- `F001 FakePlayer` is implemented in `kuruma-features-client`: all 4 Soup settings, a client-side `RemotePlayer` dummy with a synthetic `[Fake]` profile, local attack cancellation through `AttackEntityCallback`, Soup damage/strength/weakness/crit, armor/invisibility/regeneration/offhand-totem tick logic and death removal. After the dummy's 10-tick death animation the module disables itself through `FeatureCatalog`, matching Soup's `setState(false)`. Golden `tests/golden/kuruma-1.21.11/other/fakeplayer/default.png`; the Soup 1.21.4 golden diff is pending.
- `F031 JumpCircles` is implemented in `kuruma-features-client`: all 13 Soup settings (Sync/Custom palette, Wave/Vertex colors, four circle styles, Both animation, `1.0/1.5/1.0` stage durations, Bounce/Smooth, rotation and scale). Jump detection is a tick-based `onGround` transition with `deltaY > 0.1` instead of Soup's `LivingEntity.jump` mixin; circles render the ground-plane equivalent of Soup's camera-relative X90 quad with per-circle random angular velocity and the shared three-stage fade/scale. The four existing Soup circle masks are reused, with `Holo` renamed `Aura`. Golden `tests/golden/kuruma-1.21.11/world/jumpcircles/default.png` (third-person); the Soup 1.21.4 golden diff is pending.
- `F027 ChinaHat` is implemented in `kuruma-features-client`: all 7 Soup settings (Sync/Custom palette, center/edge alpha, friends toggle, rotation speed). The hat is a world-space cone (apex `y=0.3`, brim radius `0.65`, 9° segments) with head yaw/pitch tracking, a darker underside, a 4 px brim outline and Soup's 10%-per-step darkening; `debugQuads`/`lines` replace the player-feature renderer that 1.21.11 does not expose to mods. `renderOnFriends` uses the shared `FriendService`, and the local player is hidden in first person. Golden `tests/golden/kuruma-1.21.11/world/chinahat/default.png`; the Soup 1.21.4 golden diff is pending.
- `F048 NameProtect` is implemented in `kuruma-features-client`: both Soup settings (`name=Protect`, 16-character cap, `friends=true`). `NameProtectionService` and `StringDecomposerMixin` replace whole-word, case-insensitive occurrences in every rendered string, so chat, tab list, nametags, scoreboard and HUD text hide the local name; friend names come from `FriendService.friendNames()` backed by the persistent repository, which is empty until names are added. The no-match path keeps the original string instance. Golden `tests/golden/kuruma-1.21.11/other/nameprotect/default.png`; the Soup 1.21.4 golden diff is pending.
- `F045 HandTweaks` is implemented in `kuruma-features-client`: all 26 Soup settings, including the optional swing replacement (`Swipe`, `Down`, `Smooth`, `Power`, `Feast`, `Custom`), swing speed, custom translate/rotate/swing-rotate, and independent main/off-hand position, rotation and scale. `HandTweakService` + `ItemInHandRendererMixin` apply offsets after `pushPose`, scale inside the `renderItem` wrap and replace the main-hand `swingArm` call; `LivingEntityMixin` scales `getCurrentSwingDuration`; a main-hand crossbow keeps the vanilla offset. Golden `tests/golden/kuruma-1.21.11/other/handtweaks/offset.png` (shifted/scaled diamond sword); the Soup 1.21.4 golden diff is pending.
- `F029 HandsShader` is implemented in `kuruma-features-client`: all 43 Soup settings (dual mode, eight effects, six blend modes, per-effect colours and animation, glass hide-hand/background blur). `HandShaderService` + `ItemInHandRendererMixin` bracket `renderHandsWithItems`; glass hide-hand redirects hand colour to a dummy target while depth remains in the main target. `HandShaderRenderer` builds a programmatic 1.21.11 `PostChain` with persistent colour targets: a `post/blit` copy, depth-masked effect passes, a dual-mode `hand/blend` pass and an alpha `hand/composite` pass. Ten GLSL ports reuse `core/screenquad`, `minecraft:globals.glsl` and one shared std140 uniform block. Goldens `tests/golden/kuruma-1.21.11/other/handsshader/default.png`, `solid.png`, `glass.png` and `glass_hidden.png`; the Soup 1.21.4 golden diff is pending.
- `F050 Balancer` is implemented in `kuruma-features-client` as Soup's client module shell: the single `fixtype` setting with `Vanilla`/`UHC`/`Pot`/`NethOP`/`SMP`/`Sword`/`Axe`/`Mace` and Soup's `MCTIERS` category. The selected fix type is persisted and exposed through `BalancerFeature`; the Soup MCTiers RPC/hotbar-balance backend is not available in this repository, so no network action is performed. No visual golden (settings-only).
- `F033 Trails` is implemented in `kuruma-features-client`: all 16 Soup settings, per-player tick history with distance-based subdivision, `1.5` s lifetime, Solid/Faded/Invert ribbon styles, optional debug lines, Sync/Custom Wave/Vertex colors, and Tail billboards with the ported firefly texture. Rendering reuses `debugQuads`, `lines` and `entityTranslucentEmissive`; friend trails use the persistent `FriendService` list and are empty until names are added. Golden `tests/golden/kuruma-1.21.11/world/trails/default.png`; the Soup 1.21.4 golden diff is pending.
- `F002 KeyBind` is implemented in `kuruma-features-client`: Soup's single `openmenu` bind as the new `KEYBIND` setting type (default GLFW `0`), an always-on module, `KeyInputService` dispatch and `MenuService`. The Theme 1 keybind row captures the next key press (Esc cancels) and displays the GLFW key name; the menu opens only from the world with no screen.
- `F025 TotemPop` is implemented in `kuruma-features-client`: all 4 Soup settings, including the configurable fake key (default `P`). The fake key plays the `F042` custom totem burst when TotemParticles is active (otherwise 30 vanilla `TOTEM_OF_UNDYING` particles), plays `TOTEM_USE` at the configured volume and shows the vanilla floating totem item; `size`/`alpha` are consumed by the totem-particle bridge. Golden `tests/golden/kuruma-1.21.11/other/totempop/default.png`; the Soup 1.21.4 golden diff is pending.
- `F032 TargetRender` is implemented in `kuruma-features-client`: all 20 Soup settings, crosshair target tracking with last-target follow time and a 500 ms fade. Legacy textures use `entityTranslucentEmissive` with the ten ported Soup masks, Circle draws per-vertex colored lines, and Ghosts renders the two ported bloom textures along the Standard/Spiral/Atomic trajectories. Goldens `tests/golden/kuruma-1.21.11/world/targetrender/default.png`, `circle.png` and `ghosts.png`; the Soup 1.21.4 golden diff is pending.
- `F042 TotemParticles` is implemented in `kuruma-features-client`: all 12 Soup settings, the shared `WorldParticle` engine with Soup physics, burst plus per-tick emitter spawning, 18 particle modes, Vanilla/Sync/Custom colors and the Network link renderer. A `ClientPacketListener` hook intercepts vanilla totem status 35, replays sound/floating item and routes the burst to the feature; the `F025 TotemPop` fake key uses the same service and now consumes `size`/`alpha`. Golden `tests/golden/kuruma-1.21.11/particles/totemparticles/default.png`; the Soup 1.21.4 golden diff is pending.
- `F041 HitParticles` is implemented in `kuruma-features-client`: all 17 Soup settings, including the dead Text-only Heal/Damage colors that stay hidden because Soup never exposes `Text` in the mode list. `AttackEntityCallback` records the Soup crit state, respects Show Self/Only Crits, and starts an emitter at the hit location or entity center; each tick spawns `amount` particles through the shared `WorldParticle` engine with `0.05 × speed` gaussian motion for `spawnfrequency` ticks. Golden `tests/golden/kuruma-1.21.11/particles/hitparticles/default.png`; the Soup 1.21.4 golden diff is pending.
- `F049 Trinket` is implemented in `kuruma-features-hud`: all 30 Soup settings, the inventory-screen gravity/friction/bounce physics with screen-edge and inventory/recipe-book/status-effect panel collisions, 16 ms trail frames with Soup's four-step interpolation, ten ported icon textures, 13 TargetHud particle modes plus Glyph/Things/Cube/Pyramid/Network2D, bounce sounds and drag/throw handling. Golden `tests/golden/kuruma-1.21.11/hud/trinket/default.png`; the Soup 1.21.4 golden diff is pending.
- `F024 TabList` is implemented in `kuruma-features-hud`: both Soup settings (`friendcolormode=Sync`, `friendcolor=0xAA2ECC71`), a persistent friend repository (`config/kuruma/friends.json`) with `/kuruma friend add|remove|list|clear`, and a `PlayerTabOverlayMixin` that recolors friend rows in the vanilla tab list. The feature is live through `TabListColors`; a persistent client-user list (`config/kuruma/client-users.json`, `/kuruma clientuser add/remove/list/clear`) drives the 10 px badge and 12 px name shift. Goldens `tests/golden/kuruma-1.21.11/hud/tablist/default.png` and `client_user.png`; the Soup `1.21.4` reference `tests/golden/soup-1.21.4/tablist.png` shows the same green friend row and badge, with badge geometry and name shift matching. A combined Kuruma capture is pending because the client-side friend/client-user commands are not reachable through the server-command harness.
- `F011 HotKeys` is implemented in `kuruma-features-hud`: all 3 Soup settings (`mode=All`, header and darker header), the 16 px header / 11 px rows / Inter 15-13 geometry, the keys icon and the Active/All filter with bold active rows. Module-level binds live in core `FeatureBindings`, persist as `features.<id>.bind`, toggle on press with no screen open, and are editable from the Theme 1 header bind box (mouse buttons and Esc-to-clear included). TargetRender and FriendsTargetRender are non-bindable, matching Soup. Goldens `tests/golden/kuruma-1.21.11/hud/hotkeys/default.png` (no binds) and `bound.png`; the Soup 1.21.4 golden diff is pending.
- `F014 Notifications` is implemented in `kuruma-features-hud`: Soup's no-settings HUD module with a centered stack capped at 12 rows, 300 ms fades, a bell icon and Inter 12 text. A new `NotificationService` bridge receives runtime feature toggles from `FeatureManager`, producing the Soup `Module %s - enabled!`/`disabled!` rows with green/red names and the ported `module_enable`/`module_disable` sounds. The chat screen shows Soup's `Example Notification` sample, which fades on close. Golden `tests/golden/kuruma-1.21.11/hud/notifications/default.png`; the Soup 1.21.4 golden diff is pending.
- `F039 AmbientParticles` is implemented in `kuruma-features-client`: all 17 Soup settings, 19 modes including the separate Firefly trail, Soup base physics motion, random 100–200 tick ambient lifetime, configurable regular/firefly/geometric populations, spawn radius/height and Network links capped by `maxlinks`. Regular and geometric particles use the shared engine; Firefly has its own fading trail renderer using `entityTranslucentEmissive`. Goldens `tests/golden/kuruma-1.21.11/particles/ambientparticles/default.png`, `firefly.png` and `network.png`; the Soup 1.21.4 golden diff is pending.
- `F047 KillEffect` is implemented in `kuruma-features-client`: all 19 Soup settings, a 5-second attack tracker for local and friend kills, Both/Mobs/Player filtering, the shared particle burst and a visual-only LightningBolt for Thunder. The seven Soup `minecraft:kill_sounds/*` oggs are ported and registered; the friend branch uses the persistent `FriendService` list and is empty until names are added. Goldens `tests/golden/kuruma-1.21.11/particles/killeffect/default.png` and `thunder.png`; the Soup 1.21.4 golden diff is pending.
- `MULTI_SELECT` is a first-class setting type (`MultiSelect`, `MultiSelectSetting`) with JSON persistence, a Theme 1 checkbox dropdown and debug API support; it is the setting contract required by Soup HUD component lists.
- `F003 Language` data/config/localization layer and settings GUI are implemented; golden parity is pending.
- `F005 Theme` settings/palettes/`ThemeService`, settings GUI and the HSV color window are implemented. The hex field supports drag and Shift selection, Home/End, Ctrl+A/C/X/V, selection replacement and the Soup `0xFF5585E8` highlight; the Soup 1.21.4 golden diff is pending.
- `F004 StyleSwitcher` is **not a Soup feature**: the genuine `3.0.0-beta` archive has no StyleSwitcher or GUI/HUD style registry, only the palette `Theme` module. The `api/style/**` and `StyleSwitcher` code exists only in the Holo fork and is excluded from the Soup parity scope. Soup's `Test` module is a settings-only placeholder with two value settings and no visual output.
- Feature lifecycle and client tick hook verified in a dev client and in a clean-client bundle smoke test.

`49/49` applicable Soup visual modules are implemented; `0/50` parity-proofs remain because the strict criterion still requires a side-by-side Soup `1.21.4` golden for every module. The genuine Soup source archive and a runnable Soup client are now available locally for the remaining comparisons. Qualitative Soup `1.21.4` references are stored in `tests/golden/soup-1.21.4/`; they already exposed and fixed HUD baseline, SDF thickness, ScoreBoard row, BossBars color and split-panel mismatches. Next: Soup 1.21.4 goldens for `F001`/`F002`/`F006`/`F007`/`F008`/`F009`/`F010`/`F012`/`F013`/`F015`/`F016`/`F017`/`F018`/`F019`/`F020`/`F021`/`F022`/`F023`/`F025`/`F026`/`F027`/`F030`/`F031`/`F032`/`F033`/`F034`/`F035`/`F036`/`F037`/`F038`/`F011`/`F014`/`F039`/`F040`/`F041`/`F042`/`F043`/`F044`/`F045`/`F046`/`F047`/`F048`/`F049`, then the remaining P1/P2 features; the full ModulesList catalogue and TargetHud 3D golden remain separate parity items.

## Build

Prerequisites: JDK 21. The client runtime also requires Fabric Loader `0.20.1` and Fabric API
`0.141.6+1.21.11` (the HUD bridge uses `HudElementRegistry` from Fabric API).

```powershell
.\gradlew.bat build
.\gradlew.bat bundleJar
.\gradlew.bat bundleDebugJar
.\gradlew.bat :modules:hooks:runClient
.\gradlew.bat :modules:devtools:runClient
```

`build` runs module tests and produces both bundles:

```text
build/libs/kuruma-0.1.0.jar         # release, 7 modules, no debug tooling
build/libs/kuruma-0.1.0-debug.jar   # debug, 8 modules, devtools + API + per-frame logs
```

`bundleJar` builds the release bundle, `bundleDebugJar` builds the debug bundle. The debug module is
marked `"debug": true` in `modules.json`; it never enters the release bundle. See
`Docs/ADR/0003-build-variants-and-performance-budget.md` and `Docs/005__DEBUG_API.md`.

The release bundle is smoke-tested by placing it in a clean Fabric client's `mods/` directory. Fabric Loader must report `kuruma` with nested `kuruma_api`, `kuruma_core`, `kuruma_features_client`, `kuruma_features_hud`, `kuruma_hooks`, `kuruma_render` and `kuruma_themes_gui`. A successful smoke run also logs:

```text
Kuruma theme applied: Dark (1 color(s), fade 1.0)
Kuruma HUD bridge registered as kuruma:hud
Kuruma core initialized with 3 feature(s)
Kuruma client tick hook active
```

Font atlases are pre-baked PNG + JSON assets. Regenerate them after changing the bundled Inter fonts or sizes:

```powershell
javac -d build/font-tool tools/FontAtlasGenerator.java
java -cp build/font-tool FontAtlasGenerator tools/fonts modules/render/src/main/resources/assets/kuruma/fonts 8 10 11 12 13 14 15 16 18 20 24
```

Color-window hue/alpha strips are pre-baked 2x PNGs generated offline (no runtime AWT):

```powershell
javac -d build/color-tool tools/ColorStripGenerator.java
java -cp build/color-tool ColorStripGenerator modules/themes-gui/src/main/resources/assets/kuruma_themes_gui/textures/gui
```

The devtools run (`:modules:devtools:runClient`) loads the full dev stack, including `kuruma-features-client`, `kuruma-features-hud`, `kuruma-themes-gui`, the optional GUI render smoke overlay, the optional HUD smoke element and the debug API. Set `-Dkuruma.devtools.openMenu=true` (for example via `JAVA_TOOL_OPTIONS`) to open the GUI automatically for screenshots, `-Dkuruma.devtools.renderSmoke=true` to show the GUI pipeline overlay, and `-Dkuruma.devtools.hudSmoke=true` to show the HUD smoke element. The hooks run (`:modules:hooks:runClient`) is the minimal core/render/hooks path. The bundle smoke is the release path and must be repeated for every bundle change.

## Config

Path: `config/kuruma/client.json` under the Fabric config directory.

```json
{
  "schemaVersion": 1,
  "features": {
    "<featureId>": {
      "enabled": true,
      "<settingId>": "<typed value>"
    }
  },
  "hudPositions": {}
}
```

`enabled` is persisted only when the user toggles a feature; a missing key means the feature's
`isEnabledByDefault()` value is used at startup.

HUD elements store positions by stable element ID:

```json
{
  "hudPositions": {
    "kuruma_features_hud:watermark": { "x": 10, "y": 10 }
  }
}
```

Positions are read through `HudPositionService`, written by the HUD editor and saved by the same
atomic, debounced config writer as feature settings.

Settings are typed and validated by `kuruma-api`; `kuruma-core` persists them. For example, `features.language.language` accepts `EN_US` or `RU_RU`. Writes are debounced (1 s), serialized on a dedicated IO thread and performed through a temporary file plus an atomic move. Unknown keys and unknown feature sections are preserved. A file with a newer `schemaVersion` is treated as read-only and is never overwritten.

## Source of truth

- **Visual/behavior canon:** `Pa-dej/soup-visuals-beta-3.0.0` (Soup Visuals 3.0.0-beta, MC 1.21.4).
- **Architecture reference:** `Holo_Visuals_RECODE` (MC 1.21.4) — contracts and module ideas only.
- **Forbidden:** `LinkenVisuals` — no code, assets, patterns or configs.

## Mandatory documents

- [Documentation index](Docs/README.md)
- [Project Constitution](Docs/000__PROJECT_CONSTITUTION.md) - frozen requirements, verbatim quotes, architecture, packaging, parity rules.
- [Architecture](Docs/001__ARCHITECTURE.md) - modules, dependencies, bundle packaging, lifecycle, config.
- [Visual Parity](Docs/002__VISUAL_PARITY.md) - 1:1 with Soup, golden screenshots, acceptance criteria.
- [Render Stack](Docs/003__RENDER_STACK.md) - Blaze3D 1.21.11, pipelines, batching, blur, performance.
- [Parity Matrix](Docs/PARITY_MATRIX.md) - 50 features, priorities, statuses.
- [Parity Constants](Docs/PARITY_CONSTANTS.md) - registry of visual constants.
- [Asset Inventory](Docs/ASSET_INVENTORY.md) - source and status of visual assets.
- [Shader Inventory](Docs/SHADER_INVENTORY.md) - all Soup shaders and their port status.
- [Agent Prompt](Docs/AGENT_PROMPT.md) - master prompt for AI implementers.
- [Session Bootstrap Prompt](Docs/SESSION_BOOTSTRAP_PROMPT.md) - task-agnostic prompt for any new chat.
- [ADR-0001: Platform & Toolchain](Docs/ADR/0001-platform-and-toolchain.md) - accepted versions and mapping decision.
- [ADR-0002: RenderPipeline registration](Docs/ADR/0002-render-pipeline-registration.md) - proposed lazy pipeline compilation and first GUI primitive.
- [ADR-0003: Build variants & performance budget](Docs/ADR/0003-build-variants-and-performance-budget.md) - release/debug bundles and the no-visual-loss performance rule.
- [ADR-0004: MultiSelect setting](Docs/ADR/0004-multiselect-setting.md) - typed multi-select settings for HUD component lists.
- [ADR-0005: Vanilla HUD suppression](Docs/ADR/0005-vanilla-hud-suppression.md) - per-layer vanilla HUD hiding used by HotBar.
- [Debug API & MCP](Docs/005__DEBUG_API.md) - debug-only HTTP/MCP automation, frame logs and screenshots.

## Hard rules

1. Default-settings visuals must be 1:1 with Soup Visuals.
2. Java code must be rewritten from scratch; only colors and unavoidable visual constants may be carried over.
3. All Soup shaders and visual assets are ported and adapted to 1.21.11.
4. Architecture is modular JARs; the release is one bundle JAR with nested module JARs.
5. Rendering uses the modern 1.21.11 Blaze3D stack; no legacy `RenderSystem.setShader` / `BufferRenderer` / shader JSON.
6. Performance is GPU-bound with zero unnecessary draw calls, zero per-frame allocations in hot paths, and no full-screen blur every frame.
7. We must physically hit the hardware limit: the code runs as optimized and fast as possible **without any loss of visuals and without any visible visual simplification**. Debug-only code is excluded from the release bundle, not merely disabled in a hot path.
