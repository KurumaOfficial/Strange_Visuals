/**
 * Boss Bars HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/BossBars.java#drawDraggable):</h2>
 * <pre>
 * centerX   getWindow().getScaledWidth() / 2     →  ctx.getScaledWindowWidth() / 2
 * Y_START   float y = 10.0F                      →  Y_START = 10f (local, not HudManager y)
 * BAR_W     float width = 156.0F                 →  BAR_W = 156f
 * BAR_H     float height = 3.5F                  →  BAR_H = 3.5f
 * Y_STEP    y += 22.0F                            →  Y_STEP = 22f
 * Font      Fonts.getSize(18)                    →  Fonts.getSize(18) (INTER_BOLD)
 * Bar Y     y + 10.0F                            →  textY + 10f
 *
 * BG        ColorUtil.getRect(0.8F), round=1.75F →  0xCC000000, round=1.75F
 * Tint      ColorUtil.multAlpha(color, 0.2F)     →  withAlpha(color, 0.2F)
 * Fill      ColorUtil.multAlpha(color, 0.8F)     →  withAlpha(color, 0.8F)
 *
 * Rounds    percent != 1.0F → Vector4f(0,0,h/2,h/2)   →  topRight=0,bottomRight=0,topLeft=halfH,bottomLeft=halfH
 *           percent == 1.0F → Vector4f(h/2)            →  uniform halfH (all corners)
 *
 * Label     font.drawText(name, getX() - nameWidth/2, y) →  font.drawText(name, centerX - nameW/2, textY)
 * </pre>
 *
 * <h2>Отличие от оригинала:</h2>
 * <ul>
 *   <li>Данные поступают через {@link BossBarHudSettings#entries()} вместо прямого
 *       доступа к {@code BossBarHud.bossBars} — синхронизация через mixin + service.</li>
 *   <li>canDrag=false, позиция всегда center/top — HudManager x/y игнорируются.</li>
 * </ul>
 *
 * <h2>GAP (расхождения):</h2>
 * <ul>
 *   <li>Нет — логика рендеринга 1:1 с оригиналом.</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.BossBarEntry;
import Holo.Project.api.feature.settings.BossBarHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class BossBarsHudRenderer implements HudElementRenderer {

    // ═══════════════════════════════════════════════════════════════════════
    // Layout constants — 1:1 with original drawDraggable()
    // ═══════════════════════════════════════════════════════════════════════

    /** Font size — 1:1: Fonts.getSize(18) → INTER_BOLD. */
    private static final int   FONT_SIZE = 18;

    /**
     * Y start — 1:1: float y = 10.0F.
     * Boss bars always anchor to the top of the screen.
     * HudManager y-parameter is intentionally ignored (same as original).
     */
    private static final float Y_START   = 10f;

    /** Bar width — 1:1: float width = 156.0F. */
    private static final float BAR_W     = 156f;

    /** Bar height — 1:1: float height = 3.5F. */
    private static final float BAR_H     = 3.5f;

    /** Corner radius — half of BAR_H (= 1.75F). */
    private static final float ROUND     = BAR_H / 2f;

    /** Y step per bar — 1:1: y += 22.0F. */
    private static final float Y_STEP    = 22f;

    /** Vertical offset from label to bar — 1:1: y + 10.0F. */
    private static final float BAR_OFFSET = 10f;

    // ═══════════════════════════════════════════════════════════════════════
    // Colors
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Background — 1:1: ColorUtil.getRect(0.8F) → rectColor with alpha 0.8.
     * rectColor() ≈ 0x000000 (dark theme), alpha 0.8 × 255 = 204 = 0xCC.
     */
    private static final int BG_COLOR = 0xCC000000;

    // ═══════════════════════════════════════════════════════════════════════
    // State
    // ═══════════════════════════════════════════════════════════════════════

    /** Rate-limited warning flag — logged once per session. */
    private static boolean missingSettingsWarned;

    // ═══════════════════════════════════════════════════════════════════════
    // HudElementRenderer — identity
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String elementId() {
        return "boss_bars";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Boss Bars (Theme 1)";
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HudElementRenderer — render
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Renders all active boss bars.
     *
     * <p>Position is always screen-center-top (1:1 with original).
     * Parameters {@code x} and {@code y} from HudManager are intentionally ignored
     * because the original always called {@code setX(screenWidth/2)} inside
     * {@code drawDraggable()} and used a fixed {@code y = 10f}.</p>
     */
    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        BossBarHudSettings settings = resolveSettings();
        if (settings == null) return;

        List<BossBarEntry> entries = settings.entries();
        if (entries.isEmpty()) return;

        MatrixStack matrices = ctx.getMatrices();
        FontRenderer  font   = Fonts.getSize(FONT_SIZE);

        // 1:1: this.setX(screenWidth / 2) — always center
        float centerX = ctx.getScaledWindowWidth() / 2f;

        // 1:1: float y = 10.0F — fixed Y start, HudManager position ignored
        float textY = Y_START;

        for (BossBarEntry entry : entries) {
            float percent = entry.percent();
            int   color   = entry.argbColor();
            float barX    = centerX - BAR_W / 2f;
            float barY    = textY + BAR_OFFSET;   // 1:1: y + 10.0F

            // ── Background ──────────────────────────────────────────────
            // 1:1: rectangle().render(ShapeProperties.create(..., y+10, w, h)
            //          .color(ColorUtil.getRect(0.8F)).round(1.75F).build())
            ShapeRenderer.drawRoundedRect(matrices, barX, barY, BAR_W, BAR_H, ROUND, BG_COLOR);

            // ── Tint (colored overlay at 20% opacity) ───────────────────
            // 1:1: .color(ColorUtil.multAlpha(color, 0.2F)).round(1.75F)
            ShapeRenderer.drawRoundedRect(matrices, barX, barY, BAR_W, BAR_H, ROUND, withAlpha(color, 0.2f));

            // ── Fill (colored progress bar at 80% opacity) ───────────────
            // 1:1: .color(ColorUtil.multAlpha(color, 0.8F)).round(rounds)
            // rounds: percent != 1.0F → Vector4f(0,0,h/2,h/2) else Vector4f(h/2)
            // ShapeRenderer(topRight, bottomRight, topLeft, bottomLeft):
            //   incomplete: topRight=0, bottomRight=0, topLeft=ROUND, bottomLeft=ROUND
            //   full:       all corners = ROUND
            float fillW = BAR_W * percent;
            int   fillColor = withAlpha(color, 0.8f);
            if (percent != 1.0f) {
                ShapeRenderer.drawRoundedRect(
                    matrices, barX, barY, fillW, BAR_H,
                    0f, 0f, ROUND, ROUND,  // topRight, bottomRight, topLeft, bottomLeft
                    fillColor);
            } else {
                ShapeRenderer.drawRoundedRect(matrices, barX, barY, fillW, BAR_H, ROUND, fillColor);
            }

            // ── Name label ───────────────────────────────────────────────
            // 1:1: font.drawText(matrix, name, (int)(getX() - nameWidth/2), y)
            float nameWidth = font.getStringWidth(entry.name());
            font.drawText(matrices, entry.name(), centerX - nameWidth / 2f, textY);

            // 1:1: y += 22.0F
            textY += Y_STEP;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // Helpers
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Multiplies the alpha channel of an ARGB color by {@code alpha}.
     *
     * <p>1:1 with {@code ColorUtil.multAlpha(int color, float alpha)} from original.</p>
     *
     * @param argb  ARGB color (e.g. {@code 0xFFRRGGBB})
     * @param alpha multiplier in [0.0, 1.0]
     * @return color with new alpha, same RGB
     */
    private static int withAlpha(int argb, float alpha) {
        int a = Math.round(((argb >>> 24) & 0xFF) * alpha);
        return (Math.min(255, Math.max(0, a)) << 24) | (argb & 0x00FFFFFF);
    }

    /**
     * Resolves {@link BossBarHudSettings} from ServiceRegistry.
     *
     * @return settings or {@code null} if not yet registered (pre-init)
     */
    @Nullable
    private BossBarHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return null;
            return core.services()
                .get(BossBarHudSettings.class)
                .orElseGet(() -> {
                    if (!missingSettingsWarned) {
                        missingSettingsWarned = true;
                        HoloLogger.warn("BossBarsHudRenderer: BossBarHudSettings service missing — boss bars not rendered");
                    }
                    return null;
                });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error("BossBarsHudRenderer: failed to resolve settings", e);
            }
            return null;
        }
    }
}
