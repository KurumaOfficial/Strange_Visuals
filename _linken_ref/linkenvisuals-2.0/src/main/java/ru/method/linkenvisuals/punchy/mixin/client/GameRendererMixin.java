package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.render.HandRenderBobContext;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
  public GameRendererMixin() {
  }

  @Inject(method = "bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V", at = @At("HEAD"), cancellable = true)
  private void punchy$disableViewBobDuringSprint(MatrixStack poseStack, float tickDelta, CallbackInfo ci) {
    if (!(tickDelta < 0.0F)) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null) {
        if (mc.getCameraEntity() instanceof AbstractClientPlayerEntity player) {
          float delta = player.distanceMoved - player.lastDistanceMoved;
          float walk = -(player.distanceMoved + delta * tickDelta);
          float bob = MathHelper.lerp(tickDelta, player.prevStrideDistance, player.strideDistance);
          HandRenderBobContext.updateBobSample(walk, bob);
        }
      }
    }
  }
}
