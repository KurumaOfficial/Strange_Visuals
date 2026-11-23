package me.mioclient.mixin;

import me.mioclient.FastWebModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.CobwebBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CobwebBlock.class)
public class MioType1908 {
   private static FastWebModule m$$FlEeomu4JfhuMGZRotEYM3RVyL6xgXrMIBhSC9BW0WAE828G2fzYw9zweyp0oYUxYw0m4UqCJx1dLLHDMVdsA7vWKaxs4Jzzq;
   private static int protectionSeed;

   @Inject(method = "onEntityCollision", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockState var1, World var2, BlockPos var3, Entity var4, EntityCollisionHandler var5, boolean var6, CallbackInfo var7
   ) {
      if (((FastWebModule)NativeBridge.module(FastWebModule.class))
         .m$$S8enavFDIWJzBTKD5eU9wQjr5COD968C9kq3WTh6wiis4MKjYqHPrmHMjh9ilNgdH6IdYGqT6hDmmucjOzCwVuNs6tiwdMnPk(
            ((int)(33261L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
               | (int)(102954L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
         )) {
         var7.cancel();
      }
   }
}
