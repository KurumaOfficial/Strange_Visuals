package me.mioclient.mixin;

import me.mioclient.XrayModule;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlockState.class)
public class MioType1811 {
   private static int protectionSeed;

   @Inject(method = "getAmbientOcclusionLightLevel(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;)F", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockView var1, BlockPos var2, CallbackInfoReturnable var3
   ) {
      if (XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
               -1720924156 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )
            .isToggled()
         && XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
               ((int)(123890L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                  | (int)(57696L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
            )
            .m$$uv52pEgRliwcoueDKwfVKfv0YXuje4JbBvWGL8utCNotkdtujssh0YUiHSUYAt4IKqfQlvuux7JxaOHfo1nIam4vpz77lnupr(
               -2049784414 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )) {
         var3.cancel();
         var3.setReturnValue(1.0F);
      }
   }
}
