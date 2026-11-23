package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import me.mioclient.NoSlowModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SweetBerryBushBlock.class)
public class MioType1954 {
   private static NoSlowModule m$$qnoQR0PEAgyxICbnhs5bWTyJmq9roffggkaKB7WPHx6rjlIGAgWwomMoe6KMH6LMsq8D20vNYhFfYcUXZE5E9FOldR1eiuN7y;

   @WrapWithCondition(
      method = "onEntityCollision",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;slowMovement(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/Vec3d;)V")
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Entity var1, BlockState var2, Vec3d var3
   ) {
      return !((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled()
         || !(Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
            .m$$K52OUOmtuDk7HPhk0OwwM1PRXLpBHSDPjPobtYLZVOPMKtUpe7w2t6dam7i2V31NDPVlbFvNuFHc9TQRh0Cb86hDsVR79QTHB
            .getValue();
   }
}
