package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.biome.Biome.Precipitation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.kC;
import pulse.mY;
import pulse.mv;

@Environment(EnvType.CLIENT)
@Mixin({ClientLevel.class})
public class ClientLevelWeatherMixin {
   @WrapWithCondition(
      method = {"tickWeatherEffects"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;playLocalSound(Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V"
      )}
   )
   private boolean pulse$weatherRainSound(ClientLevel var1, BlockPos var2, SoundEvent var3, SoundSource var4, float var5, float var6, boolean var7) {
      mY var8 = kC.x;
      return var8 == null || !var8.u();
   }

   @Inject(
      method = {"getPrecipitationAt(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void pulse$atmosphereSnow(BlockPos var1, CallbackInfoReturnable<Precipitation> var2) {
      mY var3 = kC.x;
      Precipitation var4 = var3 != null ? var3.s() : null;
      if (var4 != null) {
         var2.setReturnValue(var4);
      } else {
         mv var5 = kC.u;
         if (var5 != null && var5.r()) {
            if (var2.getReturnValue() == Precipitation.RAIN) {
               var2.setReturnValue(Precipitation.SNOW);
            }
         }
      }
   }
}
