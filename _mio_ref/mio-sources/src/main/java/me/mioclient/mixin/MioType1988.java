package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.TridentModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.item.TridentItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(TridentItem.class)
public class MioType1988 {
   private static TridentModule m$$3HqnV1egPR292ms38iW1fUimyoKxg0eF5JwI1JOAThvuVH0i66h3B3iYEEWvKKycB3LrRUYDad8I8stsexT4l0BPhDq0NNDpI;
   private static int protectionSeed;

   @ModifyExpressionValue(method = "onStoppedUsing", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;isTouchingWaterOrRain()Z"))
   private boolean m$$xs1j7N9mxKhUXHB6G5Gp9KAYMB73dF6JkG4rwVybDpjJpw2rKJ7qA62AZxVSWIz3LT4GaYKM4hev8eb4S24GKzHT7LpTeL2Vk(boolean var1) {
      return var1
         || ((TridentModule)NativeBridge.module(TridentModule.class))
            .m$$N4Y6l9hz8m7soNb37X0HLT2VL7GqidmF0xXxSNBA8pCXcfW15Bnl4t7AUXf0dkJCmvUO2FdtKmzLnBh3Mk2dNJOGqrZOfIldB(
               (-487308136 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
            );
   }

   @ModifyExpressionValue(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;isTouchingWaterOrRain()Z"))
   private boolean m$$DU19ZLS4w2SvTRhu99gKRPXZXfnfOIjrTe101pwCjY3O5QkqWhwmUuk6iXtMAIxUOn8AhQxRBDzEHg0rNWRj0nBbRxmDNl7xS(boolean var1) {
      return var1
         || ((TridentModule)NativeBridge.module(TridentModule.class))
            .m$$N4Y6l9hz8m7soNb37X0HLT2VL7GqidmF0xXxSNBA8pCXcfW15Bnl4t7AUXf0dkJCmvUO2FdtKmzLnBh3Mk2dNJOGqrZOfIldB(
               ((1677224477 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (1677224477 ^ protectionSeed ^ protectionSeed << 1) << 29)
                  ^ protectionSeed
                  ^ protectionSeed >>> 1
            );
   }

   @ModifyArgs(method = "onStoppedUsing", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;addVelocity(DDD)V"))
   private void m$$XYlEuGJwbFA8qMPnqlOrUb9v43LuwBYbwPuM0f0t5XVmvBMxnqzwAYiwCcE3pgVfd2B2GiHt5sUgBhZ9pa3nWx4jJA7W20NUg(Args var1) {
      var1.set(
         0,
         var1.<Double>get(0)
            * ((TridentModule)NativeBridge.module(TridentModule.class))
               .m$$xPzlFYK82WJYHZYhVRu9qt3J9OkDqjr2QSuIKsy6vwWCueN3hIN7oWIrvHM3usMW6wLFECNgL31iKkRYPhXrx3MlPB5tKciEj(
                  ((int)(54836L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 41319L) & 65535
               )
      );
      var1.set(
         1,
         var1.<Double>get(1)
            * ((TridentModule)NativeBridge.module(TridentModule.class))
               .m$$xPzlFYK82WJYHZYhVRu9qt3J9OkDqjr2QSuIKsy6vwWCueN3hIN7oWIrvHM3usMW6wLFECNgL31iKkRYPhXrx3MlPB5tKciEj(
                  ((-155581768 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-155581768 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                     ^ protectionSeed >>> 16
               )
      );
      var1.set(
         -980218871 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed,
         var1.<Double>get((44376 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535))
            * ((TridentModule)NativeBridge.module(TridentModule.class))
               .m$$xPzlFYK82WJYHZYhVRu9qt3J9OkDqjr2QSuIKsy6vwWCueN3hIN7oWIrvHM3usMW6wLFECNgL31iKkRYPhXrx3MlPB5tKciEj(
                  ((-155581768 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-155581768 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                     ^ protectionSeed >>> 16
               )
      );
   }

   @ModifyExpressionValue(method = "onStoppedUsing", at = @At(value = "CONSTANT", args = "intValue=10"))
   private int m$$9oBuHERRMLEgT1Qm8BrdcdhDOAir857nrXq0Tw8lZV4QJjrcl3cASCsX3wzhNJ7FBILUlP1VnvKYaOOhE3BXhjE7aZd6Uf3eI(int var1) {
      return ((TridentModule)NativeBridge.module(TridentModule.class)).isToggled() ? 0 : var1;
   }
}
