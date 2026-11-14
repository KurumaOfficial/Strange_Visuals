package dev.kuruma.themes.gui;

import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;

/**
 * Editable text buffer for string setting rows.
 *
 * <p>Owns focus, caret, selection and scrolling so {@link SettingRow} only draws the state and
 * forwards input. The buffer is deliberately separate from the setting: Enter commits it and
 * Escape discards it, so an abandoned edit never reaches the configuration file.</p>
 */
final class RowTextEditor {
    private static final long DOUBLE_CLICK_MS = 250L;

    private final StringBuilder buffer = new StringBuilder();
    private boolean focused;
    private int cursor;
    private int selectionStart = -1;
    private int selectionEnd = -1;
    private boolean dragging;
    private long lastClickAt;

    boolean focused() {
        return focused;
    }

    String text() {
        return buffer.toString();
    }

    boolean hasSelection() {
        return focused && selectionStart >= 0 && selectionEnd >= 0 && selectionStart != selectionEnd;
    }

    int selectionStart() {
        return hasSelection() ? Math.min(selectionStart, selectionEnd) : cursor;
    }

    int selectionEnd() {
        return hasSelection() ? Math.max(selectionStart, selectionEnd) : cursor;
    }

    /**
     * Starts editing at the supplied caret index.
     *
     * @param value       initial buffer
     * @param cursorIndex caret index in {@code [0, value.length()]}
     */
    void begin(String value, int cursorIndex) {
        buffer.setLength(0);
        buffer.append(value == null ? "" : value);
        focused = true;
        cursor = clamp(cursorIndex);
        clearSelection();
    }

    /**
     * Leaves editing and discards the buffer.
     */
    void cancel() {
        focused = false;
        buffer.setLength(0);
        cursor = 0;
        dragging = false;
        clearSelection();
    }

    /**
     * Replaces the buffer while keeping focus; used by the row reset icon.
     *
     * @param value replacement text
     */
    void setText(String value) {
        buffer.setLength(0);
        buffer.append(value == null ? "" : value);
        cursor = buffer.length();
        clearSelection();
    }

    /**
     * Places the caret from a click and starts a drag selection.
     *
     * @param mouseX     mouse X in GUI coordinates
     * @param fieldX     text origin
     * @param fieldWidth visible text width
     * @param size       font size
     */
    void click(double mouseX, int fieldX, int fieldWidth, int size) {
        if (!focused) {
            return;
        }
        long now = System.currentTimeMillis();
        boolean doubleClick = now - lastClickAt <= DOUBLE_CLICK_MS;
        lastClickAt = now;
        if (doubleClick) {
            selectAll();
            return;
        }
        cursor = indexAt(mouseX, fieldX, fieldWidth, size);
        clearSelection();
        dragging = true;
    }

    /**
     * Extends the selection while the primary button is held.
     *
     * @param mouseX     mouse X in GUI coordinates
     * @param fieldX     text origin
     * @param fieldWidth visible text width
     * @param size       font size
     * @return {@code true} while a drag selection is active
     */
    boolean drag(double mouseX, int fieldX, int fieldWidth, int size) {
        if (!focused || !dragging) {
            return false;
        }
        if (!hasSelection()) {
            selectionStart = cursor;
        }
        cursor = indexAt(mouseX, fieldX, fieldWidth, size);
        selectionEnd = cursor;
        if (selectionStart == selectionEnd) {
            clearSelection();
        }
        return true;
    }

    void release() {
        dragging = false;
    }

    /**
     * Inserts a typed code point at the caret.
     *
     * @param codepoint typed code point
     * @param maxLength inclusive buffer limit
     * @return {@code true} when the editor is focused and consumed the input
     */
    boolean charTyped(int codepoint, int maxLength) {
        if (!focused) {
            return false;
        }
        if (codepoint < 32 || codepoint == 127) {
            return true;
        }
        deleteSelection();
        if (buffer.length() >= maxLength) {
            return true;
        }
        buffer.insert(cursor, (char) codepoint);
        cursor++;
        return true;
    }

