package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.ActionSetting;

/** A stateless action in a settings panel. */
final class ActionRow extends SettingRow {

    private final ActionSetting action;

    ActionRow(ActionSetting action, MenuHost host) {
        super(action, host);
        this.action = action;
    }

    @Override
    void measure(Ui ui) {
        height = nameHeight(ui, 41, 18);
    }

    private float buttonX() {
        return x + width - 22;
    }

    private float buttonY() {
        return y + (height - 13) * 0.5f;
    }

    @Override
    void render(Ui ui) {
        drawName(ui);
        ui.fill(buttonX(), buttonY(), 13, 13, 3, Style1Colors.alpha(0xFF31343D, alpha));
        ui.sprite(RESET, buttonX() + 2.5f, buttonY() + 2.5f, 8, 8, Style1Colors.text(alpha));
    }

    @Override
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (button != 0 || !setting.isVisible() || !Ui.inside(mouseX, mouseY, buttonX(), buttonY(), 13, 13)) {
            return false;
        }
        action.invoke();
        host.sound("click");
        return true;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        return setting.isVisible() && Ui.inside(mouseX, mouseY, x + 6, y, width - 12, height);
    }
}
