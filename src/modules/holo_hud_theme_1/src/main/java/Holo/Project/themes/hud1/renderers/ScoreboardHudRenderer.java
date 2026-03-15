/**
 * ScoreBoard HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/ScoreBoard.java#drawDraggable):</h2>
 * <pre>
 * Font              Fonts.getSize(16)                  →  Fonts.getSize(16) (INTER_BOLD)
 * Header H          14.0F                              →  HEADER_H = 14f
 * Padding           3                                  →  PADDING = 3
 * Width             max(getStringWidth(text)+pad*2+1, 100) →  1:1
 * ContentH          getStringHeight(text)/2.16F+pad    →  1:1
 * Header center     getX()+(width-headerWidth)/2       →  x+(width-headerWidth)/2
 * Text offset       showHeader ? (int)(14+3) : 3       →  1:1
 * Blur bg           blurShape().render(round=4)        →  ShapeRenderer.drawRoundedRect (MVP)
 * darkenHeader      ColorUtil.getRectDarker(0.9F)      →  BG_DARKER
 * getRect(0.7F)     body/single bg                     →  BG_COLOR
 * </pre>
 *
 * <h2>GAP (MVP-заглушка):</h2>
 * <ul>
 *   <li>Фон: blurShape() → ShapeRenderer.drawRoundedRect (нет Gaussian blur)</li>
 *   <li>Правовыравнивание: setX/setWidth dynamic не поддерживается (TODO HudManager)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.ScoreboardHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class ScoreboardHudRenderer implements HudElementRenderer {

    // ═══════════════════════════════════════════════════════════════════════
    // Layout constants — 1:1 with original drawDraggable()
    // ═══════════════════════════════════════════════════════════════════════

    /** Font size — 1:1: Fonts.getSize(16) → INTER_BOLD. */
    private static final int   FONT_SIZE     = 16;

    /** Header height — 1:1: float headerHeight = 14.0F. */
    private static final float HEADER_H      = 14f;

    /** Padding — 1:1: int padding = 3. */
    private static final int   PADDING       = 3;

    /** Minimum width — 1:1: Math.max(..., 100.0F). */
    private static final float MIN_WIDTH     = 100f;

    /** Height divisor — 1:1: font.getStringHeight(text) / 2.16F. */
    private static final float HEIGHT_DIV    = 2.16f;

    /** Corner radius for header/body backgrounds. */
    private static final float CORNER_RADIUS = 4f;

    // ═══════════════════════════════════════════════════════════════════════
    // Colors
    // ═══════════════════════════════════════════════════════════════════════

    /** Header when darkenHeader=true — 1:1: ColorUtil.getRectDarker(0.9F). */
    private static final int BG_DARKER     = 0xE6111111;

    /** Body / header when darkenHeader=false — 1:1: ColorUtil.getRect(0.7F). */
    private static final int BG_COLOR      = 0xB2000000;

    /** Outline — 1:1: ColorUtil.getOutline(). */
    private static final int OUTLINE_COLOR = 0x30FFFFFF;

    /** Text color — 1:1: ColorUtil.getText(). */
    private static final int TEXT_COLOR    = 0xFFCCCCCC;

    // ═══════════════════════════════════════════════════════════════════════
    // Fallback
    // ═══════════════════════════════════════════════════════════════════════

    private static final ScoreboardHudSettings DEFAULT_SETTINGS = new ScoreboardHudSettings() {
        @Override public boolean showHeader()    { return true; }
        @Override public boolean darkenHeader()  { return true; }
        @Override @NotNull public List<Text> entries()      { return List.of(); }
        @Override @NotNull public Text objectiveName()       { return Text.empty(); }
    };

    private static boolean missingSettingsWarned;
    private static boolean layoutModeWarned;

    // ═══════════════════════════════════════════════════════════════════════
    // HudElementRenderer — identity
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String elementId() {
        return "scoreboard";
    }

    @Override
    @NotNull
    public String displayName() {
        return "ScoreBoard (Theme 1)";
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HudElementRenderer — render
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        if (MinecraftClient.getInstance() == null) return;

        ScoreboardHudSettings settings = resolveSettings();
        List<Text> entries      = settings.entries();
        boolean   showHeader   = settings.showHeader();
        boolean   darkenHeader = settings.darkenHeader();
        boolean   layoutMode   = resolveIsLayoutMode();

        if (entries.isEmpty() && !layoutMode) return;

        FontRenderer font = Fonts.getSize(FONT_SIZE);
        MatrixStack matrices = ctx.getMatrices();

        // 1:1: MutableText text = Text.empty(); entries.forEach(e -> text.append(...).append("\n"))
        MutableText combined = buildCombinedText(entries);

        Text headerText = settings.objectiveName();

        // 1:1: int width = (int)Math.max(font.getStringWidth(text) + padding * 2 + 1.0F, 100.0F)
        float width = Math.max(font.getStringWidth(combined) + PADDING * 2f + 1f, MIN_WIDTH);

        // 1:1: float contentHeight = font.getStringHeight(text) / 2.16F + padding
        float contentH = entries.isEmpty()
                ? HEADER_H   // layout mode placeholder
                : font.getStringHeight(combined) / HEIGHT_DIV + PADDING;

        // Render backgrounds
        if (showHeader) {
            // 1:1: split-container — header top-rounded, body bottom-rounded
            int headerColor = darkenHeader ? BG_DARKER : BG_COLOR;

            ShapeRenderer.drawRoundedRect(
                    matrices, x, y, width, HEADER_H,
                    CORNER_RADIUS, 0f, CORNER_RADIUS, 0f,
                    headerColor);
            ShapeRenderer.drawRoundedRectOutline(
                    matrices, x, y, width, HEADER_H,
                    CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);

            ShapeRenderer.drawRoundedRect(
                    matrices, x, y + HEADER_H, width, contentH,
                    0f, CORNER_RADIUS, 0f, CORNER_RADIUS,
                    BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(
                    matrices, x, y + HEADER_H, width, contentH,
                    CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);

            // 1:1: font.drawText(matrix, mainText, getX()+(width-headerWidth)/2, getY()+padding+1.5F)
            float headerWidth = font.getStringWidth(headerText);
            font.drawText(
                    matrices,
                    headerText,
                    x + (width - headerWidth) / 2f,
                    y + PADDING + 1.5f);

        } else {
            // 1:1: single blurShape with round(4.0F)
            ShapeRenderer.drawRoundedRect(
                    matrices, x, y, width, contentH, CORNER_RADIUS, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(
                    matrices, x, y, width, contentH, CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);
        }

        if (!entries.isEmpty()) {
            // 1:1: int offsetText = showHeader ? (int)(headerHeight + padding) : padding
            float offsetText = showHeader ? HEADER_H + PADDING : PADDING;

            // 1:1: font.drawText(matrix, text, getX() + padding, getY() + offsetText)
            font.drawText(matrices, combined, x + PADDING, y + offsetText);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // Helpers
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Builds a multi-line {@link MutableText} by joining entries with newlines.
     * 1:1 with original: {@code entries.forEach(e -> text.append(e).append("\n"))}.
     */
    @NotNull
    private static MutableText buildCombinedText(@NotNull List<Text> entries) {
        MutableText combined = Text.empty();
        for (Text entry : entries) {
            combined.append(entry).append("\n");
        }
        return combined;
    }

    private static boolean resolveIsLayoutMode() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return false;
            return core.services()
                    .get(HudManagerService.class)
                    .map(HudManagerService::isLayoutMode)
                    .orElseGet(() -> {
                        if (!layoutModeWarned) {
                            layoutModeWarned = true;
                            HoloLogger.warn("ScoreboardHudRenderer: HudManagerService missing — layout placeholder disabled");
                        }
                        return false;
                    });
        } catch (Exception e) {
            if (!layoutModeWarned) {
                layoutModeWarned = true;
                HoloLogger.error("ScoreboardHudRenderer: failed to probe HudManagerService", e);
            }
            return false;
        }
    }

    private static ScoreboardHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_SETTINGS;
            return core.services()
                    .get(ScoreboardHudSettings.class)
                    .orElseGet(() -> {
                        if (!missingSettingsWarned) {
                            missingSettingsWarned = true;
                            HoloLogger.warn("ScoreboardHudRenderer: ScoreboardHudSettings service missing; using defaults");
                        }
                        return DEFAULT_SETTINGS;
                    });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error("ScoreboardHudRenderer: failed to resolve settings", e);
            }
            return DEFAULT_SETTINGS;
        }
    }
}
