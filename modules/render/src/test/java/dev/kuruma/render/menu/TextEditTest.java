package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

class TextEditTest {

    private static final class Board implements TextEdit.Clipboard {
        String value = "";

        @Override
        public String get() {
            return value;
        }

        @Override
        public void set(String value) {
            this.value = value;
        }
    }

    private final Board board = new Board();

    private TextEdit editing(String text) {
        TextEdit edit = new TextEdit(ignored -> true, 32);
        edit.text(text);
        edit.focus(true);
        return edit;
    }

    private boolean key(TextEdit edit, int key, boolean shift, boolean control) {
        return edit.key(key, shift, control, board);
    }

    @Test
    void typesAtTheCaretInTheMiddle() {
        TextEdit edit = editing("abd");
        key(edit, GLFW.GLFW_KEY_LEFT, false, false);
        edit.type('c');
        assertEquals("abcd", edit.text());
        assertEquals(3, edit.caret());
    }

    @Test
    void shiftArrowsSelectAndTypingReplacesTheSelection() {
        TextEdit edit = editing("hello");
        key(edit, GLFW.GLFW_KEY_LEFT, true, false);
        key(edit, GLFW.GLFW_KEY_LEFT, true, false);
        assertTrue(edit.hasSelection());
        assertEquals(3, edit.selectionStart());
        assertEquals(5, edit.selectionEnd());
        edit.type('p');
        assertEquals("help", edit.text());
        assertFalse(edit.hasSelection());
    }

    @Test
    void arrowWithoutShiftCollapsesTheSelectionToItsEnd() {
        TextEdit edit = editing("hello");
        key(edit, GLFW.GLFW_KEY_A, false, true);
        key(edit, GLFW.GLFW_KEY_LEFT, false, false);
        assertFalse(edit.hasSelection());
        assertEquals(0, edit.caret());
        key(edit, GLFW.GLFW_KEY_A, false, true);
        key(edit, GLFW.GLFW_KEY_RIGHT, false, false);
        assertEquals(5, edit.caret());
    }

    @Test
    void controlArrowsJumpByWords() {
        TextEdit edit = editing("one two  three");
        key(edit, GLFW.GLFW_KEY_LEFT, false, true);
        assertEquals(9, edit.caret());
        key(edit, GLFW.GLFW_KEY_LEFT, false, true);
        assertEquals(4, edit.caret());
        key(edit, GLFW.GLFW_KEY_RIGHT, false, true);
        assertEquals(9, edit.caret());
        key(edit, GLFW.GLFW_KEY_HOME, true, false);
        assertEquals(0, edit.selectionStart());
        assertEquals(9, edit.selectionEnd());
    }

    @Test
    void deleteAndBackspaceRemoveAroundTheCaretOrTheSelection() {
        TextEdit edit = editing("abcd");
        key(edit, GLFW.GLFW_KEY_HOME, false, false);
        key(edit, GLFW.GLFW_KEY_DELETE, false, false);
        assertEquals("bcd", edit.text());
        key(edit, GLFW.GLFW_KEY_END, true, false);
        key(edit, GLFW.GLFW_KEY_BACKSPACE, false, false);
        assertEquals("", edit.text());
    }

    @Test
    void clipboardCopiesCutsAndPastesWithinTheLimits() {
        TextEdit edit = new TextEdit(Character::isLetter, 6);
        edit.text("abc");
        edit.focus(true);
        key(edit, GLFW.GLFW_KEY_LEFT, true, false);
        key(edit, GLFW.GLFW_KEY_X, false, true);
        assertEquals("c", board.value);
        assertEquals("ab", edit.text());
        board.value = "x1\ny\tzwvu";
        key(edit, GLFW.GLFW_KEY_HOME, false, false);
        key(edit, GLFW.GLFW_KEY_V, false, true);
        assertEquals("xyzwab", edit.text());
        assertEquals(4, edit.caret());
        key(edit, GLFW.GLFW_KEY_A, false, true);
        key(edit, GLFW.GLFW_KEY_C, false, true);
        assertEquals("xyzwab", board.value);
    }

    @Test
    void supplementaryCharactersMoveAndDeleteAsOne() {
        TextEdit edit = editing("a😀b");
        key(edit, GLFW.GLFW_KEY_LEFT, false, false);
        key(edit, GLFW.GLFW_KEY_LEFT, false, false);
        assertEquals(1, edit.caret());
        key(edit, GLFW.GLFW_KEY_DELETE, false, false);
        assertEquals("ab", edit.text());
        edit.pressAt(2);
        edit.type("😀".codePointAt(0));
        assertEquals("ab😀", edit.text());
    }

    @Test
    void finishingKeysStopEditingAndEditsBumpTheRevision() {
        TextEdit edit = editing("a");
        int before = edit.revision();
        edit.type('b');
        assertTrue(edit.revision() > before);
        assertTrue(key(edit, GLFW.GLFW_KEY_ENTER, false, false));
        assertFalse(edit.typing());
        assertFalse(edit.type('c'));
        assertFalse(key(edit, GLFW.GLFW_KEY_LEFT, false, false));
        assertEquals("ab", edit.text());
    }
}
