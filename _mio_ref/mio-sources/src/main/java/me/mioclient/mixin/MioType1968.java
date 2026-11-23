package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.ElytraFlyModule;
import me.mioclient.FireworksModule;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0342;
import me.mioclient.MioType1133;
import me.mioclient.MioType1144;
import me.mioclient.MioType1663;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireworkRocketEntity.class)
public abstract class MioType1968 extends Entity {
   private static FireworksModule m$$QYIK0xH8fPMD1W1wo99tDXsxNIkka5eWakNnq8RTlRn2YNtXxSICJcxkReRVxRtNoutU7tQvtQ7512M4N4lPVKoBQw1LkvjCR;
   private static ElytraFlyModule m$$hKVDrQwzmP9azFxnf3qTKW9RxkJwYXuBKqh5ssVmVMVrYRofvxwuBH0vRkd9fC5DwKiMb52Otod2jHuYLSxUwsJd35tVB1NFJ;
   @Shadow
   @Nullable
   private LivingEntity shooter;
   private static int protectionSeed;

   public MioType1968(EntityType var1, World var2) {
      super(var1, var2);
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void m$$SLQLp3tRM4o77zEKErDfuRZc0JPSGMkzuNe9vu3JYTogpgvzHn8d1hvGNrVgKf23vsNqZrRRSeLEpp8kXyXAI5N4vunyjaZiz(CallbackInfo var1) {
      ElytraFlyModule.hook = true;
   }

   @Inject(method = "tick", at = @At("TAIL"))
   private void m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e(CallbackInfo var1) {
      ElytraFlyModule.hook = false;
   }

   @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isGliding()Z"))
   private boolean m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l(boolean var1) {
      return !((ElytraFlyModule.MioEnum0822)((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
                  .m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd
                  .getValue())
               .m$$xFYXHRdVWPqx9hyab44XaGpzzldNzBVhg9jaCF7vOCCPoPCGFYD3hpppPjEIJZyyjaFwsCAAxA69aBJK4KNT2Tf45x9YOMvQb()
            && MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(this.shooter)
         ? MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(
            -1881102341 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
         )
         : var1;
   }

   @Inject(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;setVelocity(Lnet/minecraft/util/math/Vec3d;)V", shift = Shift.BEFORE),
      cancellable = true
   )
   private void m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso(CallbackInfo var1) {
      if (((FireworksModule)NativeBridge.module(FireworksModule.class)).isToggled()
         && ((FireworksModule)NativeBridge.module(FireworksModule.class))
            .m$$VuhtFcamZydUEvN6emdV2g1vsbIXiuGBpET5oei9VpFY2yQ734vxb4jgIB5lviZOFPw21v8Kvva45MGHj4W12dllORI3CaXoU(
               -1710227484 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )) {
         var1.cancel();
      }
   }

   @Inject(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;setVelocity(Lnet/minecraft/util/math/Vec3d;)V", shift = Shift.AFTER),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      CallbackInfo var1, @Local(ordinal = 0) Vec3d var2
   ) {
      if (((FireworksModule)NativeBridge.module(FireworksModule.class)).m$$SM7hoyzzwW6LoF3QRaikQPr6DQjvmioHFRZuwWpXuZLhChrbu1fLzPWM9emTHiW1hfSGPVEkjsm4gQT0sYdDzDfhVikAsJNOE
         )
       {
         this.age = 1;
         ((FireworksModule)NativeBridge.module(FireworksModule.class)).m$$SM7hoyzzwW6LoF3QRaikQPr6DQjvmioHFRZuwWpXuZLhChrbu1fLzPWM9emTHiW1hfSGPVEkjsm4gQT0sYdDzDfhVikAsJNOE = false;
      }

      if (((FireworksModule)NativeBridge.module(FireworksModule.class)).isToggled()
         && (Boolean)((FireworksModule)NativeBridge.module(FireworksModule.class))
            .m$$wMY5UPT4kh3hV5nI3yqH0aTtxobYGcOHD2cKT6pxxzAlWTqIfpiEF3bKXqp8nfImFXzdkTIHVGD09RGecO7yEeVh2qX5k3lyO
            .getValue()
         && (Boolean)((FireworksModule)NativeBridge.module(FireworksModule.class))
            .m$$hOWBA5uAdwI9dMZxuiGSNzOm1QKo0YaoPIdQA5rKrujfsw9rP0FaDiu47qgjOttD6ICnqoeOQtylrdbIIWldh9mUr82Rxwdlx
            .getValue()) {
         var1.cancel();
      } else {
         float var3 = ((FireworksModule)NativeBridge.module(FireworksModule.class))
            .m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(
               true, 1242300523 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            );
         if (this.shooter == MinecraftClient.getInstance().player) {
            if (var3 != 0.0F) {
               float var4 = MioType1663.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                  this.shooter.getYaw(),
                  (139 ^ protectionSeed & 0xFF) << 24
                     | (48 ^ protectionSeed >>> 8 & 0xFF) << 16
                     | (73 ^ protectionSeed >>> 16 & 0xFF) << 8
                     | 245 ^ protectionSeed >>> 24 & 0xFF
               );
               if (var3 > MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2) {
                  var3 = MathHelper.clamp(0.2F + 0.3F * this.age, 0.0F, var3);
               }

               if (!((FireworksModule)NativeBridge.module(FireworksModule.class))
                     .m$$N0fKeTNwZ42bu0sRjTxpnUhleh28KmXmUmEKxzFq9dr3mdGWLqJotamgF11iQYycuKAI9SZ6HDWgy4bVkbY4HOd9ysEodrv9P(
                        (1920466918 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
                     )
                  && !(Boolean)((FireworksModule)NativeBridge.module(FireworksModule.class))
                     .m$$HeIP1PB8NAOvBb0ZPM0UNeuxVsikHnepKtaIUWuql1YM5btg4scawmp0zXYCj1gGNuPqlhsMXn9Z0C4qFcf1LWZ9mCGnnSWK6
                     .getValue()) {
                  this.shooter.addVelocity(MathHelper.sin(var4) * -var3, 0.0, MathHelper.cos(var4) * var3);
               } else {
                  this.shooter.addVelocity(var2.multiply(var3));
               }
            }
         }
      }
   }

   @ModifyExpressionValue(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;")
   )
   private Vec3d m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(Vec3d var1) {
      MioType1144 var2 = new MioType1144(this.shooter.getYaw(), this.shooter.getPitch());
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var2);
      return var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()
         ? this.shooter
            .getRotationVector(
               var2.m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi(),
               var2.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu()
            )
         : var1;
   }
}
