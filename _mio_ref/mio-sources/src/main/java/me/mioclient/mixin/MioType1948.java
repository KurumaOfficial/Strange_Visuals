package me.mioclient.mixin;

import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.IPlayerContext;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Optional;
import me.mioclient.MioType0502;
import me.mioclient.SpeedMineModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "baritone/process/BuilderProcess", remap = false)
public class MioType1948 {
   private static SpeedMineModule m$$jO3ngZiLeblIQv8vRIDNXv81AF6T6e8TqLcf2oyJKENIkVIpoG9D9eCMd0rXzjpcdpBZetrS5IzizYpMJKruihvarGM5cbHcm;
   private static int protectionSeed;

   @ModifyExpressionValue(method = "toBreakNearPlayer", at = @At(value = "INVOKE", target = "Ljava/util/Optional;isPresent()Z"), remap = false, require = 0)
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      boolean var1, @Local(ordinal = 2) BetterBlockPos var2
   ) {
      return m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var2) ? false : var1;
   }

   @WrapOperation(
      method = "onTick",
      at = @At(
         value = "INVOKE",
         target = "Lbaritone/api/utils/RotationUtils;reachable(Lbaritone/api/utils/IPlayerContext;Lnet/minecraft/class_2338;D)Ljava/util/Optional;"
      ),
      remap = false,
      require = 0
   )
   private Optional m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      IPlayerContext var1, BlockPos var2, double var3, Operation var5
   ) {
      Object[] var10001 = new Object[((-530907960 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-530907960 ^ protectionSeed ^ protectionSeed << 1) << 29)
         ^ protectionSeed
         ^ protectionSeed >>> 1];
      var10001[0] = var1;
      var10001[1] = var2;
      var10001[((int)(13741L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
         | (int)(-3889L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535] = var3;
      Optional var6 = (Optional)var5.call(var10001);
      return var6.isPresent() && m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var2)
         ? Optional.empty()
         : var6;
   }

   @Unique
   private static boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(BlockPos var0) {
      if (((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).isToggled()
         && (Boolean)((SpeedMineModule)NativeBridge.module(SpeedMineModule.class))
            .m$$mJw4MMIjo48eRllrUFq4OY1BuZz4acB4W5qCbqzktO8IVmu0pH5C1PnlXRRHVmCvUU0yNo7lb9c4mJIGKCztwu4oqXFyfhDRf
            .getValue()) {
         if (SpeedMineModule.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            (SpeedMineModule)NativeBridge.module(SpeedMineModule.class)
         )) {
            return true;
         }

         MioType0502 var1 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class))
            .m$$q0fWKCj3gzUQosg2XRK0ysoJvxZ4UvAgrPin46NhLly7wWr8PDr5ZeQuY1oq3kLZNecSKsyXzYCC6OvJZpBMDgTEA1EpLdMbm(
               -1246182397 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
            );
         if (var1 != null
            && var1.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(
                  ((-1184973420 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-1184973420 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                     ^ protectionSeed >>> 8
               )
               .equals(BlockPos.ofFloored(var0.getX(), var0.getY(), var0.getZ()))) {
            return true;
         }
      }

      return false;
   }
}
