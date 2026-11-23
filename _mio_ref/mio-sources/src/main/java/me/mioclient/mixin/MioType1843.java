package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Collections;
import java.util.List;
import me.mioclient.AnimationsModule;
import me.mioclient.ChamsModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract1416;
import me.mioclient.MioContract1508;
import me.mioclient.MioType0068;
import me.mioclient.MioType0626;
import me.mioclient.MioType1030;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.WardenEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LivingEntityRenderer.class, priority = 9999)
public abstract class MioType1843 implements MioContract1416 {
   @Shadow
   protected EntityModel model;
   private static AnimationsModule m$$hNwxUb0yiLq27nMyvAtv3EZkqPRFa1Xjl8zTDeP6e7GGjp4NVhe9okwSZFKTjfeKjNZf18LGmnlC7pYpfdgeiTtfKD1MIldIb;
   private static NoRenderModule m$$u4vfOY49DCbRPdXd8b2uBJLE2c9ktM4YY6j3nKHogQjXhBql4HtsgR101tBY8p07KnqI3UPNxFUb8CgBk2m54zJrciWPNHx23;
   private static int protectionSeed;

   @WrapWithCondition(
      method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V"
      ),
      require = 0
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      OrderedRenderCommandQueue var1,
      Model var2,
      Object var3,
      MatrixStack var4,
      RenderLayer var5,
      int var6,
      int var7,
      int var8,
      Sprite var9,
      int var10,
      CrumblingOverlayCommand var11,
      @Local(argsOnly = true) LivingEntityRenderState var12
   ) {
      if (!MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ
         && MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12) != null) {
         float var13 = ColorHelper.getRed(var8) / 255.0F;
         float var14 = ColorHelper.getGreen(var8) / 255.0F;
         float var15 = ColorHelper.getBlue(var8) / 255.0F;
         float var16 = ColorHelper.getAlpha(var8) / 255.0F;
         MioType0068 var17 = MioType0068.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12),
            var6,
            var13,
            var14,
            var15,
            var16
         );
         m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            var17
         );
         var8 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var17.m$$UjPIESc9nNmsb7Zyguy1GCRAxmeyXjR8wZly48OKicX24f7nRhnfwTYcJsHO0VjCSxZ4YpSg8b64sRBVWLXchdLl6D8C6n3iR(),
            var17.m$$UeUeDfxpvt3DEKuvoVN6lQBc7Q88aQxAIYuXP6cQohsnO8OeeFXOshIaoCVVnh51yfZcKy7mOIuH3jZRFyWzjbOLqa5GZjv01(),
            var17.m$$ZeuORDzxL4yWVJe6QecGwVyVEVi876l8MoKq6lGhyCERytkIzhLMhKBErBj5MilTXpcRZ8ZdyB2y7o4nEYvGcHlSJs38MNhVj(),
            var17.m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco()
         );
         if (!var17.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            var1.submitModel(
               var2,
               var12,
               var4,
               var5,
               var17.m$$xtjUWvFc8SN9HTLVubBYR1OQDTdBVrpzvD8EBQvdQgsD47PCa6TaL3xJG1S2o6w7LwfzfNtMfkKh1pL15BJ33Rp4KaWlsLu3a(),
               var7,
               var8,
               (Sprite)null,
               var12.outlineColor,
               (CrumblingOverlayCommand)null
            );
         }

         return false;
      } else {
         return true;
      }
   }

   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/entity/LivingEntityRenderer;features:Ljava/util/List;")
   )
   private List m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(List var1) {
      return ChamsModule.m$$Abu9IVPX9Wa9aObA9GGVRSwqQnoyPzeUKbCBj1dhgos5Tr6WUIhwU1SQWbsieCz9DmJNXGdYNnEk70AZs2CM2J2rxBJJSl0P7 ? Collections.emptyList() : var1;
   }

   @ModifyExpressionValue(method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;hasVehicle()Z"))
   public boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      boolean var1, @Local(argsOnly = true) LivingEntity var2
   ) {
      return ((AnimationsModule)NativeBridge.module(AnimationsModule.class))
               .m$$WGi0ld58JUZ1Ytl9dOasz3fSYZzRzWiXskP2rb6yzrEs6U3xnMlcrhwkENrH7hQU1QXDdjc2gmLTN9dVlweAIpraTJ7ePomre(
                  ((-815415317 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-815415317 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                     ^ protectionSeed << 8
               )
            && var2 instanceof PlayerEntity
         ? true
         : var2.hasVehicle();
   }

   @Inject(method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V", at = @At("RETURN"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      LivingEntity var1, LivingEntityRenderState var2, float var3, CallbackInfo var4
   ) {
      if (MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var1)
         && !MioType0626.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh) {
         MioType0626 var5 = this.m$$6Q5pXj0sesMuEiMFCZb7gH7mY0BfIhoLKPXhQ2sOYjhGeVzl7wV6FDOHKCwgxBC5CxJXmJdsemcZyfRw01sqb1c2G5Dd5mTDr();
         float var6 = MathHelper.lerpAngleDegrees(
            var3,
            var5.m$$6nIFUOMNvTv2KspA8zph81NFg7GAxWnVMxk1K45rsgaIr4FWc0JkHol8zS5qrJl5Jgv5s9BGZb7RNnFZkW09OyVOOv6bDklJj(
               ((int)(39622L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                  | (int)(120486L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
            ),
            var5.m$$SsqYeEIjomK0ZTSMl8155M2t9Zcx4yQSrGc2f0dEWGSZcqaJriOmy6LsZ3FJmrpeZ48vld1xYw9X8v5EOeW64E7TVyM0I05HX(
               ((-673585531 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-673585531 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            )
         );
         var2.pitch = MathHelper.lerp(
            var3,
            var5.m$$7724qVy7Qyq9DtIhQPlqOUBzzzB6gFqBlVg78R4Ch2WL3p6GLC7Xb5BhAHFfS403cwSYzB1XuVwO5XJUQ72lIqVo3V80ALqGa(
               ((int)(121701L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                  | (int)(73053L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
            ),
            var5.m$$GrhmN6dA0bkEAzAGwAczhsy4429bx53bOYoehCTtX67ZgaR9MhdidcYslwCYj2tyUdin44tLNpzK7DMzHVEcm1FdImbF1Am9E(
               (34186 ^ protectionSeed >>> 16 & 65535) << 16 | 35143 - (protectionSeed & 65535) & 65535
            )
         );
         var2.bodyYaw = MathHelper.lerpAngleDegrees(
            var3,
            var5.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe(
               ((int)(71664L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 43484L) & 65535
            ),
            var5.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP(
               ((-586164478 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-586164478 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                  ^ protectionSeed >>> 8
            )
         );
         var2.relativeHeadYaw = MathHelper.wrapDegrees(var6 - var2.bodyYaw);
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      LivingEntityRenderState var1, MatrixStack var2, OrderedRenderCommandQueue var3, CameraRenderState var4, CallbackInfo var5
   ) {
      int var6 = (Integer)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
         .m$$O4kPfsTD3wmDb3HKpu2SPL5HwIS0gruYN5URRRMsLRt1l0DnU32An3Se9iQvPCoHaziuDIa65tYiSyGricxlYeCRQCaadpzNW
         .getValue();
      MinecraftClient var7 = MinecraftClient.getInstance();
      if (var1 instanceof WardenEntityRenderState
         && ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$z9V5IuU2fBye1tPC1ztB99bgmKPC8JJb52HiT8J3N5e3ctx8yiQwnDBuBu3KjpcoTGkHHnNMu4ihHKHy7sdSAM6FSut5YRbiu
            .getValue()
         && new Vec3d(var1.x, var1.y, var1.z).squaredDistanceTo(var7.gameRenderer.getCamera().getCameraPos()) > var6 * var6) {
         var5.cancel();
      }
   }

   @ModifyExpressionValue(method = "getOverlay(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)I", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/OverlayTexture;getV(Z)I"))
   private static int m$$6Q5pXj0sesMuEiMFCZb7gH7mY0BfIhoLKPXhQ2sOYjhGeVzl7wV6FDOHKCwgxBC5CxJXmJdsemcZyfRw01sqb1c2G5Dd5mTDr(int var0) {
      return ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
            && ((java.lang.Boolean)(((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$EN7RqhHXdgBzvB6He3RqzUliH1zNjST250EtYZd8L00hf6KqX44mlfgwJXqWwO1TI6HGGdvcYQ1ysxrsSjlBejegDjNbkAD9q
               .getValue()))
         ? ((int)(32643L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 60345L) & 65535
         : var0;
   }

   private MioType0626 m$$6Q5pXj0sesMuEiMFCZb7gH7mY0BfIhoLKPXhQ2sOYjhGeVzl7wV6FDOHKCwgxBC5CxJXmJdsemcZyfRw01sqb1c2G5Dd5mTDr() {
      return MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
   }
}
