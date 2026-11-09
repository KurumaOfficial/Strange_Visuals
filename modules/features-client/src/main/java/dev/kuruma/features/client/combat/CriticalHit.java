package dev.kuruma.features.client.combat;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

/**
 * Soup critical-hit check shared by hit effects.
 */
public final class CriticalHit {
    private CriticalHit() {
    }

    /**
     * Mirrors Soup's pre-attack critical-hit check.
     *
     * @param player local player
     * @return {@code true} when the attack is critical
     */
    public static boolean isCritical(Player player) {
        return player.getAttackStrengthScale(0.5f) > 0.9f
            && player.fallDistance > 0.0
            && !player.onGround()
            && !player.onClimbable()
            && !player.isInWater()
            && !player.hasEffect(MobEffects.BLINDNESS)
            && !player.isSprinting()
            && player.getVehicle() == null;
    }
}
