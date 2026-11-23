package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsParticleSystem;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

@Mixin(WorldRenderer.class)
public class LevelRendererMixin {
  public LevelRendererMixin() {
  }

  @Inject(
    method = "render(Lnet/minecraft/client/util/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/GameRenderer;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V",
    at = @At("TAIL")
  )
  private void punchy$renderReleasedItemParticles(
    ObjectAllocator graphicsResourceAllocator,
    RenderTickCounter deltaTracker,
    boolean renderBlockOutline,
    Camera camera,
    GameRenderer gameRenderer,
    Matrix4f modelViewMatrix,
    Matrix4f projectionMatrix,
    CallbackInfo ci
  ) {
    if (PunchyConfig.isModEnabled()) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.world != null) {
        Matrix4f particleModelView = new Matrix4f(modelViewMatrix);
        particleModelView.setTranslation(0.0F, 0.0F, 0.0F);
        MatrixStack worldBasePose = new MatrixStack();
        worldBasePose.peek().getPositionMatrix().set(particleModelView);
        worldBasePose.peek().getNormalMatrix().set(new Matrix3f(particleModelView));
        Immediate buffer = client.getBufferBuilders().getEntityVertexConsumers();
        ModelPartsParticleSystem.renderReleasedParticlesInWorld(client, buffer, worldBasePose);
        buffer.draw();
      }
    }
  }
}
