package dev.kuruma.themes.gui;

import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import net.minecraft.client.input.KeyEvent;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ColorHexEditorTest {
    private static final LocalizationService LOCALIZATION = new LocalizationService() {
        @Override
        public KurumaLocale locale() {
            return KurumaLocale.EN_US;
        }

        @Override
        public void setLocale(KurumaLocale locale) {
        }

        @Override
        public String get(String key, Object... args) {
            return key;
        }

        @Override
        public String get(KurumaLocale locale, String key, Object... args) {
            return key;
        }

        @Override
        public boolean hasTranslation(String key) {
            return false;
        }
    };

    @Test
    void displaysEightDigitArgb() {
        ColorHexEditor editor = new ColorHexEditor(LOCALIZATION);
        editor.sync(0xFF112233);
        assertEquals("#FF112233", editor.display());
        assertEquals("gui.color.hex", editor.label());
    }

    @Test
    void parsesOnlyCompleteValidBuffers() {
        ColorHexEditor editor = new ColorHexEditor(LOCALIZATION);
        editor.begin(0xFF112233, 8);
        assertTrue(editor.isFocused());
        assertEquals(0xFF112233L, editor.apply());

        assertTrue(editor.keyPressed(new KeyEvent(GLFW.GLFW_KEY_BACKSPACE, 0, 0)));
        assertEquals(-1L, editor.apply());
    }

    @Test
    void insertsAndDeletesAtCursor() {
        ColorHexEditor editor = new ColorHexEditor(LOCALIZATION);
        editor.begin(0xFF112233, 8);
        editor.keyPressed(new KeyEvent(GLFW.GLFW_KEY_LEFT, 0, 0));
        editor.keyPressed(new KeyEvent(GLFW.GLFW_KEY_BACKSPACE, 0, 0));
        assertTrue(editor.charTyped('a'));

        assertEquals(0xFF1122A3L, editor.apply());
        assertEquals("#FF1122A3", editor.display());
    }

    @Test
    void focusedEditorKeepsUserBufferOnExternalSync() {
        ColorHexEditor editor = new ColorHexEditor(LOCALIZATION);
        editor.begin(0xFF112233, 8);
        editor.keyPressed(new KeyEvent(GLFW.GLFW_KEY_BACKSPACE, 0, 0));
        editor.sync(0xFF445566);
        assertEquals("#FF11223", editor.display());

        editor.end(0xFF445566);
        assertFalse(editor.isFocused());
        assertEquals("#FF445566", editor.display());
    }

    @Test
    void shiftNavigationSelectsAndTypingReplacesTheSelection() {
        ColorHexEditor editor = new ColorHexEditor(LOCALIZATION);
        editor.begin(0xFF112233, 0);
        editor.keyPressed(new KeyEvent(GLFW.GLFW_KEY_RIGHT, 0, GLFW.GLFW_MOD_SHIFT));
        editor.keyPressed(new KeyEvent(GLFW.GLFW_KEY_RIGHT, 0, GLFW.GLFW_MOD_SHIFT));

        assertTrue(editor.hasSelection());
        assertEquals(0, editor.selectionStart());
        assertEquals(2, editor.selectionEnd());

        editor.charTyped('a');
        assertFalse(editor.hasSelection());
        assertEquals("#A112233", editor.display());
        assertEquals(-1L, editor.apply());
    }

    @Test
    void controlASelectsAllAndBackspaceDeletesIt() {
        ColorHexEditor editor = new ColorHexEditor(LOCALIZATION);
        editor.begin(0xFF112233, 8);
        editor.keyPressed(new KeyEvent(GLFW.GLFW_KEY_A, 0, GLFW.GLFW_MOD_CONTROL));

        assertTrue(editor.hasSelection());
        assertEquals(0, editor.selectionStart());
        assertEquals(8, editor.selectionEnd());

        editor.keyPressed(new KeyEvent(GLFW.GLFW_KEY_BACKSPACE, 0, 0));
        assertFalse(editor.hasSelection());
        assertEquals("#", editor.display());
        assertEquals(-1L, editor.apply());
    }

    @Test
    void shiftHomeSelectsBackToStart() {
        ColorHexEditor editor = new ColorHexEditor(LOCALIZATION);
        editor.begin(0xFF112233, 8);
        editor.keyPressed(new KeyEvent(GLFW.GLFW_KEY_HOME, 0, GLFW.GLFW_MOD_SHIFT));

        assertTrue(editor.hasSelection());
        assertEquals(0, editor.selectionStart());
        assertEquals(8, editor.selectionEnd());
    }

    @Test
    void rejectsNonHexCharacters() {
        ColorHexEditor editor = new ColorHexEditor(LOCALIZATION);
        editor.begin(0xFF112233, 8);
        assertTrue(editor.charTyped('Z'));
        assertEquals("#FF112233", editor.display());
    }
}
