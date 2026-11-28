package ru.pulse.mixin.optimization;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pulse.nq;

@Mixin({Entity.class})
public class EntityRendererCacheMixin implements nq {
   @Unique
   private Object pulse$renderer;
   @Unique
   private Object pulse$rendererMap;
   @Unique
   private Object pulse$name;

   @Override
   public Object pulse$renderer() {
      return this.pulse$renderer;
   }

   @Override
   public Object pulse$rendererMap() {
      return this.pulse$rendererMap;
   }

   @Override
   public void pulse$setRenderer(Object var1, Object var2) {
      this.pulse$renderer = var1;
      this.pulse$rendererMap = var2;
   }

   @Override
   public Object pulse$name() {
      return this.pulse$name;
   }

   @Override
   public void pulse$name(Object var1) {
      this.pulse$name = var1;
   }
}
