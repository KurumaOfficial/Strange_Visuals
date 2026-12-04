package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.kuruma.render.Backdrop;
import dev.kuruma.render.Cosmos;
import dev.kuruma.render.GlassBackdrop;
import dev.kuruma.render.HudBlur;
import dev.kuruma.render.menu.MenuGhost;
import dev.kuruma.render.menu.MenuShatter;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.gui.render.GuiRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lets the render module copy the scene before vanilla draws the GUI over it.
 *
 * <p>At this point every GUI element of the frame is submitted and none is on screen yet, so the
 * main render target holds exactly the scene that frosted panels blur. The copy is made only when a
 * frosted panel was submitted. The textures theme-painted GUI markers ({@link Cosmos#guiMarker})
 * were painted into this frame are handed back for the next frame to reuse.
 *
 * <p>The style 4 style's liquid glass shows the screen as it is just before each glass panel, as its
 * reference does. A range of vanilla's GUI draws that holds glass is drawn in pieces: up to each
 * batch of glass, then the screen is copied ({@link GlassBackdrop#copy}), then on. Ranges without
 * glass are drawn by vanilla untouched.
 */
@Mixin(GuiRenderer.class)
public abstract class GuiRendererMixin {

    @Shadow
    @Final
    private List<?> draws;

    @Unique
    private boolean kuruma$splitting;

    @Shadow
    private void executeDrawRange(Supplier<String> label, RenderTarget target, GpuBufferSlice fog,
        GpuBufferSlice transforms, GpuBuffer indices, VertexFormat.IndexType indexType, int from, int to) {
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$captureBackdrop(GpuBufferSlice fog, CallbackInfo callbackInfo) {
        Backdrop.capture();
        HudBlur.capture();
        Cosmos.endGuiFrame();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void kuruma$captureMenu(GpuBufferSlice fog, CallbackInfo callbackInfo) {
        HudBlur.release();
        MenuShatter.afterGui();
        MenuGhost.afterGui();
    }

    @Inject(method = "executeDrawRange", at = @At("HEAD"), cancellable = true)
    private void kuruma$glass(Supplier<String> label, RenderTarget target, GpuBufferSlice fog, GpuBufferSlice transforms,
        GpuBuffer indices, VertexFormat.IndexType indexType, int from, int to, CallbackInfo callbackInfo) {
        if (kuruma$splitting) {
            return;
        }
        int[] cuts = GlassBackdrop.cuts(draws, from, to);
        if (cuts == null) {
            return;
        }
        kuruma$splitting = true;
        try {
            int start = from;
            for (int i = 0; cuts[i] >= 0; i++) {
                int cut = cuts[i];
                if (cut > start) {
                    executeDrawRange(label, target, fog, transforms, indices, indexType, start, cut);
                }
                GlassBackdrop.copy(target);
                start = cut;
            }
            executeDrawRange(label, target, fog, transforms, indices, indexType, start, to);
        } finally {
            kuruma$splitting = false;
        }
        callbackInfo.cancel();
    }
}
