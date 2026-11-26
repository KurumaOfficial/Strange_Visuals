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
import dev.kuruma.render.Style7Anim;
import dev.kuruma.render.Style7Font;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.Style7Tones;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

/**
 * The setting rows of the style 7 layout: style 7's setting components ({@code BooleanSettingComponent},
 * {@code SliderSettingComponent}, {@code ModeSettingComponent}, {@code ColorSettingComponent},
 * {@code BindSettingComponent}, {@code TextSettingComponent}) at their sizes, colours and timings.
 * Each row fades between its module's off and on looks ({@link Style7Row#alphaByState}).
 *
 * <p>Kuruma's kinds style 7 lacks take the nearest of its components: several choices are its mode list
 * with a tick on each chosen option; an action and the item themes are a row with a box at the right
 * in its bind look; several colours are one colour row each.
 */
final class Style7Rows {

    static final float PADDING = 5;

    private Style7Rows() {
    }

    /** The rows of a feature's settings; toggle groups are a switch row, plain groups have none. */
    static List<Style7Row> of(List<Setting<?>> settings, MenuWidgetHost host) {
        List<Style7Row> rows = new ArrayList<>();
        for (Setting<?> setting : settings) {
            switch (setting) {
                case GroupSetting group -> {
                    if (group.hasToggle()) {
                        rows.add(new Toggle(group, group::value, group::set, host));
                    }
                }
                case ActionSetting action -> rows.add(new Button(action, action::invoke, host));
                case BooleanSetting bool -> rows.add(new Toggle(bool, bool::get, bool::set, host));
                case IntSetting number -> rows.add(new Slider(number, number::get,
                    value -> number.set(Math.round(value)), number.min(), number.max(), 1, host));
                case FloatSetting number -> rows.add(new Slider(number, number::get, number::set,
                    number.min(), number.max(), step(number), host));
                case EnumSetting<?> choice -> rows.add(enumRow(choice, host));
                case DynamicSelectSetting choice -> rows.add(new Mode(choice, () -> labels(choice, host),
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

    private static <E extends Enum<E>> Style7Row enumRow(EnumSetting<E> choice, MenuWidgetHost host) {
        return new Mode(choice, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.options()) {
                labels.add(host.lang(choice.optionKey(option)));
            }
            return labels;
        }, i -> i == choice.options().indexOf(choice.value()), i -> choice.set(choice.options().get(i)), false, host);
    }

    private static <E extends Enum<E>> Style7Row multiRow(MultiSelectSetting<E> choice, MenuWidgetHost host) {
        return new Mode(choice, () -> {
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

    static boolean inside(double px, double py, float x, float y, float w, float h) {
        return px >= x && px <= x + w && py >= y && py <= y + h;
    }

    /** Style 7's {@code calcMidY}: the top that centres {@code inner} in {@code outer} from {@code top}. */
    static float middle(float top, float outer, float inner) {
        return top + (outer - inner) / 2.0f;
    }

    /** Style 7's rows' box: {@code BLURRED_RECT} radius 3, surface 0.03 to 0.05, border of the title 0.05 to 0.08. */
    static void box(GuiGraphics graphics, Style7Tones tones, Style7Row row, float x, float y, float w, float h) {
        Style7Look.blurred(graphics, x, y, w, h, 3.0f, tones.surface(row.alphaByState(0.03f, 0.05f)), 1.0f,
            tones.title(row.alphaByState(0.05f, 0.08f)));
    }

    // --- rows ------------------------------------------------------------------------------------

    /** One setting in a module's open card ({@code ModuleSettingComponent}). */
    abstract static class Style7Row {
        final Setting<?> setting;
        final MenuWidgetHost host;
        private final Style7Anim visible;
        float x;
        float y;
        float width;
        float alpha = 1;
        float enable = 1;
        float parentOpen = 1;

        Style7Row(Setting<?> setting, MenuWidgetHost host) {
            this.setting = setting;
            this.host = host;
            this.visible = new Style7Anim(setting == null || shown() ? 1.0f : 0.0f);
        }

        /** Style 7's {@code getComponentHeight}. */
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

        /** Style 7's {@code visibleProgress}: in over 170 ms (standard), out at once. */
        float visibleProgress() {
            if (!shown()) {
                return visible.animate(0.0f, 0.0f, Style7Anim.STANDARD);
            }
            return visible.animate(1.0f, 170.0f, Style7Anim.STANDARD);
        }

        String name() {
            return host.lang(setting.nameKey());
        }

        /** Style 7's {@code alphaByState}: from the off value to the on one by the module's state, times the row's opacity. */
        float alphaByState(float off, float on) {
            return (off + (on - off) * enable) * alpha;
        }

        boolean hovered(double mx, double my) {
            return inside(mx, my, x, y, width, height());
        }

        abstract void render(GuiGraphics graphics, Style7Tones tones, double mx, double my);

        boolean click(double mx, double my, int button) {
            return false;
        }

        void release(double mx, double my, int button) {
        }

        boolean key(int key) {
            return false;
        }

        boolean type(int codePoint) {
            return false;
        }

        boolean listening() {
            return false;
        }

        void close() {
        }
    }

    /** {@code BooleanSettingComponent}: 15 high, its name 6.4, style 7's switch ({@code HudElements}) at the right. */
    static final class Toggle extends Style7Row {
        private final Supplier<Boolean> value;
        private final Consumer<Boolean> set;
        private final Style7Anim toggle;

        Toggle(Setting<?> setting, Supplier<Boolean> value, Consumer<Boolean> set, MenuWidgetHost host) {
            super(setting, host);
            this.value = value;
            this.set = set;
            this.toggle = new Style7Anim(value.get() ? 1.0f : 0.0f);
        }

        @Override
        float height() {
            return 15.0f;
        }

        @Override
        void render(GuiGraphics graphics, Style7Tones tones, double mx, double my) {
            box(graphics, tones, this, x, y, width, height());
            Style7Look.text(graphics, Style7Font.REGULAR, name(), x + PADDING, y + 3.3f, 6.4f,
                tones.title(alphaByState(0.32f, 1.0f)));
            float t = toggle.animate(value.get() ? 1.0f : 0.0f, 180.0f, Style7Anim.EMPHASIZED_DECELERATE);
            toggleSwitch(graphics, tones, x, y, width, height(), PADDING, t, alpha, enable);
        }

        @Override
        boolean click(double mx, double my, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && hovered(mx, my)) {
                boolean now = !value.get();
                set.accept(now);
                host.interfaceSound(InterfaceEvent.toggle(now));
                return true;
            }
            return false;
        }
    }

    /**
     * Style 7's {@code HudElements.render}: a track 0.55 of the row high and 1.7 times as wide at the
     * right, a knob two less than the track.
     */
    static void toggleSwitch(GuiGraphics graphics, Style7Tones tones, float x, float y, float w, float h, float padding,
                             float t, float alpha, float enable) {
        float trackHeight = h * 0.55f;
        float trackWidth = trackHeight * 1.7f;
        float trackX = x + w - padding - trackWidth;
        float trackY = y + (h - trackHeight) * 0.5f;
        float e = Math.clamp(enable, 0.0f, 1.0f);
        float a = Math.clamp(alpha, 0.0f, 1.0f);
        int off = tones.value((0.06f + (0.12f - 0.06f) * e) * a);
        int on = tones.title((0.14f + (0.28f - 0.14f) * e) * a);
        int track = Style7Tones.lerp(off, on, t);
        int knob = tones.title((0.45f + (0.9f - 0.45f) * e) * a);
        Style7Look.rect(graphics, trackX, trackY, trackWidth, trackHeight, trackHeight / 2.8f, track);
        float size = trackHeight - 2.0f;
        float knobX = trackX + 1.0f + (trackWidth - size - 2.0f) * t;
        Style7Look.rect(graphics, knobX, trackY + 1.0f, size, size, size / 3.0f, knob);
    }

    /** {@code SliderSettingComponent}: 22 high, its value at the right of its name, a rail 3 high at the foot. */
    static final class Slider extends Style7Row {
        private final Supplier<? extends Number> value;
        private final Consumer<Float> set;
        private final float min;
        private final float max;
        private final float step;
        private final Style7Anim progress;
        private final DecimalFormat format = new DecimalFormat("0.##");
        private boolean dragging;

        Slider(Setting<?> setting, Supplier<? extends Number> value, Consumer<Float> set, float min, float max,
               float step, MenuWidgetHost host) {
            super(setting, host);
            this.value = value;
            this.set = set;
            this.min = min;
            this.max = max;
            this.step = step;
            this.progress = new Style7Anim(fraction());
        }

        private float fraction() {
            float range = max - min;
            return range > 0 ? Math.clamp((value.get().floatValue() - min) / range, 0.0f, 1.0f) : 0.0f;
        }

        @Override
        float height() {
            return 22.0f;
        }

        @Override
        void render(GuiGraphics graphics, Style7Tones tones, double mx, double my) {
            box(graphics, tones, this, x, y, width, height());
            float titleY = y + 3.3f;
            Style7Look.text(graphics, Style7Font.REGULAR, name(), x + PADDING, titleY, 6.4f,
                tones.title(alphaByState(0.32f, 1.0f)));
            float shown = progress.animate(fraction(), 120.0f, Style7Anim.STANDARD_DECELERATE);
            String text = format.format(value.get().floatValue());
            float textWidth = Style7Look.width(Style7Font.REGULAR, text, 6.2f);
            Style7Look.text(graphics, Style7Font.REGULAR, text, x + width - PADDING - textWidth, titleY, 6.2f,
                tones.value(alphaByState(0.28f, 0.78f)));
            float railX = x + PADDING;
            float railWidth = Math.max(width - PADDING * 2.0f, 0.0f);
            float railHeight = 3.0f;
            float railY = y + height() - railHeight - 4.2f;
            float filled = railWidth * shown;
            Style7Look.rect(graphics, railX, railY, railWidth, railHeight, 0.5f, tones.value(alphaByState(0.05f, 0.12f)));
            if (filled > 0.0f) {
                Style7Look.rect(graphics, railX, railY, filled, railHeight, 0.5f, tones.title(alphaByState(0.18f, 0.44f)));
            }
            float knob = dragging ? 5.6f : 5.0f;
            float knobX = Math.clamp(railX + filled - knob * 0.5f, railX - knob * 0.5f, railX + railWidth - knob * 0.5f);
            float knobY = railY + railHeight * 0.5f - knob * 0.5f;
            Style7Look.rect(graphics, knobX, knobY, knob, knob, knob / 3.0f, tones.title(alphaByState(0.5f, 0.95f)));
            if (dragging) {
                follow(mx, railX, railWidth);
            }
        }

        private void follow(double mx, float railX, float railWidth) {
            if (railWidth <= 0) {
                return;
            }
            float t = Math.clamp((float) (mx - railX) / railWidth, 0.0f, 1.0f);
            float raw = min + (max - min) * t;
            float snapped = step > 0 ? min + Math.round((raw - min) / step) * step : raw;
            set.accept(Math.clamp(snapped, min, max));
        }

        @Override
        boolean click(double mx, double my, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT || !hovered(mx, my)) {
                return false;
            }
            float railWidth = Math.max(width - PADDING * 2.0f, 0.0f);
            float railX = x + PADDING;
            if (mx < railX - 3.0f || mx > railX + railWidth + 3.0f || railWidth <= 0.0f) {
                return false;
            }
            dragging = true;
            follow(mx, railX, railWidth);
            return true;
        }

        @Override
        void release(double mx, double my, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                dragging = false;
            }
        }

        @Override
        void close() {
            dragging = false;
        }
    }

    /** {@code ModeSettingComponent}: 15 high, a selector at the right that opens into the list of options. */
    static final class Mode extends Style7Row {
        private static final float BASE = 15.0f;
        private static final float OPTION_HEIGHT = 11.0f;
        private static final float OPTION_GAP = 2.0f;
        private static final float OPTION_TEXT = 5.8f;
        private static final float OPTION_LEFT = 5.0f;
        private static final float TEXT_TO_ICON = 4.0f;
        private static final float ICON_RIGHT = 5.0f;
        private final Supplier<List<String>> labels;
        private final IntPredicate chosen;
        private final IntConsumer pick;
        private final boolean several;
        private final Style7Anim openAnim = new Style7Anim();
        private final Style7Anim selectorHover = new Style7Anim();
        private final Map<Integer, Style7Anim> optionAnims = new HashMap<>();
        private final Map<Integer, Style7Anim> optionHovers = new HashMap<>();
        private boolean open;

        Mode(Setting<?> setting, Supplier<List<String>> labels, IntPredicate chosen, IntConsumer pick,
             boolean several, MenuWidgetHost host) {
            super(setting, host);
            this.labels = labels;
            this.chosen = chosen;
            this.pick = pick;
            this.several = several;
        }

        private float openProgress() {
            return openAnim.animate(open ? 1.0f : 0.0f, 320.0f, Style7Anim.STANDARD);
        }

        private String display(List<String> options) {
            StringBuilder shown = new StringBuilder();
            for (int i = 0; i < options.size(); i++) {
                if (chosen.test(i)) {
                    if (!shown.isEmpty()) {
                        shown.append(", ");
                    }
                    shown.append(options.get(i));
                }
            }
            return shown.isEmpty() ? "-" : shown.toString();
        }

        private float optionsHeight(int count) {
            return Math.max(count * (OPTION_HEIGHT + OPTION_GAP) - OPTION_GAP, 0.0f);
        }

        @Override
        float height() {
            return BASE + (optionsHeight(labels.get().size()) + 4.0f) * openProgress();
        }

        /** Style 7's {@code selectorRect}: x, y, width, height. */
        private float[] selector(float progress, List<String> options) {
            float selectorHeight = BASE * 0.7f;
            float textSize = selectorHeight * 0.58f;
            float displayWidth = Style7Look.width(Style7Font.REGULAR, display(options), textSize);
            Float widest = null;
            for (String option : options) {
                float w = Style7Look.width(Style7Font.REGULAR, option, OPTION_TEXT);
                widest = widest == null ? w : Math.max(widest, w);
            }
            float optionWidth = widest != null ? widest : 0.0f;
            float iconWidth = Style7Look.width(Style7Font.ICON, "h", OPTION_TEXT);
            float iconRight = ICON_RIGHT + PADDING;
            float closed = displayWidth + PADDING * 2.0f;
            float opened = OPTION_LEFT + optionWidth + TEXT_TO_ICON + iconWidth + iconRight;
            float between = closed + (opened - closed) * progress;
            float nameSize = BASE * 0.42f;
            float nameWidth = Style7Look.width(Style7Font.REGULAR, name(), nameSize);
            float room = Math.max(width - PADDING * 2.0f, 0.0f);
            float least = Math.min(closed, room);
            float most = Math.max(Math.min(room, width - (PADDING * 3.0f + nameWidth + 6.0f)), least);
            float w = progress <= 0.001f ? least : Math.clamp(between, least, most);
            return new float[] {x + width - PADDING - w, middle(y, BASE, selectorHeight), w, selectorHeight};
        }

        @Override
        void render(GuiGraphics graphics, Style7Tones tones, double mx, double my) {
            List<String> options = labels.get();
            float progress = openProgress();
            float[] rect = selector(progress, options);
            float sx = rect[0];
            float sy = rect[1];
            float sw = rect[2];
            float sh = rect[3];
            boolean overSelector = inside(mx, my, sx, sy, sw, sh);
            float hover = Math.clamp(selectorHover.animate(overSelector ? 1.0f : 0.0f, 170.0f,
                Style7Anim.STANDARD_DECELERATE), 0.0f, 1.0f);
            float listHeight = Math.max(optionsHeight(options.size()) + 4.0f, 0.0f);
            float selectorFull = sh + listHeight * progress;
            float titleY = y + 3.3f;
            Style7Look.blurred(graphics, x, y, width, height(), 3.0f, tones.surface(alphaByState(0.03f, 0.05f)), 1.0f,
                tones.title(alphaByState(0.05f, 0.08f)));
            float nameSize = BASE * 0.42f;
            Style7Look.text(graphics, Style7Font.REGULAR, name(), x + PADDING, titleY, nameSize,
                tones.title(alphaByState(0.32f, 1.0f)));
            Style7Look.blurred(graphics, sx, sy, sw, selectorFull, 2.2f,
                tones.surface(alphaByState(0.03f + 0.025f * hover, 0.05f + 0.025f * hover)), 1.0f,
                tones.title(alphaByState(0.05f + 0.05f * hover, 0.08f + 0.05f * hover)));
            float innerX = sx + 0.75f;
            float innerY = sy + 0.75f;
            float innerW = Math.max(sw - 1.5f, 0.0f);
            float innerH = Math.max(selectorFull - 1.5f, 0.0f);
            boolean clipped = parentOpen >= 0.999f && innerW > 0.0f && innerH > 0.0f;
            if (clipped) {
                Style7Look.pushClip(graphics, innerX, innerY, innerW, innerH);
            }
            try {
                float textSize = sh * 0.58f;
                String shown = display(options);
                float shownWidth = Style7Look.width(Style7Font.REGULAR, shown, textSize);
                Style7Look.text(graphics, Style7Font.REGULAR, shown,
                    sx + (sw / 2.0f - shownWidth / 2.0f) * progress + PADDING * (1.0f - progress), titleY + 0.5f,
                    textSize, tones.value(alphaByState(0.28f, 0.78f)));
                if (progress <= 0.01f) {
                    return;
                }
                float dividerWidth = Math.max(sw - PADDING, 0.0f);
                Style7Look.rect(graphics, sx + PADDING / 2.0f, sy + 10.0f, dividerWidth, 1.5f, 0.5f,
                    tones.surface(alphaByState(0.05f, 0.12f) * progress));
                float optionY = sy + sh + 2.0f;
                for (int i = 0; i < options.size(); i++) {
                    boolean picked = chosen.test(i);
                    Style7Anim pickAnim = optionAnims.computeIfAbsent(i, k -> new Style7Anim(picked ? 1.0f : 0.0f));
                    float sel = pickAnim.animate(picked ? 1.0f : 0.0f, 240.0f, Style7Anim.STANDARD);
                    boolean over = inside(mx, my, sx + 2.0f, optionY, sw - 4.0f, OPTION_HEIGHT);
                    Style7Anim hoverAnim = optionHovers.computeIfAbsent(i, k -> new Style7Anim());
                    float lit = Math.clamp(hoverAnim.animate(over ? 1.0f : 0.0f, 170.0f, Style7Anim.STANDARD_DECELERATE),
                        0.0f, 1.0f);
                    float dim = alphaByState(0.26f, 0.62f);
                    float bright = alphaByState(0.4f, 0.9f);
                    float mix = Math.max(sel, lit * 0.72f);
                    float a = (dim + (bright - dim) * mix) * progress;
                    float iconRight = ICON_RIGHT + PADDING;
                    Style7Look.text(graphics, Style7Font.REGULAR, options.get(i), sx + OPTION_LEFT + 2.0f * progress * mix,
                        optionY + 2.0f, OPTION_TEXT, tones.title(a));
                    Style7Look.text(graphics, Style7Font.ICON, "h", sx + sw - iconRight + 2.0f * (1.0f - sel), optionY + 3.0f,
                        OPTION_TEXT, tones.icon(a * progress * sel));
                    optionY += OPTION_HEIGHT + OPTION_GAP;
                }
            } finally {
                if (clipped) {
                    Style7Look.popClip();
                }
            }
        }

        @Override
        boolean click(double mx, double my, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return false;
            }
            List<String> options = labels.get();
            float[] rect = selector(openProgress(), options);
            if (inside(mx, my, rect[0], rect[1], rect[2], rect[3])) {
                open = !open;
                return true;
            }
            if (!open) {
                return false;
            }
            float optionY = rect[1] + rect[3] + 2.0f;
            for (int i = 0; i < options.size(); i++) {
                if (inside(mx, my, rect[0] + 2.0f, optionY, rect[2] - 4.0f, OPTION_HEIGHT)) {
                    pick.accept(i);
                    if (!several) {
                        open = false;
                    }
                    return true;
                }
                optionY += OPTION_HEIGHT + OPTION_GAP;
            }
            if (!hovered(mx, my)) {
                open = false;
            }
            return false;
        }

        @Override
        void close() {
            open = false;
        }
    }

    /** {@code ColorSettingComponent}: 15 high with a swatch at the right; opens a field, a hue bar, an alpha bar and two buttons. */
    static final class Swatch extends Style7Row {
        private static final float ROW = 15.0f;
        private static final float GAP = 2.0f;
        private static final float PICKER = 34.0f;
        private static final float HUE = 5.0f;
        private static final float ALPHA = 5.0f;
        private static final float BUTTON = 8.5f;
        private static Integer copied;
        private final Supplier<Integer> value;
        private final IntConsumer set;
        private final String label;
        private final boolean editAlpha;
        private final Style7Anim openAnim = new Style7Anim();
        private final Style7Anim copyHover = new Style7Anim();
        private final Style7Anim pasteHover = new Style7Anim();
        private boolean open;
        private boolean initialised;
        private int last;
        private float hue;
        private float saturation = 1.0f;
        private float brightness = 1.0f;
        private float alphaValue = 1.0f;
        private boolean draggingPicker;
        private boolean draggingHue;
        private boolean draggingAlpha;

        Swatch(Setting<?> setting, Supplier<Integer> value, IntConsumer set, String label, MenuWidgetHost host) {
            this(setting, value, set, label, host, true);
        }

        Swatch(Setting<?> setting, Supplier<Integer> value, IntConsumer set, String label, MenuWidgetHost host,
               boolean editAlpha) {
            super(setting, host);
            this.value = value;
            this.set = set;
            this.label = label;
            this.editAlpha = editAlpha;
            this.last = value.get();
        }

        @Override
        String name() {
            return label == null ? super.name() : label;
        }

        private float openProgress() {
            return openAnim.animate(open ? 1.0f : 0.0f, 240.0f, Style7Anim.STANDARD_DECELERATE);
        }

        private float section() {
            return GAP + PICKER + GAP + HUE + GAP + BUTTON + GAP + (editAlpha ? ALPHA + GAP : 0);
        }

        void expanded(boolean expanded) {
            open = expanded;
            if (!open) {
                stop();
                openAnim.snap(0);
            }
        }

        @Override
        float height() {
            return ROW + section() * openProgress();
        }

        private float[] preview() {
            float w = 16.0f;
            float h = 9.0f;
            return new float[] {x + width - PADDING - w, middle(y, ROW, h), w, h};
        }

        /** picker, hue, alpha, copy, paste: x, y, w, h each. */
        private float[][] layout() {
            float left = x + PADDING;
            float w = Math.max(width - PADDING * 2.0f, 0.0f);
            float pickerY = y + ROW + GAP;
            float hueY = pickerY + PICKER + GAP;
            float alphaY = hueY + HUE + GAP;
            float buttonY = editAlpha ? alphaY + ALPHA + GAP : alphaY;
            float half = Math.max(w - GAP, 0.0f) * 0.5f;
            return new float[][] {
                {left, pickerY, w, PICKER}, {left, hueY, w, HUE}, {left, alphaY, w, ALPHA},
                {left, buttonY, half, BUTTON}, {left + half + GAP, buttonY, half, BUTTON}};
        }

        private void sync() {
            int color = value.get();
            if (!initialised || color != last) {
                float[] hsb = Color.RGBtoHSB(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, null);
                hue = hsb[0];
                saturation = hsb[1];
                brightness = hsb[2];
                alphaValue = (color >>> 24) / 255.0f;
                last = color;
                initialised = true;
            }
        }

        private void apply() {
            int rgb = Color.HSBtoRGB(hue, saturation, brightness) & 0xFFFFFF;
            int a = Math.clamp(Math.round(alphaValue * 255.0f), 0, 255);
            int color = a << 24 | rgb;
            set.accept(color);
            last = color;
            initialised = true;
        }

        private static int withUiAlpha(int color, float alpha) {
            float f = Math.clamp(alpha, 0.0f, 1.0f);
            int a = Math.clamp(Math.round((color >>> 24) * f), 0, 255);
            return a << 24 | color & 0xFFFFFF;
        }

        @Override
        void render(GuiGraphics graphics, Style7Tones tones, double mx, double my) {
            sync();
            float progress = openProgress();
            Style7Look.blurred(graphics, x, y, width, height(), 3.0f, tones.surface(alphaByState(0.03f, 0.05f)), 1.0f,
                tones.title(alphaByState(0.05f, 0.08f)));
            Style7Look.text(graphics, Style7Font.REGULAR, name(), x + PADDING, y + 3.3f, 6.6f,
                tones.title(alphaByState(0.32f, 1.0f)));
            float[] p = preview();
            int dark = Style7Tones.withAlpha(0xFF1C1C1C, alphaByState(0.16f, 0.28f));
            int light = Style7Tones.withAlpha(0xFF555555, alphaByState(0.16f, 0.28f));
            Style7Look.across(graphics, p[0], p[1], p[2], p[3], 2.0f, light, dark);
            Style7Look.rect(graphics, p[0], p[1], p[2], p[3], 2.0f, withUiAlpha(value.get(), alpha));
            if (progress <= 0.001f) {
                return;
            }
            Style7Look.rect(graphics, x + PADDING + width / 2.0f * (1.0f - progress), y + 13.5f,
                (width - PADDING * 2.0f) * progress, 1.5f, 0.5f, tones.surface(alphaByState(0.05f, 0.12f) * progress));
            float[][] l = layout();
            if (draggingPicker) {
                pickAt(mx, my, l[0]);
            }
            if (draggingHue) {
                hueAt(mx, l[1]);
            }
            if (draggingAlpha) {
                alphaAt(mx, l[2]);
            }
            float a = Math.clamp(alpha * progress, 0.0f, 1.0f);
            float sectionTop = y + ROW;
            float sectionHeight = section() * progress;
            if (sectionHeight > 0.0f) {
                Style7Look.pushClip(graphics, x, sectionTop, width, sectionHeight);
            }
            try {
                drawPicker(graphics, l[0], a);
                drawHue(graphics, l[1], a);
                if (editAlpha) {
                    drawAlpha(graphics, l[2], a);
                }
                float copyLit = copyHover.animate(inside(mx, my, l[3][0], l[3][1], l[3][2], l[3][3]) ? 1.0f : 0.0f,
                    170.0f, Style7Anim.STANDARD_DECELERATE);
                float pasteLit = pasteHover.animate(inside(mx, my, l[4][0], l[4][1], l[4][2], l[4][3]) ? 1.0f : 0.0f,
                    170.0f, Style7Anim.STANDARD_DECELERATE);
                drawButton(graphics, tones, l[3], host.widgetText("copy"), progress, copyLit);
                drawButton(graphics, tones, l[4], host.widgetText("paste"), progress, pasteLit);
            } finally {
                if (sectionHeight > 0.0f) {
                    Style7Look.popClip();
                }
            }
        }

        private void drawPicker(GuiGraphics graphics, float[] r, float a) {
            int pure = withUiAlpha(Color.HSBtoRGB(hue, 1.0f, 1.0f) | 0xFF000000, a);
            int white = Math.clamp(Math.round(255.0f * a), 0, 255) << 24 | 0xFFFFFF;
            Style7Look.field(graphics, r[0], r[1], r[2], r[3], 2.0f, white, pure);
            float knobX = Math.clamp(r[0] + saturation * r[2], r[0], r[0] + r[2]);
            float knobY = Math.clamp(r[1] + (1.0f - brightness) * r[3], r[1], r[1] + r[3]);
            Style7Look.rect(graphics, knobX - 2.5f, knobY - 2.5f, 5.0f, 5.0f, 1.5f, Style7Tones.withAlpha(0xFFFFFFFF, 0.96f * a));
        }

        private void drawHue(GuiGraphics graphics, float[] r, float a) {
            Style7Look.hue(graphics, r[0], r[1], r[2], r[3], 1.4f, a);
            float markX = Math.clamp(r[0] + hue * r[2], r[0], r[0] + r[2]);
            Style7Look.rect(graphics, markX - 1.0f, r[1] - 1.0f, 2.0f, r[3] + 2.0f, 0.8f,
                Style7Tones.withAlpha(0xFFFFFFFF, 0.92f * a));
        }

        private void drawAlpha(GuiGraphics graphics, float[] r, float a) {
            int dark = Style7Tones.withAlpha(0xFF1E1E1E, 0.32f * a);
            int light = Style7Tones.withAlpha(0xFF646464, 0.32f * a);
            Style7Look.across(graphics, r[0], r[1], r[2], r[3], 1.4f, light, dark);
            int color = value.get();
            int clear = color & 0xFFFFFF;
            int solid = withUiAlpha(0xFF000000 | color & 0xFFFFFF, a);
            Style7Look.across(graphics, r[0], r[1], r[2], r[3], 1.4f, clear, solid);
            float markX = Math.clamp(r[0] + alphaValue * r[2], r[0], r[0] + r[2]);
            Style7Look.rect(graphics, markX - 1.0f, r[1] - 1.0f, 2.0f, r[3] + 2.0f, 0.8f,
                Style7Tones.withAlpha(0xFFFFFFFF, 0.92f * a));
        }

        private void drawButton(GuiGraphics graphics, Style7Tones tones, float[] r, String text, float progress,
                                float hover) {
            float lift = 0.05f * Math.clamp(hover, 0.0f, 1.0f);
            Style7Look.blurred(graphics, r[0], r[1], r[2], r[3], 2.0f,
                tones.surface(alphaByState(0.04f + lift, 0.09f + lift) * progress), 1.0f,
                tones.title(alphaByState(0.06f + lift, 0.13f + lift) * progress));
            float size = 5.6f;
            float w = Style7Look.width(Style7Font.REGULAR, text, size);
            Style7Look.text(graphics, Style7Font.REGULAR, text, r[0] + (r[2] - w) * 0.5f, middle(r[1], r[3], size) - 0.7f,
                size, tones.title(alphaByState(0.24f + lift, 0.72f + lift) * progress));
        }

        private void pickAt(double mx, double my, float[] r) {
            if (r[2] <= 0 || r[3] <= 0) {
                return;
            }
            saturation = Math.clamp((float) (mx - r[0]) / r[2], 0.0f, 1.0f);
            brightness = Math.clamp(1.0f - (float) (my - r[1]) / r[3], 0.0f, 1.0f);
            apply();
        }

        private void hueAt(double mx, float[] r) {
            if (r[2] <= 0) {
                return;
            }
            hue = Math.clamp((float) (mx - r[0]) / r[2], 0.0f, 1.0f);
            apply();
        }

        private void alphaAt(double mx, float[] r) {
            if (r[2] <= 0) {
                return;
            }
            alphaValue = Math.clamp((float) (mx - r[0]) / r[2], 0.0f, 1.0f);
            apply();
        }

        @Override
        boolean click(double mx, double my, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return false;
            }
            sync();
            float[] p = preview();
            if (inside(mx, my, p[0], p[1], p[2], p[3])) {
                open = !open;
                if (!open) {
                    stop();
                }
                return true;
            }
            if (!open) {
                return false;
            }
            float[][] l = layout();
            if (inside(mx, my, l[0][0], l[0][1], l[0][2], l[0][3])) {
                draggingPicker = true;
                pickAt(mx, my, l[0]);
            } else if (inside(mx, my, l[1][0], l[1][1], l[1][2], l[1][3])) {
                draggingHue = true;
                hueAt(mx, l[1]);
            } else if (editAlpha && inside(mx, my, l[2][0], l[2][1], l[2][2], l[2][3])) {
                draggingAlpha = true;
                alphaAt(mx, l[2]);
            } else if (inside(mx, my, l[3][0], l[3][1], l[3][2], l[3][3])) {
                copied = value.get();
            } else if (inside(mx, my, l[4][0], l[4][1], l[4][2], l[4][3]) && copied != null) {
                set.accept(copied);
                initialised = false;
                sync();
            } else {
                return false;
            }
            return true;
        }

        private void stop() {
            draggingPicker = false;
            draggingHue = false;
            draggingAlpha = false;
        }

        @Override
        void release(double mx, double my, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                stop();
            }
        }

        @Override
        void close() {
            stop();
        }
    }

