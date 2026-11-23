package me.mioclient.mixin;

import me.mioclient.EntityControlModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEntity.class)
public class MioType1819 {
   private static EntityControlModule m$$jBbmDuafYvRjftkE5a92CykdA20XlQ89eYhOKWUy2kQrN30y29Cw2X8I3c9lPKzsP2fkG6Kkc2W3Ao2QFbsT29OqPrqOBKexb;

   @Inject(method = "hasSaddleEquipped()Z", at = @At("HEAD"), cancellable = true)
   private void m$$CjpX3wihHbSw1rzTVnB9eeR3PpSMMbB6pl0fGzXy47Svut4APv2ew2cgC8e6LRxty4or137Z6wuOP3iTvK6pzieKW73WKjOFV(CallbackInfoReturnable var1) {
      if (((EntityControlModule)NativeBridge.module(EntityControlModule.class)).isToggled()) {
         var1.setReturnValue(true);
      }
   }
}
