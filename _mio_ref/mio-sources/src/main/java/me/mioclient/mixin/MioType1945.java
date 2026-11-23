package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.function.Consumer;
import me.mioclient.AmbienceModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public class MioType1945 {
   private static AmbienceModule ambience;
   private static int protectionSeed;

   @Inject(method = "getRainGradient(F)F", at = @At("HEAD"), cancellable = true)
   private void m$$OVOprl7oGrLhcI1pSL5iK9T09NDl6eLKjwikhWevLuKyuTJhQOlaAa7LQqxdi2RkEQlk3X7ruV9xtPamgaZfJtEYlYt6W85du(CallbackInfoReturnable var1) {
      if ((Boolean)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$Z30nvvqaU7hf2MFVlzAKWAwTuwtFxwzsRuRCD0uHecLdsWhFLXR3BdUsz38bye4CCn9akwiLRkTfZX8tt8ra8hKYbPj2NM1WN
            .getValue()
         && ((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
         && !((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$9AWok1m7FAJ1ySk5xawYcYlw4JeQpeyZRxOX8mfQgJlEHfdi7t8R3VA8AxYNdo3QW5kHYPqoFshNH2jEtGrOi2aQ6kG8owOhk(
               (~(-985118802 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )) {
         var1.setReturnValue(
            ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
                     .m$$OUV3PNXTQcHHPD1Vcq6SrC3V9kgneTi49coaLGOMNuAG8RWPWrPYtiMDnAqYGqtuEuJrCKO3KOHAokmaX7zt6YfdkBr7ciiz5
                     .getValue()
                  == AmbienceModule.MioEnum0583.CLEAR
               ? 0.0F
               : 1.0F
         );
         var1.cancel();
      }
   }

   @WrapOperation(method = "isRaining()Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getRainGradient(F)F"))
   private float m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(World var1, float var2, Operation var3) {
      if ((Boolean)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$Z30nvvqaU7hf2MFVlzAKWAwTuwtFxwzsRuRCD0uHecLdsWhFLXR3BdUsz38bye4CCn9akwiLRkTfZX8tt8ra8hKYbPj2NM1WN
            .getValue()
         && ((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
         && ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$OUV3PNXTQcHHPD1Vcq6SrC3V9kgneTi49coaLGOMNuAG8RWPWrPYtiMDnAqYGqtuEuJrCKO3KOHAokmaX7zt6YfdkBr7ciiz5
               .getValue()
            == AmbienceModule.MioEnum0583.CLEAR) {
         return (Float)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(((java.util.function.Supplier<java.lang.Float>) (() -> {
               Object[] var10001x = new Object[-1866382588 ^ protectionSeed];
               var10001x[0] = var1;
               var10001x[1] = var2;
               return (Float)var3.call(var10001x);
            })));
      }

      Object[] var10001 = new Object[-1866402487 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed];
      var10001[0] = var1;
      var10001[1] = var2;
      return (Float)var3.call(var10001);
   }

   @ModifyExpressionValue(
      method = "<init>",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/random/Random;create()Lnet/minecraft/util/math/random/Random;"),
      require = 0
   )
   private Random m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Random var1) {
      return Random.createThreadSafe();
   }

   @Inject(method = "tickEntity(Ljava/util/function/Consumer;Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Consumer var1, Entity var2, CallbackInfo var3
   ) {
      if (var2 == null) {
         var3.cancel();
      }
   }
}
