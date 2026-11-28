package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.KillStreakView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.hud.StreakMotion.Beat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * The kill streak card of every HUD layout (ADR-0187): style 5's card at the top centre, 0.08 of
 * the screen down. A tile with a sword, "KILL STREAK" with five tier dots, the tier's title, a
 * count "×N" in a pill, the count again as a faint large figure behind, and a bar of the time left.
 * Tiers add effects: from the second a sweep of light; from the third (mega kill) a shake on
 * appearing, a flash at the top of the screen, speed lines and a pulsing ring round the tile; from
 * the fourth a glitch of the title, an endless ring and a turning border; at rampage the title
 * shimmers and the card breathes.
 *
 * <p>The card keeps its own look in every layout, as the crosshair does: the layout's design
 * lends the accent and whether it is dark; the reference's green replaces the accent when the user
 * turns the theme colour off.
 */
public final class KillStreakCard implements HudRenderer<KillStreakView> {

    /** The reference lays the card out at twice these sizes and draws it at half. */
    private static final float RADIUS = 8;
    private static final float PAD_Y = 6;
    private static final float PAD_LEFT = 7;
    private static final float PAD_RIGHT = 11;
    private static final float GAP_ICON = 8;
    private static final float GAP_COUNTER = 7;
    private static final float TILE = 26;
    private static final float TILE_RADIUS = 7;
    private static final float ICON = 13;
    private static final float OVERLINE = 5;
    private static final float OVERLINE_SPACING = 1.75f;
    private static final float OVERLINE_GAP = 5;
    private static final float TITLE = 11.5f;
    private static final float COUNT = 11;
    private static final float COUNTER_PAD = 6.5f;
    private static final float COUNTER_RADIUS = 6;
    private static final float COUNTER_HEIGHT = 20;
    private static final float TIMES_GAP = 1.5f;
    private static final float TIMES_BOX = 0.46f;
    private static final float MARK = 37;
    private static final float MARK_RIGHT = 43;
    private static final float OVERLINE_TOP = 9;
    private static final float DOTS_Y = 11.5f;
    private static final float TITLE_TOP = 17;
    private static final float DOT = 2.5f;
    private static final float DOT_ACTIVE = 7;
    private static final float DOT_GAP = 2;
    private static final float TIMER_HEIGHT = 1.5f;
    private static final float TIMER_GAP = 3.5f;
    private static final float SPEED_LINE = 75;
    private static final float SPEED_LINE_HEIGHT = 1;
    private static final float SHINE_HALF = 20;
    private static final float GLITCH_CHROMA = 1;
    private static final float GLITCH_SHIFT = 0.5f;
    private static final float TOP_SHARE = 0.08f;

    /** The tier of rampage, where the title shimmers and the card breathes. */
    static final int RAMPAGE = KillStreakView.TOP_TIER;

    /** The reference's own green, #2BE886. */
    private static final int GREEN = 0xFF2BE886;
    private static final int GLITCH_PINK = 0xB3FF3C78;
    /** The ghost copies' directions while the card pops: right, down, left, up. */
    private static final float[] GHOSTS = {1, 0, 0, 1, -1, 0, 0, -1};
    private static final int GLITCH_CYAN = 0xB33CC8FF;
    private static final FontFamily FACE = FontFamily.INTER_BOLD;
    private static final GuiTexture SWORD =
        GuiTexture.classpath("/assets/kuruma/textures/hud/killstreak/sword.png").mipmapped();

    /** The shine leans 20 degrees: x moves by -tan(20 degrees) per unit down. */
    private static final Matrix3x2fc LEAN = new Matrix3x2f(1, 0, -(float) Math.tan(Math.toRadians(20)), 1, 0, 0);

    private final ClientTheme theme;
    private final SurfaceLook nativeLook;
    private final StringBuilder count = new StringBuilder(4);
    private final OneChar glyph = new OneChar();
    private final StreakMotion motion = new StreakMotion();
    private float width;
    private float height;

    /** @param nativeLook the layout's own design, used when the theme keeps it */
    public KillStreakCard(ClientTheme theme, SurfaceLook nativeLook) {
        this.theme = theme;
        this.nativeLook = nativeLook;
    }

