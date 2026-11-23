package me.mioclient.mixin;

import me.mioclient.MioType0318;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.MooshroomMushroomFeatureRenderer;
import net.minecraft.client.render.entity.state.MooshroomEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MooshroomMushroomFeatureRenderer.class)
public class MioType1883 {
   private static int protectionSeed;

   @Inject(method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/MooshroomEntityRenderState;FF)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MatrixStack var1, OrderedRenderCommandQueue var2, int var3, MooshroomEntityRenderState var4, float var5, float var6, CallbackInfo var7
   ) {
      if (MioType0318.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g()) {
         var7.cancel();
      }
   }
}
