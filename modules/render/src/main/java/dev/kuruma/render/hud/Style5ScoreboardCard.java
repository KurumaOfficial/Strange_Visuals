package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.ScoreboardView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;

/**
 * Style 5's own scoreboard (its UI module's "Custom Scoreboard", ADR-0445): a rounded card with an accent bar
 * on the left, the title centred over a thin accent line, the names in light grey and the scores in the
 * accent at the right. Every number is the reference's: 7 units of padding, a 2.5 bar, 11 per line, 10
 * between a name and its score, at least 132 wide, at most 45 % of the screen, at most 15 lines; the
 * scores are left out when they only put the lines in order (a run counting down by one, or all equal).
 * The reference rebuilds the card every 50 ms; so does this, so a frame only draws.
 */
public final class Style5ScoreboardCard {

    static final float PADDING = 7;
    static final float SIDE_BAR = 2.5f;
    static final int LINE_HEIGHT = 11;
    static final int SCORE_GAP = 10;
    static final float MIN_WIDTH = 132;
    static final float WIDTH_SAFETY = 10;
    static final int MAX_LINES = 15;
    static final float MAX_SHARE = 0.45f;
    static final long REFRESH_NANOS = 50_000_000L;
    private static final int TITLE_COLOR = 0xFFFFFFFF;
    private static final int NAME_COLOR = 0xFFE8E8E8;

    private final FormattedCharSequence[] names = new FormattedCharSequence[MAX_LINES];
    private final FormattedCharSequence[] scoreTexts = new FormattedCharSequence[MAX_LINES];
    private final int[] scoreWidths = new int[MAX_LINES];
    private final int[] values = new int[MAX_LINES];
    private FormattedCharSequence title = FormattedCharSequence.EMPTY;
    private int lines;
    private boolean showScores;
    private float width = MIN_WIDTH;
    private float height;
    private long rebuilt;
    private boolean built;

    /** Whether scores stand for something: not a run counting down by one, and not all alike. */
    static boolean scoresMean(int[] values, int count) {
        if (count == 0) {
            return false;
        }
        if (count == 1) {
            return values[0] != 0;
        }
        boolean sequential = true;
        boolean alike = true;
        for (int index = 1; index < count; index++) {
            if (values[index] != values[index - 1] - 1) {
                sequential = false;
            }
            if (values[index] != values[index - 1]) {
                alike = false;
            }
        }
        return !(sequential || alike);
    }

    /** The card's width for the widest content: bar, padding, content, padding, safety; never under 132. */
    static float cardWidth(float content, float maxWidth) {
        float measured = Math.min(SIDE_BAR + PADDING + content + PADDING + WIDTH_SAFETY, maxWidth);
        return Math.round(Math.max(MIN_WIDTH, measured));
    }

    /** The card's height for {@code lines} lines: padding, a title line and the lines, a little extra. */
    static float cardHeight(int lines) {
        return Math.round(PADDING * 2 + LINE_HEIGHT * (lines + 1) + 5f);
    }

    /** Where the accent bar starts below the card's top: clear of the arc of the corner (the reference's formula). */
    static float barInset(float radius) {
        float clear = radius - (float) Math.sqrt(Math.max(0, 6 * radius - 9));
        return Math.max(4, clear + 1.5f);
    }

    /** The corner radius at the given setting: at most half the smaller side. */
    static float radius(float setting, float width, float height) {
        return Math.min(setting, Math.max(0, Math.min(width, height)) * 0.5f);
    }

