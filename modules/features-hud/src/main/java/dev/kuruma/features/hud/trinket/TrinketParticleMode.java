package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup trinket particle modes.
 */
enum TrinketParticleMode implements Translatable {
    STARS("stars", "star.png"),
    HEARTS("hearts", "hearts.png"),
    BLOOM("bloom", "bloom.png"),
    GLYPH("glyph", null),
    THINGS("things", null),
    BLINK("blink", "blink.png"),
    CORON("coron", "coron.png"),
    DOLLAR("dollar", "dollar.png"),
    FLAME("flame", "flame.png"),
    GEOMETRIC("geometric", "geometric.png"),
    SNOWFLAKE("snowflake", "snowflake.png"),
    LOGO("logo", "logo.png"),
    VIRUS("virus", "virus.png"),
    LEGACY_LOGO("legacy_logo", "legacy_logo.png"),
    SWORD("sword", "sword.png"),
    CUBE("cube", null),
    PYRAMID("pyramid", null),
    NETWORK_2D("network_2d", null);

    private final String id;
    private final String texturePath;

    TrinketParticleMode(String id, String texturePath) {
        this.id = id;
        this.texturePath = texturePath;
    }

    String texturePath() {
        return texturePath;
    }

    boolean hasTexture() {
        return texturePath != null;
    }

    @Override
    public String translationKey() {
        return "setting.trinket.particlemode." + id + ".name";
    }
}
