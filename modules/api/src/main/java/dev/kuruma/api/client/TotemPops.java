package dev.kuruma.api.client;

import net.minecraft.world.entity.Entity;

/**
 * Totem of undying pops: real ones from the server and pretend ones a feature plays. Listeners
 * are told in the order they were added; client thread.
 */
public interface TotemPops {

    interface Listener {

        /** @return {@code true} when this listener draws its own particles in place of vanilla's */
        boolean popped(Entity entity);
    }

    void addListener(Listener listener);

    void removeListener(Listener listener);

    /**
     * Tells the listeners of a pop on {@code entity}.
     *
     * @return {@code true} when vanilla's totem particles are to be left out
     */
    boolean pop(Entity entity);
}
