package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.kuruma.api.client.LoadingIntro;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.hooks.RuntimeBridge;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.server.packs.resources.ReloadInstance;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Draws the loading screen of the chosen start screen style in place of vanilla's (ADR-0232). The
 * timeline is vanilla's own: the start is drawn solid until the reload is done and fades for a second
 * after a second; a reload in a running game fades in over half a second. Only the picture is the
 * style's: the screen beneath shows through the fades, and the reload is finished by vanilla's tick.
 *
 * <p>The loading screen the game opens with plays the start-up intro instead, when one is set (ADR-0475): it stays
 * until both the reload and the intro are done, then fades to the screen beneath over a second.
 */
@Mixin(LoadingOverlay.class)
abstract class LoadingOverlayMixin {

    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    @Final
    private ReloadInstance reload;

    @Shadow
    @Final
    private boolean fadeIn;

    @Shadow
    private float currentProgress;

    @Shadow
    private long fadeOutStart;

    @Shadow
    private long fadeInStart;

    @Unique
    private boolean kuruma$introAsked;

    @Unique
    private boolean kuruma$introPlays;

    /** The intro this loading screen plays: only the one the game opens with, asked once the client is up. */
    @Unique
    private LoadingIntro kuruma$intro() {
        if (fadeIn) {
            return null;
        }
        if (!kuruma$introAsked && KurumaRuntime.isReady()) {
            kuruma$introAsked = true;
            LoadingIntro intro = RuntimeBridge.override(OverrideSlots.LOADING_INTRO);
            kuruma$introPlays = intro != null && intro.claim();
        }
        return kuruma$introPlays ? RuntimeBridge.override(OverrideSlots.LOADING_INTRO) : null;
    }

    /** The reload being done is not enough while the intro still plays. */
    @ModifyReturnValue(method = "isReadyToFadeOut", at = @At("RETURN"))
    private boolean kuruma$waitForIntro(boolean ready) {
        if (!ready) {
            return false;
        }
        LoadingIntro intro = kuruma$intro();
        return intro == null || intro.finished();
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void kuruma$render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        LoadingIntro intro = kuruma$intro();
        if (intro != null) {
            kuruma$playIntro(intro, graphics, partialTick);
            callback.cancel();
            return;
        }
        StartScreens start = RuntimeBridge.startScreens();
        if (start == null || !start.paintsLoading()) {
            return;
        }
        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        long now = Util.getMillis();
        if (fadeIn && fadeInStart == -1L) {
            fadeInStart = now;
        }
        float out = fadeOutStart > -1L ? (now - fadeOutStart) / 1000.0F : -1.0F;
        float in = fadeInStart > -1L ? (now - fadeInStart) / 500.0F : -1.0F;
        float alpha;
        float backgroundAlpha;
        var screen = minecraft.screen;
        if (out >= 1.0F) {
            if (screen != null) {
                screen.renderWithTooltipAndSubtitles(graphics, 0, 0, partialTick);
            } else {
                minecraft.gui.renderDeferredSubtitles();
            }
            alpha = 1.0F - Mth.clamp(out - 1.0F, 0.0F, 1.0F);
            backgroundAlpha = alpha;
            graphics.nextStratum();
        } else if (fadeIn) {
            if (screen != null && in < 1.0F) {
                screen.renderWithTooltipAndSubtitles(graphics, mouseX, mouseY, partialTick);
            } else {
                minecraft.gui.renderDeferredSubtitles();
            }
            backgroundAlpha = (float) Mth.clamp(in, 0.15, 1.0);
            alpha = Mth.clamp(in, 0.0F, 1.0F);
            graphics.nextStratum();
        } else {
            backgroundAlpha = 1.0F;
            alpha = 1.0F;
        }
        float actual = reload.getActualProgress();
        currentProgress = Mth.clamp(currentProgress * 0.95F + actual * 0.050000012F, 0.0F, 1.0F);
        float shown = reload.isDone() ? 1.0F : currentProgress;
        start.renderLoading(graphics, width, height, shown, now, alpha, backgroundAlpha, fadeIn);
        if (out >= 2.0F) {
            minecraft.setOverlay(null);
        }
        callback.cancel();
    }

    /** The intro, solid while it plays and while the game loads, then fading for a second to the screen beneath. */
    @Unique
    private void kuruma$playIntro(LoadingIntro intro, GuiGraphics graphics, float partialTick) {
        long now = Util.getMillis();
        float out = fadeOutStart > -1L ? (now - fadeOutStart) / 1000.0F : -1.0F;
        float alpha = 1.0F;
        if (out >= 0.0F) {
            var screen = minecraft.screen;
            if (screen != null) {
                screen.renderWithTooltipAndSubtitles(graphics, 0, 0, partialTick);
            } else {
                minecraft.gui.renderDeferredSubtitles();
            }
            graphics.nextStratum();
            alpha = 1.0F - Mth.clamp(out, 0.0F, 1.0F);
        }
        if (out >= 1.0F) {
            // Fully faded: nothing of the intro is queued this frame, since the GUI is drawn after this method returns
            // and its texture is closed right here.
            minecraft.setOverlay(null);
            intro.release();
            return;
        }
        currentProgress = Mth.clamp(currentProgress * 0.95F + reload.getActualProgress() * 0.050000012F, 0.0F, 1.0F);
        intro.render(graphics, graphics.guiWidth(), graphics.guiHeight(), reload.isDone() ? -1.0F : currentProgress, alpha);
    }
}
