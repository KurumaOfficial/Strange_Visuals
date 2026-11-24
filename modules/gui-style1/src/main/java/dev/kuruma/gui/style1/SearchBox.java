package dev.kuruma.gui.style1;

import dev.kuruma.render.GuiTexture;
import java.util.function.Function;
import org.lwjgl.glfw.GLFW;

/**
 * The search field in the menu header: a 17-unit button that widens to 78 while typing, with the
 * rest of the first matching name suggested after the caret and completed by Tab.
 */
final class SearchBox {

    static final float COLLAPSED = 17;
    static final float EXPANDED = 78;
    private static final float HEIGHT = 17;
    private static final float ICON = 7;
    private static final float TEXT_SIZE = 12;
    private static final long DOUBLE_CLICK_MS = 250;
    private static final GuiTexture ICON_TEXTURE = GuiTexture.classpath("/assets/kuruma/textures/gui/icons/search.png");

    private final Motion hover = Motion.decelerate(200, 0.15f);
    private final Motion selected = Motion.decelerate(200, 1);
    float x;
    float y;
    private float width = COLLAPSED;
    boolean typing;
    String text = "";
    private int cursor;
    private long lastClick;

    SearchBox() {
        hover.direction(false);
        selected.direction(false);
    }

    /** How far the field has widened, 0..1; the header title moves along with it. */
    float progress() {
        return (width - COLLAPSED) / (EXPANDED - COLLAPSED);
    }

    boolean hit(double mouseX, double mouseY) {
        return Ui.inside(mouseX, mouseY, x, y, width, HEIGHT);
    }

    /**
     * @param searching whether the menu shows search results
     * @param completion the full name the current text completes to, or {@code null}
     */
    void render(Ui ui, boolean searching, String completion) {
        width = Smooth.approach(width, typing ? EXPANDED : COLLAPSED, ui.frameTicks, 2);
        hover.direction(ui.hovered(x, y, width, HEIGHT));
        selected.direction(searching);
        ui.pushScale(x + width / 2, y + HEIGHT / 2, 1 + hover.value());
        float select = selected.value();
        ui.box(x, y, width, HEIGHT, 3, 2, 1, Style1Colors.guiRect(0.5f), Style1Colors.mix(Style1Colors.outline(), ui.accent, select));
        float progress = progress();
        float iconX = width < EXPANDED - 1
            ? lerp(progress, x + (COLLAPSED - ICON) / 2, x + width - ICON - 5)
            : x + width - ICON - 5;
        ui.sprite(ICON_TEXTURE, iconX, y + (HEIGHT - ICON) / 2, ICON, ICON, Style1Colors.mix(Style1Colors.text(), ui.accent, select));
        float textAlpha = Math.clamp((progress - 0.2f) / 0.6f, 0, 1);
        if (textAlpha > 0.01f) {
            ui.clip(x + 1, y, width - ICON - 8, HEIGHT);
            if (typing && !text.isEmpty() && completion != null) {
                int hint = (int) (textAlpha * 0x77) << 24 | 0x777777;
                ui.regularText(TEXT_SIZE, completion.substring(text.length()), x + 4 + Ui.width(TEXT_SIZE, text),
                    y + HEIGHT / 2 - 1, hint);
            }
            ui.text(TEXT_SIZE, text, x + 4, y + HEIGHT / 2 - 1, Style1Colors.description());
            ui.unclip();
            if (typing && textAlpha > 0.5f && System.currentTimeMillis() % 1000 < 500) {
                float caret = Ui.width(TEXT_SIZE, text.substring(0, cursor));
                ui.fill(x + 4 + caret, y + HEIGHT / 2 - 3.5f, 0.5f, 7, 0, (int) (textAlpha * 255) << 24 | 0xFFFFFF);
            }
        }
        ui.pop();
    }

    private static float lerp(float t, float from, float to) {
        return from + (to - from) * t;
    }

    /**
     * A click on the field starts typing, or places the caret when it already types; a double
     * click puts the caret at the end. Any other click stops typing.
     *
     * @return whether the click was on the field
     */
    boolean click(double mouseX, double mouseY) {
        if (hit(mouseX, mouseY)) {
            long now = System.currentTimeMillis();
            if (typing && now - lastClick < DOUBLE_CLICK_MS) {
                cursor = text.length();
            } else {
                boolean wasTyping = typing;
                typing = true;
                lastClick = now;
                if (wasTyping && width > EXPANDED - 5) {
                    cursor = indexAt(mouseX);
                } else {
                    text = "";
                    cursor = 0;
                }
            }
            return true;
        }
        typing = false;
        return false;
    }

    private int indexAt(double mouseX) {
        float relative = (float) (mouseX - x - 4);
        int index = 0;
        while (index < text.length() && Ui.width(TEXT_SIZE, text.substring(0, index + 1)) <= relative) {
            index++;
        }
        return index;
    }

    /** Starts typing from an empty field, as Ctrl+F does. */
    void focus() {
        typing = true;
        text = "";
        cursor = 0;
    }

    /** @return whether the character was taken */
    boolean type(int codePoint) {
        if (!typing || Ui.width(TEXT_SIZE, text) >= EXPANDED - ICON - 12) {
            return false;
        }
        if ((codePoint == '/' || codePoint == '.') && text.isEmpty()) {
            return true;
        }
        String typed = new String(Character.toChars(codePoint));
        text = text.substring(0, cursor) + typed + text.substring(cursor);
        cursor += typed.length();
        return true;
    }

    /**
     * @param complete the full name the text completes to, or {@code null}
     * @return whether the key was taken
     */
    boolean key(int key, Function<String, String> complete) {
        if (!typing) {
            return false;
        }
        switch (key) {
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (cursor > 0) {
                    int start = text.offsetByCodePoints(cursor, -1);
                    text = text.substring(0, start) + text.substring(cursor);
                    cursor = start;
                }
            }
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> typing = false;
            case GLFW.GLFW_KEY_LEFT -> cursor = cursor > 0 ? text.offsetByCodePoints(cursor, -1) : 0;
            case GLFW.GLFW_KEY_RIGHT -> cursor = cursor < text.length() ? text.offsetByCodePoints(cursor, 1) : cursor;
            case GLFW.GLFW_KEY_TAB -> {
                String completion = text.isEmpty() ? null : complete.apply(text);
                if (completion != null) {
                    text = completion;
                    cursor = text.length();
                }
            }
            default -> {
                return false;
            }
        }
        return true;
    }
}
