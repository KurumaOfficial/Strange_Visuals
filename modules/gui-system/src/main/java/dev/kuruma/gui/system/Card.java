package dev.kuruma.gui.system;

import dev.kuruma.api.anim.SystemCurves;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.render.GuiTexture;
import java.util.List;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

/**
 * A feature's card, as the reference's module card: 286 by 201, the name and its key on top beside
 * the on/off and favourite buttons, a line at 40, and the settings below, one row each with the name
 * on the left and the control on the right, scrolling inside the card when they do not fit. A
 * switched-off feature's card is drawn at 30 % (easing at 10 a second). A group's settings or a
 * colour picker take the card's place until closed.
 */
final class Card {

    static final float WIDTH = 286;
    static final float HEIGHT = 201;
    private static final float HEADER = 40;
    private static final float ROWS_TOP = 51;
    private static final float ROW_GAP = 10;
    private static final float CLIP_TOP = 42;
    private static final float CLIP_BOTTOM = 2;
    /** The reference's scroll bar: 5 wide, 140 long, 10 from the line and the edge; thumb 71. */
    private static final float BAR_WIDTH = 5;
    private static final float BAR_LENGTH = 140;
    private static final float THUMB = 71;
    private static final GuiTexture POWER = Ui.icon("power");
    private static final GuiTexture STAR = Ui.icon("favourite");
    private static final GuiTexture STARRED = Ui.icon("favourite_on");
    private static final GuiTexture CLOSE = Ui.icon("remove");
    private static final GuiTexture KEYBOARD = Ui.icon("keyboard");
    private static final long VIEW_MILLIS = 200;

    final Feature feature;
    private final SystemScreen screen;
    private final List<Controls.Control> settings;
    private final Motion.Level level = new Motion.Level(10, 0.3f, 0.3f);
    private final Motion.Press togglePress = new Motion.Press(1.08f, 0.95f);
    private final Motion.Press starPress = new Motion.Press(1.08f, 0.95f);
    private final Motion.Press closePress = new Motion.Press(1.08f, 0.95f);
    private final Scroll scroll = new Scroll();
    private final Scroll groupScroll = new Scroll();
    /** Each row's height share while it appears or hides with its setting. */
    private float[] shown;
    private float[] groupShown;
    private GroupSetting group;
    private List<Controls.Control> groupControls;
    private Picker picker;
    private long viewChangedAt;
    private boolean binding;
    private long boundAt;
    private String boundKey;
    float x;
    float y;

    Card(Feature feature, SystemScreen screen) {
        this.feature = feature;
        this.screen = screen;
        this.settings = Controls.of(feature.settingList(), screen, this);
        this.shown = new float[settings.size()];
        for (int i = 0; i < shown.length; i++) {
            shown[i] = visible(settings.get(i)) ? 1 : 0;
        }
    }

    private static boolean visible(Controls.Control control) {
        return control.setting == null || control.setting.isVisible();
    }

    // --- views -----------------------------------------------------------------------------------

    void openGroup(GroupSetting opened) {
        closeAll();
        group = opened;
        groupControls = Controls.ofGroup(opened, screen, this);
        groupShown = new float[groupControls.size()];
        for (int i = 0; i < groupShown.length; i++) {
            groupShown[i] = visible(groupControls.get(i)) ? 1 : 0;
        }
        groupScroll.reset();
        viewChangedAt = System.currentTimeMillis();
    }

    void openPicker(String name, IntSupplier get, IntConsumer set) {
        closeAll();
        picker = new Picker(name, get, set);
        viewChangedAt = System.currentTimeMillis();
    }

    private void closeView() {
        closeAll();
        group = null;
        groupControls = null;
        picker = null;
        viewChangedAt = System.currentTimeMillis();
    }

    private void closeAll() {
        for (Controls.Control control : settings) {
            control.close();
        }
        if (groupControls != null) {
            for (Controls.Control control : groupControls) {
                control.close();
            }
        }
    }

    boolean listening() {
        if (binding) {
            return true;
        }
        for (Controls.Control control : activeControls()) {
            if (control.listening()) {
                return true;
            }
        }
        return false;
    }

    private List<Controls.Control> activeControls() {
        return picker != null ? List.of() : group != null ? groupControls : settings;
    }

    /** The active rows drawn in the last frame: only they take input. */
    private List<Controls.Control> shownControls() {
        List<Controls.Control> shownRows = new java.util.ArrayList<>();
        for (Controls.Control control : activeControls()) {
            if (control.drawn) {
                shownRows.add(control);
            }
        }
        return shownRows;
    }