    /**
     * Handles navigation, deletion, selection and clipboard shortcuts while focused.
     *
     * @param event     key event
     * @param maxLength inclusive buffer limit for pasted text
     * @return {@code true} when the editor consumed the event
     */
    boolean keyPressed(KeyEvent event, int maxLength) {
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
            paste(maxLength);
            return true;
        }
        int key = event.key();
        switch (key) {
            case GLFW.GLFW_KEY_BACKSPACE -> backspace();
            case GLFW.GLFW_KEY_DELETE -> delete();
            case GLFW.GLFW_KEY_LEFT -> moveCursor(Math.max(0, cursor - 1), event.hasShiftDown());
            case GLFW.GLFW_KEY_RIGHT ->
                moveCursor(Math.min(buffer.length(), cursor + 1), event.hasShiftDown());
            case GLFW.GLFW_KEY_HOME -> moveCursor(0, event.hasShiftDown());
            case GLFW.GLFW_KEY_END -> moveCursor(buffer.length(), event.hasShiftDown());
            default -> {
                // Every other key is swallowed so it cannot reach the menu shortcuts.
            }
        }
        return true;
    }

    /**
     * Returns the horizontal offset that keeps the caret visible.
     *
     * @param size       font size
     * @param fieldWidth visible text width
     * @return text origin offset
     */
    float scrollOffset(int size, int fieldWidth) {
        float caret = KurumaFonts.width(buffer.substring(0, cursor), size);
        if (caret <= fieldWidth) {
            return 0.0f;
        }
        return caret - fieldWidth;
    }

    /**
     * Returns the caret X relative to the text origin.
     *
     * @param size       font size
     * @param fieldWidth visible text width
     * @return caret offset
     */
    float caretX(int size, int fieldWidth) {
        return widthTo(cursor, size) - scrollOffset(size, fieldWidth);
    }

    /**
     * Returns the rendered width of the first {@code index} characters.
     *
     * @param index character count
     * @param size  font size
     * @return width in GUI pixels
     */
    float widthTo(int index, int size) {
        int safe = Math.max(0, Math.min(buffer.length(), index));
        return KurumaFonts.width(buffer.substring(0, safe), size);
    }

    private void backspace() {
        if (hasSelection()) {
            deleteSelection();
        } else if (cursor > 0) {
            buffer.deleteCharAt(cursor - 1);
            cursor--;
        }
    }

    private void delete() {
        if (hasSelection()) {
            deleteSelection();
        } else if (cursor < buffer.length()) {
            buffer.deleteCharAt(cursor);
        }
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
    }

    private void selectAll() {
        if (buffer.isEmpty()) {
            clearSelection();
            return;
        }
        selectionStart = 0;
        selectionEnd = buffer.length();
        cursor = buffer.length();
    }

    private void copy() {
        if (!hasSelection()) {
            return;
        }
        Minecraft.getInstance().keyboardHandler.setClipboard(
            buffer.substring(selectionStart(), selectionEnd())
        );
    }

    private void cut() {
        if (!hasSelection()) {
            return;
        }
        copy();
        deleteSelection();
    }

    private void paste(int maxLength) {
        String clipboard = Minecraft.getInstance().keyboardHandler.getClipboard();
        if (clipboard == null || clipboard.isEmpty()) {
            return;
        }
        deleteSelection();
        for (int i = 0; i < clipboard.length() && buffer.length() < maxLength; i++) {
            char character = clipboard.charAt(i);
            if (character >= 32 && character != 127) {
                buffer.insert(cursor, character);
                cursor++;
            }
        }
    }

    private void deleteSelection() {
        if (!hasSelection()) {
            return;
        }
        int start = selectionStart();
        int end = selectionEnd();
        buffer.delete(start, end);
        cursor = start;
        clearSelection();
    }

    private void clearSelection() {
        selectionStart = -1;
        selectionEnd = -1;
    }

    private int indexAt(double mouseX, int fieldX, int fieldWidth, int size) {
        float relative = (float) mouseX - fieldX + scrollOffset(size, fieldWidth);
        int position = 0;
        while (position < buffer.length()
            && KurumaFonts.width(buffer.substring(0, position + 1), size) <= relative) {
            position++;
        }
        return position;
    }

    private int clamp(int index) {
        return Math.max(0, Math.min(buffer.length(), index));
    }
}
