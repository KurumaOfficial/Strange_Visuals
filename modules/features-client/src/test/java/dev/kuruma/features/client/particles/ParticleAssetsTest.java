package dev.kuruma.features.client.particles;

import dev.kuruma.features.client.killeffect.KillSoundType;
import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParticleAssetsTest {
    @Test
    void everyModeTextureIsPackaged() {
        for (ParticleMode mode : ParticleMode.values()) {
            if (mode.textureFile() == null) {
                continue;
            }
            assertResource(
                "/assets/kuruma_features_client/textures/particles/"
                    + mode.textureFile()
            );
        }
        assertEquals("bloom_small.png", ParticleMode.BLOOM.textureFile());
        assertEquals("logo.png", ParticleMode.LOGO.textureFile());
        assertEquals("legacy_logo.png", ParticleMode.LEGACY_LOGO.textureFile());
        assertResource(
            "/assets/kuruma_features_client/textures/particles/firefly.png"
        );
    }

    @Test
    void additiveWorldMasksUseWhiteRgb() throws IOException {
        for (ParticleMode mode : ParticleMode.values()) {
            if (mode.textureFile() == null) {
                continue;
            }
            assertWhiteRgb(mode.textureFile());
        }
    }

    @Test
    void killSoundsAndDefinitionArePackaged() {
        String sounds = read("/assets/minecraft/sounds.json");
        for (KillSoundType type : KillSoundType.values()) {
            assertResource(
                "/assets/minecraft/sounds/" + type.path() + ".ogg"
            );
            assertTrue(
                sounds.contains("\"" + type.path() + "\""),
                "missing sounds.json entry " + type.path()
            );
        }
    }

    @Test
    void moduleNotificationSoundsArePackaged() {
        String sounds = read("/assets/minecraft/sounds.json");
        for (String name : new String[]{"module_enable", "module_disable"}) {
            assertResource("/assets/minecraft/sounds/" + name + ".ogg");
            assertTrue(
                sounds.contains("\"" + name + "\""),
                "missing sounds.json entry " + name
            );
        }
    }

    private static void assertWhiteRgb(String fileName) throws IOException {
        String path = "/assets/kuruma_features_client/textures/particles/" + fileName;
        try (InputStream stream = ParticleAssetsTest.class.getResourceAsStream(path)) {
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
                        fileName + " has non-white RGB at " + x + "," + y
                    );
                }
            }
        }
    }

    private static void assertResource(String path) {
        try (InputStream stream = ParticleAssetsTest.class.getResourceAsStream(path)) {
            assertNotNull(stream, "missing asset " + path);
        } catch (IOException exception) {
            throw new AssertionError("cannot read " + path, exception);
        }
    }

    private static String read(String path) {
        try (InputStream stream = ParticleAssetsTest.class.getResourceAsStream(path)) {
            assertNotNull(stream, "missing asset " + path);
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new AssertionError("cannot read " + path, exception);
        }
    }
}
