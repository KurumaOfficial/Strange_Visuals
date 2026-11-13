# HUD golden capture harness

`capture-hud.ps1` captures a reproducible current HUD baseline from a running dev client.

Requirements:

- the dev client is running with the Kuruma debug API on `127.0.0.1:8765`;
- the player is a server operator (the script issues `gamemode`, `clear`, `effect`, `fill`, `tp`,
  `bossbar`, `scoreboard` and `gps` commands);
- GUI scale 2, sound off, vsync off; run the window on the secondary monitor;
- the fixed dev username `KurumaDev` (the harness rejects other names). Scoreboard and TabList
  embed the local player name, so a random offline name makes those frames incomparable.

Launch the dev client with the fixed offline username:

```text
.\gradlew.bat :modules:devtools:runClient --args="--quickPlayMultiplayer 127.0.0.1:25565 --username KurumaDev"
```

Usage from the repository root:

```text
powershell -NoProfile -ExecutionPolicy Bypass -File tools/golden/capture-hud.ps1 -Token <token> -Output tests/golden/kuruma-1.21.11/current-hud
```

The standard scene is spectator mode at `-36.87 115 -74.49`, fixed noon, clear weather, a stone
slab below the camera, all features disabled, then HotBar + CrossHair plus one feature under test.
The script performs an 8 s world warm-up before the first capture, resets the selected hotbar slot
to 0 in every scene, and re-applies `time set 6000`/`weather clear` immediately before every
screenshot. Without those steps the first frames and the bossbar/scoreboard frames drift globally
when the world is still settling or the sun moves between reset and capture.
HotBar and CrossHair are captured in isolation; `moduleslist-populated` also enables inert modules
(Name Protect, End Crystals, Hit Sounds, KillEffect, Balancer) so the list renders real rows.

Scene variants:

- **TargetHud** turns the camera horizontal, places the debug target 2.5 blocks ahead (inside the
  entity pick range) and builds a temporary stone wall at `z=-60` behind it.
- **Inventory, Armor, Consumable, ItemOverlay, Cooldowns** stage items in creative mode while
  standing on the slab at `y=101`, then switch back to spectator for the capture so the first-person
  hand and falling player do not pollute the frame. A stone wall at `z=-60` provides a uniform
  background. ItemOverlay and Cooldowns use a goat horn with the `ponder_goat_horn` instrument and
  wait 3 s after selecting the slot so the item-name tooltip has faded.
- **TabList** adds the actual local player name as a friend and client user, then forces the vanilla
  player list visible.
- **Notifications** toggles PlayerInfo while Notifications is active, producing the module-enabled
  row.
- **HotKeys** binds Watermark to `R`, Potions to `V` and PlayerInfo to `G`.
- **GPS** looks 45 degrees down at a temporary stone wall at `z=-40` and sets the waypoint to
  `-36 100 -54`.
- **Trinket** opens the survival `InventoryScreen` and uses third-person view, because the first
  person hand otherwise renders through the translucent screen background.
- **NoFire** stands in a `minecraft:fire` block on a netherrack support at `-35.5 101 -73.5`; the
  overlay is server-authoritative, so the player must remain inside the fire block. Creative mode
  keeps the player at full health without the hurt-camera shake, and `vanilla_particles MINIMAL`
  removes the black fire block particles that otherwise cover the frame. A stone wall at `z=-60`
  replaces the moving cloud background. The three captures are vanilla fire (`nofire-off`), Soup
  defaults (`yoffset=-0.2`, `firealpha=0.5`) and full hide. A `tick freeze` experiment reduced the
  one-second frame-to-frame difference from 345,494 to 107,576 pixels but did not stop the
  client-side fire-overlay animation, so it is not used; `nofire-hidden` remains the cross-launch
  byte check, and `nofire-off` is compared within a session.

Chat and toasts are cleared immediately before every capture. Toasts are removed through the
devtools `clear_toasts` command so recipe/advancement popups cannot leak into a shot.

Each PNG is a full `1262×673` capture. The captures are a regression baseline for the current
visuals, not a Soup parity proof.

