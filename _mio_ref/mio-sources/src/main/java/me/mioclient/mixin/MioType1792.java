package me.mioclient.mixin;

import me.mioclient.MioType0318;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemFeatureRenderer.class)
public class MioType1792 {
   private static int protectionSeed;

   @Inject(method = "renderItem(Lnet/minecraft/client/render/entity/state/ArmedEntityRenderState;Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/Arm;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ArmedEntityRenderState var1,
      ItemRenderState var2,
      ItemStack var3,
      Arm var4,
      MatrixStack var5,
      OrderedRenderCommandQueue var6,
      int var7,
      CallbackInfo var8
   ) {
      if (MioType0318.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g()) {
         var8.cancel();
      }
   }
}
