package dev.kuruma.gui.strange.legacy;

import dev.kuruma.api.client.Sounds.InterfaceEvent;
import com.mojang.blaze3d.platform.InputConstants;
import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.DynamicSelectSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.render.GuiTexture;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import org.lwjgl.glfw.GLFW;

/** The rows of every setting type, drawn and handled as the reference's settings. */
final class Rows {

    private static final GuiTexture BIND = Paint.texture("b_s");
    private static final GuiTexture STRING = Paint.texture("t_s");
    private static final GuiTexture DROPDOWN = Paint.texture("m_d");
    private static final GuiTexture SHADE = Paint.texture("c_bg");
    private static final GuiTexture HUE = Paint.texture("hue");
    /** Mouse buttons are codes below this, keys above. */
    private static final int MOUSE_BUTTONS = 8;

    private Rows() {
    }

    /**
     * The rows of a feature's settings, flattened: groups have no row of their own (the
     * reference has none) except toggle groups, whose switch is a row; their settings follow.
     */
    static List<Row> of(List<Setting<?>> settings, StrangeLegacyScreen screen) {
        List<Row> rows = new ArrayList<>();
        for (Setting<?> setting : settings) {
            Row row = switch (setting) {
                case GroupSetting group -> group.hasToggle() ? new Toggle(group, group::value, group::set, screen) : null;
                case ActionSetting action -> new Button(action, action::invoke, "", screen);
                case BooleanSetting bool -> new Toggle(bool, bool::get, bool::set, screen);
                case IntSetting number -> new Slider(number, number::get, value -> number.set(Math.round(value)),
                    number.min(), number.max(), true, screen);
                case FloatSetting number -> new Slider(number, number::get, number::set, number.min(), number.max(), false, screen);
                case EnumSetting<?> choice -> enumRow(choice, screen);
                case DynamicSelectSetting choice -> new Mode(choice, () -> labels(choice, screen), () -> index(choice),
                    i -> choice.set(choice.options().get(i).id()), screen);
                case MultiSelectSetting<?> choice -> multiRow(choice, screen);
                case KeyBindSetting bind -> new Bind(bind, screen);
                case StringSetting text -> new Text(text, screen);
                case ColorSetting color -> new Hue(color, color::get, color::set, screen.lang(color.nameKey()), screen);
                case MultiColorSetting colors -> null;
                case dev.kuruma.api.setting.ItemThemesSetting items -> new Button(items, () -> screen.openItemThemes(items),
                    screen.lang("gui.strange_legacy.items.open"), screen);
                default -> null;
            };
            if (row != null) {
                rows.add(row);
            } else if (setting instanceof MultiColorSetting colors) {
                // One colour row per slot, as the reference has one per colour.
                for (int slot = 0; slot < MultiColor.SLOTS; slot++) {
                    final int index = slot;
                    rows.add(new Hue(colors, () -> colors.value().get(index),
                        argb -> colors.set(colors.value().with(index, argb)),
                        screen.lang(colors.nameKey()) + " " + (slot + 1), screen));
                }
            }
        }
        return rows;
    }

