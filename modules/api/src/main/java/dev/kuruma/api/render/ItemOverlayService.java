package dev.kuruma.api.render;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * Item-overlay bridge shared between the ItemOverlay feature and the GUI hooks.
 *
 * <p>The feature owns the settings and implements the three Soup overlay paths; the hooks mixin
 * calls them from the vanilla item-decoration pipeline and cancels the vanilla drawing when a
 * custom path returns {@code true}.</p>
 */
public interface ItemOverlayService {
    /**
     * Publishes whether the owning feature is enabled.
     *
     * @param active {@code true} while the feature is enabled
     */
    void setActive(boolean active);

    /**
     * Returns whether the owning feature is enabled.
     *
     * @return {@code true} while the feature is enabled
     */
    boolean active();

    /**
     * Returns the scale applied to every GUI item draw.
     *
     * @return scale in {@code [0.5, 2.0]}, or {@code 1.0} when scaling is disabled
     */
    float itemScale();

    /**
     * Draws Soup's custom durability bar.
     *
     * @param graphics target GUI graphics
     * @param stack    item stack being decorated
     * @param x        item left edge in GUI coordinates
     * @param y        item top edge in GUI coordinates
     * @return {@code true} when the vanilla bar must be cancelled
     */
    boolean renderItemBar(GuiGraphics graphics, ItemStack stack, int x, int y);

    /**
     * Draws Soup's custom stack count.
     *
     * @param graphics       target GUI graphics
     * @param font           vanilla font used when the custom font is disabled
     * @param stack          item stack being decorated
     * @param x              item left edge in GUI coordinates
     * @param y              item top edge in GUI coordinates
     * @param stackCountText optional replacement text from the vanilla caller
     * @return {@code true} when the vanilla count must be cancelled
     */
    boolean renderItemCount(
        GuiGraphics graphics,
        Font font,
        ItemStack stack,
        int x,
        int y,
        String stackCountText
    );

    /**
     * Draws Soup's custom cooldown overlay.
     *
     * @param graphics         target GUI graphics
     * @param x                item left edge in GUI coordinates
     * @param y                item top edge in GUI coordinates
     * @param cooldownProgress cooldown progress in {@code [0, 1]}
     * @return {@code true} when the vanilla cooldown overlay must be cancelled
     */
    boolean renderItemCooldown(GuiGraphics graphics, int x, int y, float cooldownProgress);
}
