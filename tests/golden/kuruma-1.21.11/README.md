# Kuruma 1.21.11 golden captures

These PNGs were captured before the 2026-11-12 Soup font-metric migration. The runtime now uses
Soup's integer string-bounds cells, nearest glyph sampling, cell-width advances and skips the
fully transparent space quads, so text layout differs from these images.

Re-capture a scene before using its golden for a formal diff. The migration evidence and the
measured Watermark width are recorded in `Docs/PARITY_CONSTANTS.md`.

Runtime captures for the new font are in `font-migration-2026-11-12/` together with the scene and
settings used for each image.

A reproducible per-feature baseline captured with `tools/golden/capture-hud.ps1` lives in
`current-hud/`. Its scene, base features, warm-up and TargetHud backdrop are documented in
`tools/golden/README.md`. The harness requires the fixed `KurumaDev` username because Scoreboard and
TabList embed the local player name. The Watermark frame contains the live FPS counter, so that image
is layout-stable but not byte-stable; re-run the harness instead of diffing it byte-for-byte. The
`nofire-hidden` matched with 0 differing pixels across same-session and cross-launch runs.
`nofire-off` is session-stable but its vanilla fire-overlay animation phase can differ after a
relaunch, so compare it within a session or freeze ticks; `nofire-default` uses the half-alpha
overlay, which exposes the animated fire block underneath, so compare its overlay geometry/alpha
rather than bytes. Static frames in this directory were verified against a second warm-up run and a
relaunch; see the harness README for the exact list.

Static world-effect captures from `tools/golden/capture-world.ps1` live in `current-world/`.
`bright`, `fog`, `light`, `time`, `aspectratio`, `aspectratio-squeeze`, `blockhighlight`,
`blockhighlight-partial`, `hitboxes-off`, `hitboxes-on`, `chinahat-off` and `chinahat-on` matched with
0 differing pixels across two full runs in one session and a third run after a full client relaunch.
The runs use the fixed offline username `KurumaDev`, which keeps the UUID-derived skin and first-person
hand byte-stable. The BlockHighlight scenes keep the HUD visible because the vanilla block-outline pass
is suppressed when the GUI is hidden; the hook draws the themed fill once per frame (vanilla calls the
outline method twice), matching Soup's single `drawBox`. The Hitboxes pair uses a static armor stand;
the off frame is the bare entity, the on frame adds the themed hitbox. The armor stand has no
head-tracking or idle animation, so the pair isolates the box instead of the entity pose. The
ChinaHat pair hides the player body with invisibility and sets `rotationspeed=0`, leaving only the
static pink cone in the on frame. `world/blockhighlight/` remains a historical pre-font reference.
