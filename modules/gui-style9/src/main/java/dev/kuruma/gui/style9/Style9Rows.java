package dev.kuruma.gui.style9;

import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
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
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import org.lwjgl.glfw.GLFW;

/**
 * The lines under a feature of the style 9 menu, one per setting, as the reference's components:
 * a switch fills its line from the left in the header colour, a slider fills it to its value, a
 * choice steps on with the left button and back with the right, a group shows "+" or "-" and
 * unfolds its settings under it; the feature's key comes last.
 */
final class Style9Rows {

    private Style9Rows() {
    }

    /** The lines of {@code feature}'s settings, then its key when it has one. */
    static List<Style9Item> of(Feature feature, FeatureCatalog catalog, MenuWidgetHost host) {
        List<Style9Item> items = new ArrayList<>();
        Map<GroupSetting, Style9Item> groups = new HashMap<>();
        for (Setting<?> setting : feature.settingList()) {
            List<Style9Item> made = make(setting, host);
            for (Style9Item item : made) {
                Style9Item group = setting.group().map(groups::get).orElse(null);
                item.parent = group;
                item.depth = group == null ? 0 : group.depth + 1;
                items.add(item);
                if (setting instanceof GroupSetting kind && made.size() == 1) {
                    groups.put(kind, item);
                }
                if (item instanceof Choices list) {
                    // A list's options unfold under it.
                    items.addAll(list.options());
                }
            }
        }
        if (feature.bindable()) {
            items.add(new FeatureKey(feature, catalog, host));
        }
        return items;
    }

    private static List<Style9Item> make(Setting<?> setting, MenuWidgetHost host) {
        Style9Item item = switch (setting) {
            case GroupSetting group -> group.hasToggle()
                ? new Switch(group, group::value, group::set, true, host) : new Fold(group, host);
            case ActionSetting action -> new Button(action, action::invoke, host);
            case BooleanSetting bool -> new Switch(bool, bool::get, bool::set, false, host);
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
            case ColorSetting color -> new Style9ColorRow(color, color::get, color::set, null, host);
            case ItemThemesSetting items -> new Button(items, () -> host.openItemThemes(items), host);
            case MultiColorSetting colors -> null;
        };
        if (item != null) {
            return List.of(item);
        }
        // One colour line per slot, as the shared menus have one per colour.
        MultiColorSetting colors = (MultiColorSetting) setting;
        List<Style9Item> slots = new ArrayList<>();
        for (int slot = 0; slot < MultiColor.SLOTS; slot++) {
            final int index = slot;
            slots.add(new Style9ColorRow(colors, () -> colors.value().get(index),
                argb -> colors.set(colors.value().with(index, argb)), Integer.toString(slot + 1), host));
        }
        return slots;
    }

