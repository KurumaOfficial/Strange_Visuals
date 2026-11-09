package dev.kuruma.features.client.fakeplayer;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

/**
 * Soup fake-player damage calculation.
 */
final class FakePlayerDamage {
    private FakePlayerDamage() {
    }

    static float forItem(Item item) {
        return switch (BuiltInRegistries.ITEM.getKey(item).getPath()) {
            case "netherite_sword" -> 8.0f;
            case "diamond_sword" -> 7.0f;
            case "iron_sword" -> 6.0f;
            case "stone_sword" -> 5.0f;
            case "wooden_sword", "golden_sword" -> 4.0f;
            case "netherite_axe" -> 10.0f;
            case "diamond_axe", "iron_axe", "stone_axe" -> 9.0f;
            case "wooden_axe", "golden_axe" -> 7.0f;
            case "trident" -> 9.0f;
            case "netherite_pickaxe", "diamond_pickaxe" -> 6.0f;
            case "iron_pickaxe" -> 5.0f;
            case "stone_pickaxe" -> 4.0f;
            case "wooden_pickaxe", "golden_pickaxe" -> 3.0f;
            case "netherite_shovel", "diamond_shovel" -> 5.5f;
            case "iron_shovel" -> 4.5f;
            case "stone_shovel" -> 3.5f;
            case "wooden_shovel", "golden_shovel" -> 2.5f;
            default -> 1.0f;
        };
    }

    /**
     * Applies Soup's strength/weakness and critical-hit rules.
     *
     * @param base                base weapon damage
     * @param strengthAmplifier   strength amplifier, or {@code -1}
     * @param weaknessAmplifier   weakness amplifier, or {@code -1}
     * @param crit                critical hit
     * @return final damage
     */
    static float applyBonuses(
        float base,
        int strengthAmplifier,
        int weaknessAmplifier,
        boolean crit
    ) {
        float damage = base;
        if (strengthAmplifier >= 0) {
            damage += 3.0f * (strengthAmplifier + 1);
        }
        if (weaknessAmplifier >= 0) {
            damage -= 4.0f * (weaknessAmplifier + 1);
        }
        damage = Math.max(0.0f, damage);
        if (crit) {
            damage *= 1.5f;
        }
        return damage;
    }
}
