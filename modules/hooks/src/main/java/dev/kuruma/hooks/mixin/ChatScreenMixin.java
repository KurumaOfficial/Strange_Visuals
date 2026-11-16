package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** The chat screen is where HUD elements are dragged, as in SOUP. */
@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$editHud(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callbackInfo) {
        RuntimeBridge.editHud(graphics, mouseX, mouseY);
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void kuruma$grabHud(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> callbackInfo) {
        if (RuntimeBridge.grabHud(event.x(), event.y(), event.button())) {
            callbackInfo.setReturnValue(true);
        }
    }

    @Inject(method = "removed", at = @At("HEAD"))
    private void kuruma$releaseHud(CallbackInfo callbackInfo) {
        RuntimeBridge.releaseHud();
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$rise(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTick,
                             org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        graphics.pose().pushMatrix();
        dev.kuruma.hooks.RuntimeBridge.transformChat(graphics.pose(), graphics.guiHeight());
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void kuruma$risen(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTick,
                              org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        graphics.pose().popMatrix();
    }
}
