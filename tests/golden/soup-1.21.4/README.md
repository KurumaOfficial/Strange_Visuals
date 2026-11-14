# Soup 1.21.4 reference screenshots

These are qualitative reference captures from the genuine **Soup Visuals `3.0.0-beta`** source
archive (`soup-visuals-beta-3.0.0-master`), built with Fabric Loom 1.7.4, Minecraft `1.21.4`, Fabric
Loader `0.16.14` and JDK 21. They are not automated pixel baselines yet: the target client is
Minecraft `1.21.11`, so font rasterisation, vanilla HUD sprites, world lighting and a few version
constants can differ even when the Soup geometry matches.

## Capture setup

- Test-only local copy of the Soup source. `ClientConnectionKickMixin` was removed from the local
  mixin list because it rejects all server connections; a local HTTP harness was added for
  `set_module`, `set_bind`, `server_command`, `screenshot`, `join_world`, `prepare`,
  `perspective` (third-person captures such as ChinaHat) and `jump` (JumpCircles).
  Neither change draws anything or alters Soup's visuals.
- `WatermarkWorld` save downgraded from `1.21.11` to `1.21.4` by rewriting `level.dat`
  (`DataVersion=4189`). Player position `-36.87, 80, -74.49`, yaw `0`, pitch `0`.
- GUI scale `2` (427×240 logical, 854×480 physical), `en_us`, time `6000`, clear weather, vanilla
  HUD visible, no chat lines or tutorial toast in the final frames.
- Soup defaults unless noted. Inventory was moved to `290,10` for the capture because Soup's
  default `390,10` puts the 123 px panel partly off-screen at this GUI width.
- `nofire.png`: survival with fire resistance; a temporary fire block was placed at the player's
  feet, removed after ignition, and the screenshot was taken during the remaining burn. The overlay
  sprite animates, so a frame with a clear tint and no close flame particles was selected.
- `menu-*.png`: the Theme 1 menu opened through the harness `open_menu` command. Cursor parked at
  `5,5` for idle captures; `menu-hover.png` parks it over the first `Visuals` card. Cards rest at
  Soup's `0.95` hover scale, `menu-hover.png` shows the hovered `1.0` state. `menu-home.png` uses
  the harness `menu_category home` command after `open_menu` (the singleton is required because
  Home resolves `MenuScreen.INSTANCE`). `menu-search*.png` use the harness `search` command with
  `query` and `typing`; the typing frame waited five seconds for Soup's delta-based width animation.
  `menu-stats.png` was opened by clicking the user card, which is Soup's Personal Info entry point.

## Files

