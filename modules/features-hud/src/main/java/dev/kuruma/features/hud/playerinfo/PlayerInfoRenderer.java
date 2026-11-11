package dev.kuruma.features.hud.playerinfo;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.features.hud.icons.IconStyle;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFontFamily;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.renderer.RenderPipelines;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible PlayerInfo renderer.
 *
 * <p>Horizontal modes anchor above the vanilla hotbar ({@code guiHeight - 24}); the vertical mode
 * anchors to the bottom edge and slides up by 13 px while chat is open, fading over 250 ms. Mono
 * draws one panel per line with separators; Split gives every component its own panel. Lines wrap
 * at 300 px using Soup's greedy balance.</p>
 */
final class PlayerInfoRenderer {
    static final int FONT_SIZE = 15;
    static final float ICON_OFFSET = 10.0f;
    static final float PADDING = 5.0f;
    static final float LINE_HEIGHT = 16.0f;
    static final float LINE_GAP = 4.0f;
    static final float MONO_SEPARATOR = 10.0f;
    static final float SPLIT_GAP = 4.0f;
    static final float MAX_LINE_WIDTH = 300.0f;
    static final float VERTICAL_GAP = 2.0f;
    static final float VERTICAL_GAP_MONO_BACKGROUND = -6.0f;
    static final float CHAT_OFFSET = -13.0f;
    static final long CHAT_ANIMATION_MS = 250L;
    static final int DEFAULT_X = 3;

    private final PlayerInfoSettings settings;
    private final PlayerInfoState state;
    private final ThemeService theme;
    private final IconStyle iconStyle;
    private final float[] widths = new float[3];
    private final int[] enabled = new int[3];
    private final int[] lineOf = new int[3];

    private boolean chatAnimationInitialized;
    private long chatAnimationStartMs;
    private float chatAnimationFrom;
    private float chatAnimationTo = 1.0f;

