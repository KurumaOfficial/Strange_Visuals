package me.mioclient.mixin;

import net.minecraft.client.network.Address;
import net.minecraft.client.network.BlockListChecker;
import net.minecraft.client.network.ServerAddress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockListChecker.class)
public interface MioContract1824 {
   @Inject(method = "create()Lnet/minecraft/client/network/BlockListChecker;", at = @At("HEAD"), cancellable = true)
   private static void m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(CallbackInfoReturnable var0) {
      var0.setReturnValue(new BlockListChecker() {
         private static int protectionSeed;

         public boolean isAllowed(Address var1) {
            return true;
         }

         public boolean isAllowed(ServerAddress var1) {
            return true;
         }
      });
   }
}
