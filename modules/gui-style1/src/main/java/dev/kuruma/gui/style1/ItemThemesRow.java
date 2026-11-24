package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.ItemThemesSetting;
import dev.kuruma.render.GuiTexture;

/** A theme-per-item setting: its name, how many items have a theme, and a gear that opens its window. */
final class ItemThemesRow extends SettingRow {

    private static final GuiTexture GEAR = GuiTexture.classpath("/assets/kuruma/textures/gui/settings.png");
    private static final int GEAR_COLOR = 0xFFAFB0BC;
    private static final float COUNT_SIZE = 12;

    private final ItemThemesSetting items;
    private final Motion spin = Motion.easeInOut(600, 1);

    ItemThemesRow(ItemThemesSetting items, MenuHost host) {
        super(items, host);
        this.items = items;
        spin.direction(false);
    }

    @Override
    void measure(Ui ui) {
        height = nameHeight(ui, 42, 18);
    }

    private float gearX() {
        return x + width - 15;
    }

    private float gearY() {
        return y + height / 2 - 2;
    }

    @Override
    void render(Ui ui) {
        drawName(ui);
        String count = String.valueOf(items.value().size());
        ui.text(COUNT_SIZE, count, gearX() - 4 - Ui.width(COUNT_SIZE, count), y + height / 2 + 0.5f,
            Style1Colors.alpha(Style1Colors.description(), alpha));
        spin.direction(host.itemThemesOpen(items));
        float gx = gearX();
        float gy = gearY();
        ui.pushRotation(gx + 3.5f, gy + 3.5f, 90 + spin.value() * 360);
        ui.sprite(GEAR, gx, gy, 7, 7, Style1Colors.alpha(GEAR_COLOR, alpha));
        ui.pop();
    }

    @Override
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (clickReset(mouseX, mouseY, button)) {
            return true;
        }
        if (button == 0 && Ui.inside(mouseX, mouseY, gearX() - 20, gearY() - 2, 27, 11)) {
            host.toggleItemThemes(items, mouseX, mouseY);
            return true;
        }
        return false;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        return setting.isVisible() && (Ui.inside(mouseX, mouseY, gearX() - 20, gearY() - 2, 27, 11)
            || Ui.inside(mouseX, mouseY, x + 9, y + 6, width - 27, height - 12));
    }
}
