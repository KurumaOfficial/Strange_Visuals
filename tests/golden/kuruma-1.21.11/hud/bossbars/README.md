# Kuruma HUD — BossBars

`default.png` — `F007 BossBars` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, in survival in the
clean `WatermarkWorld` scene (`time=6000`, clear weather, no chat input visible).

Three server boss bars are visible: `Kuruma Boss` at 65% (`red` → Soup's `0xFF5AB4`), `Second Boss`
at 30% (`green` → Soup's `0x00A0FF`) and `Full Boss` at 100% (`yellow` → `0x55FF55`). Names are
centred 18 px Inter; bars are centred 156×3.5 with 22 px row steps. HotBar, Watermark, Armor,
CrossHair, ModulesList, Potions, Inventory, ScoreBoard, PlayerInfo and TargetHud are disabled for
this baseline. Boss names/progress are dynamic.

The vanilla boss-bar overlay is suppressed through `VanillaHudElement.BOSS_BARS` and the
`BossBarHudMixin` render cancellation; the same mixin exposes the live `events` map through the
`BossBarSource` interface. Disabling the feature restores the vanilla overlay (smoke-tested).

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. The Soup color table is preserved as-is (its GREEN/YELLOW entries read as
blue/green). Kuruma's integer SDF radius uses 2 instead of 1.75 and squares the growing right edge
with a solid 1.75 px cap, since the primitive does not expose Soup's per-corner fill radii.
