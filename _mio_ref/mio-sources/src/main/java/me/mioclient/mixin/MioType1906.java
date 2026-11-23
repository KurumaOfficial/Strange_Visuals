package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.awt.Color;
import me.mioclient.MioType0590;
import me.mioclient.MioType0910;
import me.mioclient.MioType1010;
import me.mioclient.NoRenderModule;
import me.mioclient.SkyboxModule;
import me.mioclient.support.SkyboxEnumSwitches;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.SkyRendering;
import net.minecraft.client.render.state.SkyRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.MoonPhase;
import net.minecraft.world.dimension.DimensionType.Skybox;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(SkyRendering.class)
public class MioType1906 {
   private static SkyboxModule m$$Uu8bFXmsopPrkLjyREtFjOAGRt3jBSYZWKH6WL6NqUcz6ud5YWOJzDlXN9VaLyZexOvccRroGg3YUFZ6IAQSsfsf1nKG4gdnC;
   private static NoRenderModule m$$F81P1QdeYn6m0wrpgIFP3TINBPtXGMyBTV9othZ1S9O7MKux7WXuUYyVAFopTjTyuaMZLJPNdPevnNhnGYvg9SbL1XBzysYtf;
   @Unique
   private static boolean hook = false;
   private static int protectionSeed;

   @ModifyExpressionValue(
      method = "updateRenderState(Lnet/minecraft/client/world/ClientWorld;FLnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/state/SkyRenderState;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/dimension/DimensionType;skybox()Lnet/minecraft/world/dimension/DimensionType$Skybox;")
   )
   private Skybox m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Skybox var1) {
      if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
         && ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X(
               (34391 ^ protectionSeed >>> 16 & 65535) << 16 | 11424 - (protectionSeed & 65535) & 65535
            )) {
         return switch (SkyboxEnumSwitches.m$$mxSKzAOUxREPt2AeSxFEiz8ujYKc2TSCGr81Q18AbS3F2RIpWwUmCgXzPKGdddxLG4trDJVUxCPgQLHfkfqUK40tRN4p5dBJV[((SkyboxModule.MioEnum0971)((SkyboxModule)NativeBridge.module(
                  SkyboxModule.class
               ))
               .m$$onrOZpitexFiWDHB4JecRyd4Irdtsn7WZ0C3XjB7tk0A6rIVS3LtTHCdvoMdIKUS3ynddEe5uAzAGf5CRMn1yG6Z0OwdL49Hw
               .getValue())
            .ordinal()]) {
            case 1 -> var1;
            case 2 -> Skybox.OVERWORLD;
            case 3 -> Skybox.NONE;
            case 4 -> Skybox.END;
            default -> throw new MatchException(null, null);
         };
      } else {
         return var1;
      }
   }

   @Inject(method = "updateRenderState(Lnet/minecraft/client/world/ClientWorld;FLnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/state/SkyRenderState;)V", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ClientWorld var1, float var2, Camera var3, SkyRenderState var4, CallbackInfo var5
   ) {
      if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
         && ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X(
               (~(-964251727 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )) {
         var4.skyColor = ((Color)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
               .m$$HXJcLOAKKNj5KuzXT8oY1b5xcEb9kWNx9fjq2V3QjEU0kvLkBLQlMEKzusDomMNcGCFxe457Kn1rUQdhL7g6Ri2aEFIacYZol
               .getValue())
            .hashCode();
         if (((SkyboxModule)NativeBridge.module(SkyboxModule.class))
               .m$$onrOZpitexFiWDHB4JecRyd4Irdtsn7WZ0C3XjB7tk0A6rIVS3LtTHCdvoMdIKUS3ynddEe5uAzAGf5CRMn1yG6Z0OwdL49Hw
               .getValue()
            == SkyboxModule.MioEnum0971.FLAT) {
            var4.shouldRenderSkyDark = false;
         }
      }
   }

   @Inject(method = "renderSun(FLnet/minecraft/client/util/math/MatrixStack;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var1, MatrixStack var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
         .m$$2hItHjOKE5JsS0X0w665UfvIEgcp0Do32CM1AxtVNwnH2hYzeWAGgiJMaFScNfpQXaQlWDRtrYqKhlqUEnwqLx19jSFuAIcWQ(
            -728647984 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
         )) {
         var3.cancel();
      }
   }

   @Inject(method = "renderMoon(Lnet/minecraft/world/MoonPhase;FLnet/minecraft/client/util/math/MatrixStack;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MoonPhase var1, float var2, MatrixStack var3, CallbackInfo var4
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
         .m$$2hItHjOKE5JsS0X0w665UfvIEgcp0Do32CM1AxtVNwnH2hYzeWAGgiJMaFScNfpQXaQlWDRtrYqKhlqUEnwqLx19jSFuAIcWQ(
            ((-521504743 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-521504743 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
               ^ protectionSeed >>> 8
         )) {
         var4.cancel();
      }
   }

   @Inject(method = "renderStars(FLnet/minecraft/client/util/math/MatrixStack;)V", at = @At("HEAD"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      float var1, MatrixStack var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
         .m$$1NrO2qYi6q8DVumaDpa7OPiv85OPRsdKFSyIfckL3E4QxHw20HpcdHq2d0ABQ69weVfaoLqx3P7c9pYeYWsjTcPkUFmow05TG(
            1974379750 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
         )) {
         var3.cancel();
      }
   }

   @Inject(method = "renderStars(FLnet/minecraft/client/util/math/MatrixStack;)V", at = @At("TAIL"))
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(
      float var1, MatrixStack var2, CallbackInfo var3
   ) {
      if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
         && (Boolean)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$RbAUHGSqSZJsoLABVdLXWHwfRoa71C0aacpYxSWxezUmtEqG79HAIowl7CS6YxAfYafK7MrMosDkrrlsnfyCTEChrrmoypXEP
            .getValue()) {
         if (!hook) {
            this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var1, var2);
         }
      }
   }

   @ModifyArgs(
      method = "renderStars(FLnet/minecraft/client/util/math/MatrixStack;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gl/DynamicUniforms;write(Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      )
   )
   public void m$$KyzlN4CZOYsM8qnlhDBE89RhcONlil21tRDbLiaeeKvXWpbogVqPRUwgYCK3Ece6JRwcA6blaUZeLMTFkIy0kga1p0J0WmQj6(Args var1) {
      if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
         && (Boolean)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$RbAUHGSqSZJsoLABVdLXWHwfRoa71C0aacpYxSWxezUmtEqG79HAIowl7CS6YxAfYafK7MrMosDkrrlsnfyCTEChrrmoypXEP
            .getValue()) {
         Color var2 = (Color)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$5n4VdAp6HsUtBKC2T3bDYOCgpWELrxfyue9PguSQmf3YnliLBUbmd1LykfhotK1oxfBweCQx3EBhdPMsCujTrdSvy1rVjM25f
            .getValue();
         float var3 = var1.<Vector4f>get(1).w();
         var1.set(1, new Vector4f(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, var3));
      }
   }

   @Unique
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(float var1, MatrixStack var2) {
      Framebuffer var3 = MinecraftClient.getInstance().getFramebuffer();
      MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r,
         (Color)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$5n4VdAp6HsUtBKC2T3bDYOCgpWELrxfyue9PguSQmf3YnliLBUbmd1LykfhotK1oxfBweCQx3EBhdPMsCujTrdSvy1rVjM25f
            .getValue()
      );
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
      );
      MioType0590.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
         MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
      );
      hook = true;
      this.renderStars(var1, var2);
      hook = false;
      MioType0590.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var3);
      MioType1010.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(4.0F, 1.5F, 1.0F, 2.0F);
      MioType1010.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06("bloom_mask");
   }

   @Shadow
   private void renderStars(float var1, MatrixStack var2) {
   }
}
