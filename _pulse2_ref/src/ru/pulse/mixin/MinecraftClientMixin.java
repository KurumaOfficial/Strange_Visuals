package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.NarratorStatus;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.bO;
import pulse.bP;
import pulse.bU;
import pulse.cs;
import pulse.jY;
import pulse.kA;
import pulse.pE;
import pulse.rX;
import pulse.sn;

@Environment(EnvType.CLIENT)
@Mixin({Minecraft.class})
public abstract class MinecraftClientMixin implements jY {
   @Unique
   private int pulse$narratorCheck;

   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   private void onTick(CallbackInfo var1) {
      sn.a();
      if ((++this.pulse$narratorCheck & 63) == 0) {
         this.pulse$forceNarratorOff();
      }
   }

   @Unique
   private void pulse$forceNarratorOff() {
      Minecraft var1 = (Minecraft)this;
      if (var1.options != null) {
         boolean var2 = false;
         if (var1.options.narrator().get() != NarratorStatus.OFF) {
            var1.options.narrator().set(NarratorStatus.OFF);
            var2 = true;
         }

         if ((Boolean)var1.options.narratorHotkey().get()) {
            var1.options.narratorHotkey().set(false);
            var2 = true;
         }

         if (var2) {
            var1.options.save();
         }
      }
   }

   @Inject(
      method = {"runTick"},
      at = {@At("HEAD")}
   )
   private void pulse$frameClock(boolean var1, CallbackInfo var2) {
      kA.b = System.currentTimeMillis();
      rX.b();
   }

   @Inject(
      method = {"setLevel"},
      at = {@At("HEAD")}
   )
   private void onJoinWorld(ClientLevel var1, CallbackInfo var2) {
      bO.a.post(new cs());
      pE.k();
   }

   @Inject(
      method = {"startAttack"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;attack(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/Entity;)V"
      )}
   )
   private void onAttack(CallbackInfoReturnable<Boolean> var1) {
      if (a_.crosshairPickEntity != null) {
         bO.a.post(new bP(a_.crosshairPickEntity));
         if (a_.crosshairPickEntity instanceof LivingEntity && a_.player != null) {
            LocalPlayer var2 = a_.player;
            float var3 = var2.getAttackStrengthScale(0.5F);
            boolean var4 = var3 > 0.9F;
            boolean var5 = var2.getDeltaMovement().y < 0.0;
            boolean var6 = var4
               && var5
               && !var2.onGround()
               && !var2.onClimbable()
               && !var2.isInWater()
               && !var2.hasEffect(MobEffects.BLINDNESS)
               && !var2.isPassenger()
               && !var2.isSprinting();
            if (var6) {
               bO.a.post(new bU(a_.crosshairPickEntity));
            }
         }
      }
   }
}
