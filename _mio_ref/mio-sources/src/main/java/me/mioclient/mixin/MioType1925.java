package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import me.mioclient.AmbienceModule;
import me.mioclient.portable.NativeBridge;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net/minecraft/client/option/GameOptions$2")
public class MioType1925 {
   private static AmbienceModule m$$Ckp5bCYUWq6mna11dVqibEAcrjgrXURAIf1FkbPTR8XtiDYmRnklGGhzTSU3St3rCAA2OmYIKwv6aN3qAi20GiwyePPLcMUMl;

   @WrapWithCondition(
      method = "method_42571",
      at = @At(value = "INVOKE", target = "Lorg/slf4j/Logger;error(Ljava/lang/String;[Ljava/lang/Object;)V", remap = false)
   )
   private static boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Logger var0, String var1, Object[] var2
   ) {
      return ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF
            .getValue()
         != AmbienceModule.MioEnum0581.GAMMA;
   }
}
