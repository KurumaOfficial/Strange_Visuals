package dev.kuruma.menu.screens.style8;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.start.StartStatus;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.HsvColor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;

/**
 * Style 8's status screens (ADR-0289): a connection being made, a world being loaded or saved. As the
 * reference draws them: the client's mark with a soft glow that breathes, the heading, the step under it
 * in the accent, and a thin bar - filled with the progress, or a beam running along it while the length of
 * the wait is not known - with the percentage below. Sizes are GUI pixels.
 */
final class Style8Status {

    private static final FontFamily FONT = FontFamily.SF_PRO_MEDIUM;
    static final float BAR_WIDTH = 220.0F;
    static final float BAR_HEIGHT = 4.0F;
    private static final float MARK = 46.0F;

    private Style8Status() {
    }

    /** Where everything stands: the middle of the block, the mark's top and the bar's top and left. */
    record Layout(float centreX, float markTop, float titleTop, float detailTop, float barX, float barY, float percentTop) {
    }

    /**
     * The block sits above the middle of the window, so the cancel button vanilla puts at the foot of a
     * connection screen stays clear of it (the reference lowers the block to 0.42 of the height and draws its
     * own button; this one keeps the game's).
     */
    static Layout layout(int width, int height) {
        float cx = width * 0.5F;
        float cy = height * 0.34F;
        return new Layout(cx, cy - 47.0F, cy + 12.0F, cy + 28.0F, cx - BAR_WIDTH * 0.5F, cy + 48.0F, cy + 56.0F);
    }

    /** Where the beam of an indeterminate bar starts, from 0 along the free length of the bar. */
    static float beamStart(long millis, float free) {
        return (float) ((millis * 0.0009D) % 1.0D) * free;
    }

    static void render(GuiGraphics graphics, int width, int height, StartStatus status) {
        Layout at = layout(width, height);
        int accent = KurumaRuntime.services().get(ClientTheme.class).map(theme -> theme.accent() & 0xFFFFFF).orElse(0x7C8CFF);
        int cool = HsvColor.lighten(accent, 0.25F);
        long millis = status.millis();

        float radius = 75.0F + (float) Math.sin(millis * 0.001D) * 6.0F;
        Draw.radialGlow(graphics, at.centreX(), at.markTop() + MARK * 0.5F, radius, 50 << 24 | cool);
        Draw.sprite(graphics, BrandMark.GUI, at.centreX() - MARK * 0.5F, at.markTop(), MARK, MARK, 0xFFFFFFFF);

        Draw.centeredText(graphics, FONT, 11.5F, status.title().getString(), at.centreX(), at.titleTop(), 0xFFFFFFFF);
        if (status.detail() != null && !status.detail().getString().isBlank()
            && !status.detail().getString().equals(status.title().getString())) {
            Draw.centeredText(graphics, FONT, 8.0F, status.detail().getString(), at.centreX(), at.detailTop(), 0xFF000000 | cool);
        }

        Draw.roundRect(graphics, at.barX(), at.barY(), BAR_WIDTH, BAR_HEIGHT, 2.0F, 0xEE141822);
        Draw.outline(graphics, at.barX(), at.barY(), BAR_WIDTH, BAR_HEIGHT, 2.0F, 1.0F, 0x44252E3E);
        if (status.indeterminate()) {
            float beam = BAR_WIDTH * 0.35F;
            Draw.roundRect(graphics, at.barX() + beamStart(millis, BAR_WIDTH - beam), at.barY(), beam, BAR_HEIGHT, 2.0F,
                0xFF000000 | cool);
        } else {
            float shown = Mth.clamp(status.progress(), 0.0F, 1.0F);
            if (shown > 0.0F) {
                Draw.roundRect(graphics, at.barX(), at.barY(), Math.max(BAR_HEIGHT, BAR_WIDTH * shown), BAR_HEIGHT, 2.0F,
                    0xFF000000 | cool);
            }
            Draw.centeredText(graphics, FONT, 7.2F, Math.round(shown * 100.0F) + "%", at.centreX(), at.percentTop(),
                0xFF9098A8);
        }
    }
}
