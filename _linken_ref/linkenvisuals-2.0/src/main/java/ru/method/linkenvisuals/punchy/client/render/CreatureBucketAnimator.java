package ru.method.linkenvisuals.punchy.client.render;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

/**
 * ПОРТ 1.21.5→1.21.4: заглушка. Оригинал разбирал слои ItemRenderState на квады и подменял их
 * SpecialModelRenderer'ом с физикой аксолотля в ведре — в 1.21.4 у LayerRenderState нет пер-слойного
 * списка квадов (модель хранится как BakedModel), фича непортируема малой кровью и отключена.
 */
public final class CreatureBucketAnimator {
  private CreatureBucketAnimator() {
  }

  public static void apply(ItemStack stack, ItemRenderState renderState, Hand hand) {
  }

  public static boolean shouldAnimate(ItemStack stack) {
    return false;
  }
}
