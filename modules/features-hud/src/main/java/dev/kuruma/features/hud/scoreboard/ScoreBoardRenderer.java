package dev.kuruma.features.hud.scoreboard;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfCorners;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible ScoreBoard renderer.
 *
 * <p>Default path: a minimum 100 px panel with a 14 px centred title and one 11 px row per sidebar
 * entry. Scores are not drawn; names keep their team prefix/suffix and team color. When the panel
 * sits on the right half of the screen its right edge stays pinned while the width changes.</p>
 */
final class ScoreBoardRenderer {
    static final int DEFAULT_WIDTH = 100;
    static final int DEFAULT_HEIGHT = 120;
    static final int MIN_WIDTH = 100;
    static final int HEADER_HEIGHT = 14;
    static final int PADDING = 3;
    static final int ROW_STEP = 9;
    static final int FONT_SIZE = 16;
    /** Soup derives the body height from {@code fontHeight / 2.16}; one 16 px row is ~9.26 px. */
    static final float CONTENT_LINE_HEIGHT = 9.26f;

    private final ScoreBoardSettings settings;
    private final ScoreBoardState state;
    private final ThemeService theme;
    private int lastWidth = DEFAULT_WIDTH;

    ScoreBoardRenderer(
        ScoreBoardSettings settings,
        ScoreBoardState state,
        ThemeService theme
    ) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.state = Objects.requireNonNull(state, "state");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    static int panelWidth(float maxNameWidth) {
        return (int) Math.max(maxNameWidth + PADDING * 2 + 1, MIN_WIDTH);
    }

    static int contentHeight(int rows) {
        return Math.round(rows * CONTENT_LINE_HEIGHT + PADDING);
    }

    static int panelHeight(int rows, boolean showHeader) {
        return contentHeight(rows) + (showHeader ? HEADER_HEIGHT : 0);
    }

    static int rowOffset(int index, boolean showHeader) {
        return (showHeader ? HEADER_HEIGHT : 0) + PADDING + index * ROW_STEP;
    }

    static int anchoredX(int x, int guiWidth, int previousWidth, int width) {
        return x > guiWidth / 2 ? x + previousWidth - width : x;
    }

    void reset() {
        state.reset();
        lastWidth = DEFAULT_WIDTH;
    }

    void render(GuiGraphics graphics, int x, int y) {
        List<ScoreBoardRow> rows = state.rows();
        if (rows.isEmpty()) {
            return;
        }

        float maxNameWidth = 0.0f;
        for (int i = 0; i < rows.size(); i++) {
            maxNameWidth = Math.max(maxNameWidth, rows.get(i).width());
        }
        int width = panelWidth(maxNameWidth);
        boolean showHeader = settings.showHeader();
        int height = panelHeight(rows.size(), showHeader);

        int renderX = anchoredX(x, graphics.guiWidth(), lastWidth, width);
        lastWidth = width;

        ThemePalette palette = theme.palette();
        if (showHeader) {
            int headerCorners = SdfCorners.TOP_LEFT | SdfCorners.TOP_RIGHT;
            int bodyCorners = SdfCorners.BOTTOM_LEFT | SdfCorners.BOTTOM_RIGHT;
            drawPanel(graphics, renderX, y, width, HEADER_HEIGHT, palette, headerCorners,
                settings.darkenHeader()
                    ? HudPaint.multiplyAlpha(palette.rectDarkerColor(), 0.9f)
                    : HudPaint.multiplyAlpha(palette.rectColor(), 0.7f));
            drawPanel(graphics, renderX, y + HEADER_HEIGHT, width, height - HEADER_HEIGHT, palette, bodyCorners,
                HudPaint.multiplyAlpha(palette.rectColor(), 0.7f));
            drawSpans(
                graphics,
                state.titleSpans(),
                Math.round(renderX + (width - state.titleWidth()) / 2.0f),
                (int) (y + PADDING + 1.5f),
                palette.textColor()
            );
        } else {
            drawPanel(graphics, renderX, y, width, height, palette, SdfCorners.ALL,
                HudPaint.multiplyAlpha(palette.rectColor(), 0.7f));
        }

        int defaultTextColor = palette.textColor();
        for (int i = 0; i < rows.size(); i++) {
            ScoreBoardRow row = rows.get(i);
            int color = row.fallbackColor() == ScoreBoardSpans.DEFAULT_COLOR
                ? defaultTextColor
                : row.fallbackColor();
            drawSpans(
                graphics,
                row.spans(),
                renderX + PADDING,
                y + rowOffset(i, showHeader),
                color
            );
        }
    }

    private void drawPanel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        ThemePalette palette,
        int cornerMask,
        int fill
    ) {
        KurumaRender.gradientRoundedRectCorners(
            graphics,
            x,
            y,
            width,
            height,
            4,
            0.5f,
            cornerMask,
            fill,
            fill,
            fill,
            fill
        );
        KurumaRender.outlineRoundedRectCorners(
            graphics,
            x,
            y,
            width,
            height,
            4,
            1.0f,
            cornerMask,
            palette.outlineColor()
        );
    }

    private static void drawSpans(
        GuiGraphics graphics,
        List<ScoreBoardSpan> spans,
        int x,
        int y,
        int fallbackColor
    ) {
        float offset = x;
        for (int i = 0; i < spans.size(); i++) {
            ScoreBoardSpan span = spans.get(i);
            int color = span.color() == ScoreBoardSpans.DEFAULT_COLOR
                ? fallbackColor
                : span.color();
            KurumaFontFamily family = KurumaFontFamily.INTER_BOLD;
            KurumaRender.text(
                graphics,
                span.text(),
                Math.round(offset),
                y,
                color,
                FONT_SIZE,
                family
            );
            offset += KurumaFonts.width(
                span.text(),
                FONT_SIZE,
                family
            );
        }
    }
}
