package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.punchy.compat.SwordBlockingMechanicsCompat;

@Pseudo
@Mixin(targets = "fuzs/swordblockingmechanics/handler/SwordBlockingHandler", remap = false)
public class SwordBlockingMechanicsHandlerMixin {
  public SwordBlockingMechanicsHandlerMixin() {
  }

  @Inject(method = "onUseItem", at = @At("RETURN"), require = 0)
  private static void punchy$onSwordBlockingUseItem(PlayerEntity player, World level, Hand interactionHand, CallbackInfoReturnable<Object> cir) {
    if (player != null && player.isUsingItem() && player.getActiveHand() == interactionHand) {
      SwordBlockingMechanicsCompat.recordBlockingStart(player, interactionHand);
    }
  }

  @Inject(method = "onUseItemStop", at = @At("HEAD"), require = 0)
  private static void punchy$onSwordBlockingUseItemStop(
    LivingEntity livingEntity, ItemStack itemStack, int remainingUseDuration, CallbackInfoReturnable<Object> cir
  ) {
    if (livingEntity instanceof PlayerEntity player) {
      SwordBlockingMechanicsCompat.recordBlockingStop(player, player.getActiveHand());
    }
  }
}
