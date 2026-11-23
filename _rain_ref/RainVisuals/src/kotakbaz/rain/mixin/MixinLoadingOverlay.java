package kotakbaz.rain.mixin;

import com.mojang.blaze3d.systems.RenderSystem;

import kotakbaz.rain.render.ClientRenderDispatcher;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.ui.GuiRenderQueue;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.resource.ResourceReload;
import net.minecraft.util.Util;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.Color;

@Mixin(SplashOverlay.class)
public class MixinLoadingOverlay {
    @Shadow private long reloadCompleteTime;
    private static final float RAIN_BACKGROUND_OVERSCAN = 4.0F;
    private static final int RAIN_PROGRESS_BACKGROUND = -16250872;
    @Unique private float rain$progress;
    @Unique private float rain$fadeOutContentOpacity;
    @Final @Shadow private MinecraftClient client;
    @Unique private long rain$shownAt = -1L;
    private static final long RAIN_LOADING_FADE_TIME = 350L;
    private static final int RAIN_LOADING_BACKGROUND = -16119286;
    @Shadow private long reloadStartTime;
    @Final @Shadow private boolean reloading;
    private static final int RAIN_PROGRESS_FILL = -1;
    @Final @Shadow private ResourceReload reload;
    @Unique private float rain$fadeOutBackgroundOpacity = -1.0F;

    public MixinLoadingOverlay() {
        this.rain$fadeOutContentOpacity = -1.0F;
    }

    @Unique
    private static float rain$clamp01(float f) {
        return Math.max(0.0F, Math.min(1.0F, f));
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void rain$renderPlainLoadingBackground(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        long k = Util.getMeasuringTimeMs();
        if (this.rain$shownAt < 0L) {
            this.rain$shownAt = k;
        }

        if (this.reloading && this.reloadStartTime == -1L) {
            this.reloadStartTime = k;
        }

        float f1 = rain$clamp01((float) (k - this.rain$shownAt) / 350.0F);
        float f2 = this.reloading ? f1 : 1.0F;
        float f3 = f1;
        if (this.reloadCompleteTime > -1L) {
            if (this.rain$fadeOutBackgroundOpacity < 0.0F) {
                float f4 =
                        rain$clamp01(
                                (float) (this.reloadCompleteTime - this.rain$shownAt) / 350.0F);
                this.rain$fadeOutBackgroundOpacity = this.reloading ? f4 : 1.0F;
                this.rain$fadeOutContentOpacity = f4;
            }

            float f6 = rain$clamp01((float) (k - this.reloadCompleteTime) / 350.0F);
            f2 = this.rain$fadeOutBackgroundOpacity * (1.0F - f6);
            f3 = this.rain$fadeOutContentOpacity * (1.0F - f6);
            if (f6 >= 1.0F) {
                this.client.setOverlay(null);
            }
        }

        int l = rain$withOpacity(-16119286, f2);
        this.rain$renderBackground(drawcontext, l);
        float f5 = Math.max(0.0F, Math.min(1.0F, this.reload.getProgress()));
        this.rain$progress = this.rain$progress + (f5 - this.rain$progress) * 0.12F;
        if (this.reloadCompleteTime > -1L) {
            this.rain$progress = 1.0F;
        }

        this.rain$renderProgressBar(drawcontext, f3);
        callbackinfo.cancel();
    }

    @Unique
    private static int rain$withOpacity(int i, float f) {
        int j = Math.round(rain$clamp01(f) * 255.0F);
        return j << 24 | i & 16777215;
    }

    @Unique
    private void rain$renderBackground(DrawContext drawcontext, int i) {
        if (!this.reloading && this.client.world == null && this.reloadCompleteTime < 0L) {
            RenderSystem.getDevice()
                    .createCommandEncoder()
                    .clearColorTexture(
                            this.client.getFramebuffer().getColorAttachment(), -16119286);
        }

        if (!ClientRenderDispatcher.INSTANCE.getLoaded()) {
            drawcontext.createNewRootLayer();
            drawcontext.fill(
                    0,
                    0,
                    drawcontext.getScaledWindowWidth(),
                    drawcontext.getScaledWindowHeight(),
                    i);
        } else {
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(ClientRenderPipeline.WINDOW_RECT)
                    .draw(
                            -4.0F,
                            -4.0F,
                            drawcontext.getScaledWindowWidth() + 8.0F,
                            drawcontext.getScaledWindowHeight() + 8.0F,
                            0.0F,
                            new Color(i, true));
        }
    }

    @Unique
    private void rain$renderProgressBar(DrawContext drawcontext, float f) {
        if (ClientRenderDispatcher.INSTANCE.getLoaded()) {
            int i = Math.max(1, drawcontext.getScaledWindowWidth() - 48);
            int j = Math.max(80, Math.round(drawcontext.getScaledWindowWidth() * 0.26F));
            int k = Math.min(200, Math.min(i, j));
            int l = 3;
            int i1 = (drawcontext.getScaledWindowWidth() - k) / 2;
            int j1 = Math.round(drawcontext.getScaledWindowHeight() * 0.58F);
            int k1 = Math.round(k * Math.max(0.0F, Math.min(1.0F, this.rain$progress)));
            rain$fillRoundedRect(drawcontext, i1, j1, k, l, rain$withOpacity(-16250872, f));
            if (k1 > 0) {
                rain$fillRoundedRect(drawcontext, i1, j1, k1, l, rain$withOpacity(-1, f));
            }

            float f1 = 64.0F;
            float f2 = j1 - f1 - 10.0F;
            float f3 = drawcontext.getScaledWindowWidth() * 0.5F + f1 * 0.13F;
            GuiRenderQueue.enqueueA(
                    f3, f2, f1, rain$withOpacity(-1, f), ClientRenderPipeline.WINDOW_SPECIAL);
        }
    }

    @Unique
    private static void rain$fillRoundedRect(
            DrawContext drawcontext, int i, int j, int k, int l, int i1) {
        if (k > 0 && l > 0) {
            float f = Math.min(k * 0.5F, l * 0.5F);
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(ClientRenderPipeline.WINDOW_RECT)
                    .draw(i, j, k, l, f, new Color(i1, true));
        }
    }
}
