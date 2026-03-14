/**
 * HotKeys HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/HotKeys.java):</h2>
 * <pre>
 * Header strip    — "HotKeys" title (font 15 INTER_DEFAULT) + keys icon (HudTextures.KEYS)
 * Entries         — name (bold when active in "All" mode) + " - " + bind (13pt)
 * Active mode     — entry height animated by animationProgress (alpha fade in RECODE vs scale in original)
 * All mode        — all entries at full height; active entries use bold font
 * Background      — ShapeRenderer rounded rect (header + body separate if header shown)
 * X offset        — text starts at x + 6 (entries), x + 5 (header title)
 * </pre>
 *
 * <h2>Известные отличия от оригинала (GAP):</h2>
 * <ul>
 *   <li>Нет blur-шейдера на фоне (оригинал: blurShape; RECODE: ShapeRenderer).</li>
 *   <li>Нет header icon «keys.png» (зависит от F021 Icons).</li>
 *   <li>Alpha fade вместо scale animation (оригинал: MathUtil.scale в "Active" mode).</li>
 *   <li>Нет ColorUtil.getRect/getRectDarker — фиксированные BG_COLOR / BG_DARKER.</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.HotKeysEntry;
import Holo.Project.api.feature.settings.HotKeysHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.themes.hud1.resources.HudTextures;
import Holo.Project.api.hud.HudManagerService;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class HotKeysHudRenderer implements HudElementRenderer {

    // ─────────────────────────────────────────────────── layout ──

    /** Header strip height in pixels. Original: 16. */
    private static final float HEADER_H       = 16f;

    /** Size of the header icon (keys.png) in pixels. 1:1 with original. */
    private static final int HEADER_ICON_SIZE = 8;

    /** Right padding for header icon from the element's right edge. */
    private static final int ICON_RIGHT_PAD   = 4;

    /** Single entry row height. Original: 11. */
    private static final float LINE_H         = 11f;

    /** Body top-padding — Y start offset for the first entry below the header. Original: 7. */
    private static final float BODY_PADDING_Y = 7f;

    /** Text X offset for entries. Original: getX() + 6. */
    private static final float ENTRY_X_OFFSET = 6f;

    /** Text X offset for the header title. Original: getX() + padding (5). */
    private static final float HEADER_X_OFFSET = 5f;

    /** Background corner radius. */
    private static final float CORNER_RADIUS  = 4f;

    /** Minimum element width. Original: 80. */
    private static final float MIN_WIDTH      = 80f;

    /** Extra width added to max text measurement. Original: + 15f. */
    private static final float ENTRY_EXTRA_W  = 15f;

    // ─────────────────────────────────────────────────── colours ──

    /** Main background fill — 70 % opaque black (same as PotionsHudRenderer). */
    private static final int BG_COLOR        = 0xB2000000;

    /**
     * Darker background for header when {@code darkenHeader = true}.
     * Original: {@code ColorUtil.getRectDarker(0.9F)} ≈ 90 % opaque very dark.
     */
    private static final int BG_DARKER       = 0xE6111111;

    /** Outline colour for rounded borders. */
    private static final int OUTLINE_COLOR   = 0x30FFFFFF;

    /** Default entry text colour. */
    private static final int TEXT_COLOR      = 0xFFCCCCCC;

    /** Placeholder label colour shown when list is empty in ChatScreen. */
    private static final int PLACEHOLDER_CLR = 0x80FFFFFF;

    // ─────────────────────────────────────────── fallback settings ──

    private static final HotKeysHudSettings DEFAULT_SETTINGS = new HotKeysHudSettings() {
        @Override @NotNull public String mode()    { return "All"; }
        @Override public boolean showHeader()      { return true;  }
        @Override public boolean darkenHeader()    { return true;  }
        @Override @NotNull public List<HotKeysEntry> entries() { return List.of(); }
    };

    private static boolean missingSettingsWarned;
    private static boolean layoutModeWarned;

    // ─────────────────────────────────────────── HudElementRenderer ──

    @Override @NotNull public String elementId()  { return "hot_keys"; }
    @Override @NotNull public String displayName() { return "HotKeys (Theme 1)"; }

    // ────────────────────────────────────────────────── render ──

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;

        HotKeysHudSettings settings = resolveSettings();
        List<HotKeysEntry> entries  = settings.entries();
        String mode       = settings.mode();
        boolean showH     = settings.showHeader();
        boolean darkenH   = settings.darkenHeader();

        boolean isPlaceholder = entries.isEmpty() && resolveIsLayoutMode();
        if (entries.isEmpty() && !isPlaceholder) return;

        FontRenderer fontHeader = Fonts.getSize(15,  Fonts.Type.INTER_DEFAULT);
        FontRenderer fontNormal = Fonts.getSize(13,  Fonts.Type.INTER_DEFAULT);
        FontRenderer fontBold   = Fonts.getSize(13,  Fonts.Type.INTER_BOLD);

        MatrixStack matrices = ctx.getMatrices();

        // ── Compute total width ─────────────────────────────────────────
        float totalW = MIN_WIDTH;
        for (HotKeysEntry e : entries) {
            boolean bold = mode.equals("All") && e.isActive();
            float w = (bold ? fontBold : fontNormal).getStringWidth(e.displayName() + " - " + e.bindText()) + ENTRY_EXTRA_W;
            totalW = Math.max(totalW, w);
        }
        if (isPlaceholder) {
            totalW = Math.max(totalW, fontNormal.getStringWidth("HotKeys") + ENTRY_EXTRA_W);
        }

        // ── Compute animated body height ────────────────────────────────
        float bodyH = BODY_PADDING_Y;
        if (isPlaceholder) {
            bodyH += LINE_H;
        } else {
            for (HotKeysEntry e : entries) {
                bodyH += mode.equals("Active") ? e.animationProgress() * LINE_H : LINE_H;
            }
        }

        // ── Background ───────────────────────────────────────────────────
        if (showH) {
            int headerColor = darkenH ? BG_DARKER : BG_COLOR;
            // Header — top corners rounded
            ShapeRenderer.drawRoundedRect(matrices, x, y, totalW, HEADER_H, CORNER_RADIUS, headerColor);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalW, HEADER_H, CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);
            // Body — bottom corners rounded
            ShapeRenderer.drawRoundedRect(matrices, x, y + HEADER_H, totalW, bodyH, CORNER_RADIUS, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y + HEADER_H, totalW, bodyH, CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);
        } else {
            ShapeRenderer.drawRoundedRect(matrices, x, y, totalW, bodyH, CORNER_RADIUS, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalW, bodyH, CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);
        }

        // ── Header title ────────────────────────────────────────────────
        if (showH) {
            // Original: font.drawString(matrix, this.getName(), x + padding, y + 6.5F, text)
            fontHeader.drawString(matrices, "HotKeys", x + HEADER_X_OFFSET, y + 4.5f, TEXT_COLOR);
            // Draw keys.png icon right-aligned in the header
            int iconX = (int)(x + totalW - HEADER_ICON_SIZE - ICON_RIGHT_PAD);
            int iconY = (int)(y + (HEADER_H - HEADER_ICON_SIZE) / 2f);
            HudTextures.drawIcon(ctx, HudTextures.KEYS, iconX, iconY, HEADER_ICON_SIZE, TEXT_COLOR);
        }

        // ── Entry rows ──────────────────────────────────────────────────
        // offsetY mirrors original: showHeader ? (headerHeight + 7) : 7
        float offsetY = showH ? HEADER_H + BODY_PADDING_Y : BODY_PADDING_Y;

        if (isPlaceholder) {
            fontNormal.drawString(matrices, "HotKeys", x + ENTRY_X_OFFSET, y + offsetY + 1f, PLACEHOLDER_CLR);
            return;
        }

        for (HotKeysEntry entry : entries) {
            float progress = entry.animationProgress();
            int   alpha    = Math.min(255, (int)(progress * 255f));
            int   txtColor = colorWithAlpha(TEXT_COLOR, alpha);

            boolean      useBold = mode.equals("All") && entry.isActive();
            FontRenderer font    = useBold ? fontBold : fontNormal;

            // Draw name (bold or normal)
            font.drawString(matrices, entry.displayName(), x + ENTRY_X_OFFSET, y + offsetY + 1f, txtColor);

            // Draw bind text in normal weight after the name
            float nameW = font.getStringWidth(entry.displayName());
            fontNormal.drawString(matrices, " - " + entry.bindText(), x + ENTRY_X_OFFSET + nameW, y + offsetY + 1f, txtColor);

            // Advance Y cursor — animated in "Active" mode, fixed in "All" mode
            offsetY += mode.equals("Active") ? progress * LINE_H : LINE_H;
        }
    }

    // ───────────────────────────────────────────── helpers ──

    /** Resolves live settings from the service registry or returns the default fallback. */
    private static boolean resolveIsLayoutMode() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return false;
            return core.services().get(HudManagerService.class).map(HudManagerService::isLayoutMode).orElseGet(() -> {
                if (!layoutModeWarned) {
                    layoutModeWarned = true;
                    HoloLogger.warn("HotKeysHudRenderer: HudManagerService is missing; layout placeholder is disabled");
                }
                return false;
            });
        } catch (Exception e) {
            if (!layoutModeWarned) {
                layoutModeWarned = true;
                HoloLogger.error("HotKeysHudRenderer: failed to probe HudManagerService layout mode", e);
            }
            return false;
        }
    }

    private static HotKeysHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_SETTINGS;
            return core.services().get(HotKeysHudSettings.class).orElseGet(() -> {
                if (!missingSettingsWarned) {
                    missingSettingsWarned = true;
                    HoloLogger.warn("HotKeysHudRenderer: HotKeysHudSettings service is missing; using defaults");
                }
                return DEFAULT_SETTINGS;
            });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error("HotKeysHudRenderer: failed to resolve HotKeysHudSettings; using defaults", e);
            }
            return DEFAULT_SETTINGS;
        }
    }

    /** Returns {@code color} with its alpha channel replaced by the given value (0–255). */
    private static int colorWithAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }
}
