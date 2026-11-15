package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.kuruma.render.Backdrop;
import net.minecraft.client.gui.render.GuiRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lets the render module copy the scene before vanilla draws the GUI over it.
 *
 * <p>At this point every GUI element of the frame is submitted and none is on screen yet, so the
 * main render target holds exactly the scene that frosted panels blur. The copy is made only when a
 * frosted panel was submitted.
 */
@Mixin(GuiRenderer.class)
public abstract class GuiRendererMixin {

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$captureBackdrop(GpuBufferSlice fog, CallbackInfo callbackInfo) {
        Backdrop.capture();
    }
}
