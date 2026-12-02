package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The built-in pack for fonts shows vanilla the emoji fonts and their pictures and nothing else. */
final class SoundPackFontsTest {

    @Test
    void theFontPackShowsOnlyEmojiFontsAndPictures() {
        assertTrue(SoundPack.font("font"));
        assertTrue(SoundPack.font("font/emoji_12.json"));
        assertTrue(SoundPack.font("font/emoji_19.json"));
        assertTrue(SoundPack.font("textures/emoji/19/1f600.png"));
        assertTrue(SoundPack.font("textures/emoji"));
        assertFalse(SoundPack.font("font/default.json"));
        assertFalse(SoundPack.font("textures/gui/title.png"));
        assertFalse(SoundPack.font("textures"));
        assertFalse(SoundPack.font("sounds.json"));
        assertFalse(SoundPack.font("lang/en_us.json"));
    }

    @Test
    void theSoundPackStaysSoundsOnly() {
        assertTrue(SoundPack.sound("sounds.json"));
        assertTrue(SoundPack.sound("sounds/click.ogg"));
        assertFalse(SoundPack.sound("font/emoji_19.json"));
        assertFalse(SoundPack.sound("textures/emoji/19/1f600.png"));
    }
}
