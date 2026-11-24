package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.DynamicSelectSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.Fonts;
import java.util.List;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

/** One option out of several: name, the chosen option on a button, and a list under it. */
final class ChoiceRow extends SettingRow implements Dropdown {

    private static final float BUTTON_TEXT = 12;

    private final List<SelectOption> options;
    private final String[] labels;
    private final int visibleCount;
    private final boolean dynamic;
    private final IntSupplier chosen;
    private final IntConsumer choose;
    private final OptionList list;
    private boolean open;
    private int first;

    private ChoiceRow(Setting<?> setting, List<SelectOption> options, IntSupplier chosen, IntConsumer choose, MenuHost host) {
        super(setting, host);
        this.options = options;
        this.dynamic = setting instanceof DynamicSelectSetting;
        this.labels = new String[options.size()];
        this.visibleCount = dynamic ? Math.min(5, options.size()) : options.size();
        this.chosen = chosen;
        this.choose = choose;
        this.list = new OptionList(options.size());
    }

    static <E extends Enum<E>> ChoiceRow of(EnumSetting<E> setting, MenuHost host) {
        List<E> options = setting.options();
        List<SelectOption> labels = options.stream().map(option -> new SelectOption(option.name(), setting.optionKey(option))).toList();
        return new ChoiceRow(setting, labels, () -> setting.value().ordinal(),
            index -> setting.set(options.get(index)), host);
    }

    /** The options of a dynamic list are taken when the menu is built. */
    static ChoiceRow of(DynamicSelectSetting setting, MenuHost host) {
        List<SelectOption> options = setting.options();
        return new ChoiceRow(setting, options, () -> {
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
        for (int i = 0; i < labels.length; i++) {
            labels[i] = options.get(i).displayName(ui.lang::get);
        }
    }

    private float buttonY() {
        return y + height / 2 - 7;
    }

    private float listX() {
        return x + width - 7 - listWidth();
    }

    private float listWidth() {
        return dynamic ? 106 : 61;
    }

    private float listY() {
        return y + height + 2;
    }

    @Override
    void render(Ui ui) {
        list.open(open);
        float buttonY = buttonY();
        ui.box(x + width - 75 + 2 + 5, buttonY, 66 - 5, 14, 2, 2, 0, Style1Colors.guiRect(1), Style1Colors.outline());
        int index = chosen.getAsInt();
        if (index >= 0) {
            String label = labels[index];
            float size = dynamic ? Fonts.fitSize(BUTTON_TEXT, Ui.width(BUTTON_TEXT, label), 49) : BUTTON_TEXT;
            ui.text(size, label, x + width - 75 + 3 + 2 + 5, buttonY + 6, Style1Colors.text());
        }
        int clear = Style1Colors.guiRect(0);
        int solid = Style1Colors.guiRect(1);
        dev.kuruma.render.Draw.gradientRect(ui.graphics, x + width - 20 + 2, buttonY + 1, 10, 12, 3, clear, solid, solid, clear);
        if (list.visible()) {
            list.render(ui, listX(), listY(), listWidth(), labels, first, visibleCount, i -> i == index, 3, false);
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
                first = Math.clamp(chosen.getAsInt() - visibleCount + 1, 0, labels.length - visibleCount);
            }
            return true;
        }
        if (open) {
            int line = list.lineAt(mouseX, mouseY, listX(), listY(), listWidth(), visibleCount);
            if (line >= 0) {
                host.sound("click");
                choose.accept(first + line);
                if (dynamic) {
                    host.closeDropdown(this);
                }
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
            || open && Ui.inside(mouseX, mouseY, listX(), listY() - 16, listWidth(), list.height(visibleCount) + 16);
    }

    @Override
    public boolean scroll(double mouseX, double mouseY, double amount) {
        if (!open || amount == 0 || visibleCount == labels.length || !listHovered(mouseX, mouseY)) {
            return false;
        }
        first = Math.clamp(first + (amount > 0 ? -1 : 1), 0, labels.length - visibleCount);
        return true;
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
