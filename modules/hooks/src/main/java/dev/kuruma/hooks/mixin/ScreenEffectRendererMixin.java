package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.render.FireOverlayService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Applies the NoFire hide/offset/alpha settings to the vanilla fire overlay.
 *
 * <p>With the feature disabled every hook is a no-op. While enabled, hiding cancels the overlay;
 * otherwise the first fire translate gains the configured Y offset and the quad alpha is replaced.</p>
 */
@Mixin(ScreenEffectRenderer.class)
public abstract class ScreenEffectRendererMixin {
    @Inject(method = "renderFire", at = @At("HEAD"), cancellable = true)
    private static void kuruma$hideFire(
        PoseStack poseStack,
        MultiBufferSource bufferSource,
        TextureAtlasSprite sprite,
        CallbackInfo callbackInfo
    ) {
        FireOverlayService fire = KurumaCore.fireOverlayService();
        if (fire != null && fire.active() && fire.hidden()) {
            callbackInfo.cancel();
        }
    }

    @Inject(
        method = "renderFire",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V",
            ordinal = 0,
            shift = At.Shift.AFTER
        )
    )
    private static void kuruma$offsetFire(
        PoseStack poseStack,
        MultiBufferSource bufferSource,
        TextureAtlasSprite sprite,
        CallbackInfo callbackInfo
    ) {
        FireOverlayService fire = KurumaCore.fireOverlayService();
        if (fire != null && fire.active() && !fire.hidden()) {
            poseStack.translate(0.0f, fire.yOffset(), 0.0f);
        }
    }

    @Redirect(
        method = "renderFire",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor(FFFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
        )
    )
    private static VertexConsumer kuruma$fireAlpha(
        VertexConsumer instance,
        float red,
        float green,
        float blue,
        float alpha
    ) {
        FireOverlayService fire = KurumaCore.fireOverlayService();
        if (fire != null && fire.active() && !fire.hidden()) {
            return instance.setColor(red, green, blue, fire.alpha());
        }
        return instance.setColor(red, green, blue, alpha);
    }
}
