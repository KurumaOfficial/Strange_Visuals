package dev.kuruma.render.menu;

import dev.kuruma.api.client.ClientTheme.Style7Preset;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.Style7Font;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.Style7Tones;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

/** Profile popover for the shared theme settings. The layouts page remains a separate action. */
final class Style7PalettePopup {
    private static final float X = 7;
    private static final float BOTTOM = 214;
    private static final float WIDTH = 132;
    private static final float HEIGHT = 124;
    private static final float INSET = 8;
    private static final float CARD_WIDTH = 36;
    private static final float CARD_HEIGHT = 32;
    private static final float CARD_STEP_X = 40;
    private static final float CARD_STEP_Y = 36;
    private static final float GRID_TOP = 28;
    private static final List<Style7Preset> PRESETS = List.of(Style7Preset.CLASSIC, Style7Preset.RED,
        Style7Preset.BLUE, Style7Preset.GREEN, Style7Preset.VIOLET, Style7Preset.AMBER);
    private static final int CUSTOM = PRESETS.size();
    private static final int LAYOUTS = CUSTOM + 1;

    private final EnumSetting<?> preset;
    private final Setting<?> group;
    private final MenuWidgetHost host;
    private final Style7Rows.Swatch editor;
    private final Runnable openLayouts;
    private final Style7Tones swatch = new Style7Tones();
    private boolean open;
    private boolean editing;
    private int focus = -1;
    private float height = HEIGHT;
    private float top = BOTTOM - HEIGHT;

    static Style7PalettePopup create(FeatureCatalog catalog, MenuWidgetHost host, Runnable openLayouts) {
        return catalog.find("theme").map(theme -> {
            var group = theme.setting("style7colors").orElse(null);
            var preset = theme.setting("style7preset").orElse(null);
            var color = theme.setting("style7customcolor").orElse(null);
            if (group != null && preset instanceof EnumSetting<?> choice && choice.enumType() == Style7Preset.class
                && color instanceof ColorSetting custom) {
                return new Style7PalettePopup(choice, group, custom, host, openLayouts);
            }
            return null;
        }).orElse(null);
    }

    private Style7PalettePopup(EnumSetting<?> preset, Setting<?> group, ColorSetting color,
                               MenuWidgetHost host, Runnable openLayouts) {
        this.preset = preset;
        this.group = group;
        this.host = host;
        this.openLayouts = openLayouts;
        this.editor = new Style7Rows.Swatch(color, () -> color.get() | 0xFF000000,
            rgb -> color.set(rgb | 0xFF000000), null, host, false);
    }

    boolean available() {
        return group.isVisible();
    }

    boolean open() {
        return open;
    }

    void show() {
        open = true;
    }

    void close() {
        open = false;
        focus = -1;
        stopEditing();
        height = HEIGHT;
        top = BOTTOM - height;
    }

    void draw(GuiGraphics graphics, Style7Tones tones, double mouseX, double mouseY) {
        if (!available()) {
            close();
            return;
        }
        height = HEIGHT + (editing ? editor.height() + 4 : 0);
        top = BOTTOM - height;
        Style7Look.blurred(graphics, X, top, WIDTH, height, 7, tones.panel(1), 1, tones.title(0.25f));
        Style7Look.text(graphics, Style7Font.MEDIUM, host.lang(group.nameKey()), X + INSET, top + 9, 7, tones.title(1));
        Style7Look.rect(graphics, X + INSET, top + 22, WIDTH - 2 * INSET, 0.5f, 0.25f, tones.title(0.18f));
        var overClose = Style7Rows.inside(mouseX, mouseY, X + 112, top + 6, 12, 12);
        Style7Look.text(graphics, Style7Font.MEDIUM, "×", X + 115, top + 7, 8, tones.title(overClose ? 1 : 0.62f));
        for (int i = 0; i < PRESETS.size(); i++) {
            drawPreset(graphics, i, mouseX, mouseY);
        }
        if (editing) {
            editor.x = X + INSET;
            editor.y = top + 98;
            editor.width = WIDTH - 2 * INSET;
            editor.render(graphics, tones, mouseX, mouseY);
        }
        drawAction(graphics, tones, CUSTOM, X + INSET, host.widgetText("palette.custom"), mouseX, mouseY);
        drawAction(graphics, tones, LAYOUTS, X + 68, host.widgetText("palette.layouts"), mouseX, mouseY);
    }

