package dev.kuruma.themes.gui;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;

import java.util.Locale;

/**
 * Text state for the color window's eight-digit ARGB field.
 *
 * <p>The editor owns the input buffer, cursor and cached display string. It deliberately does not
 * support a selection range: the Soup field has one, but selection is not needed for the default
 * visual and is tracked separately when parity work continues.</p>
 */
final class ColorHexEditor {
    private static final int HEX_DIGITS = 8;

    private final String label;
    private final StringBuilder input = new StringBuilder(HEX_DIGITS);

    private boolean focused;
    private int cursor;
    private float cursorWidth;
    private boolean cursorWidthDirty = true;
    private int lastColor = Integer.MIN_VALUE;
    private String display = "";

    ColorHexEditor(LocalizationService localization) {
        this.label = localization.get("gui.color.hex");
    }

    String label() {
        return label;
    }

    String display() {
        return display;
    }

    boolean isFocused() {
        return focused;
    }

    float cursorWidth() {
        if (cursorWidthDirty) {
            cursorWidth = KurumaFonts.width(
                "#" + input.substring(0, cursor),
                ColorPickerGeometry.FONT_SIZE
            );
            cursorWidthDirty = false;
        }
        return cursorWidth;
    }

    /**
     * Returns the current input buffer.
     *
     * @return eight-digit hex buffer while focused, otherwise the last buffer
     */
    String text() {
        return input.toString();
    }

    /**
     * Updates the unfocused display from the current ARGB value.
     *
     * @param argb current color
     */
    void sync(int argb) {
        if (focused || argb == lastColor) {
            return;
        }
        lastColor = argb;
        display = format(argb);
    }

    /**
     * Starts editing at the supplied cursor position.
     *
     * @param argb        current color used to seed the buffer on first focus
     * @param cursorIndex initial cursor index in {@code [0, 8]}
     */
    void begin(int argb, int cursorIndex) {
        if (!focused) {
            input.setLength(0);
            appendHex(input, argb);
            focused = true;
        }
        cursor = Math.max(0, Math.min(input.length(), cursorIndex));
        refreshFocusedDisplay();
    }

    /**
     * Leaves editing and restores the display from the current color.
     *
     * @param argb current color
     */
    void end(int argb) {
        if (!focused) {
            return;
        }
        focused = false;
        lastColor = argb;
        display = format(argb);
    }

    /**
     * Parses the buffer without throwing.
     *
     * @return unsigned ARGB value, or {@code -1} when the buffer is incomplete or invalid
     */
    long apply() {
        if (input.length() != HEX_DIGITS) {
            return -1;
        }
        int value = 0;
        for (int i = 0; i < input.length(); i++) {
            int digit = hexDigit(input.charAt(i));
            if (digit < 0) {
                return -1;
            }
            value = (value << 4) | digit;
        }
        return value & 0xFFFFFFFFL;
    }

    /**
     * Inserts a typed hexadecimal character.
     *
     * @param codepoint typed code point
     * @return {@code true} when the editor is focused and consumed the input
     */
    boolean charTyped(int codepoint) {
        if (!focused) {
            return false;
        }
        int digit = hexDigit((char) codepoint);
        if (digit < 0 || input.length() >= HEX_DIGITS) {
            return true;
        }
        input.insert(cursor, Character.toUpperCase((char) codepoint));
        cursor++;
        refreshFocusedDisplay();
        return true;
    }

    /**
     * Handles navigation, deletion and paste while focused.
     *
     * @param event key event
     * @return {@code true} when the editor consumed the event
     */
    boolean keyPressed(KeyEvent event) {
        if (!focused) {
            return false;
        }
        int key = event.key();
        if (key == GLFW.GLFW_KEY_BACKSPACE) {
            if (cursor > 0) {
                input.deleteCharAt(cursor - 1);
                cursor--;
                refreshFocusedDisplay();
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_LEFT) {
            if (cursor > 0) {
                cursor--;
                refreshFocusedDisplay();
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_RIGHT) {
            if (cursor < input.length()) {
                cursor++;
                refreshFocusedDisplay();
            }
            return true;
        }
        if (event.isPaste()) {
            paste();
            return true;
        }
        return false;
    }

    private void paste() {
        String clipboard = Minecraft.getInstance().keyboardHandler.getClipboard();
        if (clipboard == null || clipboard.isEmpty()) {
            return;
        }
        for (int i = 0; i < clipboard.length() && input.length() < HEX_DIGITS; i++) {
            char character = clipboard.charAt(i);
            if (hexDigit(character) >= 0) {
                input.insert(cursor, Character.toUpperCase(character));
                cursor++;
            }
        }
        refreshFocusedDisplay();
    }

    private void refreshFocusedDisplay() {
        display = "#" + input;
        cursorWidthDirty = true;
    }

    private static String format(int argb) {
        return String.format(Locale.ROOT, "#%08X", argb);
    }

    private static void appendHex(StringBuilder output, int argb) {
        for (int shift = 28; shift >= 0; shift -= 4) {
            output.append(Character.toUpperCase(Character.forDigit((argb >>> shift) & 0xF, 16)));
        }
    }

    private static int hexDigit(char character) {
        if (character >= '0' && character <= '9') {
            return character - '0';
        }
        if (character >= 'A' && character <= 'F') {
            return character - 'A' + 10;
        }
        if (character >= 'a' && character <= 'f') {
            return character - 'a' + 10;
        }
        return -1;
    }
}
