package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.Optional;
import me.mioclient.FastLatencyModule;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0547;
import me.mioclient.MioType0714;
import me.mioclient.MioType1363;
import me.mioclient.MioType1581;
import me.mioclient.MioType1590;
import me.mioclient.MioType1602;
import me.mioclient.NoRenderModule;
import me.mioclient.VelocityModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.SignEditorOpenS2CPacket;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class MioType1847 {
   private static FastLatencyModule m$$0qYKQtN8gqWFIMtNhOBSeXB5Jy5du6hpn3vq3YGhvZj8d6ceiAsj5AXJk6EEDEgiNMEQg0QVVSlDGvfWGm6Bu3E2g7grBP6cG;
   private static NoRenderModule m$$REw1MpTLTZgMJhVYwPGrSxyoTkPMiZEIp1hSFZx1WLZ3VHymg4GamuNURXsuRL9DWdDbmAnTykUKCB6eEc7r0TWD6VAfC9HSX;
   private static VelocityModule m$$oK3kuqEP7X7Qtnpo24KUesHS1jqi3vhcYJxTa8PycawuTmpVhHqGHuuknbIxzJxjTFlOaq1ausXFZkgsrMA6vMwAmSxZKLBOq;
   private static int protectionSeed;

   @Inject(
      method = "onExplosion",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/PacketApplyBatcher;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(ExplosionS2CPacket var1, CallbackInfo var2) {
      MioType1363 var3 = new MioType1363(var1);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
      if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      } else {
         MioContract1987 var4 = (MioContract1987)(java.lang.Object)(var1);
         Vec3d var5 = new Vec3d(
            var3.m$$pGZzznvH1gjv1fWYjqO83OlFPBbenMPyGGZz83CvmdMG86tXQgJ2A5xcR1sT8sBaVSxt8rtIEdcUerIUV4aNBeAnuZKV2IzT8(),
            var3.m$$rtGyErV56CUPsov26RDyFkas1rYYmHbiCOdLqET4kOkoeAvqP8JYRRvDHunDo1LxfDs1re16qEBV8s5FFrSfXxuMuseZ7fcA0(),
            var3.m$$Y6Y9CG66bT1B63fmJemmHSplJJKaoh9Xlga4JM0qJOblprkVRKmZptoQITtHbavJQRzcqwESiPcTHRV0j4CU53uC3zxB54EzA()
         );
         var4.setVelocity(Optional.of(var5));
      }
   }

   @Inject(
      method = "onEntityVelocityUpdate",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/PacketApplyBatcher;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      EntityVelocityUpdateS2CPacket var1, CallbackInfo var2
   ) {
      MioType0714 var3 = new MioType0714(var1);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
      if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      } else if (var3.m$$ZjKXIAzzSO2YFsEbHep8hngfRqEXE4ReL77YfWlqJyLUb1IT98GcgOb7cU76m2LspQs4dJm5wkSwDV1jVSYAgosR8oPWHj79d()) {
         MioContract1809 var4 = (MioContract1809)var1;
         var4.setVelocity(
            new Vec3d(
               var3.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(),
               var3.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(),
               var3.m$$NGGmna3CKAYK01VoKfuZCuHrcytpVIyFv71TsLIVBU4iLqd5CiZYzaxm07uWpsLfvSlYEZHExQKD1xXKfIlbdi7MWh9ZUmFcW()
            )
         );
      }
   }

   @Inject(method = "onEntitySpawn", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      EntitySpawnS2CPacket var1, CallbackInfo var2
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()) {
         if (var1 != null
            && var1.getEntityType() != null
            && ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.getEntityType())
            && ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                  .m$$bV5gArgu6VVkdrxK6iVUMbX5y6vPhSLX2oGG3tFI5QyihGpIETTQ54zJ4R6qwoKfwlufKv6YGi73FckrF6A7qtXlf9MmYFT0l
                  .getValue()
               == NoRenderModule.MioEnum1398.FULL) {
            var2.cancel();
         }
      }
   }

   @Inject(
      method = "onUpdateSelectedSlot",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/PacketApplyBatcher;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      UpdateSelectedSlotS2CPacket var1, CallbackInfo var2
   ) {
      MioType1590.MioType1591 var3 = new MioType1590.MioType1591(var1.slot());
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
      if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      }
   }

   @Inject(method = "onBlockUpdate", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockUpdateS2CPacket var1, CallbackInfo var2
   ) {
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(new MioType1602());
   }

   @Inject(method = "onChunkDeltaUpdate", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ChunkDeltaUpdateS2CPacket var1, CallbackInfo var2
   ) {
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(new MioType1602());
   }

   @Inject(
      method = "onSignEditorOpen",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerEntity;openEditSignScreen(Lnet/minecraft/block/entity/SignBlockEntity;Z)V",
         shift = Shift.BEFORE
      ),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      SignEditorOpenS2CPacket var1, CallbackInfo var2, @Local SignBlockEntity var3
   ) {
      MioType0547 var4 = new MioType0547(var1.getPos(), var3, var1.isFront());
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4);
      if (var4.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      }
   }

   @Inject(method = "onPlayerRemove", at = @At(value = "INVOKE", target = "Ljava/util/Set;remove(Ljava/lang/Object;)Z"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PlayerRemoveS2CPacket var1, CallbackInfo var2, @Local PlayerListEntry var3
   ) {
      if (var3 != null) {
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
               new MioType1581(MioType1581.MioEnum1582.REMOVE, var3.getProfile())
            );
      }
   }

   @Inject(method = "onPlayerList", at = @At(value = "INVOKE", target = "Ljava/util/Map;putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PlayerListS2CPacket var1, CallbackInfo var2, @Local PlayerListEntry var3
   ) {
      if (var3 != null) {
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
               new MioType1581(MioType1581.MioEnum1582.ADD, var3.getProfile())
            );
      }
   }

   @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/DebugHud;shouldShowPacketSizeAndPingCharts()Z"))
   private boolean m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(boolean var1) {
      return ((FastLatencyModule)NativeBridge.module(FastLatencyModule.class))
            .m$$YKXKWRh4DoJKUptN9K13Y9DC3rXWVwGucfjbzYmdzyDIUQwMmBRvPaMeohQvSby4KFxluB7ZSYyF2QYn4WNig7nblNEFGxUB2(1207441600 ^ protectionSeed)
         ? false
         : var1;
   }
}
