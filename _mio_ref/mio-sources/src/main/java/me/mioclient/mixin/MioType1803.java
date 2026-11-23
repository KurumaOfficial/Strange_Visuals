package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.AmbienceModule;
import me.mioclient.FastLatencyModule;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0576;
import me.mioclient.MioType1681;
import me.mioclient.MioType1694;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.VehicleMoveS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class MioType1803 {
   private static AmbienceModule m$$BVQtS66EDn3PCDD9LhBQ5CQJr3C02aarksYJaOpfS9WoS2VEKDea92MZFgqBqVaEVWZrABYTzdb0oH7mdLhdr3usSeTulKhau;
   private static FastLatencyModule m$$3fWcxJKxVJcMjUDfFOhYjxP0qElGD1HmogqMFjN7scR9QjxQ6tGZI10S1gRLZOMHAP8FcTHcm2qtHyZsD0OmgNW8Lo1evfqpx;
   @Shadow
   private ClientWorld world;
   @Unique
   private MioType0576 m$$XpOJc9YcTglExEH6YfYamRK4zBtrhZyXzbkIASIJxYsvisJsj8WAUHg3cZnkhyw7jfMguWIDXXHyGkDPSVwwwEjy2B2zFLH56;
   private static int protectionSeed;

   @Inject(method = "sendChatMessage(Ljava/lang/String;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(String var1, CallbackInfo var2) {
      if (var1.startsWith(
         MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(
            (-585537170 ^ protectionSeed) >>> (protectionSeed & 31) | (-585537170 ^ protectionSeed) << 32 - (protectionSeed & 31)
         )
      )) {
         MioType1681.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
            var1.substring(
               MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(
                     (-1547744595 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
                  )
                  .length()
            ),
            (33858 ^ protectionSeed >>> 16 & 65535) << 16 | 6850 - (protectionSeed & 65535) & 65535
         );
         var2.cancel();
      }
   }

   @ModifyVariable(
      method = "sendChatMessage(Ljava/lang/String;)V",
      at = @At(value = "INVOKE", target = "Ljava/time/Instant;now()Ljava/time/Instant;", shift = Shift.BEFORE),
      argsOnly = true
   )
   private String m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(String var1) {
      this.m$$XpOJc9YcTglExEH6YfYamRK4zBtrhZyXzbkIASIJxYsvisJsj8WAUHg3cZnkhyw7jfMguWIDXXHyGkDPSVwwwEjy2B2zFLH56 = new MioType0576(var1);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            this.m$$XpOJc9YcTglExEH6YfYamRK4zBtrhZyXzbkIASIJxYsvisJsj8WAUHg3cZnkhyw7jfMguWIDXXHyGkDPSVwwwEjy2B2zFLH56
         );
      return this.m$$XpOJc9YcTglExEH6YfYamRK4zBtrhZyXzbkIASIJxYsvisJsj8WAUHg3cZnkhyw7jfMguWIDXXHyGkDPSVwwwEjy2B2zFLH56
         .m$$F28vhrC95ZXNgj74MIeaEcnuUfjbsfjqV0oyv25EUjKQZ7KT7qtLn831OcpLL1ThNTPotcGhoOYackWaFcZZlYUWGwR1JBSXS();
   }

   @Inject(
      method = "sendChatMessage(Ljava/lang/String;)V",
      at = @At(value = "INVOKE", target = "Ljava/time/Instant;now()Ljava/time/Instant;", shift = Shift.AFTER),
      cancellable = true
   )
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(String var1, CallbackInfo var2) {
      if (this.m$$XpOJc9YcTglExEH6YfYamRK4zBtrhZyXzbkIASIJxYsvisJsj8WAUHg3cZnkhyw7jfMguWIDXXHyGkDPSVwwwEjy2B2zFLH56 != null
         && this.m$$XpOJc9YcTglExEH6YfYamRK4zBtrhZyXzbkIASIJxYsvisJsj8WAUHg3cZnkhyw7jfMguWIDXXHyGkDPSVwwwEjy2B2zFLH56
            .m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      }
   }

   @Inject(
      method = "onWorldTimeUpdate",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/PacketApplyBatcher;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      WorldTimeUpdateS2CPacket var1, CallbackInfo var2
   ) {
      if (((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
         && (Boolean)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$H9dmjNNgk1nSY1NQyUAdHES4cD2h61ZsTaVR7rs8gA3kLWhbNKnk5h9qf9rRnACuOHd6t3jB1thABrxgDpXq5995hrJMPkVNd
            .getValue()) {
         ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.time(), var1.timeOfDay());
         this.world
            .setTime(
               ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
                  .m$$1qqifWIhw8Dt8pPAuqFsB39qChgnmaDsAqhE9DxuDFABH2whPbt8hsJLZuqVXpZYjEqwZba4yMfW8ajsguBfn5t3b50JFv5Yz(
                     -721450902 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
                  ),
               ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
                  .m$$1qqifWIhw8Dt8pPAuqFsB39qChgnmaDsAqhE9DxuDFABH2whPbt8hsJLZuqVXpZYjEqwZba4yMfW8ajsguBfn5t3b50JFv5Yz(
                     (-495545634 ^ protectionSeed) >>> (protectionSeed & 31) | (-495545634 ^ protectionSeed) << 32 - (protectionSeed & 31)
                  ),
               false
            );
         var2.cancel();
      }
   }

   @Inject(method = "onVehicleMove", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;updatePositionAndAngles(DDDFF)V"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      VehicleMoveS2CPacket var1, CallbackInfo var2, @Local Entity var3
   ) {
      Vec3d var4 = var1.position();
      MioType1694 var5 = new MioType1694(var4);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
      if (var5.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      }
   }

   @WrapWithCondition(method = "handlePlayerListAction(Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Action;Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;Lnet/minecraft/client/network/PlayerListEntry;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/PlayerListEntry;setLatency(I)V"))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(PlayerListEntry var1, int var2) {
      return MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == null
         || !((FastLatencyModule)NativeBridge.module(FastLatencyModule.class)).isToggled()
         || !var1.getProfile()
            .id()
            .equals(MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.getUuid());
   }
}
