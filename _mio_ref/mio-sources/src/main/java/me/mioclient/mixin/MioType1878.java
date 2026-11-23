package me.mioclient.mixin;

import me.mioclient.BlurModule;
import me.mioclient.MioType1681;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class MioType1878 {
   private static NoRenderModule m$$ftHslwV377utocp4sQfQr67FUt1EcG6CrzFCnYsMDET0iotTykTKRkJwDasWooVrEbYfrAluRVY3JOal76hXJjus9zeXASdBP;
   private static BlurModule m$$yKde3af5IfubLGNkpXQ0JcqVx1XvDpw63kNnhgteozzj0lvzt2WfcnNck0hk95b156MsG5IxHrmjcLeqwvLzVmiIvJUjY1tch;
   @Shadow
   @Nullable
   protected MinecraftClient client;
   @Shadow
   public int width;
   @Shadow
   public int height;
   private static int protectionSeed;

   @Shadow
   protected abstract void renderDarkening(DrawContext var1);

   @Inject(method = "handleRunCommand(Lnet/minecraft/client/network/ClientPlayerEntity;Ljava/lang/String;Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), cancellable = true)
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ClientPlayerEntity var0, String var1, Screen var2, CallbackInfo var3
   ) {
      if (var1.startsWith(
         MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(
            (-1547760113 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
         )
      )) {
         var0.networkHandler.sendChatMessage(var1);
         var3.cancel();
      }
   }

   @Inject(method = "renderInGameBackground(Lnet/minecraft/client/gui/DrawContext;)V", at = @At("HEAD"), cancellable = true)
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(DrawContext var1, CallbackInfo var2) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
         .m$$w27LciFddRVkxF02EpMCqzVYkRR2HiVPdk14MiwYISr6T8tzb5xKSXf2eHPxHxDmIVPWvJlOVBYkNBP0GvBc6xJSybhOpBKqq(
            (6704 ^ protectionSeed >>> 16 & 65535) << 16 | 61918 - (protectionSeed & 65535) & 65535
         )) {
         var2.cancel();
      }
   }

   @Inject(
      method = "renderBackground(Lnet/minecraft/client/gui/DrawContext;IIF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;applyBlur(Lnet/minecraft/client/gui/DrawContext;)V", shift = Shift.BEFORE),
      cancellable = true
   )
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(
      DrawContext var1, int var2, int var3, float var4, CallbackInfo var5
   ) {
      if (((BlurModule)NativeBridge.module(BlurModule.class)).isToggled() && this.client.world != null && this.client.player != null) {
         this.renderDarkening(var1);
         var5.cancel();
      }
   }
}
