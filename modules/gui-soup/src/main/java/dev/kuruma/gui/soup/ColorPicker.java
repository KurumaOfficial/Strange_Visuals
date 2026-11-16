package dev.kuruma.gui.soup;

import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.awt.Color;
import java.util.Locale;
import org.lwjgl.glfw.GLFW;

/**
 * The colour picker window: a saturation and brightness field, hue and alpha bars, and a hex field.
 *
 * <p>Hue, saturation and brightness are kept here rather than derived from the colour every frame,
 * so dragging through grey or black does not lose the hue. The window opens and closes with a
 * scale and can be dragged by its top strip.
 */
final class ColorPicker implements MenuWindow {

    static final float WIDTH = 150;
    /** With three rows of swatches under the hex field. */
    static final float HEIGHT = 154;
    /** The height the reference places a new picker by, before its swatches are measured. */
    static final float PLACEMENT_HEIGHT = 165;
    /** The reference's prepared swatches: eleven hues in three shades. */
    private static final int[] SWATCHES = {
        0xFF95A5A6, 0xFFE91E63, 0xFFE74C3C, 0xFFE67E22, 0xFFF1C40F, 0xFF2ECC71,
        0xFF1ABC9C, 0xFF3574F0, 0xFF3498DB, 0xFF9B59B6, 0xFFA582ED,
        0xFF778889, 0xFFBA1850, 0xFFBA3D30, 0xFFBA651B, 0xFFC19D0C, 0xFF25A35A,
        0xFF15967D, 0xFF2B5EC0, 0xFF2A7AB0, 0xFF7D4791, 0xFF8568BE,
        0xFF5A6566, 0xFF8C123C, 0xFF8C2E24, 0xFF8C4C14, 0xFF91760A, 0xFF1C7A44,
        0xFF10715E, 0xFF204790, 0xFF1F5C85, 0xFF5E366D, 0xFF64508F
    };
    private static final int SWATCH_COLUMNS = 11;
    private static final float SWATCH_STEP_X = 13;
    private static final float SWATCH_STEP_Y = 12;
    private static final GuiTexture HUE = GuiTexture.classpath("/assets/kuruma/textures/gui/hue.png");
    private static final GuiTexture CHECKER = GuiTexture.classpath("/assets/kuruma/textures/gui/alpha.png");
    private static final float FIELD_TEXT = 13;
    private static final int SELECTION = 0xFF5585E8;

    final ColorSetting setting;
    private final Motion scale = Motion.decelerate(200, 1);
    float x;
    float y;
    private float hue;
    private float saturation;
    private float brightness;
    private float alpha;
    private int lastColor;
    private Part dragging = Part.NONE;
    private boolean moving;
    private float grabX;
    private float grabY;
    private boolean typing;
    private boolean selectedAll;
    private String hex = "";
    private int cursor;

    private enum Part { NONE, FIELD, HUE, ALPHA }

    ColorPicker(ColorSetting setting, float x, float y) {
        this.setting = setting;
        this.x = x;
        this.y = y;
        adopt(setting.get());
    }

    private void adopt(int argb) {
        float[] hsb = Color.RGBtoHSB(argb >> 16 & 0xFF, argb >> 8 & 0xFF, argb & 0xFF, null);
        hue = hsb[0];
        saturation = hsb[1];
        brightness = hsb[2];
        alpha = (argb >>> 24) / 255.0f;
        lastColor = argb;
    }

    private void apply() {
        int rgb = Color.HSBtoRGB(hue, saturation, brightness) & 0xFFFFFF;
        lastColor = Math.round(alpha * 255) << 24 | rgb;
        setting.set(lastColor);
    }

    @Override
    public void close() {
        scale.direction(false);
        typing = false;
    }

    /** Whether the window is closing or closed. */
    boolean closing() {
        return !scale.forwards();
    }

    @Override
    public boolean closed() {
        return scale.finished(false);
    }

    @Override
    public boolean hovered(double mouseX, double mouseY) {
        return Ui.inside(mouseX, mouseY, x, y, WIDTH, HEIGHT);
    }

