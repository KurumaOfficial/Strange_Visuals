package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateAdvancementsPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bO;
import pulse.bX;
import pulse.bY;
import pulse.cq;
import pulse.kC;
import pulse.qQ;
import pulse.rf;
import pulse.sn;

@Environment(EnvType.CLIENT)
@Mixin({ClientPacketListener.class})
public class MixinClientPlayNetworkHandler {
   @Inject(
      method = {"handleEntityEvent"},
      at = {@At("HEAD")}
   )
   private void onEntityStatus(ClientboundEntityEventPacket var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.isSameThread()) {
         if (var1.getEventId() == 35 && var1.getEntity(var3.level) instanceof LivingEntity var5) {
            bO.a.post(new cq(var5, sn.a(var5.getUUID())));
         }
      }
   }

   @WrapOperation(
      method = {"handleEntityEvent"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/particle/ParticleEngine;createTrackingEmitter(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/particles/ParticleOptions;I)V"
      )}
   )
   private void pulse$hideTotemParticles(ParticleEngine var1, Entity var2, ParticleOptions var3, int var4, Operation<Void> var5) {
      if (!kC.B.a(var2)) {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @Inject(
      method = {"handleLogin"},
      at = {@At("TAIL")}
   )
   private void onGameJoin(ClientboundLoginPacket var1, CallbackInfo var2) {
      bO.a.post(new bX());
      rf.d().a();
   }

   @Inject(
      method = {"handlePlayerInfoUpdate"},
      at = {@At("RETURN")}
   )
   private void onPlayerList(ClientboundPlayerInfoUpdatePacket var1, CallbackInfo var2) {
      rf.d().a(var1);
   }

   @Inject(
      method = {"clearLevel"},
      at = {@At("HEAD")}
   )
   private void onClearWorld(CallbackInfo var1) {
      sn.b();
      rf.d().b();
      bO.a.post(new bY());
   }

   @Inject(
      method = {"handleSystemChat"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryGameMessage(ClientboundSystemChatPacket var1, CallbackInfo var2) {
      qQ.a(var1.content(), var1.overlay());
   }

   @Inject(
      method = {"setActionBarText"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryOverlay(ClientboundSetActionBarTextPacket var1, CallbackInfo var2) {
      qQ.a("actionbar", var1.text());
   }

   @Inject(
      method = {"setTitleText"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryTitle(ClientboundSetTitleTextPacket var1, CallbackInfo var2) {
      qQ.a("title", var1.text());
   }

   @Inject(
      method = {"setSubtitleText"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetrySubtitle(ClientboundSetSubtitleTextPacket var1, CallbackInfo var2) {
      qQ.a("subtitle", var1.text());
   }

   @Inject(
      method = {"handlePlayerCombatKill"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryDeathMessage(ClientboundPlayerCombatKillPacket var1, CallbackInfo var2) {
      qQ.a(var1);
   }

   @Inject(
      method = {"handleEntityEvent"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryEntityStatus(ClientboundEntityEventPacket var1, CallbackInfo var2) {
      qQ.a(var1);
   }

   @Inject(
      method = {"handleDamageEvent"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryEntityDamage(ClientboundDamageEventPacket var1, CallbackInfo var2) {
      qQ.a(var1);
   }

   @Inject(
      method = {"handleUpdateAdvancementsPacket"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryAdvancements(ClientboundUpdateAdvancementsPacket var1, CallbackInfo var2) {
      qQ.a(var1);
   }

   @Inject(
      method = {"handleUpdateMobEffect"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryStatusEffect(ClientboundUpdateMobEffectPacket var1, CallbackInfo var2) {
      qQ.a(var1);
   }

   @Inject(
      method = {"handleTakeItemEntity"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryPickup(ClientboundTakeItemEntityPacket var1, CallbackInfo var2) {
      qQ.a(var1);
   }

   @Inject(
      method = {"sendCommand"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryChatCommand(String var1, CallbackInfo var2) {
      qQ.b(var1);
   }

   @Inject(
      method = {"sendUnattendedCommand"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V"
      )}
   )
   private void pulse$telemetryCommand(String var1, Screen var2, CallbackInfo var3) {
      qQ.b(var1);
   }
}
