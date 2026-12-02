package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.StartBackdrop;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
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
abstract class MessageScreenBackdropMixin {

    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void kuruma$backdrop(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        if (StartBackdrop.paint((Screen) (Object) this, graphics, partialTick)) {
            callback.cancel();
        }
    }
}
