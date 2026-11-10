package dev.kuruma.themes.gui;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;

import java.util.Objects;

/**
 * Floating Soup-compatible HSV color editor used by the default GUI theme.
 *
 * <p>The window owns the HSV state while it is open so dragging saturation or brightness to zero
 * does not destroy the hue. The packed ARGB setting remains the only persisted value.</p>
 */
final class ColorPickerWindow {
    private final ColorTarget target;
    private final HsvColor hsv = new HsvColor();
    private final ColorHexEditor hexEditor;
    private final String swatchesLabel;
    private final int height;

    private int x;
    private int y;
    private int screenWidth;
    private int screenHeight;
    private boolean closed;
    private boolean windowDragging;
    private int dragOffsetX;
    private int dragOffsetY;
    private boolean svDragging;
    private boolean hueDragging;
    private boolean alphaDragging;
    private boolean hexDragging;
    private long lastHexClickTime;
    private int lastSyncedColor;
    private boolean synced;
    private int lastAlphaPercent = -1;
    private String alphaLabel = "";

    ColorPickerWindow(
        ColorTarget target,
        int x,
        int y,
        LocalizationService localization
    ) {
        this.target = Objects.requireNonNull(target, "target");
        Objects.requireNonNull(localization, "localization");
        this.hexEditor = new ColorHexEditor(localization);
        this.swatchesLabel = localization.get("gui.color.swatches");
        this.height = ColorPickerGeometry.heightFor(ColorPresets.DEFAULT.length);
        this.x = x;
        this.y = y;
        syncIfNeeded();
        refreshAlphaLabel();
    }

    boolean isClosed() {
        return closed;
    }

    int x() {
        return x;
    }

    int y() {
        return y;
    }

    int height() {
        return height;
    }

    HsvColor hsv() {
        return hsv;
    }

    String hexLabel() {
        return hexEditor.label();
    }

    String swatchesLabel() {
        return swatchesLabel;
    }

    String hexDisplay() {
        return hexEditor.display();
    }

    boolean isHexFocused() {
        return hexEditor.isFocused();
    }

    float hexCursorWidth() {
        return hexEditor.cursorWidth();
    }

    boolean hexHasSelection() {
        return hexEditor.hasSelection();
    }

    float hexSelectionStartWidth() {
        return hexEditor.selectionStartWidth();
    }

    float hexSelectionEndWidth() {
        return hexEditor.selectionEndWidth();
    }

    String alphaLabel() {
        return alphaLabel;
    }

    void render(GuiGraphics graphics, ThemePalette palette) {
        if (closed) {
            return;
        }
        screenWidth = graphics.guiWidth();
        screenHeight = graphics.guiHeight();
        clampToScreen();
        syncIfNeeded();
        ColorPickerPainter.paint(graphics, this, palette);
    }

    boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (closed || button != 0) {
            return false;
        }
        syncIfNeeded();
        if (!ColorPickerGeometry.hovered(mouseX, mouseY, x, y, ColorPickerGeometry.WIDTH, height)) {
            closed = true;
            return true;
        }
        if (ColorPickerGeometry.hovered(mouseX, mouseY, x, y, ColorPickerGeometry.WIDTH, ColorPickerGeometry.HEADER_HEIGHT)) {
            windowDragging = true;
            dragOffsetX = x - (int) mouseX;
            dragOffsetY = y - (int) mouseY;
            return true;
        }
        if (ColorPickerGeometry.hovered(mouseX, mouseY, x + ColorPickerGeometry.SV_X, y + ColorPickerGeometry.SV_Y,
            ColorPickerGeometry.SV_WIDTH, ColorPickerGeometry.SV_HEIGHT)) {
            svDragging = true;
            updateSaturationBrightness(mouseX, mouseY);
            return true;
        }
        if (ColorPickerGeometry.hovered(mouseX, mouseY, x + ColorPickerGeometry.SV_X, y + ColorPickerGeometry.HUE_Y,
            ColorPickerGeometry.STRIP_WIDTH, ColorPickerGeometry.STRIP_HEIGHT)) {
            hueDragging = true;
            updateHue(mouseX);
            return true;
        }
        if (ColorPickerGeometry.hovered(mouseX, mouseY, x + ColorPickerGeometry.SV_X, y + ColorPickerGeometry.ALPHA_Y,
            ColorPickerGeometry.STRIP_WIDTH, ColorPickerGeometry.STRIP_HEIGHT)) {
            alphaDragging = true;
            updateAlpha(mouseX);
            return true;
        }
        if (ColorPickerGeometry.hovered(mouseX, mouseY, x + ColorPickerGeometry.HEX_FIELD_X, y + ColorPickerGeometry.HEX_Y,
            ColorPickerGeometry.HEX_FIELD_WIDTH, ColorPickerGeometry.HEX_BOX_HEIGHT)) {
            long now = System.currentTimeMillis();
            if (now - lastHexClickTime < 250L) {
                hexEditor.selectAll();
                hexDragging = false;
            } else {
                hexEditor.begin(hsv.toArgb(), cursorIndexAt(mouseX));
                hexDragging = true;
            }
            lastHexClickTime = now;
            return true;
        }
        if (ColorPickerGeometry.hovered(mouseX, mouseY, x + ColorPickerGeometry.ALPHA_BOX_X, y + ColorPickerGeometry.HEX_Y,
            ColorPickerGeometry.ALPHA_BOX_WIDTH, ColorPickerGeometry.HEX_BOX_HEIGHT)) {
            return true;
        }
        int preset = ColorPickerGeometry.presetIndex(mouseX, mouseY, x, y);
        if (preset >= 0) {
            hsv.setFromArgb(ColorPresets.DEFAULT[preset]);
            publish();
            hexEditor.end(hsv.toArgb());
            return true;
        }
        hexEditor.end(hsv.toArgb());
        return true;
    }

    boolean mouseDragged(double mouseX, double mouseY) {
        if (closed) {
            return false;
        }
        if (windowDragging) {
            x = ColorPickerGeometry.clamp((int) mouseX + dragOffsetX, 0, Math.max(0, screenWidth - ColorPickerGeometry.WIDTH));
            y = ColorPickerGeometry.clamp((int) mouseY + dragOffsetY, 0, Math.max(0, screenHeight - height));
            return true;
        }
        if (svDragging) {
            updateSaturationBrightness(mouseX, mouseY);
            return true;
        }
        if (hueDragging) {
            updateHue(mouseX);
            return true;
        }
        if (alphaDragging) {
            updateAlpha(mouseX);
            return true;
        }
        if (hexDragging) {
            hexEditor.extendSelectionTo(cursorIndexAt(mouseX));
            return true;
        }
        return false;
    }

    boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        boolean handled = windowDragging || svDragging || hueDragging || alphaDragging || hexDragging;
        windowDragging = false;
        svDragging = false;
        hueDragging = false;
        alphaDragging = false;
        hexDragging = false;
        return handled;
    }

    boolean mouseScrolled(double mouseX, double mouseY, double vertical) {
        if (closed || !ColorPickerGeometry.hovered(mouseX, mouseY, x, y, ColorPickerGeometry.WIDTH, height)) {
            return false;
        }
        if (ColorPickerGeometry.hovered(mouseX, mouseY, x + ColorPickerGeometry.ALPHA_BOX_X, y + ColorPickerGeometry.HEX_Y,
            ColorPickerGeometry.ALPHA_BOX_WIDTH, ColorPickerGeometry.HEX_BOX_HEIGHT)) {
            hsv.alpha(hsv.alpha() - (float) (vertical * 0.02));
            publish();
        }
        return true;
    }

    boolean charTyped(int codepoint) {
        return hexEditor.charTyped(codepoint);
    }

    boolean keyPressed(KeyEvent event) {
        if (!hexEditor.isFocused()) {
            return false;
        }
        int key = event.key();
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
            applyHex();
            hexEditor.end(hsv.toArgb());
            return true;
        }
        return hexEditor.keyPressed(event);
    }

    private void applyHex() {
        long parsed = hexEditor.apply();
        if (parsed < 0L) {
            return;
        }
        hsv.setFromArgb((int) parsed);
        publish();
    }

    private int cursorIndexAt(double mouseX) {
        String text = hexEditor.text();
        float relative = (float) (mouseX - (x + ColorPickerGeometry.HEX_TEXT_OFFSET));
        if (relative <= 0.0f) {
            return 0;
        }
        for (int i = 1; i <= text.length(); i++) {
            float width = KurumaFonts.width("#" + text.substring(0, i), ColorPickerGeometry.FONT_SIZE);
            if (relative < width) {
                float previous = KurumaFonts.width(
                    "#" + text.substring(0, i - 1),
                    ColorPickerGeometry.FONT_SIZE
                );
                return relative < (previous + width) / 2.0f ? i - 1 : i;
            }
        }
        return text.length();
    }

    private void updateSaturationBrightness(double mouseX, double mouseY) {
        float saturation = ColorPickerGeometry.clamp01(
            (float) ((mouseX - (x + ColorPickerGeometry.SV_X)) / ColorPickerGeometry.SV_WIDTH)
        );
        float brightness = 1.0f - ColorPickerGeometry.clamp01(
            (float) ((mouseY - (y + ColorPickerGeometry.SV_Y)) / ColorPickerGeometry.SV_HEIGHT)
        );
        hsv.saturationBrightness(saturation, brightness);
        publish();
    }

    private void updateHue(double mouseX) {
        hsv.hue(
            ColorPickerGeometry.clamp01((float) ((mouseX - (x + ColorPickerGeometry.SV_X)) / ColorPickerGeometry.STRIP_WIDTH))
        );
        publish();
    }

    private void updateAlpha(double mouseX) {
        hsv.alpha(
            ColorPickerGeometry.clamp01((float) ((mouseX - (x + ColorPickerGeometry.SV_X)) / ColorPickerGeometry.STRIP_WIDTH))
        );
        publish();
    }

    private void syncIfNeeded() {
        int color = target.color();
        if (!synced || color != lastSyncedColor) {
            hsv.setFromArgb(color);
            lastSyncedColor = color;
            synced = true;
            hexEditor.sync(color);
            refreshAlphaLabel();
        }
    }

    private void publish() {
        int color = hsv.toArgb();
        lastSyncedColor = color;
        synced = true;
        target.color(color);
        hexEditor.sync(color);
        refreshAlphaLabel();
    }

    private void refreshAlphaLabel() {
        int percent = (int) (hsv.alpha() * 100.0f);
        if (percent == lastAlphaPercent) {
            return;
        }
        lastAlphaPercent = percent;
        alphaLabel = percent + "%";
    }

    private void clampToScreen() {
        if (screenWidth > 0) {
            x = ColorPickerGeometry.clamp(x, 0, Math.max(0, screenWidth - ColorPickerGeometry.WIDTH));
        }
        if (screenHeight > 0) {
            y = ColorPickerGeometry.clamp(y, 0, Math.max(0, screenHeight - height));
        }
    }
}
