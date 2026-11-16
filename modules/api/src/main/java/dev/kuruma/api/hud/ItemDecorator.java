package dev.kuruma.api.hud;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * Draws a HUD style's item decorations. Each method draws one part for the item at ({@code x},
 * {@code y}) and returns whether it did; when it did not, vanilla draws that part.
 */
public interface ItemDecorator {

    boolean bar(GuiGraphics graphics, ItemOverlayView view, ItemStack stack, int x, int y);

    /**
     * @param text the text vanilla was asked to show instead of the count, or {@code null}
     */
    boolean count(GuiGraphics graphics, ItemOverlayView view, Font font, ItemStack stack, int x, int y, String text);

    /**
     * @param progress the cooldown left, 1 just after use down to 0
     */
    boolean cooldown(GuiGraphics graphics, ItemOverlayView view, ItemStack stack, int x, int y, float progress);
}
