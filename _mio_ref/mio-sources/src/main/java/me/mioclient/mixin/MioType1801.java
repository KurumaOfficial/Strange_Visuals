package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.AntiQuitModule;
import me.mioclient.ArrowsModule;
import me.mioclient.AutoClickerModule;
import me.mioclient.AutoCrystalModule;
import me.mioclient.AutoEatModule;
import me.mioclient.DiscordModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0510;
import me.mioclient.MioType0755;
import me.mioclient.MioType1042;
import me.mioclient.MioType1186;
import me.mioclient.MioType1544;
import me.mioclient.MultiTaskModule;
import me.mioclient.NoHitDelayModule;
import me.mioclient.NoRenderModule;
import me.mioclient.UIModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public class MioType1801 {
   private static UIModule m$$lUfjZEtJlMIwFsIazYizl4lRNNsXmEskwxNsbvWgsTGgVKHAdBIrYKdYwGpGrrIb9v31u60DLn8wr3QJyMaNomTeTWAiucva8;
   private static MultiTaskModule m$$0lDv4dQQTn3rNhkWmMlQFgAKk3sOIKt0a2Xm10noA2Al6b9C0uKKwTSYn7lz7itEsNqqhLtcBbj5NcOIrUizRgMfpAkrQ3fKb;
   private static AutoEatModule m$$j8zbdFU9QxVA2cKJiROjQ6lJBM2UmvGBs1fT6SD0D5sNgCuXx2CRoSuy1Rkoc9z9z6NOfVOjaI2qyWMXHxGY7mdk29rPMBbT9;
   private static AntiQuitModule m$$JGGe29R5uDl14f8mP8xjJiJZbPa30Ob1sjPbPxyU0upJ4dXtwJr36fQ37EIE4offUBuEFYwwWG4EaIQf9ntQ7lAWZ0x3jgXsT;
   private static NoHitDelayModule m$$Iks7TNhqfCZUnHaz9ZLgsi1XlhX79byRAi9NpkdlXSJvUvK6E0X4m0WCtvwT4ODBo3FJ5nsIt9ov7pApxZUoJqPvyhkbQHfix;
   private static AutoClickerModule m$$ef5VZKW63AWsP3UrRqpTXdL4QUgltCplhSbueK5rfksPeR3MLSWFZpUpkMYv7ED02EjgJul06E78PgB7OCKRLAjevU7vYGDVS;
   private static ArrowsModule m$$eoZpKjsg4e3ruPNdj2MDejJouyNzNpfU4tS4lFrKv9mQAUtRBymD3Qui2R6XTaRmalT5KAQJCJsy7uXWfBfuxFp4E4nJNdeyM;
   private static AutoCrystalModule m$$pLsHsi8kIQiLTFuxxNRmeJ76JTbMPMxMKnJc65dWNHAb6UeFxGimorEkwo6BNLn2UekPOMxcfnM2OCuL0gOTReR5Zq7QzKuZH;
   private static NoRenderModule m$$KmLbS9jxmOSfNZ6PpGEN0ZdSaFDsQ84vfqi4ls8kZwfguheTgju5h6qsnyq3piZB0ZisJUWEDo9QATBIMZ9Gmmk1T43pZ7hbw;
   private static DiscordModule m$$u7FeoTyAdQHwNbf1CtOHQ5EGMy99yNbZ2d9sRdWU1ckoqQtqy2viZVoWZYc3lGzpq2QY0TCEpYvJvTfsfXPikdtI4SPbBfbxQ;
   @Unique
   private Screen m$$FJm1rm9KLf795M2y97TuPX1qFDg1JVvrxTKuB7H8X7Dj4AleuUW097RAj4Puq0STwOluMETHdVpTcH3obpspQUnetSS2uTJar;
   @Shadow
   public int attackCooldown;
   @Shadow
   @Final
   public GameOptions options;
   @Shadow
   @Nullable
   public Screen currentScreen;
   @Shadow
   @Final
   private Window window;
   private static boolean m$$LrjIqplHtF9EkJ4ZFVjPdO0K6koSvdoWydoOUya4dbwqgAkoP6vSUsLfGDOCW2yV2CoumudiE1S6KQGsQA6Y3n8gt621lX6g3 = false;
   private static int protectionSeed;

   @Inject(method = "doAttack()Z", at = @At("HEAD"))
   public void m$$DU19ZLS4w2SvTRhu99gKRPXZXfnfOIjrTe101pwCjY3O5QkqWhwmUuk6iXtMAIxUOn8AhQxRBDzEHg0rNWRj0nBbRxmDNl7xS(CallbackInfoReturnable var1) {
      if (((NoHitDelayModule)NativeBridge.module(NoHitDelayModule.class)).isToggled()
         || ((AutoClickerModule)NativeBridge.module(AutoClickerModule.class)).isToggled()) {
         this.attackCooldown = 0;
      }
   }

   @Inject(method = "stop()V", at = @At("HEAD"))
   public void m$$VPMGA0cnS8VSk8kWHvkPqMLUcRQMtoglr5g6cXyocR8B8a5tHCKuajlV0hHKau1Rg6PsWoymJcfsvFBH8uTxYvpARAnGcBi4u(CallbackInfo var1) {
      if (!m$$LrjIqplHtF9EkJ4ZFVjPdO0K6koSvdoWydoOUya4dbwqgAkoP6vSUsLfGDOCW2yV2CoumudiE1S6KQGsQA6Y3n8gt621lX6g3
         && MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt != null) {
         m$$LrjIqplHtF9EkJ4ZFVjPdO0K6koSvdoWydoOUya4dbwqgAkoP6vSUsLfGDOCW2yV2CoumudiE1S6KQGsQA6Y3n8gt621lX6g3 = true;
         ((UIModule)NativeBridge.module(UIModule.class)).disable();
         MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt
            .m$$811cbq2DSULo3HBpVFCpUjhH3GZPt4PpbTgxcq2elQzhLChUFSsSnngf8YvaCS4Df07chMfdcXj6J5ey5BOAFCfZJiZioE0FE(
               (156 ^ protectionSeed & 0xFF) << 24
                  | (13 ^ protectionSeed >>> 8 & 0xFF) << 16
                  | (252 ^ protectionSeed >>> 16 & 0xFF) << 8
                  | 216 ^ protectionSeed >>> 24 & 0xFF
            );
      }
   }

   @Inject(method = "disconnect(Lnet/minecraft/client/gui/screen/Screen;ZZ)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;unloadWorld()V"))
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Screen var1, boolean var2, boolean var3, CallbackInfo var4
   ) {
      MioType1042 var5 = new MioType1042();
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
   }

   @ModifyExpressionValue(
      method = "handleBlockBreaking(Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z")
   )
   public boolean m$$6VfeBbPaLGnbefBt6Vgypq3xtB1fP6HzBmuEYMa8eHAqJj71BLlgB43EMvFqXBua6GlX2TOwuMCBZGvwnaw4QXNynlQ9T8lwv(boolean var1) {
      return !((MultiTaskModule)NativeBridge.module(MultiTaskModule.class)).isToggled() && var1;
   }

   @ModifyExpressionValue(
      method = "doItemUse()V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;isBreakingBlock()Z"),
      require = 0
   )
   public boolean m$$9oBuHERRMLEgT1Qm8BrdcdhDOAir857nrXq0Tw8lZV4QJjrcl3cASCsX3wzhNJ7FBILUlP1VnvKYaOOhE3BXhjE7aZd6Uf3eI(boolean var1) {
      return ((MultiTaskModule)NativeBridge.module(MultiTaskModule.class)).isToggled() ? false : var1;
   }

   @Inject(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Screen var1, CallbackInfo var2) {
      this.m$$FJm1rm9KLf795M2y97TuPX1qFDg1JVvrxTKuB7H8X7Dj4AleuUW097RAj4Puq0STwOluMETHdVpTcH3obpspQUnetSS2uTJar = this.currentScreen;
      MioType1544.MioType1546 var3 = new MioType1544.MioType1546(
         this.m$$FJm1rm9KLf795M2y97TuPX1qFDg1JVvrxTKuB7H8X7Dj4AleuUW097RAj4Puq0STwOluMETHdVpTcH3obpspQUnetSS2uTJar, var1
      );
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
      if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      }
   }

   @Inject(
      method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;init(II)V", shift = Shift.AFTER),
      cancellable = true
   )
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(Screen var1, CallbackInfo var2) {
      MioType1544.MioType1545 var3 = new MioType1544.MioType1545(
         this.m$$FJm1rm9KLf795M2y97TuPX1qFDg1JVvrxTKuB7H8X7Dj4AleuUW097RAj4Puq0STwOluMETHdVpTcH3obpspQUnetSS2uTJar, var1
      );
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
      if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      }
   }

   @Inject(method = "tick()V", at = @At("HEAD"))
   private void m$$SLQLp3tRM4o77zEKErDfuRZc0JPSGMkzuNe9vu3JYTogpgvzHn8d1hvGNrVgKf23vsNqZrRRSeLEpp8kXyXAI5N4vunyjaZiz(CallbackInfo var1) {
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            MioType0755.m$$gJspQF4Er2h8lHAJQXVyqHUe3Ofd0sFoEuA5fgsv0wlEJimzw2ElRGpIiN9StFWvf9wQpzPMHzOI2B3V78W3rBKbNTxjF2PPO
         );
   }

   @ModifyExpressionValue(method = "handleInputEvents()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"))
   private boolean m$$KyzlN4CZOYsM8qnlhDBE89RhcONlil21tRDbLiaeeKvXWpbogVqPRUwgYCK3Ece6JRwcA6blaUZeLMTFkIy0kga1p0J0WmQj6(boolean var1) {
      return ((AutoEatModule)NativeBridge.module(AutoEatModule.class))
               .m$$3skd4VoACGBEGoKtMPl6RUEmyMVNU0H9QCGo5XJqNATADj30zLBL8cYi0eOdcVo41fAUzyXkVUo89LJMDiGT1DEUd56UBRL5I(
                  (-380882994 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
               )
            && ((AutoEatModule)NativeBridge.module(AutoEatModule.class)).isToggled()
         ? false
         : var1;
   }

   @WrapWithCondition(method = "render(Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;scheduleStop()V"))
   private boolean m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(MinecraftClient var1) {
      if (((AntiQuitModule)NativeBridge.module(AntiQuitModule.class)).isToggled()
         && (Boolean)((AntiQuitModule)NativeBridge.module(AntiQuitModule.class))
            .m$$uju4Chd78l4lD2qmc89EKYF98vuXWv14mjwgeJZq7wFPpisnHCo2i3J2VHkGqFZ2WE23Vzc0mvTgh1VGm93C4BbYA5nz9kdpx
            .getValue()) {
         if (!(var1.currentScreen instanceof MioType1186)) {
            var1.setScreen(new MioType1186());
         }

         return false;
      } else {
         return true;
      }
   }

   @Inject(method = "render(Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;runTasks()V", shift = Shift.AFTER))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      boolean var1, CallbackInfo var2, @Local int var3
   ) {
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(new MioType0510(var3 >= 1));
   }

   @ModifyExpressionValue(method = "handleInputEvents()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"))
   private boolean m$$J92UHu15sei0hny7gWXJsH8lCKgAjWW0o74E73LRkAoS5ibvtEBg89RfuaLZ2l0Y4PUrfsxIj9legA8UzKPI0Qjemd92MxqxP(boolean var1) {
      return ((ArrowsModule)NativeBridge.module(ArrowsModule.class))
            .m$$13A14mzZwqioSox3HHy7vAHDZBq5rsfZ2rIofIzy7YgCkmTtvFPmZb6MoNB5OatLTKuK4tS98dFuHlpyrw2mKfMXmMPV4Nynu(
               (47913 ^ protectionSeed >>> 16 & 65535) << 16 | 9344 - (protectionSeed & 65535) & 65535
            )
         ? false
         : var1;
   }

   @Inject(method = "doItemUse()V", at = @At("HEAD"))
   private void m$$5RVpCEcbenKPPLgFpBpiylX159xKGdiq0D2AR2nYRyzRsIdzNQgEvavTvK0CHXfqYddHpQ6ZfJnt10hCFFnIUz49J9NgluVj6(CallbackInfo var1) {
      ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class))
         .m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO(
            ((201101942 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (201101942 ^ protectionSeed ^ protectionSeed << 1) << 29)
               ^ protectionSeed
               ^ protectionSeed >>> 1
         );
   }

   @ModifyExpressionValue(method = "doItemUse()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isRiding()Z"))
   private boolean m$$SLQLp3tRM4o77zEKErDfuRZc0JPSGMkzuNe9vu3JYTogpgvzHn8d1hvGNrVgKf23vsNqZrRRSeLEpp8kXyXAI5N4vunyjaZiz(boolean var1) {
      return ((MultiTaskModule)NativeBridge.module(MultiTaskModule.class)).isToggled() ? false : var1;
   }

   @ModifyExpressionValue(method = "doAttack()Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isRiding()Z"))
   private boolean m$$XYlEuGJwbFA8qMPnqlOrUb9v43LuwBYbwPuM0f0t5XVmvBMxnqzwAYiwCcE3pgVfd2B2GiHt5sUgBhZ9pa3nWx4jJA7W20NUg(boolean var1) {
      return ((MultiTaskModule)NativeBridge.module(MultiTaskModule.class)).isToggled() ? false : var1;
   }

   @Inject(method = "hasOutline(Lnet/minecraft/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Entity var1, CallbackInfoReturnable var2) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$qXLTkI49TSAfNLDwBfthx58BN47jqfNXyuGhpgprhDYGZpvh0prCw60TPdZCK53DKHQWDUGYBK62Y4eJivfcq5UKNzueIACcD
            .getValue()) {
         var2.setReturnValue(false);
      }
   }

   @Inject(method = "close", at = @At("HEAD"))
   public void m$$sCkoMzSdmnaYuznZfGBdwzql3KKwq2C30kxTl38ChzCfUjRWhc1f4Jtblykgcb3jsNBS7tRdZcHvOiEZiO9sN7tQLIg3FDZDD(CallbackInfo var1) {
      ((DiscordModule)NativeBridge.module(DiscordModule.class))
         .m$$VZ56YGhbA52iVfCVMhxho4zjAfvpjtCsIUks7rTRluJSUHjNYmB38gL32JaQqqkd8Rz4kQ5nzc8wONXI0PuTOWKMjxVqejhsS(
            (793167306 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
         );
   }
}
