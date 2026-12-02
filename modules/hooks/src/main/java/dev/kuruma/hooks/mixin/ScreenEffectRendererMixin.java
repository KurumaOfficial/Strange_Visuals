package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.HandItemFade;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FireValue;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hides, lowers or fades the fire overlay of a burning player, hides the block overlay seen with the
 * head inside a block, and sizes and fades the totem that pops up over the screen, as the overriding values say.
 */
@Mixin(ScreenEffectRenderer.class)
public abstract class ScreenEffectRendererMixin {

    @Shadow
    private ItemStack itemActivationItem;

    @Inject(method = "renderFire", at = @At("HEAD"), cancellable = true)
    private static void kuruma$hideFire(PoseStack pose, MultiBufferSource buffers, TextureAtlasSprite sprite,
        CallbackInfo callbackInfo) {
        FireValue fire = RuntimeBridge.override(OverrideSlots.FIRE_OVERLAY);
        if (fire != null && fire.hidden()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderWater", at = @At("HEAD"), cancellable = true)
    private static void kuruma$hideWater(net.minecraft.client.Minecraft minecraft, PoseStack pose,
        MultiBufferSource buffers, CallbackInfo callbackInfo) {
        if (RuntimeBridge.hideVanillaOverlay(OverrideSlots.OverlayEffect.WATER_OVERLAY)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderTex", at = @At("HEAD"), cancellable = true)
    private static void kuruma$hideBlockOverlay(TextureAtlasSprite sprite, PoseStack pose, MultiBufferSource buffers,
        CallbackInfo callbackInfo) {
        OverrideSlots.HiddenOverlays hidden = RuntimeBridge.override(OverrideSlots.HIDDEN_OVERLAYS);
        if (hidden != null && hidden.blockOverlay()) {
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

    @Inject(
        method = "renderItemActivationAnimation",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V", ordinal = 0,
            shift = At.Shift.AFTER)
    )
    private void kuruma$totemSize(PoseStack pose, float partialTick, SubmitNodeCollector collector, CallbackInfo callbackInfo) {
        Float size = RuntimeBridge.override(OverrideSlots.TOTEM_SIZE);
        if (size != null) {
            pose.scale(size, size, size);
        }
    }

    /**
     * Draws the item that pops up over the screen as vanilla does, at the opacity the overriding value gives
     * it (ADR-0293): the same submit, so the model, the light and the order of drawing are vanilla's and only
     * the alpha changes (the way of ADR-0238). Zero leaves the item out; the pop-up's motion and sound stay.
     */
    @WrapOperation(method = "renderItemActivationAnimation", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"))
    private void kuruma$fadePopUp(ItemStackRenderState state, PoseStack pose, SubmitNodeCollector collector, int light,
                                  int overlay, int outline, Operation<Void> original) {
        HandItemFade fade = RuntimeBridge.override(OverrideSlots.TOTEM_POP_FADE);
        float opacity = fade == null ? 1.0f : fade.opacity(itemActivationItem);
        if (opacity >= 1.0f) {
            original.call(state, pose, collector, light, overlay, outline);
        } else if (opacity > 0.0f) {
            dev.kuruma.hooks.HeldItemFade.begin(opacity);
            try {
                original.call(state, pose, collector, light, overlay, outline);
            } finally {
                dev.kuruma.hooks.HeldItemFade.end();
            }
        }
    }
}
