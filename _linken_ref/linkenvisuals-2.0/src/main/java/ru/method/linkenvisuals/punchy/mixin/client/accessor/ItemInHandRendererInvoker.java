package ru.method.linkenvisuals.punchy.mixin.client.accessor;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(HeldItemRenderer.class)
public interface ItemInHandRendererInvoker {
  @Invoker("renderArmHoldingItem")
  void punchy$renderPlayerArm(MatrixStack var1, VertexConsumerProvider var2, int var3, float var4, float var5, Arm var6);

  @Invoker("renderFirstPersonMap")
  void punchy$renderMap(MatrixStack var1, VertexConsumerProvider var2, int var3, ItemStack var4);
}
