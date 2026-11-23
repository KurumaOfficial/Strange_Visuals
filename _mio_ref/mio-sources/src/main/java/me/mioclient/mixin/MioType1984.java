package me.mioclient.mixin;

import me.mioclient.FreecamModule;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class MioType1984 {
   private static NoRenderModule m$$6ewwJq4r9DxKgcD7fYa03KsLBWXgNX2EbgmLk4PnHR5cMF12CjvWs6bVb7iYp9HpnGt3z57bErtjWuFplJM08RgOqsOAVdqR9;
   private static FreecamModule m$$yxgWh31a5mE6ktgsrreN5UMoEPKdcZTIT9mRJWCKtC64y7uO9lpKTyIYw969vxdz5aJV39chyaZ8AmcIfwNPyf3uQPtCwYkMg;

   @Inject(method = "renderFireOverlay(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/texture/Sprite;)V", at = @At("HEAD"), cancellable = true)
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MatrixStack var0, VertexConsumerProvider var1, Sprite var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$eAyNFkzmeXQRTCIatANmXRUPoihhnirMCt7SAXqmK4LVKtyFN12a8vK4tE3UXUvy1yT3qNlGKtub1q65RcsVfo6cJQuXBSSNu
            .getValue()) {
         var3.cancel();
      }
   }

   @Inject(method = "renderUnderwaterOverlay(Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V", at = @At("HEAD"), cancellable = true)
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MinecraftClient var0, MatrixStack var1, VertexConsumerProvider var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$tGvVJpGfGVcFx4maAlrHylCgLqslgg7VZYcnGZDWDRr3iM4ykmiaopI99uLO5WykTWxju8Ul86PwKCnostqSDbDFRUBdNYcrc
            .getValue()) {
         var3.cancel();
      }
   }

   @Inject(method = "renderInWallOverlay(Lnet/minecraft/client/texture/Sprite;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V", at = @At("HEAD"), cancellable = true)
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Sprite var0, MatrixStack var1, VertexConsumerProvider var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
            && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$tGvVJpGfGVcFx4maAlrHylCgLqslgg7VZYcnGZDWDRr3iM4ykmiaopI99uLO5WykTWxju8Ul86PwKCnostqSDbDFRUBdNYcrc
               .getValue()
         || ((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled()) {
         var3.cancel();
      }
   }
}
