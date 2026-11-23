package me.mioclient.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import me.mioclient.ElytraFlyModule;
import me.mioclient.FreeLookModule;
import me.mioclient.FreecamModule;
import me.mioclient.MioContract1183;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0776;
import me.mioclient.MioType0910;
import me.mioclient.NoRenderModule;
import me.mioclient.ViewClipModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributeInterpolator;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class MioType1914 {
   private static ViewClipModule m$$CjpX3wihHbSw1rzTVnB9eeR3PpSMMbB6pl0fGzXy47Svut4APv2ew2cgC8e6LRxty4or137Z6wuOP3iTvK6pzieKW73WKjOFV;
   private static NoRenderModule norender;
   private static ElytraFlyModule elytrafly;
   private static FreecamModule freecam;
   private static FreeLookModule freelook;
   @Final
   @Shadow
   private Vector3f horizontalPlane;
   @Final
   @Shadow
   private Vector3f verticalPlane;
   @Final
   @Shadow
   private Vector3f diagonalPlane;
   @Shadow
   private Vec3d pos;
   @Shadow
   private float cameraY;
   @Shadow
   private float lastCameraY;
   @Shadow
   private Entity focusedEntity;
   @Shadow
   @Final
   private EnvironmentAttributeInterpolator environmentAttributeInterpolator;
   @Shadow
   private World area;
   private static int protectionSeed;

   @Shadow
   protected void setPos(Vec3d var1) {
   }

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Inject(method = "clipToSpace(F)F", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var1, CallbackInfoReturnable var2, @Local(argsOnly = true) LocalFloatRef var3
   ) {
      if (((ViewClipModule)NativeBridge.module(ViewClipModule.class)).isToggled()) {
         float var4 = ((ViewClipModule)NativeBridge.module(ViewClipModule.class))
            .m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ(
               ((443030913 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (443030913 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            );
         if (((FreeLookModule)NativeBridge.module(FreeLookModule.class))
            .m$$NYNXt7iON3LhCL7TEcc6Lm1dJx67ZUBmq5NAszYtkAQJoDmMDKmphz9v1gYEaOiPYfdfdlwfjMAiShChlc3EgMAKJosp1LbD9(
               ((-1097842908 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1097842908 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            )) {
            var4 += ((FreeLookModule)NativeBridge.module(FreeLookModule.class))
               .m$$ApMXE72iPq6CVXnLTeiaZMRkQAgK4L6B5pLlKKjZo6md9n1S2cy6shWN2HTUCxNm7Wh0lF0xud92gswz1MWNzfXv4WJzbZ88F(
                  ((int)(34139L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - -57781L) & 65535
               );
            var4 = MathHelper.clamp(var4, 1.0F, 20.0F);
         }

         var2.setReturnValue(var4);
      } else {
         if (((FreeLookModule)NativeBridge.module(FreeLookModule.class))
            .m$$NYNXt7iON3LhCL7TEcc6Lm1dJx67ZUBmq5NAszYtkAQJoDmMDKmphz9v1gYEaOiPYfdfdlwfjMAiShChlc3EgMAKJosp1LbD9(
               (~((45840 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (6228 ^ protectionSeed >>> 16 & 65535) & 65535
            )) {
            var3.set(
               MathHelper.clamp(
                  var3.get()
                     + ((FreeLookModule)NativeBridge.module(FreeLookModule.class))
                        .m$$ApMXE72iPq6CVXnLTeiaZMRkQAgK4L6B5pLlKKjZo6md9n1S2cy6shWN2HTUCxNm7Wh0lF0xud92gswz1MWNzfXv4WJzbZ88F(
                           (114 ^ protectionSeed & 0xFF) << 24
                              | (107 ^ protectionSeed >>> 8 & 0xFF) << 16
                              | (250 ^ protectionSeed >>> 16 & 0xFF) << 8
                              | 160 ^ protectionSeed >>> 24 & 0xFF
                        ),
                  1.0F,
                  20.0F
               )
            );
         }
      }
   }

   @Inject(method = "updateEyeHeight()V", at = @At("HEAD"), cancellable = true)
   private void m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(CallbackInfo var1) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$ePhGARtNdMnP1QlSqagO05N77EtRB60x9q1n7QDZkYWi8ehiBcqVdWvQDKAw8XWf1on5rNNulkGaazpTWoERYVIfhMlJkglik
            .getValue()
         && this.focusedEntity != null) {
         var1.cancel();
         this.lastCameraY = this.cameraY;
         if (this.focusedEntity instanceof PlayerEntity var2) {
            if (var2.isInPose(EntityPose.CROUCHING)) {
               this.cameraY = 1.54F;
            } else if (this.cameraY < 1.62F && var2.isInPose(EntityPose.STANDING)) {
               float var4 = 1.62F - this.cameraY;
               var4 *= 0.4F;
               this.cameraY = 1.62F - var4;
            } else {
               this.cameraY = this.cameraY + (this.focusedEntity.getStandingEyeHeight() - this.cameraY) * 0.5F;
            }
         }

         this.environmentAttributeInterpolator.update(this.area, this.pos);
      }
   }

   @Inject(method = "moveBy(FFF)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var1, float var2, float var3, CallbackInfo var4
   ) {
      if (((ViewClipModule)NativeBridge.module(ViewClipModule.class)).isToggled()
         && (Boolean)((ViewClipModule)NativeBridge.module(ViewClipModule.class))
            .m$$UuiUvKlJHRHDUTBexEphbX9ZMSHyGQjokvNCzIppb5aSUtEL4pdBFC1yX5fY64tR1Pr3uxqhUktTCzPYw76S5HqTGUHwTOp0R
            .getValue()) {
         double var5 = (double)this.horizontalPlane.x() * var1 + (double)this.verticalPlane.x() * var2 + (double)this.diagonalPlane.x() * var3;
         double var7 = (double)this.horizontalPlane.y() * var1 + (double)this.verticalPlane.y() * var2 + (double)this.diagonalPlane.y() * var3;
         double var9 = (double)this.horizontalPlane.z() * var1 + (double)this.verticalPlane.z() * var2 + (double)this.diagonalPlane.z() * var3;
         float var11 = ((ViewClipModule)NativeBridge.module(ViewClipModule.class))
            .m$$VXBmOsZfnGVE0h6SWdmzwoqR2n7x5Re8IgpIGykjVyqWP7Wd0z6Fh6VYNPCjnW3sq67wXXYazxElbCKm6hb6XvE7m2oe5grVu
            .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
         this.setPos(new Vec3d(this.pos.x + var5 * var11, this.pos.y + var7 * var11, this.pos.z + var9 * var11));
         var4.cancel();
      }
   }

   @ModifyArgs(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setPos(DDD)V"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Args var1, @Local(argsOnly = true) Entity var2, @Local(argsOnly = true) float var3
   ) {
      MioType0776 var4 = new MioType0776(
         var2,
         var3,
         var1.<Double>get(0),
         var1.<Double>get(1),
         var1.<Double>get(
            ((-1725592117 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-1725592117 ^ protectionSeed ^ protectionSeed << 1) << 29)
               ^ protectionSeed
               ^ protectionSeed >>> 1
         )
      );
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4);
      if (var4.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var1.set(0, var4.m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG().x);
         var1.set(1, var4.m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG().y);
         var1.set(
            ((-1725592117 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-1725592117 ^ protectionSeed ^ protectionSeed << 1) << 29)
               ^ protectionSeed
               ^ protectionSeed >>> 1,
            var4.m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG().z
         );
      }
   }

   @ModifyArgs(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Args var1) {
      if (((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).isToggled()
         && ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t
               .getValue()
            == ElytraFlyModule.MioEnum0824.BOUNCE
         && (Boolean)((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
            .m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd
            .getValue()
         && !(Boolean)((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
            .m$$RqxzHUHNi5pgSryhyhQ83Fz9caUfuUbRO2dYaVYivoyILro7RrSJ7WKv9TPfht6qs2odIWpRiNpINek4L7VNcqBWP0ZQCLRDS
            .getValue()) {
         var1.set(
            1,
            (Float)((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$uHky7W44X2pHcZSdBJP8DotZwBDCpTDtHqtmBvhbvSjdRee8oETyZzDlbZX3mh13x3TUdajBOuNjjuAvefpjRvmVEzTnNrZle
               .getValue()
         );
      }

      float var2 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      if (((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled()) {
         var1.set(
            0,
            (float)((FreecamModule)NativeBridge.module(FreecamModule.class))
               .m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(
                  var2,
                  ((2127126796 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (2127126796 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                     ^ protectionSeed >>> 16
               )
         );
         var1.set(
            1,
            (float)((FreecamModule)NativeBridge.module(FreecamModule.class))
               .m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(
                  var2,
                  ((-1358486052 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1358486052 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                     ^ protectionSeed << 8
               )
         );
      }
   }

   @Inject(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V", ordinal = 1, shift = Shift.AFTER))
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      World var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6
   ) {
      if (!((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled()) {
         if (((FreeLookModule)NativeBridge.module(FreeLookModule.class)).isToggled() && var2 instanceof MioContract1183 var7) {
            this.setRotation(var7.getCameraYaw(), var7.getCameraPitch());
         }
      }
   }
}
