package dev.kuruma.render;

import net.minecraft.client.gui.Font;
import net.minecraft.world.item.ItemStack;

/** Draws an item's count and cooldown when its durability is supplied by the caller. */
public interface ItemDecorations {

    void kuruma$renderDecorationsWithoutBar(Font font, ItemStack stack, int x, int y);
}
