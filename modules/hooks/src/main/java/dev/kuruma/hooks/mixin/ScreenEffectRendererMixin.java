package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FireValue;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Hides, lowers or fades the fire overlay of a burning player, as the overriding value says. */
@Mixin(ScreenEffectRenderer.class)
public abstract class ScreenEffectRendererMixin {

    @Inject(method = "renderFire", at = @At("HEAD"), cancellable = true)
    private static void kuruma$hideFire(PoseStack pose, MultiBufferSource buffers, TextureAtlasSprite sprite,
        CallbackInfo callbackInfo) {
        FireValue fire = RuntimeBridge.override(OverrideSlots.FIRE_OVERLAY);
        if (fire != null && fire.hidden()) {
            callbackInfo.cancel();
        }
    }

    @Inject(
        method = "renderFire",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V", ordinal = 0,
            shift = At.Shift.AFTER)
    )
    private static void kuruma$lowerFire(PoseStack pose, MultiBufferSource buffers, TextureAtlasSprite sprite,
        CallbackInfo callbackInfo) {
        FireValue fire = RuntimeBridge.override(OverrideSlots.FIRE_OVERLAY);
        if (fire != null) {
            pose.translate(0.0f, fire.offsetY(), 0.0f);
        }
    }

    @ModifyArg(
        method = "renderFire",
        at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor(FFFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;"),
        index = 3
    )
    private static float kuruma$fadeFire(float alpha) {
        FireValue fire = RuntimeBridge.override(OverrideSlots.FIRE_OVERLAY);
        return fire == null ? alpha : fire.alpha();
    }
}
