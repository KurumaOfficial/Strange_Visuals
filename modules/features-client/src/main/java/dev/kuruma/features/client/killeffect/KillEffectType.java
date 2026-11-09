package dev.kuruma.features.client.killeffect;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup kill-effect variants.
 */
public enum KillEffectType implements Translatable {
    PARTICLES("particles"),
    THUNDER("thunder");

    private final String id;

    KillEffectType(String id) {
        this.id = id;
    }

    @Override
    public String translationKey() {
        return "setting.killeffect.effecttype." + id + ".name";
    }
}
