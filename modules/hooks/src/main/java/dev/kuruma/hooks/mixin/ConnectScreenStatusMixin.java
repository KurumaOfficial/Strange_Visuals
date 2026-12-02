package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.StatusScreens;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The connecting screen in the chosen start screen style's look: its title and the connection's step; the cancel button stays vanilla's. */
@Mixin(ConnectScreen.class)
abstract class ConnectScreenStatusMixin extends Screen {

    @Shadow
    private Component status;

    protected ConnectScreenStatusMixin(Component title) {
        super(title);
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void kuruma$status(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        if (StatusScreens.paint(this, graphics, mouseX, mouseY, partialTick, Component.translatable("connect.connecting"),
            status, -1.0F)) {
            callback.cancel();
        }
    }
}