    // --- drawing ---------------------------------------------------------------------------------

    void draw(Ui ui, float mouseX, float mouseY, float seconds, float alpha) {
        boolean enabled = screen.features().isEnabled(feature.id());
        level.target(enabled ? 1 : 0.3f);
        float cardAlpha = alpha * level.update(seconds);
        float view = Math.min(1, (System.currentTimeMillis() - viewChangedAt) / (float) VIEW_MILLIS);
        float eased = SystemCurves.easeOutCubic(view);
        float viewAlpha = cardAlpha * (0.0f + eased);
        float scale = 0.95f + 0.05f * eased;
        ui.push();
        ui.scaleAbout(x + WIDTH / 2, y + HEIGHT / 2, scale);
        if (picker != null) {
            picker.draw(ui, this, mouseX, mouseY, seconds, viewAlpha, alpha);
        } else if (group != null) {
            drawGroup(ui, mouseX, mouseY, seconds, viewAlpha, alpha);
        } else {
            drawSettings(ui, mouseX, mouseY, seconds, viewAlpha, alpha, enabled);
        }
        ui.pop();
        if (binding || System.currentTimeMillis() - boundAt < 1000) {
            drawBinding(ui, alpha);
        }
    }

    private void drawSettings(Ui ui, float mouseX, float mouseY, float seconds, float cardAlpha, float alpha,
        boolean enabled) {
        ui.panel(x, y, WIDTH, HEIGHT, 8, cardAlpha);
        // A long name is cut short of the key chip and the buttons (the reference lets it run under them).
        float chip = feature.bindable() ? keyChipWidth() + 10 : 0;
        String name = fit(screen.lang(feature.nameKey()), 16, 211 - 10 - 10 - chip);
        ui.text(16, name, x + 10, y + 12, Ui.WHITE, cardAlpha);
        if (feature.bindable()) {
            drawKeyChip(ui, name, cardAlpha);
        }
        ui.line(x, y + HEADER, WIDTH, 1, alpha * (enabled ? 0.2f : 0.1f));
        if (settings.isEmpty()) {
            String first = screen.lang("gui.system.card.empty1");
            String second = screen.lang("gui.system.card.empty2");
            ui.text(Controls.LABEL_SIZE, first, x + (WIDTH - Ui.width(Controls.LABEL_SIZE, first)) / 2, y + 95,
                Ui.GREY, cardAlpha);
            ui.text(Controls.LABEL_SIZE, second, x + (WIDTH - Ui.width(Controls.LABEL_SIZE, second)) / 2,
                y + 95 + 12, Ui.GREY, cardAlpha);
        } else {
            drawRows(ui, settings, shown, scroll, mouseX, mouseY, seconds, cardAlpha);
        }
        if (!feature.alwaysEnabled()) {
            drawButton(ui, togglePress, POWER, x + 211, y + 5, 16, mouseX, mouseY, seconds, cardAlpha);
        }
        boolean starred = screen.memory().favourite(feature.id());
        drawButton(ui, starPress, starred ? STARRED : STAR, x + 246, y + 5, 18, mouseX, mouseY, seconds, cardAlpha);
    }

    private float keyChipWidth() {
        String key = Controls.keyName(screen.features().bind(feature.id()));
        return key.isEmpty() ? 26 : Math.max(20, Ui.width(Controls.LABEL_SIZE, key) + 8);
    }

    /** The key chip after the name: the key's name, or a keyboard while unbound. */
    private void drawKeyChip(Ui ui, String name, float alpha) {
        int code = screen.features().bind(feature.id());
        String key = Controls.keyName(code);
        float chipX = x + 10 + Ui.width(16, name) + 10;
        float chipY = y + 12 - (20 - 15) / 2f + 3;
        if (key.isEmpty()) {
            float width = 26;
            ui.panel(chipX, chipY, width, 20, 5, alpha);
            ui.icon(KEYBOARD, chipX + 5, chipY + 2, 16, Ui.WHITE, alpha);
        } else {
            float width = Math.max(20, Ui.width(Controls.LABEL_SIZE, key) + 8);
            ui.panel(chipX, chipY, width, 20, 5, alpha);
            ui.text(Controls.LABEL_SIZE, key, chipX + (width - Ui.width(Controls.LABEL_SIZE, key)) / 2,
                chipY + (20 - 13) / 2f - 1, Ui.WHITE, alpha);
        }
    }

