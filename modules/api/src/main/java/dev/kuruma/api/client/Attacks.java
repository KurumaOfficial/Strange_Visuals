package dev.kuruma.api.client;

import net.minecraft.world.entity.Entity;

/**
 * The player's attacks, as the game mode sends them. Listeners are told just before an attack is
 * sent and right after; client thread.
 */
public interface Attacks {

    /** Told about each attack the player makes. */
    interface Listener {

        default void beforeAttack(Entity target) {
        }

        default void afterAttack(Entity target) {
        }
    }

    void addListener(Listener listener);

    void removeListener(Listener listener);

    /** Called by the hooks module before an attack is sent. */
    void before(Entity target);

    /** Called by the hooks module after an attack was sent. */
    void after(Entity target);
}
