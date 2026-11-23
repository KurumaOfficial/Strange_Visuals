package me.mioclient.mixin;

import net.minecraft.world.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(DimensionType.class)
public interface MioContract1826 {
   @Accessor("hasFixedTime")
   @Mutable
   void mio$setFixedTime(boolean var1);
}
