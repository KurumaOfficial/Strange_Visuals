package dev.kuruma.gui.style5;

import static dev.kuruma.gui.style5.Style5Kit.MEDIUM;
import static dev.kuruma.gui.style5.Style5Kit.REGULAR;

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
 * The rows of style 5's settings cards (ADR-0489), as the reference's pinned cards lay them out: the name at the left
 * and the control at the right of one line - a switch, a value chip that steps through the options, a key chip, a
 * colour swatch, a text field - a number with its value in an accent chip and a track under the line, an action a
 * button across the card. Units are the menu's (a third of the reference's).
 */
final class Style5Rows {

    /** The height of one line, 34 in the reference. */
    static final float ROW = 11.33f;
    private static final float LABEL = 3.9f;
    private static final float SMALL = 3.6f;

    private Style5Rows() {
    }

    /** One row per setting of {@code settings}; a colour of several slots gets one per slot. */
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

    static boolean inside(double px, double py, float x, float y, float w, float h) {
        return px >= x && py >= y && px < x + w && py < y + h;
    }

    /** One row of a card. Positions are in the menu's own units; {@code y} is the row's top. */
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

        float height(float width) {
            return ROW;
        }

        void draw(Style5Kit kit, float x, float y, float w, double mx, double my, boolean over) {
            hover = host.ease(hover, over ? 1 : 0, 0.3f);
            body(kit, x, y, w, mx, my);
        }

        abstract void body(Style5Kit kit, float x, float y, float w, double mx, double my);

        /** The name on the line's middle, cut to {@code room}. */
        void label(Style5Kit kit, float x, float y, float room) {
            kit.text(REGULAR, LABEL, Style5Kit.fit(REGULAR, LABEL, label(), Math.max(9, room)), x, y + 2.67f,
                kit.a(Style5Kit.mix(Style5Kit.TEXT3, Style5Kit.TEXT, hover), 255));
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

    /** A group without a switch: its name over the rows that follow, with a hairline. */
    static final class Heading extends Line {
        Heading(Setting<?> setting, MenuWidgetHost host) {
            super(setting, host, null);
        }

        @Override
        float height(float width) {
            return 8;
        }

        @Override
        void body(Style5Kit kit, float x, float y, float w, double mx, double my) {
            String text = label().toUpperCase(Locale.ROOT);
            kit.text(MEDIUM, 3.2f, text, x, y + 3.5f, kit.a(Style5Kit.MUTED, 255));
            float end = x + 3 + Style5Kit.width(MEDIUM, 3.2f, text);
            kit.fill(end, y + 3.5f, Math.max(0, x + w - end), 0.34f, kit.hl(16));
        }
    }

    /** On or off: a switch at the right. */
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
        void body(Style5Kit kit, float x, float y, float w, double mx, double my) {
            float target = value.getAsBoolean() ? 1 : 0;
            on = on < 0 ? target : host.ease(on, target, 0.25f);
            label(kit, x, y, w - 16);
            kit.toggle(x + w - 12, y + 0.33f, on);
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

    /** A number: its value in an accent chip at the right, a track under the line. */
    static final class Slider extends Line {
        private final Supplier<? extends Number> value;
        private final Consumer<Float> set;
        private final float min;
        private final float max;
        private final int places;
        private boolean dragging;
        private float grab;
        private float shown = -1;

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
            return 12.67f;
        }

        private float share() {
            return max <= min ? 0 : Math.max(0, Math.min(1, (value.get().floatValue() - min) / (max - min)));
        }

        private String valueText() {
            float v = value.get().floatValue();
            return places <= 0 ? Integer.toString(Math.round(v)) : String.format(Locale.ROOT, "%." + places + "f", v);
        }

        @Override
        void body(Style5Kit kit, float x, float y, float w, double mx, double my) {
            String text = valueText();
            float chip = Style5Kit.width(MEDIUM, SMALL, text) + 4;
            label(kit, x, y, w - chip - 4);
            kit.valueChip(x + w, y, text);
            grab = host.ease(grab, dragging ? 1 : 0, 0.3f);
            shown = shown < 0 || dragging ? share() : host.ease(shown, share(), 0.3f);
            kit.track(x, y + 8.83f, w, shown, grab);
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && my >= y + 5.5f) {
                dragging = true;
                drag(mx, my, x, y, w);
            }
        }

        @Override
        void drag(double mx, double my, float x, float y, float w) {
            if (!dragging) {
                return;
            }
            float inset = 2.67f;
            float share = (float) Math.max(0, Math.min(1, (mx - x - inset) / (w - 2 * inset)));
            set.accept(min + (max - min) * share);
        }

        @Override
        void release() {
            dragging = false;
        }
    }

