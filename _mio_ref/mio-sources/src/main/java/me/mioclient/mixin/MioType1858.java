package me.mioclient.mixin;

import me.mioclient.NoSlowModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.SlimeBlock;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlimeBlock.class)
public class MioType1858 {
   private static NoSlowModule noslow;

   @Inject(method = "onSteppedOn", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      World var1, BlockPos var2, BlockState var3, Entity var4, CallbackInfo var5
   ) {
      if (((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled()
         && (Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
            .m$$pYi6xpM4Z5UAEgWbKuOGZqccFhJqZIuZRiH4SqM0QNf8TlBGJYwC4N4NnweLPMgCRB1oOgQXnqX1zMvnNuHoDm3FBDGpXmySO
            .getValue()) {
         var5.cancel();
      }
   }

   @Inject(method = "bounce(Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
   private void m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l(Entity var1, CallbackInfo var2) {
      if (((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled()
         && (Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
            .m$$pYi6xpM4Z5UAEgWbKuOGZqccFhJqZIuZRiH4SqM0QNf8TlBGJYwC4N4NnweLPMgCRB1oOgQXnqX1zMvnNuHoDm3FBDGpXmySO
            .getValue()
         && (Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
            .m$$T2sNwgH9xEnaUSTcEs1Y72uiAw2WG7BxgrjizrMEOx7rqfDCao796X6cglItDzcU07Cphiovu7P1EnCgjGy50mFiXmxM6FSl6
            .getValue()) {
         var2.cancel();
      }
   }
}
