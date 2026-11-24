package dev.kuruma.gui.style1;

import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.setting.BooleanSetting;

/** A boolean setting: name and check box. */
final class ToggleRow extends SettingRow {

    private final BooleanSetting toggle;
    private final CheckBox box;

    ToggleRow(BooleanSetting toggle, MenuHost host) {
        super(toggle, host);
        this.toggle = toggle;
        this.box = new CheckBox(toggle.get());
    }

    @Override
    void measure(Ui ui) {
        height = nameHeight(ui, 30, 18);
    }

    @Override
    void render(Ui ui) {
        drawName(ui);
        box.render(ui, x + width - 16, y + height / 2 - 3.5f, toggle.get(), alpha);
    }

    @Override
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (clickReset(mouseX, mouseY, button)) {
            return true;
        }
        if (button == 0 && CheckBox.hit(mouseX, mouseY, x + width - 16, y + height / 2 - 3.5f)) {
            boolean enabled = !toggle.get();
            boolean handled = host.interfaceSound(InterfaceEvent.toggle(enabled));
            if (!handled) {
                host.sound(enabled ? "turn_on_click" : "turn_off_click");
            }
            toggle.set(enabled);
            return true;
        }
        return false;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }
        return Ui.inside(mouseX, mouseY, x + 9, y + 7, 7, 7)
            || Ui.inside(mouseX, mouseY, x + 20, y + 7.5f, width - 20, 14);
    }
}
