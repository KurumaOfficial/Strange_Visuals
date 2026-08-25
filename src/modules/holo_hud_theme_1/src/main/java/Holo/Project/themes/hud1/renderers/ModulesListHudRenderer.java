/**
 * ModulesList HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/ModulesList.java):</h2>
 * <pre>
 * Slide-in animation   — (1 − progress) × 20 px from the nearest screen edge
 * Alpha fade           — animationProgress → 0..255
 * Side line            — 2.5 px accent strip on the outer edge of the container
 * Gradient colours     — interpolated from ACCENT_START → ACCENT_END by lineIndex
 * Text alignment       — right-aligned when x > screenWidth/2, left-aligned otherwise
 * Background           — ShapeRenderer.drawRoundedRect (corner radius 4)
 * Font                 — Fonts.getSize(15, INTER_BOLD)
 * Line height          — 12 px
 * Padding              — 4 px
 * </pre>
 *
 * <h2>Известные отличия от оригинала (GAP):</h2>
 * <ul>
 *   <li>Нет blur-шейдера на фоне (оригинал: blurShape; здесь: ShapeRenderer).</li>
 *   <li>Градиент — линейная интерполяция между двумя акцентными цветами вместо
 *       оригинального ColorUtil.fade(lineIndex, n). TODO: ThemeColorService.</li>
 *   <li>Нет drop-shadow под текстом (оригинал: render.drawStringWithShadow).</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.ModulesListEntry;
import Holo.Project.api.feature.settings.ModulesListHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.util.ColorUtil;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.api.hud.HudManagerService;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class ModulesListHudRenderer implements HudElementRenderer {

    // ───────────────────────────────────────────────────── layout constants ──

    /** Font size matching draggables/ModulesList: Fonts.getSize(15, INTER_BOLD). */
    private static final int   FONT_SIZE      = 15;

    /** Single-row height. Original: 12 px. */
    private static final int   LINE_HEIGHT    = 12;

    /** Horizontal padding inside the container. Original: 4 px. */
    private static final float PADDING        = 4f;

    /** Width of the side-line accent strip. Original: 2.5 px. */
    private static final float SIDE_LINE_W    = 2.5f;

    /** Corner radius for background and side-line shapes. Original: round(3.0F). */
    private static final float CORNER_BG      = 3f;
    private static final float CORNER_LINE    = 1.5f;

    /** Minimum container width (px). */
    private static final float MIN_WIDTH      = 30f;

    /**
     * Maximum X offset (pixels) for the slide-in animation.
     * Original: (1 − animationProgress) × 20 × (rightSide ? 1 : −1)
     */
    private static final float SLIDE_RANGE    = 20f;

    // ────────────────────────────────────────────────────────── colours ──

    /** Background fill — 1:1 {@code ColorUtil.getRect(0.7F)} = 0xB21B1B22. */
    private static final int BG_COLOR         = 0xB21B1B22;

    /** Outline colour — 1:1 {@code ColorUtil.getOutline()} = 0xFF3B3B42. */
    private static final int OUTLINE_COLOR    = 0xFF3B3B42;

    /** Outline thickness — 1:1 {@code thickness(2.0F)}. */
    private static final float OUTLINE_THICKNESS = 2f;

    /** Edge softness — 1:1 {@code softness(1.0F)}. */
    private static final float EDGE_SOFTNESS  = 1f;

    /** Plain text colour — 1:1 {@code ColorUtil.getText()} = 0xFFD4D4D8. */
    private static final int TEXT_COLOR       = 0xFFD4D4D8;

    /** Placeholder text colour (shown in ChatScreen when list is empty). */
    private static final int PLACEHOLDER_COLOR = 0x80FFFFFF;

    /**
     * Fallback accent colour when ThemeColorService is unavailable.
     * 1:1: {@code ColorUtil.getClientColor()} default.
     */
    private static final int ACCENT_FALLBACK  = 0xFFCC55FF;

    // ──────────────────────────────────────────── default settings (fallback) ──

    private static final ModulesListHudSettings DEFAULT_SETTINGS = new ModulesListHudSettings() {
        @Override @NotNull public String sortMode()          { return "Length"; }
        @Override public boolean showBackground()  { return true;  }
        @Override public boolean lowercase()       { return false; }
        @Override public boolean gradientText()    { return true;  }
        @Override public boolean sideLine()        { return true;  }
        @Override public boolean gradientSideLine(){ return true;  }
        @Override @NotNull public List<ModulesListEntry> entries() { return List.of(); }
    };

    /** Rate-limited warning flag — avoids per-frame log spam. */
    private static boolean missingSettingsWarned;
    private static boolean layoutModeWarned;

    // ──────────────────────────────────────────────────── HudElementRenderer ──

    @Override
    @NotNull
    public String elementId() {
        return "modules_list";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Modules List (Theme 1)";
    }

    // ──────────────────────────────────────────────────────────── render ──

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getWindow() == null) return;

        ModulesListHudSettings settings = resolveSettings();

        // Capture an immutable local reference to avoid mid-frame list replacement
        List<ModulesListEntry> entries = settings.entries();

        boolean isPlaceholder = entries.isEmpty() && resolveIsLayoutMode();
        if (entries.isEmpty() && !isPlaceholder) return;

        FontRenderer font        = Fonts.getSize(FONT_SIZE, Fonts.Type.INTER_BOLD);
        int          screenW     = client.getWindow().getScaledWidth();
        boolean      isRightSide = x > screenW / 2;

        // ── Compute layout dimensions ───────────────────────────────────
        float maxNameWidth;
        if (isPlaceholder) {
            String ph = getPlaceholderText();
            maxNameWidth = Math.max(MIN_WIDTH, font.getStringWidth(ph));
        } else {
            maxNameWidth = MIN_WIDTH;
            for (ModulesListEntry e : entries) {
                maxNameWidth = Math.max(maxNameWidth, font.getStringWidth(e.displayName()));
            }
        }

        float sideLineOffset = settings.sideLine() ? SIDE_LINE_W : 0f;
        float totalWidth     = maxNameWidth + PADDING * 2 + sideLineOffset;
        float totalHeight    = isPlaceholder ? LINE_HEIGHT : (float) entries.size() * LINE_HEIGHT;

        MatrixStack matrices = ctx.getMatrices();

        // ── Background ───────────────────────────────────────────────────
        if (settings.showBackground()) {
            ShapeRenderer.drawRoundedRect(matrices, x, y, totalWidth, totalHeight, CORNER_BG, BG_COLOR);            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalWidth, totalHeight, CORNER_BG, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);        }

        // ── Placeholder mode ─────────────────────────────────────────────
        if (isPlaceholder) {
            String ph    = getPlaceholderText();
            float  textX = isRightSide
                ? x + totalWidth - sideLineOffset - PADDING - font.getStringWidth(ph)
                : x + PADDING + sideLineOffset;
            font.drawString(matrices, ph, textX, y + 2, PLACEHOLDER_COLOR);
            return;
        }

        // ── Per-entry rendering ──────────────────────────────────────────
        int totalEntries = entries.size();

        for (ModulesListEntry entry : entries) {
            float progress  = entry.animationProgress();
            float entryY    = y + entry.currentY();
            int   alpha     = Math.min(255, (int)(progress * 255f));

            int lineColor = computeLineColor(settings, entry.lineIndex(), totalEntries);

            // Slide-in offset: text starts offset from final position and converges to 0
            float slideX = (1f - progress) * SLIDE_RANGE * (isRightSide ? 1f : -1f);

            // ── Side line (no slide — anchored to container edge) ─────────
            if (settings.sideLine()) {
                float lineX = (isRightSide ? x + totalWidth - SIDE_LINE_W : x) + slideX;
                ShapeRenderer.drawRoundedRect(
                    matrices,
                    lineX, entryY,
                    SIDE_LINE_W, LINE_HEIGHT,
                    CORNER_LINE,
                    colorWithAlpha(lineColor, alpha)
                );
            }

            // ── Text ──────────────────────────────────────────────────────
            float textWidth = font.getStringWidth(entry.displayName());
            float finalTextX;
            if (isRightSide) {
                // Right-aligned: text ends at (totalWidth − sideLineOffset − PADDING)
                finalTextX = x + totalWidth - sideLineOffset - PADDING - textWidth;
            } else {
                // Left-aligned: text starts at (PADDING + sideLineOffset)
                finalTextX = x + PADDING + sideLineOffset;
            }
            float textX = finalTextX + slideX;

            // 1:1 original: gradientText&&gradientSideLine→lineColor(fade 20); gradientText&&!gradientSideLine→fade(70); !gradientText→getText()
            int textColor;
            if (settings.gradientText()) {
                int gc = settings.gradientSideLine()
                    ? colorWithAlpha(lineColor, alpha)
                    : colorWithAlpha(resolveFadeColor(entry.lineIndex(), 70), alpha);
                textColor = gc;
            } else {
                textColor = colorWithAlpha(TEXT_COLOR, alpha);
            }

            font.drawString(matrices, entry.displayName(), textX, entryY + 4f, textColor);
        }
    }

    // ────────────────────────────────────────────────────────── helpers ──

    /**
     * Resolves the current {@link ModulesListHudSettings} from the service registry.
     * Falls back to {@link #DEFAULT_SETTINGS} if the feature has not registered yet.
     */
    private static boolean resolveIsLayoutMode() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return false;
            return core.services().get(HudManagerService.class).map(HudManagerService::isLayoutMode).orElseGet(() -> {
                if (!layoutModeWarned) {
                    layoutModeWarned = true;
                    HoloLogger.warn("ModulesListHudRenderer: HudManagerService is missing; layout placeholder is disabled");
                }
                return false;
            });
        } catch (Exception e) {
            if (!layoutModeWarned) {
                layoutModeWarned = true;
                HoloLogger.error("ModulesListHudRenderer: failed to probe HudManagerService layout mode", e);
            }
            return false;
        }
    }

    private static ModulesListHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_SETTINGS;
            return core.services().get(ModulesListHudSettings.class).orElseGet(() -> {
                if (!missingSettingsWarned) {
                    missingSettingsWarned = true;
                    HoloLogger.warn("ModulesListHudRenderer: ModulesListHudSettings service is missing; using defaults");
                }
                return DEFAULT_SETTINGS;
            });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error("ModulesListHudRenderer: failed to resolve ModulesListHudSettings; using defaults", e);
            }
            return DEFAULT_SETTINGS;
        }
    }

    /**
     * 1:1 оригинал: {@code ColorUtil.fade(lineIndex, 20)} для gradientSideLine,
     * {@code ColorUtil.getClientColor()} (solid) иначе.
     */
    private static int computeLineColor(
            @NotNull ModulesListHudSettings settings,
            int lineIndex,
            @SuppressWarnings("unused") int totalEntries) {

        if (settings.gradientSideLine()) {
            return resolveFadeColor(lineIndex, 20);
        }
        return resolveAccentSolid();
    }

    /**
     * Returns the placeholder label shown when the list is empty but ChatScreen is open.
     * Mirrors the original's "Modules List" fallback label.
     */
    private static String getPlaceholderText() {
        return "No active modules";
    }

    /**
     * Replaces the alpha component of an ARGB colour with the supplied value.
     *
     * @param color ARGB base colour
     * @param alpha new alpha (0–255)
     * @return colour with updated alpha
     */
    private static int colorWithAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }

    // ────────────────────────────────────────────── ThemeColorService helpers ──

    private static ThemeColorService resolveThemeColorService() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return null;
            return core.services().get(ThemeColorService.class).orElse(null);
        } catch (Exception ignored) {
            return null;
        }
    }

    /**
     * 1:1 {@code ColorUtil.getClientColor()} — solid accent from ThemeColorService.
     */
    private static int resolveAccentSolid() {
        ThemeColorService svc = resolveThemeColorService();
        if (svc == null) return ACCENT_FALLBACK;
        try {
            return svc.getClientColor(ThemeType.HUD, "theme1");
        } catch (Exception ignored) {
            return ACCENT_FALLBACK;
        }
    }

    /**
     * 1:1 {@code ColorUtil.fade(int index, int indexMultiplier)}:
     * time-based oscillating accent with per-line stagger.
     *
     * <pre>
     *   angle = (currentTimeMs / 8 + lineIndex * indexMultiplier) % 360
     *   angle = angle ≥ 180 ? 360 − angle : angle   // bounce
     *   return overCol(brighter, darker, angle / 180)
     * </pre>
     */
    private static int resolveFadeColor(int lineIndex, int indexMultiplier) {
        int base     = resolveAccentSolid();
        int brighter = javaColorBrighter(base);
        int darker   = javaColorDarker(base);
        int angle    = (int)((System.currentTimeMillis() / 8L + (long)lineIndex * indexMultiplier) % 360L);
        if (angle >= 180) angle = 360 - angle;
        return ColorUtil.overCol(brighter, darker, angle / 180.0f);
    }

    /**
     * 1:1 {@code java.awt.Color.brighter()} — divides each component by 0.7.
     */
    private static int javaColorBrighter(int color) {
        final float FACTOR = 0.7f;
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8)  & 0xFF;
        int b =  color        & 0xFF;
        int i = (int)(1.0 / (1.0 - FACTOR));
        if (r == 0 && g == 0 && b == 0) {
            return 0xFF000000 | (i << 16) | (i << 8) | i;
        }
        if (r > 0 && r < i) r = i;
        if (g > 0 && g < i) g = i;
        if (b > 0 && b < i) b = i;
        return 0xFF000000
            | (Math.min((int)(r / FACTOR), 255) << 16)
            | (Math.min((int)(g / FACTOR), 255) << 8)
            |  Math.min((int)(b / FACTOR), 255);
    }

    /**
     * 1:1 {@code java.awt.Color.darker()} — multiplies each component by 0.7.
     */
    private static int javaColorDarker(int color) {
        final float FACTOR = 0.7f;
        return 0xFF000000
            | ((int)((color >> 16 & 0xFF) * FACTOR) << 16)
            | ((int)((color >> 8  & 0xFF) * FACTOR) << 8)
            |  (int)((color       & 0xFF) * FACTOR);
    }
}