    PlayerInfoRenderer(
        PlayerInfoSettings settings,
        PlayerInfoState state,
        ThemeService theme,
        IconStyle iconStyle
    ) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.state = Objects.requireNonNull(state, "state");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.iconStyle = Objects.requireNonNull(iconStyle, "iconStyle");
    }

    static float horizontalY(int guiHeight) {
        return guiHeight - 24.0f;
    }

    static float verticalHeight(int count, float gap) {
        return count * LINE_HEIGHT + (count - 1) * gap;
    }

    static float verticalY(int guiHeight, float totalHeight, float offset) {
        return guiHeight + offset - totalHeight - 5.0f;
    }

    static int wrapLines(float[] widths, int count, float gap, int[] lineOf) {
        int line = 0;
        float current = 0.0f;
        for (int i = 0; i < count; i++) {
            float full = widths[i] + PADDING * 2.0f;
            if (current > 0.0f && current + gap + full > MAX_LINE_WIDTH) {
                line++;
                current = full;
            } else if (current == 0.0f) {
                current = full;
            } else {
                current += gap + full;
            }
            lineOf[i] = line;
        }
        return count == 0 ? 0 : line + 1;
    }

    void reset() {
        state.reset();
        chatAnimationInitialized = false;
        chatAnimationFrom = 0.0f;
        chatAnimationTo = 1.0f;
        chatAnimationStartMs = 0L;
    }

    void render(GuiGraphics graphics, float partialTick) {
        List<PlayerInfoValue> values = state.values();
        float tick = Math.max(0.0f, Math.min(1.0f, partialTick));
        for (int i = 0; i < values.size(); i++) {
            values.get(i).smooth(tick);
        }

        int count = 0;
        for (int i = 0; i < values.size(); i++) {
            PlayerInfoValue value = values.get(i);
            if (!settings.isEnabled(value.component())) {
                continue;
            }
            enabled[count] = i;
            widths[count] = value.smoothedWidth();
            count++;
        }
        if (count == 0) {
            return;
        }

        ThemePalette palette = theme.palette();
        boolean vertical = settings.position() == PlayerInfoPosition.VERTICAL;
        boolean split = settings.style() == PlayerInfoStyle.SPLIT;
        boolean background = settings.showBackground();
        long now = System.currentTimeMillis();

        float alpha = 1.0f;
        float offset = 0.0f;
        if (vertical) {
            boolean chat = Minecraft.getInstance().screen instanceof ChatScreen;
            alpha = chatAlpha(now, chat);
            if (alpha <= 0.01f) {
                return;
            }
            if (chat) {
                offset = CHAT_OFFSET;
            }
        }

        if (vertical) {
            drawVertical(
                graphics,
                values,
                count,
                split,
                background,
                alpha,
                offset,
                graphics.guiHeight(),
                palette
            );
        } else {
            drawHorizontal(
                graphics,
                values,
                count,
                split,
                background,
                alpha,
                graphics.guiHeight(),
                palette
            );
        }
    }

    private void drawHorizontal(
        GuiGraphics graphics,
        List<PlayerInfoValue> values,
        int count,
        boolean split,
        boolean background,
        float alpha,
        int guiHeight,
        ThemePalette palette
    ) {
        int lineCount = wrapLines(
            widths,
            count,
            split ? SPLIT_GAP : MONO_SEPARATOR,
            lineOf
        );
        float y = horizontalY(guiHeight);
        int start = 0;
        for (int line = 0; line < lineCount; line++) {
            int end = start;
            while (end < count && lineOf[end] == line) {
                end++;
            }
            if (split) {
                drawSplitLine(graphics, values, start, end, y, background, alpha, palette);
            } else {
                drawMonoLine(graphics, values, start, end, y, background, alpha, palette);
            }
            start = end;
            y += LINE_HEIGHT + LINE_GAP;
        }
    }

    private void drawMonoLine(
        GuiGraphics graphics,
        List<PlayerInfoValue> values,
        int start,
        int end,
        float y,
        boolean background,
        float alpha,
        ThemePalette palette
    ) {
        float contentWidth = 0.0f;
        for (int k = start; k < end; k++) {
            contentWidth += widths[k];
        }
        contentWidth += MONO_SEPARATOR * (end - start - 1);
        float panelWidth = contentWidth + PADDING * 2.0f;
        if (background) {
            drawPanel(graphics, DEFAULT_X, y, panelWidth, LINE_HEIGHT, alpha, palette);
        }

        float x = DEFAULT_X + PADDING;
        for (int k = start; k < end; k++) {
            drawValue(graphics, values.get(enabled[k]), x, y, alpha, palette);
            x += widths[k];
            if (k < end - 1) {
                drawSeparator(graphics, x + MONO_SEPARATOR / 2.0f, y, alpha);
                x += MONO_SEPARATOR;
            }
        }
    }

    private void drawSplitLine(
        GuiGraphics graphics,
        List<PlayerInfoValue> values,
        int start,
        int end,
        float y,
        boolean background,
        float alpha,
        ThemePalette palette
    ) {
        float x = DEFAULT_X;
        for (int k = start; k < end; k++) {
            float panelWidth = widths[k] + PADDING * 2.0f;
            if (background) {
                drawPanel(graphics, x, y, panelWidth, LINE_HEIGHT, alpha, palette);
            }
            drawValue(graphics, values.get(enabled[k]), x + PADDING, y, alpha, palette);
            x += panelWidth + SPLIT_GAP;
        }
    }

    private void drawVertical(
        GuiGraphics graphics,
        List<PlayerInfoValue> values,
        int count,
        boolean split,
        boolean background,
        float alpha,
        float offset,
        int guiHeight,
        ThemePalette palette
    ) {
        float gap = background && !split ? VERTICAL_GAP_MONO_BACKGROUND : VERTICAL_GAP;
        float totalHeight = verticalHeight(count, gap);
        float y = verticalY(guiHeight, totalHeight, offset);

        if (split) {
            for (int k = 0; k < count; k++) {
                float panelWidth = widths[k] + PADDING * 2.0f;
                if (background) {
                    drawPanel(graphics, DEFAULT_X, y, panelWidth, LINE_HEIGHT, alpha, palette);
                }
                drawValue(graphics, values.get(enabled[k]), DEFAULT_X + PADDING, y, alpha, palette);
                y += LINE_HEIGHT + gap;
            }
            return;
        }

        float maxWidth = 0.0f;
        for (int k = 0; k < count; k++) {
            maxWidth = Math.max(maxWidth, widths[k]);
        }
        if (background) {
            drawPanel(
                graphics,
                DEFAULT_X,
                y,
                maxWidth + PADDING * 2.0f,
                totalHeight,
                alpha,
                palette
            );
        }
        for (int k = 0; k < count; k++) {
            drawValue(graphics, values.get(enabled[k]), DEFAULT_X + PADDING, y, alpha, palette);
            y += LINE_HEIGHT + gap;
        }
    }

    private void drawValue(
        GuiGraphics graphics,
        PlayerInfoValue value,
        float x,
        float y,
        float alpha,
        ThemePalette palette
    ) {
        boolean icons = iconStyle.showIcons();
        if (icons) {
            int iconColor = tint(iconStyle.color(theme), alpha);
            graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                value.icon(),
                Math.round(x - 1.0f),
                Math.round(y + 4.0f),
                0.0f,
                0.0f,
                8,
                8,
                32,
                32,
                32,
                32,
                iconColor
            );
        }
        KurumaRender.text(
            graphics,
            value.text(),
            Math.round(x + (icons ? ICON_OFFSET : 0.0f)),
            (int) (y + 5.0f),
            tint(palette.textColor(), alpha),
            FONT_SIZE,
            KurumaFontFamily.INTER
        );
    }

    private void drawSeparator(GuiGraphics graphics, float x, float y, float alpha) {
        int color;
        if (!settings.coloredSeparators()) {
            color = HudPaint.multiplyAlpha(
                HudPaint.multBright(theme.palette().outlineColor(), 0.5f),
                0.75f
            );
        } else if (settings.separatorGradient()) {
            color = HudPaint.fadeClientColor(theme.primaryClientColor(), 8);
        } else {
            color = theme.primaryClientColor();
        }
        KurumaRender.solidQuad(graphics, x, y + 4.0f, 0.5f, 8.0f, tint(color, alpha));
    }

    private void drawPanel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        float alpha,
        ThemePalette palette
    ) {
        int fill = HudPaint.multiplyAlpha(
            HudPaint.multiplyAlpha(palette.rectColor(), 0.7f),
            alpha
        );
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            3,
            0.5f,
            fill,
            fill,
            fill,
            fill
        );
        KurumaRender.outlineRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            3,
            1.0f,
            tint(palette.outlineColor(), alpha)
        );
    }

    private float chatAlpha(long nowMs, boolean chat) {
        float target = chat ? 0.0f : 1.0f;
        if (!chatAnimationInitialized) {
            chatAnimationInitialized = true;
            chatAnimationFrom = 0.0f;
            chatAnimationTo = target;
            chatAnimationStartMs = nowMs;
            return chatValue(nowMs);
        }
        if (target != chatAnimationTo) {
            chatAnimationFrom = chatValue(nowMs);
            chatAnimationTo = target;
            chatAnimationStartMs = nowMs;
        }
        return chatValue(nowMs);
    }

    private float chatValue(long nowMs) {
        float progress = (nowMs - chatAnimationStartMs) / (float) CHAT_ANIMATION_MS;
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        float eased = 1.0f - (clamped - 1.0f) * (clamped - 1.0f);
        return chatAnimationFrom + (chatAnimationTo - chatAnimationFrom) * eased;
    }

    private static int tint(int argb, float alpha) {
        return alpha >= 0.999f ? argb : HudPaint.multiplyAlpha(argb, alpha);
    }
}
