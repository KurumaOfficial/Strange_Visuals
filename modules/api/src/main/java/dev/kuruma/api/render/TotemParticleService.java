package dev.kuruma.api.render;

import net.minecraft.world.entity.Entity;

/**
 * Bridge between the totem event hooks and the TotemParticles feature.
 */
public interface TotemParticleService {
    /**
     * Returns whether the custom totem particles are enabled.
     *
     * @return {@code true} while TotemParticles is active
     */
    boolean active();

    /**
     * Spawns the custom totem burst at an entity.
     *
     * @param entity entity that used the totem
     */
    void onTotem(Entity entity);
}
