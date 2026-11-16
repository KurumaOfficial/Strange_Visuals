package dev.kuruma.gui.soup;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.glfw.GLFW;

/**
 * One feature in the menu: a header with its name and key, an Enable row, and its settings,
 * which fold away under the arrow.
 *
 * <p>The card is drawn at 95 % and grows to full size under the pointer. Its outline turns to the
 * accent while the feature is on. When the layout moves it, it glides to the new place.
 */
final class FeatureCard {

    private static final GuiTexture ARROW = GuiTexture.classpath("/assets/kuruma/textures/gui/arrow.png");
    static final float WIDTH = 130;
    private static final float NAME_SIZE = 14;
    private static final float BIND_SIZE = 12;

    final Feature feature;
    private final FeatureCatalog catalog;
    private final List<SettingRow> rows = new ArrayList<>();
    private final CheckBox enable;
    private final Motion hover = Motion.decelerate(200, 1);
    private final Motion arrow = Motion.decelerate(300, 1);
    private final Motion fold = Motion.decelerate(250, 1);
    private final Motion outline = Motion.decelerate(300, 1);
    private boolean collapsed;
    private boolean binding;
    private int shownBind = Integer.MIN_VALUE;
    private boolean shownBinding;
    private String bindTag = "";
    private float bindWidth;
    private float settingsHeight;
    /** Where the layout puts the card. */
    float x;
    float y;
    private float shownX = Float.NaN;
    private float shownY;
    private float height;
    final int settingCount;

    private final MenuHost host;

    FeatureCard(Feature feature, FeatureCatalog catalog, MenuHost host) {
        this.host = host;
        this.feature = feature;
        this.catalog = catalog;
        for (Setting<?> setting : feature.settingList()) {
            // Settings in a group are shown in the group's window, not on the card.
            if (setting.group().isEmpty()) {
                SettingRow row = SettingRows.create(setting, host);
                if (row != null) {
                    rows.add(row);
                }
            }
        }
        this.settingCount = feature.settingList().size();
        this.enable = new CheckBox(catalog.isEnabled(feature.id()));
        // Cards start folded, as the reference, unless the player left this one open.
        this.collapsed = canCollapse() && !host.memory().expanded(feature.id());
        if (collapsed) {
            fold.direction(false);
        } else {
            arrow.direction(false);
        }
        if (feature.alwaysEnabled() || !catalog.isEnabled(feature.id())) {
            outline.direction(false);
        }
        hover.direction(false);
    }

    private boolean showEnable() {
        return !feature.alwaysEnabled();
    }

    private boolean canCollapse() {
        return showEnable() && !rows.isEmpty();
    }

    private float base() {
        return showEnable() ? 46 : 28;
    }

    /** Lays the rows out and returns the card's height in the layout this frame. */
    float measure(Ui ui) {
        settingsHeight = 0;
        for (SettingRow row : rows) {
            row.width = WIDTH;
            row.updateVisibility();
            row.measure(ui);
            if (!row.folded()) {
                settingsHeight += row.foldedHeight();
            }
        }
        if (rows.isEmpty()) {
            height = base();
        } else {
            height = Math.round(base() + settingsHeight * fold.value());
        }
        int code = catalog.bind(feature.id());
        if (code != shownBind || binding != shownBinding) {
            shownBind = code;
            shownBinding = binding;
            String name = BindNames.name(code);
            bindTag = binding ? "(" + name + ") ..." : name;
            bindWidth = Ui.width(BIND_SIZE, bindTag);
        }
        return height;
    }

    float height() {
        return height;
    }