    @Override
    public void measure(KillStreakView view, HudBox box) {
        long now = System.currentTimeMillis();
        count.setLength(0);
        count.append(view.kills());
        float textWidth = Math.max(spaced(view.overline(), OVERLINE, OVERLINE_SPACING) + OVERLINE_GAP
            + dotsWidth(view, now), Fonts.width(FACE, TITLE, view.title()));
        float counterWidth = COUNT * TIMES_BOX + TIMES_GAP + Fonts.width(FACE, COUNT, count) + COUNTER_PAD * 2;
        width = PAD_LEFT + TILE + GAP_ICON + textWidth + GAP_COUNTER + counterWidth + PAD_RIGHT;
        height = TILE + PAD_Y * 2;
        var window = Minecraft.getInstance().getWindow();
        box.size(width, height);
        box.pin((window.getGuiScaledWidth() - width) / 2, window.getGuiScaledHeight() * TOP_SHARE);
    }

    @Override
    public void draw(GuiGraphics graphics, KillStreakView view, HudBox box) {
        long now = System.currentTimeMillis();
        long age = now - view.lastKill();
        float alpha = box.opacity() * (1 - unit(age - KillStreakView.DISPLAY_MILLIS, KillStreakView.FADE_MILLIS));
        if (alpha <= 0.004f) {
            return;
        }
        int tier = Math.clamp(view.tier(), 0, RAMPAGE);
        long shown = now - view.appeared();
        SurfaceLook design = SurfaceLook.resolve(theme.hudDesign(), nativeLook);
        Palette palette = design == null ? theme.palette() : design.paletteFor(theme);
        Tones tones = palette.dark() ? Tones.DARK : Tones.LIGHT;
        int accent = !view.themeAccent() ? GREEN
            : 0xFF000000 | (design == null ? theme.accent() : design.accent(theme));
        float screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        if (tier >= 2 && shown >= 0 && shown < Beat.FLASH.millis) {
            // A flash from the top edge of the screen, outside the card's motion.
            float strength = (tier >= RAMPAGE ? 0.16f : 0.10f) * (1 - unit(shown, Beat.FLASH.millis)) * alpha;
            Draw.glowDot(graphics, screenWidth / 2, 0, screenWidth * 0.42f, Argb.fade(accent, strength));
        }
        motion.at(tier, shown, now);
        float left = box.x();
        float top = box.y();
        float midX = left + width / 2;
        float midY = top + height / 2;
        float fit = Math.min(1, (screenWidth - 8) / width);
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(midX + motion.dx, midY + motion.dy);
        pose.scale(motion.scale * fit);
        pose.rotate((float) Math.toRadians(motion.degrees));
        pose.translate(-midX, -midY);
        int edge = Argb.fade(accent, alpha * (0.3f + 0.08f * tier));
        backdrop(graphics, tier, shown, left, top, tones, accent, alpha);
        tile(graphics, tier, shown, left + PAD_LEFT, top + PAD_Y, accent, edge, alpha);
        float textLeft = left + PAD_LEFT + TILE + GAP_ICON;
        float overlineWidth = spacedText(graphics, view.overline(), textLeft, top + OVERLINE_TOP - OVERLINE * 0.16f,
            Argb.fade(tones.overline, alpha));
        dots(graphics, view, textLeft + overlineWidth + OVERLINE_GAP, top + DOTS_Y, now, accent, tones.dot, alpha);
        title(graphics, view, tier, textLeft, top + TITLE_TOP - TITLE * 0.16f, now, accent, tones, alpha);
        counter(graphics, view, now, left + width - PAD_RIGHT, midY, accent, edge, alpha);
        overlay(graphics, tier, shown, now, left, top, accent, edge, alpha);
        if (view.timerBar()) {
            float barTop = top + height + TIMER_GAP;
            float left01 = 1 - unit(age, KillStreakView.DISPLAY_MILLIS);
            Draw.roundRect(graphics, left, barTop, width, TIMER_HEIGHT, TIMER_HEIGHT / 2, Argb.fade(tones.track, alpha));
            if (width * left01 > 0.5f) {
                float filled = width * left01;
                Draw.roundRect(graphics, left, barTop, filled, TIMER_HEIGHT, Math.min(filled, TIMER_HEIGHT) / 2,
                    Argb.fade(accent, alpha));
            }
        }
        pose.popMatrix();
    }

