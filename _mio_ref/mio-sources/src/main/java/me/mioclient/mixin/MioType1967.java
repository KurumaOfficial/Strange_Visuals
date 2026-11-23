package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import me.mioclient.ElytraFlyModule;
import me.mioclient.FastClimbModule;
import me.mioclient.FireworksModule;
import me.mioclient.HighJumpModule;
import me.mioclient.JesusModule;
import me.mioclient.MioContract1416;
import me.mioclient.MioContract1495;
import me.mioclient.MioType0300;
import me.mioclient.MioType0527;
import me.mioclient.MioType1005;
import me.mioclient.MioType1176;
import me.mioclient.MioType1330;
import me.mioclient.MioType1407;
import me.mioclient.NoJumpDelayModule;
import me.mioclient.SpeedModule;
import me.mioclient.SwingModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class MioType1967 extends Entity implements MioContract1495 {
   @Shadow
   private int jumpingCooldown;
   @Unique
   private MioType1330 m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD;
   @Unique
   private MioType1407 m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ;
   @Unique
   private boolean m$$7ywmaSP9P2mWKZ3uR9TGfXEds4DtlzniVDWwq1mMrUEwC31LtZhZDK5kKZTetizPptcuv7HmpxVpD3uRjbFdDRUUBuKsbi44q;
   @Unique
   private float m$$TpFRpsdCFQfcZgGmXJETWoAbBQKzfGLPlpgHWttPUSvr4uoh2wc9BXmgbgZ6gZGPwRdmk7ldUECerSn2rS0U0hqgGgXltAwkM;
   @Unique
   private float m$$7cOLRVC5WS2UpWhuy1l3MH3ABT3m3kVIvq51kfNpsw0ItrM2D5rozvrcm8YI9hnSzk0cEpTHgemLXJG5YVCKxLn7LXCx6V9X6;
   @Unique
   private boolean m$$CUp0iaPU1o860XJc6E0x9tF0ufF9ScIp8tpH2OcgIiaAhaS142sssFygd0pOnUjPZaGZcRQ6p3GW5x0kNGipSeZJOeQl8UvJP;
   private static ElytraFlyModule efly;
   private static NoJumpDelayModule m$$2a6CvvSvFNCmuB1tL67VNyfvs2IfQ2mk86tt2ksxtHJHMUW9ZwpZQGiO25HapKwvcZSKpGR7mM0L3AdeHUcBa1xWlz9fiwLmt;
   private static JesusModule m$$z9yTiRiROtaWGQ4CnXTK3Tab2YaiOkDPBYfc7Ym32XkLSBzq6SYZwcEEjoCcacXcmsfFDKKKe8vAJNk5WJFqtAs8sJTfnxjCz;
   private static SwingModule swing;
   private static SpeedModule m$$BDArVmR7NBK0nxbe3GE37X1ldB3qcAHEvBUydGCxiOpLFh13YLvDXl0CJRhKtNrPsMGQmta8Mq08RKZbIfusbc0moiNNdM3RB;
   private static FireworksModule m$$xGga6OLol3SRDXl6yoNz11q17ah2bW46Gj6VTMDE3liBSwwfh1ASAN7H4XQAoQHtuLGuIexhqJa1JHQhZcdRB5ZdUHSXRiQlb;
   private static FastClimbModule m$$8UiZCPj1a0cwSlAaicYeuzsPNHDBl1Vqu8JAt8RUXPX1RdnTd1FOpbsTispwzWnyX6BQNNeqquYgPDMPyXOPUd6zkxWkyEs4o;
   private static HighJumpModule m$$KUX677c8Q5eekbJfAEOFnEwg34pnA6wR7OfxG5NYYT1i3qx7ejB5PNvFChgmv5GU53caeCIefNoICluWoepkXvj2oPcZZGp3j;
   private static int protectionSeed;

   public MioType1967(EntityType var1, World var2) {
      super(var1, var2);
   }

   @Shadow
   public abstract float getYaw(float var1);

   @Shadow
   public abstract void setBodyYaw(float var1);

   @Inject(method = "getHandSwingDuration()I", at = @At("HEAD"), cancellable = true)
   private void m$$SLQLp3tRM4o77zEKErDfuRZc0JPSGMkzuNe9vu3JYTogpgvzHn8d1hvGNrVgKf23vsNqZrRRSeLEpp8kXyXAI5N4vunyjaZiz(CallbackInfoReturnable var1) {
      if (((SwingModule)NativeBridge.module(SwingModule.class)).isToggled()) {
         LivingEntity var2 = (LivingEntity)(java.lang.Object)(this);
         var1.cancel();
         boolean var3 = ((SwingModule)NativeBridge.module(SwingModule.class))
               .m$$BLIVPwNqHUUXCmIayByRNRQY0sWGrYM8uapKnP8d05DHfC9WrXYixM7bu7BjJcaIstTDVj34Nh4t2pJHyrMfuqDuk5vgczWY1
               .getValue()
            == SwingModule.MioEnum1790.ONE_EIGHT;
         int var4 = (int)(
            (
                  var3
                     ? (
                           (-1073109987 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11
                              | (-1073109987 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
                        )
                        ^ protectionSeed >>> 16
                     : 2139641265 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
               )
               / (Double)((SwingModule)NativeBridge.module(SwingModule.class))
                  .m$$COp8cBBnR2VMzn9beCPNIDHCIEXIaeqoT7iJQv8NvCzmbnj93O6ajAGrN8CHSnTvGZJN2ABjo4EKb3y1pmCdtp5pd9YVWADzW
                  .getValue()
         );
         if (StatusEffectUtil.hasHaste(var2)) {
            var1.setReturnValue(var4 - (1 + StatusEffectUtil.getHasteAmplifier(var2)));
         } else {
            var1.setReturnValue(
               var2.hasStatusEffect(StatusEffects.MINING_FATIGUE)
                  ? var4
                     + (1 + var2.getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier())
                        * (
                           ((int)(92708L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                              | (int)(-27412L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
                        )
                  : var4
            );
         }
      }
   }

   @Inject(method = "isGliding()Z", at = @At("HEAD"), cancellable = true)
   private void m$$XYlEuGJwbFA8qMPnqlOrUb9v43LuwBYbwPuM0f0t5XVmvBMxnqzwAYiwCcE3pgVfd2B2GiHt5sUgBhZ9pa3nWx4jJA7W20NUg(CallbackInfoReturnable var1) {
      if (MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(this)) {
         if (((FireworksModule)NativeBridge.module(FireworksModule.class)).isToggled()
            && (Boolean)((FireworksModule)NativeBridge.module(FireworksModule.class))
               .m$$K0YrLfrG7Hhwvzkt2XbJQzLeVkSMbTE94d92RCEp3B11YjNJkPenFT2KygWdoINHuIQnJAMKYASn0YZYOnp86IpXT5AzVt1iH
               .getValue()
            && ((FireworksModule)NativeBridge.module(FireworksModule.class))
               .m$$fctOVL2zl115LaNw14ICmh9t9knFlpNsCEVmVusBm1xpOeazQxZAZpqr1Z06nKi5y2hzoG1xNbZn5DvkwS6ZVImB3AeEXxMzo(
                  1079689351 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
               )) {
            var1.cancel();
            var1.setReturnValue(true);
         }

         if (((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$2zYqD5diUjm9JRIYuegOE70FE6j3zhZv2LlWzrtQhPC92SMVUS38VnLktWHfisdyk2pij0RaJqmF1HIu0sVtSBqP3t1yGBzMq(-2090461694 ^ protectionSeed)
            || ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(1843344837 ^ protectionSeed)) {
            var1.setReturnValue(false);
            var1.cancel();
         }
      }
   }

   @Inject(method = "canWalkOnFluid(Lnet/minecraft/fluid/FluidState;)Z", at = @At("HEAD"), cancellable = true)
   private void m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e(CallbackInfoReturnable var1) {
      if (((java.lang.Object) this) == MinecraftClient.getInstance().player
         && ((JesusModule)NativeBridge.module(JesusModule.class)).isToggled()
         && ((JesusModule)NativeBridge.module(JesusModule.class))
            .m$$ggOdSOrqHAiQaUlpii1dEJb1T8l8te3qQzMhLtlkbChsDChtTWdavAvxqusFonUmjqNCzbGKg45bjzfwRJr8QPaGUnmM4XYZ1(
               (~(-750952263 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )
         && !MinecraftClient.getInstance().player.isTouchingWater()) {
         var1.setReturnValue(true);
      }
   }

   @Inject(method = "tickMovement()V", at = @At(value = "CONSTANT", args = "stringValue=jump"))
   private void m$$DU19ZLS4w2SvTRhu99gKRPXZXfnfOIjrTe101pwCjY3O5QkqWhwmUuk6iXtMAIxUOn8AhQxRBDzEHg0rNWRj0nBbRxmDNl7xS(CallbackInfo var1) {
      if (MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(this)) {
         MioType1407.MioType1408 var2 = new MioType1407.MioType1408(this.getYaw(1.0F), this.getPitch());
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var2);
      }
   }

   @Inject(method = "travel(Lnet/minecraft/util/math/Vec3d;)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Vec3d var1, CallbackInfo var2) {
      if (((java.lang.Object) this) == MinecraftClient.getInstance().player) {
         ElytraFlyModule.hook = true;
         this.m$$TpFRpsdCFQfcZgGmXJETWoAbBQKzfGLPlpgHWttPUSvr4uoh2wc9BXmgbgZ6gZGPwRdmk7ldUECerSn2rS0U0hqgGgXltAwkM = this.getYaw(1.0F);
         this.m$$7cOLRVC5WS2UpWhuy1l3MH3ABT3m3kVIvq51kfNpsw0ItrM2D5rozvrcm8YI9hnSzk0cEpTHgemLXJG5YVCKxLn7LXCx6V9X6 = this.getPitch();
         this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ = new MioType1407(
            this.m$$TpFRpsdCFQfcZgGmXJETWoAbBQKzfGLPlpgHWttPUSvr4uoh2wc9BXmgbgZ6gZGPwRdmk7ldUECerSn2rS0U0hqgGgXltAwkM,
            this.m$$7cOLRVC5WS2UpWhuy1l3MH3ABT3m3kVIvq51kfNpsw0ItrM2D5rozvrcm8YI9hnSzk0cEpTHgemLXJG5YVCKxLn7LXCx6V9X6,
            false
         );
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
               this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ
            );
         if (this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ
            .m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            this.setYaw(
               this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ
                  .m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu()
            );
            this.setPitch(
               this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ
                  .m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi()
            );
         }
      }
   }

   @Inject(method = "travel(Lnet/minecraft/util/math/Vec3d;)V", at = @At("TAIL"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(Vec3d var1, CallbackInfo var2) {
      if (((java.lang.Object) this) == MinecraftClient.getInstance().player) {
         ElytraFlyModule.hook = false;
         if (this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ
            .m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            this.setYaw(this.m$$TpFRpsdCFQfcZgGmXJETWoAbBQKzfGLPlpgHWttPUSvr4uoh2wc9BXmgbgZ6gZGPwRdmk7ldUECerSn2rS0U0hqgGgXltAwkM);
            this.setPitch(this.m$$7cOLRVC5WS2UpWhuy1l3MH3ABT3m3kVIvq51kfNpsw0ItrM2D5rozvrcm8YI9hnSzk0cEpTHgemLXJG5YVCKxLn7LXCx6V9X6);
         }
      }
   }

   @ModifyExpressionValue(method = "jump()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getYaw()F"))
   private float m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019(float var1) {
      this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ = new MioType1407(
         this.getYaw(), this.getPitch(), true
      );
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ
         );
      return this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ
            .m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()
         ? this.m$$ll9Y7LGamRSSgaeBJzEtES0f5nyDrrM8fZbquJ1yUkGbtHhxZDErsRMRN17ICbpHGrvdmZid6GwfCRWnLjvbuvNd94DATqFLQ
            .m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu()
         : var1;
   }

   @Override
   public void setServerSideDead(boolean var1) {
      this.m$$7ywmaSP9P2mWKZ3uR9TGfXEds4DtlzniVDWwq1mMrUEwC31LtZhZDK5kKZTetizPptcuv7HmpxVpD3uRjbFdDRUUBuKsbi44q = var1;
   }

   @Override
   public boolean isServerSideDead() {
      return this.m$$7ywmaSP9P2mWKZ3uR9TGfXEds4DtlzniVDWwq1mMrUEwC31LtZhZDK5kKZTetizPptcuv7HmpxVpD3uRjbFdDRUUBuKsbi44q;
   }

   @Override
   public void mio$setForcedLayers(boolean var1) {
      this.m$$CUp0iaPU1o860XJc6E0x9tF0ufF9ScIp8tpH2OcgIiaAhaS142sssFygd0pOnUjPZaGZcRQ6p3GW5x0kNGipSeZJOeQl8UvJP = var1;
   }

   @Override
   public boolean mio$areLayersForced() {
      return this.m$$CUp0iaPU1o860XJc6E0x9tF0ufF9ScIp8tpH2OcgIiaAhaS142sssFygd0pOnUjPZaGZcRQ6p3GW5x0kNGipSeZJOeQl8UvJP;
   }

   @Inject(method = "tickMovement()V", at = @At("HEAD"))
   public void m$$CjpX3wihHbSw1rzTVnB9eeR3PpSMMbB6pl0fGzXy47Svut4APv2ew2cgC8e6LRxty4or137Z6wuOP3iTvK6pzieKW73WKjOFV(CallbackInfo var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).isToggled()
         && ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t
               .getValue()
            == ElytraFlyModule.MioEnum0824.BOUNCE
         && this.equals(var2.player)
         && this.jumpingCooldown
            > (
               ((-2102869715 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-2102869715 ^ protectionSeed ^ protectionSeed << 1) << 29)
                  ^ protectionSeed
                  ^ protectionSeed >>> 1
            )) {
         this.jumpingCooldown = (1065872029 ^ protectionSeed) >>> (protectionSeed & 31) | (1065872029 ^ protectionSeed) << 32 - (protectionSeed & 31);
      } else if (((NoJumpDelayModule)NativeBridge.module(NoJumpDelayModule.class)).isToggled() && this.equals(var2.player) && !var2.player.isGliding()) {
         this.jumpingCooldown = 0;
      }
   }

   @Inject(method = "isGliding()Z", at = @At("TAIL"), cancellable = true)
   public void m$$XPRivK6H7VQNMxhounV0mwfi2YrdAODJPvpMYryphBGqQlcSVL5cwpjdpBrk7uB8flB1ao4RcNeTdn6frXdKXLUDqTks3ms0s(CallbackInfoReturnable var1) {
      if (MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(this)) {
         if (((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
            .m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(
               ((-827611716 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-827611716 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            )) {
            var1.setReturnValue(false);
         }
      }
   }

   @Inject(method = "hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      RegistryEntry var1, CallbackInfoReturnable var2
   ) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (this.equals(var3.player)) {
         MioType1176 var4 = new MioType1176(var1);
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4);
         if (var4.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            var2.cancel();
            var2.setReturnValue(false);
         }
      }
   }

   @Inject(method = "getStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Lnet/minecraft/entity/effect/StatusEffectInstance;", at = @At("HEAD"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      RegistryEntry var1, CallbackInfoReturnable var2
   ) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (this.equals(var3.player)) {
         MioType1176 var4 = new MioType1176(var1);
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4);
         if (var4.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            var2.cancel();
            var2.setReturnValue(null);
         }
      }
   }

   @Inject(method = "addStatusEffect(Lnet/minecraft/entity/effect/StatusEffectInstance;Lnet/minecraft/entity/Entity;)Z", at = @At(value = "INVOKE", target = "Ljava/util/Map;get(Ljava/lang/Object;)Ljava/lang/Object;", shift = Shift.AFTER))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      StatusEffectInstance var1, Entity var2, CallbackInfoReturnable var3
   ) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(this)
         || var4.isInSingleplayer() && ((java.lang.Object) this) instanceof ServerPlayerEntity) {
         MioType0300 var5 = new MioType0300(var1);
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
      }
   }

   @Inject(
      method = "jump()V",
      at = @At(value = "INVOKE_ASSIGN", target = "Lnet/minecraft/entity/LivingEntity;getJumpVelocity()F", shift = Shift.AFTER),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      CallbackInfo var1, @Local LocalFloatRef var2
   ) {
      if (MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(this)) {
         MioType1005 var3 = new MioType1005(var2.get());
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
         if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            var1.cancel();
         }

         var2.set(var3.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK());
      }
   }

   @ModifyExpressionValue(method = "jump()V", at = @At(value = "CONSTANT", args = "floatValue=1.0E-5"))
   private float m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1(float var1) {
      return ((HighJumpModule)NativeBridge.module(HighJumpModule.class)).isToggled() ? -1.0F : var1;
   }

   @ModifyExpressionValue(method = "applyMovementInput(Lnet/minecraft/util/math/Vec3d;F)Lnet/minecraft/util/math/Vec3d;", at = @At(value = "CONSTANT", args = "doubleValue=0.2"))
   private double m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      double var1, @Local(ordinal = 1) Vec3d var3
   ) {
      if (((FastClimbModule)NativeBridge.module(FastClimbModule.class))
         .m$$0QhKZRWGjxfvQm1rZHsu5I4z3O5V1IvAYsa3FSRGDqom86lFjdHp00snSQqGjiyNRGAbqBMl2I0PV6CpbDQIfV13ok8Zsihbw(
            (~((53427 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (38429 ^ protectionSeed >>> 16 & 65535) & 65535
         )) {
         int var10001 = ((int)(128398L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16;
         int var10002 = (int)(30535L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535));
         return ((FastClimbModule)NativeBridge.module(FastClimbModule.class))
               .m$$1z5m38uhaJMPPUQGiIoH3Wldgli0559pLzei0Cu9FisbrYrQPV5pUb9XpzYRvUKikj2dz5CbC9Szh8uryTX8iX4HGfvLh71qQ
               .m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var10001 | var10002 & 65535)
            ? var3.y
            : ((Float)((FastClimbModule)NativeBridge.module(FastClimbModule.class))
                  .m$$1z5m38uhaJMPPUQGiIoH3Wldgli0559pLzei0Cu9FisbrYrQPV5pUb9XpzYRvUKikj2dz5CbC9Szh8uryTX8iX4HGfvLh71qQ
                  .getValue())
               .floatValue();
      } else {
         return var1;
      }
   }

   @Inject(method = "applyClimbingSpeed(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Vec3d var1, CallbackInfoReturnable var2) {
      if (((FastClimbModule)NativeBridge.module(FastClimbModule.class))
         .m$$0QhKZRWGjxfvQm1rZHsu5I4z3O5V1IvAYsa3FSRGDqom86lFjdHp00snSQqGjiyNRGAbqBMl2I0PV6CpbDQIfV13ok8Zsihbw(
            (~(975989169 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
         )) {
         int var10001 = (1351126807 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13;
         if (((FastClimbModule)NativeBridge.module(FastClimbModule.class))
            .m$$1z5m38uhaJMPPUQGiIoH3Wldgli0559pLzei0Cu9FisbrYrQPV5pUb9XpzYRvUKikj2dz5CbC9Szh8uryTX8iX4HGfvLh71qQ
            .m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(
               (var10001 | (1351126807 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19) ^ protectionSeed >>> 8
            )) {
            var2.setReturnValue(var1);
         }
      }
   }

   @ModifyExpressionValue(method = "writeCustomData", at = @At(value = "INVOKE", target = "Ljava/util/Map;isEmpty()Z"))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      boolean var1, @Local(argsOnly = true) WriteView var2
   ) {
      return var2 instanceof NbtWriteView var3 && var3.getNbt().contains("mio_side_player") ? true : var1;
   }

   @ModifyExpressionValue(method = "writeCustomData", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/EntityEquipment;isEmpty()Z"))
   private boolean m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      boolean var1, @Local(argsOnly = true) WriteView var2
   ) {
      return var2 instanceof NbtWriteView var3 && var3.getNbt().contains("mio_side_player") ? true : var1;
   }

   @Inject(
      method = "applyMovementInput(Lnet/minecraft/util/math/Vec3d;F)Lnet/minecraft/util/math/Vec3d;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/LivingEntity;move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V",
         shift = Shift.BEFORE
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Vec3d var1, float var2, CallbackInfoReturnable var3
   ) {
      if (MioType1330.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(this)) {
         this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD = new MioType1330(this.getVelocity());
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
               this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD
            );
         MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.getVelocity(),
            this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD
               .m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms(),
            this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD
               .m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb(),
            this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD
               .m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj()
         );
      }
   }

   @Inject(
      method = {"travelInWater(Lnet/minecraft/util/math/Vec3d;DZD)V", "travelInLava(Lnet/minecraft/util/math/Vec3d;DZD)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/LivingEntity;move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V",
         shift = Shift.BEFORE
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Vec3d var1, double var2, boolean var4, double var5, CallbackInfo var7
   ) {
      if (MioType1330.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(this)) {
         this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD = new MioType1330(this.getVelocity());
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
               this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD
            );
         MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.getVelocity(),
            this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD
               .m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms(),
            this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD
               .m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb(),
            this.m$$1brNCjlm7glmKu3ojW6njtrpCPiuh3hjSfVTqH8GPyvdT4DgI0QemHtDtl13S3Isci2oMs43TL3L8A59BPxn4NKaWHSTsG6YD
               .m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj()
         );
      }
   }
}