    /**
     * @param menuY top of the menu, and the bottom below which nothing is drawn
     */
    void render(Ui ui, float menuY, float menuBottom, boolean dragging, boolean hovered) {
        if (Float.isNaN(shownX) || dragging) {
            shownX = x;
            shownY = y;
        } else {
            shownX = Smooth.approach(shownX, x, ui.frameTicks, 2);
            shownY = Smooth.approach(shownY, y, ui.frameTicks, 2);
        }
        float dx = shownX - x;
        float dy = shownY - y;
        // A feature that is always on has no Enable row and, as in the reference, no accent outline.
        boolean on = showEnable() && catalog.isEnabled(feature.id());
        hover.direction(hovered);
        outline.direction(on);
        float scale = 1.0f + (hover.value() - 1.0f) * 0.05f;

        ui.pushTranslation(dx, dy);
        ui.pushScale(x + WIDTH / 2, y + height / 2, scale);
        Draw.roundRect(ui.graphics, x, y, WIDTH, 18, 5, 5, 0, 0, SoupColors.guiRect2(1));
        int border = SoupColors.mix(SoupColors.outline(0.56f), ui.accent, outline.value());
        ui.box(x, y, WIDTH, height, 5, 2.2f, 1, 0, border);
        if (canCollapse()) {
            arrow.direction(collapsed);
            // The texture points up; folded it points up, open it points down.
            ui.pushRotation(x + 4 + 5, y + 4 + 5, -180 + arrow.value() * 180);
            ui.sprite(ARROW, x + 4, y + 4, 10, 10, SoupColors.description());
            ui.pop();
        }
        float nameOffset = canCollapse() ? 18 : 9;
        ui.text(NAME_SIZE, ui.lang.get(feature.nameKey()), x + nameOffset, y + 8, SoupColors.text());
        if (showEnable()) {
            ui.text(NAME_SIZE, ui.lang.get("gui.soup.enable"), x + 9, y + 29, SoupColors.text());
            enable.render(ui, x + WIDTH - 16, y + 27, on, 1);
            if (feature.bindable()) {
                ui.box(x + WIDTH - bindWidth - 15, y + 4.5f, bindWidth + 6, 9, 2, 2, 0, SoupColors.guiRect(1),
                    SoupColors.outline());
                ui.text(BIND_SIZE, bindTag, x + WIDTH - 12 - bindWidth, y + 8, SoupColors.BIND_TEXT);
            }
        }
        ui.pop();
        ui.pop();

        float progress = fold.value();
        if (rows.isEmpty() || progress <= 0.01f) {
            return;
        }
        float hidden = settingsHeight * (1 - progress);
        float clipTop = Math.max((showEnable() ? y + 32 : y + 14) + dy, menuY + 37);
        ui.clip(x + dx, clipTop, WIDTH, menuBottom - clipTop);
        ui.pushTranslation(dx, dy);
        ui.pushScale(x + WIDTH / 2, y + height / 2, scale);
        ui.pushTranslation(0, -hidden);
        float offset = y + (showEnable() ? 42 : 24);
        for (int i = rows.size() - 1; i >= 0; i--) {
            SettingRow row = rows.get(i);
            if (row.folded()) {
                continue;
            }
            float rowHeight = row.foldedHeight();
            row.x = x;
            row.y = offset + settingsHeight - rowHeight;
            row.render(ui);
            offset -= rowHeight;
        }
        ui.pop();
        ui.pop();
        ui.pop();
        ui.unclip();
    }

    private boolean rowsActive() {
        return fold.value() > 0.5f;
    }

    /** The card or any part of its rows is under the pointer, inside the menu. */
    boolean hovered(double mouseX, double mouseY, float menuX, float menuY, float menuWidth, float menuHeight) {
        if (mouseX < menuX || mouseX > menuX + menuWidth || mouseY < menuY || mouseY > menuY + menuHeight) {
            return false;
        }
        if (fold.value() > 0.01f) {
            for (SettingRow row : rows) {
                if (row.hovered(mouseX, mouseY) && row.y >= menuY && row.y <= menuY + menuHeight) {
                    return true;
                }
            }
        }
        return Ui.inside(mouseX, mouseY, x, y, WIDTH, height);
    }

    /** The setting row under the pointer, or {@code null}. */
    SettingRow rowAt(double mouseX, double mouseY) {
        for (SettingRow row : rows) {
            if (!row.folded() && row.hovered(mouseX, mouseY)) {
                return row;
            }
        }
        return null;
    }

