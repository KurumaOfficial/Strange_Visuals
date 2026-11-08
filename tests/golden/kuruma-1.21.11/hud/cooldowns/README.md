# Kuruma HUD — CoolDowns

`default.png` — `F009 CoolDowns` on Minecraft `1.21.11`, GUI scale `2`, `en_us`, Soup defaults
(`showheader=true`, `darkenheader=true`), in survival in the clean `WatermarkWorld` scene
(`time=6000`, clear weather, no chat input visible). The panel sits at Soup's default `120,10` and
shows one active cooldown: `Snowball` with `0:29` remaining.

The cooldown was produced by using a snowball carrying
`minecraft:use_cooldown={seconds:30}`; the packet flows through `ClientPacketListenerMixin` →
`CooldownFeedService`, the group is resolved to the inventory stack and the row lives while the
vanilla cooldown manager reports it as cooling. Timers use Soup's `m:SS` format, rows fade over
150 ms and the timer blinks towards Soup's green at five seconds or less (verified at `0:05`/`0:03`).

The no-header layout was smoke-tested: the panel collapses to the 7 px body offset plus 11 px rows.
All other Kuruma HUD features are disabled for this baseline.

This is a Kuruma baseline, **not** a Soup parity diff yet: a Soup `1.21.4` golden under the same
scene is still missing. Modern packets carry a cooldown group instead of an item id, so rows are
only shown when a matching stack exists in the inventory; exact item offsets and blink phase remain
parity items.
