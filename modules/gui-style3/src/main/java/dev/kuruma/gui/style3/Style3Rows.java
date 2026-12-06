package dev.kuruma.gui.style3;

import static dev.kuruma.gui.style3.Style3Kit.BOLD;
import static dev.kuruma.gui.style3.Style3Kit.REGULAR;
import static dev.kuruma.gui.style3.Style3Kit.argb;

import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.DynamicSelectSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.ItemThemesSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.render.menu.MenuWidgetHost;
import dev.kuruma.render.menu.SettingRows;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import org.lwjgl.glfw.GLFW;

/**
 * The settings of style 3's panel (ADR-0487), one card per setting across the panel as the reference has them: a
 * switch is a tick box at the right, a number a thin track with a knob under its name and its value in the accent,
 * a choice of a few a row of chips (more options open a list in the card), several choices chips that light up one
 * by one, a colour its code and a dot (pressed, hue, saturation and brightness bars), a key a chip that waits for
 * the next key, a text a field, an action a card with an arrow.
 */
final class Style3Rows {

    static final float PAD = 7;
    static final float GAP = 4;
    private static final float LABEL = 6.4f;
    private static final float SMALL = 6.0f;
    private static final int MAX_CHIPS = 6;

    private Style3Rows() {
    }

    /** One card per setting of {@code settings}; a colour of several slots gets one per slot. */
    static List<Line> of(List<Setting<?>> settings, MenuWidgetHost host) {
        List<Line> lines = new ArrayList<>();
        for (Setting<?> setting : settings) {
            Line line = switch (setting) {
                case GroupSetting group -> group.hasToggle()
                    ? new Check(group, group::get, group::set, host) : new Heading(group, host);
                case ActionSetting action -> new Button(action, action::invoke, host);
                case BooleanSetting bool -> new Check(bool, bool::get, bool::set, host);
                case IntSetting number -> new Slider(number, number::get, value -> number.set(Math.round(value)),
                    number.min(), number.max(), 0, host);
                case FloatSetting number -> new Slider(number, number::get, number::set, number.min(), number.max(),
                    number.decimalPlaces() < 0 ? 2 : number.decimalPlaces(), host);
                case EnumSetting<?> choice -> enumChoice(choice, host);
                case DynamicSelectSetting choice -> new Choice(choice, () -> labels(choice, host), () -> index(choice),
                    i -> choice.set(choice.options().get(i).id()), host);
                case MultiSelectSetting<?> choice -> multiChoice(choice, host);
                case KeyBindSetting bind -> new Key(bind, bind::get, bind::set, host);
                case StringSetting text -> new Text(text, host);
                case ColorSetting color -> new Colour(color, color::get, color::set, null, host);
                case ItemThemesSetting items -> new Button(items, () -> host.openItemThemes(items), host);
                case MultiColorSetting colors -> null;
            };
            if (line != null) {
                lines.add(line);
                continue;
            }
            MultiColorSetting colors = (MultiColorSetting) setting;
            for (int slot = 0; slot < MultiColor.SLOTS; slot++) {
                final int index = slot;
                lines.add(new Colour(colors, () -> colors.value().get(index),
                    argb -> colors.set(colors.value().with(index, argb)), Integer.toString(slot + 1), host));
            }
        }
        return lines;
    }

