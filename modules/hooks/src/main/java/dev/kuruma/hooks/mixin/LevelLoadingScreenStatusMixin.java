package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.StatusScreens;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The world loading screen in the chosen start screen style's look: its title and the bar of the smoothed progress. */
@Mixin(LevelLoadingScreen.class)
abstract class LevelLoadingScreenStatusMixin extends Screen {

    @Shadow
    private LevelLoadTracker loadTracker;
    @Shadow
    private float smoothedProgress;

    protected LevelLoadingScreenStatusMixin(Component title) {
        super(title);
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void kuruma$status(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        if (StatusScreens.paint(this, graphics, mouseX, mouseY, partialTick, Component.translatable("multiplayer.downloadingTerrain"),
            null, loadTracker.hasProgress() ? smoothedProgress : -1.0F)) {
            callback.cancel();
        }
    }
}
