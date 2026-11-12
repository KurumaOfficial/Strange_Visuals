# HUD golden capture harness

`capture-hud.ps1` captures a reproducible current HUD baseline from a running dev client.

Requirements:

- the dev client is running with the Kuruma debug API on `127.0.0.1:8765`;
- the player is a server operator (the script issues `gamemode`, `time`, `weather`, `fill`, `tp`,
  `effect`, `bossbar` and `scoreboard` commands);
- GUI scale 2, sound off, vsync off; run the window on the secondary monitor.

Usage from the repository root:

```text
powershell -NoProfile -ExecutionPolicy Bypass -File tools/golden/capture-hud.ps1 -Token <token> -Output tests/golden/kuruma-1.21.11/current-hud
```

The standard scene is spectator mode at `-36.87 115 -74.49`, fixed noon, clear weather, a stone
slab below the camera, all features disabled, then HotBar + CrossHair plus one feature under test.
HotBar and CrossHair are captured in isolation; `moduleslist-populated` also enables inert modules
(Name Protect, End Crystals, Hit Sounds, KillEffect, Balancer) so the list renders real rows. The
TargetHud scene turns the camera horizontal, places the debug target 2.5 blocks ahead (inside the
entity pick range) and builds a temporary stone wall at `z=-60` behind it; the wall is removed after
the shot. Chat is cleared before every capture.

Each PNG is a full `1262×673` capture. The captures are a regression baseline for the current
visuals, not a Soup parity proof. `watermark.png` contains the live FPS counter, so it is not
byte-stable across runs; use layout and glyph positions for comparisons.
