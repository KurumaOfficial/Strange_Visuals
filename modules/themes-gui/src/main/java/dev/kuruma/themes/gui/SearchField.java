package dev.kuruma.themes.gui;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

/**
 * Collapsible Theme 1 search field.
 *
 * <p>The collapsed icon expands to {@value #EXPANDED_WIDTH} px while focused. Text, caret and
 * scrolling share the same {@link TextInputModel} as the Home inputs. Autocomplete is rendered as
 * a dim suffix and accepted with Tab; the surrounding screen owns the actual result filtering.</p>
 */
final class SearchField {
    private static final int COLLAPSED_WIDTH = 17;
    private static final int EXPANDED_WIDTH = 78;
    private static final int HEIGHT = 17;
    private static final int ICON_SIZE = 7;
    private static final int MAX_TEXT_LENGTH = 48;
    private static final float EXPAND_SPEED = 22.0f;
    private static final Identifier SEARCH_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/search.png"
    );

    private final TextInputModel input = new TextInputModel();
    private final HoverScale hoverScale = new HoverScale(1.0f, 1.15f);
    private int x;
    private int y;
    private float width = COLLAPSED_WIDTH;

    void position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    boolean typing() {
        return input.typing();
    }

    String text() {
        return input.value();
    }

    int version() {
        return input.version();
    }

    float width() {
        return width;
    }

    float animationProgress() {
        return Math.max(0.0f, Math.min(1.0f,
            (width - COLLAPSED_WIDTH) / (float) (EXPANDED_WIDTH - COLLAPSED_WIDTH)));
    }

    void focus() {
        input.focus();
    }

    void blur() {
        input.blur();
    }

    void clear() {
        input.clear();
    }

    void setValue(String value) {
        input.setValue(value);
    }

    boolean mouseClicked(double mouseX, double mouseY, int button, boolean preserveText) {
        if (button != 0) {
            return false;
        }
        if (!GuiPaint.hovered(mouseX, mouseY, x, y, Math.max(COLLAPSED_WIDTH, Math.round(width)), HEIGHT)) {
            input.blur();
            return false;
        }
        if (!input.typing()) {
            if (!preserveText) {
                input.clear();
            }
            input.focus();
            return true;
        }
        input.click(mouseX, x + 4, Math.max(1, Math.round(width) - ICON_SIZE - 12), 12);
        return true;
    }

    void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent,
        boolean active,
        String suggestion,
        float frameSeconds
    ) {
        float target = input.typing() ? EXPANDED_WIDTH : COLLAPSED_WIDTH;
        width += (target - width) * Math.min(1.0f, frameSeconds * EXPAND_SPEED);
        if (Math.abs(width - target) < 0.05f) {
            width = target;
        }

        int fieldWidth = Math.max(COLLAPSED_WIDTH, Math.round(width));
        boolean hovered = GuiPaint.hovered(mouseX, mouseY, x, y, fieldWidth, HEIGHT);
        float scale = hoverScale.update(hovered, frameSeconds);
        boolean scaled = scale != 1.0f;
        if (scaled) {
            float centerX = x + fieldWidth / 2.0f;
            float centerY = y + HEIGHT / 2.0f;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(scale, scale);
            graphics.pose().translate(-centerX, -centerY);
        }
        int outline = active || input.typing()
            ? accent
            : hovered ? GuiPaint.mix(palette.outlineColor(), accent, 0.35f) : palette.outlineColor();
        GuiPaint.outlinedRoundedRect(
            graphics,
            x,
            y,
            fieldWidth,
            HEIGHT,
            3,
            GuiPaint.SOFTNESS,
            GuiPaint.opaqueMix(palette.mainGuiColor(), palette.guiRectColor(), 0.5f),
            outline
        );

        float progress = (width - COLLAPSED_WIDTH) / (float) (EXPANDED_WIDTH - COLLAPSED_WIDTH);
        int iconColor = active || input.typing()
            ? accent
            : hovered ? GuiPaint.mix(palette.descriptionColor(), palette.textColor(), 0.45f)
            : palette.descriptionColor();
        int iconX = Math.round(
            x + (COLLAPSED_WIDTH - ICON_SIZE) / 2.0f
                + progress * ((fieldWidth - ICON_SIZE - 5) - (COLLAPSED_WIDTH - ICON_SIZE) / 2.0f)
        );
        GuiPaint.icon(graphics, SEARCH_ICON, iconX, y + 5, ICON_SIZE, iconColor);

        if (progress <= 0.2f) {
            if (scaled) {
                graphics.pose().popMatrix();
            }
            return;
        }
        int textWidth = Math.max(1, fieldWidth - ICON_SIZE - 12);
        String value = input.value();
        float offset = input.scrollOffset(12, textWidth);
        int textX = x + 4 - Math.round(offset);
        GuiPaint.text(
            graphics,
            value,
            textX,
            y + 7,
            palette.descriptionColor(),
            12
        );
        if (input.typing() && !suggestion.isEmpty() && suggestion.length() > value.length()) {
            String suffix = suggestion.substring(value.length());
            float used = KurumaFonts.width(value, 12);
            if (used + KurumaFonts.width(suffix, 12) <= textWidth) {
                KurumaRender.text(
                    graphics,
                    suffix,
                    textX + Math.round(used),
                    y + 7,
                    0x77777777,
                    12,
                    KurumaFontFamily.INTER
                );
            }
        }
        if (input.typing() && System.currentTimeMillis() % 1000 < 500) {
            int caretX = x + 4 + Math.round(input.caretX(12, textWidth));
            GuiPaint.fill(graphics, caretX, y + 5, 1, 7, 0xFFFFFFFF);
        }
        if (scaled) {
            graphics.pose().popMatrix();
        }
    }

    boolean keyPressed(int key, String suggestion) {
        if (!input.typing()) {
            return false;
        }
        switch (key) {
            case GLFW.GLFW_KEY_ESCAPE, GLFW.GLFW_KEY_ENTER -> {
                input.blur();
                return true;
            }
            case GLFW.GLFW_KEY_TAB -> {
                if (!suggestion.isEmpty()) {
                    input.setValue(suggestion);
                }
                return true;
            }
            case GLFW.GLFW_KEY_BACKSPACE -> {
                input.backspace();
                return true;
            }
            case GLFW.GLFW_KEY_DELETE -> {
                input.delete();
                return true;
            }
            case GLFW.GLFW_KEY_LEFT -> {
                input.left();
                return true;
            }
            case GLFW.GLFW_KEY_RIGHT -> {
                input.right();
                return true;
            }
            case GLFW.GLFW_KEY_HOME -> {
                input.home();
                return true;
            }
            case GLFW.GLFW_KEY_END -> {
                input.end();
                return true;
            }
            default -> {
                return false;
            }
        }
    }

    boolean charTyped(int codepoint) {
        if (!input.typing() || input.value().length() >= MAX_TEXT_LENGTH) {
            return false;
        }
        if (codepoint < 32 || codepoint > Character.MAX_VALUE) {
            return false;
        }
        String character = new String(Character.toChars(codepoint));
        int limit = EXPANDED_WIDTH - ICON_SIZE - 12;
        if (KurumaFonts.width(input.value() + character, 12) > limit) {
            return false;
        }
        input.insert(codepoint);
        return true;
    }
}
