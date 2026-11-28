package ru.pulse.mixin.handanim;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.entity.AbstractMinecartRenderer;
import net.minecraft.client.renderer.entity.state.MinecartRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.hm;
import pulse.hn;

@Mixin({AbstractMinecartRenderer.class})
public class AbstractMinecartRendererMixin {
   @Inject(
      method = {"submitMinecartContents(Lnet/minecraft/client/renderer/entity/state/MinecartRenderState;Lnet/minecraft/client/renderer/block/BlockModelRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"},
      at = {@At("HEAD")}
   )
   private void handanim$offsetTnt(MinecartRenderState var1, BlockModelRenderState var2, PoseStack var3, SubmitNodeCollector var4, int var5, CallbackInfo var6) {
      if (hm.c() && hn.a(var2)) {
         float var7 = hm.e();
         if (var7 != 0.0F) {
            var3.pushPose();
            var3.translate(0.0F, var7, 0.0F);
         }
      }
   }

   @Inject(
      method = {"submitMinecartContents(Lnet/minecraft/client/renderer/entity/state/MinecartRenderState;Lnet/minecraft/client/renderer/block/BlockModelRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"},
      at = {@At("RETURN")}
   )
   private void handanim$offsetTntTail(
      MinecartRenderState var1, BlockModelRenderState var2, PoseStack var3, SubmitNodeCollector var4, int var5, CallbackInfo var6
   ) {
      if (hm.c() && hn.a(var2)) {
         float var7 = hm.e();
         if (var7 != 0.0F) {
            var3.popPose();
         }
      }
   }
}
