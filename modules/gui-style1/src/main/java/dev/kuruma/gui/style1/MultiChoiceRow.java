package dev.kuruma.gui.style1;

import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.render.SurfaceLook;
import java.util.ArrayList;
import java.util.List;

/**
 * Any number of options: name, the chosen ones joined on a button that scrolls when they do not
 * fit, and a list to tick them in.
 */
final class MultiChoiceRow<E extends Enum<E>> extends SettingRow implements Dropdown {

    private static final float BUTTON_TEXT = 12;
    private static final float VISIBLE = 64;
    private static final String SEPARATOR = "  |  ";

    private final MultiSelectSetting<E> multi;
    private final List<E> options;
    private final String[] keys;
    private final String[] labels;
    private final OptionList list;
    private final StringBuilder joined = new StringBuilder();
    private MultiSelect<E> joinedFor;
    private String joinedLanguage;
    private SurfaceLook joinedLook;
    private String joinedText = "";
    private String scrollingText = "";
    private float joinedWidth;
    private float cycleWidth;
    private boolean open;

    MultiChoiceRow(MultiSelectSetting<E> multi, MenuHost host) {
        super(multi, host);
        this.multi = multi;
        this.options = multi.value().allowedOptions();
        this.keys = new String[options.size()];
        this.labels = new String[options.size()];
        for (int i = 0; i < keys.length; i++) {
            keys[i] = multi.optionKey(options.get(i));
        }
        this.list = new OptionList(options.size());
    }

    @Override
    void measure(Ui ui) {
        height = nameHeight(ui, 89, 18);
        for (int i = 0; i < keys.length; i++) {
            labels[i] = ui.lang.get(keys[i]);
        }
        MultiSelect<E> value = multi.value();
        SurfaceLook look = Style1Colors.look();
        if (value != joinedFor || !ui.lang.language().equals(joinedLanguage) || look != joinedLook) {
            joinedFor = value;
            joinedLanguage = ui.lang.language();
            joinedLook = look;
            joined.setLength(0);
            for (E option : value.selected()) {
                if (!joined.isEmpty()) {
                    joined.append(", ");
                }
                joined.append(labels[options.indexOf(option)]);
            }
            joinedText = joined.toString();
            scrollingText = joinedText + SEPARATOR + joinedText;
            joinedWidth = Ui.width(BUTTON_TEXT, joinedText);
            cycleWidth = Ui.width(BUTTON_TEXT, joinedText + SEPARATOR);
        }
    }

    private float buttonY() {
        return y + height / 2 - 7;
    }

    private float listX() {
        return x + width - 75 + 2;
    }

    private float listY() {
        return y + height + 2;
    }

    @Override
    void render(Ui ui) {
        list.open(open);
        int textX = (int) (x + width - 72 + 2);
        float buttonY = buttonY();
        ui.box(textX - 3, buttonY, 66, 14, 2, 2, 0.5f, Style1Colors.guiRect(0.5f), Style1Colors.outline());
        ui.clip(textX - 1, buttonY, 62, 14);
        float cycle = cycleWidth;
        if (cycle - VISIBLE < 10) {
            ui.text(BUTTON_TEXT, joinedText, textX, buttonY + 6, Style1Colors.text());
        } else {
            ui.text(BUTTON_TEXT, scrollingText, textX - scroll(cycle), buttonY + 6, Style1Colors.text());
        }
        ui.unclip();
        if (joinedWidth - VISIBLE > 0) {
            int clear = Style1Colors.guiRect(0);
            int solid = Style1Colors.guiRect(1);
            dev.kuruma.render.Draw.gradientRect(ui.graphics, x + width - 13.75f + 2, buttonY + 1, 4, 12, 3,
                clear, solid, solid, clear);
            dev.kuruma.render.Draw.gradientRect(ui.graphics, textX - 2.25f, buttonY + 1, 4, 12, 3,
                solid, clear, clear, solid);
        }
        if (list.visible()) {
            list.render(ui, listX(), listY(), 66, labels, i -> multi.contains(options.get(i)), 4, true);
        }
        drawName(ui);
    }

    /**
     * The reference's marquee: over a period of {@code 75 ms} per unit of width the text moves one
     * full cycle during the first {@code 1/pi} of the period, then rests.
     */
    private static float scroll(float cycle) {
        int period = (int) (cycle * 75);
        if (period <= 0) {
            return 0;
        }
        double phase = (System.currentTimeMillis() % period) * Math.PI / period;
        return (float) Math.min(1.0, phase) * cycle;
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
            int line = list.lineAt(mouseX, mouseY, listX(), listY(), 66, options.size());
            if (line >= 0) {
                toggle(options.get(line));
                return true;
            }
            if (!listHovered(mouseX, mouseY)) {
                host.closeDropdown(this);
            }
            return true;
        }
        return false;
    }

    /** Toggles one option and keeps the chosen ones in list order, as the reference does. */
    private void toggle(E option) {
        List<E> selected = new ArrayList<>(multi.value().selected());
        boolean enabled = !selected.contains(option);
        if (!host.interfaceSound(InterfaceEvent.toggle(enabled))) {
            host.sound(enabled ? "turn_on_click" : "turn_off_click", 1.0f, 1.5f);
        }
        if (!selected.remove(option)) {
            selected.add(option);
        }
        selected.sort((a, b) -> Integer.compare(options.indexOf(a), options.indexOf(b)));
        multi.set(multi.value().with(selected));
    }

    @Override
    public boolean listHovered(double mouseX, double mouseY) {
        return onButton(mouseX, mouseY)
            || open && Ui.inside(mouseX, mouseY, listX(), listY() - 16, 66, list.height(options.size()) + 16);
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
