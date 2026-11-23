package me.mioclient.mixin;

import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.world.chunk.light.ChunkSkyLightProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChunkSkyLightProvider.class)
public class MioType1882 {
   private static NoRenderModule norender;
   private static int protectionSeed;

   @Inject(at = @At("HEAD"), method = "getSkyLightOrDefault(III)I", cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      int var1, int var2, int var3, CallbackInfoReturnable var4
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$jxEPs70eSawaG483C4cvEI9SUWRmEoORmLz23iVXoLhXZORPmU9E8uNALng067HnBrJA0YGWnoRUcJkjfCu05e68CeTid8MyY
            .getValue()) {
         var4.setReturnValue(-1804260584 ^ protectionSeed);
         var4.cancel();
      }
   }
}
