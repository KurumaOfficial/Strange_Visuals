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

The Soup `1.21.4` reference is `tests/golden/soup-1.21.4/tablist.png`: the local player row with
the green Sync friend background and the client-user badge before the name. Soup's
`ClientUserRepository` is an in-memory/presence-backed set, so the test harness injected the local
name. Kuruma's `default.png` matches the friend background and `client_user.png` matches the 10×10
badge geometry and 12 px name shift; the two are separate goldens because the harness cannot run
Kuruma's client-side `/kuruma friend`/`clientuser` commands through the server-command bridge. The
combined code path is the same. The friend/client-user storage and commands are Kuruma
infrastructure adaptations while Soup uses its presence backend and menu.
