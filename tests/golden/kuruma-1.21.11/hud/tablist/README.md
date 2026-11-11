# Kuruma HUD - TabList

`default.png` - `F024 TabList` on Minecraft `1.21.11`, GUI scale `2`, `en_us`. Day in the open forest
clearing (`time=6000`, clear weather), first person with the vanilla HUD visible. The local player
`Player632` was added through `/kuruma friend add Player632`, and a dummy scoreboard objective was
placed on the `LIST` display slot so vanilla accepts the tab list in singleplayer with its normal
one-player condition. The devtools `tablist` command forces the vanilla key mapping down for the
capture. The friend row is tinted with the translucent green Sync color; the chat feedback was
allowed to fade before the capture.

`client_user.png` - the same forest scene with `Player667` added through
`/kuruma clientuser add Player667`. The row draws the 10x10 `badge.png` before the name and shifts
the name by 12 px. The badge uses the active theme accent at `0.9` alpha; Soup animates a per-role
corner gradient (`BadgeRenderer`) that needs a role source, so only the geometry and alpha match for
now.

`combined.png` - the current `WatermarkWorld` platform scene (stone target at `-37, 81, -71`, lake
and hills, `time=6000`, clear weather), survival with full health. The local player was added to both
lists through the devtools `friend` and `client_user` actions, which mutate the same persistent
services as `/kuruma friend` and `/kuruma clientuser`. The single row now shows both the green Sync
friend background and the 10x10 client-user badge with the 12 px name shift, so the combined code
path is covered by a golden instead of being inferred from the two separate captures. The heart
after the name is the `Icons` feature's health icon, enabled by default in both Soup and Kuruma.

The `PlayerTabOverlayMixin` captures the row background from the third `GuiGraphics.fill` call, the
current `PlayerInfo` from the first `getGameMode` call in the row loop, overlays the friend color
immediately before the name draw, and then draws the client-user badge and shifted name. This
matches Soup's friend-background and badge order without adding a separate tab-list screen.

The Soup `1.21.4` reference is `tests/golden/soup-1.21.4/tablist.png`: the local player row with the
green Sync friend background and the client-user badge before the name. Soup's
`ClientUserRepository` is an in-memory/presence-backed set, so the test harness injected the local
name. Kuruma's `default.png` matches the friend background, `client_user.png` matches the badge
geometry and 12 px name shift, and `combined.png` matches the single-row combined appearance. The
friend/client-user storage and commands are Kuruma infrastructure adaptations while Soup uses its
presence backend and menu. This is still a qualitative reference; an automated same-version pixel
diff is pending.
