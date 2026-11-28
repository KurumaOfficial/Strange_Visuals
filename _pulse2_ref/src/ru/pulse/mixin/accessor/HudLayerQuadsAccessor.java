package ru.pulse.mixin.accessor;

import net.minecraft.client.resources.model.geometry.ItemQuads;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   targets = {"net.minecraft.client.renderer.item.ItemStackRenderState$LayerRenderState"}
)
public interface HudLayerQuadsAccessor {
   @Accessor("quads")
   ItemQuads pulse$getHudQuads();
}
