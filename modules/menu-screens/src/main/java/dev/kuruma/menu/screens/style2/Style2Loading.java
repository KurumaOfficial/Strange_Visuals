package dev.kuruma.menu.screens.style2;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Style 2's loading screen (ADR-0232): a dark vertical gradient, the game's studio logo (two
 * halves, as vanilla draws it) in the middle with a faint glow behind it that breathes, a bar below
 * with a moving shimmer over its fill, the status line and the percentage. The reload in a running
 * game takes a bluer tone. Sizes are GUI pixels.
 */
final class Style2Loading {

    private static final Identifier LOGO = LoadingOverlay.MOJANG_STUDIOS_LOGO_LOCATION;
    /** The logo texture is 120 by 120 with the two halves stacked, 60 rows each. */
    private static final int TEXTURE = 120;
    private static final int HALF_ROWS = 60;
    private static final int BAR_HEIGHT = 10;

    private Style2Loading() {
    }

    /** A rectangle: its corner and its size. */
    record Box(int x, int y, int w, int h) {
        int right() {
            return x + w;
        }

        int bottom() {
            return y + h;
        }
    }

    /**
     * Where everything stands: the left half of the logo (the right half follows it), the bar, the
     * middle of the screen and the rows of the status line and the percentage.
     */
    record Layout(Box logo, Box bar, int centreX, int statusY, int percentY) {
    }

    static Layout layout(int width, int height) {
        int margin = Mth.clamp(width / 10, 2, 12);
        int mid = width / 2;
        int room = Math.max(1, (width - 2 * margin) / 2);
        int unit = Math.max(1, (int) (Math.min(0.75D * width, height) / 4.0D));
        int half = Mth.clamp(unit * 2, 1, room);
        int tall = Math.max(1, half / 2);
        int lift = Math.max(1, tall / 2);

        Box logo = new Box(mid - half, Math.max(margin, height / 2 - lift), half, tall);
        int reach = Mth.clamp(half, Math.min(12, room), room);
        int barMid = Math.min((int) Math.max(height * 0.8325D, margin + tall + 24),
            Math.max(BAR_HEIGHT, height - margin - BAR_HEIGHT / 2));
        Box bar = new Box(mid - reach, barMid - BAR_HEIGHT / 2, 2 * reach, BAR_HEIGHT);

        int status = Math.min(Math.max(margin, height / 2 + lift + 12), bar.y() - 12);
        int percent = Math.min(height - margin - 9, bar.bottom() + 4);
        return new Layout(logo, bar, mid, status, percent);
    }

    static void render(GuiGraphics graphics, int width, int height, float progress, long millis, float alpha,
                       float backgroundAlpha, boolean reloading, String status) {
        if (width <= 0 || height <= 0) {
            return;
        }
        float content = Mth.clamp(alpha, 0.0F, 1.0F);
        float back = Mth.clamp(backgroundAlpha, 0.0F, 1.0F);
        float shown = Mth.clamp(progress, 0.0F, 1.0F);
        Layout at = layout(width, height);
        float breath = 0.5F + 0.5F * (float) Math.sin(millis / 420.0D);

        int dark = reloading ? 0x060C14 : 0x05080E;
        int light = reloading ? 0x111B28 : 0x0D131B;
        graphics.fillGradient(0, 0, width, height, Style2Kit.at(dark, back), Style2Kit.at(light, back));
        logo(graphics, at.logo(), content, breath, reloading);
        bar(graphics, at.bar(), shown, content, breath, millis, reloading);
        lines(graphics, at, shown, content, reloading, status);
    }

    private static void logo(GuiGraphics graphics, Box left, float content, float breath, boolean reloading) {
        int glow = Math.round((reloading ? 34.0F : 24.0F) * content * (0.72F + 0.28F * breath));
        if (glow > 0) {
            int tone = reloading ? 0x8EAEDD : 0xFFFFFF;
            graphics.fill(left.x() - 18, left.y() - 14, left.right() + left.w() + 18, left.bottom() + 14,
                glow << 24 | tone);
        }
        int tint = Style2Kit.at(0xFFFFFF, content);
        graphics.blit(RenderPipelines.GUI_TEXTURED, LOGO, left.x(), left.y(), -0.0625F, 0.0F, left.w(), left.h(),
            TEXTURE, HALF_ROWS, TEXTURE, TEXTURE, tint);
        graphics.blit(RenderPipelines.GUI_TEXTURED, LOGO, left.right(), left.y(), 0.0625F, HALF_ROWS, left.w(),
            left.h(), TEXTURE, HALF_ROWS, TEXTURE, TEXTURE, tint);
    }

    private static void bar(GuiGraphics graphics, Box bar, float progress, float alpha, float breath, long millis,
                            boolean reloading) {
        graphics.fill(bar.x(), bar.y(), bar.right(), bar.bottom(), Style2Kit.at(0x1B2431, alpha * 0.9F));

        int pad = 2;
        int span = Math.max(0, bar.w() - 2 * pad);
        int filled = Math.round(span * progress);
        int from = bar.x() + pad;
        int to = Math.min(bar.right() - pad, from + filled);
        int inkTop = bar.y() + pad;
        int inkBottom = bar.bottom() - pad;
        if (filled > 0) {
            graphics.fill(from, inkTop, to, inkBottom, Style2Kit.at(reloading ? 0xB8D7FF : 0xFFFFFF, alpha));
            int sweep = Mth.clamp(filled / 3, 6, 18);
            if (filled > sweep) {
                int shift = Math.round((filled - sweep) * (millis % 1100L) / 1100.0F);
                graphics.fill(from + shift, inkTop, Math.min(to, from + shift + sweep), inkBottom,
                    Style2Kit.at(0xFFFFFF, alpha * (0.28F + 0.14F * breath)));
            }
        }
        int white = Style2Kit.at(0xFFFFFF, alpha);
        int crest = Style2Kit.at(reloading ? 0xC9DFFF : 0xFFFFFF, alpha * (0.55F + 0.25F * breath));
        graphics.fill(bar.x() + 1, bar.y(), bar.right() - 1, bar.y() + 1, crest);
        graphics.fill(bar.x() + 1, bar.bottom() - 1, bar.right() - 1, bar.bottom(), white);
        graphics.fill(bar.x(), bar.y(), bar.x() + 1, bar.bottom(), white);
        graphics.fill(bar.right() - 1, bar.y(), bar.right(), bar.bottom(), white);
    }

    private static void lines(GuiGraphics graphics, Layout at, float progress, float alpha, boolean reloading,
                              String status) {
        // Drawn with the style's own text, not the game's font: the game's text shader is not ready yet while
        // the game is still starting, and a draw then only logs a shader error.
        String percent = Math.round(progress * 100.0F) + "%";
        Style2Kit.centered(graphics, 7, status, at.centreX(), at.statusY() + 8.0f,
            Style2Kit.at(reloading ? 0xE3ECF9 : 0xEDF1F8, alpha));
        Style2Kit.centered(graphics, 6, percent, at.centreX(), at.percentY() + 7.0f,
            Style2Kit.at(0xB8C3D4, alpha * 0.92F));
    }
}
