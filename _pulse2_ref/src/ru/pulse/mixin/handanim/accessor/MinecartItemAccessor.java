package ru.pulse.mixin.handanim.accessor;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.MinecartItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({MinecartItem.class})
public interface MinecartItemAccessor {
   @Accessor("type")
   EntityType<?> handanim$getType();
}
