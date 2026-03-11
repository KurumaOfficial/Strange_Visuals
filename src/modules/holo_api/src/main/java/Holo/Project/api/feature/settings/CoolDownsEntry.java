/**
 * Snapshot record for a single animated CoolDowns HUD row.
 *
 * <p>Produced by {@code CoolDownsFeature} during each game tick and consumed by HUD theme
 * renderers. Keeping animation and cooldown timing state in the feature module decouples it
 * from renderer implementations.</p>
 *
 * @param stack             the item that has a cooldown (used for icon display)
 * @param durationMs        total cooldown duration in milliseconds (durationTicks * 50)
 * @param startMs           {@code System.currentTimeMillis()} at the moment cooldown was set
 * @param animationProgress scale/alpha progress in range 0..1 — 0 = invisible, 1 = fully visible.
 *                          Used by the renderer to drive appear/disappear animations.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.item.ItemStack;

public record CoolDownsEntry(
    ItemStack stack,
    long      durationMs,
    long      startMs,
    float     animationProgress
) {

    // ─────────────────────────────────────────────── computed helpers ──

    /**
     * Remaining cooldown time in milliseconds.
     *
     * @return {@code max(0, durationMs - elapsed)}, never negative
     */
    public long remainingMs() {
        return Math.max(0L, durationMs - (System.currentTimeMillis() - startMs));
    }

    /**
     * Remaining cooldown time in whole seconds.
     *
     * <p>Used by the renderer to show e.g. {@code "3s"} countdown.
     * Returns {@code 0} once the cooldown expires.</p>
     *
     * @return remaining seconds ≥ 0
     */
    public int remainingSeconds() {
        return (int) (remainingMs() / 1_000L);
    }

    /**
     * Whether this entry's cooldown is near expiry (≤ 5 s remaining).
     *
     * <p>Renderers use this to trigger a blinking effect, mirroring the
     * {@code MathUtil.blinking()} red-flash in the original.</p>
     *
     * @return {@code true} when remaining time ≤ 5 000 ms
     */
    public boolean isNearExpiry() {
        return remainingMs() <= 5_000L;
    }
}
