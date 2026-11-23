package me.mioclient.mixin;

import me.mioclient.BetterChatModule;
import me.mioclient.MioContract1416;
import me.mioclient.MioType1009;
import me.mioclient.MioType1499;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Keyboard.class)
public class MioType1834 {
   @Shadow
   @Final
   private MinecraftClient client;
   private static int protectionSeed;

   @Inject(
      method = "onKey(JILnet/minecraft/client/input/KeyInput;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/option/KeyBinding;setKeyPressed(Lnet/minecraft/client/util/InputUtil$Key;Z)V",
         shift = Shift.BEFORE
      ),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      long var1, int var3, KeyInput var4, CallbackInfo var5
   ) {
      if (var4.key() >= 0 && this.client.currentScreen == null && var3 == 1) {
         MioType1009 var6 = new MioType1009(var4.key(), false);
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var6);
         if (var6.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            var5.cancel();
         }
      }
   }

   @Inject(method = "onChar(JLnet/minecraft/client/input/CharInput;)V", at = @At("HEAD"))
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      long var1, CharInput var3, CallbackInfo var4
   ) {
      if (this.client.currentScreen == null && var1 == this.client.getWindow().getHandle()) {
         MioType1499 var5 = new MioType1499(var3.codepoint());
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
      }
   }

   @Inject(method = "processF3(Lnet/minecraft/client/input/KeyInput;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHud;clear(Z)V", shift = Shift.BEFORE))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(KeyInput var1, CallbackInfoReturnable var2) {
      BetterChatModule.m$$ft12wvXGFKjCFwdDSLbfFpYB5aX5lcrXe5l51ANN6BkAJBPP1DAbMn4PBvJjuwLnxRjz90Wf2ENTS1MEZjepwfwpgbu6KDe1t = true;
   }

   @Inject(method = "processF3(Lnet/minecraft/client/input/KeyInput;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHud;clear(Z)V", shift = Shift.AFTER))
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(KeyInput var1, CallbackInfoReturnable var2) {
      BetterChatModule.m$$ft12wvXGFKjCFwdDSLbfFpYB5aX5lcrXe5l51ANN6BkAJBPP1DAbMn4PBvJjuwLnxRjz90Wf2ENTS1MEZjepwfwpgbu6KDe1t = false;
   }
}
