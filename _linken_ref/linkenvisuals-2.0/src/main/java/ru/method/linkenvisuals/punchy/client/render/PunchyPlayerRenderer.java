package ru.method.linkenvisuals.punchy.client.render;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import ru.method.linkenvisuals.punchy.client.access.TransformablePart;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;

public class PunchyPlayerRenderer {
  public PunchyPlayerRenderer() {
  }

  public static void render(AbstractClientPlayerEntity player, float partialTicks, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && player != null && buffer != null) {
      if (mc.getEntityRenderDispatcher().getRenderer(player) instanceof LivingEntityRenderer<?, ?, ?> livingRenderer) {
        if (livingRenderer.getModel() instanceof PlayerEntityModel playerModel) {
          playerModel.rightArm.resetTransform();
          playerModel.leftArm.resetTransform();
          poseStack.push();
          poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180.0F));
          Map<String, ModelPart> partsMap = new HashMap<>();
          partsMap.put("RightArm", playerModel.rightArm);
          partsMap.put("LeftArm", playerModel.leftArm);
          PunchyAnimationManager.POSE_HANDLER.applyTransformations(partsMap, partialTicks);
          PunchyAnimationManager.SWIM_HANDLER.applyTransformations(partsMap, partialTicks, false);
          copyMatrixToSleeve(playerModel.rightArm, playerModel.rightSleeve);
          copyMatrixToSleeve(playerModel.leftArm, playerModel.leftSleeve);
          Identifier texture = DefaultSkinHelper.getTexture();

          try {
            if (player.getSkinTextures() != null && player.getSkinTextures().texture() != null) {
              texture = player.getSkinTextures().texture();
            }
          } catch (Exception var13) {
          }

          VertexConsumer vertexConsumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(texture));
          playerModel.rightArm.render(poseStack, vertexConsumer, combinedLight, OverlayTexture.DEFAULT_UV);
          playerModel.leftArm.render(poseStack, vertexConsumer, combinedLight, OverlayTexture.DEFAULT_UV);
          playerModel.rightSleeve.render(poseStack, vertexConsumer, combinedLight, OverlayTexture.DEFAULT_UV);
          playerModel.leftSleeve.render(poseStack, vertexConsumer, combinedLight, OverlayTexture.DEFAULT_UV);
          poseStack.pop();
        }
      }
    }
  }

  private static void copyMatrixToSleeve(ModelPart arm, ModelPart sleeve) {
    if (((Object)arm) instanceof TransformablePart tArm && ((Object)sleeve) instanceof TransformablePart tSleeve) {
      tSleeve.punchy$setExplicitTransform(tArm.punchy$getExplicitTransform());
    }
  }
}
