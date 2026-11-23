package me.mioclient.mixin;

import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.WorldBorderRendering;
import net.minecraft.client.render.state.WorldBorderRenderState;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldBorderRendering.class)
public class MioType1976 {
   private static NoRenderModule m$$K7B41PTwUTzr0ioK6SoGJ1TNDqgljXRadBVLQCijdOn9Y9jdyWI5Gbk22HtSwb9jGTNmwOtrWqTz8xHC50r7VL4I9BntrUehN;

   @Inject(method = "render(Lnet/minecraft/client/render/state/WorldBorderRenderState;Lnet/minecraft/util/math/Vec3d;DD)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      WorldBorderRenderState var1, Vec3d var2, double var3, double var5, CallbackInfo var7
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$OEmEpSD2EPk23usJ6h8lXKG9PvGhFUaekOjDxmv99kxxRcrydVZ10jL11xxjp1eotXaXB3jYSDbwwkfayHysX7pozO8KglBzc
            .getValue()) {
         var7.cancel();
      }
   }
}
