/**
 * Render-state contract for the CoolDowns HUD element.
 *
 * <p>Implemented by {@code CoolDownsFeature}. HUD theme renderers consume this interface instead
 * of accessing game state directly, keeping animation / timing logic fully decoupled.</p>
 *
 * <p>Registered in {@link Holo.Project.api.service.ServiceRegistry} during
 * {@code CoolDownsFeature.onRegister(...)}. Also consumed by
 * {@code MixinItemCooldownManager} to forward cooldown events into the feature.</p>
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * showHeader    BooleanSetting  default=true                       → showHeader()
 * darkenHeader  BooleanSetting  default=true (visible: showHeader) → darkenHeader()
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface CoolDownsHudSettings {

    // ─────────────────────────────────────────────── settings (read) ──

    /**
     * Whether to draw a header strip above the cooldown list.
     * Maps 1:1 to original {@code showHeader} BooleanSetting.
     */
    boolean showHeader();

    /**
     * Whether to use a darker background colour for the header strip.
     * Only meaningful when {@link #showHeader()} returns {@code true}.
     * Maps 1:1 to original {@code darkenHeader} BooleanSetting.
     */
    boolean darkenHeader();

    // ──────────────────────────────────────────────── data (read) ──

    /**
     * Immutable snapshot of current cooldown entries for this render frame.
     *
     * <p>The list is rebuilt every game tick by {@code CoolDownsFeature}.
     * It is safe to iterate from the render thread — the reference is {@code volatile}.</p>
     *
     * @return ordered list of cooldown entries (never null, may be empty)
     */
    @NotNull
    List<CoolDownsEntry> entries();

    // ──────────────────────────────────────────────── events (write) ──

    /**
     * Called by {@code MixinItemCooldownManager} immediately when a cooldown is applied to
     * an item stack.
     *
     * <p>This method runs on the game (main) thread — the same thread as
     * {@code CoolDownsFeature.onTick()}. Implementations must be thread-safe with
     * respect to the render thread which reads {@link #entries()}.</p>
     *
     * @param stack         the ItemStack that received the cooldown (may be a default stack)
     * @param durationTicks cooldown duration in game ticks (20 ticks = 1 second)
     */
    void onCooldownSet(@NotNull ItemStack stack, int durationTicks);
}
