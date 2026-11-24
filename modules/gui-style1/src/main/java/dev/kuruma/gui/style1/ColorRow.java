package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.ColorSetting;

/** A colour: name and a round swatch that opens the colour picker. */
final class ColorRow extends SettingRow {

    private final ColorSetting color;
    private final ColorTarget target;

    ColorRow(ColorSetting color, MenuHost host) {
        super(color, host);
        this.color = color;
        this.target = ColorTarget.of(color);
    }

    @Override
    void measure(Ui ui) {
        height = nameHeight(ui, 29, 18);
    }

    private float swatchX() {
        return x + width - 15.5f;
    }

    private float swatchY() {
        return y + height / 2 - 3.5f;
    }

    @Override
    void render(Ui ui) {
        drawName(ui);
        ui.fill(swatchX(), swatchY(), 7, 7, 3.5f, color.get());
        ui.box(swatchX(), swatchY(), 7, 7, 3.5f, 2, 1, 0, Style1Colors.outline());
    }

    @Override
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (clickReset(mouseX, mouseY, button)) {
            return true;
        }
        if (button == 0 && Ui.inside(mouseX, mouseY, swatchX(), swatchY(), 7, 7)) {
            host.toggleColorPicker(target, mouseX, mouseY);
            return true;
        }
        return false;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        return setting.isVisible() && (Ui.inside(mouseX, mouseY, swatchX(), swatchY(), 7, 7)
            || Ui.inside(mouseX, mouseY, x + 9, y + 6, width - 24.5f, height - 12));
    }
}
