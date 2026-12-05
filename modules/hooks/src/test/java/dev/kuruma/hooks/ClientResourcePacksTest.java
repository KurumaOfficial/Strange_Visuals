package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The built-in packs show vanilla the sounds, or the emoji fonts and their pictures, and nothing else. */
final class ClientResourcePacksTest {

    @Test
    void theFontPackShowsOnlyEmojiFontsAndPictures() {
        assertTrue(ClientResourcePacks.font("font"));
        assertTrue(ClientResourcePacks.font("font/emoji_12.json"));
        assertTrue(ClientResourcePacks.font("font/emoji_19.json"));
        assertTrue(ClientResourcePacks.font("textures/emoji/19/1f600.png"));
        assertTrue(ClientResourcePacks.font("textures/emoji"));
        assertFalse(ClientResourcePacks.font("font/default.json"));
        assertFalse(ClientResourcePacks.font("textures/gui/title.png"));
        assertFalse(ClientResourcePacks.font("textures"));
        assertFalse(ClientResourcePacks.font("sounds.json"));
        assertFalse(ClientResourcePacks.font("lang/en_us.json"));
    }

    @Test
    void theSoundPackStaysSoundsOnly() {
        assertTrue(ClientResourcePacks.sound("sounds.json"));
        assertTrue(ClientResourcePacks.sound("sounds/click.ogg"));
        assertFalse(ClientResourcePacks.sound("font/emoji_19.json"));
        assertFalse(ClientResourcePacks.sound("textures/emoji/19/1f600.png"));
    }

    @Test
    void twoModulesPacksOfOneKindReadDifferently() {
        assertEquals("features visuals", ClientResourcePacks.moduleLabel("kuruma_features_visuals"));
        assertEquals("hooks", ClientResourcePacks.moduleLabel("kuruma_hooks"));
        assertEquals("other", ClientResourcePacks.moduleLabel("other"));
        assertNotEquals(ClientResourcePacks.description("client sounds", "kuruma_hooks"),
            ClientResourcePacks.description("client sounds", "kuruma_features_visuals"));
        assertTrue(ClientResourcePacks.description("client sounds", "kuruma_hooks").endsWith("client sounds · hooks"));
    }
}
