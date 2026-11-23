package me.mioclient.mixin;

import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.MapRenderState;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MapRenderer.class)
public class MioType1886 {
   private static NoRenderModule m$$Va2DlPo4mNW2VDk3gLBy5Dnmkw7OOgUMD5hHQrMyUQq2IfJZUVFwgkZGPPknBCIkbCJXCfTJCfhYL2eFF2q6WNHWzBp91kSbB;
   private static int protectionSeed;

   @Inject(method = "draw(Lnet/minecraft/client/render/MapRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ZI)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MapRenderState var1, MatrixStack var2, OrderedRenderCommandQueue var3, boolean var4, int var5, CallbackInfo var6
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
         .m$$8Tl5XSDSmmHFcYeDdIWIOZ1BvgqY6GWI0cTR6x4IeXI4kXXfm85M8KVKqWwkdESRuV4I62Fdy4Z0mhLNkye11Zx0AFT5xACqh(
            (-1409735520 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
         )) {
         var6.cancel();
      }
   }
}
