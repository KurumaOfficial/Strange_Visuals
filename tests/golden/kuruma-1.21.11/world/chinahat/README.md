# Kuruma World — China Hat

`default.png` — `F027 ChinaHat` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`colormode=Sync`, `colorcount=Quartet`, Soup four-color palette, `centeralpha=1.0`,
`edgealpha=0.4`, `renderonfriends=true`, `rotationspeed=-0.2`). Survival in the clean
`WatermarkWorld` scene at the spawn viewpoint (`time=6000`, clear weather, full health/hunger, empty
hotbar, no chat), first person, yaw `0`, pitch `0`.

The `F001 FakePlayer` dummy was spawned at `-36.87 80 -71.5` in front of the player. For reproducible
captures under Soup's self+friends-only visibility, add the dummy to the friend list; the screenshot
shows the Soup Sync cone on a real player model: theme accent `0xFFE91E63`, apex
`y=0.3` above the head, `0.65` brim radius, 9° segments, darker underside and the 4 px brim outline.
The local player is hidden because the hat is not drawn on the first-person self. All other Kuruma
features are disabled.

`third_person.png` - the local player in third-person back at `-36.87 80 -74.49`, yaw `0`, pitch `0`,
with the Soup Sync cone. The corresponding Soup `1.21.4` reference
`tests/golden/soup-1.21.4/chinahat.png` uses the same camera/position and shows the same pink cone:
the apex height, `0.65` brim radius, 9-degree segments, 4 px brim outline and Sync pink match
qualitatively. Soup's brim underside is a slightly thicker dark band and its apex top is a little
flatter because Soup draws the hat through the player feature renderer, while Kuruma has to build a
world-space cone; the local player's skin/armor also differ by profile. This is a qualitative
comparison, not a pixel diff.

Smoke checks covered the Sync and custom rainbow palettes with every color count, the center/edge
alpha sliders and the rotation speed. The brim outline is skipped while the survival or creative
inventory is open, matching Soup's `renderHatOutline` guard. No pipeline, batch or entity-render
errors were logged.

The Soup `1.21.4` reference now exists, so the hat silhouette, brim and Sync color are qualitatively
compared. Soup draws the hat in the player feature renderer; 1.21.11 does not expose that renderer
to mods, so Kuruma draws a world-space cone with `debugQuads`/`lines`. Exact cone proportions, the
brim-underside thickness, gradient direction and friend behavior remain qualitative parity items.
