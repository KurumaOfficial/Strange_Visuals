package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.AbstractMinecartEntityRenderer;
import net.minecraft.client.render.entity.state.MinecartEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.punchy.client.render.MinecartInHandContext;

@Mixin(AbstractMinecartEntityRenderer.class)
public class MinecartRendererMixin {
  @Unique
  private static final ThreadLocal<Boolean> PUNCHY_TNT_OFFSET = ThreadLocal.withInitial(() -> false);

  public MinecartRendererMixin() {
  }

  @Inject(
    method = "renderBlock(Lnet/minecraft/client/render/entity/state/MinecartEntityRenderState;Lnet/minecraft/block/BlockState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
    at = @At("HEAD"),
    cancellable = true
  )
  private void punchy$offsetTntHead(
    MinecartEntityRenderState cart, BlockState blockState, MatrixStack matrices, VertexConsumerProvider buffer, int light, CallbackInfo ci
  ) {
    if (MinecartInHandContext.isActive()) {
      if (EntityType.CHEST_MINECART.equals(MinecartInHandContext.getType())) {
        ci.cancel();
      } else if (blockState != null && blockState.getBlock() == Blocks.TNT) {
        float offset = MinecartInHandContext.getTntOffset();
        if (offset != 0.0F) {
          matrices.push();
          matrices.translate(0.0F, offset, 0.0F);
          PUNCHY_TNT_OFFSET.set(true);
        }
      }
    }
  }

  @Inject(
    method = "renderBlock(Lnet/minecraft/client/render/entity/state/MinecartEntityRenderState;Lnet/minecraft/block/BlockState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
    at = @At("RETURN")
  )
  private void punchy$offsetTntTail(
    MinecartEntityRenderState cart, BlockState blockState, MatrixStack matrices, VertexConsumerProvider buffer, int light, CallbackInfo ci
  ) {
    if (PUNCHY_TNT_OFFSET.get()) {
      PUNCHY_TNT_OFFSET.set(false);
      matrices.pop();
    }
  }
}
