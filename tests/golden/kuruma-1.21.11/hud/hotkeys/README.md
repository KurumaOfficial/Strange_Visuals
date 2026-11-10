# Kuruma HUD — HotKeys

`default.png` — `F011 HotKeys` on Minecraft `1.21.11`, GUI scale `2`, `en_us`. Day in the open
forest clearing (`time=6000`, clear weather), first person, vanilla HUD visible. The feature is
enabled with Soup defaults (`mode=All`, `showheader=true`, `darkenheader=true`) and no module
binds, so the panel is hidden by the Soup `visible()` guard.

`bound.png` — the same scene with `Time` bound to `G` and enabled. The 16 px header shows the
`Hotkeys` title and the keys icon; the All-mode row reads `Time - G` in Inter Bold because the
owning feature is active.

Module-level binds are stored in core `FeatureBindings` and persisted as
`features.<id>.bind` in `config/kuruma/client.json`. The Theme 1 module header exposes the bind
box: click it, then press a keyboard key or mouse button; Escape clears the bind. TargetRender and
FriendsTargetRender are non-bindable, matching Soup's `canBind=false` constructors.

This is a Kuruma baseline, **not** a Soup parity diff: a Soup `1.21.4` golden under the same scene
remains pending.
