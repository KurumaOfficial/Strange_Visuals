package ru.method.linkenvisuals.punchy.compat.iris;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.joml.Vector3f;

public interface IrisItemLightProviderCompat {
  int getLightEmission(PlayerEntity var1, ItemStack var2);

  Vector3f getLightColor(PlayerEntity var1, ItemStack var2);
}
