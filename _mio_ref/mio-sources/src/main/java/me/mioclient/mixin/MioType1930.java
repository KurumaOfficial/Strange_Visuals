package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.authlib.GameProfile;
import me.mioclient.ElytraFlyModule;
import me.mioclient.EntityControlModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract1155;
import me.mioclient.MioContract1416;
import me.mioclient.MioEnum0880;
import me.mioclient.MioType0320;
import me.mioclient.MioType0454;
import me.mioclient.MioType0515;
import me.mioclient.MioType0684;
import me.mioclient.MioType0855;
import me.mioclient.MioType1000;
import me.mioclient.MioType1257;
import me.mioclient.MioType1360;
import me.mioclient.MioType1362;
import me.mioclient.MioType1421;
import me.mioclient.NoSlowModule;
import me.mioclient.ReachModule;
import me.mioclient.SprintModule;
import me.mioclient.SwingModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(ClientPlayerEntity.class)
public abstract class MioType1930 extends AbstractClientPlayerEntity implements MioContract1155, MioContract1416 {
   private static ElytraFlyModule m$$4DVD6pigktpGB6q0OeFQr7RqVqLlkiv4Ey6gcf9Q4jLZ1WITCDdlzT5U36Gz2QKnKRiXQSw7EZXe0tbWyaUVjlRgMggG8WaMj;
   private static SwingModule m$$wGJk6HHqFtkdLrSqfdIjG6JMlWub6gIefZWZsz2WnkNi5yE0d8XvpW1zSIBAQVertjffhYW4TnaAEHSspyZ2jw199NNePlBy0;
   private static NoSlowModule m$$TWe7hQucBFAOPCueUQt0OYdTUyBIVfdRxr5pmOuexHUTj85hVgLytHUUlhUclgRmQ0So0zN4V9fiH6MGFLqz10QEPvtYT80eB;
   private static EntityControlModule m$$SJLlt1ljXbJc0sKm3VbpJmRTLx9pWpeYs5QO53muxmBAEPcyad13gqzjkRB5B6diQ3df2jflUmrOke6XMvmKnyIqsUmLdwtpY;
   private static SprintModule m$$Z9vdlUMa4VuSjTkhnzhaH0g7fUan2kvbsaLHX5esdYTeLkUFFgltbJFOy9oxNftpH2AgCg6mwdPvNfvkG4gVqgb6qWsLas7YA;
   private static ReachModule m$$1Lx8pGmCXqcjh8fcCU5HivI2oCKyiYqgiOEC8RLoEeBC96vWMjW0dRvKB6wwWoKYcx16TA9CwSHAFVinE3wq6GtLMHM72WqRI;
   @Unique
   private MioType0515 m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF = new MioType0515();
   @Shadow
   public Input input;
   @Shadow
   private float lastYawClient;
   @Shadow
   private float lastPitchClient;
   private static int protectionSeed;

   public MioType1930(ClientWorld var1, GameProfile var2) {
      super(var1, var2);
   }

   @Shadow
   protected abstract void autoJump(float var1, float var2);

   @Shadow
   public abstract float getPitch(float var1);

   @Shadow
   public abstract float getYaw(float var1);

   @Shadow
   public abstract void init();

   @Shadow
   public abstract boolean isUsingItem();

   @Shadow
   private void sendMovementPackets() {
   }

