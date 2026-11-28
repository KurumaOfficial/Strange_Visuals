package ru.pulse.mixin.handanim.accessor;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ItemStackRenderState.class})
public interface ItemStackRenderStateAccessor {
   @Accessor("activeLayerCount")
   int handanim$getActiveLayerCount();

   @Accessor("layers")
   LayerRenderState[] handanim$getLayers();

   @Accessor("displayContext")
   ItemDisplayContext handanim$getDisplayContext();
}
