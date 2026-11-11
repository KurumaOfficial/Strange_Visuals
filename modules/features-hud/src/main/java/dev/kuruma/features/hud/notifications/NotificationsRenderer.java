package dev.kuruma.features.hud.notifications;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.features.hud.icons.IconStyle;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible notification renderer.
 *
 * <p>Rows are centered horizontally, use a 15 px panel with a 3 px gap, a 5 px padding, an 8 px
 * bell icon and Inter 12 text. Each row fades in and out over 300 ms; the row height contribution
 * follows the same alpha so the stack collapses smoothly.</p>
 */
final class NotificationsRenderer {
    static final int HEIGHT = 15;
    static final int GAP = 3;
    static final int FONT_SIZE = 12;
    private static final float PADDING = 5.0f;
    private static final float ICON_SIZE = 8.0f;
    private static final float ICON_GAP = 3.0f;
    private static final float TEXT_Y = 6.5f;
    private static final int ICON_SOURCE = 32;
    private static final Identifier BELL = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        "textures/hud/notifications/bell.png"
    );

    private final ThemeService theme;
    private final IconStyle iconStyle;

    NotificationsRenderer(ThemeService theme, IconStyle iconStyle) {
        this.theme = Objects.requireNonNull(theme, "theme");
        this.iconStyle = Objects.requireNonNull(iconStyle, "iconStyle");
    }

    void render(GuiGraphics graphics, List<NotificationItem> notifications, int y) {
        if (notifications.isEmpty()) {
            return;
        }
        ThemePalette palette = theme.palette();
        long now = System.currentTimeMillis();
        float offset = 0.0f;
        for (int index = 0; index < notifications.size(); index++) {
            NotificationItem item = notifications.get(index);
            float alpha = item.alpha(now);
            if (alpha <= 0.001f) {
                continue;
            }
            float prefixWidth = KurumaFonts.width(
                item.prefix(),
                FONT_SIZE,
                KurumaFontFamily.INTER
            );
            float nameWidth = item.name().isEmpty()
                ? 0.0f
                : KurumaFonts.width(item.name(), FONT_SIZE, KurumaFontFamily.INTER);
            float suffixWidth = item.suffix().isEmpty()
                ? 0.0f
                : KurumaFonts.width(item.suffix(), FONT_SIZE, KurumaFontFamily.INTER);
            float textWidth = prefixWidth + nameWidth + suffixWidth;
            float panelWidth = ICON_SIZE + ICON_GAP + textWidth + PADDING * 2.0f;
            float panelX = (graphics.guiWidth() - panelWidth) / 2.0f;
            float panelY = y + offset;
            int fill = HudPaint.multiplyAlpha(palette.rectColor(), 0.7f * alpha);
            KurumaRender.gradientRoundedRect(
                graphics,
                panelX,
                panelY,
                panelWidth,
                HEIGHT,
                3,
                0.5f,
                fill,
                fill,
                fill,
                fill
            );
            graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                BELL,
                Math.round(panelX + PADDING),
                Math.round(panelY + 3.5f),
                0.0f,
                0.0f,
                (int) ICON_SIZE,
                (int) ICON_SIZE,
                ICON_SOURCE,
                ICON_SOURCE,
                HudPaint.multiplyAlpha(iconStyle.color(theme), alpha)
            );
            float textX = panelX + PADDING + ICON_SIZE + ICON_GAP;
            int textColor = HudPaint.multiplyAlpha(palette.textColor(), alpha);
            draw(graphics, item.prefix(), textX, panelY, textColor);
            textX += prefixWidth;
            if (!item.name().isEmpty()) {
                draw(
                    graphics,
                    item.name(),
                    textX,
                    panelY,
                    HudPaint.multiplyAlpha(item.highlightColor(), alpha)
                );
                textX += nameWidth;
            }
            if (!item.suffix().isEmpty()) {
                draw(graphics, item.suffix(), textX, panelY, textColor);
            }
            offset += (HEIGHT + GAP) * alpha;
        }
    }

    private static void draw(
        GuiGraphics graphics,
        String text,
        float x,
        float y,
        int color
    ) {
        KurumaRender.text(
            graphics,
            text,
            Math.round(x),
            Math.round(y + TEXT_Y),
            color,
            FONT_SIZE,
            KurumaFontFamily.INTER
        );
    }
}
