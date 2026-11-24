package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.Setting;
import java.math.BigDecimal;
import java.math.RoundingMode;

/** A number between bounds: name, value and a 45-unit slider under the value. */
final class SliderRow extends SettingRow {

    private static final float TRACK = 45;
    private static final float VALUE_SIZE = 12;

    private final FloatSetting floating;
    private final IntSetting integer;
    private boolean dragging;
    private float shown;
    private float label = Float.NaN;
    private String labelText = "";

    private SliderRow(Setting<?> setting, FloatSetting floating, IntSetting integer, MenuHost host) {
        super(setting, host);
        this.floating = floating;
        this.integer = integer;
        this.shown = fraction() * TRACK;
    }

    static SliderRow of(FloatSetting setting, MenuHost host) {
        return new SliderRow(setting, setting, null, host);
    }

    static SliderRow of(IntSetting setting, MenuHost host) {
        return new SliderRow(setting, null, setting, host);
    }

    private float value() {
        return floating != null ? floating.get() : integer.get();
    }

    private float min() {
        return floating != null ? floating.min() : integer.min();
    }

    private float max() {
        return floating != null ? floating.max() : integer.max();
    }

    private float fraction() {
        float span = max() - min();
        return span <= 0 ? 0 : (value() - min()) / span;
    }

    @Override
    void measure(Ui ui) {
        height = nameHeight(ui, 68, 24);
    }

    @Override
    void render(Ui ui) {
        if (dragging) {
            drag(ui.mouseX);
        }
        float value = value();
        if (value != label) {
            label = value;
            labelText = integer != null ? Integer.toString(integer.get()) : Float.toString(value);
        }
        ui.text(VALUE_SIZE, labelText, x + width - 9 - Ui.width(VALUE_SIZE, labelText), y + 3,
            Style1Colors.alpha(ui.accent, alpha));

        // The reference eases the fill by half the way every frame.
        shown += (fraction() * TRACK - shown) * 0.5f;
        float trackX = x + width - TRACK - 9;
        float trackY = y + height - 15;
        int accent = Style1Colors.alpha(ui.accent, alpha);
        int darker = Style1Colors.alpha(Style1Colors.darker(ui.accent), alpha);
        ui.fill(trackX, trackY, TRACK, 1, 0, Style1Colors.alpha(Style1Colors.TRACK, alpha));
        dev.kuruma.render.Draw.gradientRect(ui.graphics, trackX, trackY, shown, 1, 0, accent, darker, darker, accent);
        float knob = Math.clamp(x + width - TRACK + shown, 0, x + width - 4);
        ui.fill(knob - 10, trackY - 2.5f, 6, 6, 3, Style1Colors.alpha(Style1Colors.mainGui(), alpha));
        ui.fill(knob - 8.8f, trackY - 1.5f, 4, 4, 2, accent);

        drawName(ui);
    }

    private boolean onTrack(double mouseX, double mouseY) {
        return Ui.inside(mouseX, mouseY, x + width - TRACK - 9, y + height - 17, TRACK, 6);
    }

    private void drag(double mouseX) {
        float offset = (float) Math.clamp(mouseX - (x + width - TRACK - 9), 0, TRACK);
        float value = offset == 0 ? min() : offset / TRACK * (max() - min()) + min();
        if (offset != 0 && (floating == null || floating.decimalPlaces() < 0)) {
            value = BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).floatValue();
        }
        float before = integer != null ? integer.get() : floating.get();
        if (integer != null) {
            integer.set((int) value);
        } else {
            floating.set(value);
        }
        float after = integer != null ? integer.get() : floating.get();
        if (after != before) {
            host.sound("slider_step");
        }
    }

    @Override
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (clickReset(mouseX, mouseY, button)) {
            return true;
        }
        if (button == 0 && onTrack(mouseX, mouseY)) {
            host.sound("click");
            dragging = true;
            return true;
        }
        dragging = false;
        return false;
    }

    @Override
    void release(double mouseX, double mouseY, int button) {
        dragging = false;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        if (!setting.isVisible()) {
            return false;
        }
        return onTrack(mouseX, mouseY) || Ui.inside(mouseX, mouseY, x + 9, y + 6, width - TRACK - 18, height - 12);
    }
}
