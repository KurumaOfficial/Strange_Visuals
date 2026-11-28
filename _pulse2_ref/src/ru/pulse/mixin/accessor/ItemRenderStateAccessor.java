package ru.pulse.mixin.accessor;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ItemStackRenderState.class})
public interface ItemRenderStateAccessor {
   @Accessor("layers")
   LayerRenderState[] pulse$getLayers();

   @Accessor("activeLayerCount")
   int pulse$getLayerCount();
}