   @Inject(method = "swingHand", at = @At("HEAD"), cancellable = true)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Hand var1, CallbackInfo var2) {
      if (((SwingModule)NativeBridge.module(SwingModule.class)).isToggled()
         && ((SwingModule)NativeBridge.module(SwingModule.class))
               .m$$AzULV9isOtuVJyZvJWI6a7WY4Ij3GYKjVO5jYH7yp9hmbLD5ibqlXqNq2TtW2kRWbWEe2qdoFz9QaneyKM74GDRVIeDPRJFhY
               .getValue()
            != SwingModule.MioEnum1789.VANILLA) {
         if (((SwingModule)NativeBridge.module(SwingModule.class))
               .m$$AzULV9isOtuVJyZvJWI6a7WY4Ij3GYKjVO5jYH7yp9hmbLD5ibqlXqNq2TtW2kRWbWEe2qdoFz9QaneyKM74GDRVIeDPRJFhY
               .getValue()
            != SwingModule.MioEnum1789.PACKET) {
            super.swingHand(
               ((SwingModule.MioEnum1789)((SwingModule)NativeBridge.module(SwingModule.class))
                     .m$$AzULV9isOtuVJyZvJWI6a7WY4Ij3GYKjVO5jYH7yp9hmbLD5ibqlXqNq2TtW2kRWbWEe2qdoFz9QaneyKM74GDRVIeDPRJFhY
                     .getValue())
                  .m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k()
            );
         }

         MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(new HandSwingC2SPacket(var1));
         var2.cancel();
      }
   }

   @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;tick()V", shift = Shift.BEFORE))
   public void m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l(CallbackInfo var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            new MioType1257()
         );
      }
   }

   @Inject(method = "tick", at = @At("RETURN"))
   public void m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso(CallbackInfo var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            new MioType0320()
         );
      }
   }

   @Inject(method = "move", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MovementType var1, Vec3d var2, CallbackInfo var3
   ) {
      Vec3d var4 = new Vec3d(var2.x, var2.y, var2.z);
      MioType1362 var5 = new MioType1362(var2, var1);
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var5
      );
      if (!var5.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         if (var4.equals(var5.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4())) {
            return;
         }

         var3.cancel();
         double var6 = this.getX();
         double var8 = this.getZ();
         super.move(
            var5.m$$UHKZaPDY9CQfEX6F7061E0FFUaaQNRasb2UUPLoqe2IKrL8YpFjXHTSQOqZqX8QBndSiXQ8mw9idtodYluaglGP99mgIVyp8D(),
            var5.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4()
         );
         float var10 = (float)(this.getX() - var6);
         float var11 = (float)(this.getZ() - var8);
         super.addDistanceMoved(MathHelper.hypot(var10, var11) * 0.6F);
         this.autoJump(var10, var11);
      } else {
         var3.cancel();
      }
   }

   @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;hasVehicle()Z", shift = Shift.BEFORE))
   private void m$$6Q5pXj0sesMuEiMFCZb7gH7mY0BfIhoLKPXhQ2sOYjhGeVzl7wV6FDOHKCwgxBC5CxJXmJdsemcZyfRw01sqb1c2G5Dd5mTDr(CallbackInfo var1) {
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         new MioType1421.MioType1422()
      );
   }

   @Inject(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;tick()V", shift = Shift.AFTER),
      cancellable = true
   )
   private void m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019(CallbackInfo var1) {
      this.resetEvent();
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
      );
      this.setPosition(
         this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
            .m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms(),
         this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
            .m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb(),
         this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
            .m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj()
      );
      this.setYaw(
         this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
            .m$$J9XfLtbwmQa9JFhc86g9IdIIq0KEtmTVFe1T5454vC1VZr1fv1ZkfmuruZFZWuANQ6vZAqs9BDJd87hb5bpxCzApZm2MSdf6M()
      );
      this.setPitch(
         this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
            .m$$jgx8fxyVHU9HqCkOS64fIbf0oZ0HnGsLLzyWH2t0WJsxhdoxo2gLanxObsksCB7vhDcH2dL2RcUovYys2YXw5lvaXYOqc4FST()
      );
      this.setOnGround(
         this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
            .m$$xLGpGBZHwZEo8jRqVEOfOAfezKXdcDNnijLDZkmeygc3w9SPQIUdOGrH2W0vLmaHBYxEAdRkImn2R3kqYnElU91B4pmEPrJnf()
      );
      if (this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
         .m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var1.cancel();
      }

      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         new MioType1421.MioType1423()
      );
   }

   @Inject(method = "tick", at = @At(value = "INVOKE", target = "Ljava/util/List;iterator()Ljava/util/Iterator;", shift = Shift.BEFORE), cancellable = true)
   private void m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1(CallbackInfo var1) {
      if (this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms()
            != this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$OJzprHxbcAzFpQeeN4gKWo7WczGJ6HuPaWH6r2oCcVeOgHuxJYYe2gouqHMo3vjJ4FrccfiwMh8NHrRviIPnJ1xNq2LKDHRwK()
         || this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb()
            != this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$T8tGQOln1I2cZrWAwfzgrk8iOK6W9tHTYqIuSOwGNSZRkA9JXlGzLTSb9wo2dyxRcy3vSAhsE8nfxFEqbkVbl0SL3fPnQqkYT()
         || this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj()
            != this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$1liTGXQwxqaYso4rKXlkO0CgE5rOGbuYF90kn0Er9qVQFS9rkfypkwCKaY0tBot78VBne9S9JyQSRsqsoHRZKwUVBlbcln2TH()) {
         this.setPosition(
            new Vec3d(
               this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
                  .m$$OJzprHxbcAzFpQeeN4gKWo7WczGJ6HuPaWH6r2oCcVeOgHuxJYYe2gouqHMo3vjJ4FrccfiwMh8NHrRviIPnJ1xNq2LKDHRwK(),
               this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
                  .m$$T8tGQOln1I2cZrWAwfzgrk8iOK6W9tHTYqIuSOwGNSZRkA9JXlGzLTSb9wo2dyxRcy3vSAhsE8nfxFEqbkVbl0SL3fPnQqkYT(),
               this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
                  .m$$1liTGXQwxqaYso4rKXlkO0CgE5rOGbuYF90kn0Er9qVQFS9rkfypkwCKaY0tBot78VBne9S9JyQSRsqsoHRZKwUVBlbcln2TH()
            )
         );
      }

      this.resetRotations();
      if (this.isOnGround()
         == this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
            .m$$xLGpGBZHwZEo8jRqVEOfOAfezKXdcDNnijLDZkmeygc3w9SPQIUdOGrH2W0vLmaHBYxEAdRkImn2R3kqYnElU91B4pmEPrJnf()) {
         this.setOnGround(
            this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$WFVRvyVsNLoQHE836GHYcsPEaahsBgKlKcrNdQ9DtYrmgIeIJwFDCIze8M7HHhOYLm2MiEiZdIQip6cSbg9mjd9y6Jv5P1Xyk()
         );
      }
   }

   @Inject(method = "sendMovementPackets()V", at = @At("RETURN"))
   private void m$$6VfeBbPaLGnbefBt6Vgypq3xtB1fP6HzBmuEYMa8eHAqJj71BLlgB43EMvFqXBua6GlX2TOwuMCBZGvwnaw4QXNynlQ9T8lwv(CallbackInfo var1) {
      MioType0515 var2 = new MioType0515(
         MioEnum0880.Post, this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
      );
      if (this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
         .m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }

      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var2
      );
   }

   @ModifyExpressionValue(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/PlayerInput;sprint()Z"))
   private boolean m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(boolean var1) {
      return ((SprintModule)NativeBridge.module(SprintModule.class)).isToggled()
            && ((SprintModule)NativeBridge.module(SprintModule.class))
               .m$$r8g8Mxvk5lQzsT9rM6zql8kk5gyDbeENxLVHik6SVz6dymSDOxOIdLCNUebYLqJdnG1P1eXZ90oOHn6qyXtwZ3ct2trnGrGkP(
                  ((1380564695 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (1380564695 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                     ^ protectionSeed << 8
               )
         ? true
         : var1;
   }

   @ModifyArgs(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;setSprinting(Z)V"), require = 0)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(Args var1) {
      if (((SprintModule)NativeBridge.module(SprintModule.class)).isToggled()
         && ((SprintModule)NativeBridge.module(SprintModule.class))
            .m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(
               ((-793860987 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-793860987 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                  ^ protectionSeed >>> 8
            )) {
         var1.set(0, true);
      }
   }

   @Inject(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;canStartSprinting()Z"))
   private void m$$9oBuHERRMLEgT1Qm8BrdcdhDOAir857nrXq0Tw8lZV4QJjrcl3cASCsX3wzhNJ7FBILUlP1VnvKYaOOhE3BXhjE7aZd6Uf3eI(CallbackInfo var1) {
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         new MioType0855()
      );
   }

   @ModifyExpressionValue(
      method = "applyMovementSpeedFactors(Lnet/minecraft/util/math/Vec2f;)Lnet/minecraft/util/math/Vec2f;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z")
   )
   private boolean m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(boolean var1) {
      if (MioType0684.m$$ZnTxgT3x2u3ZKnZFztYUzSSKykLWIIPF99xQEq9MdDgUo4UYH47QtQk1v2T3uiEaGhd1C1ZTmMZ6rNvMTQ6Lqq0fCtT4nSdnd(
         (103 ^ protectionSeed & 0xFF) << 24
            | (229 ^ protectionSeed >>> 8 & 0xFF) << 16
            | (241 ^ protectionSeed >>> 16 & 0xFF) << 8
            | 110 ^ protectionSeed >>> 24 & 0xFF
      )) {
         return var1;
      }

      MioType0454.MioType0456 var2 = new MioType0454.MioType0456();
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var2
      );
      return var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q() ? false : var1;
   }

   @Inject(method = "pushOutOfBlocks(DD)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      double var1, double var3, CallbackInfo var5
   ) {
      MioType1360 var6 = new MioType1360();
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var6
      );
      if (var6.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var5.cancel();
      }
   }

   @Inject(method = "getMountJumpStrength()F", at = @At("HEAD"), cancellable = true)
   private void m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso(CallbackInfoReturnable var1) {
      if (((EntityControlModule)NativeBridge.module(EntityControlModule.class)).isToggled()
         && (Boolean)((EntityControlModule)NativeBridge.module(EntityControlModule.class))
            .m$$z3yBIhwtsvwlCisu6fdzHlwVATkydwprm0GAWArx8kgsqJrdBGUSZV4W820cTShikBPe9afn3u7UqYhdyAJ8vqiGGEHUXynIx
            .getValue()) {
         var1.setReturnValue(1.0F);
      }
   }

   @Inject(method = "tickNausea(Z)V", at = @At("HEAD"))
   private void m$$KyzlN4CZOYsM8qnlhDBE89RhcONlil21tRDbLiaeeKvXWpbogVqPRUwgYCK3Ece6JRwcA6blaUZeLMTFkIy0kga1p0J0WmQj6(CallbackInfo var1) {
      if (((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled() && this.portalManager != null) {
         this.portalManager.setInPortal(false);
      }
   }

   @Inject(method = "shouldSlowDown()Z", at = @At("HEAD"), cancellable = true)
   private void m$$6Q5pXj0sesMuEiMFCZb7gH7mY0BfIhoLKPXhQ2sOYjhGeVzl7wV6FDOHKCwgxBC5CxJXmJdsemcZyfRw01sqb1c2G5Dd5mTDr(CallbackInfoReturnable var1) {
      boolean var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.isCrawling()
         && (Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
            .m$$jDBNLR6nZwLarUVT5umXLh2iatnYIAFaQnYr28a1HIAZBWz0SGUuq04NqiaJR5ZBItZEPzc7i4C35mAijqootGo4P531vuenE
            .getValue();
      boolean var3 = !var2
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.isSneaking()
         && (Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
            .m$$Dynzrj8bzi0DAKdUsiDNCHPgAH17u8vJLbGjJ6hi3jlDGl0nYJ8pO8yZQE2fsxTffmmInThWUKmaWDPAYrmTpjTHXToma7Y8q
            .getValue();
      if (((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled() && (var2 || var3)) {
         var1.setReturnValue(false);
      }
   }

   @ModifyExpressionValue(
      method = "isBlockedFromSprinting()Z",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z")
   )
   private boolean m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(boolean var1) {
      return ((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled()
            && ((java.lang.Boolean)(((NoSlowModule)NativeBridge.module(NoSlowModule.class))
               .m$$vH4wIqeTxTQ6pBNIk404SxwLKZQSSKZ81PqK0hwiwRlvVB6ANv7it9RlcunAK1U3m6mWkpG298rcHipqF7FVbCKZADF7HuqJc
               .getValue()))
         ? false
         : var1;
   }

   @Inject(
      method = "getCrosshairTarget(Lnet/minecraft/entity/Entity;DDF)Lnet/minecraft/util/hit/HitResult;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/projectile/ProjectileUtil;raycast(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Box;Ljava/util/function/Predicate;D)Lnet/minecraft/util/hit/EntityHitResult;"
      ),
      cancellable = true
   )
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Entity var0, double var1, double var3, float var5, CallbackInfoReturnable var6, @Local HitResult var7
   ) {
      if (((ReachModule)NativeBridge.module(ReachModule.class))
         .m$$hchrUoASlI6CKPEAdZaH6NywyOSLfcZV77P4SwmNVhlOkIByScdrZAGkvsKo2qQ64qCIEET2eW0Tt9gKBn27rUAszHQIBQOol(
            ((-1983052897 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1983052897 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
               ^ protectionSeed >>> 16
         )) {
         var6.setReturnValue(var7);
      }
   }

   @Override
   public void sendMovementPacketsWrapper() {
      this.sendMovementPackets();
   }

   @Override
   public void superTick() {
      super.tick();
   }

   @Override
   public void resetEvent() {
      this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF = new MioType0515(
         MioEnum0880.Pre, this.getX(), this.getY(), this.getZ(), this.getYaw(), this.getPitch(), this.isOnGround()
      );
   }

   @Override
   public void mio$updateServer(float var1, float var2) {
      this.lastYawClient = var1;
      this.lastPitchClient = var2;
   }

   @Override
   public void resetRotations() {
      MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN
         .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
            this.hasVehicle()
                  && !this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
                     .m$$ZjKXIAzzSO2YFsEbHep8hngfRqEXE4ReL77YfWlqJyLUb1IT98GcgOb7cU76m2LspQs4dJm5wkSwDV1jVSYAgosR8oPWHj79d()
               ? this.getVehicle().getYaw()
               : this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
                  .m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(),
            this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi()
         );
      if (this.getYaw()
         == this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
            .m$$J9XfLtbwmQa9JFhc86g9IdIIq0KEtmTVFe1T5454vC1VZr1fv1ZkfmuruZFZWuANQ6vZAqs9BDJd87hb5bpxCzApZm2MSdf6M()) {
         this.setYaw(
            this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$wOPC7l4qp3l6c4HpiXv28OyP0Y0JqwWPfjz8Yk8LT1i0LtsPhXEn7rVBAgDSaJL9L4kCo1yFah2diPr60QIvm3448xondHb3V()
         );
      }

      if (this.getPitch()
         == this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
            .m$$jgx8fxyVHU9HqCkOS64fIbf0oZ0HnGsLLzyWH2t0WJsxhdoxo2gLanxObsksCB7vhDcH2dL2RcUovYys2YXw5lvaXYOqc4FST()) {
         this.setPitch(
            this.m$$fJjcNRDw8H4EKZgBMmi24GSLIkIJHTh9j58k1f9k38QZ8CPBjRlwyw1M2GidFPV7kGc2Icbp0NKHA5K8u0F1YyAp7EV9hRgrF
               .m$$78b1c7QhT78HLkAZDFGkTcanq809sbuXgRXpHosOM53S2UpFlOveD6qsywSRat3YFwtCapYGZYuK6Oj2szko27E0qlpHgXs91()
         );
      }
   }
}