| File | Scenario |
|---|---|
| `watermark.png` | Watermark default: FPS only, `10,10`. |
| `potions.png` | Potions with Speed II and Regeneration III, `210,10`. |
| `inventory.png` | Inventory with 18 filled main-inventory slots, `290,10`. |
| `scoreboard.png` | `Kuruma Board` sidebar with six entries and red/blue teams, `10,100`. |
| `hotbar.png` | HotBar default, apple selected, shield offhand, experience level 0. |
| `hotbar-bars.png` | HotBar `Bars` mode with health, armor, hunger and experience visible. |
| `crosshair-blob.png` | Crosshair `Blob` at default 6 px size, pink client color. |
| `crosshair-ring.png` | Crosshair `Ring` at default 18 px size, 0.3 thickness, 0.15 roundness. |
| `hotkeys.png` | HotKeys `All` mode with module binds. |
| `moduleslist.png` | ModulesList with the default right-edge anchor. |
| `moduleslist-categories.png` | ModulesList with `KeyBind`, `Theme` and the `HUD` category row. |
| `blockhighlight.png` | BlockHighLight on a stone block, pink fill/outline. |
| `hitboxes.png` | Hitboxes on a cow and pig, pink fill/outline. |
| `time.png` | Time module at `time=12.0`, sunset phase. |
| `bright.png` | Bright `1.0` at night, terrain fully lit. |
| `fog.png` | Fog default `fogdistance=100`, pink theme fog. |
| `tablist.png` | TabList with the local player as friend/client user, green row and badge. |
| `nofire.png` | NoFire defaults (`hidefire=false`, `yoffset=-0.2`, `firealpha=0.5`) with the player burning; orange tint below the stone target. |
| `chinahat.png` | ChinaHat defaults on the local player in third-person back, pink Sync cone. |
| `jumpcircles.png` | JumpCircles default, third-person back, 550 ms after a jump; pink Sync ring. |
| `endcrystal.png` | EndCrystal default on a summoned crystal at `-36 82 -60`, pink Sync cube. |
| `hitparticles.png` | HitParticles default on an armor stand after three attacks, pink Stars/Hearts/Bloom burst. |
| `hitbubbles.png` | HitBubbles default on a cow after one attack, pink Portal ring. |
| `light.png` | Light default with the Soup theme accent: magenta world tint, blue sky. |
| `totemparticles.png` | TotemParticles default at night, four bursts 250 ms apart, green/yellow Bloom cloud. |
| `trails.png` | Trails Solid/Sync ribbon after sideways movement, third-person back. |
| `gps.png` | Gps Point/Fill arrow and projected location pin toward `-36 80 -20`, first-person yaw `0`. |
| `ambientparticles.png` | AmbientParticles Stars default at `-36.87 80 -74.49`, first person, pitch `-10`. |
| `ambientparticles-firefly.png` | AmbientParticles Firefly-only mode after six seconds of 20-tick trail buildup. |
| `ambientparticles-network.png` | AmbientParticles Network-only mode at five-block links and five-link cap. |
| `targetrender.png` | TargetRender Legacy/Capture bracket on the FakePlayer dummy three blocks ahead. |
| `targetrender-circle.png` | TargetRender Circle band around the FakePlayer dummy. |
| `targetrender-ghosts.png` | TargetRender Ghosts Soft/Plasma trail around the FakePlayer dummy. |
| `bossbars.png` | Red 65%, green 30% and yellow 100% boss bars. |
| `armor.png` | Armor without HotBar, four diamond pieces, vanilla hotbar slices. |
| `playerinfo.png` | PlayerInfo Horizontal/Split, BPS + TPS + XYZ. |
| `consumable.png` | Consumable default Line layout (clipped at the right edge). |
| `notifications.png` | Three module-state notifications at `0,50`. |
| `targethud.png` | TargetHud default style with the live `[Fake]` dummy at 20 HP. |
| `targethud-round.png` | TargetHud Round style with the live `[Fake]` dummy at 20 HP. |
| `targethud-3d-head.png` | TargetHud 3D mode, HEAD anchor, live `[Fake]` dummy. |
| `targethud-3d-body.png` | TargetHud 3D mode, BODY anchor, live `[Fake]` dummy. |
| `targethud-particles.png` | TargetHud `Stars` particles on the live `[Fake]` dummy after a hit. |
| `targethud-particles-cube.png` | TargetHud `Cube` wireframe particles after a hit. |
| `targethud-particles-pyramid.png` | TargetHud `Pyramid` wireframe particles after a hit. |
| `targethud-particles-network.png` | TargetHud `Network2D` link web after a hit. |
| `targethud-equipment.png` | TargetHud equipment row through Soup's chat-target path (local player). |
| `menu-visuals.png` | Theme 1 menu, `Visuals`, idle card scale `0.95`. |
| `menu-hover.png` | Theme 1 menu, `Visuals`, first card hovered at scale `1.0`. |
| `menu-client.png` | Theme 1 menu, `Client`, enabled `Theme`/`KeyBind`/`Language` outlines. |
| `menu-home.png` | Theme 1 Home, idle Friends/Config panels with Soup copy. |
| `menu-search.png` | Search for `watermark`, committed query; collapsed field and filtered card. |
| `menu-search-typing.png` | Search field typing `wate`; regular-Inter `rmark` autocomplete suffix. |
| `menu-search-empty.png` | Query `zzzz`; Soup leaves the content area blank. |
| `menu-stats.png` | Personal Info (`Stats`) opened from the user card; activity calendar, 3 h 42 m total. |

