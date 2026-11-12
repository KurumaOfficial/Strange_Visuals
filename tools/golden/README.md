# HUD golden capture harness

`capture-hud.ps1` captures a reproducible current HUD baseline from a running dev client.

Requirements:

- the dev client is running with the Kuruma debug API on `127.0.0.1:8765`;
- the player is a server operator (the script issues `gamemode`, `clear`, `effect`, `fill`, `tp`,
  `bossbar`, `scoreboard` and `gps` commands);
- GUI scale 2, sound off, vsync off; run the window on the secondary monitor.

Usage from the repository root:

```text
powershell -NoProfile -ExecutionPolicy Bypass -File tools/golden/capture-hud.ps1 -Token <token> -Output tests/golden/kuruma-1.21.11/current-hud
```

The standard scene is spectator mode at `-36.87 115 -74.49`, fixed noon, clear weather, a stone
slab below the camera, all features disabled, then HotBar + CrossHair plus one feature under test.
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

Chat and toasts are cleared immediately before every capture. Toasts are removed through the
devtools `clear_toasts` command so recipe/advancement popups cannot leak into a shot.

Each PNG is a full `1262×673` capture. The captures are a regression baseline for the current
visuals, not a Soup parity proof. `watermark.png` contains the live FPS counter, so it is not
byte-stable across runs; use layout and glyph positions for comparisons.

## Not covered yet

`NoFire` is not captured by this harness. On a dedicated server the player's fire ticks are
server-authoritative: a client-side fire override is overwritten, removing the igniting block clears
the state, and lava only produces a short-lived lava-fog frame. A faithful fire/no-fire pair needs a
single-player capture path or a server-side test hook; adding a doctored image here would not be a
valid regression baseline.