    /** {@code BindSettingComponent}: 15 high, a key box at the right that widens while it listens. */
    static final class Bind extends Style7Row {
        private static final float TITLE = 6.6f;
        private static final float KEY_TEXT = 5.8f;
        private final IntSupplier value;
        private final IntConsumer set;
        private final String label;
        private final Style7Anim widthAnim = new Style7Anim();
        private final Style7Anim focus = new Style7Anim();
        private final Style7Anim shift = new Style7Anim();
        private boolean listening;

        Bind(Setting<?> setting, IntSupplier value, IntConsumer set, MenuWidgetHost host) {
            this(setting, value, set, null, host);
        }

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
            return 15.0f;
        }

        private String keyText() {
            int code = value.getAsInt();
            return listening ? host.widgetText("press") : code == KeyBindSetting.UNBOUND ? host.widgetText("none")
                : SettingRows.keyName(code).toUpperCase(Locale.ROOT);
        }

        private float[] keyBox(String text) {
            float room = Math.max(width - PADDING * 2.0f, 0.0f);
            float nameWidth = Style7Look.width(Style7Font.REGULAR, name(), TITLE);
            float most = Math.clamp(width - (PADDING * 3.0f + nameWidth + 8.0f), 0.0f, room);
            float textWidth = Style7Look.width(Style7Font.REGULAR, text, KEY_TEXT);
            float wanted = textWidth + 4.0f * 2.0f + (listening ? 6.0f : 0.0f);
            float least = Math.min(15.0f, most);
            float w = most <= 0.0f ? 0.0f : Math.clamp(wanted, least, most);
            float shown = widthAnim.animate(w, 230.0f, Style7Anim.STANDARD);
            float h = height() * 0.72f;
            return new float[] {x + width - PADDING - shown, middle(y, height(), h), shown, h};
        }

