package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.state.AttackActionTracker;
import ru.method.linkenvisuals.punchy.client.state.SpearStateMachine;
import ru.method.linkenvisuals.punchy.client.state.UseActionTracker;

@Mixin(LivingEntity.class)
public class LivingEntitySwingMixin {
  private static final long USE_SWING_GUARD_NANOS = 250000000L;

  public LivingEntitySwingMixin() {
  }

  @Inject(method = "swingHand(Lnet/minecraft/util/Hand;Z)V", at = @At("HEAD"))
  private void punchy$onSwing(Hand hand, boolean fromServer, CallbackInfo ci) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && mc.player != null) {
      if ((Object)this == mc.player) {
        if (UseActionTracker.peekTrigger() == null) {
          if (!UseActionTracker.wasRecentUse(250000000L)) {
            if (mc.options == null || !mc.options.useKey.isPressed() || mc.options.attackKey.isPressed()) {
              if (mc.crosshairTarget == null || mc.crosshairTarget.getType() != Type.BLOCK || !shouldIgnoreBlockSwing(mc.player.getStackInHand(hand))) {
                AttackActionTracker.recordAttack(hand);
              }
            }
          }
        }
      }
    }
  }

  private static boolean shouldIgnoreBlockSwing(ItemStack stack) {
    return !SpearStateMachine.isSpearStack(stack);
  }
}
