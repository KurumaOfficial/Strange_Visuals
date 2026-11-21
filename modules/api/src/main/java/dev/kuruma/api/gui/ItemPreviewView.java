package dev.kuruma.api.gui;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/**
 * The contents of a container item under the mouse (a shulker box), as data: what the active GUI
 * style shows instead of its tooltip (see {@link GuiOverlayRenderer}). Client thread.
 */
public interface ItemPreviewView {

    /** The item's name. */
    Component title();

    /** Its slots, row by row, {@link #columns()} to a row; empty slots are {@link ItemStack#EMPTY}. */
    List<ItemStack> items();

    int columns();
}
