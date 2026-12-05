package dev.kuruma.render.menu;

import java.util.function.IntPredicate;
import org.lwjgl.glfw.GLFW;

/**
 * A one-line text field in the style's language, for the search, a friend's name and a config's
 * name: a rounded control-coloured box, the text in the menu's font with the blinking underscore of
 * the reference's text rows, a faint placeholder while empty and the rest of a completion after the
 * text. Text is typed and erased at its end, as in the reference's text rows; Ctrl+A marks the whole
 * text, which the next erase, typed character or paste then replaces (ADR-0465).
 */
public final class Field {

    private final IntPredicate allowed;
    private final int maxLength;
    String text = "";
    boolean typing;
    boolean selected;

    public Field(IntPredicate allowed, int maxLength) {
        this.allowed = allowed;
        this.maxLength = maxLength;
    }

    public void draw(MenuPaint paint, float x, float y, float width, float height, String placeholder, String completionRest) {
        paint.rect(x, y, width, height, 3, paint.control());
        float baseline = y + height / 2 + 2;
        paint.graphics().enableScissor((int) (x + 2), (int) y, (int) (x + width - 2), (int) (y + height));
        if (text.isEmpty() && !typing) {
            paint.text(Row.TEXT, placeholder, x + 4, baseline, MenuPaint.alpha(paint.text(), 127));
        } else {
            // Long text scrolls so its end stays in view.
            float textWidth = paint.measure(Row.TEXT, text);
            float room = width - 12;
            float shift = Math.max(0, textWidth - room);
            paint.text(Row.TEXT, text, x + 4 - shift, baseline, paint.text());
            float end = x + 4 - shift + textWidth;
            if (selected) {
                paint.rect(x + 3 - shift, y + 2, textWidth + 2, height - 4, 1, MenuPaint.alpha(paint.accent(), 90));
            }
            if (completionRest != null && !completionRest.isEmpty()) {
                paint.text(Row.TEXT, completionRest, end + 0.5f, baseline, MenuPaint.alpha(paint.text(), 100));
            }
            if (typing && System.currentTimeMillis() % 1000 < 500) {
                paint.text(Row.TEXT, "_", end + 0.5f, baseline, paint.text());
            }
        }
        paint.graphics().disableScissor();
    }

    /** A press: the field takes typing when it is inside, and leaves it otherwise. */
    public boolean click(double mouseX, double mouseY, float x, float y, float width, float height) {
        typing = Row.inside(mouseX, mouseY, x, y, width, height);
        selected = false;
        return typing;
    }

    /**
     * A key while typing: Backspace erases, Enter runs {@code enter}, Tab runs {@code complete},
     * Escape stops typing.
     */
    public boolean key(int key, Runnable enter, Runnable complete) {
        if (!typing) {
            return false;
        }
        switch (key) {
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (selected) {
                    text = "";
                } else if (!text.isEmpty()) {
                    text = text.substring(0, text.offsetByCodePoints(text.length(), -1));
                }
            }
            case GLFW.GLFW_KEY_DELETE -> {
                // Without a mark Delete is not the field's: text is erased at its end only.
                if (!selected) {
                    return false;
                }
                text = "";
            }
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> {
                if (enter != null) {
                    enter.run();
                }
            }
            case GLFW.GLFW_KEY_TAB -> {
                if (complete != null) {
                    complete.run();
                }
            }
            case GLFW.GLFW_KEY_ESCAPE -> typing = false;
            default -> {
                return false;
            }
        }
        selected = false;
        return true;
    }

    /** Ctrl+A while typing: marks the whole text; returns whether the field took the key. */
    public boolean selectAll() {
        if (!typing) {
            return false;
        }
        selected = !text.isEmpty();
        return true;
    }

    public boolean type(int codePoint) {
        if (!typing) {
            return false;
        }
        if (selected && accepts(codePoint)) {
            text = "";
            selected = false;
        }
        if (accepts(codePoint) && text.length() + Character.charCount(codePoint) <= maxLength) {
            text += Character.toString(codePoint);
        }
        return true;
    }

    /** Inserts clipboard text using the same character and size limits as typing. */
    public void insert(String value) {
        if (!typing) {
            return;
        }
        StringBuilder result = new StringBuilder(selected ? "" : text);
        selected = false;
        for (int index = 0; index < value.length() && result.length() < maxLength;) {
            int codePoint = value.codePointAt(index);
            int units = Character.charCount(codePoint);
            if (accepts(codePoint) && result.length() + units <= maxLength) {
                result.appendCodePoint(codePoint);
            }
            index += units;
        }
        text = result.toString();
    }

    private boolean accepts(int codePoint) {
        return codePoint >= 32 && codePoint != 127 && allowed.test(codePoint);
    }

    public void clear() {
        text = "";
        selected = false;
    }
    public String text() {
        return text;
    }

    public void text(String value) {
        text = value;
        selected = false;
    }

    public boolean selected() {
        return selected;
    }

    public boolean typing() {
        return typing;
    }

    public void focus(boolean focused) {
        typing = focused;
        selected = false;
    }
}
