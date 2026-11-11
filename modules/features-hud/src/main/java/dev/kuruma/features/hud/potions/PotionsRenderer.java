package dev.kuruma.features.hud.potions;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.features.hud.icons.IconStyle;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfCorners;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Potions renderer.
 *
 * <p>Default path: an 80×23 minimum panel with a 16 px header, 13 px effect rows, vanilla mob
 * effect sprites, level suffix, duration and colored beneficial/harmful names. Rows fade and
 * collapse over 150 ms.</p>
 */
final class PotionsRenderer {
    static final int DEFAULT_WIDTH = 80;
    static final int HEADER_HEIGHT = 16;
    static final int HEADER_OFFSET = 23;
    static final int BODY_OFFSET = 7;
    static final int ROW_STEP = 11;
    static final int FONT_SIZE = 13;
    static final int HEADER_FONT_SIZE = 15;
    static final float PADDING = 5.0f;
    static final float ICON_SIZE = 8.0f;
    static final float ICON_X = 5.0f;
    static final float DIVIDER_X = 14.0f;
    static final float TEXT_X = 18.0f;
    static final int BENEFICIAL_COLOR = 0xFF55FF55;
    static final int HARMFUL_COLOR = 0xFFFF5555;

    private static final Identifier POTION_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        "textures/hud/potions/potion.png"
    );

    private final PotionsSettings settings;
    private final PotionsState state;
    private final ThemeService theme;
    private final LocalizationService localization;
    private final IconStyle iconStyle;
    private final String headerText;

    PotionsRenderer(
        PotionsSettings settings,
        PotionsState state,
        ThemeService theme,
        LocalizationService localization,
        IconStyle iconStyle
    ) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.state = Objects.requireNonNull(state, "state");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.localization = Objects.requireNonNull(localization, "localization");
        this.iconStyle = Objects.requireNonNull(iconStyle, "iconStyle");
        this.headerText = localization.get("module.potions.name");
    }

    void reset() {
        state.reset();
    }

    void render(GuiGraphics graphics, int x, int y) {
        Minecraft minecraft = Minecraft.getInstance();
        long now = System.currentTimeMillis();
        List<PotionsRow> rows = state.rows();
        boolean chat = minecraft.screen instanceof ChatScreen;
        if (rows.isEmpty() && !chat) {
            return;
        }

        int width = DEFAULT_WIDTH;
        for (int i = 0; i < rows.size(); i++) {
            width = Math.max(width, rows.get(i).rowWidth());
        }

        boolean showHeader = settings.showHeader();
        int offset = showHeader ? HEADER_OFFSET : BODY_OFFSET;
        for (int i = 0; i < rows.size(); i++) {
            float animation = rows.get(i).value(now);
            if (animation > 0.01f) {
                offset += (int) (ROW_STEP * animation);
            }
        }

        ThemePalette palette = theme.palette();
        if (showHeader) {
            drawHeader(graphics, x, y, width, palette);
            drawPanel(
                graphics,
                x,
                y + HEADER_HEIGHT,
                width,
                offset - HEADER_HEIGHT,
                0.7f,
                1.0f,
                SdfCorners.BOTTOM_LEFT | SdfCorners.BOTTOM_RIGHT
            );
        } else {
            drawPanel(graphics, x, y, width, offset, 0.7f, 1.0f, SdfCorners.ALL);
        }

        float centerX = x + width / 2.0f;
        int rowY = showHeader ? HEADER_OFFSET : BODY_OFFSET;
        for (int i = 0; i < rows.size(); i++) {
            PotionsRow row = rows.get(i);
            float animation = row.value(now);
            if (animation <= 0.01f) {
                continue;
            }
            int centerY = y + rowY;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(1.0f, animation);
            graphics.pose().translate(-centerX, -centerY);

            drawEffectIcon(graphics, row, x + ICON_X, centerY - 2.0f);
            KurumaRender.solidQuad(
                graphics,
                x + DIVIDER_X,
                centerY - 1.0f,
                0.5f,
                7.0f,
                HudPaint.multiplyAlpha(HudPaint.multBright(palette.outlineColor(), 0.5f), 0.75f)
            );

            int nameColor = settings.coloredEffects()
                ? (row.effect().value().isBeneficial() ? BENEFICIAL_COLOR : HARMFUL_COLOR)
                : palette.textColor();
            drawText(
                graphics,
                row.name(),
                x + TEXT_X,
                centerY + 1.0f,
                nameColor
            );

            int durationColor = palette.textColor();
            if (!row.instance().isInfiniteDuration() && row.instance().getDuration() <= 120) {
                durationColor = HudPaint.mix(
                    palette.textColor(),
                    HARMFUL_COLOR,
                    blinkFactor(now)
                );
            }
            drawText(
                graphics,
                row.duration(),
                x + width - PADDING - row.durationWidth(),
                centerY + 1.0f,
                durationColor
            );
            graphics.pose().popMatrix();
            rowY += (int) (ROW_STEP * animation);
        }
    }

    static float blinkFactor(long nowMs) {
        float step = (nowMs % 1000L) / 125.0f;
        if (step > 4.0f) {
            step = 8.0f - step;
        }
        return Math.min(1.0f, step);
    }

    private void drawPanel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        float fillAlpha,
        float outlineAlpha,
        int cornerMask
    ) {
        ThemePalette palette = theme.palette();
        int fill = HudPaint.multiplyAlpha(palette.rectColor(), fillAlpha);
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
            HudPaint.multiplyAlpha(palette.outlineColor(), outlineAlpha)
        );
    }

    private void drawHeader(GuiGraphics graphics, float x, float y, float width, ThemePalette palette) {
        int fill = settings.darkenHeader()
            ? HudPaint.multiplyAlpha(palette.rectDarkerColor(), 0.9f)
            : HudPaint.multiplyAlpha(palette.rectColor(), 0.7f);
        int corners = SdfCorners.TOP_LEFT | SdfCorners.TOP_RIGHT;
        KurumaRender.gradientRoundedRectCorners(
            graphics,
            x,
            y,
            width,
            HEADER_HEIGHT,
            4,
            0.5f,
            corners,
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
            HEADER_HEIGHT,
            4,
            1.0f,
            corners,
            palette.outlineColor()
        );
        KurumaRender.text(
            graphics,
            headerText,
            Math.round(x + PADDING),
            (int) (y + 5.0f),
            palette.textColor(),
            HEADER_FONT_SIZE,
            KurumaFontFamily.INTER
        );
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            POTION_ICON,
            Math.round(x + width - ICON_SIZE - 4.0f),
            Math.round(y + 4.0f),
            0.0f,
            0.0f,
            Math.round(ICON_SIZE),
            Math.round(ICON_SIZE),
            32,
            32,
            32,
            32,
            iconStyle.color(theme)
        );
    }

    private void drawEffectIcon(
        GuiGraphics graphics,
        PotionsRow row,
        float x,
        float y
    ) {
        Identifier sprite = Gui.getMobEffectSprite(row.effect());
        graphics.blitSprite(
            RenderPipelines.GUI_TEXTURED,
            sprite,
            Math.round(x),
            Math.round(y),
            Math.round(ICON_SIZE),
            Math.round(ICON_SIZE)
        );
    }

    private void drawText(GuiGraphics graphics, String text, float x, float y, int color) {
        KurumaRender.text(
            graphics,
            text,
            Math.round(x),
            Math.round(y),
            color,
            FONT_SIZE,
            KurumaFontFamily.INTER
        );
    }
}
