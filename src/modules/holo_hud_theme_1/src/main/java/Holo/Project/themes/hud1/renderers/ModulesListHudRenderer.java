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
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.api.util.HoloLogger;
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

    /** Corner radius for background and side-line shapes. */
    private static final float CORNER_BG      = 4f;
    private static final float CORNER_LINE    = 1.5f;

    /** Minimum container width (px). */
    private static final float MIN_WIDTH      = 30f;

    /**
     * Maximum X offset (pixels) for the slide-in animation.
     * Original: (1 − animationProgress) × 20 × (rightSide ? 1 : −1)
     */
    private static final float SLIDE_RANGE    = 20f;

    // ────────────────────────────────────────────────────────── colours ──

    /** Background fill — 70 % opaque black. Same as other Theme-1 renderers. */
    private static final int BG_COLOR         = 0xB2000000;

    /** Plain text colour when gradientText = false. */
    private static final int TEXT_COLOR       = 0xFFCCCCCC;

    /** Placeholder text colour (shown in ChatScreen when list is empty). */
    private static final int PLACEHOLDER_COLOR = 0x80FFFFFF;

    /**
     * Accent gradient start and end colours.
     * TODO: replace with ThemeColorService.getClientColorFade() when F025 is done.
     * Original: ColorUtil.fade(lineIndex, n) cycles through the client accent hue.
     */
    private static final int ACCENT_START     = 0xFFCC55FF; // purple
    private static final int ACCENT_END       = 0xFF55AAFF; // blue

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
            ShapeRenderer.drawRoundedRect(matrices, x, y, totalWidth, totalHeight, CORNER_BG, BG_COLOR);
        }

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
                float lineX = isRightSide ? x + totalWidth - SIDE_LINE_W : x;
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

            int textColor = settings.gradientText()
                ? colorWithAlpha(lineColor, alpha)
                : colorWithAlpha(TEXT_COLOR, alpha);

            font.drawString(matrices, entry.displayName(), textX, entryY + 2, textColor);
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
     * Computes the accent colour for a given entry.
     *
     * <p>When {@code gradientSideLine = true}: interpolates between
     * {@link #ACCENT_START} and {@link #ACCENT_END} across all visible entries.<br>
     * When {@code gradientSideLine = false}: returns {@link #ACCENT_START} for all.
     */
    private static int computeLineColor(
            @NotNull ModulesListHudSettings settings,
            int lineIndex,
            int totalEntries) {

        if (settings.gradientSideLine() && totalEntries > 1) {
            float t = (float) lineIndex / (totalEntries - 1);
            return interpolateColor(ACCENT_START, ACCENT_END, t);
        }
        return ACCENT_START;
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

    /**
     * Linear interpolation between two ARGB colours.
     *
     * @param from  start colour
     * @param to    end colour
     * @param t     progress in range 0..1
     * @return interpolated ARGB colour
     */
    private static int interpolateColor(int from, int to, float t) {
        int aF = (from >> 24) & 0xFF, rF = (from >> 16) & 0xFF,
            gF = (from >>  8) & 0xFF, bF =  from        & 0xFF;
        int aT = (to   >> 24) & 0xFF, rT = (to   >> 16) & 0xFF,
            gT = (to   >>  8) & 0xFF, bT =  to          & 0xFF;
        int a = aF + (int)((aT - aF) * t);
        int r = rF + (int)((rT - rF) * t);
        int g = gF + (int)((gT - gF) * t);
        int b = bF + (int)((bT - bF) * t);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
