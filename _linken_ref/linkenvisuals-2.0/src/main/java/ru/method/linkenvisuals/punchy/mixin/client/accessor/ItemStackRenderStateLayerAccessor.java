package ru.method.linkenvisuals.punchy.mixin.client.accessor;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.json.Transformation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * ПОРТ 1.21.5→1.21.4: в 1.21.4 у LayerRenderState нет полей transform/particleIcon/extents/
 * usesBlockLight (это 1.21.5-квады) — трансформация доступна методом getTransformation(),
 * остальное использовалось только выпиленным CreatureBucketAnimator.
 */
@Mixin(LayerRenderState.class)
public interface ItemStackRenderStateLayerAccessor {
  @Accessor("renderLayer")
  RenderLayer punchy$getRenderType();

  @Accessor("glint")
  Glint punchy$getFoilType();

  @Accessor("tints")
  int[] punchy$getTintLayers();

  @Invoker("getTransformation")
  Transformation punchy$getTransform();
}
