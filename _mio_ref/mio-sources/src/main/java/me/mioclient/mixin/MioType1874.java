package me.mioclient.mixin;

import me.mioclient.FreecamModule;
import me.mioclient.XrayModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.chunk.ChunkOcclusionDataBuilder;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkOcclusionDataBuilder.class)
public class MioType1874 {
   private static FreecamModule freecam;
   private static int protectionSeed;

   @Inject(method = "markClosed(Lnet/minecraft/util/math/BlockPos;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(BlockPos var1, CallbackInfo var2) {
      if (XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
               ((2113742933 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (2113742933 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                  ^ protectionSeed >>> 8
            )
            .isToggled()
         || ((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled()) {
         var2.cancel();
      }
   }
}
