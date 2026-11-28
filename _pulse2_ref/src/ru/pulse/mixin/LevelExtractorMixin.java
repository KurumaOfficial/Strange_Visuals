package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.extract.LevelExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.qd;

@Environment(EnvType.CLIENT)
@Mixin({LevelExtractor.class})
public abstract class LevelExtractorMixin {
   @Inject(
      method = {"extract(Lnet/minecraft/client/DeltaTracker;Lnet/minecraft/client/Camera;F)V"},
      at = {@At("HEAD")}
   )
   private void pulse$frameStart(DeltaTracker var1, Camera var2, float var3, CallbackInfo var4) {
      qd.a(var1);
   }
}
