package dev.kuruma.features.client.fakeplayer;

import dev.kuruma.api.localization.Translatable;

/**
 * Fake-player armor pieces.
 */
enum FakeArmorPiece implements Translatable {
    HELMET("helmet"),
    CHESTPLATE("chestplate"),
    LEGGINGS("leggings"),
    BOOTS("boots");

    private final String translationKey;

    FakeArmorPiece(String id) {
        this.translationKey = "setting.fakeplayer.armor." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
