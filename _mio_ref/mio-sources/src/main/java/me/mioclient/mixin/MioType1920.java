package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import me.mioclient.MioType1312;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "net/caffeinemc/mods/sodium/client/render/chunk/compile/executor/ChunkBuilder")
public class MioType1920 {
   private static int protectionSeed;

   @WrapWithCondition(method = "<init>", at = @At(value = "INVOKE", target = "Lorg/apache/logging/log4j/Logger;info(Ljava/lang/String;Ljava/lang/Object;)V"))
   public boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Logger var1, String var2, Object var3) {
      return !MioType1312.m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx(
         (~(-1514055857 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
      );
   }

   @WrapWithCondition(method = "shutdownThreads", at = @At(value = "INVOKE", target = "Lorg/apache/logging/log4j/Logger;info(Ljava/lang/String;)V"))
   public boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Logger var1, String var2) {
      return !MioType1312.m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx(
         ((934899337 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (934899337 ^ protectionSeed ^ protectionSeed << 1) << 29)
            ^ protectionSeed
            ^ protectionSeed >>> 1
      );
   }
}
