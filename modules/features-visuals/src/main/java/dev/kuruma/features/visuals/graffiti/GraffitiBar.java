package dev.kuruma.features.visuals.graffiti;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.features.visuals.anim.OpenCurve;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.StyleUnits;
import dev.kuruma.render.Wheel;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The graffiti bar at the bottom of the screen while the graffiti key is held: four graffiti a
 * page, the chosen one brighter, arrows to the other pages, a hint, and over the crosshair a large
 * preview with a warning when no block is in reach.
 *
 * <p>Sizes are in the source's units of two screen pixels (or the theme's game units). Slots of 44
 * stand 100 apart, their top 154 above the bottom, sliding 40 down as the bar closes; the bar's
 * opacity eases (rate 14 per second) to 1 while picking and 0.45 otherwise, a hovered slot grows
 * to 1.35. Names (SF Pro Display Medium 7.5, at most 12 characters) are white for the chosen
 * graffiti and (223, 223, 243) otherwise; arrows (23) turn (115, 83, 255) when hovered.
 * Picking shows a cursor, moved by the mouse at half of vanilla's turn per unit, from the
 * middle of the screen.
 */
public final class GraffitiBar {

    private static final int PAGE = 4;
    private static final float SLOT = 44.0f;
    private static final float STEP = 100.0f;
    private static final float GAP = STEP - SLOT;
    private static final float BOTTOM = 110.0f;
    private static final float SLIDE = 40.0f;
    private static final float ARROW_OFFSET = 39.2f;
    private static final int LIGHT = 0xDFDFF3;
    private static final int ACCENT = 0x7353FF;
    private static final int POINTER = 0xEBDFDFF3;

    private final OpenCurve curve = new OpenCurve();
    private final float[] grow = new float[PAGE];
    private List<GraffitiLibrary.Entry> entries = List.of();
    private GraffitiLibrary.Entry chosen;
    private boolean open;
    private boolean picking;
    private int first;
    private int hovered = -1;
    private boolean nextHovered;
    private boolean previousHovered;
    private float barAlpha = 0.45f;
    private long lastNanos;
    private double cursorX;
    private double cursorY;
    private boolean cursorPlaced;

    public boolean isOpen() {
        return open;
    }

    public boolean picking() {
        return picking;
    }

    /** The graffiti the key puts down: the one picked last, else the first. */
    public GraffitiLibrary.Entry chosen() {
        return chosen != null ? chosen : entries.isEmpty() ? null : entries.getFirst();
    }

    public void open(List<GraffitiLibrary.Entry> all, long now) {
        entries = all;
        open = true;
        picking = false;
        hovered = -1;
        barAlpha = 0.45f;
        java.util.Arrays.fill(grow, 1.0f);
        lastNanos = 0;
        curve.open(now);
    }

    public void close(long now) {
        open = false;
        picking = false;
        curve.close(now);
    }

    public void reset() {
        open = false;
        picking = false;
        curve.reset();
    }

    public double openness(long now) {
        return curve.value(now);
    }

    public void togglePicking() {
        picking = !picking;
        cursorPlaced = false;
    }

    public void moveCursor(double yawDelta, double pitchDelta) {
        cursorX += yawDelta / 2;
        cursorY += pitchDelta / 2;
    }

    /** A left click while picking: turns the page under an arrow, or picks the hovered graffiti. */
    public void click() {
        if (!picking) {
            return;
        }
        if (nextHovered && first + PAGE < entries.size()) {
            first += PAGE;
            java.util.Arrays.fill(grow, 1.0f);
            hovered = -1;
        } else if (previousHovered && first > 0) {
            first = Math.max(0, first - PAGE);
            java.util.Arrays.fill(grow, 1.0f);
            hovered = -1;
        } else if (hovered >= 0 && first + hovered < entries.size()) {
            chosen = entries.get(first + hovered);
            picking = false;
        }
    }

    public void render(GuiGraphics graphics, ClientTheme theme, LocalizationService localization, KeyBindSetting key,
                       boolean inReach, long now) {
        float shown = (float) Math.clamp(curve.value(now), 0.0, 1.0);
        if (shown < 0.01f || entries.isEmpty()) {
            return;
        }
        var window = Minecraft.getInstance().getWindow();
        float unit = StyleUnits.guiPerUnit(theme.unitScale(), 2, window.getGuiScale());
        float width = window.getGuiScaledWidth() / unit;
        float height = window.getGuiScaledHeight() / unit;
        float middle = width / 2;
        if (!cursorPlaced) {
            cursorX = middle;
            cursorY = height / 2;
            cursorPlaced = true;
        }
        cursorX = Math.clamp(cursorX, 0, width);
        cursorY = Math.clamp(cursorY, 0, height);
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.scale(unit, unit);
        GraffitiLibrary.Entry current = chosen();
        if (open && !inReach && current != null) {
            float size = 90.0f * shown;
            float w = current.aspect() >= 1 ? size : size * current.aspect();
            float h = current.aspect() >= 1 ? size / current.aspect() : size;
            Draw.sprite(graphics, current.gui(now), middle - w / 2, height / 2 - h / 2 - 20, w, h, alpha(0xFFFFFF, 165 * shown));
            Draw.centeredText(graphics, FontFamily.SF_PRO_MEDIUM, 8, localization.get("message.graffiti.far"), middle,
                height / 2 + h / 2 - 10, alpha(0xFF7878, 255 * shown));
        }
        slots(graphics, localization, key, current, middle, height, shown, now);
        if (picking) {
            Wheel.disc(graphics, (float) cursorX, (float) cursorY, 3.0f, POINTER);
        }
        pose.popMatrix();
    }