        @Override
        void render(GuiGraphics graphics, Style7Tones tones, double mx, double my) {
            float lit = focus.animate(listening ? 1.0f : 0.0f, 220.0f, Style7Anim.STANDARD);
            float moved = shift.animate(listening ? 1.0f : 0.0f, 220.0f, Style7Anim.STANDARD);
            int surface = tones.surface(alphaByState(0.03f, 0.05f));
            int border = tones.title(alphaByState(0.05f, 0.08f));
            Style7Look.blurred(graphics, x, y, width, height(), 3.0f, surface, 1.0f, border);
            Style7Look.text(graphics, Style7Font.REGULAR, name(), x + PADDING, y + 3.3f, TITLE,
                tones.title(alphaByState(0.32f, 1.0f)));
            String text = keyText();
            float[] box = keyBox(text);
            Style7Look.blurred(graphics, box[0], box[1], box[2], box[3], 2.2f, surface, 1.0f, border);
            float textWidth = Style7Look.width(Style7Font.REGULAR, text, KEY_TEXT);
            Style7Look.text(graphics, Style7Font.REGULAR, text, box[0] + (box[2] - textWidth) * 0.5f + 0.8f * moved,
                box[1] + 1.8f, KEY_TEXT, tones.value(alphaByState(0.28f, 0.82f + 0.14f * lit)));
        }

