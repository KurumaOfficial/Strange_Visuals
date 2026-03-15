package Holo.Project.api.feature.settings;

import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Render-state contract for the Inventory HUD element.
 *
 * <p>Implemented by {@code InventoryFeature}. HUD theme renderers consume this interface
 * to access player's backpack slot data and display settings,
 * keeping rendering logic decoupled from game state.</p>
 *
 * <p>Registered in {@link Holo.Project.api.service.ServiceRegistry} during
 * {@code InventoryFeature.onRegister(...)}.</p>
 *
 * <h2>1:1 маппинг оригинала (modules/hud/Inventory.java):</h2>
 * <pre>
 * showHeader     BooleanSetting  default=true
 * darkenHeader   BooleanSetting  visible: showHeader  default=true
 * stacks()                       slots 9-35 (27 items, backpack without hotbar)
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface InventoryHudSettings {

    // ─── Settings (read) ─────────────────────────────────────────────────────

    /**
     * Whether to draw the "Inventory" header bar with title text and icon.
     * Maps 1:1 to original {@code showHeader} BooleanSetting (default=true).
     */
    boolean showHeader();

    /**
     * Whether to use a darker background colour for the header bar.
     * Only meaningful when {@link #showHeader()} is {@code true}.
     * Maps 1:1 to original {@code darkenHeader} BooleanSetting (default=true,
     * {@code visible: showHeader}).
     */
    boolean darkenHeader();

    // ─── Live data (read) ────────────────────────────────────────────────────

    /**
     * Snapshot of player backpack slots 9–35 (27 items).
     *
     * <p>Always returns a list of exactly 27 elements — individual elements may be
     * {@link ItemStack#isEmpty() empty} when the corresponding slot is empty.</p>
     *
     * <p>1:1 with original {@code tick()}:
     * {@code IntStream.range(9, 36).mapToObj(i -> player.inventory.getStack(i))}.</p>
     *
     * <p>Returns an immutable snapshot — safe to iterate from the render thread.</p>
     *
     * @return unmodifiable list of 27 {@link ItemStack} instances
     */
    @NotNull
    List<ItemStack> stacks();
}
