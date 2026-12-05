package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

class FieldTest {

    @Test
    void pastedTextUsesTheSameLimitAndFilterAsTyping() {
        Field field = new Field(Character::isLetter, 4);
        field.focus(true);
        field.type('A');
        field.insert("\nB2ЖCDEF");
        assertEquals("ABЖC", field.text());
    }

    @Test
    void selectAllIsReplacedByTheNextEraseTypeOrPaste() {
        Field field = new Field(ignored -> true, 16);
        field.focus(true);
        field.text("potions");
        assertTrue(field.selectAll());
        assertTrue(field.selected());
        field.key(GLFW.GLFW_KEY_BACKSPACE, null, null);
        assertEquals("", field.text());
        assertFalse(field.selected());

        field.text("music");
        field.selectAll();
        field.type('w');
        assertEquals("w", field.text());

        field.text("old");
        field.selectAll();
        field.insert("new");
        assertEquals("new", field.text());

        field.text("del");
        field.selectAll();
        field.key(GLFW.GLFW_KEY_DELETE, null, null);
        assertEquals("", field.text());
    }

    @Test
    void anotherKeyOrRefocusDropsTheMark() {
        Field field = new Field(ignored -> true, 16);
        field.focus(true);
        field.text("keep");
        field.selectAll();
        field.key(GLFW.GLFW_KEY_ENTER, null, null);
        assertFalse(field.selected());
        field.key(GLFW.GLFW_KEY_BACKSPACE, null, null);
        assertEquals("kee", field.text());

        field.selectAll();
        field.focus(true);
        assertFalse(field.selected());
        field.key(GLFW.GLFW_KEY_DELETE, null, null);
        assertEquals("kee", field.text());
    }

    @Test
    void selectAllNeedsFocusAndText() {
        Field field = new Field(ignored -> true, 16);
        assertFalse(field.selectAll());
        field.focus(true);
        assertTrue(field.selectAll());
        assertFalse(field.selected());
    }

    @Test
    void insertionNeedsFocusAndKeepsSupplementaryCharactersIntact() {
        Field field = new Field(ignored -> true, 2);
        field.insert("A");
        assertEquals("", field.text());
        field.focus(true);
        field.type('B');
        field.insert("😀C");
        assertEquals("BC", field.text());
    }
}