    /** Speed lines, the ghost copies while it pops, the card and the large faint count. */
    private void backdrop(GuiGraphics graphics, int tier, long shown, float left, float top, Tones tones, int accent,
                          float alpha) {
        if (tier >= 2 && shown >= 0 && shown < Beat.SPEED_LINES.millis) {
            float grown = SPEED_LINE * shown / Beat.SPEED_LINES.millis;
            float fading = 1 - unit(shown - Beat.SPEED_LINES.millis + 250, 250);
            int bright = Argb.fade(accent, 0.85f * alpha * fading);
            int clear = bright & 0xFFFFFF;
            float lineTop = top + (height - SPEED_LINE_HEIGHT) / 2;
            float round = SPEED_LINE_HEIGHT / 2;
            Draw.shape(graphics, left + width, lineTop, grown, SPEED_LINE_HEIGHT, round, round, round, round, 0, 0,
                bright, clear, clear, bright);
            Draw.shape(graphics, left - grown, lineTop, grown, SPEED_LINE_HEIGHT, round, round, round, round, 0, 0,
                clear, bright, bright, clear);
        }
        if (motion.ghost > 0.3f) {
            int faint = Argb.fade(tones.card, 0.22f * alpha);
            for (int side = 0; side < GHOSTS.length; side += 2) {
                Draw.roundRect(graphics, left + GHOSTS[side] * motion.ghost, top + GHOSTS[side + 1] * motion.ghost, width,
                    height, RADIUS, faint);
            }
        }
        Draw.roundRect(graphics, left, top, width, height, RADIUS, Argb.fade(tones.card, alpha));
        clip(graphics, left, top, width, height);
        Draw.text(graphics, FACE, MARK, count, left + width - MARK_RIGHT - Fonts.width(FACE, MARK, count),
            top + (height - MARK) / 2, Argb.fade(accent, alpha * (0.05f + 0.005f * tier)));
        graphics.disableScissor();
    }

    /** The sword's tile and, from the third tier, the ring that grows out of it. */
    private static void tile(GuiGraphics graphics, int tier, long shown, float left, float top, int accent, int edge,
                             float alpha) {
        Draw.roundRect(graphics, left, top, TILE, TILE, TILE_RADIUS, Argb.fade(accent, alpha * (0.05f + 0.02f * tier)));
        ring(graphics, left, top, TILE, TILE, TILE_RADIUS, edge);
        float inset = (TILE - ICON) / 2;
        Draw.sprite(graphics, SWORD, left + inset, top + inset, ICON, ICON, Argb.fade(accent, alpha));
        boolean endless = tier >= 3;
        if (tier < 2 || !endless && shown >= Beat.RING.millis) {
            return;
        }
        float p = endless ? Math.floorMod(shown, Beat.RING.millis) / (float) Beat.RING.millis : unit(shown, Beat.RING.millis);
        float grow = 0.5f + 1.6f * p;
        float side = TILE * grow;
        float centre = TILE / 2;
        ring(graphics, left + centre - side / 2, top + centre - side / 2, side, side, TILE_RADIUS * grow,
            Argb.fade(accent, 0.85f * (1 - p) * alpha));
    }

    /** The "×N" pill, its contents popping from 1.7 times on each kill. */
    private void counter(GuiGraphics graphics, KillStreakView view, long now, float right, float midY, int accent,
                         int edge, float alpha) {
        float times = COUNT * TIMES_BOX;
        float inner = times + TIMES_GAP + Fonts.width(FACE, COUNT, count);
        float pill = inner + 2 * COUNTER_PAD;
        float left = right - pill;
        float top = midY - COUNTER_HEIGHT / 2;
        Draw.roundRect(graphics, left, top, pill, COUNTER_HEIGHT, COUNTER_RADIUS, Argb.fade(accent, alpha * 0.06f));
        ring(graphics, left, top, pill, COUNTER_HEIGHT, COUNTER_RADIUS, edge);
        float grow = 1.7f - 0.7f * unit(now - view.lastKill(), Beat.COUNT_POP.millis);
        float middle = left + pill / 2;
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(middle, midY).scale(grow).translate(-middle, -midY);
        int ink = Argb.fade(accent, alpha);
        float crossX = left + COUNTER_PAD + times / 2;
        float arm = times / 2;
        float stroke = Math.max(0.85f, 0.1f * COUNT);
        for (int sign = -1; sign <= 1; sign += 2) {
            Draw.line(graphics, crossX - arm, midY - sign * arm, crossX + arm, midY + sign * arm, stroke, ink);
        }
        Draw.text(graphics, FACE, COUNT, count, left + COUNTER_PAD + times + TIMES_GAP, midY - COUNT / 2, ink);
        pose.popMatrix();
    }

