package dev.kuruma.themes.gui;

import dev.kuruma.render.text.KurumaFonts;

/**
 * Small editable text model shared by the menu text fields.
 *
 * <p>It owns the value, caret and focus state but performs no drawing, so the same model can be
 * reused by the config and friend panels without duplicating cursor math.</p>
 */
final class TextInputModel {
    private String value = "";
    private int cursor;
    private boolean typing;
    private int version;

    String value() {
        return value;
    }

    int version() {
        return version;
    }

    int cursor() {
        return cursor;
    }

    boolean typing() {
        return typing;
    }

    void focus() {
        typing = true;
        cursor = value.length();
    }

    void blur() {
        typing = false;
    }

    void clear() {
        value = "";
        cursor = 0;
        version++;
    }

    void setValue(String text) {
        value = text == null ? "" : text;
        cursor = value.length();
        version++;
    }

    void insert(int codepoint) {
        if (codepoint < 32 || cursor < 0 || cursor > value.length()) {
            return;
        }
        value = value.substring(0, cursor) + (char) codepoint + value.substring(cursor);
        cursor++;
        version++;
    }

    void backspace() {
        if (cursor > 0) {
            value = value.substring(0, cursor - 1) + value.substring(cursor);
            cursor--;
            version++;
        }
    }

    void delete() {
        if (cursor < value.length()) {
            value = value.substring(0, cursor) + value.substring(cursor + 1);
            version++;
        }
    }

    void left() {
        if (cursor > 0) {
            cursor--;
        }
    }

    void right() {
        if (cursor < value.length()) {
            cursor++;
        }
    }

    void home() {
        cursor = 0;
    }

    void end() {
        cursor = value.length();
    }

    /**
     * Places the caret at the closest character boundary.
     *
     * @param mouseX    mouse X in GUI coordinates
     * @param fieldX    field text origin
     * @param fieldWidth visible text width
     * @param size      font size
     */
    void click(double mouseX, int fieldX, int fieldWidth, int size) {
        typing = true;
        float offset = scrollOffset(size, fieldWidth);
        float relative = (float) mouseX - fieldX + offset;
        int position = 0;
        while (position < value.length()) {
            if (KurumaFonts.width(value.substring(0, position + 1), size) > relative) {
                break;
            }
            position++;
        }
        cursor = position;
    }

    /**
     * Returns the horizontal text offset that keeps the caret visible.
     *
     * @param size      font size
     * @param fieldWidth visible text width
     * @return text origin offset
     */
    float scrollOffset(int size, int fieldWidth) {
        float caret = KurumaFonts.width(value.substring(0, cursor), size);
        if (caret <= fieldWidth) {
            return 0.0f;
        }
        return caret - fieldWidth;
    }

    float caretX(int size, int fieldWidth) {
        return KurumaFonts.width(value.substring(0, cursor), size) - scrollOffset(size, fieldWidth);
    }
}
