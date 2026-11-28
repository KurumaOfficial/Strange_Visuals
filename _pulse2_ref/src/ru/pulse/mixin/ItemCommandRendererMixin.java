package ru.pulse.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer.Submit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import pulse.pe;
import pulse.pf;

@Environment(EnvType.CLIENT)
@Mixin({ItemFeatureRenderer.class})
public abstract class ItemCommandRendererMixin {
   @ModifyArg(
      method = {"prepareMainSubmit(Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer$Submit;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/QuadInstance;setColor(I)V"
      )}
   )
   private int pulse$tintMaceItem(int var1, @Local(argsOnly = true) Submit var2) {
      int var3 = ((pe)var2).pulse$getTint();
      if (var3 == 0) {
         return var1;
      } else {
         float var4 = (var3 >> 16 & 0xFF) / 255.0F;
         float var5 = (var3 >> 8 & 0xFF) / 255.0F;
         float var6 = (var3 & 0xFF) / 255.0F;
         return pf.a(var1, var4, var5, var6, 1.0F);
      }
   }
}
