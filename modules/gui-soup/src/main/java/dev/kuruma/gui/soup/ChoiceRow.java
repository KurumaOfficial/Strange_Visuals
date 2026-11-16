package dev.kuruma.gui.soup;

import dev.kuruma.api.setting.DynamicSelectSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.setting.Setting;
import java.util.List;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

/** One option out of several: name, the chosen option on a button, and a list under it. */
final class ChoiceRow extends SettingRow implements Dropdown {

    private static final float BUTTON_TEXT = 12;

    private final String[] keys;
    private final String[] labels;
    private final IntSupplier chosen;
    private final IntConsumer choose;
    private final OptionList list;
    private boolean open;

    private ChoiceRow(Setting<?> setting, String[] keys, IntSupplier chosen, IntConsumer choose, MenuHost host) {
        super(setting, host);
        this.keys = keys;
        this.labels = new String[keys.length];
        this.chosen = chosen;
        this.choose = choose;
        this.list = new OptionList(keys.length);
    }

    static <E extends Enum<E>> ChoiceRow of(EnumSetting<E> setting, MenuHost host) {
        List<E> options = setting.options();
        String[] keys = new String[options.size()];
        for (int i = 0; i < keys.length; i++) {
            keys[i] = setting.optionKey(options.get(i));
        }
        return new ChoiceRow(setting, keys, () -> setting.value().ordinal(),
            index -> setting.set(options.get(index)), host);
    }

    /** The options of a dynamic list are taken when the menu is built. */
    static ChoiceRow of(DynamicSelectSetting setting, MenuHost host) {
        List<SelectOption> options = setting.options();
        String[] keys = new String[options.size()];
        for (int i = 0; i < keys.length; i++) {
            keys[i] = options.get(i).labelKey();
        }
        return new ChoiceRow(setting, keys, () -> {
            for (int i = 0; i < options.size(); i++) {
                if (options.get(i).id().equals(setting.value())) {
                    return i;
                }
            }
            return -1;
        }, index -> setting.set(options.get(index).id()), host);
    }

    @Override
    void measure(Ui ui) {
        height = nameHeight(ui, 89, 18);
        for (int i = 0; i < keys.length; i++) {
            labels[i] = ui.lang.get(keys[i]);
        }
    }

    private float buttonY() {
        return y + height / 2 - 7;
    }

    private float listX() {
        return x + width - 75 + 2 + 5;
    }

    private float listY() {
        return y + height + 2;
    }

    @Override
    void render(Ui ui) {
        list.open(open);
        float buttonY = buttonY();
        ui.box(x + width - 75 + 2 + 5, buttonY, 66 - 5, 14, 2, 2, 0, SoupColors.guiRect(1), SoupColors.outline());
        int index = chosen.getAsInt();
        if (index >= 0) {
            ui.text(BUTTON_TEXT, labels[index], x + width - 75 + 3 + 2 + 5, buttonY + 6, SoupColors.text());
        }
        int clear = SoupColors.guiRect(0);
        int solid = SoupColors.guiRect(1);
        dev.kuruma.render.Draw.gradientRect(ui.graphics, x + width - 20 + 2, buttonY + 1, 10, 12, 3, clear, solid, solid, clear);
        if (list.visible()) {
            list.render(ui, listX(), listY(), 66 - 5, labels, i -> i == chosen.getAsInt(), 3, false);
        }
        drawName(ui);
    }

    private boolean onButton(double mouseX, double mouseY) {
        return Ui.inside(mouseX, mouseY, x + width - 75 + 2, buttonY(), 66, 14);
    }

    @Override
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        if (clickReset(mouseX, mouseY, button)) {
            return true;
        }
        if (onButton(mouseX, mouseY)) {
            host.sound("click");
            if (open) {
                host.closeDropdown(this);
            } else {
                host.openDropdown(this);
                open = true;
            }
            return true;
        }
        if (open) {
            int line = list.lineAt(mouseX, mouseY, listX(), listY(), 66 - 5, keys.length);
            if (line >= 0) {
                host.sound("click");
                choose.accept(line);
                return true;
            }
            if (!listHovered(mouseX, mouseY)) {
                host.closeDropdown(this);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean listHovered(double mouseX, double mouseY) {
        return onButton(mouseX, mouseY)
            || open && Ui.inside(mouseX, mouseY, listX(), listY() - 16, 66 - 5, list.height(keys.length) + 16);
    }

    @Override
    public void fold() {
        open = false;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        return onButton(mouseX, mouseY)
            || Ui.inside(mouseX, mouseY, x + 9, y + 6, width - 75 - 9, height - 12)
            || open && listHovered(mouseX, mouseY);
    }

    @Override
    boolean overlayHovered(double mouseX, double mouseY) {
        return open && listHovered(mouseX, mouseY);
    }
}
