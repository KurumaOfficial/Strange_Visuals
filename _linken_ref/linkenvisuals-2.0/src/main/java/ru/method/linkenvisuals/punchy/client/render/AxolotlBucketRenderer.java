package ru.method.linkenvisuals.punchy.client.render;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ModelTransformationMode;

/**
 * ПОРТ 1.21.5→1.21.4: заглушка. Оригинал рендерил извлечённые квады аксолотля из ведра с физикой —
 * в 1.21.4 пер-слойных квадов нет, фидер (CreatureBucketAnimator) тоже застаблен, класс не вызывается.
 */
public final class AxolotlBucketRenderer implements SpecialModelRenderer<Object> {
  public static final AxolotlBucketRenderer INSTANCE = new AxolotlBucketRenderer();

  private AxolotlBucketRenderer() {
  }

  @Override
  public void render(Object data, ModelTransformationMode mode, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay, boolean glint) {
  }

  @Override
  public Object getData(ItemStack stack) {
    return null;
  }
}