package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.client.state.AttackActionTracker;
import ru.method.linkenvisuals.punchy.client.state.SpearStateMachine;
import ru.method.linkenvisuals.punchy.client.state.UseActionTracker;
import ru.method.linkenvisuals.punchy.client.state.UseItemStateMachine;

@Mixin(MinecraftClient.class)
public class MinecraftMixin {
  public MinecraftMixin() {
  }

  @Inject(method = "handleInputEvents()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;dropSelectedItem(Z)Z"))
  private void punchy$onDropKeyUse(CallbackInfo ci) {
    MinecraftClient mc = (MinecraftClient)(Object)this;
    if (mc.player != null) {
      ClientPlayerEntity player = mc.player;
      ItemStack stack = player.getMainHandStack();
      if (stack != null && !stack.isEmpty()) {
        UseItemStateMachine.capturePendingDropSnapshot(Hand.MAIN_HAND, stack);
        UseActionTracker.recordUse(Hand.MAIN_HAND, UseActionTracker.TriggerType.DROP_ITEM);
      }
    }
  }

  @Inject(method = "doAttack()Z", at = @At("HEAD"))
  private void punchy$onStartAttackHead(CallbackInfoReturnable<Boolean> cir) {
    MinecraftClient mc = (MinecraftClient)(Object)this;
    AttackActionTracker.recordCriticalCandidate(mc);
  }

  @Inject(method = "doAttack()Z", at = @At("RETURN"))
  private void punchy$onStartAttackReturn(CallbackInfoReturnable<Boolean> cir) {
    MinecraftClient mc = (MinecraftClient)(Object)this;
    if (cir.getReturnValue() != null && (Boolean)cir.getReturnValue()) {
      if (mc.player != null
        && mc.crosshairTarget != null
        && mc.crosshairTarget.getType() == Type.BLOCK
        && shouldSuppressBlockAttack(mc.player.getMainHandStack())) {
        AttackActionTracker.clearPendingCritical();
      } else {
        AttackActionTracker.recordAttack();
      }
    } else {
      AttackActionTracker.clearPendingCritical();
    }
  }

  private static boolean shouldSuppressBlockAttack(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else {
      return SpearStateMachine.isSpearStack(stack) ? false : ToolTuning.hasCustomAnimationType(stack, "mining_v2");
    }
  }
}
