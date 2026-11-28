package ru.pulse.mixin.accessor;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   targets = {"net.minecraft.world.item.ItemCooldowns$CooldownInstance"}
)
public interface ItemCooldownEntryAccessor {
   @Accessor("startTime")
   int pulse$getStartTick();

   @Accessor("endTime")
   int pulse$getEndTick();
}
