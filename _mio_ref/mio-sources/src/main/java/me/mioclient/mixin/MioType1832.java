package me.mioclient.mixin;

import me.mioclient.MioType1301;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ConsumableComponent.class)
public class MioType1832 {
   private static int protectionSeed;

   @Inject(method = "spawnParticlesAndPlaySound(Lnet/minecraft/util/math/random/Random;Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;I)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Random var1, LivingEntity var2, ItemStack var3, int var4, CallbackInfo var5
   ) {
      if (MioType1301.m$$Ft1KDJsACHAZG1m8t61mZ8KuTMkp3B4KiUdYYPOcBmbHRrFF3bYtzZ9RpmN7r9bs2flI1Of3TSFbq6VbW6uuLlHBt0VweKm5W(
         (2102099977 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
      )) {
         var5.cancel();
      }
   }

   @Inject(method = "shouldSpawnParticlesAndPlaySounds(I)Z", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(int var1, CallbackInfoReturnable var2) {
      if (MioType1301.m$$Ft1KDJsACHAZG1m8t61mZ8KuTMkp3B4KiUdYYPOcBmbHRrFF3bYtzZ9RpmN7r9bs2flI1Of3TSFbq6VbW6uuLlHBt0VweKm5W(
         ((int)(39392L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - -6582L) & 65535
      )) {
         var2.setReturnValue(false);
      }
   }
}