    @Override
    public void render(Ui ui) {
        if (setting.get() != lastColor) {
            adopt(setting.get());
        }
        if (moving) {
            x = Math.clamp(ui.mouseX + grabX, 0, ui.screenWidth - WIDTH);
            y = Math.clamp(ui.mouseY + grabY, 0, ui.screenHeight - HEIGHT);
        }
        drag(ui.mouseX, ui.mouseY);
        ui.pushScale(x + WIDTH / 2, y + HEIGHT / 2, scale.value());
        ui.box(x, y, WIDTH, HEIGHT, 6, 2, 1, SoupColors.MAIN_GUI, SoupColors.OUTLINE);

        float fx = x + 6;
        float fy = y + 18.5f;
        int pure = Color.HSBtoRGB(hue, 1, 1) | 0xFF000000;
        // White to the hue across, then black over it downwards: the bilinear blend the field
        // needs, built from two linear ones so the quad's triangles cannot show.
        Draw.gradientRect(ui.graphics, fx, fy, 138, 50, 2, 0xFFFFFFFF, pure, pure, 0xFFFFFFFF);
        Draw.gradientRect(ui.graphics, fx, fy, 138, 50, 2, 0x00000000, 0x00000000, 0xFF000000, 0xFF000000);
        float knobX = Math.clamp(fx + 138 * saturation, fx, fx + 138 - 5);
        float knobY = Math.clamp(fy + 50 * (1 - brightness), fy, fy + 50 - 5);
        ui.box(knobX, knobY, 5, 5, 2.5f, 3, 1, 0, 0xFFFFFFFF);

        float barY = y + 73.5f;
        ui.sprite(HUE, fx, barY + 0.5f, 138, 3, 0xFFFFFFFF);
        float hueX = Math.clamp(fx + 138 * hue, fx, fx + 138 - 4);
        ui.box(hueX, barY, 4, 4, 2, 3, 0, 0, 0xFFFFFFFF);

        float alphaY = y + 83.5f;
        ui.sprite(CHECKER, fx, alphaY, 138, 4, 0xFFFFFFFF);
        int faded = lastColor & 0xFFFFFF | Math.round(alpha * 255) << 24;
        Draw.gradientRect(ui.graphics, fx, alphaY - 0.2f, 138.5f, 4, 1.5f, 0x08000000, faded, faded, 0x80000000);
        float alphaX = Math.clamp(fx + 138 * alpha, fx, fx + 138 - 4);
        ui.box(alphaX, alphaY, 4, 4, 2, 3, 0, 0, 0xFFFFFFFF);

        int fieldFill = SoupColors.alpha(0xFF1C1C22, 1);
        int fieldEdge = SoupColors.outline(0.8f);
        ui.box(x + 6, y + 90.5f, 31, 14, 1.5f, 2, 0, fieldFill, fieldEdge);
        ui.text(FIELD_TEXT, ui.lang.get("gui.soup.hex"), x + 10, y + 96, 0xFFFFFFFF);
        ui.box(x + 40, y + 90.5f, 80, 14, 1.5f, 2, 0, fieldFill, fieldEdge);
        if (!typing) {
            hex = String.format(Locale.ROOT, "%08X", setting.get());
        }
        float textX = x + 45;
        if (typing && selectedAll && !hex.isEmpty()) {
            float start = textX + Ui.width(FIELD_TEXT, "#");
            ui.fill(start, y + 93.5f, Ui.width(FIELD_TEXT, "#" + hex) - Ui.width(FIELD_TEXT, "#"), 8, 0, SELECTION);
        }
        ui.text(FIELD_TEXT, "#" + hex, textX, y + 95, typing ? 0xFFFFFFFF : SoupColors.DESCRIPTION);
        if (typing && !selectedAll && System.currentTimeMillis() % 1000 < 500) {
            float caret = Ui.width(FIELD_TEXT, "#" + hex.substring(0, cursor));
            ui.fill(textX + caret, y + 94, 0.5f, 7, 0, 0xFFFFFFFF);
        }
        ui.box(x + 122, y + 90.5f, 22, 14, 1.5f, 2, 0, fieldFill, fieldEdge);
        String percent = (int) (alpha * 100) + "%";
        ui.text(FIELD_TEXT, percent, x + 133 - Ui.width(FIELD_TEXT, percent) / 2, y + 96, 0xFFFFFFFF);

        ui.text(11, ui.lang.get("gui.soup.swatches"), x + 6, y + 112, 0xFFFFFFFF);
        for (int i = 0; i < SWATCHES.length; i++) {
            ui.fill(swatchX(i), swatchY(i), 8, 8, 2, SWATCHES[i]);
        }
        ui.pop();
    }

    private float swatchX(int index) {
        return x + 6 + index % SWATCH_COLUMNS * SWATCH_STEP_X;
    }

    private float swatchY(int index) {
        return y + 117 + index / SWATCH_COLUMNS * SWATCH_STEP_Y;
    }

