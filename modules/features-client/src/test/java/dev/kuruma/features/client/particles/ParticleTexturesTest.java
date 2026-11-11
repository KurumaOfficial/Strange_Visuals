package dev.kuruma.features.client.particles;

import net.minecraft.resources.Identifier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class ParticleTexturesTest {
    @Test
    void cachesIdentifiersForRepeatedAtlases() {
        Identifier star = ParticleTextures.texture(ParticleMode.STARS, null);
        Identifier glyph = ParticleTextures.texture(ParticleMode.GLYPH, "star.png");
        Identifier glyphAgain = ParticleTextures.texture(ParticleMode.GLYPH, "star.png");

        assertSame(star, ParticleTextures.texture(ParticleMode.STARS, null));
        assertSame(glyph, glyphAgain);
    }
}
