package dev.kuruma.themes.gui;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

/**
 * Small drawing helpers shared by the default GUI theme.
 */
final class GuiPaint {
    /** Anti-aliasing width for SDF shapes in GUI pixels. */
    static final float SOFTNESS = 0.5f;

    private GuiPaint() {
    }

    static void outlinedRoundedRect(
        GuiGraphics graphics,
        int x,
        int y,
        int width,
        int height,
        int radius,
        float softness,
        int fill,
        int outline
    ) {
        outlinedRoundedRect(
            graphics,
            (float) x,
            (float) y,
            (float) width,
            (float) height,
            radius,
            softness,
            fill,
            outline
        );
    }

    static void outlinedRoundedRect(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int radius,
        float softness,
        int fill,
        int outline
    ) {
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            radius,
            softness,
            outline,
            outline,
            outline,
            outline
        );
        float inset = 1.0f;
        float innerWidth = width - inset * 2.0f;
        float innerHeight = height - inset * 2.0f;
        if (innerWidth > 0.0f && innerHeight > 0.0f) {
            KurumaRender.gradientRoundedRect(
                graphics,
                x + inset,
                y + inset,
                innerWidth,
                innerHeight,
                Math.max(0, radius - 1),
                softness,
                fill,
                fill,
                fill,
                fill
            );
        }
    }

    static void text(GuiGraphics graphics, String text, int x, int y, int color, int size) {
        KurumaRender.text(graphics, text, x, y, color, size);
    }

    static boolean fill(
        GuiGraphics graphics,
        int x,
        int y,
        int width,
        int height,
        int color
    ) {
        return KurumaRender.fill(graphics, x, y, width, height, color);
    }

    static void centeredText(
        GuiGraphics graphics,
        String text,
        int centerX,
        int y,
        int color,
        int size
    ) {
        float width = dev.kuruma.render.text.KurumaFonts.width(text, size);
        KurumaRender.text(graphics, text, Math.round(centerX - width / 2.0f), y, color, size);
    }

    static void icon(GuiGraphics graphics, Identifier texture, int x, int y, int size, int color) {
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            texture,
            x,
            y,
            0.0f,
            0.0f,
            size,
            size,
            size,
            size,
            color
        );
    }

    static void icon(
        GuiGraphics graphics,
        Identifier texture,
        int x,
        int y,
        int width,
        int height,
        int textureWidth,
        int textureHeight,
        int color
    ) {
        icon(
            graphics,
            RenderPipelines.GUI_TEXTURED,
            texture,
            x,
            y,
            width,
            height,
            textureWidth,
            textureHeight,
            color
        );
    }

    static void icon(
        GuiGraphics graphics,
        RenderPipeline pipeline,
        Identifier texture,
        int x,
        int y,
        int width,
        int height,
        int textureWidth,
        int textureHeight,
        int color
    ) {
        graphics.blit(
            pipeline,
            texture,
            x,
            y,
            0.0f,
            0.0f,
            width,
            height,
            textureWidth,
            textureHeight,
            color
        );
    }

    static int withAlpha(int argb, float alpha) {
        int value = Math.max(0, Math.min(255, Math.round(((argb >>> 24) & 0xFF) * alpha)));
        return (value << 24) | (argb & 0x00FFFFFF);
    }

    static int replaceAlpha(int argb, int alpha) {
        return ((alpha & 0xFF) << 24) | (argb & 0x00FFFFFF);
    }

    static int mix(int first, int second, float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        int a = Math.round(((first >>> 24) & 0xFF) + (((second >>> 24) & 0xFF) - ((first >>> 24) & 0xFF)) * clamped);
        int r = Math.round(((first >> 16) & 0xFF) + (((second >> 16) & 0xFF) - ((first >> 16) & 0xFF)) * clamped);
        int g = Math.round(((first >> 8) & 0xFF) + (((second >> 8) & 0xFF) - ((first >> 8) & 0xFF)) * clamped);
        int b = Math.round((first & 0xFF) + ((second & 0xFF) - (first & 0xFF)) * clamped);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    static int opaqueMix(int background, int foreground, float progress) {
        return 0xFF000000 | (mix(background, foreground, progress) & 0x00FFFFFF);
    }

    static boolean hovered(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    static String formatNumber(double value) {
        if (Math.abs(value - Math.rint(value)) < 0.0001) {
            return Integer.toString((int) Math.rint(value));
        }
        return Float.toString((float) Math.round(value * 100.0) / 100.0f);
    }
}
