package ru.method.linkenvisuals.punchy.mixin.client.accessor;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemRenderState.class)
public interface ItemStackRenderStateAccessor {
  @Accessor("layerCount")
  int punchy$getActiveLayerCount();

  @Accessor("layers")
  LayerRenderState[] punchy$getLayers();
}
