package me.mioclient.mixin;

import net.minecraft.entity.EntityPosition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EntityPosition.class)
public interface MioContract1877 {
   @Mutable
   @Accessor("yaw")
   void mio$setYaw(float var1);

   @Mutable
   @Accessor("pitch")
   void mio$setPitch(float var1);
}