    /** Whether the pointer is over the header part the feature's own description belongs to. */
    boolean overHeader(double mouseY) {
        return mouseY < y + (showEnable() ? 40 : 28);
    }

    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (canCollapse() && button == 0 && Ui.inside(mouseX, mouseY, x + 4, y + 4, 10, 10)) {
            collapsed = !collapsed;
            host.memory().setExpanded(feature.id(), !collapsed);
            fold.direction(!collapsed);
            host.sound(collapsed ? "turn_off_click" : "turn_on_click", 1.0f, 1.3f);
            return true;
        }
        if (rowsActive()) {
            // An open list spills over the rows below it, so it goes first.
            for (SettingRow row : rows) {
                if (row.overlayHovered(mouseX, mouseY) && row.click(ui, mouseX, mouseY, button)) {
                    return true;
                }
            }
            for (SettingRow row : rows) {
                if (!row.folded() && row.hovered(mouseX, mouseY) && row.click(ui, mouseX, mouseY, button)) {
                    return true;
                }
            }
        }
        if (showEnable() && feature.bindable()) {
            if (button == 0 && Ui.inside(mouseX, mouseY, x + WIDTH - 15 - bindWidth, y + 8, bindWidth + 6, 9)) {
                host.sound("click", 1.0f, binding ? 0.8f : 1.8f);
                binding = !binding;
                return true;
            }
            if (binding) {
                // The reference binds whatever button is clicked next; a left click cancels here
                // instead, so a stray click cannot bind the feature to the left mouse button.
                if (button > 1) {
                    catalog.setBind(feature.id(), button);
                }
                host.sound(button > 1 ? "turn_on_click" : "turn_off_click", 1.0f, 1.3f);
                binding = false;
                return true;
            }
        }
        if (showEnable() && button == 0 && CheckBox.hit(mouseX, mouseY, x + WIDTH - 16, y + 27)) {
            host.sound(catalog.isEnabled(feature.id()) ? "turn_off_click" : "turn_on_click");
            catalog.toggle(feature.id());
            return true;
        }
        return false;
    }

    void release(double mouseX, double mouseY, int button) {
        if (rowsActive()) {
            for (SettingRow row : rows) {
                row.release(mouseX, mouseY, button);
            }
        }
    }

    boolean key(int key) {
        if (binding && feature.bindable()) {
            host.sound(key == GLFW.GLFW_KEY_DELETE ? "turn_off_click" : "turn_on_click", 1.0f, 1.3f);
            catalog.setBind(feature.id(), key == GLFW.GLFW_KEY_DELETE ? -1 : key);
            binding = false;
            return true;
        }
        if (rowsActive()) {
            for (SettingRow row : rows) {
                if (row.key(key)) {
                    return true;
                }
            }
        }
        return false;
    }

    boolean type(int codePoint) {
        if (rowsActive()) {
            for (SettingRow row : rows) {
                if (row.type(codePoint)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Whether any of the card's text matches an already lower-cased query. */
    boolean matches(Ui ui, String query) {
        if (MenuSearch.normalise(ui.lang.get(feature.nameKey())).contains(query)) {
            return true;
        }
        for (Setting<?> setting : feature.settingList()) {
            if (MenuSearch.normalise(ui.lang.get(setting.nameKey())).contains(query)
                || MenuSearch.normalise(ui.lang.get(setting.descriptionKey())).contains(query)
                || optionMatches(ui, setting, query)) {
                return true;
            }
        }
        return false;
    }

    private static boolean optionMatches(Ui ui, Setting<?> setting, String query) {
        if (setting instanceof EnumSetting<?> choice) {
            return anyOption(ui, choice, query);
        }
        if (setting instanceof MultiSelectSetting<?> multi) {
            return anyOption(ui, multi, query);
        }
        return false;
    }

    private static <E extends Enum<E>> boolean anyOption(Ui ui, EnumSetting<E> choice, String query) {
        for (E option : choice.options()) {
            if (MenuSearch.normalise(ui.lang.get(choice.optionKey(option))).contains(query)) {
                return true;
            }
        }
        return false;
    }

    private static <E extends Enum<E>> boolean anyOption(Ui ui, MultiSelectSetting<E> multi, String query) {
        for (E option : multi.value().allowedOptions()) {
            if (MenuSearch.normalise(ui.lang.get(multi.optionKey(option))).contains(query)) {
                return true;
            }
        }
        return false;
    }
}
