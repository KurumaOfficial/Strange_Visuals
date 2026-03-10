package Holo.Project.hooks.render;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public final class HoloLoadingScreenRenderer {

    private static final int HOLO_BG = 0xFF0A0E14;
    private static final int HOLO_ACCENT = 0xFF00D4FF;
    private static final int HOLO_TEXT = 0xFFB0B8C0;
    private static final int HOLO_TEXT_DIM = 0xFF707880;

    private HoloLoadingScreenRenderer() {
        throw new AssertionError("No instances");
    }

    public static void renderConnectScreen(
        @NotNull DrawContext context,
        @NotNull TextRenderer textRenderer,
        int width,
        int height,
        @NotNull String statusText,
        @NotNull String cancelHint
    ) {
        context.fill(0, 0, width, height, HOLO_BG);

        int centerX = width / 2;
        int centerY = height / 2;

        renderServerIcon(context, centerX, centerY - 40);

        int textWidth = textRenderer.getWidth(statusText);
        context.drawText(textRenderer, statusText, centerX - textWidth / 2, centerY + 10, HOLO_TEXT, true);

        long time = System.currentTimeMillis();
        int dots = (int) ((time / 500) % 4);
        String dotsStr = ".".repeat(dots);
        int dotsWidth = textRenderer.getWidth(dotsStr);
        context.drawText(textRenderer, dotsStr, centerX - dotsWidth / 2, centerY + 25, HOLO_ACCENT, true);

        int hintWidth = textRenderer.getWidth(cancelHint);
        context.drawText(textRenderer, cancelHint, centerX - hintWidth / 2, height - 30, HOLO_TEXT_DIM, true);
    }

    public static void renderTerrainLoading(
        @NotNull DrawContext context,
        @NotNull TextRenderer textRenderer,
        int width,
        int height,
        @NotNull String loadingText
    ) {
        context.fill(0, 0, width, height, HOLO_BG);

        int centerX = width / 2;
        int centerY = height / 2;
        long time = System.currentTimeMillis();
        int dotCount = 8;
        int radius = 20;

        for (int i = 0; i < dotCount; i++) {
            double angle = (time / 100.0 + i * (360.0 / dotCount)) * Math.PI / 180.0;
            int dotX = centerX + (int) (Math.cos(angle) * radius);
            int dotY = centerY - 20 + (int) (Math.sin(angle) * radius);
            float alpha = 0.3f + 0.7f * ((float) i / dotCount);
            int color = withAlpha(HOLO_ACCENT, alpha);
            context.fill(dotX - 2, dotY - 2, dotX + 2, dotY + 2, color);
        }

        int textWidth = textRenderer.getWidth(loadingText);
        context.drawText(textRenderer, loadingText, centerX - textWidth / 2, centerY + 20, HOLO_TEXT, true);
    }

    private static void renderServerIcon(@NotNull DrawContext context, int x, int y) {
        int size = 24;
        context.fill(x - size / 2, y - size / 2, x + size / 2, y + size / 2 - 4, HOLO_ACCENT);
        context.fill(x - size / 2 + 2, y - size / 2 + 2, x + size / 2 - 2, y + size / 2 - 6, HOLO_BG);
        context.fill(x - 4, y + size / 2 - 4, x + 4, y + size / 2, HOLO_ACCENT);
        context.fill(x - 8, y + size / 2, x + 8, y + size / 2 + 3, HOLO_ACCENT);
    }

    private static int withAlpha(int color, float alpha) {
        int a = (int) (alpha * 255) & 0xFF;
        return (a << 24) | (color & 0x00FFFFFF);
    }
}
