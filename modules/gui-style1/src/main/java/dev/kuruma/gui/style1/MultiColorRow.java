package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;

/** A list of colours: name and one swatch per colour; each swatch opens the picker for its colour. */
final class MultiColorRow extends SettingRow {

    private static final float STEP = 9;

    private final MultiColorSetting colors;
    private final ColorTarget[] targets = new ColorTarget[MultiColor.SLOTS];

    MultiColorRow(MultiColorSetting colors, MenuHost host) {
        super(colors, host);
        this.colors = colors;
        for (int i = 0; i < targets.length; i++) {
            targets[i] = ColorTarget.of(colors, i);
        }
    }

    @Override
    void measure(Ui ui) {
        height = nameHeight(ui, MultiColor.SLOTS * STEP + 18, 18);
    }

    private float swatchX(int index) {
        return x + width - 15.5f - (MultiColor.SLOTS - 1 - index) * STEP;
    }

    private float swatchY() {
        return y + height / 2 - 3.5f;
    }

    @Override
    void render(Ui ui) {
        drawName(ui);
        MultiColor value = colors.value();
        for (int i = 0; i < MultiColor.SLOTS; i++) {
            ui.fill(swatchX(i), swatchY(), 7, 7, 3.5f, value.get(i));
            ui.box(swatchX(i), swatchY(), 7, 7, 3.5f, 2, 1, 0, Style1Colors.outline());
        }
    }

    @Override
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (clickReset(mouseX, mouseY, button)) {
            return true;
        }
        for (int i = 0; i < MultiColor.SLOTS; i++) {
            if (button == 0 && Ui.inside(mouseX, mouseY, swatchX(i), swatchY(), 7, 7)) {
                host.toggleColorPicker(targets[i], mouseX, mouseY);
                return true;
            }
        }
        return false;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }
        for (int i = 0; i < MultiColor.SLOTS; i++) {
            if (Ui.inside(mouseX, mouseY, swatchX(i), swatchY(), 7, 7)) {
                return true;
            }
        }
        return Ui.inside(mouseX, mouseY, x + 9, y + 6, width - MultiColor.SLOTS * STEP - 18, height - 12);
    }
}
