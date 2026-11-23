package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.AnimationsModule;
import me.mioclient.ElytraFlyModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract1416;
import me.mioclient.MioContract1508;
import me.mioclient.MioType0368;
import me.mioclient.MioType1173;
import me.mioclient.MioType1177;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(PlayerEntityRenderer.class)
public abstract class MioType1958 extends LivingEntityRenderer {
   private static AnimationsModule m$$b60L3pkwlXCOvl6fw35eMqIs4cBiPdZjhxjnXQklROErudy6taR67Eoyf1hRabj0O1k31gePviFcP9qwGJ7C3rB55rWbeikI4;
   private static NoRenderModule m$$3EfoFdlXzvzeHi6rpMXImD59WDaKrtrNRuCVzTKHefz8TSETp5mKzPkIZOjo8Ac7CcHgL8nRcLymXvMvIvEyqsg1CnsSkMcOz;
   private static ElytraFlyModule m$$QbgNxcMG2DUs931ZMAga0uyng8B2q92JUgR5Jg5FpZPdZQIZbN29HJJg21BJud8LnfVjOKf1vX4IFf1Js6z7mwXm9v67ZyE7c;
   @Unique
   AbstractClientPlayerEntity m$$uJdp2qugwzPJDeBH8tXsMKGs217de56LBZYoCGq0jBxDFVR9bQ3TZH07resRXh3dJ60LNGLmuwEL7h2qjGN3c3tKBrYMuAOVI;
   private static int protectionSeed;

   public MioType1958(Context var1, PlayerEntityModel var2, float var3) {
      super(var1, var2, var3);
   }

   @Inject(method = "getPositionOffset(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)Lnet/minecraft/util/math/Vec3d;", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PlayerEntityRenderState var1, CallbackInfoReturnable var2
   ) {
      if (((AnimationsModule)NativeBridge.module(AnimationsModule.class))
            .m$$vzOx0clR4jObA5xhy0T0k4U5JUq8rtj6QeBLnZMfQkUJwOZOVp5EYH29tvfS3ObEYxS2euWG6uaTbuZ1kuuBryGtL4pynJ4Ib(
               ((-277403650 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-277403650 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            )
         && !MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
            MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
         )) {
         var2.setReturnValue(new Vec3d(0.0, var1.baseScale * -2.0F / 16.0, 0.0));
      }
   }

   @Inject(method = "scale(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PlayerEntityRenderState var1, MatrixStack var2, CallbackInfo var3
   ) {
      if (MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1) instanceof AbstractClientPlayerEntity var5
         )
       {
         this.m$$uJdp2qugwzPJDeBH8tXsMKGs217de56LBZYoCGq0jBxDFVR9bQ3TZH07resRXh3dJ60LNGLmuwEL7h2qjGN3c3tKBrYMuAOVI = var5;
      }
   }