    private static <E extends Enum<E>> Line enumChoice(EnumSetting<E> choice, MenuWidgetHost host) {
        return new Choice(choice, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.options()) {
                labels.add(host.lang(choice.optionKey(option)));
            }
            return labels;
        }, () -> choice.options().indexOf(choice.value()), i -> choice.set(choice.options().get(i)), host);
    }

    private static <E extends Enum<E>> Line multiChoice(MultiSelectSetting<E> choice, MenuWidgetHost host) {
        return new Multi(choice, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.value().allowedOptions()) {
                labels.add(host.lang(choice.optionKey(option)));
            }
            return labels;
        }, i -> choice.contains(choice.value().allowedOptions().get(i)),
            i -> choice.toggle(choice.value().allowedOptions().get(i)), host);
    }

    private static List<String> labels(DynamicSelectSetting choice, MenuWidgetHost host) {
        List<String> labels = new ArrayList<>();
        for (SelectOption option : choice.options()) {
            labels.add(option.displayName(host::lang));
        }
        return labels;
    }

    private static int index(DynamicSelectSetting choice) {
        List<SelectOption> options = choice.options();
        for (int i = 0; i < options.size(); i++) {
            if (options.get(i).id().equals(choice.value())) {
                return i;
            }
        }
        return -1;
    }

    private static boolean inside(double px, double py, float x, float y, float w, float h) {
        return px >= x && py >= y && px < x + w && py < y + h;
    }

    /** One card of the panel. Positions are in the menu's own units. */
    abstract static class Line {
        final Setting<?> setting;
        final MenuWidgetHost host;
        final String suffix;
        float hover;

        Line(Setting<?> setting, MenuWidgetHost host, String suffix) {
            this.setting = setting;
            this.host = host;
            this.suffix = suffix;
        }

        boolean shown() {
            return setting.isVisible();
        }

        String label() {
            String name = host.lang(setting.nameKey());
            return suffix == null ? name : name + " " + suffix;
        }

        abstract float height(float width);

        /** Draws the card at {@code x, y}, {@code w} wide; {@code over} whether the pointer is on it. */
        void draw(Style3Kit kit, float x, float y, float w, double mx, double my, boolean over, float a) {
            hover = host.ease(hover, over ? 1 : 0, 0.3f);
            float h = height(w);
            kit.rect(x, y, w, h, 5, argb(0x1A1B21, (110 + hover * 34) * a));
            if (hover > 0.02f) {
                kit.outline(x, y, w, h, 5, argb(0xFFFFFF, 20 * hover * a));
            }
            body(kit, x, y, w, h, mx, my, a);
        }

        abstract void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a);

        void label(Style3Kit kit, float x, float cy, float room, float a) {
            kit.text(REGULAR, LABEL, Style3Kit.fit(REGULAR, LABEL, label(), room), x + PAD, cy,
                argb(0xFFFFFF, (150 + hover * 45) * a));
        }

        void click(double mx, double my, float x, float y, float w, int button) {
        }

        void drag(double mx, double my, float x, float y, float w) {
        }

        void release() {
        }

        boolean listening() {
            return false;
        }

        boolean key(int key) {
            return false;
        }

        boolean type(int codePoint) {
            return false;
        }
    }

    /** A setting's group without a switch: its name over the cards that follow. */
    static final class Heading extends Line {
        Heading(Setting<?> setting, MenuWidgetHost host) {
            super(setting, host, null);
        }

        @Override
        float height(float width) {
            return 14;
        }

        @Override
        void draw(Style3Kit kit, float x, float y, float w, double mx, double my, boolean over, float a) {
            String text = label().toUpperCase(Locale.ROOT);
            kit.text(BOLD, 5.6f, text, x + 2, y + 8, argb(0xFFFFFF, 95 * a));
            float end = x + 8 + Style3Kit.width(BOLD, 5.6f, text);
            kit.fill(end, y + 8, Math.max(0, x + w - end), 0.6f, argb(0xFFFFFF, 18 * a));
        }

        @Override
        void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a) {
        }
    }

    /** On or off: a tick box at the right. */
    static final class Check extends Line {
        private final BooleanSupplier value;
        private final Consumer<Boolean> set;
        private float on = -1;

        Check(Setting<?> setting, BooleanSupplier value, Consumer<Boolean> set, MenuWidgetHost host) {
            super(setting, host, null);
            this.value = value;
            this.set = set;
        }

        @Override
        float height(float width) {
            return 19;
        }

        @Override
        void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a) {
            float target = value.getAsBoolean() ? 1 : 0;
            on = on < 0 ? target : host.ease(on, target, 0.25f);
            label(kit, x, y + h / 2, w - 30, a);
            kit.check(x + w - PAD - 10, y + (h - 10) / 2, on, a);
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                boolean next = !value.getAsBoolean();
                set.accept(next);
                host.interfaceSound(InterfaceEvent.toggle(next));
            }
        }
    }

    /** A number: its value at the right in the accent, a track with a knob under its name. */
    static final class Slider extends Line {
        private final Supplier<? extends Number> value;
        private final Consumer<Float> set;
        private final float min;
        private final float max;
        private final int places;
        private boolean dragging;

        Slider(Setting<?> setting, Supplier<? extends Number> value, Consumer<Float> set, float min, float max, int places,
               MenuWidgetHost host) {
            super(setting, host, null);
            this.value = value;
            this.set = set;
            this.min = min;
            this.max = max;
            this.places = places;
        }

        @Override
        float height(float width) {
            return 25;
        }

        private float share() {
            return max <= min ? 0 : Math.max(0, Math.min(1, (value.get().floatValue() - min) / (max - min)));
        }

        private String valueText() {
            float v = value.get().floatValue();
            return places <= 0 ? Integer.toString(Math.round(v)) : String.format(Locale.ROOT, "%." + places + "f", v);
        }

        @Override
        void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a) {
            String shown = valueText();
            float valueWidth = Style3Kit.width(BOLD, 6.2f, shown);
            label(kit, x, y + 8, w - valueWidth - 20, a);
            kit.text(BOLD, 6.2f, shown, x + w - PAD - valueWidth, y + 8, argb(kit.accent, (215 + hover * 35) * a));
            float trackX = x + PAD;
            float trackW = w - 2 * PAD;
            float trackY = y + 16.5f;
            kit.rect(trackX, trackY, trackW, 2.5f, 1.25f, argb(0x000000, 120 * a));
            float share = share();
            kit.rect(trackX, trackY, Math.max(2.5f, trackW * share), 2.5f, 1.25f, argb(kit.accent, (220 + hover * 35) * a));
            float knobX = trackX + trackW * share;
            kit.circle(knobX, trackY + 1.25f, dragging ? 3.6f : 3.1f, argb(0xFFFFFF, 250 * a));
            kit.circle(knobX, trackY + 1.25f, dragging ? 2.1f : 1.7f, argb(kit.accent, 255 * a));
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && my >= y + 11) {
                dragging = true;
                drag(mx, my, x, y, w);
            }
        }

        @Override
        void drag(double mx, double my, float x, float y, float w) {
            if (!dragging) {
                return;
            }
            float share = (float) Math.max(0, Math.min(1, (mx - x - PAD) / (w - 2 * PAD)));
            set.accept(min + (max - min) * share);
        }

        @Override
        void release() {
            dragging = false;
        }
    }

    /** One of several: chips when there are a few, else a box that opens its list inside the card. */
    static final class Choice extends Line {
        private final Supplier<List<String>> labels;
        private final IntSupplier selected;
        private final IntConsumer select;
        private boolean open;

        Choice(Setting<?> setting, Supplier<List<String>> labels, IntSupplier selected, IntConsumer select,
               MenuWidgetHost host) {
            super(setting, host, null);
            this.labels = labels;
            this.selected = selected;
            this.select = select;
        }

        private boolean chipped() {
            return labels.get().size() <= MAX_CHIPS;
        }

        @Override
        float height(float width) {
            List<String> options = labels.get();
            if (chipped()) {
                return 15 + Chips.rows(options, width - 2 * PAD) * 12 + 3;
            }
            return 20 + (open ? options.size() * 11 + 4 : 0);
        }

        @Override
        void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a) {
            List<String> options = labels.get();
            int current = selected.getAsInt();
            if (chipped()) {
                label(kit, x, y + 8, w - 2 * PAD, a);
                Chips.draw(kit, options, i -> i == current, x + PAD, y + 15, w - 2 * PAD, mx, my, a);
                return;
            }
            String shown = current >= 0 && current < options.size() ? options.get(current) : "";
            float boxW = Math.min(w * 0.55f, Math.max(86, Style3Kit.width(REGULAR, SMALL, shown) + 24));
            float boxX = x + w - PAD - boxW;
            float boxY = y + 4;
            label(kit, x, y + 10, boxX - x - 2 * PAD, a);
            kit.rect(boxX, boxY, boxW, 12, 3, argb(0x000000, 80 * a));
            kit.outline(boxX, boxY, boxW, 12, 3, argb(0xFFFFFF, (open ? 60 : 22) * a));
            kit.text(REGULAR, SMALL, Style3Kit.fit(REGULAR, SMALL, shown, boxW - 20), boxX + 8, boxY + 6,
                argb(kit.accent, 235 * a));
            kit.chevron(boxX + boxW - 7, boxY + 6, open, argb(0xFFFFFF, 140 * a));
            if (open) {
                for (int i = 0; i < options.size(); i++) {
                    float top = y + 20 + i * 11;
                    boolean on = i == current;
                    boolean over = inside(mx, my, x + PAD, top, w - 2 * PAD, 11);
                    if (on || over) {
                        kit.rect(x + PAD, top, w - 2 * PAD, 10.5f, 3, argb(on ? kit.accent : 0xFFFFFF, (on ? 45 : 14) * a));
                    }
                    kit.text(REGULAR, SMALL, Style3Kit.fit(REGULAR, SMALL, options.get(i), w - 4 * PAD), x + PAD + 6,
                        top + 5.5f, argb(on ? kit.accent : 0xFFFFFF, (on ? 250 : 150) * a));
                }
            }
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            List<String> options = labels.get();
            if (chipped()) {
                int hit = Chips.hit(options, x + PAD, y + 15, w - 2 * PAD, mx, my);
                if (hit >= 0 && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                    select.accept(hit);
                }
                return;
            }
            if (open && my >= y + 20) {
                int i = (int) ((my - y - 20) / 11);
                if (i >= 0 && i < options.size()) {
                    select.accept(i);
                }
                open = false;
                return;
            }
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                open = !open;
            } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT && !options.isEmpty()) {
                select.accept((selected.getAsInt() + 1) % options.size());
            }
        }
    }

    /** Any number of several: chips that light up one by one. */
    static final class Multi extends Line {
        private final Supplier<List<String>> labels;
        private final IntPredicate on;
        private final IntConsumer toggle;

        Multi(Setting<?> setting, Supplier<List<String>> labels, IntPredicate on, IntConsumer toggle, MenuWidgetHost host) {
            super(setting, host, null);
            this.labels = labels;
            this.on = on;
            this.toggle = toggle;
        }

        @Override
        float height(float width) {
            return 15 + Chips.rows(labels.get(), width - 2 * PAD) * 12 + 3;
        }

        @Override
        void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a) {
            label(kit, x, y + 8, w - 2 * PAD, a);
            Chips.draw(kit, labels.get(), on, x + PAD, y + 15, w - 2 * PAD, mx, my, a);
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            int hit = Chips.hit(labels.get(), x + PAD, y + 15, w - 2 * PAD, mx, my);
            if (hit >= 0 && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                toggle.accept(hit);
            }
        }
    }

    /** Rows of chips that wrap within a width; shared by one and several choices. */
    static final class Chips {
        private Chips() {
        }

        static float width(String option) {
            return Style3Kit.width(REGULAR, SMALL, option) + 11;
        }

        static int rows(List<String> options, float available) {
            int rows = 1;
            float used = 0;
            for (String option : options) {
                float chip = width(option);
                if (used + chip > available && used > 0) {
                    rows++;
                    used = 0;
                }
                used += chip + 3;
            }
            return rows;
        }

        static void draw(Style3Kit kit, List<String> options, IntPredicate active, float x, float y, float available,
                         double mx, double my, float a) {
            float used = 0;
            float row = y;
            for (int i = 0; i < options.size(); i++) {
                String option = options.get(i);
                float chip = Math.min(width(option), available);
                if (used + chip > available && used > 0) {
                    used = 0;
                    row += 12;
                }
                boolean on = active.test(i);
                boolean over = inside(mx, my, x + used, row, chip, 10);
                kit.rect(x + used, row, chip, 10, 5, argb(on ? kit.accent : over ? 0xFFFFFF : 0x000000,
                    (on ? 60 : over ? 16 : 70) * a));
                if (on) {
                    kit.outline(x + used, row, chip, 10, 5, argb(kit.accent, 145 * a));
                }
                kit.centred(REGULAR, SMALL, Style3Kit.fit(REGULAR, SMALL, option, chip - 6), x + used + chip / 2, row + 5,
                    argb(on ? kit.accent : 0xFFFFFF, (on ? 250 : 115) * a));
                used += chip + 3;
            }
        }

        static int hit(List<String> options, float x, float y, float available, double mx, double my) {
            float used = 0;
            float row = y;
            for (int i = 0; i < options.size(); i++) {
                float chip = Math.min(width(options.get(i)), available);
                if (used + chip > available && used > 0) {
                    used = 0;
                    row += 12;
                }
                if (inside(mx, my, x + used, row, chip, 10)) {
                    return i;
                }
                used += chip + 3;
            }
            return -1;
        }
    }

    /** A colour: its code and a dot; pressed, it opens hue, saturation and brightness bars. */
    static final class Colour extends Line {
        private static final float BAR = 6;
        private static final float BAR_STEP = 11;
        private final IntSupplier value;
        private final IntConsumer set;
        private boolean open;
        private int dragging = -1;

        Colour(Setting<?> setting, IntSupplier value, IntConsumer set, String slot, MenuWidgetHost host) {
            super(setting, host, slot);
            this.value = value;
            this.set = set;
        }

        @Override
        float height(float width) {
            return 19 + (open ? 3 * BAR_STEP + 4 : 0);
        }

        private float[] hsb() {
            int c = value.getAsInt();
            return java.awt.Color.RGBtoHSB((c >> 16) & 0xFF, (c >> 8) & 0xFF, c & 0xFF, null);
        }

        @Override
        void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a) {
            int c = value.getAsInt();
            String hex = String.format(Locale.ROOT, "#%06X", c & 0xFFFFFF);
            float hexWidth = Style3Kit.width(REGULAR, SMALL, hex);
            label(kit, x, y + 9.5f, w - hexWidth - 34, a);
            float dotX = x + w - PAD - 4.5f;
            kit.circle(dotX, y + 9.5f, 4.5f, argb(0xFFFFFF, 60 * a));
            kit.circle(dotX, y + 9.5f, 3.6f, argb(c, 255 * a));
            kit.text(REGULAR, SMALL, hex, dotX - 9 - hexWidth, y + 9.5f, argb(0xFFFFFF, 165 * a));
            if (!open) {
                return;
            }
            float[] hsb = hsb();
            float left = x + PAD;
            float barW = w - 2 * PAD;
            for (int bar = 0; bar < 3; bar++) {
                float top = y + 19 + bar * BAR_STEP + 2;
                int steps = 24;
                for (int i = 0; i < steps; i++) {
                    float t0 = i / (float) steps;
                    float t1 = (i + 1) / (float) steps;
                    float mid = (t0 + t1) / 2;
                    int rgb = switch (bar) {
                        case 0 -> java.awt.Color.HSBtoRGB(mid, 1, 1);
                        case 1 -> java.awt.Color.HSBtoRGB(hsb[0], mid, Math.max(0.35f, hsb[2]));
                        default -> java.awt.Color.HSBtoRGB(hsb[0], hsb[1], mid);
                    };
                    kit.fill(left + barW * t0, top, barW * (t1 - t0) + 0.3f, BAR, argb(rgb, 235 * a));
                }
                kit.outline(left, top, barW, BAR, 2, argb(0xFFFFFF, 30 * a));
                float share = hsb[bar];
                kit.circle(left + barW * share, top + BAR / 2, 3.2f, argb(0xFFFFFF, 250 * a));
                kit.circle(left + barW * share, top + BAR / 2, 2.0f, argb(c, 255 * a));
            }
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return;
            }
            if (my < y + 19) {
                open = !open;
                return;
            }
            dragging = Math.max(0, Math.min(2, (int) ((my - y - 19) / BAR_STEP)));
            drag(mx, my, x, y, w);
        }

        @Override
        void drag(double mx, double my, float x, float y, float w) {
            if (dragging < 0) {
                return;
            }
            float share = (float) Math.max(0, Math.min(1, (mx - x - PAD) / (w - 2 * PAD)));
            float[] hsb = hsb();
            hsb[dragging] = dragging == 0 ? Math.min(share, 0.999f) : share;
            int alpha = value.getAsInt() & 0xFF000000;
            set.accept(alpha | java.awt.Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]) & 0xFFFFFF);
        }

        @Override
        void release() {
            dragging = -1;
        }
    }

    /** A key: a chip at the right that waits for the next key once pressed. */
    static final class Key extends Line {
        private final IntSupplier value;
        private final IntConsumer set;
        private boolean waiting;

        Key(Setting<?> setting, IntSupplier value, IntConsumer set, MenuWidgetHost host) {
            super(setting, host, null);
            this.value = value;
            this.set = set;
        }

        @Override
        float height(float width) {
            return 19;
        }

        @Override
        void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a) {
            int code = value.getAsInt();
            String text = waiting ? host.widgetText("press")
                : code == KeyBindSetting.UNBOUND ? host.widgetText("unbound") : SettingRows.keyName(code);
            float chip = Math.max(22, Style3Kit.width(REGULAR, SMALL, text) + 12);
            float chipX = x + w - PAD - chip;
            float chipY = y + (h - 11) / 2;
            label(kit, x, y + h / 2, chipX - x - 2 * PAD, a);
            kit.rect(chipX, chipY, chip, 11, 3, argb(waiting ? kit.accent : 0x000000, (waiting ? 55 : 80) * a));
            kit.outline(chipX, chipY, chip, 11, 3, argb(waiting ? kit.accent : 0xFFFFFF, (waiting ? 150 : 22) * a));
            kit.centred(REGULAR, SMALL, text, chipX + chip / 2, chipY + 5.5f,
                argb(waiting ? kit.accent : 0xFFFFFF, (waiting ? 240 : 195) * a));
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (waiting) {
                set.accept(button);
                waiting = false;
            } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                waiting = true;
            } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                set.accept(KeyBindSetting.UNBOUND);
            }
        }

        @Override
        boolean listening() {
            return waiting;
        }

        @Override
        boolean key(int key) {
            if (!waiting) {
                return false;
            }
            if (key != GLFW.GLFW_KEY_ESCAPE) {
                set.accept(key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_BACKSPACE ? KeyBindSetting.UNBOUND : key);
            }
            waiting = false;
            return true;
        }

        @Override
        void release() {
            waiting = false;
        }
    }

    /** A text: a field across the card, typed into once pressed; Enter or a press elsewhere keeps it. */
    static final class Text extends Line {
        private final StringSetting text;
        private final StringBuilder editing = new StringBuilder();
        private boolean typing;

        Text(StringSetting text, MenuWidgetHost host) {
            super(text, host, null);
            this.text = text;
        }

        @Override
        float height(float width) {
            return 30;
        }

        @Override
        void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a) {
            label(kit, x, y + 8, w - 2 * PAD, a);
            float fieldY = y + 15;
            kit.rect(x + PAD, fieldY, w - 2 * PAD, 11, 3, argb(0x000000, 80 * a));
            kit.outline(x + PAD, fieldY, w - 2 * PAD, 11, 3, argb(typing ? kit.accent : 0xFFFFFF, (typing ? 120 : 22) * a));
            String shown = typing ? editing.toString() : text.value();
            String fitted = shown;
            while (!fitted.isEmpty() && Style3Kit.width(REGULAR, SMALL, fitted) > w - 4 * PAD) {
                fitted = fitted.substring(1);
            }
            kit.text(REGULAR, SMALL, fitted, x + PAD + 5, fieldY + 5.5f, argb(0xFFFFFF, (typing ? 240 : 170) * a));
            if (typing && System.currentTimeMillis() / 500 % 2 == 0) {
                float caret = x + PAD + 5 + Style3Kit.width(REGULAR, SMALL, fitted) + 0.8f;
                kit.fill(caret, fieldY + 2.5f, 0.8f, 6, argb(kit.accent, 240 * a));
            }
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (!typing) {
                typing = true;
                editing.setLength(0);
                editing.append(text.value());
            }
        }

        @Override
        boolean listening() {
            return typing;
        }

        @Override
        boolean key(int key) {
            if (!typing) {
                return false;
            }
            switch (key) {
                case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> commit();
                case GLFW.GLFW_KEY_ESCAPE -> typing = false;
                case GLFW.GLFW_KEY_BACKSPACE -> {
                    if (!editing.isEmpty()) {
                        editing.setLength(editing.length() - 1);
                    }
                }
                default -> {
                    return true;
                }
            }
            return true;
        }

        @Override
        boolean type(int codePoint) {
            if (!typing || Character.isISOControl(codePoint) || editing.length() >= text.maxLength()) {
                return typing;
            }
            editing.appendCodePoint(codePoint);
            return true;
        }

        private void commit() {
            text.set(editing.toString());
            typing = false;
        }

        @Override
        void release() {
        }

        void stop() {
            if (typing) {
                commit();
            }
        }
    }

    /** An action, or a page of its own: the name and an arrow. */
    static final class Button extends Line {
        private final Runnable press;

        Button(Setting<?> setting, Runnable press, MenuWidgetHost host) {
            super(setting, host, null);
            this.press = press;
        }

        @Override
        float height(float width) {
            return 19;
        }

        @Override
        void body(Style3Kit kit, float x, float y, float w, float h, double mx, double my, float a) {
            kit.text(BOLD, LABEL, Style3Kit.fit(BOLD, LABEL, label(), w - 30), x + PAD, y + h / 2,
                argb(0xFFFFFF, (175 + hover * 70) * a));
            float cx = x + w - PAD - 3;
            float cy = y + h / 2;
            int ink = argb(hover > 0.5f ? kit.accent : 0xFFFFFF, (140 + hover * 100) * a);
            dev.kuruma.render.Draw.line(kit.graphics, cx - 1.5f, cy - 2.8f, cx + 1.3f, cy, 1.0f, ink);
            dev.kuruma.render.Draw.line(kit.graphics, cx + 1.3f, cy, cx - 1.5f, cy + 2.8f, 1.0f, ink);
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                press.run();
            }
        }
    }
}
