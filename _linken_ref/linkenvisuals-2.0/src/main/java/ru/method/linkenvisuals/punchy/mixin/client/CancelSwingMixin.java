package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class CancelSwingMixin {
  public CancelSwingMixin() {
  }

  @Inject(method = "getHandSwingProgress(F)F", at = @At("HEAD"), cancellable = true)
  private void punchy$freezeSwing(float partialTick, CallbackInfoReturnable<Float> cir) {
  }
}