    /** One of several: a value chip that steps to the next option (the previous with a right press). */
    static final class Choice extends Line {
        private final Supplier<List<String>> labels;
        private final IntSupplier selected;
        private final IntConsumer select;

        Choice(Setting<?> setting, Supplier<List<String>> labels, IntSupplier selected, IntConsumer select,
               MenuWidgetHost host) {
            super(setting, host, null);
            this.labels = labels;
            this.selected = selected;
            this.select = select;
        }

        private String current() {
            List<String> options = labels.get();
            int i = selected.getAsInt();
            return i >= 0 && i < options.size() ? options.get(i) : host.widgetText("choose");
        }

        @Override
        void body(Style5Kit kit, float x, float y, float w, double mx, double my) {
            String value = Style5Kit.fit(MEDIUM, SMALL, current(), w * 0.55f);
            float chip = Style5Kit.chipWidth(value);
            label(kit, x, y, w - chip - 3.33f);
            kit.chip(x + w, y + 2.67f, value, hover);
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            List<String> options = labels.get();
            if (options.isEmpty()) {
                return;
            }
            int step = button == GLFW.GLFW_MOUSE_BUTTON_RIGHT ? options.size() - 1 : 1;
            select.accept((Math.max(0, selected.getAsInt()) + step) % options.size());
            host.interfaceSound(InterfaceEvent.CATEGORY_SWITCH);
        }
    }

    /** Any number of several: small chips under the name that light up one by one. */
    static final class Multi extends Line {
        private static final float CHIP_H = 6;
        private final Supplier<List<String>> labels;
        private final IntPredicate on;
        private final IntConsumer toggle;

        Multi(Setting<?> setting, Supplier<List<String>> labels, IntPredicate on, IntConsumer toggle, MenuWidgetHost host) {
            super(setting, host, null);
            this.labels = labels;
            this.on = on;
            this.toggle = toggle;
        }

        private static float chipWidth(String option) {
            return Style5Kit.width(MEDIUM, 3.3f, option) + 4.67f;
        }

        private static int rows(List<String> options, float available) {
            int rows = 1;
            float used = 0;
            for (String option : options) {
                float chip = Math.min(chipWidth(option), available);
                if (used + chip > available && used > 0) {
                    rows++;
                    used = 0;
                }
                used += chip + 1.67f;
            }
            return rows;
        }

        @Override
        float height(float width) {
            return 7.33f + rows(labels.get(), width) * (CHIP_H + 1.67f) + 1.33f;
        }

