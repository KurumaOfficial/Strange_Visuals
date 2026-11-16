package dev.kuruma.api.client;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

/**
 * The player's attacks, as the game mode sends them. Listeners are told just before an attack is
 * sent, right after, and - when the target shows it was hit within 0.3 s - that it landed; client
 * thread.
 */
public interface Attacks {

    /** Told about each attack the player makes. */
    interface Listener {

        default void beforeAttack(Entity target) {
        }

        default void afterAttack(Entity target) {
        }

        /** The attack reached a living target: it flinched, lost health or died. */
        default void landed(Hit hit) {
        }
    }

    /**
     * An attack that landed.
     *
     * @param target the living entity hit
     * @param healthBefore its health when the attack was sent
     * @param healthAfter its health when the hit showed
     * @param strength the attack strength the attack was sent with, 0..1
     * @param critical whether the attack was sent as a critical hit (vanilla's conditions)
     * @param sweeping whether it was sent as a sweep (full strength, on the ground, sprinting)
     * @param damaging whether the target lost health or died
     * @param killed whether the target died
     */
    record Hit(LivingEntity target, float healthBefore, float healthAfter, float strength, boolean critical,
               boolean sweeping, boolean damaging, boolean killed) {
    }

    void addListener(Listener listener);

    void removeListener(Listener listener);

    /** When an attack last landed, by {@link System#currentTimeMillis()}; 0 before any. */
    long lastLanded();

    /** Called by the hooks module before an attack is sent. */
    void before(Entity target);

    /** Called by the hooks module after an attack was sent. */
    void after(Entity target);
}
