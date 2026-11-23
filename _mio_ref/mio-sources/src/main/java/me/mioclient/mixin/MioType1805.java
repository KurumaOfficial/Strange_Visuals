package me.mioclient.mixin;

import net.minecraft.util.crash.CrashReport;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CrashReport.class)
public class MioType1805 {
   private static int protectionSeed;

   @Inject(method = "addDetails(Ljava/lang/StringBuilder;)V", at = @At("TAIL"))
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(StringBuilder var1, CallbackInfo var2) {
      var1.append("\n\n-- www.mioclient.me --\n");
      var1.append("Details:\n");
      var1.append("\tMagic: 08eeBcc3Fff09E4D9F19dE5B\n\n");
   }
}
