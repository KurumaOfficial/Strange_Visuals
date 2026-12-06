package dev.kuruma.render.menu;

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
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.Style6Effects;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;

/**
 * The setting rows of the dock layout, drawn as style 6 draws its setting elements: rows
 * 20 to 28 high laid 2 units over each other, the name on the left 8 in, the control 8 from the
 * right; switches 18 by 10, sliders with a value badge over a rail 3 high, choices as a button
 * that opens a list under it, colours as a swatch that opens a picker beside it.
 */
final class DockRows {

    /** Text size of row names (style 6's 14 px regular face at half scale). */
    static final float TEXT = 7;
    static final float INSET = 8;

    private DockRows() {
    }

    /** The rows of a feature's settings; toggle groups are a switch row, plain groups a titled divider. */
    static List<DockRow> of(List<Setting<?>> settings, MenuWidgetHost host) {
        List<DockRow> rows = new ArrayList<>();
        for (Setting<?> setting : settings) {
            switch (setting) {
                case GroupSetting group -> rows.add(group.hasToggle()
                    ? new Toggle(group, group::value, group::set, host) : new Separator(group, host));
                case ActionSetting action -> rows.add(new Button(action, action::invoke, host));
                case BooleanSetting bool -> rows.add(new Toggle(bool, bool::get, bool::set, host));
                case IntSetting number -> rows.add(new Slider(number, number::get,
                    value -> number.set(Math.round(value)), number.min(), number.max(), 1, host));
                case FloatSetting number -> rows.add(new Slider(number, number::get, number::set,
                    number.min(), number.max(), step(number), host));
                case EnumSetting<?> choice -> rows.add(enumRow(choice, host));
                case DynamicSelectSetting choice -> rows.add(new Choice(choice, () -> labels(choice, host),
                    i -> i == index(choice), i -> choice.set(choice.options().get(i).id()), false, host));
                case MultiSelectSetting<?> choice -> rows.add(multiRow(choice, host));
                case KeyBindSetting bind -> rows.add(new Bind(bind, bind::value, bind::set, host));
                case StringSetting text -> rows.add(new Text(text, host));
                case ColorSetting color -> rows.add(new Swatch(color, color::get, color::set,
                    host.lang(color.nameKey()), host));
                case MultiColorSetting colors -> {
                    for (int slot = 0; slot < MultiColor.SLOTS; slot++) {
                        final int index = slot;
                        rows.add(new Swatch(colors, () -> colors.value().get(index),
                            argb -> colors.set(colors.value().with(index, argb)),
                            host.lang(colors.nameKey()) + " " + (slot + 1), host));
                    }
                }
                case ItemThemesSetting items -> rows.add(new Button(items, () -> host.openItemThemes(items), host));
                default -> {
                }
            }
        }
        return rows;
    }

    private static float step(FloatSetting number) {
        int places = number.decimalPlaces();
        return places < 0 ? 0.01f : (float) Math.pow(10, -places);
    }

