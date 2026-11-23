package ru.method.linkenvisuals.punchy.mixin.client.accessor;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PlayerEntity.class)
public interface PlayerFishingAccessor {
  @Accessor("fishHook")
  FishingBobberEntity punchy$getFishing();
}
