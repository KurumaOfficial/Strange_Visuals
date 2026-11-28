package ru.pulse.mixin.optimization.models;

import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pulse.ny;

@Mixin({ModelPart.class})
public class ModelPartFlatMixin implements ny {
   @Unique
   private Object pulse$flat;

   @Override
   public Object pulse$flat() {
      return this.pulse$flat;
   }

   @Override
   public void pulse$flat(Object var1) {
      this.pulse$flat = var1;
   }
}
