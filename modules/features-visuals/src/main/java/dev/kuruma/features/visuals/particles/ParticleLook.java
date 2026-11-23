package dev.kuruma.features.visuals.particles;

import dev.kuruma.render.BrandMark;
import dev.kuruma.render.WorldTexture;
import java.util.concurrent.ThreadLocalRandom;

/** How a particle looks: a texture (one of a set for the glyph looks), network links, or a line shape. */
public enum ParticleLook {
    STARS("star"), HEARTS("heart"), BLOOM("firefly"),
    GLYPH(variants("glyph/", "abs", "arrow", "arrow_line", "circle", "cross", "inf", "line", "quad", "star", "triangle", "zigzag")),
    THINGS(variants("glyph_alt/", "abs", "arrow", "arrow_line", "blink_outline", "circle", "cross", "flower", "inf", "line",
        "quad", "soupapi", "soupapi_2", "triangle", "zigzag")),
    BLINK("blink"), CORON("coron"), DOLLAR("dollar"), FLAME("flame"), GEOMETRIC("geometric"), SNOWFLAKE("snowflake"),
    LOGO(new WorldTexture[] {BrandMark.WORLD}), VIRUS("virus"), SOUPAPI_OLD("soupapi_old"), SWORD("sword"),
    /** Not drawn itself: lines join it to its neighbours. */
    NETWORK(new WorldTexture[0]),
    /** A turning wireframe cube in a soft glow. */
    CUBE(new WorldTexture[0]),
    /** A turning wireframe tetrahedron in a soft glow. */
    PYRAMID(new WorldTexture[0]);

    static final WorldTexture GLOW = texture("bloom_small");

    private final WorldTexture[] textures;

    ParticleLook(String file) {
        this(new WorldTexture[] {texture(file)});
    }

    ParticleLook(WorldTexture[] textures) {
        this.textures = textures;
    }

    private static WorldTexture texture(String file) {
        return WorldTexture.classpath("/assets/kuruma/textures/particles/" + file + ".png");
    }

    private static WorldTexture[] variants(String folder, String... files) {
        WorldTexture[] result = new WorldTexture[files.length];
        for (int i = 0; i < files.length; i++) {
            result[i] = texture(folder + files[i]);
        }
        return result;
    }

    /** A texture for a new particle of this look (a random one of the set), or {@code null} for shapes. */
    WorldTexture pick() {
        return switch (textures.length) {
            case 0 -> null;
            case 1 -> textures[0];
            default -> textures[ThreadLocalRandom.current().nextInt(textures.length)];
        };
    }

    /** Whether the look keeps its texture upright instead of turning. */
    boolean upright() {
        return this == FLAME;
    }
}
