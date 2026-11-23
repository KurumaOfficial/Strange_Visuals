package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.render.HandRenderBobContext;
import ru.method.linkenvisuals.punchy.client.render.PunchyArmRenderer;
import ru.method.linkenvisuals.punchy.client.render.ToolKindResolver;
import ru.method.linkenvisuals.punchy.client.render.UseAnimationSuppressor;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.client.state.HandEquipStateMachine;
import ru.method.linkenvisuals.punchy.client.state.MovementStateMachine;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ItemInHandRendererInvoker;

@Mixin(HeldItemRenderer.class)
public class ItemInHandRendererMixin {
  private static final ThreadLocal<Transformation> PUNCHY_PREV_BASELINE = new ThreadLocal<>();
  private static final ThreadLocal<Boolean> PUNCHY_BASELINE_ACTIVE = ThreadLocal.withInitial(() -> false);

  public ItemInHandRendererMixin() {
  }

  @Inject(method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V", at = @At("HEAD"))
  private void punchy$renderFirstPersonModel(
    float partialTicks, MatrixStack poseStack, Immediate nodeCollector, ClientPlayerEntity player, int combinedLight, CallbackInfo ci
  ) {
    HandRenderBobContext.begin();
    if (punchy$shouldSuppressVanillaHandBob(player)) {
      punchy$applyInverseVanillaBob(poseStack);
    }

    PunchyArmRenderer.renderFirstPerson((HeldItemRenderer)(Object)this, player, partialTicks, poseStack, nodeCollector, combinedLight);
  }

  @Inject(
    method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
    at = @At("RETURN"),
    require = 0
  )
  private void punchy$endHandRenderContext(
    float partialTicks, MatrixStack poseStack, Immediate nodeCollector, ClientPlayerEntity player, int combinedLight, CallbackInfo ci
  ) {
    HandRenderBobContext.end();
  }

  @Inject(
    method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
    at = @At("HEAD"),
    cancellable = true
  )
  private void punchy$cancelVanillaArms(
    AbstractClientPlayerEntity player,
    float partialTick,
    float pitch,
    Hand hand,
    float swingProgress,
    ItemStack item,
    float equippedProgress,
    MatrixStack poseStack,
    VertexConsumerProvider nodeCollector,
    int combinedLight,
    CallbackInfo ci
  ) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc.options.getPerspective().isFirstPerson()) {
      if (mc.player != player) {
        return;
      }

      if (!PunchyConfig.isModEnabled()) {
        return;
      }

      if (HandEquipStateMachine.shouldAllowVanillaHandOut(hand)) {
        if (punchy$isActiveUseHand(player, hand)) {
          UseAnimationSuppressor.clear(hand);
          UseAnimationSuppressor.clearMeshStart(hand);
          UseAnimationSuppressor.force(false);
        }

        return;
      }

      if (PunchyConfig.isHandBlacklisted(player, hand)) {
        if (PunchyAnimationManager.shouldKeepBlacklistedOppositeHandForDualHanded(mc, hand)) {
          ci.cancel();
          return;
        }

        if (punchy$isActiveUseHand(player, hand)) {
          UseAnimationSuppressor.clear(hand);
          UseAnimationSuppressor.clearMeshStart(hand);
          UseAnimationSuppressor.force(false);
        }

        return;
      }

      ci.cancel();
    }
  }

  private static boolean punchy$isActiveUseHand(AbstractClientPlayerEntity player, Hand hand) {
    return player != null && hand != null && player.isUsingItem() && player.getActiveHand() == hand;
  }

  private static boolean punchy$shouldSuppressVanillaHandBob(ClientPlayerEntity player) {
    if (!PunchyConfig.isModEnabled()) {
      return false;
    } else if (player == null || !PunchyConfig.isHandBlacklisted(player, Hand.MAIN_HAND) && !PunchyConfig.isHandBlacklisted(player, Hand.OFF_HAND)) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && punchy$isBoatVehicle(mc.player)) {
        return false;
      } else if (PunchyConfig.enableCustomWalk()) {
        return true;
      } else {
        return !PunchyConfig.enableSprintArmSwing() ? false : MovementStateMachine.get().getSprintBlendAlpha() > 0.001F;
      }
    } else {
      return false;
    }
  }

  private static void punchy$applyInverseVanillaBob(MatrixStack poseStack) {
    if (poseStack != null && HandRenderBobContext.hasBobSample()) {
      float walk = HandRenderBobContext.getLastWalkDist();
      float bob = HandRenderBobContext.getLastBob();
      float phase = walk * 3.1415927F;
      float sin = MathHelper.sin(phase);
      float cos = MathHelper.cos(phase);
      poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-Math.abs(MathHelper.cos(phase - 0.2F) * bob) * 5.0F));
      poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-(sin * bob * 3.0F)));
      poseStack.translate(-(sin * bob * 0.5F), Math.abs(cos * bob), 0.0F);
    }
  }

  @Redirect(
    method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
    at = @At(
      value = "INVOKE",
      target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderArmHoldingItem(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IFFLnet/minecraft/util/Arm;)V"
    )
  )
  private void punchy$renderCustomArm(
    HeldItemRenderer instance,
    MatrixStack poseStack,
    VertexConsumerProvider nodeCollector,
    int combinedLight,
    float equipProgress,
    float swingProgress,
    Arm arm,
    AbstractClientPlayerEntity player,
    float partialTicks,
    float pitch,
    Hand hand,
    float swingProgressArg,
    ItemStack stack,
    float equippedProgress,
    MatrixStack originalPoseStack,
    VertexConsumerProvider originalCollector,
    int originalLight
  ) {
    if (!PunchyConfig.isModEnabled() || HandEquipStateMachine.shouldAllowVanillaHandOut(hand) || PunchyConfig.isHandBlacklisted(player, hand)) {
      ((ItemInHandRendererInvoker)instance).punchy$renderPlayerArm(poseStack, nodeCollector, combinedLight, equipProgress, swingProgress, arm);
    }
  }

  private static boolean punchy$isBoatVehicle(LivingEntity entity) {
    return entity != null && entity.getVehicle() instanceof AbstractBoatEntity;
  }

  @Inject(
    method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
    at = @At("HEAD")
  )
  private void punchy$lockUseDisplayBaseline(
    LivingEntity entity, ItemStack stack, ModelTransformationMode displayContext, boolean leftHanded, MatrixStack poseStack, VertexConsumerProvider buffer, int light, CallbackInfo ci
  ) {
    if (shouldSkipRenderItemHooksForInteractiveStuffCompat()) {
      clearBaselineHookState();
    } else if (entity != null && stack != null && !stack.isEmpty() && entity.isUsingItem()) {
      if (!PunchyConfig.isItemBlacklisted(stack)) {
        ItemStack useStack = entity.getActiveItem();
        if (useStack != null && !useStack.isEmpty() && ItemStack.areItemsAndComponentsEqual(stack, useStack)) {
          Transformation baseline = PunchyArmRenderer.resolveBaselineUseTransform(stack, displayContext, entity);
          if (baseline != null) {
            PUNCHY_PREV_BASELINE.set(PunchyArmRenderer.getBaselineUseTransform());
            PUNCHY_BASELINE_ACTIVE.set(true);
            PunchyArmRenderer.setBaselineUseTransform(baseline);
          }
        }
      }
    }
  }

  @Inject(
    method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
    at = @At("RETURN")
  )
  private void punchy$restoreUseDisplayBaseline(
    LivingEntity entity, ItemStack stack, ModelTransformationMode displayContext, boolean leftHanded, MatrixStack poseStack, VertexConsumerProvider buffer, int light, CallbackInfo ci
  ) {
    if (shouldSkipRenderItemHooksForInteractiveStuffCompat()) {
      clearBaselineHookState();
    } else if (PUNCHY_BASELINE_ACTIVE.get()) {
      PunchyArmRenderer.setBaselineUseTransform(PUNCHY_PREV_BASELINE.get());
      PUNCHY_PREV_BASELINE.remove();
      PUNCHY_BASELINE_ACTIVE.set(false);
    }
  }

  @ModifyVariable(
    method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
    at = @At("HEAD"),
    argsOnly = true
  )
  private ModelTransformationMode punchy$forceVanillaDisplay(ModelTransformationMode displayContext, LivingEntity entity, ItemStack stack) {
    if (!PunchyArmRenderer.shouldForceVanillaDisplay()) {
      return displayContext;
    } else if (!shouldForceVanillaDisplay(displayContext, entity, stack)) {
      return displayContext;
    } else if (displayContext == ModelTransformationMode.THIRD_PERSON_RIGHT_HAND) {
      return ModelTransformationMode.FIRST_PERSON_RIGHT_HAND;
    } else {
      return displayContext == ModelTransformationMode.THIRD_PERSON_LEFT_HAND ? ModelTransformationMode.FIRST_PERSON_LEFT_HAND : displayContext;
    }
  }

  private static boolean shouldForceVanillaDisplay(ModelTransformationMode displayContext, LivingEntity entity, ItemStack stack) {
    if (displayContext != ModelTransformationMode.THIRD_PERSON_RIGHT_HAND && displayContext != ModelTransformationMode.THIRD_PERSON_LEFT_HAND) {
      return false;
    } else if (entity != null && stack != null && !stack.isEmpty()) {
      if (entity.isUsingItem()) {
        ItemStack using = entity.getActiveItem();
        if (using != null && !using.isEmpty() && ItemStack.areItemsAndComponentsEqual(stack, using)) {
          return false;
        }
      }

      if (stack.getItem() instanceof TridentItem) {
        return false;
      } else if (PunchyConfig.isItemBlacklisted(stack)) {
        return false;
      } else {
        VanillaFirstPersonItemLayer.ToolKind kind = ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
        if (kind != VanillaFirstPersonItemLayer.ToolKind.INGREDIENT && kind != VanillaFirstPersonItemLayer.ToolKind.FOOD) {
          MinecraftClient mc = MinecraftClient.getInstance();
          if (mc == null) {
            return false;
          } else {
            ModelTransformationMode firstContext = displayContext == ModelTransformationMode.THIRD_PERSON_RIGHT_HAND ? ModelTransformationMode.FIRST_PERSON_RIGHT_HAND : ModelTransformationMode.FIRST_PERSON_LEFT_HAND;
            Transformation thirdTransform = PunchyArmRenderer.resolveBaselineUseTransform(stack, displayContext, entity);
            Transformation firstTransform = PunchyArmRenderer.resolveBaselineUseTransform(stack, firstContext, entity);
            if (thirdTransform != null && firstTransform != null) {
              Vector3f upThird = computeUpVector(thirdTransform);
              Vector3f upFirst = computeUpVector(firstTransform);
              if (upThird != null && upFirst != null) {
                float dot = upThird.dot(upFirst);
                return dot < 0.6F;
              } else {
                return false;
              }
            } else {
              return false;
            }
          }
        } else {
          return false;
        }
      }
    } else {
      return false;
    }
  }

  private static Vector3f computeUpVector(Transformation transform) {
    if (transform != null && transform.rotation != null) {
      Vector3f rotation = new Vector3f(transform.rotation);
      Matrix3f matrix = new Matrix3f()
        .rotateX((float)Math.toRadians(rotation.x))
        .rotateY((float)Math.toRadians(rotation.y))
        .rotateZ((float)Math.toRadians(rotation.z));
      Vector3f up = new Vector3f(0.0F, 1.0F, 0.0F);
      matrix.transform(up);
      if (up.lengthSquared() > 0.0F) {
        up.normalize();
      }

      return up;
    } else {
      return null;
    }
  }

  private static boolean shouldSkipRenderItemHooksForInteractiveStuffCompat() {
    if (!PunchyConfig.isInteractiveStuffCompatEnabled()) {
      return false;
    } else {
      MinecraftClient mc = MinecraftClient.getInstance();
      return mc != null && mc.options != null && mc.options.getPerspective().isFirstPerson();
    }
  }

  private static void clearBaselineHookState() {
    PunchyArmRenderer.setBaselineUseTransform(PUNCHY_PREV_BASELINE.get());
    PUNCHY_PREV_BASELINE.remove();
    PUNCHY_BASELINE_ACTIVE.set(false);
  }
}