    /** The sweep of light, the card's edge and, from the fourth tier, the turning border. */
    private void overlay(GuiGraphics graphics, int tier, long shown, long now, float left, float top, int accent, int edge,
                         float alpha) {
        long sweep = shown - Beat.SHINE_DELAY.millis;
        if (tier >= 1 && sweep >= 0 && sweep < Beat.SHINE.millis) {
            float travelled = (width + 4 * SHINE_HALF) * sweep / Beat.SHINE.millis;
            clip(graphics, left, top, width, height);
            shine(graphics, left - 2 * SHINE_HALF + travelled, top, height, Argb.fade(accent, alpha * (0.10f + 0.03f * tier)));
            graphics.disableScissor();
        }
        ring(graphics, left, top, width, height, RADIUS, edge);
        if (tier >= 3) {
            double turned = (now % Beat.TURN.millis) / (double) Beat.TURN.millis;
            ConicBorder.draw(graphics, left, top, width, height, RADIUS, 1, accent, (float) (turned * 2 * Math.PI), alpha);
        }
    }

    /** {@code elapsed} over {@code span}, kept between 0 and 1. */
    static float unit(long elapsed, long span) {
        return elapsed <= 0 ? 0 : elapsed >= span ? 1 : elapsed / (float) span;
    }

    /** The colours of the card on a dark or a light theme. */
    private enum Tones {
        DARK(0xF0090E0B, 0xFFEEFFF5, 0x80C8F0DA, 0x24FFFFFF, 0x0FFFFFFF, 0xFFFFFFFF),
        LIGHT(0xF0F7FBF8, 0xFF0B140F, 0x8C264A3A, 0x24000000, 0x14000000, 0xFF000000);

        final int card;
        final int title;
        final int overline;
        final int dot;
        final int track;
        /** The brightest point of the rampage shimmer. */
        final int peak;

        Tones(int card, int title, int overline, int dot, int track, int peak) {
            this.card = card;
            this.title = title;
            this.overline = overline;
            this.dot = dot;
            this.track = track;
            this.peak = peak;
        }
    }

    /** The title: chromatic copies in short bursts from the fourth tier, a moving shimmer at rampage. */
    private void title(GuiGraphics graphics, KillStreakView view, int tier, float x, float y, long now, int accent,
                       Tones tones, float alpha) {
        CharSequence text = view.title();
        float jump = 0;
        long burst = now % Beat.GLITCH_PERIOD.millis;
        if (tier >= 3 && burst < Beat.GLITCH_BURST.millis) {
            // Three steps of 50 ms, the text jumping half a unit right, left, right.
            jump = burst / 50 % 2 == 0 ? GLITCH_SHIFT : -GLITCH_SHIFT;
            Draw.text(graphics, FACE, TITLE, text, x + jump - GLITCH_CHROMA, y, Argb.fade(GLITCH_CYAN, alpha));
            Draw.text(graphics, FACE, TITLE, text, x + jump + GLITCH_CHROMA, y, Argb.fade(GLITCH_PINK, alpha));
        }
        if (tier != RAMPAGE) {
            Draw.text(graphics, FACE, TITLE, text, x + jump, y, Argb.fade(tones.title, alpha));
            return;
        }
        // The shimmer moves along the letters: each takes the ramp half a turn on over the title's width.
        float span = Math.max(1, Fonts.width(FACE, TITLE, text));
        float phase = (now % Beat.SHIMMER.millis) / (float) Beat.SHIMMER.millis;
        float pen = 0;
        for (int i = 0; i < text.length(); i++) {
            glyph.set(text.charAt(i));
            float advance = Fonts.width(FACE, TITLE, glyph);
            int shade = shimmer(phase + 0.5f * (pen + advance / 2) / span, accent, tones.title, tones.peak);
            Draw.text(graphics, FACE, TITLE, glyph, x + jump + pen, y, Argb.fade(shade, alpha));
            pen += advance;
        }
    }