    private void drag(double mouseX, double mouseY) {
        float fx = x + 6;
        float t = (float) Math.clamp((mouseX - fx) / 138, 0, 1);
        switch (dragging) {
            case FIELD -> {
                saturation = t;
                brightness = (float) Math.clamp(1 - (mouseY - (y + 18.5f)) / 50, 0, 1);
                apply();
            }
            case HUE -> {
                hue = t;
                apply();
            }
            case ALPHA -> {
                alpha = t;
                apply();
            }
            case NONE -> {
            }
        }
    }

    @Override
    public boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (!hovered(mouseX, mouseY)) {
            typing = false;
            return false;
        }
        if (button != 0) {
            return true;
        }
        float fx = x + 6;
        if (Ui.inside(mouseX, mouseY, fx, y + 18.5f, 138, 50)) {
            dragging = Part.FIELD;
        } else if (Ui.inside(mouseX, mouseY, fx, y + 73.5f, 138, 4)) {
            dragging = Part.HUE;
        } else if (Ui.inside(mouseX, mouseY, fx, y + 83.5f, 138, 4)) {
            dragging = Part.ALPHA;
        } else if (swatchAt(mouseX, mouseY) >= 0) {
            typing = false;
            setting.set(SWATCHES[swatchAt(mouseX, mouseY)]);
        } else if (Ui.inside(mouseX, mouseY, x + 40, y + 90.5f, 80, 14)) {
            selectedAll = typing;
            typing = true;
            cursor = hex.length();
        } else {
            typing = false;
            if (Ui.inside(mouseX, mouseY, x, y, WIDTH, 17)) {
                moving = true;
                grabX = (float) (x - mouseX);
                grabY = (float) (y - mouseY);
            }
        }
        if (dragging != Part.NONE) {
            typing = false;
            drag(mouseX, mouseY);
        }
        return true;
    }

    private int swatchAt(double mouseX, double mouseY) {
        for (int i = 0; i < SWATCHES.length; i++) {
            if (Ui.inside(mouseX, mouseY, swatchX(i), swatchY(i), 8, 8)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String descriptionAt(double mouseX, double mouseY) {
        return null;
    }

    @Override
    public void release(double mouseX, double mouseY, int button) {
        dragging = Part.NONE;
        moving = false;
    }

    @Override
    public boolean scroll(double mouseX, double mouseY, double amount) {
        if (Ui.inside(mouseX, mouseY, x + 122, y + 90.5f, 22, 14)) {
            alpha = (float) Math.clamp(alpha - amount * 2 / 100, 0, 1);
            apply();
            return true;
        }
        return hovered(mouseX, mouseY);
    }

    @Override
    public boolean key(int key, boolean control) {
        if (!typing) {
            return false;
        }
        if (control && key == GLFW.GLFW_KEY_A) {
            selectedAll = true;
        } else if (control && key == GLFW.GLFW_KEY_V) {
            String clip = net.minecraft.client.Minecraft.getInstance().keyboardHandler.getClipboard();
            if (clip != null) {
                StringBuilder digits = new StringBuilder();
                for (int i = 0; i < clip.length() && digits.length() < 8; i++) {
                    char c = clip.charAt(i);
                    if (Character.digit(c, 16) >= 0) {
                        digits.append(Character.toUpperCase(c));
                    }
                }
                hex = digits.toString();
                cursor = hex.length();
                selectedAll = false;
            }
        } else if (key == GLFW.GLFW_KEY_BACKSPACE) {
            if (selectedAll) {
                hex = "";
                cursor = 0;
                selectedAll = false;
            } else if (cursor > 0) {
                hex = hex.substring(0, cursor - 1) + hex.substring(cursor);
                cursor--;
            }
        } else if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
            // Six digits are RGB and keep the colour opaque; eight are ARGB.
            if (hex.length() == 6) {
                setting.set(0xFF000000 | Integer.parseInt(hex, 16));
            } else if (hex.length() == 8) {
                setting.set((int) Long.parseLong(hex, 16));
            }
            typing = false;
        } else if (key == GLFW.GLFW_KEY_ESCAPE) {
            typing = false;
        } else if (key == GLFW.GLFW_KEY_LEFT && cursor > 0) {
            cursor--;
            selectedAll = false;
        } else if (key == GLFW.GLFW_KEY_RIGHT && cursor < hex.length()) {
            cursor++;
            selectedAll = false;
        }
        return true;
    }

    @Override
    public boolean type(int codePoint) {
        if (!typing || Character.digit(codePoint, 16) < 0) {
            return typing;
        }
        if (selectedAll) {
            hex = "";
            cursor = 0;
            selectedAll = false;
        }
        if (hex.length() < 8) {
            hex = hex.substring(0, cursor) + Character.toUpperCase((char) codePoint) + hex.substring(cursor);
            cursor++;
        }
        return true;
    }
}