    public void measure(ScoreboardView view, HudBox box, ClientTheme theme) {
        rebuild(view);
        box.size(width, height);
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    public void draw(GuiGraphics graphics, HudBox box, ClientTheme theme) {
        if (!built || lines == 0) {
            return;
        }
        Font font = Minecraft.getInstance().font;
        float opacity = box.opacity();
        int x = Math.round(box.x());
        int y = Math.round(box.y());
        int background = theme.style5ScoreboardBackground();
        float radius = radius(theme.style5ScoreboardRadius(), width, height);
        int alpha = background >>> 24;
        if (alpha < 240) {
            Draw.frosted(graphics, x, y, width, height, radius, Argb.fade(background & 0xFFFFFF | Math.round(alpha * 0.55f) << 24, opacity));
        }
        Draw.roundRect(graphics, x, y, width, height, radius, Argb.fade(background, opacity));
        int accent = SurfaceLook.STYLE5.accent(theme) & 0xFFFFFF;
        float inset = barInset(radius);
        Draw.roundRect(graphics, x + 3, y + inset, SIDE_BAR, height - inset * 2, SIDE_BAR / 2, Argb.fade(235 << 24 | accent, opacity));
        float left = x + SIDE_BAR + PADDING;
        float right = x + width - PADDING;
        int titleWidth = font.width(title);
        int titleX = Math.round(left + (right - left - titleWidth) / 2);
        int titleY = y + Math.round(PADDING);
        graphics.drawString(font, title, titleX, titleY, Argb.fade(TITLE_COLOR, opacity), false);
        int divider = titleY + LINE_HEIGHT;
        Draw.roundRect(graphics, left, divider, right - left, 0.8f, 0.4f, Argb.fade(130 << 24 | accent, opacity));
        int lineY = divider + 4;
        int name = Argb.fade(NAME_COLOR, opacity);
        int score = Argb.fade(0xFF000000 | accent, opacity);
        for (int index = 0; index < lines; index++) {
            graphics.drawString(font, names[index], Math.round(left), lineY, name, false);
            if (showScores && scoreTexts[index] != null) {
                graphics.drawString(font, scoreTexts[index], Math.round(right - scoreWidths[index]), lineY, score, false);
            }
            lineY += LINE_HEIGHT;
        }
    }

    private void rebuild(ScoreboardView view) {
        long now = System.nanoTime();
        if (built && now - rebuilt < REFRESH_NANOS) {
            return;
        }
        rebuilt = now;
        built = true;
        Minecraft minecraft = Minecraft.getInstance();
        Font font = minecraft.font;
        float maxBase = minecraft.getWindow().getGuiScaledWidth() * MAX_SHARE;
        lines = Math.min(view.size(), MAX_LINES);
        for (int index = 0; index < lines; index++) {
            values[index] = view.value(index);
        }
        showScores = scoresMean(values, lines);
        float maxText = Math.max(40, maxBase - (SIDE_BAR + PADDING * 2 + WIDTH_SAFETY));
        int content = font.width(view.title());
        for (int index = 0; index < lines; index++) {
            // The reference shows the plain number in the accent, whatever format the objective has.
            Component score = Component.literal(Integer.toString(view.value(index)));
            int scoreWidth = showScores ? font.width(score) : 0;
            scoreTexts[index] = showScores ? score.getVisualOrderText() : null;
            scoreWidths[index] = scoreWidth;
            float nameMax = maxText - (showScores ? SCORE_GAP + scoreWidth : 0);
            names[index] = trimmed(font, view.line(index), Math.round(nameMax));
            content = Math.max(content, font.width(view.line(index)) + (showScores ? SCORE_GAP + scoreWidth : 0));
        }
        title = trimmed(font, view.title(), Math.round(maxText));
        width = cardWidth(content, maxBase);
        height = cardHeight(lines);
    }

    /** {@code text} cut with "..." when wider than {@code maxWidth}, its formatting kept. */
    private static FormattedCharSequence trimmed(Font font, Component text, int maxWidth) {
        if (font.width(text) <= maxWidth) {
            return text.getVisualOrderText();
        }
        FormattedText cut = font.substrByWidth(text, Math.max(0, maxWidth - font.width("...")));
        return Language.getInstance().getVisualOrder(FormattedText.composite(cut, FormattedText.of("...")));
    }
}
