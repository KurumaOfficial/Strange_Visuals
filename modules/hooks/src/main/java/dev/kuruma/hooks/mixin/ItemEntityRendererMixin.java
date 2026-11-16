package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.ItemGroundState;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Item physics ({@link OverrideSlots#ITEM_PHYSICS}): no bobbing and no turning; the item scaled and
 * laid flat, spinning flat while in the air. Also the item preview's look of dropped items
 * ({@link OverrideSlots#ITEM_PREVIEW}): their scale and the tint of their block-entity model.
 */
@Mixin(ItemEntityRenderer.class)
abstract class ItemEntityRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V",
        at = @At("TAIL"))
    private void kuruma$ground(ItemEntity item, ItemEntityRenderState state, float partialTick, CallbackInfo callbackInfo) {
        ((ItemGroundState) state).kuruma$onGround(item.onGround());
        ((ItemGroundState) state).kuruma$stack(item.getItem());
    }

    @ModifyVariable(method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At("STORE"), ordinal = 1)
    private float kuruma$bob(float bob) {
        return RuntimeBridge.override(OverrideSlots.ITEM_PHYSICS) == null ? bob : 0.0f;
    }

    @WrapOperation(method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/item/ItemEntity;getSpin(FF)F"))
    private float kuruma$spin(float age, float offset, Operation<Float> original) {
        return RuntimeBridge.override(OverrideSlots.ITEM_PHYSICS) == null ? original.call(age, offset) : 0.0f;
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/ItemEntityRenderer;submitMultipleFromCount(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/ItemClusterRenderState;Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/phys/AABB;)V"))
    private void kuruma$layFlat(ItemEntityRenderState state, PoseStack pose, SubmitNodeCollector collector,
                                CameraRenderState camera, CallbackInfo callbackInfo) {
        RuntimeBridge.layItemFlat(pose, state.ageInTicks, ((ItemGroundState) state).kuruma$onGround());
        RuntimeBridge.beginDroppedItem(pose, ((ItemGroundState) state).kuruma$stack(), ((ItemGroundState) state).kuruma$onGround());
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/ItemEntityRenderer;submitMultipleFromCount(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/ItemClusterRenderState;Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/phys/AABB;)V",
            shift = At.Shift.AFTER))
    private void kuruma$dropped(ItemEntityRenderState state, PoseStack pose, SubmitNodeCollector collector,
                                CameraRenderState camera, CallbackInfo callbackInfo) {
        RuntimeBridge.endDroppedItem();
    }
}
