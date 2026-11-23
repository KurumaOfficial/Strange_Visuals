package ru.method.linkenvisuals.punchy.mixin.client.accessor;

import net.minecraft.client.render.item.property.numeric.UseDurationProperty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(UseDurationProperty.class)
public interface UseDurationAccessor {
  @Accessor("remaining")
  boolean punchy$isRemaining();
}
