package ru.pulse.mixin.handanim.accessor;

import it.unimi.dsi.fastutil.ints.IntList;
import java.util.function.Supplier;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({LayerRenderState.class})
public interface ItemStackRenderStateLayerAccessor {
   @Accessor("quads")
   ItemQuads handanim$getQuads();

   @Accessor("foilType")
   FoilType handanim$getFoilType();

   @Accessor("tintLayers")
   IntList handanim$getTintLayers();

   @Accessor("specialRenderer")
   SpecialModelRenderer<Object> handanim$getSpecialModel();

   @Accessor("itemTransform")
   ItemTransform handanim$getTransform();

   @Accessor("itemTransform")
   void handanim$setTransform(ItemTransform var1);

   @Accessor("usesBlockLight")
   boolean handanim$usesLight();

   @Accessor("particleMaterial")
   Baked handanim$getParticle();

   @Accessor("extents")
   Supplier<Vector3fc[]> handanim$getVertices();
}
