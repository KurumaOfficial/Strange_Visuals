package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer.Submit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pulse.pe;

@Environment(EnvType.CLIENT)
@Mixin({Submit.class})
public abstract class ItemCommandMixin implements pe {
   @Unique
   private int pulse$tint = 0;

   @Override
   public void pulse$setTint(int var1) {
      this.pulse$tint = var1;
   }

   @Override
   public int pulse$getTint() {
      return this.pulse$tint;
   }
}