    private static <E extends Enum<E>> DockRow enumRow(EnumSetting<E> choice, MenuWidgetHost host) {
        return new Choice(choice, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.options()) {
                labels.add(host.lang(choice.optionKey(option)));
            }
            return labels;
        }, i -> i == choice.options().indexOf(choice.value()), i -> choice.set(choice.options().get(i)), false, host);
    }

    private static <E extends Enum<E>> DockRow multiRow(MultiSelectSetting<E> choice, MenuWidgetHost host) {
        return new Choice(choice, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.value().allowedOptions()) {
                labels.add(host.lang(choice.optionKey(option)));
            }
            return labels;
        }, i -> choice.contains(choice.value().allowedOptions().get(i)),
            i -> choice.toggle(choice.value().allowedOptions().get(i)), true, host);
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

    // --- shared drawing --------------------------------------------------------------------------

    /** Text in the style's regular weight with the top of its line at {@code top}. */
    static void label(MenuPaint paint, float size, String value, float x, float top, int color) {
        paint.regularText(size, value, x, top + paint.ascent(size), color);
    }

    /** Regular text vertically centred on {@code middle}, as style 6 centres a line by its height. */
    static void middle(MenuPaint paint, float size, String value, float x, float middle, int color) {
        label(paint, size, value, x, middle - paint.lineHeight(size) / 2, color);
    }

    /** Text in the style's medium weight with the top of its line at {@code top}. */
    static void labelMedium(MenuPaint paint, float size, String value, float x, float top, int color) {
        paint.text(size, value, x, top + paint.ascent(size), color);
    }

    static void middleMedium(MenuPaint paint, float size, String value, float x, float middle, int color) {
        labelMedium(paint, size, value, x, middle - paint.lineHeight(size) / 2, color);
    }

    /** Regular {@code value} cut with "..." to {@code room} units. */
    static String fit(MenuPaint paint, float size, String value, float room) {
        return fit(paint, size, value, room, false);
    }

    static String fit(MenuPaint paint, float size, String value, float room, boolean medium) {
        if (width(paint, size, value, medium) <= room) {
            return value;
        }
        String cut = value;
        while (cut.length() > 1 && width(paint, size, cut + "...", medium) > room) {
            cut = cut.substring(0, cut.offsetByCodePoints(cut.length(), -1));
        }
        return cut + "...";
    }

    private static float width(MenuPaint paint, float size, String value, boolean medium) {
        return medium ? paint.measure(size, value) : paint.regularMeasure(size, value);
    }

    /** A style 6 surface: the half-unit edge band, then the gradient fill. */
    static void surface(MenuPaint paint, float x, float y, float width, float height, float radius,
                        int edgeTop, int edgeBottom, int fillTop, int fillBottom) {
        paint.gradient(x - 0.5f, y - 0.5f, width + 1, height + 1, radius, edgeTop, edgeBottom);
        paint.gradient(x, y, width, height, radius, fillTop, fillBottom);
    }

    /** Style 6's switch: track 18 by 10, a knob 9 across sliding 8, a glow under it when on. */
    static void toggleSwitch(MenuPaint paint, DockTones tones, float x, float y, float on, float alpha) {
        if (on > 0.01f) {
            paint.glow(x + 9, y + 5, 8, DockTones.fade(tones.accentGlow, on * 0.5f * alpha));
        }
        int edgeTop = DockTones.fade(DockTones.mix(tones.trackEdgeTop, tones.accentEdgeTop, on), alpha);
        int edgeBottom = DockTones.fade(DockTones.mix(tones.trackEdgeBottom, tones.accentEdgeBottom, on), alpha);
        paint.gradient(x - 0.5f, y - 0.5f, 19, 11, 5, edgeTop, edgeBottom);
        int fillTop = DockTones.fade(DockTones.mix(tones.surfaceBottom, tones.accentTop, on), alpha);
        int shade = DockTones.mix(tones.trackShade, tones.accentBottom, on);
        int shadeAlpha = Math.min(255, Math.round((shade >>> 24) + (255 - (shade >>> 24)) * on * alpha));
        int fillBottom = shadeAlpha << 24 | shade & 0xFFFFFF;
        paint.gradient(x, y, 18, 10, 5, fillTop, fillBottom);
        int knob = DockTones.fade(DockTones.mix(tones.dim, tones.text, on), alpha);
        paint.rect(x + 0.5f + 8 * on, y + 0.5f, 9, 9, 4.5f, knob);
    }

    /** A value badge: the edge band and fill of style 6's 14-high boxes, radius 4. */
    static void badge(MenuPaint paint, DockTones tones, float x, float y, float width, float height,
                      float lit, float alpha) {
        int edgeTop = DockTones.fade(DockTones.mix(tones.badgeEdge, tones.accentEdgeTop, lit), alpha);
        int edgeBottom = DockTones.fade(DockTones.mix(tones.edgeBottom, tones.accentEdgeBottom, lit), alpha);
        paint.gradient(x - 0.5f, y - 0.5f, width + 1, height + 1, 4, edgeTop, edgeBottom);
        int fillTop = DockTones.fade(DockTones.mix(tones.surfaceTop, tones.accentTop, lit), alpha);
        int fillBottom = DockTones.fade(DockTones.mix(tones.surfaceBottom, tones.accentBottom, lit), alpha);
        paint.gradient(x, y, width, height, 4, fillTop, fillBottom);
    }

    // --- rows ------------------------------------------------------------------------------------

    /** One setting in a popover. */
    abstract static class DockRow {
        final Setting<?> setting;
        final MenuWidgetHost host;
        final DockAnim hover = new DockAnim(0);
        boolean hovered;

        DockRow(Setting<?> setting, MenuWidgetHost host) {
            this.setting = setting;
            this.host = host;
        }

        abstract float height();

        boolean shown() {
            if (setting == null) {
                return true;
            }
            if (!setting.isVisible()) {
                return false;
            }
            Optional<GroupSetting> group = setting.group();
            while (group.isPresent()) {
                GroupSetting parent = group.get();
                if (!parent.isVisible() || parent.hasToggle() && !parent.value()) {
                    return false;
                }
                group = parent.group();
            }
            return true;
        }

        String name() {
            return host.lang(setting.nameKey());
        }

        void track(double mouseX, double mouseY, float x, float y, float width) {
            boolean over = Row.inside(mouseX, mouseY, x, y, width, height());
            if (over != hovered) {
                hover.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                hovered = over;
            }
        }

        abstract void draw(MenuPaint paint, DockTones tones, float x, float y, float width,
                           double mouseX, double mouseY, float alpha);

        /** Draws what opens over the other rows (a list, a picker); after every row. */
        void drawOver(MenuPaint paint, DockTones tones, double mouseX, double mouseY, float alpha) {
        }

        /** Whether something of this row is open over the others. */
        boolean open() {
            return false;
        }

        /** A press over what is open; returns whether it took it. */
        boolean clickOver(double mouseX, double mouseY, int button) {
            return false;
        }

        /** The wheel over what is open; returns whether it took it. */
        boolean scrollOver(double mouseX, double mouseY, double amount) {
            return false;
        }

        void close() {
        }

        boolean click(double mouseX, double mouseY, float x, float y, float width, int button) {
            return false;
        }

        void drag(double mouseX, double mouseY) {
        }

        void release() {
        }

        boolean key(KeyEvent event) {
            return false;
        }

        boolean type(int codePoint) {
            return false;
        }

        boolean listening() {
            return false;
        }

        /**
         * Whether a left press at the pointer would act on this row, or the row is being worked
         * (dragged, listening, typed into); the screen then shows the pointing-hand cursor. It
         * reads the places the last {@link #draw} and {@link #drawOver} laid out.
         */
        boolean points(double mouseX, double mouseY) {
            return false;
        }
    }

    /** Style 6's boolean element: 20 high, its switch at the right. */
    static final class Toggle extends DockRow {
        private final Supplier<Boolean> value;
        private final Consumer<Boolean> set;
        private final DockAnim on = new DockAnim();
        private boolean shownValue;
        private float switchX;
        private float switchY;

        Toggle(Setting<?> setting, Supplier<Boolean> value, Consumer<Boolean> set, MenuWidgetHost host) {
            super(setting, host);
            this.value = value;
            this.set = set;
            shownValue = value.get();
            on.set(shownValue ? 1 : 0);
        }

        @Override
        float height() {
            return 20;
        }

        @Override
        void draw(MenuPaint paint, DockTones tones, float x, float y, float width, double mouseX, double mouseY,
                  float alpha) {
            boolean current = value.get();
            if (current != shownValue) {
                on.to(current ? 1 : 0, 0.2, DockAnim.OUT_QUAD);
                shownValue = current;
            }
            switchX = x + width - INSET - 18;
            switchY = y + 5;
            float room = switchX - (x + INSET) - 4;
            middle(paint, TEXT, fit(paint, TEXT, name(), room), x + INSET, y + 10, DockTones.fade(tones.text, alpha));
            toggleSwitch(paint, tones, switchX, switchY, on.get(), alpha);
        }

        @Override
        boolean points(double mouseX, double mouseY) {
            return Row.inside(mouseX, mouseY, switchX, switchY, 18, 10);
        }

        @Override
        boolean click(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && Row.inside(mouseX, mouseY, x + width - INSET - 18, y + 5, 18, 10)) {
                boolean enabled = !value.get();
                host.interfaceSound(InterfaceEvent.toggle(enabled));
                set.accept(enabled);
                return true;
            }
            return false;
        }
    }

    /** Style 6's action: the name and a badge with "Open" that runs the action. */
    static final class Button extends DockRow {
        private final Runnable action;
        private float badgeX;
        private float badgeY;
        private float badgeWidth;

        Button(Setting<?> setting, Runnable action, MenuWidgetHost host) {
            super(setting, host);
            this.action = action;
        }

        @Override
        float height() {
            return 20;
        }

        @Override
        void draw(MenuPaint paint, DockTones tones, float x, float y, float width, double mouseX, double mouseY,
                  float alpha) {
            String label = host.widgetText("items.open");
            badgeWidth = Math.max(20, paint.regularMeasure(TEXT, label) + 10) - 2.5f;
            badgeX = x + width - INSET - badgeWidth;
            badgeY = y + 3;
            boolean over = Row.inside(mouseX, mouseY, badgeX, badgeY, badgeWidth, 14);
            if (over != hovered) {
                hover.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                hovered = over;
            }
            float room = badgeX - (x + INSET) - 4;
            middle(paint, TEXT, fit(paint, TEXT, name(), room), x + INSET, y + 10, DockTones.fade(tones.text, alpha));
            badge(paint, tones, badgeX, badgeY, badgeWidth, 14, hover.get(), alpha);
            middle(paint, TEXT, label, badgeX + (badgeWidth - paint.regularMeasure(TEXT, label)) / 2, badgeY + 7,
                DockTones.fade(tones.text, alpha));
        }

        @Override
        boolean points(double mouseX, double mouseY) {
            return Row.inside(mouseX, mouseY, badgeX, badgeY, badgeWidth, 14);
        }

        @Override
        boolean click(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && Row.inside(mouseX, mouseY, badgeX, badgeY, badgeWidth, 14)) {
                action.run();
                return true;
            }
            return false;
        }
    }

    /** Style 6's number element: 28 high, a value badge at the right and a rail across under the name. */
    static final class Slider extends DockRow {
        private final Supplier<? extends Number> value;
        private final Consumer<Float> set;
        private final float min;
        private final float max;
        private final float step;
        private final DockAnim fill = new DockAnim();
        private final DockAnim pressed = new DockAnim(0);
        private final DockAnim knob = new DockAnim(0);
        private float shownValue = Float.NaN;
        private boolean sliding;
        private float railX;
        private float railWidth;
        private float rowY;

        Slider(Setting<?> setting, Supplier<? extends Number> value, Consumer<Float> set, float min, float max,
               float step, MenuWidgetHost host) {
            super(setting, host);
            this.value = value;
            this.set = set;
            this.min = min;
            this.max = max;
            this.step = step;
        }

        @Override
        float height() {
            return 28;
        }

        private float fraction(float current) {
            return max == min ? 0 : Math.clamp((current - min) / (max - min), 0, 1);
        }

        private String format(float current) {
            if (step >= 1) {
                return Integer.toString(Math.round(current));
            }
            return step >= 0.1f ? String.format(Locale.US, "%.1f", current) : String.format(Locale.US, "%.2f", current);
        }

        @Override
        void draw(MenuPaint paint, DockTones tones, float x, float y, float width, double mouseX, double mouseY,
                  float alpha) {
            track(mouseX, mouseY, x, y, width);
            float current = value.get().floatValue();
            if (Float.isNaN(shownValue)) {
                fill.set(fraction(current));
                shownValue = current;
            } else if (current != shownValue) {
                fill.to(fraction(current), sliding ? 0.1 : 0.15, sliding ? DockAnim.OUT_QUAD : DockAnim.OUT_EXPO);
                shownValue = current;
            }
            String number = format(current);
            float numberWidth = paint.regularMeasure(TEXT, number);
            float badgeWidth = numberWidth + 10;
            float badgeX = x + width - INSET - badgeWidth;
            float room = badgeX - (x + INSET) - 4;
            float nameTop = y + 5;
            label(paint, TEXT, fit(paint, TEXT, name(), room), x + INSET, nameTop, DockTones.fade(tones.text, alpha));
            // Style 6 measures a line at twice its size: the badge stands a line below the name's top, less 12.
            float badgeY = y + 6 + paint.lineHeight(TEXT) - 12;
            badge(paint, tones, badgeX, badgeY, badgeWidth, 14, 0, alpha);
            middle(paint, TEXT, number, Math.round(badgeX + (badgeWidth - numberWidth) / 2), badgeY + 7,
                DockTones.fade(tones.text, alpha));
            railX = x + INSET;
            railWidth = width - INSET * 2;
            rowY = y;
            float railY = y + 20;
            paint.rect(railX, railY, railWidth, 3, 1.5f,
                DockTones.fade(DockTones.mix(tones.rail, tones.railHover, hover.get()), alpha));
            float filled = railWidth * fill.get();
            float press = pressed.get();
            if (filled > 0) {
                int top = DockTones.fade(DockTones.mix(tones.accentTop, tones.pressedTop, press), alpha);
                int bottom = DockTones.fade(DockTones.mix(tones.accentBottom, tones.pressedBottom, press), alpha);
                paint.gradient(railX, railY, filled, 3, Math.min(1.5f, filled / 2), top, bottom);
            }
            float size = 7 + knob.get();
            float knobX = Math.clamp(railX + filled - size / 2, railX - size / 2, railX + railWidth - size / 2);
            paint.rect(knobX, railY + 1.5f - size / 2, size, size, size / 2, DockTones.fade(tones.text, alpha));
        }

        @Override
        boolean points(double mouseX, double mouseY) {
            return sliding || Row.inside(mouseX, mouseY, railX - 3.5f, rowY + 15, railWidth + 7, 13);
        }

        @Override
        boolean click(double mouseX, double mouseY, float x, float y, float width, int button) {
            float left = x + INSET;
            float span = width - INSET * 2;
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && Row.inside(mouseX, mouseY, left - 3.5f, y + 15, span + 7, 13)) {
                sliding = true;
                railX = left;
                railWidth = span;
                pressed.to(1, 0.1, DockAnim.OUT_QUAD);
                knob.to(1, 0.15, DockAnim.OUT_BACK);
                drag(mouseX, mouseY);
                return true;
            }
            return false;
        }

        @Override
        void drag(double mouseX, double mouseY) {
            if (!sliding || railWidth <= 0) {
                return;
            }
            float picked = min + (max - min) * Math.clamp((float) (mouseX - railX) / railWidth, 0, 1);
            float rounded = Math.clamp(Math.round(picked / step) * step, min, max);
            set.accept(rounded);
        }

        @Override
        void release() {
            if (sliding) {
                sliding = false;
                pressed.to(0, 0.2, DockAnim.OUT_QUAD);
                knob.to(0, 0.25, DockAnim.OUT_BACK);
            }
        }
    }

    /**
     * Style 6's mode element: 25 high, a button at the right holding the choice and a two-stroke
     * arrow; it opens a list of the options under it, the button's lower corners squaring as it
     * opens. Several choices tick their options instead of picking one.
     */
    static final class Choice extends DockRow {
        private static final float BUTTON = 17;
        private static final float PAD = 6;
        /** Lines the open list shows at most; more scroll inside it (ADR-0495: 41 hit sounds ran off the screen). */
        static final int MAX_LINES = 9;
        private final Supplier<List<String>> labels;
        private final IntPredicate chosen;
        private final IntConsumer pick;
        private final boolean several;
        private final DockAnim opening = new DockAnim(0);
        private final DockAnim pressed = new DockAnim(0);
        private final List<DockAnim> optionHover = new ArrayList<>();
        private float step = 15;
        private boolean opened;
        private float buttonX;
        private float buttonY;
        private float buttonWidth;
        private float listHeight;
        /** How far the open list is scrolled, in units; and how far it can go. */
        private float listScroll;
        private float maxListScroll;

        Choice(Setting<?> setting, Supplier<List<String>> labels, IntPredicate chosen, IntConsumer pick,
               boolean several, MenuWidgetHost host) {
            super(setting, host);
            this.labels = labels;
            this.chosen = chosen;
            this.pick = pick;
            this.several = several;
        }

        @Override
        float height() {
            return 25;
        }

        private String current(List<String> options) {
            if (several) {
                StringBuilder shown = new StringBuilder();
                for (int i = 0; i < options.size(); i++) {
                    if (chosen.test(i)) {
                        shown.append(shown.isEmpty() ? "" : ", ").append(options.get(i));
                    }
                }
                return shown.isEmpty() ? "-" : shown.toString();
            }
            for (int i = 0; i < options.size(); i++) {
                if (chosen.test(i)) {
                    return options.get(i);
                }
            }
            return "";
        }

        @Override
        void draw(MenuPaint paint, DockTones tones, float x, float y, float width, double mouseX, double mouseY,
                  float alpha) {
            List<String> options = labels.get();
            float widest = 0;
            for (String option : options) {
                widest = Math.max(widest, paint.regularMeasure(TEXT, option));
            }
            float inner = Math.min(widest + 20 + 6, width * 0.62f);
            buttonWidth = inner + PAD * 2;
            buttonX = x + width - INSET - buttonWidth + 1;
            buttonY = y + 25 / 2f - BUTTON / 2 - 1;
            float room = buttonX - (x + INSET) - 4;
            middle(paint, TEXT, fit(paint, TEXT, name(), room), x + INSET, y + 25 / 2f - 1,
                DockTones.fade(tones.text, alpha));
            boolean over = Row.inside(mouseX, mouseY, buttonX, buttonY, buttonWidth, BUTTON);
            if (over != hovered) {
                pressed.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                hovered = over;
            }
            float open = opening.get();
            float lower = 7.5f * (1 - open);
            int edge = DockTones.fade(tones.hairline, alpha);
            paint.shape(buttonX - 0.5f, buttonY - 0.5f, buttonWidth + 1, BUTTON + 1,
                7.5f, 7.5f, lower, lower, edge, edge, edge, edge);
            paint.shape(buttonX, buttonY, buttonWidth, BUTTON, 7.5f, 7.5f, lower, lower,
                DockTones.fade(tones.surfaceTop, alpha), DockTones.fade(tones.surfaceTop, alpha),
                DockTones.fade(tones.surfaceBottom, alpha), DockTones.fade(tones.surfaceBottom, alpha));
            float textX = buttonX + PAD;
            float arrowX = buttonX + buttonWidth - PAD - 6;
            float textRoom = arrowX - textX - 4;
            paint.graphics().enableScissor((int) Math.floor(textX), (int) Math.floor(buttonY),
                (int) Math.ceil(textX + textRoom), (int) Math.ceil(buttonY + BUTTON));
            String shown = current(options);
            middle(paint, TEXT, shown, textX, buttonY + BUTTON / 2 - 1, DockTones.fade(tones.white, alpha));
            paint.graphics().disableScissor();
            if (paint.regularMeasure(TEXT, shown) > textRoom - 15) {
                // As style 6: a value too long for the button fades out over its last 15 units.
                int clear = DockTones.fade(tones.surfaceTop, 0);
                int solid = DockTones.fade(tones.surfaceTop, alpha);
                paint.shape(textX + textRoom - 15, buttonY, 15, BUTTON, 0, 0, 0, 0, clear, solid, solid, clear);
            }
            // Style 6's indicator is a dash 6 by 1.5.
            paint.rect(arrowX, buttonY + BUTTON / 2 - 0.75f, 6, 1.5f, 0, DockTones.fade(tones.white, alpha));
            step = line(paint);
            int lines = Math.min(options.size(), MAX_LINES);
            listHeight = lines * (step + 2) - 2 * (lines - 1) + PAD * 2 - 8;
            maxListScroll = Math.max(0, (options.size() - lines) * step);
            listScroll = Math.clamp(listScroll, 0, maxListScroll);
        }

        /** Lines the list can hold, of {@code options}. */
        static int shownLines(int options) {
            return Math.min(options, MAX_LINES);
        }

        /** Where the list starts scrolled to show {@code chosen} near its middle. */
        static float scrollFor(int chosen, int options, float line) {
            int lines = shownLines(options);
            float max = Math.max(0, (options - lines) * line);
            return Math.clamp((chosen - (lines - 1) / 2) * line, 0, max);
        }

        /** Style 6's step between options: its line height measured at twice the size, less 2. */
        private static float line(MenuPaint paint) {
            return 2 * paint.lineHeight(TEXT) - 2;
        }

        @Override
        void drawOver(MenuPaint paint, DockTones tones, double mouseX, double mouseY, float alpha) {
            float open = opening.get();
            if (open < 0.01f) {
                return;
            }
            List<String> options = labels.get();
            float top = buttonY + BUTTON;
            float height = listHeight * open;
            int edge = DockTones.fade(tones.hairline, alpha * open);
            float radius = 7.5f * open;
            paint.shape(buttonX - 0.5f, top - 0.5f, buttonWidth + 1, height + 1, 0, 0, radius,
                radius, edge, edge, edge, edge);
            paint.shape(buttonX, top, buttonWidth, height, 0, 0, radius, radius,
                DockTones.fade(tones.surfaceTop, alpha * open), DockTones.fade(tones.surfaceTop, alpha * open),
                DockTones.fade(tones.surfaceBottom, alpha * open), DockTones.fade(tones.surfaceBottom, alpha * open));
            if (open <= 0.3f) {
                return;
            }
            float shown = Math.min(1, (open - 0.3f) / 0.7f);
            float line = line(paint);
            float glyphs = line + 2;
            paint.graphics().enableScissor((int) Math.floor(buttonX), (int) Math.floor(top),
                (int) Math.ceil(buttonX + buttonWidth), (int) Math.ceil(top + height));
            float first = top + PAD * open - listScroll;
            int pointed = (int) Math.floor((mouseY - first) / line);
            boolean overList = mouseX >= buttonX && mouseX <= buttonX + buttonWidth && pointed >= 0
                && pointed < options.size() && mouseY - (first + pointed * line) < glyphs && open > 0.8f;
            while (optionHover.size() < options.size()) {
                optionHover.add(new DockAnim(0));
            }
            for (int i = 0; i < options.size(); i++) {
                float rowTop = first + i * line;
                if (rowTop > top + height) {
                    break;
                }
                if (rowTop + line < top) {
                    continue;
                }
                boolean over = overList && i == pointed;
                DockAnim lit = optionHover.get(i);
                lit.to(over ? 1 : 0, 0.12, DockAnim.OUT_QUAD);
                int color = chosen.test(i) ? tones.white : DockTones.mix(tones.dim, tones.option, lit.get());
                label(paint, TEXT, options.get(i), buttonX + PAD, rowTop, DockTones.fade(color, alpha * shown));
            }
            if (maxListScroll > 0) {
                // a thin bar on the list's right edge: where in the options the shown lines are
                float track = height - PAD * 2;
                float thumb = Math.max(8, track * (height / (height + maxListScroll)));
                float thumbY = top + PAD + (track - thumb) * (listScroll / maxListScroll);
                paint.rect(buttonX + buttonWidth - 3.5f, thumbY, 1.5f, thumb, 0.75f,
                    DockTones.fade(tones.dim, alpha * shown));
            }
            paint.graphics().disableScissor();
        }

        @Override
        boolean open() {
            return opened;
        }

        @Override
        boolean clickOver(double mouseX, double mouseY, int button) {
            if (!opened || opening.get() < 0.5f) {
                return false;
            }
            float top = buttonY + BUTTON;
            if (!Row.inside(mouseX, mouseY, buttonX, top, buttonWidth, listHeight)) {
                return false;
            }
            float line = step;
            float first = top + PAD * opening.get() - listScroll;
            int index = (int) Math.floor((mouseY - first) / line);
            List<String> options = labels.get();
            if (index >= 0 && index < options.size()) {
                if (several) {
                    host.interfaceSound(InterfaceEvent.toggle(!chosen.test(index)));
                }
                pick.accept(index);
                if (!several) {
                    close();
                }
            }
            return true;
        }

        @Override
        boolean scrollOver(double mouseX, double mouseY, double amount) {
            if (!opened || maxListScroll <= 0 || !points(mouseX, mouseY)) {
                return false;
            }
            listScroll = Math.clamp(listScroll - (float) amount * step, 0, maxListScroll);
            return true;
        }

        @Override
        void close() {
            if (opened) {
                opened = false;
                opening.to(0, 0.15, DockAnim.OUT_QUAD);
            }
        }

        @Override
        boolean points(double mouseX, double mouseY) {
            return Row.inside(mouseX, mouseY, buttonX, buttonY, buttonWidth, BUTTON)
                || opened && opening.get() >= 0.5f
                && Row.inside(mouseX, mouseY, buttonX, buttonY + BUTTON, buttonWidth, listHeight);
        }

        @Override
        boolean click(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && Row.inside(mouseX, mouseY, buttonX, buttonY, buttonWidth, BUTTON)) {
                opened = !opened;
                opening.to(opened ? 1 : 0, opened ? 0.2 : 0.15, DockAnim.OUT_QUAD);
                if (opened) {
                    List<String> options = labels.get();
                    int first = 0;
                    while (first < options.size() && !chosen.test(first)) {
                        first++;
                    }
                    listScroll = first < options.size() ? scrollFor(first, options.size(), step) : 0;
                }
                return true;
            }
            return false;
        }
    }

    /** Style 6's key element: a badge with the key's name that blinks while it listens. */
    static final class Bind extends DockRow {
        private static final float TRASH = 12;
        private static final float TRASH_GLYPH_SIZE = 9;
        private static final String TRASH_GLYPH = "\ue029";

        private final IntSupplier value;
        private final IntConsumer set;
        private final String label;
        private final DockAnim lit = new DockAnim(0);
        private final DockAnim blink = new DockAnim(1);
        private boolean active;
        private boolean blinkUp = true;
        private float badgeX;
        private float badgeY;
        private float badgeWidth;
        private final DockAnim trashLit = new DockAnim(0);
        private boolean trashHovered;
        private float trashX;
        private float trashY;

        Bind(Setting<?> setting, IntSupplier value, IntConsumer set, MenuWidgetHost host) {
            this(setting, value, set, null, host);
        }

        /** A bind row for something that is not a setting, such as a feature's own key. */
        Bind(Setting<?> setting, IntSupplier value, IntConsumer set, String label, MenuWidgetHost host) {
            super(setting, host);
            this.value = value;
            this.set = set;
            this.label = label;
        }

        @Override
        String name() {
            return label != null ? label : super.name();
        }

        @Override
        float height() {
            return 20;
        }

        @Override
        void draw(MenuPaint paint, DockTones tones, float x, float y, float width, double mouseX, double mouseY,
                  float alpha) {
            int code = value.getAsInt();
            String shown = active ? "..." : code == KeyBindSetting.UNBOUND
                ? host.widgetText("unbound") : SettingRows.keyName(code).toUpperCase(Locale.ROOT);
            float textWidth = paint.regularMeasure(TEXT, shown);
            badgeWidth = Math.max(20, textWidth + 10) - 2.5f;
            badgeX = x + width - INSET - badgeWidth;
            float lineHeight = paint.lineHeight(TEXT);
            float nameTop = y + 10 - lineHeight / 2;
            badgeY = nameTop + lineHeight - 12;
            boolean over = Row.inside(mouseX, mouseY, badgeX, badgeY, badgeWidth, 14);
            if (over != hovered) {
                lit.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                hovered = over;
            }
            float room = badgeX - (x + INSET) - 4;
            boolean trash = trashShown();
            if (trash) {
                // As style 6's 2.0 key window: a bin beside the key takes it off.
                trashX = badgeX - 4 - TRASH;
                trashY = badgeY + 7 - TRASH / 2;
                room = trashX - (x + INSET) - 4;
                boolean overTrash = Row.inside(mouseX, mouseY, trashX, trashY, TRASH, TRASH);
                if (overTrash != trashHovered) {
                    trashLit.to(overTrash ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                    trashHovered = overTrash;
                }
                float glyphTop = trashY + TRASH / 2 - Fonts.lineHeight(FontFamily.STYLE6_GUI_ICONS, TRASH_GLYPH_SIZE) / 2;
                float glyphLeft = trashX + (TRASH - Fonts.width(FontFamily.STYLE6_GUI_ICONS, TRASH_GLYPH_SIZE, TRASH_GLYPH)) / 2;
                paint.glyph(FontFamily.STYLE6_GUI_ICONS, TRASH_GLYPH_SIZE, TRASH_GLYPH, glyphLeft, glyphTop,
                    DockTones.fade(DockTones.mix(tones.dim, tones.hover, trashLit.get()), alpha));
            }
            label(paint, TEXT, fit(paint, TEXT, name(), room), x + INSET, nameTop, DockTones.fade(tones.text, alpha));
            badge(paint, tones, badgeX, badgeY, badgeWidth, 14, lit.get(), alpha);
            float textAlpha = alpha;
            if (active) {
                if (blink.done()) {
                    blinkUp = !blinkUp;
                    blink.restart(blinkUp ? 1 : 0.3, 0.5, DockAnim.IN_OUT_QUAD);
                }
                textAlpha *= blink.get();
            }
            middle(paint, TEXT, shown, Math.round(badgeX + (badgeWidth - textWidth) / 2), badgeY + 7,
                DockTones.fade(tones.text, textAlpha));
        }

        /** The bin shows on a feature's own key while it has one and is not waiting for the next. */
        private boolean trashShown() {
            return label != null && !active && value.getAsInt() != KeyBindSetting.UNBOUND;
        }

        @Override
        boolean points(double mouseX, double mouseY) {
            return active || Row.inside(mouseX, mouseY, badgeX, badgeY, badgeWidth, 14)
                || trashShown() && Row.inside(mouseX, mouseY, trashX, trashY, TRASH, TRASH);
        }

        @Override
        boolean click(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && trashShown()
                && Row.inside(mouseX, mouseY, trashX, trashY, TRASH, TRASH)) {
                set.accept(KeyBindSetting.UNBOUND);
                return true;
            }
            if (Row.inside(mouseX, mouseY, badgeX, badgeY, badgeWidth, 14) && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                active = !active;
                blink.set(1);
                blinkUp = true;
                return true;
            }
            if (active) {
                // As the shared rows: a listening key takes the next mouse button pressed elsewhere.
                set.accept(button);
                active = false;
                return true;
            }
            return false;
        }

        @Override
        boolean key(KeyEvent event) {
            if (!active) {
                return false;
            }
            int key = event.key();
            active = false;
            if (label != null) {
                // A feature's own key, as style 6's 2.0 bind window: Delete or Backspace removes it, Escape
                // leaves it as it was.
                if (key != GLFW.GLFW_KEY_ESCAPE) {
                    set.accept(key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_BACKSPACE ? KeyBindSetting.UNBOUND : key);
                }
                return true;
            }
            set.accept(key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_ESCAPE ? KeyBindSetting.UNBOUND : key);
            return true;
        }

        @Override
        boolean listening() {
            return active;
        }
    }

    /** Style 6's input element: a field 14 high, 40 to 100 wide, at the right. */
    static final class Text extends DockRow {
        private final StringSetting text;
        private final TextEdit edit;
        private final EditMarks marks = new EditMarks();
        private final DockAnim focus = new DockAnim(0);
        private final DockAnim fieldHover = new DockAnim(0);
        private final DockAnim fieldWidth = new DockAnim(40);
        private final Caret caret = new Caret();
        private boolean overField;
        private float fieldX;
        private float fieldY;

        Text(StringSetting text, MenuWidgetHost host) {
            super(text, host);
            this.text = text;
            this.edit = new TextEdit(ignored -> true, text.maxLength());
            edit.text(text.value());
            fieldWidth.set(targetWidth(null));
        }

        @Override
        float height() {
            return 20;
        }

        /** The field grows with its text from 40 to 100: the text and 10. */
        private float targetWidth(MenuPaint paint) {
            float measured = paint == null ? 0 : paint.regularMeasure(TEXT, edit.text());
            return Math.clamp(measured + 10, 40, 100);
        }

        @Override
        void draw(MenuPaint paint, DockTones tones, float x, float y, float width, double mouseX, double mouseY,
                  float alpha) {
            if (!edit.typing() && !edit.text().equals(text.value())) {
                edit.text(text.value());
            }
            float target = targetWidth(paint);
            if (Math.abs(target - fieldWidth.get()) > 1) {
                fieldWidth.to(target, 0.15, DockAnim.OUT_QUAD);
            }
            float w = fieldWidth.get();
            fieldX = x + width - INSET - w;
            fieldY = y + 3;
            boolean over = Row.inside(mouseX, mouseY, fieldX, fieldY, w, 14);
            if (over != overField) {
                fieldHover.to(over ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
                overField = over;
            }
            float room = fieldX - (x + INSET) - 4;
            middle(paint, TEXT, fit(paint, TEXT, name(), room), x + INSET, y + 10, DockTones.fade(tones.text, alpha));
            float lit = focus.get();
            paint.gradient(fieldX - 0.5f, fieldY - 0.5f, w + 1, 15, 4,
                DockTones.fade(DockTones.mix(tones.badgeEdge, tones.accentTop, lit), alpha),
                DockTones.fade(DockTones.mix(tones.edgeBottom, tones.accentBottom, lit), alpha));
            int lift = (int) (fieldHover.get() * 3);
            paint.gradient(fieldX, fieldY, w, 14, 4, DockTones.fade(DockTones.lift(tones.surfaceTop, lift), alpha),
                DockTones.fade(DockTones.lift(tones.surfaceBottom, lift), alpha));
            float textX = fieldX + 5;
            float inner = w - 10;
            paint.graphics().enableScissor((int) Math.floor(textX - 1), (int) Math.floor(fieldY),
                (int) Math.ceil(textX + inner + 1), (int) Math.ceil(fieldY + 14));
            marks.update(paint, TEXT, edit, false);
            float shift = marks.shift(inner);
            float caretAlpha = caret.update(edit);
            if (edit.hasSelection()) {
                paint.rect(textX - shift + marks.startX, fieldY + 2, marks.endX - marks.startX, 10, 2,
                    DockTones.fade(tones.selection, alpha));
            }
            middle(paint, TEXT, edit.text(), textX - shift, fieldY + 7, DockTones.fade(tones.text, alpha));
            if (edit.typing() && !edit.hasSelection() && (edit.text().isEmpty() || caretAlpha > 0.3f)) {
                paint.rect(textX - shift + marks.caretX, fieldY + 3, 1, 8, 0,
                    DockTones.fade(tones.text, alpha * caretAlpha));
            }
            paint.graphics().disableScissor();
        }

        @Override
        boolean points(double mouseX, double mouseY) {
            return edit.typing() || Row.inside(mouseX, mouseY, fieldX, fieldY, fieldWidth.get(), 14);
        }

        @Override
        boolean click(double mouseX, double mouseY, float x, float y, float width, int button) {
            boolean over = Row.inside(mouseX, mouseY, fieldX, fieldY, fieldWidth.get(), 14);
            if (over && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                if (!edit.typing()) {
                    focus.to(1, 0.2, DockAnim.OUT_QUAD);
                }
                edit.pressAt(marks.indexAt((float) mouseX - (fieldX + 5) + marks.shift(fieldWidth.get() - 10)));
                return true;
            }
            if (edit.typing()) {
                close();
            }
            return over;
        }

        @Override
        boolean key(KeyEvent event) {
            if (!edit.typing()) {
                return false;
            }
            boolean took = edit.key(event.key(), event.hasShiftDown(), event.hasControlDown(), CLIPBOARD);
            store();
            if (!edit.typing()) {
                focus.to(0, 0.2, DockAnim.OUT_QUAD);
            }
            return took;
        }

        @Override
        boolean type(int codePoint) {
            boolean took = edit.type(codePoint);
            store();
            return took;
        }

        private void store() {
            if (!edit.text().equals(text.value())) {
                text.set(edit.text());
            }
        }

        @Override
        boolean listening() {
            return edit.typing();
        }

        @Override
        void close() {
            if (edit.typing()) {
                edit.focus(false);
                focus.to(0, 0.2, DockAnim.OUT_QUAD);
            }
        }
    }

    /**
     * A plain group's title between two lines, 18 high: the name, size 8, centred in the dim
     * text colour, and a line 1 high on each side, 8 in from the row's edges and 6 clear of the
     * name. It is left out while none of the group's settings is shown.
     */
    static final class Separator extends DockRow {
        private final GroupSetting group;

        Separator(GroupSetting group, MenuWidgetHost host) {
            super(group, host);
            this.group = group;
        }

        @Override
        float height() {
            return 18;
        }

        @Override
        boolean shown() {
            if (!super.shown()) {
                return false;
            }
            List<Setting<?>> children = group.children();
            for (int i = 0; i < children.size(); i++) {
                if (children.get(i).isVisible()) {
                    return true;
                }
            }
            return false;
        }

        @Override
        void draw(MenuPaint paint, DockTones tones, float x, float y, float width, double mouseX, double mouseY,
                  float alpha) {
            String title = name();
            float titleWidth = paint.regularMeasure(8, title);
            float titleX = x + width / 2 - titleWidth / 2;
            // The reference keeps the title opaque while the row fades: it scales the row's alpha
            // by 255 a second time, so anything above 1/255 saturates.
            middle(paint, 8, title, titleX, y + 9, DockTones.fade(tones.dim, Math.min(1, alpha * 170)));
            int line = DockTones.fade(tones.divider, alpha);
            float lineY = y + 9 - 0.5f;
            float leftEnd = titleX - 6;
            if (leftEnd > x + 8) {
                paint.rect(x + 8, lineY, leftEnd - (x + 8), 1, 0, line);
            }
            float rightStart = titleX + titleWidth + 6;
            if (x + width - 8 > rightStart) {
                paint.rect(rightStart, lineY, x + width - 8 - rightStart, 1, 0, line);
            }
        }
    }

    /** The system clipboard for the rows' text fields. */
    static final TextEdit.Clipboard CLIPBOARD = new TextEdit.Clipboard() {
        @Override
        public String get() {
            return Minecraft.getInstance().keyboardHandler.getClipboard();
        }

        @Override
        public void set(String value) {
            Minecraft.getInstance().keyboardHandler.setClipboard(value);
        }
    };

    /**
     * The blinking caret of an edited field: after every edit or caret move it shows fully, then
     * fades to 0.3 and back over 0.5 s each way (in-out quad), for as long as the field is edited.
     */
    static final class Caret {
        private final DockAnim blink = new DockAnim(1);
        private int revision = -1;
        private boolean typing;
        private boolean up;

        /** The caret's opacity this frame. */
        float update(TextEdit edit) {
            if (!edit.typing()) {
                typing = false;
                blink.set(1);
                return 1;
            }
            if (!typing || edit.revision() != revision) {
                typing = true;
                revision = edit.revision();
                blink.set(1);
                up = false;
                blink.restart(0.3, 0.5, DockAnim.IN_OUT_QUAD);
            } else if (blink.done()) {
                up = !up;
                blink.restart(up ? 1 : 0.3, 0.5, DockAnim.IN_OUT_QUAD);
            }
            return blink.get();
        }
    }

    /**
     * Where the caret and the selection of an edited field fall from the start of its text,
     * measured again only when the text, the caret or the face changes.
     */
    static final class EditMarks {
        private int revision = -1;
        private boolean medium;
        private float size;
        private float probe;
        private String measuredText = "";
        private MenuPaint paint;
        float caretX;
        float startX;
        float endX;

        void update(MenuPaint paint, float size, TextEdit edit, boolean medium) {
            float probe = width(paint, size, "0", medium);
            if (edit.revision() == revision && this.medium == medium && this.size == size && this.probe == probe) {
                return;
            }
            revision = edit.revision();
            this.medium = medium;
            this.size = size;
            this.probe = probe;
            String value = edit.text();
            measuredText = value;
            caretX = width(paint, size, value.substring(0, edit.caret()), medium);
            startX = width(paint, size, value.substring(0, edit.selectionStart()), medium);
            endX = width(paint, size, value.substring(0, edit.selectionEnd()), medium);
            this.paint = paint;
        }

        /** How far the text slides left so the caret stays inside {@code room}. */
        float shift(float room) {
            return Math.max(0, caretX - room + 2);
        }

        /** The caret position nearest to {@code x} from the start of the text. */
        int indexAt(float x) {
            String value = measuredText;
            if (value.isEmpty() || x <= 0 || paint == null) {
                return 0;
            }
            float before = 0;
            for (int index = 0; index < value.length(); ) {
                int next = value.offsetByCodePoints(index, 1);
                float after = width(paint, size, value.substring(0, next), medium);
                if (x < (before + after) / 2) {
                    return index;
                }
                before = after;
                index = next;
            }
            return value.length();
        }
    }

    /**
     * Style 6's colour element: a swatch 14 across at the right; it opens style 6's colour picker
     * under it - the name, a saturation and brightness field 63.5 by 41.5 and a hue rail 4 high.
     */
    static final class Swatch extends DockRow {
        private static final float WIDTH = 84.5f;
        private static final float PAD = 10.5f;
        private static final float FIELD_WIDTH = 63.5f;
        private static final float FIELD_HEIGHT = 41.5f;
        private static final float RAIL = 4;
        private static final float GAP = 7;
        /** The two tones of the alpha track's checkerboard. */
        private static final int CHECK_LIGHT = 0xFF8F8F99;
        private static final int CHECK_DARK = 0xFF5C5C66;
        private final Supplier<Integer> value;
        private final IntConsumer set;
        private final String label;
        private final DockAnim opening = new DockAnim(0);
        private boolean opened;
        private float lineHeight = 8.5f;
        private boolean shading;
        private boolean hueing;
        private boolean alphaing;
        private float hue = Float.NaN;
        private float swatchX;
        private float swatchY;
        private float pickerX;
        private float pickerY;

        Swatch(Setting<?> setting, Supplier<Integer> value, IntConsumer set, String label, MenuWidgetHost host) {
            super(setting, host);
            this.value = value;
            this.set = set;
            this.label = label;
        }

        @Override
        String name() {
            return label;
        }

        @Override
        float height() {
            return 20;
        }

        private float[] hsb() {
            int argb = value.get();
            return Color.RGBtoHSB(argb >> 16 & 0xFF, argb >> 8 & 0xFF, argb & 0xFF, null);
        }

        private void store(float h, float saturation, float brightness) {
            set.accept(value.get() & 0xFF000000 | Color.HSBtoRGB(h, saturation, brightness) & 0xFFFFFF);
        }

        private float titleHeight() {
            return lineHeight + 2;
        }

        private float pickerHeight() {
            return titleHeight() + FIELD_HEIGHT + GAP + RAIL + GAP + RAIL + PAD * 2;
        }

        @Override
        void draw(MenuPaint paint, DockTones tones, float x, float y, float width, double mouseX, double mouseY,
                  float alpha) {
            lineHeight = paint.lineHeight(TEXT);
            swatchX = x + width - INSET - 14;
            swatchY = y + 3;
            float room = swatchX - (x + INSET) - 4;
            middle(paint, TEXT, fit(paint, TEXT, name(), room), x + INSET, y + 10, DockTones.fade(tones.text, alpha));
            paint.rect(swatchX, swatchY, 14, 14, 6, DockTones.fade(tones.swatch, alpha));
            paint.rect(swatchX + 1.5f, swatchY + 1.5f, 11, 11, 4,
                DockTones.fade(0xFF000000 | value.get(), alpha));
            pickerX = swatchX + 7 - WIDTH / 2;
            pickerY = swatchY + 14 + 5 + 6;
        }

        @Override
        void drawOver(MenuPaint paint, DockTones tones, double mouseX, double mouseY, float alpha) {
            float open = opening.get();
            if (open < 0.01f) {
                return;
            }
            float[] hsb = hsb();
            if (Float.isNaN(hue) || hsb[1] > 0.001f && hsb[2] > 0.001f) {
                hue = hsb[0];
            }
            if (shading || hueing || alphaing) {
                drag(mouseX, mouseY);
                hsb = hsb();
            }
            float height = pickerHeight();
            float centerX = pickerX + WIDTH / 2;
            float centerY = pickerY + height / 2;
            float w = WIDTH * open;
            float h = height * open;
            float left = centerX - w / 2;
            float top = centerY - h / 2;
            float radius = 9.5f * open;
            paint.rect(left - 0.5f * open, top - 0.5f * open, w + open, h + open, radius,
                DockTones.fade(0xFF121218 & 0xFFFFFF | tones.edgeTop & 0xFF000000, alpha * open));
            paint.gradient(left, top, w, h, radius, DockTones.fade(tones.surfaceTop, alpha * open),
                DockTones.fade(tones.surfaceBottom, alpha * open));
            // The arrow pointing up at the swatch.
            float arrowY = top - 3;
            paint.line(centerX - 3, arrowY + 3, centerX, arrowY, 1, DockTones.fade(tones.surfaceTop, alpha * open));
            paint.line(centerX, arrowY, centerX + 3, arrowY + 3, 1, DockTones.fade(tones.surfaceTop, alpha * open));
            if (open <= 0.3f) {
                return;
            }
            float shown = Math.min(1, (open - 0.3f) / 0.7f) * alpha;
            paint.graphics().pose().pushMatrix();
            paint.graphics().pose().translate(centerX, centerY).scale(open, open).translate(-centerX, -centerY);
            float innerX = pickerX + PAD;
            float innerY = pickerY + PAD;
            label(paint, TEXT, fit(paint, TEXT, label, FIELD_WIDTH), innerX, innerY, DockTones.fade(tones.text, shown));
            float fieldY = innerY + titleHeight();
            int pure = 0xFF000000 | Color.HSBtoRGB(hue, 1, 1);
            paint.shape(innerX, fieldY, FIELD_WIDTH, FIELD_HEIGHT, 7, 7, 7, 7,
                DockTones.fade(0xFFFFFFFF, shown), DockTones.fade(pure, shown), DockTones.fade(0xFF000000, shown),
                DockTones.fade(0xFF000000, shown));
            float knobX = innerX + hsb[1] * FIELD_WIDTH;
            float knobY = fieldY + (1 - hsb[2]) * FIELD_HEIGHT;
            paint.glow(knobX - 1.5f, knobY - 1.5f, 5, DockTones.fade(tones.shadow, shown));
            paint.rect(knobX - 4.5f, knobY - 4.5f, 9, 9, 4.5f, DockTones.fade(0xFFFFFFFF, shown));
            paint.rect(knobX - 3, knobY - 3, 6, 6, 3, DockTones.fade(0xFF000000 | value.get(), shown));
            float railY = fieldY + FIELD_HEIGHT + GAP;
            hueRail(paint, innerX, railY, FIELD_WIDTH, RAIL, shown);
            paint.rect(innerX + hue * FIELD_WIDTH - 1.5f, railY + RAIL / 2 - 3.5f, 3, 7, 1.5f,
                DockTones.fade(0xFFFFFFFF, shown));
            float alphaY = railY + RAIL + GAP;
            alphaRail(paint, innerX, alphaY, FIELD_WIDTH, RAIL, value.get(), shown);
            paint.rect(innerX + (value.get() >>> 24) / 255f * FIELD_WIDTH - 1.5f, alphaY + RAIL / 2 - 3.5f, 3, 7, 1.5f,
                DockTones.fade(0xFFFFFFFF, shown));
            paint.graphics().pose().popMatrix();
        }

        /**
         * The alpha track: a checkerboard under a gradient from clear to the colour, both cut by the track's
         * rounding (the checkerboard is the 2.0 reference's shader, ADR-0255).
         */
        private static void alphaRail(MenuPaint paint, float x, float y, float width, float height, int argb, float alpha) {
            Style6Effects.checkerboard(paint.graphics(), x, y, width, height, 2, 2,
                DockTones.fade(CHECK_LIGHT, alpha), DockTones.fade(CHECK_DARK, alpha));
            int clear = DockTones.fade(argb & 0xFFFFFF, alpha);
            int solid = DockTones.fade(0xFF000000 | argb, alpha);
            paint.shape(x, y, width, height, 2, 2, 2, 2, clear, solid, solid, clear);
        }

        /** A rainbow rail: six gradient spans, the ends rounded. */
        private static void hueRail(MenuPaint paint, float x, float y, float width, float height, float alpha) {
            float span = width / 6;
            for (int i = 0; i < 6; i++) {
                int from = DockTones.fade(0xFF000000 | Color.HSBtoRGB(i / 6f, 1, 1), alpha);
                int to = DockTones.fade(0xFF000000 | Color.HSBtoRGB((i + 1) / 6f, 1, 1), alpha);
                float left = i == 0 ? 2 : 0;
                float right = i == 5 ? 2 : 0;
                paint.shape(x + i * span, y, span + (i < 5 ? 0.05f : 0), height, left, right, right, left,
                    from, to, to, from);
            }
        }

        @Override
        boolean open() {
            return opened;
        }

        @Override
        boolean clickOver(double mouseX, double mouseY, int button) {
            if (!opened || opening.get() < 0.5f) {
                return false;
            }
            if (!Row.inside(mouseX, mouseY, pickerX, pickerY, WIDTH, pickerHeight())) {
                return false;
            }
            float innerX = pickerX + PAD;
            float fieldY = pickerY + PAD + titleHeight();
            float railY = fieldY + FIELD_HEIGHT + GAP;
            float alphaY = railY + RAIL + GAP;
            if (Row.inside(mouseX, mouseY, innerX, fieldY, FIELD_WIDTH, FIELD_HEIGHT)) {
                shading = true;
            } else if (Row.inside(mouseX, mouseY, innerX, railY - 3, FIELD_WIDTH, RAIL + 6)) {
                hueing = true;
            } else if (Row.inside(mouseX, mouseY, innerX, alphaY - 3, FIELD_WIDTH, RAIL + 6)) {
                alphaing = true;
            }
            drag(mouseX, mouseY);
            return true;
        }

        @Override
        void drag(double mouseX, double mouseY) {
            float innerX = pickerX + PAD;
            float fieldY = pickerY + PAD + titleHeight();
            float[] hsb = hsb();
            if (shading) {
                float saturation = Math.clamp((float) (mouseX - innerX) / FIELD_WIDTH, 0, 1);
                float brightness = 1 - Math.clamp((float) (mouseY - fieldY) / FIELD_HEIGHT, 0, 1);
                store(hue, saturation, brightness);
            } else if (hueing) {
                hue = Math.clamp((float) (mouseX - innerX) / FIELD_WIDTH, 0, 1);
                store(hue, hsb[1], hsb[2]);
            } else if (alphaing) {
                int opacity = Math.round(Math.clamp((float) (mouseX - innerX) / FIELD_WIDTH, 0, 1) * 255);
                set.accept(opacity << 24 | value.get() & 0xFFFFFF);
            }
        }

        @Override
        void release() {
            shading = false;
            hueing = false;
            alphaing = false;
        }

        @Override
        void close() {
            if (opened) {
                opened = false;
                opening.to(0, 0.15, DockAnim.OUT_QUAD);
            }
        }

        @Override
        boolean points(double mouseX, double mouseY) {
            if (shading || hueing || alphaing || Row.inside(mouseX, mouseY, swatchX, swatchY, 14, 14)) {
                return true;
            }
            if (!opened || opening.get() < 0.5f) {
                return false;
            }
            float innerX = pickerX + PAD;
            float fieldY = pickerY + PAD + titleHeight();
            float railY = fieldY + FIELD_HEIGHT + GAP;
            return Row.inside(mouseX, mouseY, innerX, fieldY, FIELD_WIDTH, FIELD_HEIGHT)
                || Row.inside(mouseX, mouseY, innerX, railY - 3, FIELD_WIDTH, RAIL + 6)
                || Row.inside(mouseX, mouseY, innerX, railY + RAIL + GAP - 3, FIELD_WIDTH, RAIL + 6);
        }

        @Override
        boolean click(double mouseX, double mouseY, float x, float y, float width, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && Row.inside(mouseX, mouseY, swatchX, swatchY, 14, 14)) {
                opened = !opened;
                opening.to(opened ? 1 : 0, opened ? 0.25 : 0.15, opened ? DockAnim.OUT_BACK : DockAnim.OUT_QUAD);
                return true;
            }
            return false;
        }
    }
}