Two consecutive full runs with the final scene were compared pixel-by-pixel. `armor`, `bossbars`,
`crosshair`, `hotbar`, `itemoverlay`, `moduleslist`, `moduleslist-populated`, `nofire-hidden`,
`nofire-off`, `scoreboard` and `tablist` matched with 0 differing pixels. After a full client
relaunch, the same set matched 0 px except `nofire-off`: the vanilla fire overlay animation phase can
differ across launches, so compare it within a session or freeze ticks before the shot; `nofire-hidden`
remains cross-launch stable. `consumable`, `cooldowns`, `gps`, `hotkeys`, `inventory`, `notifications`,
`playerinfo`, `potions`, `targethud` and `watermark` differed only by sub-0.1% animation/FPS/particle
pixels. `watermark` contains the live FPS counter, and `notifications`/`trinket` are transient or
physics-animated (notification timing, trinket position/player name), so those three are not
byte-stable; compare layout and glyph positions for
them.

`nofire-default` uses the 0.5-alpha overlay, which exposes the animated fire block underneath it;
it differed by 23.8% between the two runs, so compare its overlay geometry/alpha rather than bytes.
`nofire-off` (opaque vanilla overlay) and `nofire-hidden` (no overlay) are byte-stable in the
verified runs.

## World captures

`capture-world.ps1` captures the static world-effect baseline:

```text
powershell -NoProfile -ExecutionPolicy Bypass -File tools/golden/capture-world.ps1 -Token <token> -Output tests/golden/kuruma-1.21.11/current-world
```

The scene is a spectator on a stone platform at `-36.87 101 -74.49`, facing south over an extended
platform. The HUD is hidden except for the two BlockHighlight scenes, vanilla particles are minimal,
clouds are off through the devtools `clouds` switch, and the server is frozen with `/tick freeze`
immediately before each shot. `bright` uses server time `18000`; the other scenes use `6000`.
`time` uses the feature's default `12.0`, while `aspectratio` exercises factor `1.5` and `0.5`.

Two full runs produced **0 differing pixels** for all twelve images: `bright`, `fog`, `light`, `time`,
`aspectratio`, `aspectratio-squeeze`, `blockhighlight`, `blockhighlight-partial`, `hitboxes-off`,
`hitboxes-on`, `chinahat-off` and `chinahat-on`. The Hitboxes pair spawns a static, gravity-free,
invulnerable armor stand at a fixed position; the off frame shows the bare stand, the on frame adds
the themed box, and the stand's model has no head-tracking or idle animation to drift at frozen-tick
boundaries. `ResetScene` also kills item entities so drops cannot leak into a later scene. The
ChinaHat pair uses third-person survival with invisibility, so the player model's idle pose cannot
drift, and sets `rotationspeed=0` to freeze the `System.currentTimeMillis()` spin; the off frame is
the empty platform and the on frame is the pink cone.

The `trails-cull-off.png` / `trails-cull-on.png` pair is a separate frozen on-screen A/B for
`F033 Trails`: 2000 synthetic segments ahead of a spectator at `-36.87 200 -74.49`, yaw `0`, GUI
hidden, clouds off, vanilla particles minimal and `/tick freeze` active. The culling arm has the same
363-pixel trail mask and bounding box as the no-cull arm; 0 trail pixels differ. Only 12 non-trail
pixels differ by `≤2/255` (an off/off repeat differed by 6 pixels at `≤1/255`). The pair is a
regression baseline for the culling path, not a Soup parity proof. The synthetic fill and clock
freeze were a temporary devtools harness (`trail_fill` / `trail_freeze`) used only for this capture
and removed from production; `trail_cull` remains as the documented A/B switch.

Launch the dev client with a fixed offline username so the UUID-derived skin and the first-person hand
are identical across launches:

```text
.\gradlew.bat :modules:devtools:runClient --args="--quickPlayMultiplayer 127.0.0.1:25565 --username KurumaDev"
```

With that username, two full runs in one session and a third run after a full client relaunch produced
**0 differing pixels** for all twelve images. Without the fixed username, the offline profile picks a
random skin per launch and the BlockHighlight frames cannot be compared byte-for-byte.

The BlockHighlight scenes use `hide_gui=false` because the vanilla block-outline pass is suppressed
when the GUI is hidden; the visible HUD matches the historical golden style. The 1.21.11 hook receives
the exact local `MultiBufferSource.BufferSource` from `LevelRenderer.renderBlockOutline` and cancels the
vanilla outline only after a successful draw. It injects at the `CameraRenderState.pos` read, after the
null and `isTranslucent == renderOutline` guards. Vanilla calls `renderBlockOutline` twice per frame
(opaque and translucent); injecting at `HEAD` drew the fill on both calls and double-blended it. The
current hook draws exactly once, matching Soup's single `drawBox`. The extraction state is non-null in
these scenes; no hit-result fallback is needed because vanilla skips the outline when the state is
null. The old `world/blockhighlight/*.png` images remain historical pre-font references.
