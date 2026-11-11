package dev.kuruma.features.hud.trinket;

import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TrinketAssetsTest {
    private static final String TRAIL =
        "/assets/kuruma_features_hud/textures/hud/targethud/particles/trail.png";

    @Test
    void screenTrailMaskIsOpaqueGrayscale() throws IOException {
        try (InputStream stream = TrinketAssetsTest.class.getResourceAsStream(TRAIL)) {
            assertNotNull(stream, "missing trinket trail texture");
            BufferedImage image = ImageIO.read(stream);
            assertNotNull(image, "cannot decode trinket trail texture");
            boolean hasShape = false;
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    int argb = image.getRGB(x, y);
                    assertEquals(0xFF, argb >>> 24, "screen trail must stay opaque");
                    int red = (argb >>> 16) & 0xFF;
                    int green = (argb >>> 8) & 0xFF;
                    int blue = argb & 0xFF;
                    int min = Math.min(red, Math.min(green, blue));
                    int max = Math.max(red, Math.max(green, blue));
                    assertTrue(max - min <= 1, "screen trail must stay near-grayscale");
                    hasShape |= red > 0;
                }
            }
            assertTrue(hasShape, "screen trail texture is empty");
        }
    }
}
