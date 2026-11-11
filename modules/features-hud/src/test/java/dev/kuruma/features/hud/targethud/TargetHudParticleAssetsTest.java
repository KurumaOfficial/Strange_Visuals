package dev.kuruma.features.hud.targethud;

import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TargetHudParticleAssetsTest {
    private static final String PATH =
        "/assets/kuruma_features_hud/textures/hud/targethud/particles/";

    @Test
    void texturedModesAreWhiteAlphaMasks() throws IOException {
        for (TargetHudParticleMode mode : TargetHudParticleMode.values()) {
            if (mode.hasTexture()) {
                assertWhiteRgb(PATH + mode.texturePath(), mode.name());
            }
        }
        assertWhiteRgb(PATH + "glyph_alt/logo.png", "glyph_alt/logo.png");
        assertWhiteRgb(PATH + "glyph_alt/logo_2.png", "glyph_alt/logo_2.png");
        assertWhiteRgb(PATH + "bloom_small.png", "bloom_small.png");
    }

    private static void assertWhiteRgb(String path, String label) throws IOException {
        try (InputStream stream = TargetHudParticleAssetsTest.class.getResourceAsStream(path)) {
            assertNotNull(stream, "missing asset " + path);
            BufferedImage image = ImageIO.read(stream);
            assertNotNull(image, "cannot decode " + path);
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    int argb = image.getRGB(x, y);
                    if ((argb >>> 24) == 0) {
                        continue;
                    }
                    assertEquals(
                        0x00FFFFFF,
                        argb & 0x00FFFFFF,
                        label + " has non-white RGB at " + x + "," + y
                    );
                }
            }
        }
    }
}
