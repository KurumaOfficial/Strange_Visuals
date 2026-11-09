# Kuruma Other — Totem Pop

`default.png` — `F025 TotemPop` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`size=0.4`, `alpha=0.9`, `volume=1.0`, `fakekey=P`). Survival in the clean `WatermarkWorld` scene
at the spawn viewpoint (`time=6000`, clear weather, first person, yaw `180`, pitch `0`).

The devtools `key` command sent GLFW `P` (`80`) through `KeyInputService`. The screenshot was taken
about 0.9 s later: the 30 vanilla `TOTEM_OF_UNDYING` particles have dispersed, the totem sound has
played at full volume, and the vanilla floating-totem item animation is centered in front of the
camera. All other Kuruma features are disabled.

Smoke checks covered enabling/disabling the feature, the fake key through the shared dispatcher, the
volume slider, and the menu-key path (`openmenu` changed to `K`, pressed in-world → `Theme1Screen`).
Unit tests cover the 4 settings, the default `P` bind, listener registration, key dispatch/add/
remove/failure isolation and the `KEYBIND` setting type.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden/audio comparison
is still missing. `size` and `alpha` currently have no consumer because `F042 TotemParticles` is not
ported; the fallback matches Soup's vanilla particle path.
