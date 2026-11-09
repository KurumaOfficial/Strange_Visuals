# Kuruma HUD — HotKeys

`default.png` — `F011 HotKeys` on Minecraft `1.21.11`, GUI scale `2`, `en_us`. Day in the open forest
clearing (`time=6000`, clear weather), first person.

The `hotkeys` feature was enabled with Soup defaults (`mode=All`, `showheader=true`,
`darkenheader=true`). The panel is anchored at its default `300,10` position and lists the
registered Kuruma `KEYBIND` settings: `KeyBind - 0` and `Totem Pop - P`. In All mode the enabled
KeyBind feature is bold; the disabled TotemPop row stays regular. The 16 px header shows the
`Hotkeys` title and the keys icon.

Smoke checks covered the `Active` filter: with TotemPop disabled only the always-on KeyBind row is
shown, and enabling TotemPop adds its row again. The panel is omitted when no rows exist, matching
Soup's `visible()` guard. No material or render errors were logged.

Kuruma features do not have module-level toggle binds yet, so this port intentionally enumerates the
registered `KEYBIND` settings instead of Soup's module key map. This is a Kuruma baseline, **not** a
Soup parity diff: a Soup `1.21.4` golden under the same scene and the feature-level keybind model
remain pending.
