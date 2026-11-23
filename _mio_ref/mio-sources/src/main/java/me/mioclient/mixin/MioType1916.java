package me.mioclient.mixin;

import me.mioclient.CustomDeathTextModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DeathScreen.class)
public class MioType1916 {
   private static CustomDeathTextModule m$$ASOCRQGP1pqUdZogTgNiCMgQv5gvGXL8z09b8NSbIfmI80Xl59mahpWLUuxDZ5MbqGNhb7uUUQxPAry1OvWaauuGWqZQYeT3M;
   @Mutable
   @Shadow
   @Final
   private Text message;
   private static int protectionSeed;

   @Inject(method = "<init>", at = @At("RETURN"))
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Text var1, boolean var2, ClientPlayerEntity var3, CallbackInfo var4
   ) {
      if ((CustomDeathTextModule)NativeBridge.module(CustomDeathTextModule.class) != null
         && ((CustomDeathTextModule)NativeBridge.module(CustomDeathTextModule.class)).isToggled()) {
         this.message = ((CustomDeathTextModule)NativeBridge.module(CustomDeathTextModule.class))
            .m$$Fq7Opqy6dqvJ0m2grTzUerYYpfojhnSRBlsNzka7eWWJaAutSNTDAUD2OrcKMTHbE3kL5Ayghs55GkY1HwbfcD3q3zIx3qeKN(
               (~((25669 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (38081 ^ protectionSeed >>> 16 & 65535) & 65535
            );
      }
   }
}
