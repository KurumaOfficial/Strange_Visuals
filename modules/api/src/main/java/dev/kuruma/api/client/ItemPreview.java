package dev.kuruma.api.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * A preview drawn over container screens for the hovered item instead of its vanilla tooltip
 * (ShulkerPreview), and how dropped items of that kind look. Client thread.
 */
public interface ItemPreview {

    /** Whether the preview replaces the vanilla tooltip of {@code stack}. */
    boolean replacesTooltip(ItemStack stack);

    /**
     * Draws the preview at the end of a container screen's frame; {@code hovered} is the stack under
     * the mouse, or empty. Called every frame, so the preview can fade out.
     */
    void render(GuiGraphics graphics, ItemStack hovered, int mouseX, int mouseY);

    /** The scale of a dropped stack, 1 to leave it as vanilla draws it. */
    default float droppedScale(ItemStack stack, boolean onGround) {
        return 1;
    }

    /** The colour a dropped stack's model is multiplied with, ARGB; -1 for none. */
    default int droppedTint(ItemStack stack, boolean onGround) {
        return -1;
    }
}
