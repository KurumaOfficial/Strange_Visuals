/**
 * CoolDowns HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/CoolDowns.java):</h2>
 * <pre>
 * Header strip       — "CoolDowns" title (font 15 INTER_DEFAULT) + clock icon placeholder
 * Entries            — item icon (16×16) + separator line + name (font 13) + remaining time
 * Time display       — right-aligned (font 13), blinks red when ≤ 5 s
 * Animation          — alpha fade per-entry (original: MathUtil.scale — RECODE: alpha fade)
 * Background         — ShapeRenderer rounded rect (header + body)
 * </pre>
 *
 * <h2>Известные отличия от оригинала (GAP):</h2>
 * <ul>
 *   <li>Нет blur-шейдера на фоне (оригинал: blurShape; RECODE: ShapeRenderer).</li>
 *   <li>Нет header icon «clock.png» (зависит от F021 Icons).</li>
 *   <li>Alpha fade вместо scale animation (оригинал: MathUtil.scale).</li>
 *   <li>Item 16×16 вместо 0.5f scale (8×8).</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.CoolDownsEntry;
import Holo.Project.api.feature.settings.CoolDownsHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.system.font.FontRenderer;
import Holo.Project.api.system.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.api.util.ShapeRenderer;
import Holo.Project.themes.hud1.resources.HudTextures;
import Holo.Project.api.hud.HudManagerService;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class CoolDownsHudRenderer implements HudElementRenderer {

    // ─────────────────────────────────────────────────── layout ──

    /** Header strip height in pixels. Original: 16. */
    private static final float HEADER_H       = 16f;

    /** Single entry row height. Original (0.5f scale, 8px icon): ~11. RECODE (16px icon): 20. */
    private static final float LINE_H         = 20f;

    /** Body top-padding — Y start offset before the first entry. */
    private static final float BODY_PADDING_Y = 4f;

    /** Left margin for item icon. */
    private static final float ITEM_X_OFFSET  = 3f;

    /** Left margin for text after item icon (icon=16, gap=4 → 23). */
    private static final float TEXT_X_OFFSET  = 23f;

    /** Right margin for duration text. */
    private static final float DURATION_RIGHT_PAD = 5f;

    /** Text vertical offset within a row (centres 13pt font in 20px line). */
    private static final float TEXT_Y_OFFSET  = 3.5f;

    /** Background corner radius. */
    private static final float CORNER_RADIUS  = 4f;

    /** Minimum element width. Original: 80. */
    private static final float MIN_WIDTH      = 80f;

    /** Extra width added to max name+duration text measurement. */
    private static final float ENTRY_EXTRA_W  = 30f;

    /** Header title X offset. */
    private static final float HEADER_X_OFFSET = 5f;

    /** Size of the header icon (clock.png) in pixels. 1:1 with original. */
    private static final int HEADER_ICON_SIZE  = 8;

    /** Right padding for header icon from element's right edge. */
    private static final int ICON_RIGHT_PAD    = 4;

    // ─────────────────────────────────────────────────── colours ──

    /** Main background fill — 70 % opaque black. */
    private static final int BG_COLOR     = 0xB2000000;

    /** Darker header background when {@code darkenHeader = true}. */
    private static final int BG_DARKER    = 0xE6111111;

    /** Outline for rounded borders. */
    private static final int OUTLINE_COLOR = 0x30FFFFFF;

    /** Default text colour. */
    private static final int TEXT_COLOR   = 0xFFCCCCCC;

    /** Blink colour for entries nearing expiry (≤ 5 s). Mirrors original red flash. */
    private static final int BLINK_COLOR  = 0xFFFF5555;

    /** Placeholder colour when list is empty. */
    private static final int PLACEHOLDER_CLR = 0x80FFFFFF;

    // ──────────────────────────────────────────────── fallback ──

    private static final CoolDownsHudSettings DEFAULT_SETTINGS = new CoolDownsHudSettings() {
        @Override public boolean showHeader()   { return true;    }
        @Override public boolean darkenHeader() { return true;    }
        @Override @NotNull public List<CoolDownsEntry> entries() { return List.of(); }
        @Override public void onCooldownSet(@NotNull net.minecraft.item.ItemStack s, int d) {}
    };

    private static boolean missingSettingsWarned;

    // ─────────────────────────────────────────────── HudElementRenderer ──

    @Override @NotNull public String elementId()   { return "cool_downs"; }
    @Override @NotNull public String displayName() { return "CoolDowns (Theme 1)"; }

    // ──────────────────────────────────────────────────── render ──

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;

        CoolDownsHudSettings settings = resolveSettings();
        List<CoolDownsEntry> entries  = settings.entries();
        boolean showH   = settings.showHeader();
        boolean darkenH = settings.darkenHeader();

        boolean isPlaceholder = entries.isEmpty() && resolveIsLayoutMode();
        if (entries.isEmpty() && !isPlaceholder) return;

        FontRenderer fontHeader = Fonts.getSize(15, Fonts.Type.INTER_DEFAULT);
        FontRenderer fontBody   = Fonts.getSize(13, Fonts.Type.INTER_DEFAULT);

        MatrixStack matrices = ctx.getMatrices();

        // ── Compute total width ─────────────────────────────────────────
        float totalW = MIN_WIDTH;
        for (CoolDownsEntry e : entries) {
            String name     = e.stack().getName().getString();
            String duration = formatDuration(e.remainingSeconds());
            float w = TEXT_X_OFFSET + fontBody.getStringWidth(name)
                    + fontBody.getStringWidth(duration) + ENTRY_EXTRA_W;
            totalW = Math.max(totalW, w);
        }

        // ── Compute total body height ────────────────────────────────────
        float bodyH = BODY_PADDING_Y;
        if (isPlaceholder) {
            bodyH += LINE_H;
        } else {
            for (CoolDownsEntry e : entries) {
                bodyH += e.animationProgress() * LINE_H;
            }
        }
        bodyH += BODY_PADDING_Y; // bottom padding

        // ── Background ───────────────────────────────────────────────────
        if (showH) {
            int headerColor = darkenH ? BG_DARKER : BG_COLOR;
            ShapeRenderer.drawRoundedRect(matrices, x, y, totalW, HEADER_H, CORNER_RADIUS, headerColor);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalW, HEADER_H, CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);
            ShapeRenderer.drawRoundedRect(matrices, x, y + HEADER_H, totalW, bodyH, CORNER_RADIUS, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y + HEADER_H, totalW, bodyH, CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);
        } else {
            ShapeRenderer.drawRoundedRect(matrices, x, y, totalW, bodyH, CORNER_RADIUS, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalW, bodyH, CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);
        }

        // ── Header title ────────────────────────────────────────────────
        if (showH) {
            fontHeader.drawString(matrices, "CoolDowns", x + HEADER_X_OFFSET, y + 4.5f, TEXT_COLOR);
            // Draw clock.png icon right-aligned in the header
            int iconX = (int)(x + totalW - HEADER_ICON_SIZE - ICON_RIGHT_PAD);
            int iconY = (int)(y + (HEADER_H - HEADER_ICON_SIZE) / 2f);
            HudTextures.drawIcon(ctx, HudTextures.CLOCK, iconX, iconY, HEADER_ICON_SIZE, TEXT_COLOR);
        }

        // ── Entry rows ──────────────────────────────────────────────────
        float offsetY = (showH ? HEADER_H : 0f) + BODY_PADDING_Y;

        if (isPlaceholder) {
            fontBody.drawString(matrices, "No cooldowns", x + TEXT_X_OFFSET, y + offsetY + TEXT_Y_OFFSET, PLACEHOLDER_CLR);
            return;
        }

        boolean blink = (System.currentTimeMillis() / 500) % 2 == 0;

        for (CoolDownsEntry entry : entries) {
            float progress = entry.animationProgress();
            if (progress <= 0f) continue;

            int alpha = Math.min(255, (int)(progress * 255f));

            // ── Item icon ───────────────────────────────────────────────
            int itemX = (int)(x + ITEM_X_OFFSET);
            int itemY = (int)(y + offsetY + 2f);
            ctx.drawItem(entry.stack(), itemX, itemY);
            ctx.drawStackOverlay(client.textRenderer, entry.stack(), itemX, itemY);

            // ── Separator line ──────────────────────────────────────────
            float sepX = x + TEXT_X_OFFSET - 2f;
            ctx.fill(
                (int) sepX, (int)(y + offsetY + 3f),
                (int)(sepX + 1f), (int)(y + offsetY + 17f),
                colorWithAlpha(OUTLINE_COLOR, alpha)
            );

            // ── Item name ───────────────────────────────────────────────
            String name = entry.stack().getName().getString();
            fontBody.drawString(
                matrices, name,
                x + TEXT_X_OFFSET, y + offsetY + TEXT_Y_OFFSET,
                colorWithAlpha(TEXT_COLOR, alpha)
            );

            // ── Duration (right-aligned, blinks when near expiry) ──────
            String duration = formatDuration(entry.remainingSeconds());
            float durationW = fontBody.getStringWidth(duration);
            float durationX = x + totalW - DURATION_RIGHT_PAD - durationW;
            int   durationColor;
            if (entry.isNearExpiry() && blink) {
                durationColor = colorWithAlpha(BLINK_COLOR, alpha);
            } else {
                durationColor = colorWithAlpha(TEXT_COLOR, alpha);
            }
            fontBody.drawString(matrices, duration, durationX, y + offsetY + TEXT_Y_OFFSET, durationColor);

            offsetY += progress * LINE_H;
        }
    }

    // ────────────────────────────────────────────────── helpers ──

    /**
     * Formats remaining seconds as a compact string.
     * {@code 0} → {@code "0s"}, {@code 63} → {@code "63s"}.
     * Mirrors {@code StringUtil.getDuration()} from the original.
     */
    private static String formatDuration(int seconds) {
        if (seconds <= 0) return "0s";
        return seconds + "s";
    }

    /** Resolves live settings from the service registry, falling back to defaults. */
    private static boolean resolveIsLayoutMode() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return false;
            return core.services().get(HudManagerService.class)
                .map(HudManagerService::isLayoutMode)
                .orElse(false);
        } catch (Exception e) {
            return false;
        }
    }

    private static CoolDownsHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null) return DEFAULT_SETTINGS;
            return core.services().get(CoolDownsHudSettings.class).orElse(DEFAULT_SETTINGS);
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                HoloLogger.debug("CoolDownsHudRenderer: settings not ready, using defaults — {}", e.getMessage());
                missingSettingsWarned = true;
            }
            return DEFAULT_SETTINGS;
        }
    }

    /** Returns {@code color} with its alpha channel replaced by the given value (0–255). */
    private static int colorWithAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }
}
