package dev.kuruma.menu.screens.style2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.lang.reflect.Field;
import net.minecraft.client.renderer.texture.CubeMapTexture;
import org.junit.jupiter.api.Test;

/** The panorama faces: all six are in the module and stand in the order the game's cube map samples them. */
class Style2PanoramaTextureTest {

    @Test
    void theSlotsFollowTheOrderOfTheGamesOwnCubeMapTexture() throws ReflectiveOperationException {
        Field field = CubeMapTexture.class.getDeclaredField("SUFFIXES");
        field.setAccessible(true);
        String[] suffixes = (String[]) field.get(null);
        assertEquals(suffixes.length, Style2PanoramaTexture.SLOTS.length);
        for (int slot = 0; slot < suffixes.length; slot++) {
            assertEquals(suffixes[slot], "_" + Style2PanoramaTexture.SLOTS[slot] + ".png", "slot " + slot);
        }
    }

    @Test
    void everyFaceIsOnTheClassPath() {
        for (int face = 0; face < 6; face++) {
            assertNotNull(Style2PanoramaTexture.class.getResource(
                "/assets/kuruma/textures/start/style2/panorama/panorama_" + face + ".png"), "face " + face);
        }
    }
}
