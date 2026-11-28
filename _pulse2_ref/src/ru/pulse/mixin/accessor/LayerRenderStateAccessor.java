package ru.pulse.mixin.accessor;

import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   targets = {"net.minecraft.client.renderer.item.ItemStackRenderState$LayerRenderState"}
)
public interface LayerRenderStateAccessor {
   @Accessor("quads")
   ItemQuads pulse$getQuads();

   @Accessor("foilType")
   void pulse$setGlint(FoilType var1);

   @Accessor("foilType")
   FoilType pulse$getGlint();

   @Accessor("itemTransform")
   ItemTransform pulse$getTransform();

   @Accessor("localTransform")
   Matrix4f pulse$getLocalTransform();
}
