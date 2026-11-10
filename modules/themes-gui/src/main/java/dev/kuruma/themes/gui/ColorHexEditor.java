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
 * <p>The editor owns the input buffer, cursor, selection range and cached display string. Selection
 * follows Soup's text component: drag, Shift+arrows, Home/End, Ctrl+A, Ctrl+C/X/V and Delete.</p>
 */
final class ColorHexEditor {
    private static final int HEX_DIGITS = 8;

    private final String label;
    private final StringBuilder input = new StringBuilder(HEX_DIGITS);

    private boolean focused;
    private int cursor;
    private int selectionStart = -1;
    private int selectionEnd = -1;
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

    boolean hasSelection() {
        return focused && selectionStart >= 0 && selectionEnd >= 0
            && selectionStart != selectionEnd;
    }

    int selectionStart() {
        return hasSelection() ? Math.min(selectionStart, selectionEnd) : cursor;
    }

    int selectionEnd() {
        return hasSelection() ? Math.max(selectionStart, selectionEnd) : cursor;
    }

    float selectionStartWidth() {
        return textWidthTo(selectionStart());
    }

    float selectionEndWidth() {
        return textWidthTo(selectionEnd());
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
        clearSelection();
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
        clearSelection();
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
        if (digit < 0) {
            return true;
        }
        deleteSelection();
        if (input.length() >= HEX_DIGITS) {
            return true;
        }
        input.insert(cursor, Character.toUpperCase((char) codepoint));
        cursor++;
        refreshFocusedDisplay();
        return true;
    }

    /**
     * Handles selection, navigation, deletion and clipboard shortcuts while focused.
     *
     * @param event key event
     * @return {@code true} when the editor consumed the event
     */
    boolean keyPressed(KeyEvent event) {
        if (!focused) {
            return false;
        }
        if (event.isSelectAll()) {
            selectAll();
            return true;
        }
        if (event.isCopy()) {
            copy();
            return true;
        }
        if (event.isCut()) {
            cut();
            return true;
        }
        if (event.isPaste()) {
            paste();
            return true;
        }
        int key = event.key();
        if (key == GLFW.GLFW_KEY_BACKSPACE) {
            if (hasSelection()) {
                deleteSelection();
            } else if (cursor > 0) {
                input.deleteCharAt(cursor - 1);
                cursor--;
                refreshFocusedDisplay();
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_DELETE) {
            if (hasSelection()) {
                deleteSelection();
            } else if (cursor < input.length()) {
                input.deleteCharAt(cursor);
                refreshFocusedDisplay();
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_LEFT) {
            moveCursor(Math.max(0, cursor - 1), event.hasShiftDown());
            return true;
        }
        if (key == GLFW.GLFW_KEY_RIGHT) {
            moveCursor(Math.min(input.length(), cursor + 1), event.hasShiftDown());
            return true;
        }
        if (key == GLFW.GLFW_KEY_HOME) {
            moveCursor(0, event.hasShiftDown());
            return true;
        }
        if (key == GLFW.GLFW_KEY_END) {
            moveCursor(input.length(), event.hasShiftDown());
            return true;
        }
        return false;
    }

    /**
     * Extends the current selection to the supplied cursor index.
     *
     * @param index target index in {@code [0, length]}
     */
    void extendSelectionTo(int index) {
        if (!focused) {
            return;
        }
        if (!hasSelection()) {
            selectionStart = cursor;
        }
        cursor = Math.max(0, Math.min(input.length(), index));
        selectionEnd = cursor;
        if (selectionStart == selectionEnd) {
            clearSelection();
        }
        refreshFocusedDisplay();
    }

    void selectAll() {
        if (!focused) {
            return;
        }
        selectionStart = 0;
        selectionEnd = input.length();
        cursor = input.length();
        refreshFocusedDisplay();
    }

    private void moveCursor(int target, boolean extend) {
        if (!extend) {
            clearSelection();
        } else if (!hasSelection()) {
            selectionStart = cursor;
        }
        cursor = target;
        if (extend) {
            selectionEnd = cursor;
            if (selectionStart == selectionEnd) {
                clearSelection();
            }
        }
        refreshFocusedDisplay();
    }

    private void copy() {
        if (!hasSelection()) {
            return;
        }
        Minecraft.getInstance().keyboardHandler.setClipboard(
            input.substring(selectionStart(), selectionEnd())
        );
    }

    private void cut() {
        if (!hasSelection()) {
            return;
        }
        copy();
        deleteSelection();
    }

    private void deleteSelection() {
        if (!hasSelection()) {
            return;
        }
        int start = selectionStart();
        int end = selectionEnd();
        input.delete(start, end);
        cursor = start;
        clearSelection();
        refreshFocusedDisplay();
    }

    private void clearSelection() {
        selectionStart = -1;
        selectionEnd = -1;
    }

    private float textWidthTo(int index) {
        return KurumaFonts.width(
            "#" + input.substring(0, Math.max(0, Math.min(input.length(), index))),
            ColorPickerGeometry.FONT_SIZE
        );
    }

    private void paste() {
        String clipboard = Minecraft.getInstance().keyboardHandler.getClipboard();
        if (clipboard == null || clipboard.isEmpty()) {
            return;
        }
        deleteSelection();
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
