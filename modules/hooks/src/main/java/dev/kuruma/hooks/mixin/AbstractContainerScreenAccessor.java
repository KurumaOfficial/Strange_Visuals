package dev.kuruma.hooks.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Where a container screen's panel is, for the inventory overlays' solid parts. */
@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {

    @Accessor("leftPos")
    int kuruma$left();

    @Accessor("topPos")
    int kuruma$top();

    @Accessor("imageWidth")
    int kuruma$imageWidth();

    @Accessor("imageHeight")
    int kuruma$imageHeight();

    @org.spongepowered.asm.mixin.gen.Invoker("getHoveredSlot")
    net.minecraft.world.inventory.Slot kuruma$slotAt(double x, double y);
}
