package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Each status effect box as vanilla just drew it (its width follows the effect's name), so the
 * inventory overlays bump into exactly what is on screen (ADR-0019).
 */
@Mixin(EffectsInInventory.class)
public abstract class EffectsInInventoryMixin {

    @Inject(method = "renderBackground", at = @At("RETURN"))
    private void kuruma$effectBox(GuiGraphics graphics, Font font, Component name, Component duration, int x, int y,
                                  boolean ambient, int maxWidth, CallbackInfoReturnable<Integer> callbackInfo) {
        RuntimeBridge.inventoryEffectBox(x, y, callbackInfo.getReturnValueI());
    }
}
