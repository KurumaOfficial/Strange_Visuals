# Kuruma HUD — Notifications

`default.png` — `F014 Notifications` on Minecraft `1.21.11`, GUI scale `2`, `en_us`. Day in the open
forest clearing (`time=6000`, clear weather), first person.

The `notifications` feature was enabled, followed by `killeffect`; the screenshot was taken about
0.4 s later. It shows the two Soup module-toggle rows produced by the new core `NotificationService`
listener: `Module Kill Effect - enabled!` and `Module Notifications - enabled!`, with green feature
names on centered 15 px panels and the bell icon. The two `minecraft:module_enable` sounds played
without unknown-sound or missing-resource errors.

Smoke checks also opened the chat screen and verified Soup's infinite `Example Notification` sample
appears above the stack and fades out after the chat closes. Disabling the feature unregisters the
HUD element and clears the list; the feature owns no settings, matching Soup.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The exact panel radius, text offsets, fade curve and sound timing remain
parity items.