    private void drawButton(Ui ui, Motion.Press press, GuiTexture icon, float bx, float by, float iconSize,
        float mouseX, float mouseY, float seconds, float alpha) {
        press.hover(inside(mouseX, mouseY, bx, by, 30, 30));
        float scale = press.update(seconds);
        ui.push();
        ui.scaleAbout(bx + 15, by + 15, scale);
        ui.panel(bx, by, 30, 30, 8, alpha);
        ui.icon(icon, bx + (30 - iconSize) / 2, by + (30 - iconSize) / 2, iconSize, Ui.WHITE, alpha);
        ui.pop();
    }

    private void drawGroup(Ui ui, float mouseX, float mouseY, float seconds, float cardAlpha, float alpha) {
        ui.panel(x, y, WIDTH, HEIGHT, 8, cardAlpha);
        ui.text(15, screen.lang(group.nameKey()), x + 10, y + 12, Ui.WHITE, cardAlpha);
        ui.line(x, y + HEADER, WIDTH, 1, alpha * 0.2f);
        drawRows(ui, groupControls, groupShown, groupScroll, mouseX, mouseY, seconds, cardAlpha);
        drawButton(ui, closePress, CLOSE, x + 246, y + 5, 16, mouseX, mouseY, seconds, cardAlpha);
    }

    void drawPickerFrame(Ui ui, String title, float mouseX, float mouseY, float seconds, float cardAlpha, float alpha) {
        ui.panel(x, y, WIDTH, HEIGHT, 8, cardAlpha);
        ui.text(15, title, x + 10, y + 12, Ui.WHITE, cardAlpha);
        ui.line(x, y + HEADER, WIDTH, 1, alpha * 0.2f);
        drawButton(ui, closePress, CLOSE, x + 246, y + 5, 16, mouseX, mouseY, seconds, cardAlpha);
    }

    private void drawRows(Ui ui, List<Controls.Control> controls, float[] heights, Scroll rows, float mouseX,
        float mouseY, float seconds, float alpha) {
        float content = contentHeight(controls, heights, seconds);
        float visible = HEIGHT - ROWS_TOP;
        rows.range = Math.max(0, content - visible + ROW_GAP);
        boolean bar = rows.range > 0;
        float right = x + (bar ? 266 : 276);
        float offset = rows.update(seconds);
        ui.clip(x, y + CLIP_TOP, WIDTH, HEIGHT - HEADER - CLIP_BOTTOM - 2);
        float rowY = y + ROWS_TOP - offset;
        for (int i = 0; i < controls.size(); i++) {
            Controls.Control control = controls.get(i);
            float share = heights[i];
            if (share <= 0.01f) {
                control.drawn = false;
                control.close();
                continue;
            }
            float rowAlpha = alpha * share;
            String label = control.label();
            float room = right - control.width() - x - 18;
            ui.text(Controls.LABEL_SIZE, fit(label, room), x + 10, rowY + 2, Ui.GREY, rowAlpha);
            control.draw(ui, right, rowY, mouseX, mouseY, seconds, rowAlpha);
            rowY += (control.height() + ROW_GAP) * share;
        }
        ui.unclip();
        for (Controls.Control control : controls) {
            control.paintOver(ui, mouseX, mouseY, seconds, alpha);
        }
        if (bar) {
            float barX = x + WIDTH - BAR_WIDTH - 5;
            float barY = y + HEADER + 10;
            ui.panel(barX, barY, BAR_WIDTH, BAR_LENGTH, 2.5f, alpha);
            float progress = rows.range > 0 ? offset / rows.range : 0;
            ui.panel(barX, barY + (BAR_LENGTH - THUMB) * progress, BAR_WIDTH, THUMB, 2.5f, alpha);
        }
    }

    /** Moves each row's share towards shown or hidden and returns the rows' height, open lists included. */
    private float contentHeight(List<Controls.Control> controls, float[] heights, float seconds) {
        float height = 0;
        float bottom = 0;
        for (int i = 0; i < controls.size(); i++) {
            Controls.Control control = controls.get(i);
            float target = visible(control) ? 1 : 0;
            heights[i] = Motion.approach(heights[i], target, 0.3f, seconds);
            if (Math.abs(heights[i] - target) < 0.01f) {
                heights[i] = target;
            }
            if (heights[i] > 0) {
                bottom = Math.max(bottom, height + control.height() + control.below());
            }
            height += (control.height() + ROW_GAP) * heights[i];
        }
        return Math.max(height - ROW_GAP, bottom);
    }

