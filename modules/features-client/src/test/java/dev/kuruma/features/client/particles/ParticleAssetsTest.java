package dev.kuruma.features.client.particles;

import dev.kuruma.features.client.killeffect.KillSoundType;
import org.junit.jupiter.api.Test;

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
