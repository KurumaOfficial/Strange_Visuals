# Kuruma HUD — TabList

`default.png` — `F024 TabList` on Minecraft `1.21.11`, GUI scale `2`, `en_us`. Day in the open forest
clearing (`time=6000`, clear weather), first person with the vanilla HUD visible.

The `tablist` feature was enabled with Soup defaults (`friendcolormode=Sync`, `friendcolor` default
`0xAA2ECC71`). The local player `Player632` was added through `/kuruma friend add Player632`, and a
dummy scoreboard objective was placed on the `LIST` display slot so vanilla accepts the tab list in
singleplayer with its normal one-player condition. The devtools `tablist` command forces the vanilla
key mapping down for the capture. The friend row is tinted with the translucent green Sync color;
the chat feedback was allowed to fade before the capture.

The `PlayerTabOverlayMixin` captures the row background from the third `GuiGraphics.fill` call,
the current `PlayerInfo` from the first `getGameMode` call in the row loop, and overlays the friend
color immediately before the name draw. This matches Soup's friend-background order without adding
a separate tab-list screen.

`client_user.png` adds `Player667` through `/kuruma clientuser add Player667`. The same row now
draws the 10×10 `badge.png` at `(x, y−1)` and shifts the name by 12 px. The badge uses the active
theme accent at `0.9` alpha; Soup animates a per-role corner gradient (`BadgeRenderer`) that needs
a role source, so only the geometry and alpha match for now.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The friend and client-user storage plus the `/kuruma friend` and
`/kuruma clientuser` commands are Kuruma infrastructure adaptations, while Soup uses its presence
backend and menu.
