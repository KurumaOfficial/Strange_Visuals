package dev.kuruma.render.menu;

import java.util.function.IntPredicate;
import org.lwjgl.glfw.GLFW;

/**
 * One line of editable text with a caret anywhere in it and a selection: arrows move the caret
 * (with Control by words, with Shift extending the selection), Home and End jump to the ends,
 * Backspace and Delete remove a character or the selection, Control with A, C, V and X select
 * everything and use the clipboard. Typing replaces the selection. Enter, Tab and Escape stop
 * editing.
 *
 * <p>Positions are UTF-16 indices that never split a supplementary character; the length limit
 * counts UTF-16 units, like {@link Field}. Every change of the text or the caret bumps
 * {@link #revision()}, so a caret drawn over the text can restart its blink.
 */
final class TextEdit {

    /** The system clipboard, or a stand-in in tests. */
    interface Clipboard {
        String get();

        void set(String value);
    }

    private final IntPredicate allowed;
    private final int maxLength;
    private String text = "";
    private int caret;
    /** The other end of the selection, or -1 when nothing is selected. */
    private int anchor = -1;
    private boolean typing;
    private int revision;

    TextEdit(IntPredicate allowed, int maxLength) {
        this.allowed = allowed;
        this.maxLength = maxLength;
    }

    String text() {
        return text;
    }

    /** Replaces the text; the caret goes to its end and the selection is dropped. */
    void text(String value) {
        text = value.length() > maxLength ? value.substring(0, cutPoint(value, maxLength)) : value;
        caret = text.length();
        anchor = -1;
        revision++;
    }

    boolean typing() {
        return typing;
    }

    /** Starts editing with the caret at the end, or stops editing. */
    void focus(boolean focused) {
        if (focused && !typing) {
            caret = text.length();
            revision++;
        }
        typing = focused;
        anchor = -1;
    }

    /** Starts editing with the caret at {@code index}, as a press on the text does. */
    void pressAt(int index) {
        typing = true;
        caret = boundary(Math.clamp(index, 0, text.length()));
        anchor = -1;
        revision++;
    }

    int caret() {
        return caret;
    }

    boolean hasSelection() {
        return anchor >= 0 && anchor != caret;
    }

    int selectionStart() {
        return hasSelection() ? Math.min(anchor, caret) : caret;
    }

    int selectionEnd() {
        return hasSelection() ? Math.max(anchor, caret) : caret;
    }

    /** Grows with every change of the text or the caret. */
    int revision() {
        return revision;
    }

    /** A typed character; returns whether editing took it. */
    boolean type(int codePoint) {
        if (!typing || Character.isISOControl(codePoint)) {
            return false;
        }
        if (!allowed.test(codePoint)) {
            return true;
        }
        int units = Character.charCount(codePoint);
        int room = maxLength - text.length() + (selectionEnd() - selectionStart());
        if (units > room) {
            return true;
        }
        deleteSelection();
        text = text.substring(0, caret) + Character.toString(codePoint) + text.substring(caret);
        caret += units;
        revision++;
        return true;
    }

