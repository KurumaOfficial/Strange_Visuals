package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.HandTransform;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.hooks.HandDrawing;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lets a feature move, size and swing the first-person hands ({@link OverrideSlots#HAND_TRANSFORM}).
 *
 * <p>For an ordinary held item vanilla first raises the hand by the equip progress
 * ({@code applyItemArmTransform}, the fifth call) and then, for whacking items, swings it
 * ({@code swingArm}, the third call). A replacing swing takes both places, as the reference's did.
 *
 * <p>Around each first-person item the layers of {@link OverrideSlots#HAND_ITEM_LAYERS} are drawn, with
 * the item's own pose and collector; they may leave vanilla's item out.
 *
 * <p>When a hand pass listener asks for split hands ({@link dev.kuruma.api.client.HandPass}), each
 * hand is drawn to the screen as soon as it is submitted and reported, before the next one.
 */
@Mixin(ItemInHandRenderer.class)
abstract class ItemInHandRendererMixin {

    @Unique
    private boolean kuruma$swingReplaced;
    @Unique
    private boolean kuruma$splitHands;

    @WrapOperation(method = "renderArmWithItem", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/player/AbstractClientPlayer;getMainArm()Lnet/minecraft/world/entity/HumanoidArm;"),
        require = 2)
    private HumanoidArm kuruma$visualMainArm(AbstractClientPlayer player, Operation<HumanoidArm> original) {
        HumanoidArm arm = original.call(player);
        HandTransform transform = RuntimeBridge.override(OverrideSlots.HAND_TRANSFORM);
        return transform == null ? arm : transform.renderedMainArm(arm);
    }

    @Inject(method = "renderHandsWithItems", at = @At("HEAD"))
    private void kuruma$askSplit(float partialTick, PoseStack pose, SubmitNodeCollector collector,
                                 net.minecraft.client.player.LocalPlayer player, int light, CallbackInfo callbackInfo) {
        HandTransform transform = RuntimeBridge.override(OverrideSlots.HAND_TRANSFORM);
        if (transform != null) {
            transform.beginFrame(player);
        }
        kuruma$splitHands = RuntimeBridge.splitHands();
    }

    /** A transform that moves both arms has the off hand drawn although the game leaves it out (a bow in use, ADR-0441). */
    @com.llamalad7.mixinextras.injector.ModifyExpressionValue(method = "renderHandsWithItems", at = @At(value = "FIELD",
        target = "Lnet/minecraft/client/renderer/ItemInHandRenderer$HandRenderSelection;renderOffHand:Z"))
    private boolean kuruma$bothHands(boolean renderOffHand) {
        if (renderOffHand) {
            return true;
        }
        HandTransform transform = RuntimeBridge.override(OverrideSlots.HAND_TRANSFORM);
        return transform != null && transform.drawsBothHands(net.minecraft.client.Minecraft.getInstance().player);
    }

    /** A transform that draws the hand itself takes vanilla's drawing of it (ADR-0307). */
    @Inject(method = "renderArmWithItem", at = @At("HEAD"), cancellable = true)
    private void kuruma$drawHand(AbstractClientPlayer player, float partialTick, float pitch, InteractionHand hand,
                                 float swingProgress, ItemStack stack, float equipProgress, PoseStack pose,
                                 SubmitNodeCollector collector, int light, CallbackInfo callbackInfo) {
        HandTransform transform = RuntimeBridge.override(OverrideSlots.HAND_TRANSFORM);
        if (transform == null || !transform.drawsHands() || player.isScoping()
            || stack.has(net.minecraft.core.component.DataComponents.MAP_ID) && !transform.drawsMaps()) {
            return;
        }
        HumanoidArm main = transform.renderedMainArm(player.getMainArm());
        HumanoidArm arm = hand == InteractionHand.MAIN_HAND ? main : main.getOpposite();
        ItemInHandRenderer renderer = (ItemInHandRenderer) (Object) this;
        HandDrawing draw = new HandDrawing(transform, player, hand, arm, stack, swingProgress, equipProgress, pose,
            collector, light, renderer);
        if (transform.drawHand(draw)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderArmWithItem", at = @At(value = "INVOKE",
        target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", ordinal = 0, shift = At.Shift.AFTER))
    private void kuruma$offset(AbstractClientPlayer player, float partialTick, float pitch, InteractionHand hand,
                               float swingProgress, ItemStack stack, float equipProgress, PoseStack pose,
                               SubmitNodeCollector collector, int light, CallbackInfo callbackInfo,
                               @Local HumanoidArm renderedArm) {
        kuruma$swingReplaced = false;
        HandTransform transform = RuntimeBridge.override(OverrideSlots.HAND_TRANSFORM);
        if (transform != null) {
            transform.offset(pose, hand, stack, renderedArm, equipProgress);
        }
    }

    @WrapOperation(method = "renderArmWithItem", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V",
        ordinal = 4))
    private void kuruma$raise(ItemInHandRenderer renderer, PoseStack pose, HumanoidArm arm, float equipProgress,
                              Operation<Void> original, @Local(argsOnly = true) InteractionHand hand,
                              @Local(argsOnly = true, ordinal = 2) float swingProgress,
                              @Local(argsOnly = true) ItemStack stack) {
        HandTransform transform = RuntimeBridge.override(OverrideSlots.HAND_TRANSFORM);
        boolean whacks = stack.getSwingAnimation().type() == net.minecraft.world.item.SwingAnimationType.WHACK;
        if (transform != null && whacks
            && transform.swing(pose, hand, swingProgress, equipProgress, arm == HumanoidArm.RIGHT ? 1 : -1, arm)) {
            kuruma$swingReplaced = true;
            return;
        }
        original.call(renderer, pose, arm, equipProgress);
    }

    @WrapOperation(method = "renderArmWithItem", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;swingArm(FLcom/mojang/blaze3d/vertex/PoseStack;ILnet/minecraft/world/entity/HumanoidArm;)V",
        ordinal = 2))
    private void kuruma$swing(ItemInHandRenderer renderer, float swingProgress, PoseStack pose, int side, HumanoidArm arm,
                              Operation<Void> original) {
        if (kuruma$swingReplaced) {
            kuruma$swingReplaced = false;
            return;
        }
        original.call(renderer, swingProgress, pose, side, arm);
    }

    @WrapOperation(method = "renderArmWithItem", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
    private void kuruma$itemPose(ItemInHandRenderer renderer, LivingEntity entity, ItemStack stack, ItemDisplayContext context,
                                 PoseStack pose, SubmitNodeCollector collector, int light, Operation<Void> original,
                                 @Local(argsOnly = true) InteractionHand hand) {
        HandTransform transform = RuntimeBridge.override(OverrideSlots.HAND_TRANSFORM);
        if (transform != null) {
            HumanoidArm arm = context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
            // Both item paths go directly to the end of vanilla's per-hand pose scope after this draw.
            transform.itemPose(pose, hand, stack, arm, entity.getUseItem());
        }
        HandDrawing.submitItem(renderer, entity, stack, context, pose, collector, light, hand,
            (r, e, st, c, p, col, l) -> original.call(r, e, st, c, p, col, l));
    }

    /** Takes out the hands' lag behind the view's pitch (ordinal 0) and yaw (ordinal 1) when hidden. */
    @ModifyArg(method = "renderHandsWithItems", at = @At(value = "INVOKE",
        target = "Lcom/mojang/math/Axis;rotationDegrees(F)Lorg/joml/Quaternionf;", ordinal = 0))
    private float kuruma$pitchSway(float degrees) {
        return RuntimeBridge.hideVanillaOverlay(OverlayEffect.HAND_SWAY) ? 0.0f : degrees;
    }

    @ModifyArg(method = "renderHandsWithItems", at = @At(value = "INVOKE",
        target = "Lcom/mojang/math/Axis;rotationDegrees(F)Lorg/joml/Quaternionf;", ordinal = 1))
    private float kuruma$yawSway(float degrees) {
        return RuntimeBridge.hideVanillaOverlay(OverlayEffect.HAND_SWAY) ? 0.0f : degrees;
    }

    /** Sways each hand with the view sway, if one is set (SmoothCamera). */
    @WrapOperation(method = "renderHandsWithItems", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
    private void kuruma$swayHand(ItemInHandRenderer renderer, net.minecraft.client.player.AbstractClientPlayer player, float partialTick,
                                 float pitch, net.minecraft.world.InteractionHand hand, float swing, net.minecraft.world.item.ItemStack item,
                                 float equip, PoseStack pose, net.minecraft.client.renderer.SubmitNodeCollector collector, int light,
                                 Operation<Void> original) {
        dev.kuruma.api.client.ViewSway sway = RuntimeBridge.override(OverrideSlots.VIEW_SWAY);
        if (sway == null) {
            original.call(renderer, player, partialTick, pitch, hand, swing, item, equip, pose, collector, light);
        } else {
            pose.pushPose();
            sway.applyToHand(pose);
            original.call(renderer, player, partialTick, pitch, hand, swing, item, equip, pose, collector, light);
            pose.popPose();
        }
        if (kuruma$splitHands) {
            net.minecraft.client.Minecraft minecraft = net.minecraft.client.Minecraft.getInstance();
            minecraft.gameRenderer.getFeatureRenderDispatcher().renderAllFeatures();
            minecraft.renderBuffers().bufferSource().endBatch();
            RuntimeBridge.handDrawn(hand == InteractionHand.MAIN_HAND, item);
        }
    }
}
