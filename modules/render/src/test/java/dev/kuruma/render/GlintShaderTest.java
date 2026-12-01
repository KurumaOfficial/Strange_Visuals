package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

final class GlintShaderTest {

    @Test
    void aColoursChannelsAreWeakenedByItsAlpha() {
        assertEquals(1.0f, GlintShader.channel(0xFFFF0000, 16), 1e-6f);
        assertEquals(0.0f, GlintShader.channel(0xFFFF0000, 8), 1e-6f);
        assertEquals(128 / 255.0f * (128 / 255.0f), GlintShader.channel(0x80FF8000, 8), 1e-6f);
        assertEquals(0.0f, GlintShader.channel(0x00FFFFFF, 0), 1e-6f);
    }
}