    private void slots(GuiGraphics graphics, LocalizationService localization, KeyBindSetting key,
                       GraffitiLibrary.Entry current, float middle, float height, float shown, long now) {
        if (first >= entries.size()) {
            first = 0;
        }
        int count = Math.min(PAGE, entries.size() - first);
        boolean next = first + PAGE < entries.size();
        boolean previous = first > 0;
        float slide = (1 - shown) * SLIDE;
        float total = count * SLOT + (count - 1) * GAP;
        float left = middle - total / 2;
        float top = height - BOTTOM - SLOT + slide;
        float nextX = left + total + ARROW_OFFSET;
        float previousX = left - ARROW_OFFSET;
        float arrowY = top + SLOT / 2;
        hovered = -1;
        nextHovered = false;
        previousHovered = false;
        if (picking && cursorY >= top - 10 && cursorY <= top + SLOT + 10) {
            int under = (int) Math.floor((cursorX - left + GAP / 2) / STEP);
            if (under >= 0 && under < count) {
                hovered = under;
            }
            if (next && Math.abs(cursorX - nextX) <= 18 && Math.abs(cursorY - arrowY) <= 26) {
                nextHovered = true;
                hovered = -1;
            }
            if (previous && Math.abs(cursorX - previousX) <= 18 && Math.abs(cursorY - arrowY) <= 26) {
                previousHovered = true;
                hovered = -1;
            }
        }
        long nanos = System.nanoTime();
        double step = lastNanos == 0 ? 0.016000002111168185 : Math.min(0.1000000029985075, (nanos - lastNanos) / 1.0e9);
        lastNanos = nanos;
        float ease = (float) (1.0 - Math.exp(-step * 14.0));
        barAlpha += ((picking ? 1.0f : 0.45f) - barAlpha) * ease;
        for (int i = 0; i < count; i++) {
            grow[i] += ((i == hovered ? 1.35f : 1.0f) - grow[i]) * ease;
        }
        for (int i = 0; i < count; i++) {
            GraffitiLibrary.Entry entry = entries.get(first + i);
            boolean isChosen = entry == current;
            float x = left + i * STEP + SLOT / 2;
            float y = top + SLOT / 2;
            float size = SLOT * grow[i];
            float w = entry.aspect() >= 1 ? size : size * entry.aspect();
            float h = entry.aspect() >= 1 ? size / entry.aspect() : size;
            Draw.sprite(graphics, entry.gui(now), x - w / 2, y - h / 2, w, h,
                alpha(0xFFFFFF, 255 * shown * barAlpha * (isChosen ? 1.0f : 0.7f)));
            float text = 255 * shown * barAlpha * (isChosen ? 1.0f : 0.75f);
            Draw.centeredText(graphics, FontFamily.SF_PRO_MEDIUM, 7.5f,
                shorten(localization.get("graffiti.kuruma." + entry.key())), x, top + SLOT + 8,
                alpha(isChosen ? 0xFFFFFF : LIGHT, text));
        }
        if (next) {
            arrow(graphics, "›", nextX, arrowY, nextHovered, shown);
        }
        if (previous) {
            arrow(graphics, "‹", previousX, arrowY, previousHovered, shown);
        }
        String hint = picking ? localization.get("message.graffiti.pickhint")
            : String.format(java.util.Locale.ROOT, localization.get("message.graffiti.hint"), keyName(key));
        Draw.centeredText(graphics, FontFamily.SF_PRO_MEDIUM, 7, hint, middle, top + SLOT + SLOT,
            alpha(LIGHT, 150 * shown * barAlpha));
    }

    private void arrow(GuiGraphics graphics, String glyph, float x, float y, boolean hover, float shown) {
        float size = 23.0f;
        float lineHeight = dev.kuruma.render.Fonts.lineHeight(FontFamily.SF_PRO_MEDIUM, size);
        Draw.centeredText(graphics, FontFamily.SF_PRO_MEDIUM, size, glyph, x, y - lineHeight / 2 + 8,
            alpha(hover ? ACCENT : LIGHT, 255 * shown * barAlpha * (hover ? 1.0f : 0.6f)));
    }

    private static String keyName(KeyBindSetting key) {
        int code = key.get();
        if (code == KeyBindSetting.UNBOUND) {
            return "?";
        }
        var input = code <= org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LAST
            ? com.mojang.blaze3d.platform.InputConstants.Type.MOUSE.getOrCreate(code)
            : com.mojang.blaze3d.platform.InputConstants.Type.KEYSYM.getOrCreate(code);
        return input.getDisplayName().getString();
    }

    static String shorten(String name) {
        return name.length() <= 12 ? name : name.substring(0, 11) + "…";
    }

    private static int alpha(int rgb, float alpha) {
        return Math.clamp((int) alpha, 0, 255) << 24 | rgb & 0xFFFFFF;
    }
}
