/**
 * Service interface exposed by {@code ConsumableFeature} to
 * {@code ConsumableHudRenderer} (and any future themed renderer).
 *
 * <p>Registered in the service registry during {@code Feature.onRegister()}.
 * The renderer reads layout parameters and the pre-built entry list
 * without accessing the Feature class directly — keeping holo_hud_theme_N
 * decoupled from holo_features_part_2.</p>
 *
 * <h2>Маппинг оригинала:</h2>
 * <pre>
 * modules/hud/Consumable.java  getLayout()        → layout()
 * modules/hud/Consumable.java  getShowCount()     → showCount()
 * modules/hud/Consumable.java  getScale()         → scale()
 * modules/hud/Consumable.java  getShowBackground()→ showBackground()
 * draggables/Consumable.java   itemCounts map     → entries()
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface ConsumableHudSettings {

    /**
     * Layout mode. One of {@code "Line"}, {@code "Column"}, {@code "Table"}.
     * Mirrors {@code Consumable.getLayout().getSelected()} 1:1.
     */
    @NotNull String layout();

    /**
     * Whether to draw the stack count overlay (number badge).
     * Mirrors {@code Consumable.getShowCount().isValue()}.
     */
    boolean showCount();

    /**
     * Item icon scale factor (0.5–2.0). Applied via {@code MatrixStack.scale()}.
     * Mirrors {@code Consumable.getScale().getValue()}.
     */
    float scale();

    /**
     * Whether to draw the rounded background rectangle.
     * Mirrors {@code Consumable.getShowBackground().isValue()}.
     */
    boolean showBackground();

    /**
     * Immutable pre-built list of items to display, ordered by
     * {@code ConsumableItemType} ordinal (same order as original's ITEM_MAP).
     * Only items present in the player's inventory appear here (count > 0).
     *
     * <p>Safe to read from the render thread — rebuilt atomically per tick.</p>
     */
    @NotNull List<ConsumableEntry> entries();
}
