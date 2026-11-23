package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Implements;
import org.spongepowered.asm.mixin.Interface;
import org.spongepowered.asm.mixin.Mixin;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsSystem;
import ru.method.linkenvisuals.punchy.compat.iris.IrisItemLightProviderCompat;

@Mixin(Item.class)
@Implements(@Interface(iface = IrisItemLightProviderCompat.class, prefix = "punchy$"))
public class ItemIrisLightMixin {
  private static final int MAX_MODEL_EMISSION = 15;
  private static final Vector3f DEFAULT_COLOR = new Vector3f(1.0F, 1.0F, 1.0F);

  public ItemIrisLightMixin() {
  }

  public int punchy$getLightEmission(PlayerEntity player, ItemStack stack) {
    int vanilla = getVanillaEmission(stack);
    int modelEmission = getModelWorldEmission(player, stack);
    return Math.max(vanilla, scaleEmission(modelEmission));
  }

  public Vector3f punchy$getLightColor(PlayerEntity player, ItemStack stack) {
    return DEFAULT_COLOR;
  }

  private static int getVanillaEmission(ItemStack stack) {
    if (stack == null) {
      return 0;
    } else {
      return stack.getItem() instanceof BlockItem blockItem ? blockItem.getBlock().getDefaultState().getLuminance() : 0;
    }
  }

  private static int getModelWorldEmission(PlayerEntity player, ItemStack stack) {
    return player != null && stack != null ? ModelPartsSystem.get().getModelWorldEmission(player, stack) : 0;
  }

  private static int scaleEmission(int emission) {
    if (emission <= 0) {
      return 0;
    } else {
      int clamped = Math.min(emission, 15);
      return Math.round(clamped * 1.0F);
    }
  }
}
