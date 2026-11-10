package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.render.HandShaderService;
import dev.kuruma.api.render.HandTweakService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Applies HandTweaks offsets, scale and swing replacement to the first-person hand pass.
 */
@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {
    @Inject(method = "renderHandsWithItems", at = @At("HEAD"))
    private void kuruma$beforeHandShader(
        float tickDelta,
        PoseStack matrices,
        SubmitNodeCollector collector,
        LocalPlayer player,
        int light,
        CallbackInfo ci
    ) {
        HandShaderService service = KurumaCore.handShaderService();
        if (service != null) {
            service.beforeHands();
        }
    }

    @Inject(method = "renderHandsWithItems", at = @At("TAIL"))
    private void kuruma$afterHandShader(
        float tickDelta,
        PoseStack matrices,
        SubmitNodeCollector collector,
        LocalPlayer player,
        int light,
        CallbackInfo ci
    ) {
        HandShaderService service = KurumaCore.handShaderService();
        if (service != null) {
            service.afterHands();
        }
    }

    @Inject(
        method = "renderArmWithItem",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V",
            shift = At.Shift.AFTER
        )
    )
    private void kuruma$handOffsets(
        AbstractClientPlayer player,
        float tickDelta,
        float pitch,
        InteractionHand hand,
        float swingProgress,
        ItemStack stack,
        float equipProgress,
        PoseStack matrices,
        SubmitNodeCollector collector,
        int light,
        CallbackInfo ci
    ) {
        HandTweakService service = KurumaCore.handTweakService();
        if (service != null) {
            service.applyOffsets(hand, stack, matrices);
        }
    }

    @WrapOperation(
        method = "renderArmWithItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
        )
    )
    private void kuruma$handScale(
        ItemInHandRenderer instance,
        LivingEntity entity,
        ItemStack stack,
        ItemDisplayContext context,
        PoseStack matrices,
        SubmitNodeCollector collector,
        int light,
        Operation<Void> original,
        @Local(argsOnly = true) InteractionHand hand
    ) {
        HandTweakService service = KurumaCore.handTweakService();
        float scale = service == null ? 1.0f : service.scale(hand);
        if (scale == 1.0f) {
            original.call(instance, entity, stack, context, matrices, collector, light);
            return;
        }
        matrices.pushPose();
        matrices.scale(scale, scale, scale);
        original.call(instance, entity, stack, context, matrices, collector, light);
        matrices.popPose();
    }

    @WrapOperation(
        method = "renderArmWithItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;swingArm(FLcom/mojang/blaze3d/vertex/PoseStack;ILnet/minecraft/world/entity/HumanoidArm;)V",
            ordinal = 2
        )
    )
    private void kuruma$swing(
        ItemInHandRenderer instance,
        float swingProgress,
        PoseStack matrices,
        int armX,
        HumanoidArm arm,
        Operation<Void> original,
        @Local(argsOnly = true) InteractionHand hand
    ) {
        HandTweakService service = KurumaCore.handTweakService();
        if (service != null && service.overridesSwing(hand)) {
            service.applySwing(matrices, swingProgress);
            return;
        }
        original.call(instance, swingProgress, matrices, armX, arm);
    }
}