    private void drawPreset(GuiGraphics graphics, int index, double mouseX, double mouseY) {
        Style7Preset option = PRESETS.get(index);
        swatch.update(option.color());
        float x = cardX(index);
        float y = cardY(index);
        boolean selected = option == preset.value();
        boolean hover = focus == index || Style7Rows.inside(mouseX, mouseY, x, y, CARD_WIDTH, CARD_HEIGHT);
        int fill = Style7Tones.lerp(swatch.panel, swatch.accentBase, hover ? 0.27f : 0.14f);
        Style7Look.bordered(graphics, x, y, CARD_WIDTH, CARD_HEIGHT, 4, fill, 1,
            swatch.accent(selected ? 0.95f : hover ? 0.67f : 0.37f));
        Style7Look.rect(graphics, x + 13, y + 5, 10, 10, 3, swatch.accent(1));
        centered(graphics, host.lang(optionKey(preset, option)), x, y + 20, CARD_WIDTH, 5.3f, swatch.title(1));
    }

    private void drawAction(GuiGraphics graphics, Style7Tones tones, int index, float x, String label,
                            double mouseX, double mouseY) {
        float y = BOTTOM - 19;
        boolean active = focus == index || index == CUSTOM && preset.value() == Style7Preset.CUSTOM;
        boolean hovered = Style7Rows.inside(mouseX, mouseY, x, y, 56, 13);
        Style7Look.bordered(graphics, x, y, 56, 13, 3, tones.surface(active || hovered ? 0.26f : 0.13f),
            0.7f, tones.title(active ? 0.58f : 0.24f));
        centered(graphics, label, x, y + 3, 56, 6, tones.title(1));
    }

    private static void centered(GuiGraphics graphics, String label, float x, float y, float width, float size, int color) {
        float advance = Style7Look.width(Style7Font.MEDIUM, label, size);
        Style7Look.text(graphics, Style7Font.MEDIUM, label, x + (width - advance) / 2, y, size, color);
    }

    void click(double x, double y, int button) {
        if (!Style7Rows.inside(x, y, X, top, WIDTH, height)
            || Style7Rows.inside(x, y, X + 112, top + 6, 12, 12)) {
            close();
            return;
        }
        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            return;
        }
        for (int i = 0; i < PRESETS.size(); i++) {
            if (Style7Rows.inside(x, y, cardX(i), cardY(i), CARD_WIDTH, CARD_HEIGHT)) {
                pick(i);
                return;
            }
        }
        if (Style7Rows.inside(x, y, X + INSET, BOTTOM - 19, 56, 13)) {
            pick(CUSTOM);
        } else if (Style7Rows.inside(x, y, X + 68, BOTTOM - 19, 56, 13)) {
            pick(LAYOUTS);
        } else if (editing) {
            editor.click(x, y, button);
        }
    }

    void release(double x, double y, int button) {
        editor.release(x, y, button);
    }

    void key(int key, boolean reverse) {
        switch (key) {
            case GLFW.GLFW_KEY_ESCAPE -> close();
            case GLFW.GLFW_KEY_TAB -> moveFocus(reverse ? -1 : 1);
            case GLFW.GLFW_KEY_LEFT -> moveFocus(-1);
            case GLFW.GLFW_KEY_RIGHT -> moveFocus(1);
            case GLFW.GLFW_KEY_UP -> moveFocus(-3);
            case GLFW.GLFW_KEY_DOWN -> moveFocus(3);
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER, GLFW.GLFW_KEY_SPACE -> {
                if (focus >= 0) {
                    pick(focus);
                }
            }
            default -> { }
        }
    }

    private void moveFocus(int step) {
        focus = focus < 0 ? (step > 0 ? 0 : LAYOUTS) : Math.floorMod(focus + step, LAYOUTS + 1);
    }

    private void pick(int index) {
        if (index == LAYOUTS) {
            close();
            openLayouts.run();
        } else if (index == CUSTOM) {
            select(preset, Style7Preset.CUSTOM);
            editing = !editing;
            editor.expanded(editing);
        } else {
            select(preset, PRESETS.get(index));
            stopEditing();
        }
        host.interfaceSound(InterfaceEvent.GROUP_OPEN);
    }

    private void stopEditing() {
        editing = false;
        editor.expanded(false);
    }

    private static <E extends Enum<E>> void select(EnumSetting<E> setting, Style7Preset color) {
        setting.set(setting.enumType().cast(color));
    }

    private static <E extends Enum<E>> String optionKey(EnumSetting<E> setting, Style7Preset color) {
        return setting.optionKey(setting.enumType().cast(color));
    }

    private static float cardX(int index) {
        return X + INSET + index % 3 * CARD_STEP_X;
    }

    private float cardY(int index) {
        return top + GRID_TOP + index / 3 * CARD_STEP_Y;
    }
}
