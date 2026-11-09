package dev.kuruma.features.client.killeffect;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup kill-effect target filter.
 */
public enum KillTargetType implements Translatable {
    MOBS("mobs"),
    PLAYER("player"),
    BOTH("both");

    private final String id;

    KillTargetType(String id) {
        this.id = id;
    }

    /**
     * Returns whether this filter accepts an entity.
     *
     * @param player whether the killed entity is a player
     * @return {@code true} when the kill should produce an effect
     */
    public boolean allows(boolean player) {
        return switch (this) {
            case MOBS -> !player;
            case PLAYER -> player;
            case BOTH -> true;
        };
    }

    @Override
    public String translationKey() {
        return "setting.killeffect.targettype." + id + ".name";
    }
}
