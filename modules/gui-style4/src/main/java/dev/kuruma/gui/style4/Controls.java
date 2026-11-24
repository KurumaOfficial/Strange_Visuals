package dev.kuruma.gui.style4;

import dev.kuruma.api.anim.Style4Curves;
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
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import org.lwjgl.glfw.GLFW;

/**
 * The controls of the setting rows, as the reference's: each is laid against the right edge of the
 * card (276, or 266 beside the card's scroll bar) on the row's top, and remembers where it was last
 * drawn for the clicks that follow.
 */
final class Controls {

    static final float LABEL_SIZE = 13.0f;
    /** The reference measures one line of 13-unit text as 13 times the font's ascender. */
    static final float LINE = 13.0f * 0.995f;
    private static final GuiTexture LEFT = Ui.icon("left");
    private static final GuiTexture RIGHT = Ui.icon("right");
    private static final GuiTexture GEAR = Ui.icon("configs");
    private static final GuiTexture ARROW = Ui.icon("dropdown");
    private static final GuiTexture KEYBOARD = Ui.icon("keyboard");
    private static final GuiTexture CHECK = Ui.icon("check");
    /** Mouse buttons are codes below this, keys above. */
    private static final int MOUSE_BUTTONS = 8;

    private Controls() {
    }

    /** A control of a setting row. */
    abstract static class Control {
        final Setting<?> setting;
        /** The row's name, looked up each frame so a change of language shows at once. */
        private final Supplier<String> label;
        private Ui typography;
        float left;
        float top;
        /** Whether the row was drawn in the last frame; a hidden row takes no input. */
        boolean drawn;

        Control(Setting<?> setting, Supplier<String> label) {
            this.setting = setting;
            this.label = label;
        }

        String label() {
            return label.get();
        }

        final float textWidth(float size, CharSequence text) {
            return typography.width(size, text);
        }

        abstract float width();

        abstract float height();

        /** Draws the control with its right edge at {@code right}. */
        final void draw(Ui ui, float right, float top, float mouseX, float mouseY, float seconds, float alpha) {
            this.left = right - width();
            this.top = top;
            this.drawn = true;
            paint(ui, mouseX, mouseY, seconds, alpha);
        }

        abstract void paint(Ui ui, float mouseX, float mouseY, float seconds, float alpha);

        boolean inside(float mouseX, float mouseY) {
            return mouseX >= left && mouseX <= left + width() && mouseY >= top && mouseY <= top + height();
        }

        boolean press(float mouseX, float mouseY, int button) {
            return false;
        }

        void release() {
        }

        void drag(float mouseX, float mouseY) {
        }

        boolean key(int key, boolean control) {
            return false;
        }

        boolean type(int codePoint) {
            return false;
        }

        /** Whether the control takes the keyboard: a bind waiting for a key, a field being typed in. */
        boolean listening() {
            return false;
        }

        /** How far the control reaches below its row while open, for the card's scroll range. */
        float below() {
            return 0;
        }

        /** Parts drawn over the rows below, outside the card's clip: an open list. */
        void paintOver(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
        }

        /** Whether a press inside the parts drawn over the rows is taken. */
        boolean pressOver(float mouseX, float mouseY, int button) {
            return false;
        }

        boolean scrollOver(float mouseX, float mouseY, double amount) {
            return false;
        }

        /** Closes whatever the control has open. */
        void close() {
        }
    }

    /** The controls of a list of settings: groups become a button that opens them. */
    static List<Control> of(List<Setting<?>> settings, Style4Screen screen, Card card) {
        List<Control> controls = new ArrayList<>();
        for (Setting<?> setting : settings) {
            if (setting.group().isPresent() && !(setting instanceof GroupSetting)) {
                continue;
            }
            add(controls, setting, screen, card);
        }
        useTypography(controls, screen.ui());
        return controls;
    }

    /** The controls of one group's settings. */
    static List<Control> ofGroup(GroupSetting group, Style4Screen screen, Card card) {
        List<Control> controls = new ArrayList<>();
        if (group.hasToggle()) {
            controls.add(new Switch(group, () -> screen.lang(group.nameKey()), group::value, group::set));
        }
        for (Setting<?> setting : group.children()) {
            add(controls, setting, screen, card);
        }
        useTypography(controls, screen.ui());
        return controls;
    }

