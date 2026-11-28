package ru.pulse.mixin.accessor;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({MouseHandler.class})
public interface MouseAccessor {
   @Accessor("xpos")
   void pulse$setX(double var1);

   @Accessor("ypos")
   void pulse$setY(double var1);
}