    /** {@code text} cut with "..." to fit {@code room}, as the reference cuts setting names. */
    private static String fit(String text, float room) {
        return fit(text, Controls.LABEL_SIZE, room);
    }

    private static String fit(String text, float size, float room) {
        if (room <= 0 || Ui.width(size, text) <= room) {
            return text;
        }
        for (int end = text.length(); end > 0; end--) {
            String cut = text.substring(0, end) + "...";
            if (Ui.width(size, cut) <= room) {
                return cut;
            }
        }
        return "";
    }

    /** The bind prompt over the card, then the key bound, for a second. */
    private void drawBinding(Ui ui, float alpha) {
        ui.panel(x, y, WIDTH, HEIGHT, 8, alpha * 0.92f);
        if (binding) {
            String prompt = screen.lang("gui.system.bind.prompt");
            float px = x + 37 + 15;
            float py = y + 91;
            ui.panel(px - 15, py, 207, 20, 4, alpha);
            ui.text(Controls.LABEL_SIZE, prompt, px - 15 + (207 - Ui.width(Controls.LABEL_SIZE, prompt)) / 2,
                py + 3.5f, Ui.WHITE, alpha);
        } else {
            float fade = 1 - Math.max(0, (System.currentTimeMillis() - boundAt - 700) / 300f);
            float width = Ui.width(Controls.LABEL_SIZE, boundKey) + 8;
            float bx = x + (WIDTH - width) / 2;
            float by = y + (HEIGHT - 21) / 2;
            ui.panel(bx, by, width, 21, 4, alpha * fade);
            ui.text(Controls.LABEL_SIZE, boundKey, bx + 4, by + 4, Ui.WHITE, alpha * fade);
        }
    }

    // --- input -----------------------------------------------------------------------------------

    static boolean inside(float mouseX, float mouseY, float bx, float by, float width, float height) {
        return mouseX >= bx && mouseX <= bx + width && mouseY >= by && mouseY <= by + height;
    }

    boolean contains(float mouseX, float mouseY) {
        return inside(mouseX, mouseY, x, y, WIDTH, HEIGHT);
    }

    /** Parts drawn over other cards (open lists) take presses first. */
    boolean pressOver(float mouseX, float mouseY, int button) {
        for (Controls.Control control : shownControls()) {
            if (control.pressOver(mouseX, mouseY, button)) {
                return true;
            }
        }
        return false;
    }

    boolean press(float mouseX, float mouseY, int button) {
        if (binding) {
            bound(button);
            return true;
        }
        if (!contains(mouseX, mouseY)) {
            for (Controls.Control control : activeControls()) {
                control.close();
            }
            return false;
        }
        if (picker != null) {
            if (button == 0 && inside(mouseX, mouseY, x + 246, y + 5, 30, 30)) {
                closePress.press(true);
                closeView();
                return true;
            }
            return picker.press(this, mouseX, mouseY, button);
        }
        if (group != null && button == 0 && inside(mouseX, mouseY, x + 246, y + 5, 30, 30)) {
            closePress.press(true);
            closeView();
            return true;
        }
        if (group == null && button == 2 && feature.bindable()) {
            binding = true;
            return true;
        }
        if (group == null && button == 0 && !feature.alwaysEnabled() && inside(mouseX, mouseY, x + 211, y + 5, 30, 30)) {
            togglePress.press(true);
            screen.features().toggle(feature.id());
            return true;
        }
        if (group == null && button == 0 && inside(mouseX, mouseY, x + 246, y + 5, 30, 30)) {
            starPress.press(true);
            screen.memory().setFavourite(feature.id(), !screen.memory().favourite(feature.id()));
            return true;
        }
        Scroll rows = group != null ? groupScroll : scroll;
        if (button == 0 && rows.pressBar(mouseX, mouseY, x, y)) {
            return true;
        }
        if (mouseY >= y + CLIP_TOP && mouseY <= y + HEIGHT - CLIP_BOTTOM) {
            for (Controls.Control control : shownControls()) {
                if (control.press(mouseX, mouseY, button)) {
                    return true;
                }
            }
        }
        for (Controls.Control control : activeControls()) {
            control.close();
        }
        return true;
    }

