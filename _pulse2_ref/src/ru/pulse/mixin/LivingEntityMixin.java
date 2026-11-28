package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bO;
import pulse.cc;
import pulse.ch;
import pulse.kC;
import pulse.mB;

@Environment(EnvType.CLIENT)
@Mixin({LivingEntity.class})
public class LivingEntityMixin {
   @ModifyReturnValue(
      method = {"getModifiedSwingDuration"},
      at = {@At("RETURN")}
   )
   private int pulse$customSwingDuration(int var1) {
      mB var2 = kC.f;
      if (var2 != null && var2.l()) {
         LivingEntity var3 = (LivingEntity)this;
         if (MobEffectUtil.hasDigSpeed(var3)) {
            return var1;
         } else {
            int var4 = var2.d.e();
            if (var3.hasEffect(MobEffects.MINING_FATIGUE)) {
               var4 += (1 + var3.getEffect(MobEffects.MINING_FATIGUE).getAmplifier()) * 2;
            }

            return var4;
         }
      } else {
         return var1;
      }
   }

   @Inject(
      method = {"jumpFromGround"},
      at = {@At("HEAD")}
   )
   private void onJump(CallbackInfo var1) {
      if (bO.a.isListening(cc.class)) {
         bO.a.post(new cc((LivingEntity)this));
      }
   }

   @Inject(
      method = {"handleEntityEvent"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getDeathSound()Lnet/minecraft/sounds/SoundEvent;"
      )}
   )
   private void onHandleStatus(byte var1, CallbackInfo var2) {
      LivingEntity var3 = (LivingEntity)this;
      if (var3 instanceof LocalPlayer var4) {
         bO.a.post(new ch(var4, var4.getX(), var4.getY(), var4.getZ()));
      }
   }
}