        @Override
        void body(Style5Kit kit, float x, float y, float w, double mx, double my) {
            label(kit, x, y, w);
            List<String> options = labels.get();
            float used = 0;
            float row = y + 7.33f;
            for (int i = 0; i < options.size(); i++) {
                String option = options.get(i);
                float chip = Math.min(chipWidth(option), w);
                if (used + chip > w && used > 0) {
                    used = 0;
                    row += CHIP_H + 1.67f;
                }
                boolean active = on.test(i);
                boolean over = inside(mx, my, x + used, row, chip, CHIP_H);
                kit.rect(x + used, row, chip, CHIP_H, 2, active ? kit.acc(28) : kit.hl(over ? 16 : 10));
                kit.outline(x + used, row, chip, CHIP_H, 2, active ? kit.acc(110) : kit.hl(over ? 50 : 24));
                kit.centred(MEDIUM, 3.3f, Style5Kit.fit(MEDIUM, 3.3f, option, chip - 2), x + used + chip / 2, row + 3,
                    active ? kit.acc(255) : kit.a(Style5Kit.TEXT3, 255));
                used += chip + 1.67f;
            }
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return;
            }
            List<String> options = labels.get();
            float used = 0;
            float row = y + 7.33f;
            for (int i = 0; i < options.size(); i++) {
                float chip = Math.min(chipWidth(options.get(i)), w);
                if (used + chip > w && used > 0) {
                    used = 0;
                    row += CHIP_H + 1.67f;
                }
                if (inside(mx, my, x + used, row, chip, CHIP_H)) {
                    toggle.accept(i);
                    return;
                }
                used += chip + 1.67f;
            }
        }
    }

    /** A colour: a swatch at the right; pressed, hue, saturation and brightness bars open under the line. */
    static final class Colour extends Line {
        private static final float BAR = 2.67f;
        private static final float BAR_STEP = 5;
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
            return ROW + (open ? 3 * BAR_STEP + 1 : 0);
        }

        private float[] hsb() {
            int c = value.getAsInt();
            return java.awt.Color.RGBtoHSB((c >> 16) & 0xFF, (c >> 8) & 0xFF, c & 0xFF, null);
        }

        @Override
        void body(Style5Kit kit, float x, float y, float w, double mx, double my) {
            int c = value.getAsInt();
            label(kit, x, y, w - 14);
            float sw = 8.67f;
            float sh = 4.67f;
            float sx = x + w - sw;
            float sy = y + 0.33f;
            kit.rect(sx, sy, sw, sh, 1.33f, kit.hl(10));
            kit.rect(sx, sy, sw, sh, 1.33f, kit.a(c, 255));
            kit.outline(sx, sy, sw, sh, 1.33f, open ? kit.acc(180) : kit.hl(28));
            if (!open) {
                return;
            }
            float[] hsb = hsb();
            for (int bar = 0; bar < 3; bar++) {
                float top = y + ROW - 2 + bar * BAR_STEP;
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
                    kit.fill(x + w * t0, top, w * (t1 - t0) + 0.2f, BAR, kit.a(rgb, 235));
                }
                kit.outline(x, top, w, BAR, 1, kit.hl(30));
                kit.circle(x + w * hsb[bar], top + BAR / 2, 1.6f, kit.a(Style5Kit.TEXT, 255));
                kit.circle(x + w * hsb[bar], top + BAR / 2, 1.0f, kit.a(c, 255));
            }
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return;
            }
            if (my < y + ROW - 2) {
                open = !open;
                return;
            }
            dragging = Math.max(0, Math.min(2, (int) ((my - y - ROW + 2) / BAR_STEP)));
            drag(mx, my, x, y, w);
        }

        @Override
        void drag(double mx, double my, float x, float y, float w) {
            if (dragging < 0) {
                return;
            }
            float share = (float) Math.max(0, Math.min(1, (mx - x) / w));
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

    /** A key: a value chip that waits for the next key once pressed; a right press clears it. */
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
        void body(Style5Kit kit, float x, float y, float w, double mx, double my) {
            int code = value.getAsInt();
            String text = waiting ? "..." : code == KeyBindSetting.UNBOUND ? "None" : SettingRows.keyName(code);
            float chip = Style5Kit.chipWidth(text);
            label(kit, x, y, w - chip - 3.33f);
            kit.chip(x + w, y + 2.67f, text, waiting ? 1 : hover);
            if (waiting) {
                kit.outline(x + w - chip, y + 2.67f - 4.33f, chip, 8.67f, 2, kit.acc(200));
            }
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

    /** A text: a field over the right part of the line, typed into once pressed; Enter or a press elsewhere keeps it. */
    static final class Text extends Line {
        private final StringSetting text;
        private final StringBuilder editing = new StringBuilder();
        private boolean typing;

        Text(StringSetting text, MenuWidgetHost host) {
            super(text, host, null);
            this.text = text;
        }

        @Override
        void body(Style5Kit kit, float x, float y, float w, double mx, double my) {
            float fw = w * 0.56f;
            float fx = x + w - fw;
            float fh = 7.33f;
            float fy = y + 2.67f - fh / 2;
            label(kit, x, y, w - fw - 3);
            kit.rect(fx, fy, fw, fh, 2, kit.hl(10));
            kit.outline(fx, fy, fw, fh, 2, typing ? kit.acc(150) : kit.hl(20));
            String shown = typing ? editing.toString() : text.value();
            String fitted = shown;
            while (!fitted.isEmpty() && Style5Kit.width(REGULAR, SMALL, fitted) > fw - 4.67f) {
                fitted = fitted.substring(1);
            }
            kit.text(REGULAR, SMALL, fitted, fx + 2.67f, y + 2.67f, kit.a(Style5Kit.TEXT2, 255));
            if (typing) {
                float blink = 0.35f + 0.65f * (0.5f + 0.5f * (float) Math.sin(System.currentTimeMillis() / 1000.0 * Math.PI * 2));
                float caret = fx + 2.67f + Style5Kit.width(REGULAR, SMALL, fitted) + 0.33f;
                kit.fill(caret, y + 0.67f, 0.34f, 4, kit.a(Style5Kit.TEXT2, 255 * blink));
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

        void stop() {
            if (typing) {
                commit();
            }
        }
    }

    /** An action, or a page of its own: an accent button across the card. */
    static final class Button extends Line {
        private final Runnable press;

        Button(Setting<?> setting, Runnable press, MenuWidgetHost host) {
            super(setting, host, null);
            this.press = press;
        }

        @Override
        void body(Style5Kit kit, float x, float y, float w, double mx, double my) {
            float bh = 7.33f;
            float by = y + 2.67f - bh / 2 + 0.33f;
            kit.rect(x, by, w, bh, 2, kit.acc(20 + 25 * hover));
            kit.outline(x, by, w, bh, 2, kit.acc(90 + 60 * hover));
            kit.centred(MEDIUM, 3.6f, Style5Kit.fit(MEDIUM, 3.6f, label(), w - 4), x + w / 2, by + bh / 2, kit.acc(255));
        }

        @Override
        void click(double mx, double my, float x, float y, float w, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                press.run();
            }
        }
    }
}
