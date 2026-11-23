package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.punchy.compat.SwordBlockingMechanicsCompat;

@Pseudo
@Mixin(targets = "fuzs/swordblockingmechanics/client/handler/FirstPersonRenderingHandler", remap = false)
public class SwordBlockingMechanicsFirstPersonRenderMixin {
  public SwordBlockingMechanicsFirstPersonRenderMixin() {
  }

  @Inject(
    method = "onRenderBothHands(Lnet/minecraft/client/renderer/ItemInHandRenderer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/world/entity/HumanoidArm;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IFFFFF)Lfuzs/puzzleslib/api/event/v1/core/EventResult;",
    at = @At("HEAD"),
    cancellable = true,
    require = 0
  )
  private static void punchy$disableSwordBlockingFirstPersonRender(
    HeldItemRenderer itemInHandRenderer,
    Hand interactionHand,
    AbstractClientPlayerEntity player,
    Arm humanoidArm,
    ItemStack itemStack,
    MatrixStack poseStack,
    VertexConsumerProvider bufferSource,
    int combinedLight,
    float partialTick,
    float interpolatedPitch,
    float swingProgress,
    float equipProgress,
    CallbackInfoReturnable<Object> cir
  ) {
    if (SwordBlockingMechanicsCompat.isAvailable()) {
      Object pass = SwordBlockingMechanicsCompat.getEventResultPass();
      if (pass != null) {
        cir.setReturnValue(pass);
        cir.cancel();
      }
    }
  }
}
