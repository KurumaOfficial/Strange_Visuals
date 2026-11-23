package ru.method.linkenvisuals.punchy.client.modelparts;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import ru.method.linkenvisuals.punchy.client.render.CustomItemModelRenderer;

final class RenderStateMachine {
  RenderStateMachine() {
  }

  boolean tryRenderItem(
    ItemStack stack,
    ClientPlayerEntity player,
    Arm arm,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int packedLight,
    float partialTicks,
    boolean applyDisplay
  ) {
    return CustomItemModelRenderer.tryRender(stack, player, arm, poseStack, buffer, packedLight, partialTicks, applyDisplay);
  }
}
