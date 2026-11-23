package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.ChamsModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract1416;
import me.mioclient.MioContract1508;
import me.mioclient.MioType0573;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderManager.class)
public class MioType1796 {
   private static NoRenderModule m$$sJnuQcNw4iPbSqvuzCLSVk42kXBTbPh3Gc1r8Qa5Ma7NjxUqTFM6wDvbJ4LrZ8LU6jPBvPk5VzAId0P7LsdbrSmnDN6vdWwO9;
   private static ChamsModule m$$Q9bH7gTCkalzD8PKZqvmrmOlNa8scjmQQkyi6Qu1jVOZfWjN4GgXSe6eq3aDbFauvSf2dIZzK5vGyvXMmWlAgjHgHBHJVQf3a;
   private static int protectionSeed;

   @ModifyExpressionValue(method = "render(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/client/render/state/CameraRenderState;DDDLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V", at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z"))
   private static boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      boolean var0, @Local(argsOnly = true) EntityRenderState var1
   ) {
      if (((ChamsModule)NativeBridge.module(ChamsModule.class))
         .m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(
            MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1),
            ((int)(93111L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
               | (int)(58731L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
         )) {
         return true;
      } else {
         return !MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ
               && !((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                  .m$$tOnRrvJVdk9sPz9E3IBTFhxF7EiWctLEY8EB0NupUnMnA4BYbgFrkogF4MEsfBfWDeF2PpoQlA6shslbdRkAOY0DfWB1cVZu7(
                     ((int)(32862L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - -30895L) & 65535
                  )
            ? var0
            : true;
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/client/render/state/CameraRenderState;DDDLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V", at = @At("HEAD"), cancellable = true)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      EntityRenderState var1,
      CameraRenderState var2,
      double var3,
      double var5,
      double var7,
      MatrixStack var9,
      OrderedRenderCommandQueue var10,
      CallbackInfo var11
   ) {
      Entity var12 = MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      if (var12 != null) {
         MioType0573.MioType0575 var13 = MioType0573.MioType0575.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var12, var9, var10
         );
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var13);
         if (var13.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            var11.cancel();
         }
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/client/render/state/CameraRenderState;DDDLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V", at = @At("RETURN"))
   public void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      EntityRenderState var1,
      CameraRenderState var2,
      double var3,
      double var5,
      double var7,
      MatrixStack var9,
      OrderedRenderCommandQueue var10,
      CallbackInfo var11
   ) {
      Entity var12 = MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      MioType0573.MioType0574 var13 = MioType0573.MioType0574.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var12, var9, var10
      );
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var13);
   }

   @Inject(method = "render(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/client/render/state/CameraRenderState;DDDLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V", at = @At("HEAD"))
   public void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(
      EntityRenderState var1,
      CameraRenderState var2,
      double var3,
      double var5,
      double var7,
      MatrixStack var9,
      OrderedRenderCommandQueue var10,
      CallbackInfo var11
   ) {
      Entity var12 = MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      if (((ChamsModule)NativeBridge.module(ChamsModule.class))
         .m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(
            var12,
            ((1515878318 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (1515878318 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
               ^ protectionSeed >>> 16
         )) {
         var1.onFire = false;
      }

      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$eAyNFkzmeXQRTCIatANmXRUPoihhnirMCt7SAXqmK4LVKtyFN12a8vK4tE3UXUvy1yT3qNlGKtub1q65RcsVfo6cJQuXBSSNu
            .getValue()
         && (
            (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                  .m$$EGubV86KwPijXq8ZZLvQkEdL0sBMGUxYsjiQcNeV3OvnD1pxxLueCB8rdjpKE54oJ2us2GtnYFjg3C3sw1SoGuN8VuzwXbhL0
                  .getValue()
               || var12 instanceof ClientPlayerEntity
               || var12 instanceof EndCrystalEntity
         )) {
         var1.onFire = false;
      }
   }
}
