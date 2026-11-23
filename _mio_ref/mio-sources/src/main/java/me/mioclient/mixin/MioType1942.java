package me.mioclient.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.MioContract1416;
import me.mioclient.MioType1489;
import me.mioclient.MioType1630;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public abstract class MioType1942 {
   private static NoRenderModule m$$B5WpTRcLlTsx8im4jlOy84d1ZXJhumBfwf3FzNoKfXAApns9k3AltBKME9S0SZ1WjqePj0elGgQVeF6NNkxh35UDEeZyxJRs5;
   private static int protectionSeed;

   @Inject(method = "removeEntity(ILnet/minecraft/entity/Entity$RemovalReason;)V", at = @At(value = "JUMP", shift = Shift.BEFORE, ordinal = 0), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      int var1, RemovalReason var2, CallbackInfo var3, @Local Entity var4
   ) {
      MioType1489 var5 = new MioType1489(var1, var4 != null);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
      if (var5.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var3.cancel();
      }
   }

   @Inject(method = "addEntity(Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Entity var1, CallbackInfo var2) {
      MioType1630 var3 = new MioType1630(var1);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
      if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      }
   }

   @Inject(method = "spawnBlockBreakingParticle(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockPos var1, Direction var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
         .m$$VO5UchKZ8GZyOspMNRZqWkEyZqMy0PDddWWWcJzSfIAhjnylFhmSJ7o9SwOZxxFyTiIo7pE4ZmPL0yMHXNfcATrakcukGQbXB(
            ((int)(129716L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
               | (int)(1286L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
         )) {
         var3.cancel();
      }
   }

   @Inject(method = "addBlockBreakParticles", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockPos var1, BlockState var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
         .m$$VO5UchKZ8GZyOspMNRZqWkEyZqMy0PDddWWWcJzSfIAhjnylFhmSJ7o9SwOZxxFyTiIo7pE4ZmPL0yMHXNfcATrakcukGQbXB(
            ((int)(61602L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
               | (int)(68950L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
         )) {
         var3.cancel();
      }
   }
}
