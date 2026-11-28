package dev.kuruma.features.visuals.emote;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.StyleUnits;
import dev.kuruma.render.Wheel;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Util;

/**
 * The emote wheel: up to seven emotes round a ring, chosen with a cursor the mouse moves while the
 * key is held, played when the key is let go.
 *
 * <p>Sizes are in units of two screen pixels (or of the GUI's own pixels when the theme counts in
 * game units), as the source draws them. The ring runs from 48 to 100 units with a gap of 0.05
 * radians between sectors and opens over 0.25 s with a back-out curve, closing over 0.15 s with a
 * quadratic ease-in; radii, icons and the cursor grow with it. The mouse moves the cursor by 1.4
 * of vanilla's turn per unit; it stops at 41 units, and a sector is picked past 32.8. Sectors are
 * (13, 13, 17, 205) and (115, 83, 255, 215) when picked, the cursor is a disc of 5 in
 * (223, 223, 243, 235). Icons of 44 are drawn at the ring's middle radius once the wheel is more than
 * half open, white when picked and at alpha 200 otherwise, and the picked emote's name, or a prompt,
 * stands 18 units above the ring in SF Pro Display Medium 9.
 */
public final class EmoteWheel {

    static final int MAX = 7;
    static final float INNER = 48.0f;
    static final float OUTER = 100.0f;
    static final float GAP = 0.05f;
    static final float CURSOR = 5.0f;
    static final float CURSOR_REACH = 41.0f;
    static final float PICK_REACH = CURSOR_REACH * 0.8f;
    static final float CURSOR_SPEED = 1.4f;
    static final float ICON = 44.0f;
    static final float TITLE_SIZE = 9.0f;
    static final float TITLE_GAP = 18.0f;
    static final long OPEN_MILLIS = 250;
    static final long CLOSE_MILLIS = 150;
    private static final int SECTOR = 0xCD0D0D11;
    private static final int PICKED = 0xD77353FF;
    private static final int POINTER = 0xEBDFDFF3;
    private static final int ICON_IDLE = 0xC8FFFFFF;
    private static final int WHITE = 0xFFFFFFFF;

    private final List<EmoteLibrary.Emote> shown = new ArrayList<>();
    private final List<GuiTexture> icons = new ArrayList<>();
    private final List<String> names = new ArrayList<>();
    private String prompt = "";
    private double pendingX;
    private double pendingY;
    private double cursorX;
    private double cursorY;
    private int picked = -1;
    private boolean open;
    private double from;
    private double to;
    private double value;
    private long started;
    private long duration;
    private boolean easeOut;

    public boolean isOpen() {
        return open;
    }

    /** Opens the wheel on {@code emotes} (the first {@link #MAX}); {@code names} are their display names. */
    public void open(List<EmoteLibrary.Emote> emotes, List<String> displayNames, String promptText, long now) {
        shown.clear();
        icons.clear();
        names.clear();
        for (int i = 0; i < emotes.size() && shown.size() < MAX; i++) {
            shown.add(emotes.get(i));
            icons.add(GuiTexture.classpath("/assets/kuruma/textures/emote/icon/" + emotes.get(i).key() + ".png"));
            names.add(displayNames.get(i));
        }
        prompt = promptText;
        open = true;
        pendingX = 0;
        pendingY = 0;
        cursorX = 0;
        cursorY = 0;
        picked = -1;
        value = 0;
        animate(1, OPEN_MILLIS, true, now);
    }

    /** Closes the wheel and returns the picked emote, or null. */
    public EmoteLibrary.Emote close(long now) {
        if (!open) {
            return null;
        }
        open = false;
        animate(0, CLOSE_MILLIS, false, now);
        return picked >= 0 && picked < shown.size() ? shown.get(picked) : null;
    }

    /** Drops the wheel at once, as when the world goes away. */
    public void reset() {
        open = false;
        value = 0;
        to = 0;
        duration = 0;
        shown.clear();
    }

    /** A mouse turn while open. */
    public void turn(double yawDelta, double pitchDelta) {
        pendingX += yawDelta;
        pendingY += pitchDelta;
    }

