package ru.pulse.mixin.handanim.accessor;

import net.minecraft.client.renderer.item.properties.numeric.UseDuration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({UseDuration.class})
public interface UseDurationAccessor {
   @Accessor("remaining")
   boolean handanim$isRemaining();
}