    private static void useTypography(List<Control> controls, Ui typography) {
        for (Control control : controls) {
            control.typography = typography;
        }
    }

    private static void add(List<Control> controls, Setting<?> setting, Style4Screen screen, Card card) {
        Supplier<String> name = () -> screen.lang(setting.nameKey());
        switch (setting) {
            case ActionSetting action -> controls.add(new GroupButton(action, name, action::invoke));
            case GroupSetting group -> controls.add(group.hasToggle()
                ? new ToggleGroup(group, name, () -> card.openGroup(group), screen)
                : new GroupButton(group, name, () -> card.openGroup(group)));
            case BooleanSetting bool -> controls.add(new Switch(bool, name, bool::get, value -> {
                screen.toggleSound(value);
                bool.set(value);
            }));
            case IntSetting number -> controls.add(new Slider(number, name, number::get,
                value -> number.set(Math.round(value)), number.min(), number.max(), 1, 0));
            case FloatSetting number -> {
                int decimals = number.decimalPlaces();
                controls.add(new Slider(number, name, number::get, number::set, number.min(), number.max(),
                    decimals < 0 ? 0.01f : 0.0f, decimals < 0 ? 2 : decimals));
            }
            case EnumSetting<?> choice -> controls.add(enumList(choice, name, screen));
            case DynamicSelectSetting choice -> controls.add(new Dropdown(choice, name, () -> {
                List<String> labels = new ArrayList<>();
                for (SelectOption option : choice.options()) {
                    labels.add(option.displayName(screen::lang));
                }
                return labels;
            }, i -> i == index(choice), i -> choice.set(choice.options().get(i).id()), false));
            case MultiSelectSetting<?> choice -> controls.add(multiList(choice, name, screen));
            case KeyBindSetting bind -> controls.add(new Bind(bind, name, bind::get, bind::set));
            case StringSetting text -> controls.add(new Text(text, name));
            case ColorSetting color -> controls.add(new Swatch(color, name, color::get,
                argb -> card.openPicker(name.get(), color::get, color::set)));
            case MultiColorSetting colors -> {
                for (int slot = 0; slot < MultiColor.SLOTS; slot++) {
                    int index = slot;
                    Supplier<String> slotName = () -> name.get() + " " + (index + 1);
                    IntSupplier get = () -> colors.value().get(index);
                    IntConsumer set = argb -> colors.set(colors.value().with(index, argb));
                    controls.add(new Swatch(colors, slotName, get, argb -> card.openPicker(slotName.get(), get, set)));
                }
            }
            case dev.kuruma.api.setting.ItemThemesSetting items ->
                controls.add(new GroupButton(items, name, () -> screen.openItemThemes(items)));
            default -> {
            }
        }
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

    private static <E extends Enum<E>> Dropdown enumList(EnumSetting<E> choice, Supplier<String> name,
        Style4Screen screen) {
        return new Dropdown(choice, name, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.options()) {
                labels.add(screen.lang(choice.optionKey(option)));
            }
            return labels;
        }, i -> choice.options().indexOf(choice.value()) == i, i -> choice.set(choice.options().get(i)), false);
    }

    private static <E extends Enum<E>> Dropdown multiList(MultiSelectSetting<E> choice, Supplier<String> name,
        Style4Screen screen) {
        return new Dropdown(choice, name, () -> {
            List<String> labels = new ArrayList<>();
            for (E option : choice.value().allowedOptions()) {
                labels.add(screen.lang(choice.optionKey(option)));
            }
            return labels;
        }, i -> choice.contains(choice.value().allowedOptions().get(i)),
            i -> {
                E option = choice.value().allowedOptions().get(i);
                screen.toggleSound(!choice.contains(option));
                choice.toggle(option);
            }, true);
    }

    static String keyName(int code) {
        if (code < 0) {
            return "";
        }
        InputConstants.Type type = code < MOUSE_BUTTONS ? InputConstants.Type.MOUSE : InputConstants.Type.KEYSYM;
        return type.getOrCreate(code).getDisplayName().getString();
    }

    // --- switch ----------------------------------------------------------------------------------

    /**
     * The reference's switch: a 40 by 20 panel with a 16-unit knob that slides from one end to the
     * other; the knob is a panel while off and a light control while on.
     */
    static final class Switch extends Control {
        private final Supplier<Boolean> get;
        private final java.util.function.Consumer<Boolean> set;
        private float progress = -1;

        Switch(Setting<?> setting, Supplier<String> label, Supplier<Boolean> get, java.util.function.Consumer<Boolean> set) {
            super(setting, label);
            this.get = get;
            this.set = set;
        }

        @Override
        float width() {
            return 40;
        }

        @Override
        float height() {
            return 20;
        }

        @Override
        void paint(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
            float target = get.get() ? 1 : 0;
            progress = progress < 0 ? target : Motion.approach(progress, target, 0.25f, seconds);
            if (Math.abs(progress - target) < 0.002f) {
                progress = target;
            }
            ui.panel(left, top, 40, 20, 10, alpha);
            float knobX = left + 2 + 20 * Style4Curves.easeOutCubic(progress);
            ui.panel(knobX, top + 2, 16, 16, 8, alpha * (1 - progress));
            ui.control(knobX, top + 2, 16, 16, 8, alpha * progress);
        }

        @Override
        boolean press(float mouseX, float mouseY, int button) {
            if (button == 0 && inside(mouseX, mouseY)) {
                set.accept(!get.get());
                return true;
            }
            return false;
        }
    }

    // --- slider ----------------------------------------------------------------------------------

    /**
     * The reference's slider: a pill with two small triangles and the value, over a thin track with
     * its fill; the pill grows while dragged to fit the widest value, and both ease by 15 % a frame.
     */
    static final class Slider extends Control {
        private static final float ARROWS = 20.0f;
        private static final float TRACK_GAP = 3.0f;
        private static final float TRACK = 2.0f;
        private final Supplier<? extends Number> get;
        private final java.util.function.Consumer<Float> set;
        private final float min;
        private final float max;
        private final float step;
        private final int decimals;
        private final String minimumLabel;
        private final String maximumLabel;
        private float shownWidth = -1;
        private float shownFill = -1;
        private boolean dragging;

        Slider(Setting<?> setting, Supplier<String> label, Supplier<? extends Number> get,
            java.util.function.Consumer<Float> set, float min, float max, float step, int decimals) {
            super(setting, label);
            this.get = get;
            this.set = set;
            this.min = min;
            this.max = max;
            this.step = step;
            this.decimals = decimals;
            this.minimumLabel = format(min);
            this.maximumLabel = format(max);
        }

        private String format(float value) {
            return decimals == 0 ? String.valueOf(Math.round(value))
                : String.format(java.util.Locale.ROOT, "%." + decimals + "f", value);
        }

        private float targetWidth() {
            float text = dragging ? Math.max(textWidth(LABEL_SIZE, minimumLabel), textWidth(LABEL_SIZE, maximumLabel))
                : textWidth(LABEL_SIZE, format(get.get().floatValue()));
            return ARROWS + 1 + 5 + text + 4;
        }

        @Override
        float width() {
            return shownWidth < 0 ? targetWidth() : shownWidth;
        }

        @Override
        float height() {
            return 20 + TRACK_GAP + TRACK;
        }

        @Override
        void paint(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
            float value = get.get().floatValue();
            float fill = max > min ? (value - min) / (max - min) : 0;
            float targetWidth = targetWidth();
            float right = left + width();
            shownWidth = shownWidth < 0 ? targetWidth : step(shownWidth, targetWidth, 0.5f, seconds);
            shownFill = shownFill < 0 ? fill : step(shownFill, fill, 0.001f, seconds);
            left = right - shownWidth;
            if (dragging) {
                drag(mouseX, mouseY);
            }
            ui.panel(left, top, shownWidth, 20, 4, alpha);
            float arrowSize = 50.0f / 3.0f;
            // The triangles' ink, as the reference's glyphs place it in their em.
            ui.iconBox(LEFT, left + 2 + 0.063f * arrowSize, top + 2.37f + 0.074f * arrowSize,
                0.375f * arrowSize, 0.833f * arrowSize, alpha);
            float second = left + 2 + arrowSize * 0.5f + 6;
            ui.iconBox(RIGHT, second + 0.063f * arrowSize, top + 2.37f + 0.074f * arrowSize,
                0.375f * arrowSize, 0.833f * arrowSize, alpha);
            ui.text(LABEL_SIZE, format(value), left + ARROWS + 1 + 5, top + 2.5f, Ui.WHITE, alpha);
            float trackX = left + 4;
            float trackWidth = Math.max(1, shownWidth - 8);
            ui.panel(trackX, top + 20 + TRACK_GAP, trackWidth, TRACK, 1, alpha);
            float fillWidth = Math.max(1, trackWidth * shownFill);
            ui.control(trackX, top + 20 + TRACK_GAP, fillWidth, TRACK, 1, alpha);
        }

        /** 15 % of the gap a frame, finishing when within {@code done}. */
        private static float step(float from, float to, float done, float seconds) {
            float next = Motion.approach(from, to, 0.15f, seconds);
            return Math.abs(to - next) < done ? to : next;
        }

        @Override
        boolean inside(float mouseX, float mouseY) {
            return mouseX >= left && mouseX <= left + width() && mouseY >= top && mouseY <= top + 20;
        }

        @Override
        boolean press(float mouseX, float mouseY, int button) {
            if (button == 0 && inside(mouseX, mouseY)) {
                dragging = true;
                drag(mouseX, mouseY);
                return true;
            }
            return false;
        }

        @Override
        void release() {
            dragging = false;
        }

        @Override
        void drag(float mouseX, float mouseY) {
            if (!dragging) {
                return;
            }
            float trackLeft = left + 4;
            float trackWidth = width() - 8;
            float t = Math.max(0, Math.min(1, (mouseX - trackLeft) / trackWidth));
            float value = min + (max - min) * t;
            if (step > 0) {
                value = Math.round((value - min) / step) * step + min;
            }
            set.accept(Math.max(min, Math.min(max, value)));
        }
    }

    // --- dropdown --------------------------------------------------------------------------------

    /**
     * The reference's list: a panel with the picked option and an arrow that turns over as the list
     * below opens. The list shows three options and scrolls past that; it opens and closes over
     * 200 ms, each option sliding in a little after the one above. A list of several choices keeps
     * open while they are ticked.
     */
    static final class Dropdown extends Control {
        private final Supplier<List<String>> labels;
        private final java.util.function.IntPredicate picked;
        private final IntConsumer pick;
        private final boolean several;
        private boolean open;
        private float shown;
        private long changedAt;
        private float scroll;
        private final Motion.Smooth scrollShown = new Motion.Smooth();

        Dropdown(Setting<?> setting, Supplier<String> label, Supplier<List<String>> labels,
            java.util.function.IntPredicate picked, IntConsumer pick, boolean several) {
            super(setting, label);
            this.labels = labels;
            this.picked = picked;
            this.pick = pick;
            this.several = several;
        }

        private String current() {
            List<String> all = labels.get();
            List<String> chosen = new ArrayList<>();
            for (int i = 0; i < all.size(); i++) {
                if (picked.test(i)) {
                    chosen.add(all.get(i));
                }
            }
            if (chosen.isEmpty()) {
                return all.isEmpty() ? "" : several ? "-" : all.getFirst();
            }
            if (chosen.size() == 1) {
                return chosen.getFirst();
            }
            // Several ticked: the first and how many more, so the field stays the size of one option.
            return chosen.getFirst() + " +" + (chosen.size() - 1);
        }

        @Override
        float width() {
            float text = textWidth(LABEL_SIZE, current());
            return 8 + Math.max(text, 1) + 10 + 8 + 15;
        }

        @Override
        float height() {
            return 2 + LINE + 4;
        }

        private float listWidth() {
            float widest = 0;
            for (String option : labels.get()) {
                widest = Math.max(widest, textWidth(LABEL_SIZE, option));
            }
            return 8 + widest + 10 + 8 + 15 + (scrolls() ? 7 : 0);
        }

        private boolean scrolls() {
            return labels.get().size() > 3;
        }

        private float listHeight() {
            int shownCount = Math.min(labels.get().size(), 3);
            return 12 + LINE * shownCount + 6 * (shownCount - 1);
        }

        private float fullHeight() {
            int count = labels.get().size();
            return 12 + LINE * count + 6 * (count - 1);
        }

        @Override
        float below() {
            return (open || shown > 0) ? (5 + listHeight()) * Style4Curves.easeOutCubic(shown) : 0;
        }

        @Override
        void paint(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
            float t = Math.min(1, (System.currentTimeMillis() - changedAt) / 200f);
            shown = open ? t : 1 - t;
            float width = width();
            float height = height();
            ui.panel(left, top, width, height, 4, alpha);
            ui.text(LABEL_SIZE, current(), left + 4, top + 2, Ui.WHITE, alpha);
            float arrowX = left + width - 10 - 8;
            float arrowY = top + (height - 4) / 2;
            ui.push();
            ui.rotateAbout(arrowX + 4, arrowY + 2, (float) Math.toRadians(shown * 180));
            ui.icon(ARROW, arrowX, arrowY - 2, 8, Ui.WHITE, alpha);
            ui.pop();
        }

        @Override
        void paintOver(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
            if (shown < 0.01f) {
                return;
            }
            scrollShown.target(scroll);
            float offset = scrollShown.update(seconds);
            float eased = Style4Curves.easeOutCubic(shown);
            float width = listWidth();
            float x = left + width() - width;
            float y = top + height() + 5 + (1 - eased) * -8;
            float fade = alpha * eased;
            float listHeight = listHeight();
            ui.panel(x, y, width, listHeight, 4, fade);
            ui.clip(x, y + 6, width, listHeight - 12);
            List<String> all = labels.get();
            for (int i = 0; i < all.size(); i++) {
                float delay = (float) i / all.size() * 0.3f;
                float each = Style4Curves.easeOutCubic(Math.max(0, Math.min(1, (shown - delay) / (1 - delay))));
                boolean chosen = picked.test(i);
                float optionAlpha = fade * each * (chosen ? 1.0f : 0.2f);
                float optionY = y + 6 + i * (LINE + 6) - offset + (1 - each) * -6;
                if (optionAlpha > 0.01f) {
                    ui.text(LABEL_SIZE, all.get(i), x + 4, optionY, chosen ? Ui.WHITE : Ui.DIM, optionAlpha);
                    if (several && chosen) {
                        ui.icon(CHECK, x + width - 22 - (scrolls() ? 7 : 0), optionY + 1, 11, Ui.WHITE, optionAlpha);
                    }
                }
            }
            ui.unclip();
            if (scrolls()) {
                float trackX = x + width - 3 - 2;
                float trackHeight = listHeight - 4;
                ui.fill(trackX, y + 2, 3, trackHeight, 1.5f, 0xFF141418, fade * 0.3f);
                float thumb = Math.max(20, trackHeight * (listHeight / fullHeight()));
                float range = Math.max(0, fullHeight() - listHeight);
                float thumbY = y + 2 + (trackHeight - thumb) * (range > 0 ? offset / range : 0);
                ui.fill(trackX, thumbY, 3, thumb, 1.5f, 0xFF141418, fade * 0.6f);
            }
        }

        @Override
        boolean press(float mouseX, float mouseY, int button) {
            if ((button == 0 || button == 1) && inside(mouseX, mouseY)) {
                setOpen(!open);
                return true;
            }
            return false;
        }

        @Override
        boolean pressOver(float mouseX, float mouseY, int button) {
            if (!open) {
                return false;
            }
            float width = listWidth();
            float x = left + width() - width;
            float y = top + height() + 5;
            float listHeight = listHeight();
            if (mouseX < x || mouseX > x + width || mouseY < y || mouseY > y + listHeight) {
                return false;
            }
            float inList = mouseY - (y + 6) + scrollShown.value();
            int index = (int) Math.floor((inList + 3) / (LINE + 6));
            if (index >= 0 && index < labels.get().size() && mouseY >= y + 6 && mouseY <= y + listHeight - 6) {
                pick.accept(index);
                if (!several) {
                    setOpen(false);
                }
            }
            return true;
        }

        @Override
        boolean scrollOver(float mouseX, float mouseY, double amount) {
            if (!open || !scrolls()) {
                return false;
            }
            float width = listWidth();
            float x = left + width() - width;
            float y = top + height() + 5;
            if (mouseX < x || mouseX > x + width || mouseY < y || mouseY > y + listHeight()) {
                return false;
            }
            float range = Math.max(0, fullHeight() - listHeight());
            scroll = Math.max(0, Math.min(range, scroll - (float) amount * (LINE + 6)));
            return true;
        }

        private void setOpen(boolean open) {
            if (this.open != open) {
                float t = Math.min(1, (System.currentTimeMillis() - changedAt) / 200f);
                // Turning back midway starts from where the list is.
                long already = (long) ((1 - t) * 200);
                changedAt = System.currentTimeMillis() - (t < 1 ? already : 0);
                this.open = open;
                if (!open) {
                    scroll = 0;
                    scrollShown.jump(0);
                }
            }
        }

        boolean open() {
            return open;
        }

        @Override
        void close() {
            setOpen(false);
        }
    }

    // --- buttons ---------------------------------------------------------------------------------

    /**
     * The reference's group button: a 20-unit panel with a gear that opens the group's settings in
     * place of the card's, growing a little while hovered and shrinking while pressed.
     */
    static final class GroupButton extends Control {
        private final Runnable open;
        private final Motion.Press press = new Motion.Press(1.08f, 0.95f);

        GroupButton(Setting<?> setting, Supplier<String> label, Runnable open) {
            super(setting, label);
            this.open = open;
        }

        @Override
        float width() {
            return 20;
        }

        @Override
        float height() {
            return 20;
        }

        @Override
        void paint(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
            press.hover(inside(mouseX, mouseY));
            float scale = press.update(seconds);
            ui.push();
            ui.scaleAbout(left + 10, top + 10, scale);
            ui.panel(left, top, 20, 20, 8, alpha);
            ui.icon(GEAR, left + 2.5f, top + 2.5f, 15, Ui.WHITE, alpha);
            ui.pop();
        }

        @Override
        boolean press(float mouseX, float mouseY, int button) {
            if (button == 0 && inside(mouseX, mouseY)) {
                press.press(true);
                open.run();
                return true;
            }
            return false;
        }

        @Override
        void release() {
            press.press(false);
        }
    }

    /**
     * A group that is switched on and off itself: its switch, then the gear that opens it (the
     * reference's groups have no switch; this is the two side by side).
     */
    static final class ToggleGroup extends Control {
        private final Switch toggle;
        private final GroupButton open;

        ToggleGroup(GroupSetting group, Supplier<String> label, Runnable opener, Style4Screen screen) {
            super(group, label);
            this.toggle = new Switch(group, label, group::value, value -> {
                screen.toggleSound(value);
                group.set(value);
            });
            this.open = new GroupButton(group, label, opener);
        }

        @Override
        float width() {
            return 40 + 6 + 20;
        }

        @Override
        float height() {
            return 20;
        }

        @Override
        void paint(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
            float right = left + width();
            open.draw(ui, right, top, mouseX, mouseY, seconds, alpha);
            toggle.draw(ui, right - 20 - 6, top, mouseX, mouseY, seconds, alpha);
        }

        @Override
        boolean press(float mouseX, float mouseY, int button) {
            return toggle.press(mouseX, mouseY, button) || open.press(mouseX, mouseY, button);
        }

        @Override
        void release() {
            open.release();
        }
    }

    /**
     * The reference's colour swatch: a 20-unit square of the colour with a rim 0.15 lighter, which
     * opens the colour picker in place of the card's settings.
     */
    static final class Swatch extends Control {
        private final IntSupplier get;
        private final IntConsumer open;
        private final Motion.Press press = new Motion.Press(1.08f, 0.95f);

        Swatch(Setting<?> setting, Supplier<String> label, IntSupplier get, IntConsumer open) {
            super(setting, label);
            this.get = get;
            this.open = open;
        }

        @Override
        float width() {
            return 20;
        }

        @Override
        float height() {
            return 20;
        }

        @Override
        void paint(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
            press.hover(inside(mouseX, mouseY));
            float scale = press.update(seconds);
            ui.push();
            ui.scaleAbout(left + 10, top + 10, scale);
            ui.swatch(left, top, 20, 20, get.getAsInt(), alpha);
            ui.pop();
        }

        @Override
        boolean press(float mouseX, float mouseY, int button) {
            if (button == 0 && inside(mouseX, mouseY)) {
                press.press(true);
                open.accept(get.getAsInt());
                return true;
            }
            return false;
        }

        @Override
        void release() {
            press.press(false);
        }
    }

    /**
     * A key bind: the card title's chip, the key's name or a keyboard while unbound; pressed, it
     * waits for a key or mouse button (Delete or Escape clears).
     */
    static final class Bind extends Control {
        private final IntSupplier get;
        private final IntConsumer set;
        private boolean waiting;

        Bind(Setting<?> setting, Supplier<String> label, IntSupplier get, IntConsumer set) {
            super(setting, label);
            this.get = get;
            this.set = set;
        }

        private String text() {
            return waiting ? "..." : keyName(get.getAsInt());
        }

        @Override
        float width() {
            String text = text();
            return text.isEmpty() ? 20 : Math.max(20, textWidth(LABEL_SIZE, text) + 8);
        }

        @Override
        float height() {
            return 20;
        }

        @Override
        void paint(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
            float width = width();
            ui.panel(left, top, width, 20, 5, alpha);
            String text = text();
            if (text.isEmpty()) {
                ui.icon(KEYBOARD, left + 3, top + 2, 14, Ui.WHITE, alpha);
            } else {
                ui.text(LABEL_SIZE, text, left + (width - textWidth(LABEL_SIZE, text)) / 2, top + 3.5f - 1, Ui.WHITE, alpha);
            }
        }

        @Override
        boolean press(float mouseX, float mouseY, int button) {
            if (waiting) {
                set.accept(button);
                waiting = false;
                return true;
            }
            if (button == 0 && inside(mouseX, mouseY)) {
                waiting = true;
                return true;
            }
            return false;
        }

        @Override
        boolean key(int key, boolean control) {
            if (!waiting) {
                return false;
            }
            set.accept(key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_ESCAPE ? -1 : key);
            waiting = false;
            return true;
        }

        @Override
        boolean listening() {
            return waiting;
        }

        @Override
        void close() {
            waiting = false;
        }
    }

    /** A text setting: a field 120 units wide that takes typing while clicked into. */
    static final class Text extends Control {
        private final StringSetting text;
        private final Field field = new Field(codePoint -> true, 64);

        Text(StringSetting text, Supplier<String> label) {
            super(text, label);
            this.text = text;
        }

        @Override
        float width() {
            return 120;
        }

        @Override
        float height() {
            return 2 + LINE + 4;
        }

        @Override
        void paint(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
            if (!field.typing) {
                field.text = text.value();
            }
            ui.panel(left, top, 120, height(), 4, alpha);
            ui.clip(left + 2, top, 116, height());
            field.draw(ui, LABEL_SIZE, left + 4, top + 2, 112, "", alpha);
            ui.unclip();
        }

        @Override
        boolean press(float mouseX, float mouseY, int button) {
            boolean inside = inside(mouseX, mouseY);
            if (field.typing && !inside) {
                commit();
            }
            field.typing = inside && button == 0;
            return inside;
        }

        private void commit() {
            text.set(field.text);
            field.typing = false;
        }

        @Override
        boolean key(int key, boolean control) {
            if (field.typing && (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER)) {
                commit();
                return true;
            }
            return field.key(key, control, null);
        }

        @Override
        boolean type(int codePoint) {
            return field.type(codePoint);
        }

        @Override
        boolean listening() {
            return field.typing;
        }

        @Override
        void close() {
            if (field.typing) {
                commit();
            }
        }
    }
}
