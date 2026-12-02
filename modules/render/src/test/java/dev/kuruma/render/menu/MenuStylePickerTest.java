package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

/** Ctrl+Left/Right walks through every installed style; the pair has its own chord (ADR-0286). */
final class MenuStylePickerTest {

    private static final List<String> STYLES = List.of("style1", "style2", "style2_new", "style3", "style4");

    @Test
    void walkingForwardVisitsEveryStyleAndComesBack() {
        List<String> seen = new ArrayList<>();
        String at = "style1";
        for (int i = 0; i < STYLES.size(); i++) {
            seen.add(at);
            at = MenuStylePicker.neighbour(STYLES, at, 1);
        }
        assertEquals(STYLES, seen);
        assertEquals("style1", at);
    }

    @Test
    void walkingFromEitherLayoutOfThePairLeavesThePair() {
        assertEquals("style3", MenuStylePicker.neighbour(STYLES, "style2_new", 1));
        assertEquals("style1", MenuStylePicker.neighbour(STYLES, "style2", -1));
    }

    @Test
    void oneStyleHasNowhereToGo() {
        assertNull(MenuStylePicker.neighbour(List.of("style1"), "style1", 1));
    }

    @Test
    void chordsAreSeparated() {
        assertEquals(1, MenuStylePicker.walkDirection(GLFW.GLFW_KEY_RIGHT, true, false));
        assertEquals(-1, MenuStylePicker.walkDirection(GLFW.GLFW_KEY_LEFT, true, false));
        assertEquals(0, MenuStylePicker.walkDirection(GLFW.GLFW_KEY_RIGHT, true, true));
        assertEquals(0, MenuStylePicker.walkDirection(GLFW.GLFW_KEY_RIGHT, false, false));
        assertEquals(0, MenuStylePicker.walkDirection(GLFW.GLFW_KEY_UP, true, false));
    }
}