## What the audit changed in Kuruma

The side-by-side pass found several real mismatches that were corrected in `a8ca736`:

- Soup's font renderer translates glyphs by `-3` GUI pixels; Kuruma fonts now use the same baseline.
- Soup's SDF `thickness`/`softness` are physical pixels, so Kuruma HUD borders are now 0.5× the
  former GUI values (2 → 1, 3 → 1.5).
- ScoreBoard rows are 9 px, use Inter Bold and split top/bottom corners; the previous 11 px rows
  and uniform panel were visibly wrong.
- BossBars' named color table was shifted (`RED` used PINK etc.); the names now map to Soup's
  `PINK 0xFF5AB4`, `PURPLE 0x813CFF`, `RED 0xFF3737`, `BLUE 0x00A0FF`, `GREEN 0x55FF55`, with
  formatting fallback for yellow/white.
- Potions, Inventory, ScoreBoard, HotKeys and CoolDowns now draw the header first and the body
  second with top-only/bottom-only corners, matching Soup's square seam.
- Notifications use a rounded fill without an outline, as Soup's `blur.render` call does.
- HotKeys width is measured with the regular 13 px face even when the active row is bold, matching
  Soup's clipping behaviour.
- HotBar bars now use Soup's physical-pixel glow softness (10 → 5 GUI, experience 3 → 1.5 GUI).
- Crosshair `Ring` now uses Soup's `roundness × GUI scale` inner radius, `ringthickness` unchanged,
  and Soup's one-sided SDF edge ramps. The previous version rendered an over-thick, glowing ring; the
  current Ring matches Soup's outer box and band width pixel-for-pixel at GUI scale 2.
- TargetHud equipment icons now render at `y - 12.5` inside the `y - 13` strip; they previously
  overlapped the panel header/name. Long target names are scissored at Soup's `60 px` threshold.
  Soup's chat-target path leaves its HP bar empty because `animatedHealth` is not updated, which is a
  Soup quirk rather than the live-target appearance.
- Theme 1 menu cards now match `menu-*.png`: idle scale `0.95`, hover scale `1.0` over `200 ms`,
  `0.56` idle outline alpha and Soup's integer menu centering. Remaining menu deltas are accepted:
  Soup sorts cards by setting count and uses a special CLIENT column rule, and group settings open
  as `GroupWindow` popups while Kuruma keeps registration order and inline setting rows.
- Personal Info now matches `menu-stats.png`: frameless calendar at Soup's `menuX+33 / menuY+35`,
  `4x4` cells on `#181820`, `lighter(2)` hover, month labels without overlap filtering, legend,
  total-playtime and tooltip coordinates, plus the `Stats` title. Grid and legend are two batched
  SDF draws; measured text/cell boxes match Soup within 1–2 px from font rasterisation.
- Home now matches `menu-home.png`: Friends/Config panels at Soup's `0.95` idle hover scale,
  `0.56` outline alpha, no header divider, `0.5`→`0.8` input fill with a full outline, and Soup's
  `Friends List` / `Config Manager` copy. Config panel `455..719` vs Soup `454..719`; the built-in
  profile name remains Kuruma's lowercase `default`.
- Search now matches `menu-search*.png`: field `174..329 / 18..51`, typed text in the description
  color, regular-Inter autocomplete at `0x77777777`, centered text and a `7 px` caret. Soup's
  search width animation is frame-delta dependent; Kuruma uses `frameSeconds` with the same
  endpoints. `Nothing found` remains a Kuruma-only empty state.
- Home and Search header buttons now use Soup's `1.0`→`1.15` hover pop through the shared
  `HoverScale`; measured Home button `34→40` physical px. Static goldens are unchanged because the
  idle endpoint stays exactly `1.0`.