    private static <E extends Enum<E>> Row enumRow(EnumSetting<E> choice, StrangeLegacyScreen screen) {
        return new Mode(choice, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.options()) {
                labels.add(screen.lang(choice.optionKey(option)));
            }
            return labels;
        }, () -> choice.options().indexOf(choice.value()), i -> choice.set(choice.options().get(i)), screen);
    }

    private static <E extends Enum<E>> Row multiRow(MultiSelectSetting<E> choice, StrangeLegacyScreen screen) {
        return new Multi(choice, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.value().allowedOptions()) {
                labels.add(screen.lang(choice.optionKey(option)));
            }
            return labels;
        }, i -> choice.contains(choice.value().allowedOptions().get(i)),
            i -> choice.toggle(choice.value().allowedOptions().get(i)), screen);
    }

    private static List<String> labels(DynamicSelectSetting choice, StrangeLegacyScreen screen) {
        List<String> labels = new ArrayList<>();
        for (SelectOption option : choice.options()) {
            labels.add(screen.lang(option.labelKey()));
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

    static String keyName(int code) {
        if (code < 0) {
            return "null";
        }
        InputConstants.Type type = code < MOUSE_BUTTONS ? InputConstants.Type.MOUSE : InputConstants.Type.KEYSYM;
        return type.getOrCreate(code).getDisplayName().getString();
    }

    // --- checkbox --------------------------------------------------------------------------------

    static final class Toggle extends Row {
        private final Supplier<Boolean> value;
        private final java.util.function.Consumer<Boolean> set;

        Toggle(Setting<?> setting, Supplier<Boolean> value, java.util.function.Consumer<Boolean> set,
               StrangeLegacyScreen screen) {
            super(setting, screen);
            this.value = value;
            this.set = set;
        }

        @Override
        void draw(Paint paint, float x, float y, double mouseX, double mouseY) {
            paint.text(TEXT, fittedName(80), x + 6, y + 11, paint.text());
            paint.rect(x + 88, y + 4, 10, 10, 1.5f, paint.control());
            if (value.get()) {
                paint.rect(x + 90, y + 6, 6, 6, 1, paint.text());
            }
        }

        @Override
        void click(double mouseX, double mouseY, float x, float y, int button) {
            if (inside(mouseX, mouseY, x + 88, y + 4, 10, 10)) {
                boolean enabled = !value.get();
                screen.interfaceSound(InterfaceEvent.toggle(enabled));
                set.accept(enabled);
            }
        }
    }

    // --- button ----------------------------------------------------------------------------------

    /** The reference's button row: the name, then a bar-coloured control with its label and a gear. */
    static final class Button extends Row {
        private static final GuiTexture GEAR = Paint.texture("settings");
        private final Runnable action;
        private final String label;

        Button(Setting<?> setting, Runnable action, String label, StrangeLegacyScreen screen) {
            super(setting, screen);
            this.action = action;
            this.label = label;
        }

        @Override
        void draw(Paint paint, float x, float y, double mouseX, double mouseY) {
            paint.text(TEXT, fittedName(50), x + 6, y + 11, paint.text());
            paint.rect(x + 58, y + 4, 40, 10, 1.5f, paint.control());
            paint.image(GEAR, x + 88, y + 4, 10, 10, paint.text());
            paint.text(TEXT, cut(label, VALUE_CHARS), x + 61, y + 11, paint.text());
        }

        @Override
        void click(double mouseX, double mouseY, float x, float y, int button) {
            if (button == 0 && inside(mouseX, mouseY, x + 58, y + 4, 40, 10)) {
                action.run();
            }
        }
    }

    // --- slider ----------------------------------------------------------------------------------

    static final class Slider extends Row {
        private static final float SIZE = 94;
        private final Supplier<? extends Number> value;
        private final java.util.function.Consumer<Float> set;
        private final float min;
        private final float max;
        private final boolean whole;
        private final boolean stepped;
        private boolean sliding;
        private float shown = Float.NaN;

        Slider(Setting<?> setting, Supplier<? extends Number> value, java.util.function.Consumer<Float> set,
               float min, float max, boolean whole, StrangeLegacyScreen screen) {
            super(setting, screen);
            this.value = value;
            this.set = set;
            this.min = min;
            this.max = max;
            this.whole = whole;
            this.stepped = setting instanceof FloatSetting floating && floating.decimalPlaces() >= 0;
        }

        @Override
        void draw(Paint paint, float x, float y, double mouseX, double mouseY) {
            if (sliding) {
                float picked = min + (float) (mouseX - x - 4) / SIZE * (max - min);
                picked = Math.clamp(picked, min, max);
                // The setting owns its step. Continuous sliders retain the reference's hundredths.
                set.accept(whole ? Math.round(picked) : stepped ? picked : Math.round(picked * 100) / 100f);
            }
            float current = value.get().floatValue();
            float target = (current - min) / (max - min) * SIZE;
            shown = Float.isNaN(shown) ? target : screen.ease(shown, target, 0.3f);
            String number = whole ? Integer.toString(Math.round(current)) : format(current);
            paint.text(TEXT, fittedName(84 - Paint.width(TEXT, number)), x + 5, y + 8, paint.text());
            paint.text(TEXT, number, x + 90, y + 8, paint.text());
            paint.rect(x + 4, y + 12, SIZE, 6, 1.5f, paint.control());
            paint.rect(x + 5, y + 13, shown - 2, 4, 1, paint.text());
            paint.rect(x + 1 + shown, y + 12, 3, 6, 1, paint.text());
        }

        private static String format(float value) {
            float rounded = Math.round(value * 100) / 100f;
            return Float.toString(rounded);
        }

        @Override
        void click(double mouseX, double mouseY, float x, float y, int button) {
            if (inside(mouseX, mouseY, x + 4, y + 12, SIZE, 6)) {
                sliding = true;
            }
        }

        @Override
        void release() {
            sliding = false;
        }
    }

    // --- single choice ---------------------------------------------------------------------------

    static final class Mode extends Row {
        private final Supplier<List<String>> labels;
        private final Supplier<Integer> selected;
        private final java.util.function.IntConsumer select;
        private boolean opened;

        Mode(Setting<?> setting, Supplier<List<String>> labels, Supplier<Integer> selected,
             java.util.function.IntConsumer select, StrangeLegacyScreen screen) {
            super(setting, screen);
            this.labels = labels;
            this.selected = selected;
            this.select = select;
        }

        @Override
        float extra() {
            return opened ? labels.get().size() * 6 : 0;
        }

        @Override
        void draw(Paint paint, float x, float y, double mouseX, double mouseY) {
            List<String> options = labels.get();
            int current = selected.get();
            paint.text(TEXT, fittedName(50), x + 6, y + 11, paint.text());
            paint.rect(x + 58, y + 4, 40, 10 + (opened ? options.size() * 6 + 5 : 0), 1.5f, paint.control());
            paint.image(DROPDOWN, x + 87, y + 3, 12, 12, paint.text());
            String shown = current >= 0 && current < options.size() ? options.get(current) : "";
            paint.text(TEXT, cut(shown, VALUE_CHARS), x + 61, y + 11, paint.text());
            if (opened) {
                for (int i = 0; i < options.size(); i++) {
                    int color = i == current ? paint.text() : Paint.alpha(paint.text(), 90);
                    paint.text(TEXT, cut(options.get(i), 10), x + 61, y + 21 + i * 6, color);
                }
            }
        }

        @Override
        void click(double mouseX, double mouseY, float x, float y, int button) {
            if (inside(mouseX, mouseY, x + 58, y + 4, 40, 10)) {
                opened = !opened;
            }
            if (opened) {
                int count = labels.get().size();
                for (int i = 0; i < count; i++) {
                    if (inside(mouseX, mouseY, x + 58, y + 16 + i * 6, 40, 6)) {
                        select.accept(i);
                    }
                }
            }
        }
    }

    // --- several choices -------------------------------------------------------------------------

    static final class Multi extends Row {
        private final Supplier<List<String>> labels;
        private final java.util.function.IntPredicate chosen;
        private final java.util.function.IntConsumer toggle;
        private boolean opened;

        Multi(Setting<?> setting, Supplier<List<String>> labels, java.util.function.IntPredicate chosen,
              java.util.function.IntConsumer toggle, StrangeLegacyScreen screen) {
            super(setting, screen);
            this.labels = labels;
            this.chosen = chosen;
            this.toggle = toggle;
        }

        @Override
        float extra() {
            return opened ? labels.get().size() * 6 : 0;
        }

        @Override
        void draw(Paint paint, float x, float y, double mouseX, double mouseY) {
            List<String> options = labels.get();
            paint.text(TEXT, fittedName(50), x + 6, y + 11, paint.text());
            paint.rect(x + 58, y + 4, 40, 10 + (opened ? options.size() * 6 + 5 : 0), 1.5f, paint.control());
            paint.text(TEXT, screen.lang("gui.strange_legacy.choose"), x + 63, y + 11, paint.text());
            paint.rect(x + 60, y + 6, 2, 6, 1, paint.text());
            paint.image(DROPDOWN, x + 87, y + 3, 12, 12, paint.text());
            if (opened) {
                for (int i = 0; i < options.size(); i++) {
                    int color = chosen.test(i) ? paint.text() : Paint.alpha(paint.text(), 90);
                    paint.text(TEXT, cut(options.get(i), 10), x + 61, y + 21 + i * 6, color);
                }
            }
        }

        @Override
        void click(double mouseX, double mouseY, float x, float y, int button) {
            if (inside(mouseX, mouseY, x + 58, y + 4, 40, 10)) {
                opened = !opened;
            }
            if (opened) {
                int count = labels.get().size();
                for (int i = 0; i < count; i++) {
                    if (inside(mouseX, mouseY, x + 58, y + 16 + i * 6, 40, 6)) {
                        screen.interfaceSound(InterfaceEvent.toggle(!chosen.test(i)));
                        toggle.accept(i);
                    }
                }
            }
        }
    }

    // --- key -------------------------------------------------------------------------------------

    static final class Bind extends Row {
        private final KeyBindSetting bind;
        private boolean active;

        Bind(KeyBindSetting bind, StrangeLegacyScreen screen) {
            super(bind, screen);
            this.bind = bind;
        }

        @Override
        void draw(Paint paint, float x, float y, double mouseX, double mouseY) {
            paint.text(TEXT, fittedName(50), x + 6, y + 11, paint.text());
            paint.rect(x + 58, y + 4, 40, 10, 1.5f, paint.control());
            paint.image(BIND, x + 89, y + 5, 8, 8, paint.text());
            String shown = active ? screen.lang("gui.strange_legacy.press")
                : cut(keyName(bind.value()).toUpperCase(Locale.ROOT), VALUE_CHARS);
            paint.text(TEXT, shown, x + 61, y + 11, paint.text());
        }

        @Override
        void click(double mouseX, double mouseY, float x, float y, int button) {
            if (inside(mouseX, mouseY, x + 58, y + 4, 40, 10)) {
                active = !active;
            } else if (active) {
                // As the reference, a listening key takes the next mouse button pressed elsewhere.
                bind.set(button);
                active = false;
            }
        }

        @Override
        boolean key(int key) {
            if (!active) {
                return false;
            }
            bind.set(key == GLFW.GLFW_KEY_DELETE ? KeyBindSetting.UNBOUND : key);
            active = false;
            return true;
        }

        @Override
        boolean listening() {
            return active;
        }
    }

    // --- text ------------------------------------------------------------------------------------

    static final class Text extends Row {
        private final StringSetting text;
        private boolean active;

        Text(StringSetting text, StrangeLegacyScreen screen) {
            super(text, screen);
            this.text = text;
        }

        @Override
        void draw(Paint paint, float x, float y, double mouseX, double mouseY) {
            paint.text(TEXT, fittedName(50), x + 6, y + 11, paint.text());
            paint.rect(x + 58, y + 4, 40, 10, 1.5f, paint.control());
            paint.image(STRING, x + 89, y + 5, 8, 8, paint.text());
            String value = text.value();
            String shown = value.isEmpty() && !active ? "..."
                : value + (active ? (System.currentTimeMillis() % 1000 >= 500 ? " " : "_") : " ");
            paint.text(TEXT, cut(shown, VALUE_CHARS), x + 61, y + 11, paint.text());
        }

        @Override
        void click(double mouseX, double mouseY, float x, float y, int button) {
            active = inside(mouseX, mouseY, x + 58, y + 4, 40, 10) && !active;
        }

        @Override
        boolean key(int key) {
            if (!active) {
                return false;
            }
            if (key == GLFW.GLFW_KEY_BACKSPACE && !text.value().isEmpty()) {
                text.set(text.value().substring(0, text.value().length() - 1));
            }
            return key == GLFW.GLFW_KEY_BACKSPACE;
        }

        @Override
        boolean type(int codePoint) {
            if (!active || codePoint < 32 || codePoint == 127) {
                return false;
            }
            String typed = text.value() + Character.toString(codePoint);
            if (typed.length() <= text.maxLength()) {
                text.set(typed);
            }
            return true;
        }

        @Override
        boolean listening() {
            return active;
        }
    }

    // --- colour ----------------------------------------------------------------------------------

    static final class Hue extends Row {
        private static final float SIZE = 82;
        private final Supplier<Integer> value;
        private final java.util.function.IntConsumer set;
        private final String label;
        private boolean opened;
        private boolean slidingHue;
        private boolean slidingShade;
        private float shownHue = Float.NaN;

        Hue(Setting<?> setting, Supplier<Integer> value, java.util.function.IntConsumer set, String label,
            StrangeLegacyScreen screen) {
            super(setting, screen);
            this.value = value;
            this.set = set;
            this.label = label;
        }

        @Override
        String name() {
            return label;
        }

        @Override
        float extra() {
            return opened ? 80 : 0;
        }

        private float[] hsb() {
            int argb = value.get();
            return Color.RGBtoHSB(argb >> 16 & 0xFF, argb >> 8 & 0xFF, argb & 0xFF, null);
        }

        private void store(float hue, float saturation, float brightness) {
            int alpha = value.get() & 0xFF000000;
            set.accept(alpha | Color.HSBtoRGB(hue, saturation, brightness) & 0xFFFFFF);
        }

        @Override
        void draw(Paint paint, float x, float y, double mouseX, double mouseY) {
            float[] hsb = hsb();
            float colorX = x + 5;
            float colorY = y + 16;
            if (slidingShade) {
                float saturation = Math.clamp((float) (mouseX - (colorX + 5)) / SIZE, 0, 1);
                float brightness = 1 - Math.clamp((float) (mouseY - (colorY + 5)) / 60f, 0, 1);
                store(hsb[0], saturation, brightness);
                hsb = hsb();
            }
            if (slidingHue) {
                float hue = Math.clamp((float) (mouseX - x - 10), 0, SIZE) / SIZE;
                store(hue, hsb[1], hsb[2]);
                hsb = hsb();
            }
            float target = hsb[0] * SIZE;
            shownHue = Float.isNaN(shownHue) ? target : screen.ease(shownHue, target, 0.15f);
            paint.text(TEXT, fittedName(80), x + 6, y + 11, paint.text());
            paint.rect(x + 88, y + 4, 10, 10, 1.5f, paint.control());
            paint.rect(x + 90, y + 6, 6, 6, 1, 0xFF000000 | value.get());
            if (opened) {
                paint.rect(colorX, colorY, 92, 78, 2.5f, paint.control());
                paint.rect(colorX + 5, colorY + 5, SIZE, 60, 1.5f, 0xFF000000 | Color.HSBtoRGB(hsb[0], 1, 1));
                paint.image(SHADE, colorX + 5, colorY + 5, SIZE, 60, 0xFFFFFFFF);
                float circleX = colorX + 5 + hsb[1] * SIZE - 3;
                float circleY = colorY + 5 + (1 - hsb[2]) * 60 - 3;
                paint.border(circleX, circleY, 6, 6, 2, 0.3f, 0xFFFFFFFF);
                paint.image(HUE, colorX + 5, colorY + 69, SIZE, 4, 0xFFFFFFFF);
                paint.border(colorX + 5 - 3 + shownHue, colorY + 69 - 1, 6, 6, 2, 0.3f, 0xFFFFFFFF);
            }
        }

        @Override
        void click(double mouseX, double mouseY, float x, float y, int button) {
            if (inside(mouseX, mouseY, x + 88, y + 4, 10, 10)) {
                opened = !opened;
                return;
            }
            if (opened) {
                float colorX = x + 5;
                float colorY = y + 16;
                if (inside(mouseX, mouseY, colorX + 5, colorY + 5, SIZE, 60)) {
                    slidingShade = true;
                }
                if (inside(mouseX, mouseY, colorX + 5, colorY + 69, SIZE, 4)) {
                    slidingHue = true;
                }
            }
        }

        @Override
        void release() {
            slidingHue = false;
            slidingShade = false;
        }
    }
}
