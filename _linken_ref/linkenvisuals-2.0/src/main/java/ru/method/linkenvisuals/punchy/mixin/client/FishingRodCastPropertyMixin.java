package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.render.entity.FishingBobberEntityRenderer;
import net.minecraft.client.render.item.property.bool.FishingRodCastProperty;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.PlayerFishingAccessor;

@Mixin(FishingRodCastProperty.class)
public class FishingRodCastPropertyMixin {
  public FishingRodCastPropertyMixin() {
  }

  @Inject(
    method = "getValue(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/world/ClientWorld;Lnet/minecraft/entity/LivingEntity;ILnet/minecraft/item/ModelTransformationMode;)Z",
    at = @At("HEAD"),
    cancellable = true
  )
  private void punchy$fixCastWhenStackIsCopied(
    ItemStack stack, ClientWorld level, LivingEntity entity, int seed, ModelTransformationMode displayContext, CallbackInfoReturnable<Boolean> cir
  ) {
    if (entity instanceof PlayerEntity player && stack != null && !stack.isEmpty()) {
      if (displayContext == ModelTransformationMode.FIRST_PERSON_RIGHT_HAND
        || displayContext == ModelTransformationMode.FIRST_PERSON_LEFT_HAND
        || displayContext == ModelTransformationMode.THIRD_PERSON_RIGHT_HAND
        || displayContext == ModelTransformationMode.THIRD_PERSON_LEFT_HAND) {
        if (((PlayerFishingAccessor)player).punchy$getFishing() != null) {
          Arm holdingArm = FishingBobberEntityRenderer.getArmHoldingRod(player);
          if (holdingArm != null) {
            ItemStack held = player.getStackInArm(holdingArm);
            if (held != null && !held.isEmpty() && ItemStack.areItemsAndComponentsEqual(held, stack)) {
              cir.setReturnValue(true);
            }
          }
        }
      }
    }
  }
}
