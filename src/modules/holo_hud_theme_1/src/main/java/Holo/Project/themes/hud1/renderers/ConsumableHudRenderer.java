/**
 * Consumable HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/Consumable.java):</h2>
 * <pre>
 * Line layout   — все иконки в одной горизонтальной полосе
 * Column layout — каждая иконка в отдельной строке (вертикально)
 * Table layout  — квадратная сетка ceil(sqrt(n)) колонок
 * scale         — масштабирование через MatrixStack.scale()
 * showCount     — drawStackOverlay для числового бейджа
 * showBackground — полупрозрачный фоновый прямоугольник
 * </pre>
 *
 * <h2>⚠️ MVP-заглушка (HUD не соответствует оригиналу):</h2>
 * <ul>
 *   <li>Фон: {@code ShapeRenderer.drawRoundedRect} — плоский, без blur</li>
 *   <li>Нет заголовка (оригинал его тоже не имеет — ОК)</li>
 *   <li>Нет аутлайна у выбранных предметов</li>
 *   <li>Нет анимаций появления/исчезновения предметов</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.ConsumableEntry;
import Holo.Project.api.feature.settings.ConsumableHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.util.ShapeRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class ConsumableHudRenderer implements HudElementRenderer {

    // ──────────────────────────────────────────────────── colors ──

    private static final int   BG_COLOR          = 0xB21B1B22;  // DarkPalette getRect(0.7F)
    private static final int   OUTLINE_COLOR     = 0xFF3B3B42;  // DarkPalette getOutline()
    private static final float OUTLINE_THICKNESS = 2f;
    private static final float EDGE_SOFTNESS     = 1f;

    // ──────────────────────────────────────────────────── layout ──

    private static final float PADDING      = 3f;
    private static final int   CORNER_R     = 4;
    private static final int   ITEM_SIZE_BASE = 16;

    // ──────────────────────────────────────── DEFAULT_SETTINGS fallback ──

    private static final ConsumableHudSettings DEFAULT_SETTINGS = new ConsumableHudSettings() {
        @Override @NotNull public String layout()         { return "Line"; }
        @Override public boolean          showCount()      { return true; }
        @Override public float            scale()          { return 1.0f; }
        @Override public boolean          showBackground() { return true; }
        @Override @NotNull public List<ConsumableEntry> entries() { return List.of(); }
    };

    private static boolean missingSettingsWarned;

    // ──────────────────────────────────────────────── HudElementRenderer ──

    @Override
    @NotNull
    public String elementId() { return "consumable"; }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        ConsumableHudSettings settings = resolveSettings();
        List<ConsumableEntry> entries  = settings.entries();

        if (entries.isEmpty()) return;

        float   scale          = settings.scale();
        boolean showCount      = settings.showCount();
        boolean showBackground = settings.showBackground();
        String  layout         = settings.layout();

        // ── Compute grid dimensions ────────────────────────────────────────
        float itemSize = ITEM_SIZE_BASE * scale + 2f;
        int   n        = entries.size();

        int   cols, rows;
        float totalW, totalH;

        switch (layout) {
            case "Column" -> {
                cols   = 1;
                rows   = n;
                totalW = itemSize + PADDING * 2f;
                totalH = n * itemSize + PADDING * 2f;
            }
            case "Table" -> {
                cols   = (int) Math.ceil(Math.sqrt(n));
                rows   = (int) Math.ceil((double) n / cols);
                totalW = cols * itemSize + PADDING * 2f;
                totalH = rows * itemSize + PADDING * 2f;
            }
            default -> {  // "Line"
                cols   = n;
                rows   = 1;
                totalW = n * itemSize + PADDING * 2f;
                totalH = itemSize + PADDING * 2f;
            }
        }

        MatrixStack matrices = ctx.getMatrices();

        // ── Background ─────────────────────────────────────────────────────
        if (showBackground) {
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalW, totalH, CORNER_R,
                    OUTLINE_THICKNESS, EDGE_SOFTNESS, BG_COLOR, OUTLINE_COLOR);
        }

        // ── Items ──────────────────────────────────────────────────────────
        MinecraftClient client  = MinecraftClient.getInstance();
        float           startX  = x + PADDING;
        float           startY  = y + PADDING;

        for (int i = 0; i < entries.size(); i++) {
            ConsumableEntry entry = entries.get(i);

            int row, col;
            switch (layout) {
                case "Column" -> { row = i;       col = 0;       }
                case "Table"  -> { row = i / cols; col = i % cols; }
                default       -> { row = 0;       col = i;       }  // "Line"
            }

            float ix = startX + col * itemSize;
            float iy = startY + row * itemSize;

            // Оригинал: matrix.translate(x+1, y+1, 0) → matrix.scale(scale, scale, 1)
            matrices.push();
            matrices.translate(ix, iy, 0f);
            matrices.scale(scale, scale, 1f);
            ctx.drawItem(entry.stack(), 0, 0);
            if (showCount) {
                ctx.drawStackOverlay(client.textRenderer, entry.stack(), 0, 0);
            }
            matrices.pop();
        }
    }

    // ──────────────────────────────────────── settings resolution ──

    @NotNull
    private static ConsumableHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_SETTINGS;
            return core.services().get(ConsumableHudSettings.class).orElseGet(() -> {
                if (!missingSettingsWarned) {
                    missingSettingsWarned = true;
                    HoloLogger.warn("ConsumableHudRenderer: ConsumableHudSettings service is missing; using defaults");
                }
                return DEFAULT_SETTINGS;
            });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error("ConsumableHudRenderer: failed to resolve ConsumableHudSettings; using defaults", e);
            }
            return DEFAULT_SETTINGS;
        }
    }
}
