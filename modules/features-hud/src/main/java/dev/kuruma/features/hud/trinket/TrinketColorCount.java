package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.localization.Translatable;

/**
 * Custom particle palette size.
 */
enum TrinketColorCount implements Translatable {
    SOLO("solo"),
    DUO("duo"),
    TRIPLE("triple"),
    QUARTET("quartet");

    private final String id;

    TrinketColorCount(String id) {
        this.id = id;
    }

    int count() {
        return ordinal() + 1;
    }

    @Override
    public String translationKey() {
        return "setting.trinket.colorcount." + id + ".name";
    }
}