    void release() {
        togglePress.press(false);
        starPress.press(false);
        closePress.press(false);
        scroll.release();
        groupScroll.release();
        for (Controls.Control control : settings) {
            control.release();
        }
        if (groupControls != null) {
            for (Controls.Control control : groupControls) {
                control.release();
            }
        }
        if (picker != null) {
            picker.release();
        }
    }

    void drag(float mouseX, float mouseY) {
        (group != null ? groupScroll : scroll).drag(mouseY);
        for (Controls.Control control : activeControls()) {
            control.drag(mouseX, mouseY);
        }
        if (picker != null) {
            picker.drag(this, mouseX, mouseY);
        }
    }

    /** A notch of the wheel over the card: an open list, then the card's rows when they scroll. */
    boolean scroll(float mouseX, float mouseY, double amount) {
        for (Controls.Control control : shownControls()) {
            if (control.scrollOver(mouseX, mouseY, amount)) {
                return true;
            }
        }
        if (!contains(mouseX, mouseY) || picker != null) {
            return false;
        }
        Scroll rows = group != null ? groupScroll : scroll;
        return rows.wheel(amount);
    }

    boolean key(int key, boolean control) {
        if (binding) {
            bound(key == org.lwjgl.glfw.GLFW.GLFW_KEY_DELETE || key == org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE ? -1 : key);
            return true;
        }
        for (Controls.Control each : activeControls()) {
            if (each.listening() && each.key(key, control)) {
                return true;
            }
        }
        return false;
    }

    boolean type(int codePoint) {
        for (Controls.Control control : activeControls()) {
            if (control.listening() && control.type(codePoint)) {
                return true;
            }
        }
        return false;
    }

    private void bound(int code) {
        binding = false;
        screen.features().setBind(feature.id(), code);
        boundKey = code < 0 ? screen.lang("gui.system.bind.none") : Controls.keyName(code);
        boundAt = System.currentTimeMillis();
    }

    /** The description to show for what is under the pointer: a setting's, else the feature's. */
    String hoverDescription(float mouseX, float mouseY) {
        if (!contains(mouseX, mouseY)) {
            return null;
        }
        if (picker == null && mouseY > y + CLIP_TOP) {
            for (Controls.Control control : shownControls()) {
                if (control.setting != null && mouseY >= control.top && mouseY <= control.top + control.height()) {
                    String key = control.setting.descriptionKey();
                    return screen.has(key) ? screen.lang(key) : null;
                }
            }
            return null;
        }
        String key = feature.descriptionKey();
        return screen.has(key) ? screen.lang(key) : null;
    }

    void closeOverlays() {
        binding = false;
        closeAll();
    }

    /**
     * The scroll of the card's rows, as the reference's: a position from 0 to 1 eased by 5 % a frame,
     * a tenth per notch of the wheel; the thumb can be dragged and the track clicked.
     */
    private static final class Scroll {
        private final Motion.Smooth progress = new Motion.Smooth();
        float range;
        private boolean dragging;
        private float dragFrom;
        private float progressFrom;

        void reset() {
            progress.jump(0);
        }

        float update(float seconds) {
            return Math.max(0, Math.min(1, progress.update(seconds))) * range;
        }

        boolean wheel(double amount) {
            if (range <= 0) {
                return false;
            }
            progress.target(Math.max(0, Math.min(1, progress.target() - (float) amount * 0.1f)));
            return true;
        }

        boolean pressBar(float mouseX, float mouseY, float cardX, float cardY) {
            if (range <= 0) {
                return false;
            }
            float barX = cardX + WIDTH - BAR_WIDTH - 5;
            float barY = cardY + HEADER + 10;
            if (mouseX < barX || mouseX > barX + BAR_WIDTH || mouseY < barY || mouseY > barY + BAR_LENGTH) {
                return false;
            }
            float thumbY = barY + (BAR_LENGTH - THUMB) * progress.value();
            if (mouseY >= thumbY && mouseY <= thumbY + THUMB) {
                dragging = true;
                dragFrom = mouseY;
                progressFrom = progress.target();
            } else {
                progress.target(Math.max(0, Math.min(1, (mouseY - barY) / (BAR_LENGTH - THUMB))));
            }
            return true;
        }

        void drag(float mouseY) {
            if (dragging) {
                progress.target(Math.max(0, Math.min(1, progressFrom + (mouseY - dragFrom) / (BAR_LENGTH - THUMB))));
            }
        }

        void release() {
            dragging = false;
        }
    }
}
