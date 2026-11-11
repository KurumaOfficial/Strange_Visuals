package dev.kuruma.features.hud.cooldowns;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.features.hud.icons.IconStyle;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfCorners;
import dev.kuruma.render.text.KurumaFontFamily;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible CoolDowns renderer.
 *
 * <p>A Potions-style panel (80 px minimum, 16 px header, 11 px rows) lists active item cooldowns with
 * a half-scale item icon, name, divider and right-aligned remaining time. Rows fade over 150 ms and
 * the timer blinks towards Soup's green when five seconds or less remain.</p>
 */
final class CoolDownsRenderer {
    static final int DEFAULT_WIDTH = 80;
    static final int DEFAULT_HEIGHT = 23;
    static final int HEADER_HEIGHT = 16;
    static final int HEADER_OFFSET = 23;
    static final int BODY_OFFSET = 7;
    static final int ROW_STEP = 11;
    static final int FONT_SIZE = 13;
    static final int HEADER_FONT_SIZE = 15;
    static final float PADDING = 5.0f;
    static final float ICON_SIZE = 8.0f;
    static final float ITEM_X = 4.0f;
    static final float DIVIDER_X = 15.0f;
    static final float TEXT_X = 18.0f;
    static final int BLINK_COLOR = 0xFF55FF55;
    static final int BLINK_SECONDS = 5;

    private static final Identifier CLOCK_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        "textures/hud/cooldowns/clock.png"
    );

    private final CoolDownsSettings settings;
    private final CoolDownState state;
    private final ThemeService theme;
    private final IconStyle iconStyle;
    private final String headerText;

    CoolDownsRenderer(
        CoolDownsSettings settings,
        CoolDownState state,
        ThemeService theme,
        IconStyle iconStyle,
        LocalizationService localization
    ) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.state = Objects.requireNonNull(state, "state");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.iconStyle = Objects.requireNonNull(iconStyle, "iconStyle");
        Objects.requireNonNull(localization, "localization");
        this.headerText = localization.get("module.cooldowns.name");
    }

    static int panelWidth(float maxContentWidth) {
        return (int) Math.max(maxContentWidth + 30.0f, DEFAULT_WIDTH);
    }

    static int panelHeight(int rowCount, boolean showHeader) {
        return (showHeader ? HEADER_OFFSET : BODY_OFFSET) + rowCount * ROW_STEP;
    }

    static String formatDuration(long remainingMs) {
        return CoolDownRow.formatDuration(remainingMs);
    }

    static float blinkFactor(long nowMs) {
        float step = (nowMs % 1000L) / 125.0f;
        if (step > 4.0f) {
            step = 8.0f - step;
        }
        return Math.min(1.0f, step);
    }

    void reset() {
        state.reset();
    }

    void render(GuiGraphics graphics, int x, int y) {
        Minecraft minecraft = Minecraft.getInstance();
        long now = System.currentTimeMillis();
        List<CoolDownRow> rows = state.rows();
        boolean chat = minecraft.screen instanceof ChatScreen;
        if (rows.isEmpty() && !chat) {
            return;
        }

        float maxContent = 0.0f;
        for (int i = 0; i < rows.size(); i++) {
            CoolDownRow row = rows.get(i);
            if (row.value(now) > 0.01f) {
                maxContent = Math.max(maxContent, row.nameWidth() + row.durationWidth());
            }
        }
        int panelWidth = panelWidth(maxContent);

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
            drawHeader(graphics, x, y, panelWidth, palette);
            drawPanel(
                graphics,
                x,
                y + HEADER_HEIGHT,
                panelWidth,
                offset - HEADER_HEIGHT,
                palette,
                SdfCorners.BOTTOM_LEFT | SdfCorners.BOTTOM_RIGHT
            );
        } else {
            drawPanel(graphics, x, y, panelWidth, offset, palette, SdfCorners.ALL);
        }

        float centerX = x + panelWidth / 2.0f;
        int rowY = showHeader ? HEADER_OFFSET : BODY_OFFSET;
        for (int i = 0; i < rows.size(); i++) {
            CoolDownRow row = rows.get(i);
            float animation = row.value(now);
            if (animation <= 0.01f) {
                continue;
            }
            int centerY = y + rowY;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(1.0f, animation);
            graphics.pose().translate(-centerX, -centerY);

            graphics.pose().pushMatrix();
            graphics.pose().translate(x + ITEM_X + 1.0f, centerY - 2.0f);
            graphics.pose().scale(0.5f, 0.5f);
            graphics.renderItem(row.stack(), 0, 0);
            graphics.pose().popMatrix();

            KurumaRender.solidQuad(
                graphics,
                x + DIVIDER_X,
                centerY - 1.0f,
                0.5f,
                6.0f,
                HudPaint.multBright(palette.outlineColor(), 0.5f)
            );

            KurumaRender.text(
                graphics,
                row.name(),
                Math.round(x + TEXT_X),
                centerY + 1,
                palette.textColor(),
                FONT_SIZE,
                KurumaFontFamily.INTER
            );

            int durationColor = palette.textColor();
            if (row.remainingSeconds(now) <= BLINK_SECONDS) {
                durationColor = HudPaint.mix(
                    palette.textColor(),
                    BLINK_COLOR,
                    blinkFactor(now)
                );
            }
            KurumaRender.text(
                graphics,
                row.duration(),
                Math.round(x + panelWidth - PADDING - row.durationWidth()),
                centerY + 1,
                durationColor,
                FONT_SIZE,
                KurumaFontFamily.INTER
            );
            graphics.pose().popMatrix();
            rowY += (int) (ROW_STEP * animation);
        }
    }

    private void drawPanel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        ThemePalette palette,
        int cornerMask
    ) {
        int fill = HudPaint.multiplyAlpha(palette.rectColor(), 0.7f);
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

    private void drawHeader(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        ThemePalette palette
    ) {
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
            CLOCK_ICON,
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
}
