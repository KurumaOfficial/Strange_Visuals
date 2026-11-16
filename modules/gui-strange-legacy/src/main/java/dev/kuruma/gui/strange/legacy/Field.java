package dev.kuruma.gui.strange.legacy;

import java.util.function.IntPredicate;
import org.lwjgl.glfw.GLFW;

/**
 * A one-line text field in the style's language, for the search, a friend's name and a config's
 * name: a rounded control-coloured box, the text in the menu's font with the blinking underscore of
 * the reference's text rows, a faint placeholder while empty and the rest of a completion after the
 * text. Text is typed and erased at its end, as in the reference's text rows.
 */
final class Field {

    private final IntPredicate allowed;
    private final int maxLength;
    String text = "";
    boolean typing;

    Field(IntPredicate allowed, int maxLength) {
        this.allowed = allowed;
        this.maxLength = maxLength;
    }

    void draw(Paint paint, float x, float y, float width, float height, String placeholder, String completionRest) {
        paint.rect(x, y, width, height, 3, paint.control());
        float baseline = y + height / 2 + 2;
        paint.graphics.enableScissor((int) (x + 2), (int) y, (int) (x + width - 2), (int) (y + height));
        if (text.isEmpty() && !typing) {
            paint.text(Row.TEXT, placeholder, x + 4, baseline, Paint.alpha(paint.text(), 127));
        } else {
            // Long text scrolls so its end stays in view.
            float textWidth = Paint.width(Row.TEXT, text);
            float room = width - 12;
            float shift = Math.max(0, textWidth - room);
            paint.text(Row.TEXT, text, x + 4 - shift, baseline, paint.text());
            float end = x + 4 - shift + textWidth;
            if (completionRest != null && !completionRest.isEmpty()) {
                paint.text(Row.TEXT, completionRest, end + 0.5f, baseline, Paint.alpha(paint.text(), 100));
            }
            if (typing && System.currentTimeMillis() % 1000 < 500) {
                paint.text(Row.TEXT, "_", end + 0.5f, baseline, paint.text());
            }
        }
        paint.graphics.disableScissor();
    }

    /** A press: the field takes typing when it is inside, and leaves it otherwise. */
    boolean click(double mouseX, double mouseY, float x, float y, float width, float height) {
        typing = Row.inside(mouseX, mouseY, x, y, width, height);
        return typing;
    }

    /**
     * A key while typing: Backspace erases, Enter runs {@code enter}, Tab runs {@code complete},
     * Escape stops typing.
     */
    boolean key(int key, Runnable enter, Runnable complete) {
        if (!typing) {
            return false;
        }
        switch (key) {
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (!text.isEmpty()) {
                    text = text.substring(0, text.offsetByCodePoints(text.length(), -1));
                }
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
        return true;
    }

    boolean type(int codePoint) {
        if (!typing) {
            return false;
        }
        if (codePoint >= 32 && codePoint != 127 && allowed.test(codePoint) && text.length() < maxLength) {
            text += Character.toString(codePoint);
        }
        return true;
    }

    void clear() {
        text = "";
    }
}
