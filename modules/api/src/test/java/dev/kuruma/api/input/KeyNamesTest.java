package dev.kuruma.api.input;

import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KeyNamesTest {
    @Test
    void formatsSoupStyleNames() {
        assertEquals("A", KeyNames.name(GLFW.GLFW_KEY_A));
        assertEquals("P", KeyNames.name(GLFW.GLFW_KEY_P));
        assertEquals("0", KeyNames.name(GLFW.GLFW_KEY_0));
        assertEquals("ESCAPE", KeyNames.name(GLFW.GLFW_KEY_ESCAPE));
        assertEquals("LEFT SHIFT", KeyNames.name(GLFW.GLFW_KEY_LEFT_SHIFT));
    }

    @Test
    void formatsMouseButtonsLikeSoup() {
        assertEquals("MOUSE LEFT", KeyNames.name(0));
        assertEquals("MOUSE RIGHT", KeyNames.name(1));
        assertEquals("MOUSE MIDDLE", KeyNames.name(2));
    }

    @Test
    void unboundUsesSoupPlaceholder() {
        assertEquals("N/A", KeyNames.name(-1));
        assertEquals("N/A", KeyNames.name(-42));
    }
}
