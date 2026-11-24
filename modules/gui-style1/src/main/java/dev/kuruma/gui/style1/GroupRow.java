package dev.kuruma.gui.style1;

import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.render.GuiTexture;

/** A settings group: its name, its toggle if it has one, and a gear that opens its window. */
final class GroupRow extends SettingRow {

    private static final GuiTexture GEAR = GuiTexture.classpath("/assets/kuruma/textures/gui/settings.png");
    private static final int GEAR_COLOR = 0xFFAFB0BC;

    private final GroupSetting group;
    private final CheckBox box;
    private final Motion spin = Motion.easeInOut(600, 1);

    GroupRow(GroupSetting group, MenuHost host) {
        super(group, host);
        this.group = group;
        this.box = new CheckBox(group.get());
        spin.direction(false);
    }

    @Override
    void measure(Ui ui) {
        height = nameHeight(ui, 42, 18);
    }

    private float gearX() {
        return group.hasToggle() ? x + width - 27 : x + width - 15;
    }

    private float gearY() {
        return y + height / 2 - 2;
    }

    @Override
    void render(Ui ui) {
        drawName(ui);
        if (group.hasToggle()) {
            box.render(ui, x + width - 15, y + height / 2 - 3.5f, group.get(), alpha);
        }
        spin.direction(host.groupOpen(group));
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
        if (button != 0) {
            return false;
        }
        if (group.hasToggle() && CheckBox.hit(mouseX, mouseY, x + width - 15, y + height / 2 - 3.5f)) {
            boolean enabled = !group.get();
            boolean handled = host.interfaceSound(InterfaceEvent.toggle(enabled));
            if (!handled) {
                host.sound(enabled ? "turn_on_click" : "turn_off_click");
            }
            group.set(enabled);
            return true;
        }
        if (Ui.inside(mouseX, mouseY, gearX(), gearY(), 7, 7)) {
            host.toggleGroupWindow(group, mouseX, mouseY);
            return true;
        }
        return false;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }
        if (group.hasToggle() && Ui.inside(mouseX, mouseY, x + width - 16, y + height / 2 - 3.5f, 7, 7)) {
            return true;
        }
        return Ui.inside(mouseX, mouseY, gearX(), gearY(), 12, 12)
            || Ui.inside(mouseX, mouseY, x + 9, y + 6, width - 27, height - 12);
    }
}
