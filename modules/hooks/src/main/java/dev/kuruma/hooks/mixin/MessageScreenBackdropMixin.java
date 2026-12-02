package dev.kuruma.hooks.mixin;

import dev.kuruma.api.start.StartScreens;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The same backdrop swap as {@link ScreenMixin}'s, for the two screens that draw their own background
 * instead of the base one's: the message screens ("Preparing resources...") and the world loading
 * screen. They stand in front of a world that is being loaded, which the chosen start screen style may
 * claim (ADR-0232).
 */
@Mixin({GenericMessageScreen.class, LevelLoadingScreen.class})
abstract class MessageScreenBackdropMixin extends Screen {

    protected MessageScreenBackdropMixin(Component title) {
        super(title);
    }

    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void kuruma$backdrop(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        StartScreens start = RuntimeBridge.startScreens();
        if (start != null && start.paintsBackdrop(this)) {
            start.renderPanorama(graphics, width, height, partialTick);
            if (start.blursBackdrop(this)) {
                renderBlurredBackground(graphics);
            }
            start.renderDarkening(graphics, 0, 0, width, height);
            callback.cancel();
        }
    }
}