        @Override
        boolean click(double mx, double my, int button) {
            if (listening && button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                // As the shared rows: a listening key takes the next other mouse button pressed.
                set.accept(button);
                listening = false;
                return true;
            }
            if (!hovered(mx, my)) {
                listening = false;
                return false;
            }
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                listening = !listening;
                return true;
            }
            return false;
        }

        @Override
        boolean key(int key) {
            if (!listening) {
                return false;
            }
            set.accept(key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_BACKSPACE || key == GLFW.GLFW_KEY_DELETE
                ? KeyBindSetting.UNBOUND : key);
            listening = false;
            return true;
        }

        @Override
        boolean listening() {
            return listening;
        }

        @Override
        void close() {
            listening = false;
        }
    }

    /** {@code TextSettingComponent}: 15 high, an input box at the right that grows with its text. */
    static final class Text extends Style7Row {
        private static final float TITLE = 6.6f;
        private static final float INPUT_TEXT = 5.9f;
        private final StringSetting text;
        private final Style7Anim widthAnim = new Style7Anim();
        private final Style7Anim focus = new Style7Anim();
        private boolean editing;
        private float lastWidth;
        private float lastMost;

        Text(StringSetting text, MenuWidgetHost host) {
            super(text, host);
            this.text = text;
        }

        @Override
        float height() {
            return 15.0f;
        }

        private String sizing() {
            String value = text.value();
            return value.isEmpty() ? host.widgetText("text") : value;
        }

        private float[] input(String shown) {
            float room = Math.max(width - PADDING * 2.0f, 0.0f);
            float nameWidth = Style7Look.width(Style7Font.REGULAR, name(), TITLE);
            float most = Math.clamp(width - (PADDING * 3.0f + nameWidth + 2.0f), 0.0f, room);
            float textWidth = Style7Look.width(Style7Font.REGULAR, shown, INPUT_TEXT);
            float wanted = textWidth + 4.0f * 2.0f + (editing ? 6.0f : 0.0f);
            float least = Math.min(26.0f, most);
            float w = most <= 0.0f ? 0.0f : Math.clamp(wanted, least, most);
            float duration = w > lastWidth ? 70.0f : 240.0f;
            float shownWidth = widthAnim.animate(w, duration, Style7Anim.STANDARD);
            lastWidth = shownWidth;
            lastMost = most;
            float h = height() * 0.72f;
            return new float[] {x + width - PADDING - shownWidth, middle(y, height(), h), shownWidth, h};
        }

        private String trim(String value, float room) {
            if (room <= 0.0f) {
                return "";
            }
            String shown = value;
            while (!shown.isEmpty() && Style7Look.width(Style7Font.REGULAR, shown, INPUT_TEXT) > room) {
                shown = shown.substring(0, shown.length() - 1);
            }
            return shown;
        }

        @Override
        void render(GuiGraphics graphics, Style7Tones tones, double mx, double my) {
            float lit = focus.animate(editing ? 1.0f : 0.0f, 220.0f, Style7Anim.STANDARD);
            int surface = tones.surface(alphaByState(0.03f, 0.05f));
            int border = tones.title(alphaByState(0.05f, 0.08f));
            Style7Look.blurred(graphics, x, y, width, height(), 3.0f, surface, 1.0f, border);
            Style7Look.text(graphics, Style7Font.REGULAR, name(), x + PADDING, y + 3.3f, TITLE,
                tones.title(alphaByState(0.32f, 1.0f)));
            float[] box = input(sizing());
            Style7Look.blurred(graphics, box[0], box[1], box[2], box[3], 2.2f, surface, 1.0f, border);
            String value = text.value();
            String shown = !value.isEmpty() ? value : !editing ? host.widgetText("text") : "";
            float room = Math.max(box[2] - 4.0f * 2.0f - 1.0f, 0.0f);
            boolean full = box[2] >= lastMost - 1.0f;
            String fitted = full ? trim(shown, room) : shown;
            boolean caret = editing && System.currentTimeMillis() / 450L % 2L == 0L;
            int color = !value.isEmpty() ? tones.value(alphaByState(0.3f, 0.82f + 0.1f * lit))
                : tones.value(alphaByState(0.18f, 0.42f));
            float caretWidth = editing ? Style7Look.width(Style7Font.REGULAR, "|", INPUT_TEXT) + 0.5f : 0.0f;
            float textWidth = Style7Look.width(Style7Font.REGULAR, fitted, INPUT_TEXT);
            float textX = box[0] + (box[2] - (textWidth + caretWidth)) * 0.5f;
            Style7Look.text(graphics, Style7Font.REGULAR, fitted, textX, box[1] + 1.8f, INPUT_TEXT, color);
            if (caret) {
                Style7Look.text(graphics, Style7Font.REGULAR, "|", textX + textWidth + 0.5f, box[1] + 1.8f, INPUT_TEXT, color);
            }
        }

        @Override
        boolean click(double mx, double my, int button) {
            float[] box = input(sizing());
            boolean inside = inside(mx, my, box[0], box[1], box[2], box[3]);
            editing = button == GLFW.GLFW_MOUSE_BUTTON_LEFT && inside;
            return editing;
        }

        @Override
        boolean key(int key) {
            if (!editing) {
                return false;
            }
            if (key == GLFW.GLFW_KEY_BACKSPACE) {
                String value = text.value();
                if (!value.isEmpty()) {
                    text.set(value.substring(0, value.offsetByCodePoints(value.length(), -1)));
                }
                return true;
            }
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_ESCAPE) {
                editing = false;
                return true;
            }
            return true;
        }

        @Override
        boolean type(int codePoint) {
            if (!editing || Character.isISOControl(codePoint)) {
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
            return editing;
        }

        @Override
        void close() {
            editing = false;
        }
    }

    /**
     * An action, or the item themes: Kuruma's kinds style 7 has no component for, drawn as its bind row
     * with an arrow in the box at the right; the whole row presses.
     */
    static final class Button extends Style7Row {
        private final Runnable action;
        private final Style7Anim hover = new Style7Anim();

        Button(Setting<?> setting, Runnable action, MenuWidgetHost host) {
            super(setting, host);
            this.action = action;
        }

        @Override
        float height() {
            return 15.0f;
        }

        @Override
        void render(GuiGraphics graphics, Style7Tones tones, double mx, double my) {
            float lit = Math.clamp(hover.animate(hovered(mx, my) ? 1.0f : 0.0f, 170.0f, Style7Anim.STANDARD_DECELERATE),
                0.0f, 1.0f);
            int surface = tones.surface(alphaByState(0.03f + 0.025f * lit, 0.05f + 0.025f * lit));
            int border = tones.title(alphaByState(0.05f + 0.05f * lit, 0.08f + 0.05f * lit));
            Style7Look.blurred(graphics, x, y, width, height(), 3.0f, tones.surface(alphaByState(0.03f, 0.05f)), 1.0f,
                tones.title(alphaByState(0.05f, 0.08f)));
            Style7Look.text(graphics, Style7Font.REGULAR, name(), x + PADDING, y + 3.3f, 6.6f,
                tones.title(alphaByState(0.32f, 1.0f)));
            float h = height() * 0.72f;
            float w = 15.0f;
            float bx = x + width - PADDING - w;
            float by = middle(y, height(), h);
            Style7Look.blurred(graphics, bx, by, w, h, 2.2f, surface, 1.0f, border);
            float size = 5.8f;
            float glyph = Style7Look.width(Style7Font.ICON2, ">", size);
            Style7Look.text(graphics, Style7Font.ICON2, ">", bx + (w - glyph) * 0.5f, middle(by, h, size),
                size, tones.value(alphaByState(0.28f, 0.82f + 0.14f * lit)));
        }

        @Override
        boolean click(double mx, double my, int button) {
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && hovered(mx, my)) {
                action.run();
                return true;
            }
            return false;
        }
    }
}