    int picked() {
        return picked;
    }

    public void render(GuiGraphics graphics, ClientTheme theme, long now) {
        float opacity = (float) progress(now);
        if (opacity < 0.01f || shown.isEmpty()) {
            return;
        }
        if (open) {
            moveCursor();
        }
        var window = Minecraft.getInstance().getWindow();
        float unit = StyleUnits.guiPerUnit(theme.unitScale(), 2, window.getGuiScale());
        float scale = Math.clamp(opacity, 0.0f, 1.0f);
        float centerX = window.getGuiScaledWidth() / unit / 2.0f;
        float centerY = window.getGuiScaledHeight() / unit / 2.0f;
        float inner = INNER * scale;
        float outer = OUTER * scale;
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.scale(unit, unit);
        int count = shown.size();
        for (int i = 0; i < count; i++) {
            Wheel.sector(graphics, centerX, centerY, inner, outer, i, count, count <= 1 ? 0 : GAP,
                fade(i == picked ? PICKED : SECTOR, scale));
        }
        if (open) {
            Wheel.disc(graphics, centerX + (float) cursorX * scale, centerY + (float) cursorY * scale, CURSOR * scale,
                fade(POINTER, scale));
        }
        if (scale > 0.5f) {
            float per = (float) (2 * Math.PI / count);
            float middle = (inner + outer) / 2.0f;
            float icon = ICON * scale;
            for (int i = 0; i < count; i++) {
                float angle = (float) (-Math.PI / 2) + (i + 0.5f) * per;
                float x = centerX + (float) Math.cos(angle) * middle;
                float y = centerY + (float) Math.sin(angle) * middle;
                Draw.sprite(graphics, icons.get(i), x - icon / 2, y - icon / 2, icon, icon, i == picked ? WHITE : ICON_IDLE);
            }
            String title = picked >= 0 ? names.get(picked) : prompt;
            Draw.centeredText(graphics, FontFamily.SF_PRO_MEDIUM, TITLE_SIZE, title, centerX, centerY - outer - TITLE_GAP, WHITE);
        }
        pose.popMatrix();
    }

    /** Moves the cursor by the turns since the last frame and picks the sector it points at. */
    void moveCursor() {
        cursorX += pendingX * CURSOR_SPEED;
        cursorY += pendingY * CURSOR_SPEED;
        pendingX = 0;
        pendingY = 0;
        double radius = Math.sqrt(cursorX * cursorX + cursorY * cursorY);
        boolean pick;
        if (radius > CURSOR_REACH) {
            double shrink = CURSOR_REACH / radius;
            cursorX *= shrink;
            cursorY *= shrink;
            pick = true;
        } else {
            pick = radius > PICK_REACH;
        }
        if (!pick) {
            picked = -1;
            return;
        }
        int size = shown.size();
        double turn = 2 * Math.PI;
        double angle = ((Math.atan2(cursorY, cursorX) + Math.PI / 2) % turn + turn) % turn;
        picked = Math.min((int) (angle / (turn / size)), size - 1);
    }

    /** The open fraction now; past 1 while the back-out curve overshoots. */
    double progress(long now) {
        if (duration <= 0) {
            return to;
        }
        double t = (now - started) / (double) duration;
        if (t >= 1) {
            duration = 0;
            value = to;
            return to;
        }
        value = from + (to - from) * (easeOut ? backOut(t) : t * t);
        return value;
    }

    private void animate(double target, long millis, boolean backOut, long now) {
        from = value;
        to = target;
        started = now;
        duration = millis;
        easeOut = backOut;
    }

    static double backOut(double t) {
        double x = t - 1;
        return 1 + 2.7015782197805507 * x * x * x + 1.7015793203676497 * x * x;
    }

    private static int fade(int argb, float alpha) {
        int a = Math.round((argb >>> 24) * alpha);
        return a << 24 | argb & 0xFFFFFF;
    }

    static long now() {
        return Util.getMillis();
    }
}
