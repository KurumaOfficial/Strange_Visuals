package dev.kuruma.features.hud.bossbars;

import dev.kuruma.api.hud.BossBarSource;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.world.BossEvent;

import java.util.Collection;
import java.util.Objects;

/**
 * Soup-compatible BossBars renderer.
 *
 * <p>Every live boss event becomes a centred 156×3.5 bar at the top of the screen: a translucent
 * track, a 20% colour wash and an 80% progress fill. Names use 18 px Inter and sit 10 px above the
 * bar; rows advance by 22 px. The vanilla overlay is suppressed while the feature is enabled.</p>
 */
final class BossBarsRenderer {
    static final float BAR_WIDTH = 156.0f;
    static final float BAR_HEIGHT = 3.5f;
    static final float BAR_RADIUS = 1.75f;
    static final int BAR_RADIUS_INT = 2;
    static final float NAME_Y = 10.0f;
    static final float BAR_Y_OFFSET = 10.0f;
    static final float ROW_STEP = 22.0f;
    static final int NAME_FONT = 18;
    static final float TRACK_ALPHA = 0.8f;
    static final float COLOR_ALPHA = 0.2f;
    static final float PROGRESS_ALPHA = 0.8f;

    private final ThemeService theme;

    BossBarsRenderer(ThemeService theme) {
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    static float barX(int guiWidth) {
        return guiWidth / 2.0f - BAR_WIDTH / 2.0f;
    }

    static float nameY(int index) {
        return NAME_Y + index * ROW_STEP;
    }

    static float trackY(int index) {
        return nameY(index) + BAR_Y_OFFSET;
    }

    static int barColor(BossEvent.BossBarColor color) {
        return switch (color) {
            case PINK -> 0xFFFF5AB4;
            case PURPLE -> 0xFF813CFF;
            case RED -> 0xFFFF3737;
            case BLUE -> 0xFF00A0FF;
            case GREEN -> 0xFF55FF55;
            default -> {
                Integer rgb = color.getFormatting().getColor();
                yield rgb == null ? 0xFFFFFFFF : 0xFF000000 | rgb;
            }
        };
    }

    void render(GuiGraphics graphics) {
        BossHealthOverlay overlay = Minecraft.getInstance().gui.getBossOverlay();
        if (!(overlay instanceof BossBarSource source)) {
            return;
        }
        Collection<? extends BossEvent> bars = source.bossBars();
        if (bars.isEmpty()) {
            return;
        }

        ThemePalette palette = theme.palette();
        float barX = barX(graphics.guiWidth());
        int index = 0;
        for (BossEvent bar : bars) {
            float nameY = nameY(index);
            float trackY = trackY(index);
            drawRounded(
                graphics,
                barX,
                trackY,
                BAR_WIDTH,
                HudPaint.multiplyAlpha(palette.rectColor(), TRACK_ALPHA)
            );
            int color = barColor(bar.getColor());
            drawRounded(
                graphics,
                barX,
                trackY,
                BAR_WIDTH,
                HudPaint.multiplyAlpha(color, COLOR_ALPHA)
            );

            float progress = Math.max(0.0f, Math.min(1.0f, bar.getProgress()));
            if (progress > 0.0f) {
                float progressWidth = BAR_WIDTH * progress;
                int fill = HudPaint.multiplyAlpha(color, PROGRESS_ALPHA);
                drawRounded(graphics, barX, trackY, progressWidth, fill);
                if (progress < 1.0f) {
                    float cap = Math.min(BAR_RADIUS, progressWidth);
                    KurumaRender.solidQuad(
                        graphics,
                        barX + progressWidth - cap,
                        trackY,
                        cap,
                        BAR_HEIGHT,
                        fill
                    );
                }
            }

            String name = bar.getName().getString();
            float nameWidth = KurumaFonts.width(name, NAME_FONT, KurumaFontFamily.INTER_BOLD);
            KurumaRender.text(
                graphics,
                name,
                Math.round(barX + BAR_WIDTH / 2.0f - nameWidth / 2.0f),
                (int) nameY,
                palette.textColor(),
                NAME_FONT,
                KurumaFontFamily.INTER_BOLD
            );
            index++;
        }
    }

    private static void drawRounded(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        int color
    ) {
        if (width <= 0.0f) {
            return;
        }
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            width,
            BAR_HEIGHT,
            BAR_RADIUS_INT,
            0.5f,
            color,
            color,
            color,
            color
        );
    }
}
