package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.gui.CosmeticDoll;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** The survival inventory draws the inventory overlays over itself and lets them see releases (ADR-0019). */
@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {

    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private static void kuruma$captureDoll(LivingEntity entity, CallbackInfoReturnable<EntityRenderState> callback) {
        CosmeticDoll.capture(callback.getReturnValue());
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$startFrame(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callbackInfo) {
        RuntimeBridge.inventoryFrameStarted();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void kuruma$overlays(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callbackInfo) {
        RuntimeBridge.renderInventoryOverlays((InventoryScreen) (Object) this, graphics, mouseX, mouseY);
    }

    @Inject(method = "mouseReleased", at = @At("HEAD"))
    private void kuruma$release(MouseButtonEvent event, CallbackInfoReturnable<Boolean> callbackInfo) {
        RuntimeBridge.inventoryRelease(event.x(), event.y(), event.button());
    }
}
