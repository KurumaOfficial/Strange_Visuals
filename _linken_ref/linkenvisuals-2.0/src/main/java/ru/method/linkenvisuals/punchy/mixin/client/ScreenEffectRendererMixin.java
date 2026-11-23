package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

@Mixin(InGameOverlayRenderer.class)
public class ScreenEffectRendererMixin {
  public ScreenEffectRendererMixin() {
  }

  @Invoker("renderFireOverlay")
  public static void punchy$renderFire(MatrixStack poseStack, VertexConsumerProvider bufferSource) {
    throw new AssertionError();
  }

  @Redirect(
    method = "renderOverlays(Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V",
    at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/InGameOverlayRenderer;renderFireOverlay(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V")
  )
  private static void punchy$skipFireOverlay(MatrixStack poseStack, VertexConsumerProvider bufferSource) {
    if (!PunchyConfig.isModEnabled() || PunchyConfig.disableEnhancedFireArmEffects()) {
      punchy$renderFire(poseStack, bufferSource);
    }
  }
}
