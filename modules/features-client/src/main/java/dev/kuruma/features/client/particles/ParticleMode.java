package dev.kuruma.features.client.particles;

import dev.kuruma.api.localization.Translatable;

/**
 * Shared Soup particle modes.
 */
public enum ParticleMode implements Translatable {
    STARS("stars", "star.png"),
    HEARTS("hearts", "heart.png"),
    BLOOM("bloom", "bloom_small.png"),
    GLYPH("glyph", null),
    THINGS("things", null),
    BLINK("blink", "blink.png"),
    CORON("coron", "coron.png"),
    DOLLAR("dollar", "dollar.png"),
    FLAME("flame", "flame.png"),
    GEOMETRIC("geometric", "geometric.png"),
    SNOWFLAKE("snowflake", "snowflake.png"),
    LOGO("logo", "holo_3.png"),
    VIRUS("virus", "virus.png"),
    HOLO_OLD("holo_old", "holo_old.png"),
    SWORD("sword", "sword.png"),
    NETWORK("network", null),
    CUBE("cube", null),
    PYRAMID("pyramid", null);

    private final String id;
    private final String textureFile;

    ParticleMode(String id, String textureFile) {
        this.id = id;
        this.textureFile = textureFile;
    }

    public String id() {
        return id;
    }

    public String textureFile() {
        return textureFile;
    }

    public boolean textured() {
        return textureFile != null || this == GLYPH || this == THINGS;
    }

    @Override
    public String translationKey() {
        return "setting.particles.mode." + id + ".name";
    }
}
