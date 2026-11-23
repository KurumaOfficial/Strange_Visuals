package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.NoSlowModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.HoneyBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HoneyBlock.class)
public class MioType1991 {
   private static NoSlowModule m$$fj5p75NDYNpwD0YNDKbp7GC0hry4fJ7mkkrcdRDzKziLHmyLxHpqmKjtUsEXdlEljJhx6txyYf7hscAX25KTJgd3tSSG7h5ay;

   @ModifyExpressionValue(
      method = "onEntityCollision",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/block/HoneyBlock;isSliding(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/Entity;)Z")
   )
   private boolean m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019(boolean var1) {
      return ((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled()
            && ((java.lang.Boolean)(((NoSlowModule)NativeBridge.module(NoSlowModule.class))
               .m$$whDlil0wxSaTpEQEIHm6t93kJTLCa7mvPXjePAxnemarpAljL42ODotvE8i5p6n4WLa1HKfuOQPbG0Y9w99n3zqFlmPuPsrYC
               .getValue()))
         ? false
         : var1;
   }
}