    /** The shimmer's ramp over a turn of {@code t}: title, accent, peak, accent and title again. */
    static int shimmer(float t, int accent, int title, int peak) {
        float quarter = 4 * (t - (float) Math.floor(t));
        int from = Math.min((int) quarter, 3);
        return Argb.mix(rampStop(from, accent, title, peak), rampStop(from + 1, accent, title, peak), quarter - from);
    }

    private static int rampStop(int index, int accent, int title, int peak) {
        if (index == 2) {
            return peak;
        }
        return index % 4 == 0 ? title : accent;
    }

    private float spacedText(GuiGraphics graphics, CharSequence text, float x, float y, int color) {
        float pen = x;
        for (int i = 0; i < text.length(); i++) {
            glyph.set(text.charAt(i));
            Draw.text(graphics, FACE, OVERLINE, glyph, pen, y, color);
            pen += Fonts.width(FACE, OVERLINE, glyph) + (i < text.length() - 1 ? OVERLINE_SPACING : 0);
        }
        return pen - x;
    }

    private float spaced(CharSequence text, float size, float spacing) {
        return Fonts.width(FACE, size, text) + spacing * Math.max(0, text.length() - 1);
    }

    /**
     * Five dots, one per tier: reached tiers in the accent, the current one 7 wide; over 250 ms
     * after the card appears they move from the previous tier's look to the current one's.
     */
    private static void dots(GuiGraphics graphics, KillStreakView view, float x, float midY, long now, int accent,
                             int idle, float alpha) {
        float t = unit(now - view.appeared(), Beat.DOTS.millis);
        float pen = x;
        for (int dot = 0; dot <= RAMPAGE; dot++) {
            float w = dotWidth(dot, view.previousTier(), view.tier(), t);
            int before = dot <= view.previousTier() ? accent : idle;
            int after = dot <= view.tier() ? accent : idle;
            Draw.roundRect(graphics, pen, midY - DOT / 2, w, DOT, DOT / 2, Argb.fade(Argb.mix(before, after, t), alpha));
            pen += DOT_GAP + w;
        }
    }

    static float dotsWidth(KillStreakView view, long now) {
        float t = unit(now - view.appeared(), Beat.DOTS.millis);
        float sum = 0;
        for (int dot = 0; dot <= RAMPAGE; dot++) {
            sum += dotWidth(dot, view.previousTier(), view.tier(), t) + (dot > 0 ? DOT_GAP : 0);
        }
        return sum;
    }

    private static float dotWidth(int dot, int before, int after, float t) {
        float from = dot == before ? DOT_ACTIVE : DOT;
        float to = dot == after ? DOT_ACTIVE : DOT;
        return from + (to - from) * t;
    }

    /** A band of light leaning 20 degrees, clear at its sides and {@code color} down its middle. */
    private static void shine(GuiGraphics graphics, float centre, float top, float height, int color) {
        int clear = color & 0xFFFFFF;
        graphics.pose().pushMatrix().translate(centre, top + height / 2).mul(LEAN);
        Draw.shape(graphics, 0, -height / 2, SHINE_HALF, height, 0, 0, 0, 0, 0, 0, color, clear, clear, color);
        Draw.shape(graphics, -SHINE_HALF, -height / 2, SHINE_HALF, height, 0, 0, 0, 0, 0, 0, clear, color, color, clear);
        graphics.pose().popMatrix();
    }

    /** A half-unit outline of a rounded box. */
    private static void ring(GuiGraphics graphics, float x, float y, float width, float height, float radius, int color) {
        Draw.shape(graphics, x, y, width, height, radius, radius, radius, radius, 0, 0.5f, color, color, color, color);
    }

    private static void clip(GuiGraphics graphics, float x, float y, float width, float height) {
        graphics.enableScissor((int) Math.floor(x), (int) Math.floor(y), (int) Math.ceil(x + width),
            (int) Math.ceil(y + height));
    }

    /** One character as a text, reused so drawing letter by letter makes no strings. */
    private static final class OneChar implements CharSequence {

        private char value;

        void set(char c) {
            value = c;
        }

        @Override
        public int length() {
            return 1;
        }

        @Override
        public char charAt(int index) {
            return value;
        }

        @Override
        public CharSequence subSequence(int start, int end) {
            return start == end ? "" : String.valueOf(value);
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }
    }
}
