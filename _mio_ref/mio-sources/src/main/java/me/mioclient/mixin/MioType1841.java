package me.mioclient.mixin;

import me.mioclient.ESPModule;
import me.mioclient.XrayModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net/caffeinemc/mods/sodium/client/render/model/AbstractBlockRenderContext", remap = false)
public class MioType1841 {
   private static ESPModule m$$OdCFlA1yEPdHp5QcKqxxURrKTiPuioVhJjYo2hGIC2VIeTZd42vlgIM351kZnWlV1S4C9zyezOjqosnBnSJ6qZgKcLVFX6jvW;
   @Shadow
   protected BlockState state;
   @Shadow
   protected BlockPos pos;
   private static int protectionSeed;

   @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true, remap = false)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Direction var1, CallbackInfoReturnable var2) {
      if (((ESPModule)NativeBridge.module(ESPModule.class))
         .m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(
            this.state.getBlock(), (-899007469 ^ protectionSeed) >>> (protectionSeed & 31) | (-899007469 ^ protectionSeed) << 32 - (protectionSeed & 31)
         )) {
         var2.setReturnValue(true);
      } else {
         if (XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
                  ((int)(24441L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                     | (int)(89819L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
               )
               .isToggled()
            && XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
                  ((int)(24441L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                     | (int)(89819L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
               )
               .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  this.pos,
                  this.state.getBlock(),
                  (~((42723 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (9433 ^ protectionSeed >>> 16 & 65535) & 65535
               )) {
            var2.setReturnValue(true);
         }
      }
   }
}
