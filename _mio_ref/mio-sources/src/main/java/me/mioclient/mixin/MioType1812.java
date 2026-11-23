package me.mioclient.mixin;

import me.mioclient.NoSlowModule;
import me.mioclient.XrayModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class MioType1812 {
   private static NoSlowModule noslow;
   private static int protectionSeed;

   @Inject(method = "shouldDrawSide(Lnet/minecraft/block/BlockState;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"), cancellable = true)
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockState var0, BlockState var1, Direction var2, CallbackInfoReturnable var3
   ) {
      if (XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
               ((1550696346 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (1550696346 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                  ^ protectionSeed >>> 16
            )
            .isToggled()
         && XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
               ((int)(150642L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                  | (int)(59050L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
            )
            .m$$uv52pEgRliwcoueDKwfVKfv0YXuje4JbBvWGL8utCNotkdtujssh0YUiHSUYAt4IKqfQlvuux7JxaOHfo1nIam4vpz77lnupr(
               ((int)(97593L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 2427L) & 65535
            )) {
         var3.cancel();
         var3.setReturnValue(
            XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
                  ((-2040008305 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-2040008305 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                     ^ protectionSeed << 8
               )
               .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  BlockPos.ORIGIN,
                  var0.getBlock(),
                  ((896424403 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (896424403 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                     ^ protectionSeed << 8
               )
         );
      }
   }

   @Inject(method = "getSlipperiness()F", at = @At("HEAD"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(CallbackInfoReturnable var1) {
      if (((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled()) {
         Block var2 = (Block)(java.lang.Object)(this);
         if ((Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
               .m$$MgnoXj1Sn29BjTzmVZ3kgCstfMHJGG2cJk7d3hJFkBRDDFOlMwNVgZMFm4Z8TFEiYKum6CFoxlZcBYjqYKHWZCWFuSyO2PqC8
               .getValue()
            && (var2 == Blocks.ICE || var2 == Blocks.PACKED_ICE || var2 == Blocks.BLUE_ICE)) {
            var1.setReturnValue(0.6F);
         }

         if ((Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
               .m$$pYi6xpM4Z5UAEgWbKuOGZqccFhJqZIuZRiH4SqM0QNf8TlBGJYwC4N4NnweLPMgCRB1oOgQXnqX1zMvnNuHoDm3FBDGpXmySO
               .getValue()
            && var2 == Blocks.SLIME_BLOCK) {
            var1.setReturnValue(0.6F);
         }

         if ((Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
               .m$$whDlil0wxSaTpEQEIHm6t93kJTLCa7mvPXjePAxnemarpAljL42ODotvE8i5p6n4WLa1HKfuOQPbG0Y9w99n3zqFlmPuPsrYC
               .getValue()
            && var2 == Blocks.HONEY_BLOCK) {
            var1.setReturnValue(0.6F);
         }
      }
   }
}
