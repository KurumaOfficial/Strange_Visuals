package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.StatusScreens;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The progress screen (a world being saved or converted, a download) in the chosen start screen style's look. */
@Mixin(ProgressScreen.class)
abstract class ProgressScreenStatusMixin extends Screen {

    @Shadow
    private Component header;
    @Shadow
    private Component stage;
    @Shadow
    private int progress;
    @Shadow
    private boolean stop;

    protected ProgressScreenStatusMixin(Component title) {
        super(title);
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void kuruma$status(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        // A stopped screen closes itself through vanilla's own render.
        if (!stop && StatusScreens.paint(this, graphics, mouseX, mouseY, partialTick, header, stage,
            progress >= 0 ? Math.min(progress, 100) / 100.0F : -1.0F)) {
            callback.cancel();
        }
    }
}
