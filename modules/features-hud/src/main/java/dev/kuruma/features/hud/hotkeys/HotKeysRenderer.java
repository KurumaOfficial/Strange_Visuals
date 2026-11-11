package dev.kuruma.features.hud.hotkeys;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.features.hud.icons.IconStyle;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfCorners;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible HotKeys renderer.
 *
 * <p>Mirrors the fixed geometry: 16 px header, 5 px padding, 11 px rows, an 80 px minimum width,
 * Inter 15 header text and Inter 13/13-bold rows. The panel is drawn once with a 1 px header
 * separator; the optional darker header is a translucent overlay.</p>
 */
final class HotKeysRenderer {
    private static final int HEADER_HEIGHT = 16;
    private static final int ROW_HEIGHT = 11;
    private static final float MIN_WIDTH = 80.0f;
    private static final float PADDING = 5.0f;
    private static final float ROW_PADDING = 6.0f;
    private static final float HEADER_ICON_SIZE = 8.0f;
    private static final float HEADER_ICON_PADDING = 4.0f;
    private static final int HEADER_ICON_SOURCE = 32;
    private static final int HEADER_FONT = 15;
    private static final int ROW_FONT = 13;
    private static final float HEADER_TEXT_Y = 5.0f;
    private static final float ROW_TEXT_Y = 1.0f;
    private static final Identifier KEYS_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        "textures/hud/hotkeys/keys.png"
    );

    private final HotKeysSettings settings;
    private final ThemeService theme;
    private final LocalizationService localization;
    private final IconStyle iconStyle;

    HotKeysRenderer(
        HotKeysSettings settings,
        ThemeService theme,
        LocalizationService localization,
        IconStyle iconStyle
    ) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.localization = Objects.requireNonNull(localization, "localization");
        this.iconStyle = Objects.requireNonNull(iconStyle, "iconStyle");
    }

    void render(GuiGraphics graphics, int x, int y, List<HotKeysEntry> entries) {
        if (entries.isEmpty()) {
            return;
        }
        boolean showHeader = settings.showHeader();
        HotKeysMode mode = settings.mode();
        float width = MIN_WIDTH;
        for (int index = 0; index < entries.size(); index++) {
            HotKeysEntry entry = entries.get(index);
            width = Math.max(
                width,
                KurumaFonts.width(entry.name() + " - " + entry.key(), ROW_FONT, KurumaFontFamily.INTER) + 15.0f
            );
        }
        float bodyTop = showHeader ? HEADER_HEIGHT : 0.0f;
        float height = bodyTop + 7.0f + entries.size() * ROW_HEIGHT;
        ThemePalette palette = theme.palette();
        if (showHeader) {
            drawPanel(
                graphics,
                x,
                y,
                width,
                HEADER_HEIGHT,
                palette,
                SdfCorners.TOP_LEFT | SdfCorners.TOP_RIGHT,
                settings.darkenHeader()
                    ? HudPaint.multiplyAlpha(palette.rectDarkerColor(), 0.9f)
                    : HudPaint.multiplyAlpha(palette.rectColor(), 0.7f)
            );
            drawPanel(
                graphics,
                x,
                y + HEADER_HEIGHT,
                width,
                height - HEADER_HEIGHT,
                palette,
                SdfCorners.BOTTOM_LEFT | SdfCorners.BOTTOM_RIGHT,
                HudPaint.multiplyAlpha(palette.rectColor(), 0.7f)
            );
        } else {
            drawPanel(
                graphics,
                x,
                y,
                width,
                height,
                palette,
                SdfCorners.ALL,
                HudPaint.multiplyAlpha(palette.rectColor(), 0.7f)
            );
        }
        if (showHeader) {
            KurumaRender.text(
                graphics,
                localization.get("module.hotkeys.name"),
                Math.round(x + PADDING),
                Math.round(y + HEADER_TEXT_Y),
                palette.textColor(),
                HEADER_FONT,
                KurumaFontFamily.INTER
            );
            graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                KEYS_ICON,
                Math.round(x + width - HEADER_ICON_SIZE - HEADER_ICON_PADDING),
                Math.round(y + 4.0f),
                0.0f,
                0.0f,
                (int) HEADER_ICON_SIZE,
                (int) HEADER_ICON_SIZE,
                HEADER_ICON_SOURCE,
                HEADER_ICON_SOURCE,
                iconStyle.color(theme)
            );
        }
        float textY = y + (showHeader ? HEADER_HEIGHT + 7.0f : 7.0f);
        for (int index = 0; index < entries.size(); index++) {
            HotKeysEntry entry = entries.get(index);
            KurumaFontFamily family = mode == HotKeysMode.ALL && entry.active()
                ? KurumaFontFamily.INTER_BOLD
                : KurumaFontFamily.INTER;
            float nameWidth = KurumaFonts.width(entry.name(), ROW_FONT, family);
            KurumaRender.text(
                graphics,
                entry.name(),
                Math.round(x + ROW_PADDING),
                Math.round(textY + ROW_TEXT_Y),
                palette.textColor(),
                ROW_FONT,
                family
            );
            KurumaRender.text(
                graphics,
                " - " + entry.key(),
                Math.round(x + ROW_PADDING + nameWidth),
                Math.round(textY + ROW_TEXT_Y),
                palette.textColor(),
                ROW_FONT,
                KurumaFontFamily.INTER
            );
            textY += ROW_HEIGHT;
        }
    }

    private static void drawPanel(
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
}
