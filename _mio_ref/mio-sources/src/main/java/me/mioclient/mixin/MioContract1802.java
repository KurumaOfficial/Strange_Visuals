package me.mioclient.mixin;

import net.minecraft.block.spawner.MobSpawnerLogic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MobSpawnerLogic.class)
public interface MioContract1802 {
   @Accessor("spawnDelay")
   int getSpawnDelay();
}
