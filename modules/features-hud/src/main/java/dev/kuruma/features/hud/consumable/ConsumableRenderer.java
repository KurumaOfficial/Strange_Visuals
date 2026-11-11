package dev.kuruma.features.hud.consumable;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Consumable renderer.
 *
 * <p>Draws the selected item types with live counts. {@code Line} fills one row, {@code Column} one
 * column and {@code Table} uses a square-ish grid. Item cells are {@code 16 × scale + 2} px with a
 * 3 px padding, and the optional background is a radius-4 panel at 70% fill.</p>
 */
final class ConsumableRenderer {
    static final float PADDING = 3.0f;
    static final float BASE_ITEM_SIZE = 16.0f;
    static final int DEFAULT_WIDTH = 140;
    static final int DEFAULT_HEIGHT = 80;

    private final ConsumableSettings settings;
    private final ConsumableState state;
    private final ThemeService theme;

    ConsumableRenderer(ConsumableSettings settings, ConsumableState state, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.state = Objects.requireNonNull(state, "state");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    static float itemSize(float scale) {
        return BASE_ITEM_SIZE * scale + 2.0f;
    }

    static int columns(ConsumableLayout layout, int count) {
        return switch (layout) {
            case LINE -> count;
            case COLUMN -> 1;
            case TABLE -> (int) Math.ceil(Math.sqrt(count));
        };
    }

    static int rows(ConsumableLayout layout, int count) {
        int columns = columns(layout, count);
        return switch (layout) {
            case LINE -> 1;
            case COLUMN -> count;
            case TABLE -> (int) Math.ceil(count / (double) columns);
        };
    }

    static float panelWidth(ConsumableLayout layout, int count, float itemSize) {
        return columns(layout, count) * itemSize + PADDING * 2.0f;
    }

    static float panelHeight(ConsumableLayout layout, int count, float itemSize) {
        return rows(layout, count) * itemSize + PADDING * 2.0f;
    }

    void reset() {
        state.reset();
    }

    void render(GuiGraphics graphics, int x, int y) {
        List<ConsumableState.Entry> entries = state.entries();
        if (entries.isEmpty()) {
            return;
        }
        ConsumableLayout layout = settings.layout();
        float scale = settings.scale();
        float itemSize = itemSize(scale);
        int count = entries.size();
        int columns = columns(layout, count);
        float width = panelWidth(layout, count, itemSize);
        float height = panelHeight(layout, count, itemSize);

        if (settings.showBackground()) {
            ThemePalette palette = theme.palette();
            int fill = HudPaint.multiplyAlpha(palette.rectColor(), 0.7f);
            KurumaRender.gradientRoundedRect(
                graphics,
                x,
                y,
                width,
                height,
                4,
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
                4,
                1.0f,
                palette.outlineColor()
            );
        }

        Minecraft minecraft = Minecraft.getInstance();
        for (int i = 0; i < count; i++) {
            int row = i / columns;
            int column = i % columns;
            graphics.pose().pushMatrix();
            graphics.pose().translate(
                x + PADDING + column * itemSize,
                y + PADDING + row * itemSize
            );
            graphics.pose().scale(scale, scale);
            graphics.renderItem(entries.get(i).stack(), 0, 0);
            if (settings.showCount()) {
                graphics.renderItemDecorations(
                    minecraft.font,
                    entries.get(i).stack(),
                    0,
                    0
                );
            }
            graphics.pose().popMatrix();
        }
    }
}
