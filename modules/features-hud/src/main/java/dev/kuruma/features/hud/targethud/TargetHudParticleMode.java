package dev.kuruma.features.hud.targethud;

/**
 * Particle modes in Soup order.
 *
 * <p>Soup's public option name {@code Holo Old} is represented as {@link #LEGACY_LOGO} so no legacy
 * product name enters the Kuruma codebase. Textured modes use the ported particle atlases; {@link
 * #GLYPH} and {@link #THINGS} pick one of their variant textures at spawn. Cube, Pyramid and
 * Network2D are geometry/line modes and remain separate parity items.</p>
 */
enum TargetHudParticleMode {
    STARS("star.png"),
    HEARTS("hearts.png"),
    BLOOM("bloom.png"),
    GLYPH(null),
    THINGS(null),
    BLINK("blink.png"),
    CORON("coron.png"),
    DOLLAR("dollar.png"),
    FLAME("flame.png"),
    GEOMETRIC("geometric.png"),
    SNOWFLAKE("snowflake.png"),
    LOGO("logo.png"),
    VIRUS("virus.png"),
    LEGACY_LOGO("legacy_logo.png"),
    SWORD("sword.png"),
    CUBE(null),
    PYRAMID(null),
    NETWORK_2D(null);

    private final String texturePath;

    TargetHudParticleMode(String texturePath) {
        this.texturePath = texturePath;
    }

    String texturePath() {
        return texturePath;
    }

    boolean hasTexture() {
        return texturePath != null;
    }
}
