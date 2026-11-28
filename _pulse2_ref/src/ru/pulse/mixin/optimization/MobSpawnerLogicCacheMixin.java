package ru.pulse.mixin.optimization;

import net.minecraft.world.level.BaseSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pulse.nH;

@Mixin({BaseSpawner.class})
public class MobSpawnerLogicCacheMixin implements nH {
   @Unique
   private Object pulse$cached;
   @Unique
   private long pulse$cachedTick = Long.MIN_VALUE;

   @Override
   public Object pulse$cached() {
      return this.pulse$cached;
   }

   @Override
   public long pulse$cachedTick() {
      return this.pulse$cachedTick;
   }

   @Override
   public void pulse$setCached(Object var1, long var2) {
      this.pulse$cached = var1;
      this.pulse$cachedTick = var2;
   }
}