    private static <E extends Enum<E>> Style9Item enumChoice(EnumSetting<E> choice, MenuWidgetHost host) {
        return new Choice(choice, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.options()) {
                labels.add(host.lang(choice.optionKey(option)));
            }
            return labels;
        }, () -> choice.options().indexOf(choice.value()), i -> choice.set(choice.options().get(i)), host);
    }

    private static <E extends Enum<E>> Style9Item multiChoice(MultiSelectSetting<E> choice, MenuWidgetHost host) {
        List<E> options = choice.value().allowedOptions();
        List<Style9Item> lines = new ArrayList<>();
        Choices list = new Choices(choice, lines, host);
        for (E option : options) {
            Style9Item line = new Switch(null, () -> choice.contains(option), on -> choice.toggle(option), false, host) {
                @Override
                String name() {
                    return host.lang(choice.optionKey(option));
                }
            };
            line.parent = list;
            lines.add(line);
        }
        return list;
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

    /** "+" when folded, "-" when unfolded, at the right of a line, as the reference's groups. */
    static void foldMark(Style9Paint paint, boolean unfolded, float x, float y, float width, float textY) {
        String mark = unfolded ? "-" : "+";
        paint.line(mark, x + width - 4 - paint.width(mark), textY, paint.text());
    }

    /** A switch: a setting, a switch group or an option of a list. */
    static class Switch extends Style9Item {
        private final BooleanSupplier value;
        private final Consumer<Boolean> set;
        private final boolean folds;
        private boolean unfolded;
        private float fill = Float.NaN;

        Switch(Setting<?> setting, BooleanSupplier value, Consumer<Boolean> set, boolean folds, MenuWidgetHost host) {
            super(setting, host);
            this.value = value;
            this.set = set;
            this.folds = folds;
        }

        @Override
        boolean unfolded() {
            return folds && unfolded;
        }

        @Override
        void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
            boolean on = value.getAsBoolean();
            fill = Float.isNaN(fill) ? (on ? 1 : 0) : host.ease(fill, on ? 1 : 0, 0.3f);
            hover(inside(mouseX, mouseY, x, y, width, ROW));
            if (fill > 0.01f) {
                float left = x + 2 + depth * INDENT;
                paint.rect(left, y + 0.5f, Math.max((width - 1 - left + x) * fill, 2), ROW - 1, 0, paint.header());
            }
            paint.line(name(), textX(x), textY(y), paint.text());
            if (folds) {
                foldMark(paint, unfolded, x, y, width, textY(y));
            }
        }

        @Override
        boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                boolean on = !value.getAsBoolean();
                set.accept(on);
                host.interfaceSound(InterfaceEvent.toggle(on));
                return true;
            }
            if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT && folds) {
                unfolded = !unfolded;
                host.interfaceSound(InterfaceEvent.GROUP_OPEN);
                return true;
            }
            return false;
        }
    }

    /** A group without a switch: its name and "+" or "-". */
    static final class Fold extends Style9Item {
        private boolean unfolded;

        Fold(GroupSetting group, MenuWidgetHost host) {
            super(group, host);
        }

        @Override
        boolean unfolded() {
            return unfolded;
        }

        @Override
        void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
            hover(inside(mouseX, mouseY, x, y, width, ROW));
            paint.line(name(), textX(x), textY(y), paint.text());
            foldMark(paint, unfolded, x, y, width, textY(y));
        }

        @Override
        boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT && button != GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                return false;
            }
            unfolded = !unfolded;
            host.interfaceSound(InterfaceEvent.GROUP_OPEN);
            return true;
        }
    }

    /** A list of several choices: its name, then its options as switches when unfolded. */
    static final class Choices extends Style9Item {
        private final List<Style9Item> options;
        private boolean unfolded;

        Choices(Setting<?> setting, List<Style9Item> options, MenuWidgetHost host) {
            super(setting, host);
            this.options = options;
        }

        List<Style9Item> options() {
            for (Style9Item option : options) {
                option.depth = depth + 1;
            }
            return options;
        }

        @Override
        boolean unfolded() {
            return unfolded;
        }

        @Override
        void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
            hover(inside(mouseX, mouseY, x, y, width, ROW));
            paint.line(name(), textX(x), textY(y), paint.text());
            foldMark(paint, unfolded, x, y, width, textY(y));
        }

        @Override
        boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT && button != GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                return false;
            }
            unfolded = !unfolded;
            host.interfaceSound(InterfaceEvent.GROUP_OPEN);
            return true;
        }
    }

    /** A number: the line fills to its value; dragging sets it. */
    static final class Slider extends Style9Item {
        private final Supplier<? extends Number> value;
        private final Consumer<Float> set;
        private final float min;
        private final float max;
        private final int places;
        private boolean sliding;
        private float fill = Float.NaN;
        private float shownValue = Float.NaN;
        private String shownText = "";

        Slider(Setting<?> setting, Supplier<? extends Number> value, Consumer<Float> set, float min, float max,
               int places, MenuWidgetHost host) {
            super(setting, host);
            this.value = value;
            this.set = set;
            this.min = min;
            this.max = max;
            this.places = places;
        }

        @Override
        void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
            float current = value.get().floatValue();
            float target = max > min ? (current - min) / (max - min) : 0;
            fill = Float.isNaN(fill) ? target : host.ease(fill, target, 0.4f);
            hover(inside(mouseX, mouseY, x, y, width, ROW));
            float left = x + 2 + depth * INDENT;
            float room = x + width - 1 - left;
            if (fill > 0) {
                paint.rect(left, y + 0.5f, Math.max(room * fill, 1), ROW - 1, 0, paint.header());
            }
            if (current != shownValue) {
                shownValue = current;
                shownText = places == 0 ? Integer.toString(Math.round(current))
                    : String.format(Locale.ROOT, "%." + places + "f", current);
            }
            float valueX = x + width - 4 - paint.width(shownText);
            paint.line(name(), textX(x), textY(y), paint.text());
            paint.line(shownText, valueX, textY(y), paint.dim());
        }

        @Override
        boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return false;
            }
            sliding = true;
            drag(mouseX, mouseY, x, y, width);
            return true;
        }

        @Override
        void drag(double mouseX, double mouseY, float x, float y, float width) {
            if (!sliding) {
                return;
            }
            float left = x + 2 + depth * INDENT;
            float room = x + width - 1 - left;
            float picked = min + (float) Math.clamp((mouseX - left) / room, 0, 1) * (max - min);
            set.accept(places == 0 ? Math.round(picked) : picked);
        }

        @Override
        void release() {
            sliding = false;
        }
    }

    /** One choice of several: the left button steps on, the right one back. */
    static final class Choice extends Style9Item {
        private final Supplier<List<String>> labels;
        private final IntSupplier selected;
        private final IntConsumer select;

        Choice(Setting<?> setting, Supplier<List<String>> labels, IntSupplier selected, IntConsumer select,
               MenuWidgetHost host) {
            super(setting, host);
            this.labels = labels;
            this.selected = selected;
            this.select = select;
        }

        @Override
        void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
            hover(inside(mouseX, mouseY, x, y, width, ROW));
            List<String> options = labels.get();
            int current = selected.getAsInt();
            String shown = current >= 0 && current < options.size() ? options.get(current) : "";
            String name = name();
            float nameWidth = paint.width(name);
            String value = fit(paint, shown, width - 12 - depth * INDENT - nameWidth);
            paint.line(name, textX(x), textY(y), paint.text());
            paint.line(value, x + width - 4 - paint.width(value), textY(y), paint.dim());
        }

        @Override
        boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
            int count = labels.get().size();
            if (count == 0 || button != GLFW.GLFW_MOUSE_BUTTON_LEFT && button != GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                return false;
            }
            int step = button == GLFW.GLFW_MOUSE_BUTTON_LEFT ? 1 : -1;
            select.accept(Math.floorMod(Math.max(selected.getAsInt(), 0) + step, count));
            host.interfaceSound(InterfaceEvent.TOGGLE_ON);
            return true;
        }
    }

    /** A key: pressed, the line waits for the next key or mouse button; Delete clears it. */
    static class Key extends Style9Item {
        private final IntSupplier value;
        private final IntConsumer set;
        private boolean listening;
        private int shownCode = Integer.MIN_VALUE;
        private String shownName = "";

        Key(Setting<?> setting, IntSupplier value, IntConsumer set, MenuWidgetHost host) {
            super(setting, host);
            this.value = value;
            this.set = set;
        }

        @Override
        void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
            hover(inside(mouseX, mouseY, x, y, width, ROW));
            int code = value.getAsInt();
            if (code != shownCode) {
                shownCode = code;
                shownName = code == KeyBindSetting.UNBOUND ? host.widgetText("none")
                    : SettingRows.keyName(code).toUpperCase(Locale.ROOT);
            }
            String shown = listening ? host.widgetText("press") : shownName;
            paint.line(name(), textX(x), textY(y), paint.text());
            paint.line(shown, x + width - 4 - paint.width(shown), textY(y), listening ? paint.accent() : paint.dim());
        }

        @Override
        boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (listening) {
                set.accept(button);
                listening = false;
                return true;
            }
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                listening = true;
                return true;
            }
            return false;
        }

        /** A press elsewhere while listening binds that mouse button, as the shared menus do. */
        boolean pressElsewhere(int button) {
            if (!listening) {
                return false;
            }
            set.accept(button);
            listening = false;
            return true;
        }

        @Override
        boolean key(int key) {
            if (!listening) {
                return false;
            }
            if (key != GLFW.GLFW_KEY_ESCAPE) {
                set.accept(key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_BACKSPACE ? KeyBindSetting.UNBOUND : key);
            }
            listening = false;
            return true;
        }

        @Override
        boolean listening() {
            return listening;
        }

        @Override
        void stopListening() {
            listening = false;
        }
    }

    /** The feature's own key, the reference's last line of every feature. */
    static final class FeatureKey extends Key {
        FeatureKey(Feature feature, FeatureCatalog catalog, MenuWidgetHost host) {
            super(null, () -> catalog.bind(feature.id()), code -> catalog.setBind(feature.id(), code), host);
        }

        @Override
        String name() {
            return host.widgetText("bind");
        }
    }

    /** A line of text: pressed, it takes typing until pressed again or Enter. */
    static final class Text extends Style9Item {
        private final StringSetting text;
        private boolean active;

        Text(StringSetting text, MenuWidgetHost host) {
            super(text, host);
            this.text = text;
        }

        @Override
        void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
            hover(inside(mouseX, mouseY, x, y, width, ROW));
            String name = name();
            String value = text.value() + (active && System.currentTimeMillis() % 1000 < 500 ? "_" : "");
            String shown = fit(paint, value.isEmpty() ? "..." : value, width - 12 - depth * INDENT - paint.width(name));
            paint.line(name, textX(x), textY(y), paint.text());
            paint.line(shown, x + width - 4 - paint.width(shown), textY(y), active ? paint.accent() : paint.dim());
        }

        @Override
        boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return false;
            }
            active = !active;
            return true;
        }

        @Override
        boolean key(int key) {
            if (!active) {
                return false;
            }
            String value = text.value();
            if (key == GLFW.GLFW_KEY_BACKSPACE && !value.isEmpty()) {
                text.set(value.substring(0, value.offsetByCodePoints(value.length(), -1)));
            } else if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_ESCAPE) {
                active = false;
            }
            return true;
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

        @Override
        void stopListening() {
            active = false;
        }
    }

    /** An action or a page: its name and "&gt;" at the right. */
    static final class Button extends Style9Item {
        private final Runnable action;

        Button(Setting<?> setting, Runnable action, MenuWidgetHost host) {
            super(setting, host);
            this.action = action;
        }

        @Override
        void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
            boolean over = inside(mouseX, mouseY, x, y, width, ROW);
            hover(over);
            if (over) {
                paint.rect(x + 2 + depth * INDENT, y + 0.5f, width - 3 - depth * INDENT, ROW - 1, 0, paint.control());
            }
            paint.line(name(), textX(x), textY(y), paint.text());
            paint.line(">", x + width - 4 - paint.width(">"), textY(y), paint.dim());
        }

        @Override
        boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return false;
            }
            action.run();
            host.interfaceSound(InterfaceEvent.TOGGLE_ON);
            return true;
        }
    }
}