    /** A pressed key; returns whether editing took it. */
    boolean key(int key, boolean shift, boolean control, Clipboard clipboard) {
        if (!typing) {
            return false;
        }
        if (control) {
            switch (key) {
                case GLFW.GLFW_KEY_A -> {
                    anchor = 0;
                    caret = text.length();
                    revision++;
                    return true;
                }
                case GLFW.GLFW_KEY_C -> {
                    copy(clipboard);
                    return true;
                }
                case GLFW.GLFW_KEY_V -> {
                    paste(clipboard.get());
                    return true;
                }
                case GLFW.GLFW_KEY_X -> {
                    if (hasSelection()) {
                        copy(clipboard);
                        deleteSelection();
                        revision++;
                    }
                    return true;
                }
                default -> {
                }
            }
        }
        switch (key) {
            case GLFW.GLFW_KEY_ESCAPE, GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER, GLFW.GLFW_KEY_TAB -> {
                typing = false;
                anchor = -1;
            }
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (!deleteSelection() && caret > 0) {
                    int from = text.offsetByCodePoints(caret, -1);
                    text = text.substring(0, from) + text.substring(caret);
                    caret = from;
                }
                revision++;
            }
            case GLFW.GLFW_KEY_DELETE -> {
                if (!deleteSelection() && caret < text.length()) {
                    text = text.substring(0, caret) + text.substring(text.offsetByCodePoints(caret, 1));
                }
                revision++;
            }
            case GLFW.GLFW_KEY_LEFT -> move(!shift && hasSelection() ? selectionStart()
                : control ? wordBefore() : step(-1), shift);
            case GLFW.GLFW_KEY_RIGHT -> move(!shift && hasSelection() ? selectionEnd()
                : control ? wordAfter() : step(1), shift);
            case GLFW.GLFW_KEY_HOME -> move(0, shift);
            case GLFW.GLFW_KEY_END -> move(text.length(), shift);
            default -> {
                return false;
            }
        }
        return true;
    }

    /** Inserts text at the caret, over the selection, keeping only what typing would accept. */
    void paste(String value) {
        if (!typing || value == null || value.isEmpty()) {
            return;
        }
        deleteSelection();
        StringBuilder accepted = new StringBuilder();
        int room = maxLength - text.length();
        for (int index = 0; index < value.length(); ) {
            int codePoint = value.codePointAt(index);
            index += Character.charCount(codePoint);
            if (codePoint == '\r' || codePoint == '\n' || codePoint == '\t' || Character.isISOControl(codePoint)
                || !allowed.test(codePoint)) {
                continue;
            }
            int units = Character.charCount(codePoint);
            if (accepted.length() + units > room) {
                break;
            }
            accepted.appendCodePoint(codePoint);
        }
        text = text.substring(0, caret) + accepted + text.substring(caret);
        caret += accepted.length();
        revision++;
    }

    void clear() {
        text("");
    }

    private void copy(Clipboard clipboard) {
        if (hasSelection()) {
            clipboard.set(text.substring(selectionStart(), selectionEnd()));
        }
    }

    /** Moves the caret to {@code target}; with Shift the selection follows it, without it is dropped. */
    private void move(int target, boolean shift) {
        if (shift) {
            if (!hasSelection()) {
                anchor = caret;
            }
        } else {
            anchor = -1;
        }
        caret = target;
        revision++;
    }

    private boolean deleteSelection() {
        if (!hasSelection()) {
            anchor = -1;
            return false;
        }
        int from = selectionStart();
        text = text.substring(0, from) + text.substring(selectionEnd());
        caret = from;
        anchor = -1;
        return true;
    }

    private int step(int direction) {
        if (direction < 0) {
            return caret == 0 ? 0 : text.offsetByCodePoints(caret, -1);
        }
        return caret == text.length() ? caret : text.offsetByCodePoints(caret, 1);
    }

    /** The start of the word before the caret, skipping the spaces right before it. */
    private int wordBefore() {
        int index = caret;
        while (index > 0 && Character.isWhitespace(text.codePointBefore(index))) {
            index = text.offsetByCodePoints(index, -1);
        }
        while (index > 0 && !Character.isWhitespace(text.codePointBefore(index))) {
            index = text.offsetByCodePoints(index, -1);
        }
        return index;
    }

    /** The start of the next word: past the rest of this word and the spaces after it. */
    private int wordAfter() {
        int index = caret;
        while (index < text.length() && !Character.isWhitespace(text.codePointAt(index))) {
            index = text.offsetByCodePoints(index, 1);
        }
        while (index < text.length() && Character.isWhitespace(text.codePointAt(index))) {
            index = text.offsetByCodePoints(index, 1);
        }
        return index;
    }

    /** {@code index}, moved back off the second half of a surrogate pair. */
    private int boundary(int index) {
        return index > 0 && index < text.length() && Character.isLowSurrogate(text.charAt(index))
            && Character.isHighSurrogate(text.charAt(index - 1)) ? index - 1 : index;
    }

    private static int cutPoint(String value, int units) {
        return units > 0 && Character.isHighSurrogate(value.charAt(units - 1)) ? units - 1 : units;
    }
}
