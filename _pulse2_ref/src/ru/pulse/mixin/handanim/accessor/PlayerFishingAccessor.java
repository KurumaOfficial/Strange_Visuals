package ru.pulse.mixin.handanim.accessor;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Player.class})
public interface PlayerFishingAccessor {
   @Accessor("fishing")
   FishingHook handanim$getFishing();
}
