# Kuruma Other — Name Protect

`default.png` — `F048 NameProtect` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`name=Protect`, 16-character limit, `friends=true`). Survival in the clean `WatermarkWorld` scene at
the spawn viewpoint (`time=6000`, clear weather, first person, yaw `0`, pitch `0`).

The devtools command sent `say name protect smoke Player626` while the feature was enabled. The
chat line reads `[Protect] name protect smoke Protect`: the mixin replaced both the session name in
the chat header and the same name inside the message body. The screenshot was taken while the chat
line was fully opaque.

Smoke checks covered the disabled state (the same message showed `Player626` unchanged) and a custom
replacement name; unit tests cover case-insensitive matching, word boundaries (`NotPlayer428`,
`Player4280`, `Player_428`), the 16-character cap, friend-name replacement through a test
`FriendService`, and clean disable.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden is still missing.
Soup hooks `TextVisitFactory`; 1.21.11 renamed it to `StringDecomposer.iterateFormatted`. Friend
names are read from `FriendService.friendNames()` backed by the persistent repository; it is empty
until names are added with `/kuruma friend add`, so only the local session name is replaced in this
capture.
