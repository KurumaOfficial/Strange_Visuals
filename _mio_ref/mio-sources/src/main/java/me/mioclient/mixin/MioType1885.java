package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.authlib.GameProfile;
import java.util.List;
import java.util.function.Function;
import me.mioclient.FakeplayerComponent;
import me.mioclient.MioClient;
import me.mioclient.MioContract1002;
import me.mioclient.MioContract1416;
import me.mioclient.MioEnum0880;
import me.mioclient.MioEnum1439;
import me.mioclient.MioType0638;
import me.mioclient.MioType0856;
import me.mioclient.MioType0869;
import me.mioclient.MioType1301;
import me.mioclient.MioType1431;
import me.mioclient.MioType1456;
import me.mioclient.MioType1509;
import me.mioclient.NoSlowModule;
import me.mioclient.ReachModule;
import me.mioclient.ScaffoldModule;
import me.mioclient.SprintModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class MioType1885 extends LivingEntity implements MioContract1002 {
   private static ScaffoldModule m$$5Ld3U1KMjlLPdOL2Q8hxrTDIxU4qqztm25KI6jpFolYyfHRyfLAhWpOdYmBEWDjDNYA5B1YBB6VUOEoQsNWqny8b2nletKYln;
   private static SprintModule m$$wIbyajeYVd9d2JYU4HLB3PL8m68KR547Mr6mqVgIgtHmuOSnhwwJWodFzoDWQQda4oP2tdI18ilxstWIJZwTh2awDKuZ7Y59b;
   private static ReachModule m$$uIhjY0wLLKSHxMlWdmZGrUAgQffkeCJI6KSfwrSphfi25vtsiGW5NklANaG3ATf5FkYVlfQVaxmFm1EyQ0cDg73j4FH6ZYlqL;
   private static NoSlowModule m$$oWBbKXxeCtast39ytTiGctj13JsLCDoB2CRYfBqEtGNAS5VmuJC8fkAiFYIJucfK5LkfMzXmOol74Y4oCTFwfq3Y4tsVb8f3W;
   @Unique
   private long m$$rKzGxgSiQbCPCllwiIopJde48yfpCpWEls7X3bje6CZE5Mc0SnjcZ9Ngy3Z8uzlmlZnT5I1SCkoduHNdQSjgU7sU1A7rGd3Qj;
   @Unique
   private long m$$TNURhqMlqY4zEr9HO9XrnYynlJROOfFHTZbpkSAEVGdPOKpteObzzB0yH7CpzFPsP4vx3MhVU24qvxYgNTFv6YGUiwM2wvdF5;
   @Unique
   private MioEnum1439 m$$lwRjwxROVHR3cR4OvJmMUYHtqIlxD6VA9xRvvlbrTlxPJl0wyMSV9GYGzW8eg1A1NfVlDYnJUzFR0hODS5BeRRijJBGNBK6vr;
   @Unique
   private boolean m$$c0pcLbg3ufH60q4H47MwgbpQNLXJWvGu7zLzHW1s654jBnjLYP8zNwwynr1TaklnMXWTqwBN0AaCftDtZ65JwILTarZ0CyKNu;
   @Unique
   private int m$$LxvDDT62sFf5FD77uoAPArJDrSbtm4nyVN2DO69Hbz1YhziTpy0B9zJz1Aq3pbdBekCUGUmyGa1YJMEyWAVNsGahhW1LkQvb8;
   @Unique
   private MioType1456 m$$UY0DoizRYNFCEqBbMiLTaVgDI1sOpzFng51iggJxKqQymJ6ZLjBai8siCbAc4Lw3uMoxuh0sEB6robph2ouLf9IO1JjQrxEcJ;
   private static int protectionSeed;

   @Shadow
   public abstract PlayerAbilities getAbilities();

   protected MioType1885(EntityType var1, World var2) {
      super(var1, var2);
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      World var1, GameProfile var2, CallbackInfo var3
   ) {
      this.m$$UY0DoizRYNFCEqBbMiLTaVgDI1sOpzFng51iggJxKqQymJ6ZLjBai8siCbAc4Lw3uMoxuh0sEB6robph2ouLf9IO1JjQrxEcJ = new MioType1456();
      this.m$$UY0DoizRYNFCEqBbMiLTaVgDI1sOpzFng51iggJxKqQymJ6ZLjBai8siCbAc4Lw3uMoxuh0sEB6robph2ouLf9IO1JjQrxEcJ
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            MioType0869.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(this),
            ((-513911283 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-513911283 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8
         );

      for (MioType1509 var5 : ((java.util.List<me.mioclient.MioType1509>) (java.util.List) ((List)MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX
         .getRegistry()))) {
         if (var2.name()
            .equalsIgnoreCase(
               var5.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(
                  (-1291437329 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
               )
            )) {
            this.mio$setRole(var5.b());
            break;
         }
      }
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso(CallbackInfo var1) {
      this.m$$UY0DoizRYNFCEqBbMiLTaVgDI1sOpzFng51iggJxKqQymJ6ZLjBai8siCbAc4Lw3uMoxuh0sEB6robph2ouLf9IO1JjQrxEcJ
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            MioType0869.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(this), 100L
         );
      if (this.getBoundingBox().getLengthY() < 1.0) {
         this.m$$rKzGxgSiQbCPCllwiIopJde48yfpCpWEls7X3bje6CZE5Mc0SnjcZ9Ngy3Z8uzlmlZnT5I1SCkoduHNdQSjgU7sU1A7rGd3Qj = System.currentTimeMillis();
      }

      this.m$$c0pcLbg3ufH60q4H47MwgbpQNLXJWvGu7zLzHW1s654jBnjLYP8zNwwynr1TaklnMXWTqwBN0AaCftDtZ65JwILTarZ0CyKNu = !this.getEntityWorld()
         .isSpaceEmpty(this.getBoundingBox().expand(1.0E-4, 0.0, 1.0E-4));
      if (!this.isUsingItem()
         || this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(this.getActiveItem(), this) > 1.0F) {
         this.m$$TNURhqMlqY4zEr9HO9XrnYynlJROOfFHTZbpkSAEVGdPOKpteObzzB0yH7CpzFPsP4vx3MhVU24qvxYgNTFv6YGUiwM2wvdF5 = System.currentTimeMillis();
      }
   }

   @Inject(method = "clipAtLedge()Z", at = @At("HEAD"), cancellable = true)
   private void m$$VPMGA0cnS8VSk8kWHvkPqMLUcRQMtoglr5g6cXyocR8B8a5tHCKuajlV0hHKau1Rg6PsWoymJcfsvFBH8uTxYvpARAnGcBi4u(CallbackInfoReturnable var1) {
      if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null) {
         MioType0856 var2 = new MioType0856();
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var2);
         if (var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            var1.setReturnValue(true);
         }
      }
   }

   @ModifyExpressionValue(
      method = "adjustMovementForSneaking",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getStepHeight()F")
   )
   private float m$$6VfeBbPaLGnbefBt6Vgypq3xtB1fP6HzBmuEYMa8eHAqJj71BLlgB43EMvFqXBua6GlX2TOwuMCBZGvwnaw4QXNynlQ9T8lwv(float var1) {
      if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == null) {
         return var1;
      }

      if (((ScaffoldModule)NativeBridge.module(ScaffoldModule.class)).isToggled()
         && (Boolean)((ScaffoldModule)NativeBridge.module(ScaffoldModule.class))
            .m$$8bivIfkAKFJSStc0jTRZCOnBkQO9ZpdB0FdfQfa6WneMXNQ8gGaPHMW7a4qtWEzZJQmMygxaxwqDRRxo7W82jsveCukN3Cnr3
            .getValue()) {
         Item var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
            .player
            .getStackInHand(Hand.MAIN_HAND)
            .getItem();
         if (!(var2 instanceof BlockItem)) {
            return var1;
         }

         VoxelShape var3 = ((BlockItem)var2)
            .getBlock()
            .getDefaultState()
            .getCollisionShape(
               MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world, BlockPos.ORIGIN
            );
         return var3 != null && !var3.isEmpty() ? (float)var3.getBoundingBox().getLengthY() : var1;
      } else {
         return var1;
      }
   }

   @Inject(method = "attack(Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
   public void m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(Entity var1, CallbackInfo var2) {
      MioType0638 var3 = new MioType0638(MioEnum0880.Pre, var1);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
      if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      }
   }

   @Inject(method = "attack(Lnet/minecraft/entity/Entity;)V", at = @At("TAIL"))
   private void m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(Entity var1, CallbackInfo var2) {
      MioType0638 var3 = new MioType0638(MioEnum0880.Post, var1);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
   }

   @WrapWithCondition(
      method = "knockbackTarget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;setVelocity(Lnet/minecraft/util/math/Vec3d;)V")
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(PlayerEntity var1, Vec3d var2) {
      return !((SprintModule)NativeBridge.module(SprintModule.class)).isToggled()
         || !(Boolean)((SprintModule)NativeBridge.module(SprintModule.class))
            .m$$t7yYdWPUX4eVAEypuudJhPuCRGGE2TO3I3ww5QyMYf2NxXt4qUVeqba1bM9PkhHLZCIJKCXYUlzLTPQmfpYq18ZNEpNZ7vIEQ
            .getValue();
   }

   @WrapWithCondition(method = "knockbackTarget", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;setSprinting(Z)V"))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(PlayerEntity var1, boolean var2) {
      return !((SprintModule)NativeBridge.module(SprintModule.class)).isToggled()
         || !(Boolean)((SprintModule)NativeBridge.module(SprintModule.class))
            .m$$t7yYdWPUX4eVAEypuudJhPuCRGGE2TO3I3ww5QyMYf2NxXt4qUVeqba1bM9PkhHLZCIJKCXYUlzLTPQmfpYq18ZNEpNZ7vIEQ
            .getValue();
   }

   @WrapWithCondition(method = "knockbackTarget", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;takeKnockback(DDD)V"))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      LivingEntity var1, double var2, double var4, double var6
   ) {
      return !(((java.lang.Object) this) instanceof FakeplayerComponent.MioType0483)
         || var1 != MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
   }

   @Inject(method = "getEntityInteractionRange()D", at = @At("HEAD"), cancellable = true)
   private void m$$5RVpCEcbenKPPLgFpBpiylX159xKGdiq0D2AR2nYRyzRsIdzNQgEvavTvK0CHXfqYddHpQ6ZfJnt10hCFFnIUz49J9NgluVj6(CallbackInfoReturnable var1) {
      if (((ReachModule)NativeBridge.module(ReachModule.class)).isToggled()) {
         var1.setReturnValue(
            ((Float)((ReachModule)NativeBridge.module(ReachModule.class))
                  .m$$9NSeTP4bPnYOONoyae8QEYzHgktON58Q0O1GrMEGZEGWluEiVUmNjEDNeGcLLAZfAAq8LFsi3PQuBvEfYs7akJu9qJQMigYpN
                  .getValue())
               .doubleValue()
         );
      }
   }

   @Inject(method = "getBlockInteractionRange()D", at = @At("HEAD"), cancellable = true)
   private void m$$sCkoMzSdmnaYuznZfGBdwzql3KKwq2C30kxTl38ChzCfUjRWhc1f4Jtblykgcb3jsNBS7tRdZcHvOiEZiO9sN7tQLIg3FDZDD(CallbackInfoReturnable var1) {
      if (((ReachModule)NativeBridge.module(ReachModule.class)).isToggled()) {
         var1.setReturnValue(
            ((Float)((ReachModule)NativeBridge.module(ReachModule.class))
                  .m$$9NSeTP4bPnYOONoyae8QEYzHgktON58Q0O1GrMEGZEGWluEiVUmNjEDNeGcLLAZfAAq8LFsi3PQuBvEfYs7akJu9qJQMigYpN
                  .getValue())
               .doubleValue()
         );
      }
   }

   @Inject(method = "shouldCancelInteraction()Z", at = @At("HEAD"), cancellable = true)
   private void m$$oiDSbRCYCaXjmk8Vu7GeTPcUsO1ETPsdj8YHt3i2SbJFKSGHQcPOPL4fYODPqbd52uGtQZvkwI0z4XenoBD9PXH2rjIe1B6y2(CallbackInfoReturnable var1) {
      if (MioType1431.m$$yRUypPeKV00Dnh4Q6gXFGAQr1P2DL190kRwNL2BgmSWk3oCZBZwxDYbomd5ZmFu0l2vYaZ9T4vQg8bXJK63llXggLYTEvFK9z) {
         var1.setReturnValue(true);
      }
   }

   @Inject(method = "resetTicksSinceLastAttack()V", at = @At("HEAD"))
   private void m$$LH34E2sxSh6InavZGkgfnDQ6HbHrwAsARryp8eFVBxgDz1wHx3xigZez52jbgrks91arYP18zGGHfocpFPZTyutlLXVajACKh(CallbackInfo var1) {
      this.mio$resetLastAttackedServer();
   }

   @Inject(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/player/PlayerEntity;ticksSinceLastAttack:I", ordinal = 0, opcode = 180))
   private void m$$2EXjjY3bVr78JFAp5tBAas7BOOHp9DIQGs7WoJlqEGP9S2IrYiib9Dxj9SD5ncd8vSIWpzG5oB0w3sbStKzXXFKTEdrFRbM53(CallbackInfo var1) {
      if (!MioType1301.m$$Ft1KDJsACHAZG1m8t61mZ8KuTMkp3B4KiUdYYPOcBmbHRrFF3bYtzZ9RpmN7r9bs2flI1Of3TSFbq6VbW6uuLlHBt0VweKm5W(
         ((int)(45777L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - -3051L) & 65535
      )) {
         this.m$$LxvDDT62sFf5FD77uoAPArJDrSbtm4nyVN2DO69Hbz1YhziTpy0B9zJz1Aq3pbdBekCUGUmyGa1YJMEyWAVNsGahhW1LkQvb8++;
      }
   }

   @ModifyReturnValue(method = "getMovementSpeed", at = @At("RETURN"))
   private float m$$9oBuHERRMLEgT1Qm8BrdcdhDOAir857nrXq0Tw8lZV4QJjrcl3cASCsX3wzhNJ7FBILUlP1VnvKYaOOhE3BXhjE7aZd6Uf3eI(float var1) {
      if (!this.getEntityWorld().isClient()) {
         return var1;
      }

      if (((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled()
         && (Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
            .m$$hVTFnCMOtD1RA9fBrkcwpHhNvB65OexJ7Saa58Qlpiak8y47sTVlSRWXLcFx6zd134cLqlvijSaWAkFKQuRPo9VH4ZsyI87Wt
            .getValue()) {
         float var2 = this.getAbilities().getWalkSpeed();
         if (var1 >= var2) {
            return var1;
         } else {
            return this.isSprinting() ? var2 * 1.3000001F : var2;
         }
      } else {
         return var1;
      }
   }

   @Override
   public long mio$getLastEatingTime() {
      return this.m$$TNURhqMlqY4zEr9HO9XrnYynlJROOfFHTZbpkSAEVGdPOKpteObzzB0yH7CpzFPsP4vx3MhVU24qvxYgNTFv6YGUiwM2wvdF5;
   }

   @Override
   public MioEnum1439 mio$getRole() {
      return this.m$$lwRjwxROVHR3cR4OvJmMUYHtqIlxD6VA9xRvvlbrTlxPJl0wyMSV9GYGzW8eg1A1NfVlDYnJUzFR0hODS5BeRRijJBGNBK6vr;
   }

   @Override
   public void mio$setRole(MioEnum1439 var1) {
      this.m$$lwRjwxROVHR3cR4OvJmMUYHtqIlxD6VA9xRvvlbrTlxPJl0wyMSV9GYGzW8eg1A1NfVlDYnJUzFR0hODS5BeRRijJBGNBK6vr = var1;
   }

   @Override
   public float mio$getHealthFactor() {
      return this.m$$UY0DoizRYNFCEqBbMiLTaVgDI1sOpzFng51iggJxKqQymJ6ZLjBai8siCbAc4Lw3uMoxuh0sEB6robph2ouLf9IO1JjQrxEcJ
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(
            2144925605 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
         );
   }

   @Override
   public float mio$getHealthFactor(Function var1) {
      return this.m$$UY0DoizRYNFCEqBbMiLTaVgDI1sOpzFng51iggJxKqQymJ6ZLjBai8siCbAc4Lw3uMoxuh0sEB6robph2ouLf9IO1JjQrxEcJ
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   @Override
   public boolean mio$isNextToWall() {
      return this.m$$c0pcLbg3ufH60q4H47MwgbpQNLXJWvGu7zLzHW1s654jBnjLYP8zNwwynr1TaklnMXWTqwBN0AaCftDtZ65JwILTarZ0CyKNu;
   }

   @Override
   public boolean mio$wasCrawling() {
      return System.currentTimeMillis() - this.m$$rKzGxgSiQbCPCllwiIopJde48yfpCpWEls7X3bje6CZE5Mc0SnjcZ9Ngy3Z8uzlmlZnT5I1SCkoduHNdQSjgU7sU1A7rGd3Qj <= 150L;
   }

   @Override
   public int mio$getLastAttackedTicksServer() {
      return this.m$$LxvDDT62sFf5FD77uoAPArJDrSbtm4nyVN2DO69Hbz1YhziTpy0B9zJz1Aq3pbdBekCUGUmyGa1YJMEyWAVNsGahhW1LkQvb8;
   }

   @Override
   public void mio$resetLastAttackedServer() {
      this.m$$LxvDDT62sFf5FD77uoAPArJDrSbtm4nyVN2DO69Hbz1YhziTpy0B9zJz1Aq3pbdBekCUGUmyGa1YJMEyWAVNsGahhW1LkQvb8 = 0;
   }
}
