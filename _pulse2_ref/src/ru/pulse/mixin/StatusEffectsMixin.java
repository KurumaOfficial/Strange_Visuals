package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.kC;
import pulse.mR;

@Mixin({LivingEntity.class})
public class StatusEffectsMixin {
   @ModifyReturnValue(
      method = {"hasEffect"},
      at = {@At("RETURN")}
   )
   private boolean pulse$hideWitherHearts(boolean var1, Holder<MobEffect> var2) {
      if (var1 && var2 == MobEffects.WITHER && this instanceof LocalPlayer) {
         mR var3 = kC.h;
         if (var3 != null && var3.v()) {
            return false;
         }
      }

      return var1;
   }
}
