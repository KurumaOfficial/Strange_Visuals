package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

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
