/**
 * HotKeys HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/HotKeys.java):</h2>
 * <pre>
 * Header strip    — "HotKeys" title (font 15 INTER_DEFAULT) + keys icon (HudTextures.KEYS, цвет F021)
 * Entries         — name (bold when active in "All" mode) + " - " + bind (13pt)
 * Active mode     — scale transform 1:1 MathUtil.scale (MatrixStack push/translate/scale/pop)
 * All mode        — all entries at full height; active entries use bold font
 * Background      — ShapeRenderer rounded rect (header + body separate if header shown)
 * X offset        — text starts at x + 6 (entries), x + 5 (header title)
 * </pre>
 *
 * <h2>Известные отличия от оригинала (GAP — приемлемые):</h2>
 * <ul>
 *   <li>Нет blur-шейдера на фоне (оригинал: blurShape; RECODE: ShapeRenderer).</li>
 *   <li>Header/body используют единый CORNER_RADIUS; оригинал — per-corner (4,0,4,0)/(0,4,0,4);
 *       ShapeRenderer не поддерживает per-corner API.</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.HotKeysEntry;
import Holo.Project.api.feature.settings.HotKeysHudSettings;
import Holo.Project.api.feature.settings.IconsHudSettings;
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

    /** Main background fill. 1:1 {@code ColorUtil.getRect(0.7F)}. */
    private static final int   BG_COLOR          = 0xB21B1B22;

    /** Header fill when {@code darkenHeader=true}. 1:1 {@code ColorUtil.getRectDarker(0.9F)}. */
    private static final int   BG_DARKER         = 0xE5181820;

    /** Outline colour. 1:1 {@code ColorUtil.getOutline()}. */
    private static final int   OUTLINE_COLOR     = 0xFF3B3B42;

    /** Outline stroke thickness. 1:1 {@code thickness(2.0F)}. */
    private static final float OUTLINE_THICKNESS = 2f;

    /** Outline edge softness. 1:1 {@code softness(1.0F)}. */
    private static final float EDGE_SOFTNESS     = 1f;

    /** Entry text colour. 1:1 {@code ColorUtil.getText()}. */
    private static final int   TEXT_COLOR        = 0xFFD4D4D8;

    /** Placeholder label colour shown when list is empty in ChatScreen. */
    private static final int PLACEHOLDER_CLR = 0x80FFFFFF;

    // ─────────────────────────────────────────── fallback settings ──

    private static final HotKeysHudSettings DEFAULT_SETTINGS = new HotKeysHudSettings() {
        @Override @NotNull public String mode()    { return "All"; }
        @Override public boolean showHeader()      { return true;  }
        @Override public boolean darkenHeader()    { return true;  }
        @Override @NotNull public List<HotKeysEntry> entries() { return List.of(); }
    };

    // F021 Icons fallback
    private static final IconsHudSettings DEFAULT_ICONS = new IconsHudSettings() {
        @Override public boolean isEnabled()    { return false; }
        @Override public boolean showIcons()    { return true; }
        @Override public boolean coloredIcons() { return false; }
        @Override public boolean iconGradient() { return false; }
        @Override public int     getIconColor() { return TEXT_COLOR; }
    };

    private static boolean          missingSettingsWarned;
    private static boolean          layoutModeWarned;
    private static volatile boolean missingIconsWarned;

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
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalW, HEADER_H, CORNER_RADIUS, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);
            // Body — bottom corners rounded
            ShapeRenderer.drawRoundedRect(matrices, x, y + HEADER_H, totalW, bodyH, CORNER_RADIUS, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y + HEADER_H, totalW, bodyH, CORNER_RADIUS, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);
        } else {
            ShapeRenderer.drawRoundedRect(matrices, x, y, totalW, bodyH, CORNER_RADIUS, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalW, bodyH, CORNER_RADIUS, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);
        }

        // ── Header title ────────────────────────────────────────────────
        if (showH) {
            // Original: font.drawString(matrix, this.getName(), x + padding, y + 6.5F, text)
            fontHeader.drawString(matrices, "HotKeys", x + HEADER_X_OFFSET, y + 6.5f, TEXT_COLOR);
            // Draw keys.png icon right-aligned in the header
            int iconX = (int)(x + totalW - HEADER_ICON_SIZE - ICON_RIGHT_PAD);
            int iconY = (int)(y + (HEADER_H - HEADER_ICON_SIZE) / 2f);
            HudTextures.drawIcon(ctx, HudTextures.KEYS, iconX, iconY, HEADER_ICON_SIZE, resolveIconSettings().getIconColor());
        }

        // ── Entry rows ──────────────────────────────────────────────────
        // offsetY mirrors original: showHeader ? (headerHeight + 7) : 7
        float offsetY = showH ? HEADER_H + BODY_PADDING_Y : BODY_PADDING_Y;

        if (isPlaceholder) {
            fontNormal.drawString(matrices, "HotKeys", x + ENTRY_X_OFFSET, y + offsetY + 1f, PLACEHOLDER_CLR);
            return;
        }

        // Scale pivot X: 1:1 original (this.getX() + this.getWidth() / 2f)
        float centerX = x + totalW / 2f;
        for (HotKeysEntry entry : entries) {
            float progress = entry.animationProgress();
            boolean useBold = mode.equals("All") && entry.isActive();
            FontRenderer font = useBold ? fontBold : fontNormal;
            float entryY = y + offsetY;

            if (mode.equals("Active")) {
                // 1:1 original: MathUtil.scale(matrix, cx, cy, 1.0F, animation, () -> {...})
                matrices.push();
                matrices.translate(centerX, entryY, 0);
                matrices.scale(progress, progress, 1f);
                matrices.translate(-centerX, -entryY, 0);
                font.drawString(matrices, entry.displayName(), x + ENTRY_X_OFFSET, entryY + 1f, TEXT_COLOR);
                float nameW = font.getStringWidth(entry.displayName());
                fontNormal.drawString(matrices, " - " + entry.bindText(), x + ENTRY_X_OFFSET + nameW, entryY + 1f, TEXT_COLOR);
                matrices.pop();
                offsetY += progress * LINE_H;
            } else {
                // "All" mode: full opacity, fixed height (no animation)
                font.drawString(matrices, entry.displayName(), x + ENTRY_X_OFFSET, entryY + 1f, TEXT_COLOR);
                float nameW = font.getStringWidth(entry.displayName());
                fontNormal.drawString(matrices, " - " + entry.bindText(), x + ENTRY_X_OFFSET + nameW, entryY + 1f, TEXT_COLOR);
                offsetY += LINE_H;
            }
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

    // ─────────────────────────────────────────────────── F021 Icons ──

    private static IconsHudSettings resolveIconSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_ICONS;
            return core.services().get(IconsHudSettings.class).orElseGet(() -> {
                if (!missingIconsWarned) {
                    missingIconsWarned = true;
                    HoloLogger.warn("HotKeysHudRenderer: IconsHudSettings missing — using text colour for keys icon");
                }
                return DEFAULT_ICONS;
            });
        } catch (Exception e) {
            if (!missingIconsWarned) {
                missingIconsWarned = true;
                HoloLogger.error("HotKeysHudRenderer: failed to resolve IconsHudSettings", e);
            }
            return DEFAULT_ICONS;
        }
    }
}