   @ModifyArgs(method = "scale(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;scale(FFF)V"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Args var1, @Local(argsOnly = true) PlayerEntityRenderState var2
   ) {
      if (((AnimationsModule)NativeBridge.module(AnimationsModule.class)).isToggled()
         && ((AnimationsModule)NativeBridge.module(AnimationsModule.class))
            .m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM(
               (~(12527139 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )
         && this.m$$uJdp2qugwzPJDeBH8tXsMKGs217de56LBZYoCGq0jBxDFVR9bQ3TZH07resRXh3dJ60LNGLmuwEL7h2qjGN3c3tKBrYMuAOVI != MinecraftClient.getInstance().player) {
         var1.set(
            0,
            var1.<Float>get(0)
               * (Float)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
                  .m$$H6470SYGl46O0FQVHgZFforYEDMi72Ko9pEAik4EUp9UT2RxVIWrYHmTGfPc1s9F1pSs8WVUr9DOFjzzssz5KGz09E3Ez5CTi
                  .getValue()
         );
         var1.set(
            1,
            var1.<Float>get(1)
               * (Float)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
                  .m$$H6470SYGl46O0FQVHgZFforYEDMi72Ko9pEAik4EUp9UT2RxVIWrYHmTGfPc1s9F1pSs8WVUr9DOFjzzssz5KGz09E3Ez5CTi
                  .getValue()
         );
         var1.set(
            ((int)(64318L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
               | (int)(64320L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535,
            var1.<Float>get(-1594485860 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed)
               * (Float)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
                  .m$$H6470SYGl46O0FQVHgZFforYEDMi72Ko9pEAik4EUp9UT2RxVIWrYHmTGfPc1s9F1pSs8WVUr9DOFjzzssz5KGz09E3Ez5CTi
                  .getValue()
         );
      }

      if (((AnimationsModule)NativeBridge.module(AnimationsModule.class))
            .m$$vzOx0clR4jObA5xhy0T0k4U5JUq8rtj6QeBLnZMfQkUJwOZOVp5EYH29tvfS3ObEYxS2euWG6uaTbuZ1kuuBryGtL4pynJ4Ib(
               -1534783565 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )
         && !MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
            this.m$$uJdp2qugwzPJDeBH8tXsMKGs217de56LBZYoCGq0jBxDFVR9bQ3TZH07resRXh3dJ60LNGLmuwEL7h2qjGN3c3tKBrYMuAOVI
         )) {
         var2.isInSneakingPose = true;
         var2.sneaking = true;
      }
   }

   @ModifyArgs(
      method = "setupTransforms(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;FF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;multiply(Lorg/joml/Quaternionfc;)V")
   )
   private void m$$9oBuHERRMLEgT1Qm8BrdcdhDOAir857nrXq0Tw8lZV4QJjrcl3cASCsX3wzhNJ7FBILUlP1VnvKYaOOhE3BXhjE7aZd6Uf3eI(Args var1) {
      if (((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).isToggled()) {
         if (((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
                  .m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t
                  .getValue()
               == ElytraFlyModule.MioEnum0824.BOUNCE
            && ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$hchrUoASlI6CKPEAdZaH6NywyOSLfcZV77P4SwmNVhlOkIByScdrZAGkvsKo2qQ64qCIEET2eW0Tt9gKBn27rUAszHQIBQOol(
                  (-1444214173 ^ protectionSeed) >>> (protectionSeed & 31) | (-1444214173 ^ protectionSeed) << 32 - (protectionSeed & 31)
               )
            && (Boolean)((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd
               .getValue()
            && (Boolean)((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$RqxzHUHNi5pgSryhyhQ83Fz9caUfuUbRO2dYaVYivoyILro7RrSJ7WKv9TPfht6qs2odIWpRiNpINek4L7VNcqBWP0ZQCLRDS
               .getValue()) {
            var1.set(
               0,
               RotationAxis.POSITIVE_X
                  .rotationDegrees(-MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g)
            );
         }
      }
   }

   @ModifyExpressionValue(
      method = "renderArm(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;Lnet/minecraft/client/model/ModelPart;Z)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/RenderLayers;entityTranslucent(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;"
      )
   )
   private RenderLayer m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      RenderLayer var1, @Local(argsOnly = true) Identifier var2
   ) {
      return ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$jLAbJHbUsJJWUCngEiEn1N1teuhzkall4lnmN8xaylWFQlHSrP4tKQzA58KXzy9vReiaBDeO1elz8DsVafsQhPzrE1aH13RdB(
                  ((-748669190 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-748669190 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                     ^ protectionSeed >>> 16
               )
            != 1.0F
         ? MioType0368.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2)
         : var1;
   }

   @Inject(method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PlayerEntityRenderState var1, MatrixStack var2, OrderedRenderCommandQueue var3, CameraRenderState var4, CallbackInfo var5
   ) {
      if (MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ
         )
       {
         var5.cancel();
      } else {
         Entity var6 = MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
         MioType1177 var7 = new MioType1177(var2, var6);
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var7);
         if (var7.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            var5.cancel();
         }
      }
   }

   // $VF: synthetic method
   protected float getShadowRadius(EntityRenderState var1) {
      return super.getShadowRadius((LivingEntityRenderState)var1);
   }
}
