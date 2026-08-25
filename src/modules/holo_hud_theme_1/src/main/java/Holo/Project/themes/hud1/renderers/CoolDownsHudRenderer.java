/**
 * CoolDowns HUD renderer for HUD Theme 1.
 *
 * <p>Current status: functionally integrated and close to the original layout,
 * but still not visual 1:1 because the original uses a blur-backed container.</p>
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.CoolDownsEntry;
import Holo.Project.api.feature.settings.CoolDownsHudSettings;
import Holo.Project.api.feature.settings.IconsHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.themes.hud1.resources.HudTextures;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class CoolDownsHudRenderer implements HudElementRenderer {

    private static final float HEADER_H = 16f;
    private static final float BODY_START_Y = 7f;
    private static final float ROW_STEP_Y = 11f;
    private static final float MIN_WIDTH = 80f;
    private static final float ENTRY_EXTRA_W = 30f;
    private static final float HEADER_TEXT_X = 5f;
    private static final float HEADER_TEXT_Y = 6.5f;
    private static final float HEADER_ICON_Y = 4f;
    private static final int HEADER_ICON_SIZE = 8;
    private static final int HEADER_ICON_PAD = 4;
    private static final float ITEM_X_OFFSET = 4f;
    private static final float ITEM_Y_OFFSET = -3f;
    private static final float ITEM_SCALE = 0.5f;
    private static final float SEPARATOR_X_OFFSET = 15f;
    private static final float SEPARATOR_Y_OFFSET = -1f;
    private static final float SEPARATOR_W = 0.5f;
    private static final float SEPARATOR_H = 6f;
    private static final float TEXT_X_OFFSET = 18f;
    private static final float TEXT_Y_OFFSET = 1f;
    private static final float DURATION_RIGHT_PAD = 5f;
    private static final float CORNER_RADIUS = 4f;

    private static final int   BG_COLOR          = 0xB21B1B22;  // DarkPalette getRect(0.7F)
    private static final int   BG_DARKER         = 0xE5181820;  // DarkPalette getRectDarker(0.9F)
    private static final int   OUTLINE_COLOR     = 0xFF3B3B42;  // DarkPalette getOutline()
    private static final int   TEXT_COLOR        = 0xFFD4D4D8;  // DarkPalette getText()
    private static final int   BLINK_COLOR       = 0xFFFF5555;
    private static final float OUTLINE_THICKNESS = 2f;
    private static final float EDGE_SOFTNESS     = 1f;

    private static final CoolDownsHudSettings DEFAULT_SETTINGS = new CoolDownsHudSettings() {
        @Override public boolean showHeader() { return true; }
        @Override public boolean darkenHeader() { return true; }
        @Override @NotNull public List<CoolDownsEntry> entries() { return List.of(); }
        @Override public void onCooldownSet(@NotNull ItemStack stack, int durationTicks) {}
    };

    private static boolean missingSettingsWarned;
    private static boolean layoutModeWarned;

    // F021 Icons fallback
    private static final IconsHudSettings DEFAULT_ICONS = new IconsHudSettings() {
        @Override public boolean isEnabled()    { return false; }
        @Override public boolean showIcons()    { return true; }
        @Override public boolean coloredIcons() { return false; }
        @Override public boolean iconGradient() { return false; }
        @Override public int     getIconColor() { return TEXT_COLOR; }
    };

    private static volatile boolean missingIconsWarned;

    @Override
    @NotNull
    public String elementId() {
        return "cool_downs";
    }

    @Override
    @NotNull
    public String displayName() {
        return "CoolDowns (Theme 1)";
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        if (MinecraftClient.getInstance() == null) {
            return;
        }

        CoolDownsHudSettings settings = resolveSettings();
        List<CoolDownsEntry> entries = settings.entries();
        boolean showHeader = settings.showHeader();
        boolean darkenHeader = settings.darkenHeader();
        boolean layoutMode = resolveIsLayoutMode();

        if (entries.isEmpty() && !layoutMode) {
            return;
        }

        FontRenderer headerFont = Fonts.getSize(15, Fonts.Type.INTER_DEFAULT);
        FontRenderer bodyFont = Fonts.getSize(13, Fonts.Type.INTER_DEFAULT);
        MatrixStack matrices = ctx.getMatrices();

        float totalWidth = MIN_WIDTH;
        for (CoolDownsEntry entry : entries) {
            String name = entry.stack().getName().getString();
            String duration = formatDuration(entry.remainingSeconds());
            float rowWidth = bodyFont.getStringWidth(name) + bodyFont.getStringWidth(duration) + ENTRY_EXTRA_W;
            totalWidth = Math.max(totalWidth, rowWidth);
        }

        float totalHeight = baseHeight(showHeader);
        for (CoolDownsEntry entry : entries) {
            totalHeight += clamp01(entry.animationProgress()) * ROW_STEP_Y;
        }
        float bodyHeight = totalHeight - (showHeader ? HEADER_H : 0f);

        if (showHeader) {
            int headerColor = darkenHeader ? BG_DARKER : BG_COLOR;
            ShapeRenderer.drawRoundedRect(matrices, x, y, totalWidth, HEADER_H, 4f, 0f, 4f, 0f, headerColor);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalWidth, HEADER_H, CORNER_RADIUS,
                    OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);
            ShapeRenderer.drawRoundedRect(matrices, x, y + HEADER_H, totalWidth, bodyHeight, 0f, 4f, 0f, 4f, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y + HEADER_H, totalWidth, bodyHeight, CORNER_RADIUS,
                    OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);

            headerFont.drawString(matrices, "CoolDowns", x + HEADER_TEXT_X, y + HEADER_TEXT_Y, TEXT_COLOR);
            HudTextures.drawIcon(
                ctx,
                HudTextures.CLOCK,
                (int) (x + totalWidth - HEADER_ICON_SIZE - HEADER_ICON_PAD),
                (int) (y + HEADER_ICON_Y),
                HEADER_ICON_SIZE,
                resolveIconSettings().getIconColor()  // F021
            );
        } else {
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalWidth, totalHeight, CORNER_RADIUS,
                    OUTLINE_THICKNESS, EDGE_SOFTNESS, BG_COLOR, OUTLINE_COLOR);
        }

        boolean blink = (System.currentTimeMillis() / 500L) % 2L == 0L;
        float offsetY = baseHeight(showHeader);
        float centerX = x + totalWidth / 2f;

        for (CoolDownsEntry entry : entries) {
            float progress = clamp01(entry.animationProgress());
            if (progress <= 0.01f) {
                continue;
            }

            float centerY = y + offsetY;
            String name = entry.stack().getName().getString();
            String duration = formatDuration(entry.remainingSeconds());
            float durationX = x + totalWidth - DURATION_RIGHT_PAD - bodyFont.getStringWidth(duration);
            int durationColor = entry.isNearExpiry() && blink ? BLINK_COLOR : TEXT_COLOR;

            matrices.push();
            applyScaleAround(matrices, centerX, centerY, progress);
            renderScaledItem(ctx, entry.stack(), x + ITEM_X_OFFSET, centerY + ITEM_Y_OFFSET);
            ShapeRenderer.drawRoundedRect(
                matrices,
                x + SEPARATOR_X_OFFSET,
                centerY + SEPARATOR_Y_OFFSET,
                SEPARATOR_W,
                SEPARATOR_H,
                0f,
                OUTLINE_COLOR
            );
            bodyFont.drawString(matrices, name, x + TEXT_X_OFFSET, centerY + TEXT_Y_OFFSET, TEXT_COLOR);
            bodyFont.drawString(matrices, duration, durationX, centerY + TEXT_Y_OFFSET, durationColor);
            matrices.pop();

            offsetY += progress * ROW_STEP_Y;
        }
    }

    private static float baseHeight(boolean showHeader) {
        return showHeader ? HEADER_H + BODY_START_Y : BODY_START_Y;
    }

    private static void applyScaleAround(@NotNull MatrixStack matrices, float centerX, float centerY, float scale) {
        matrices.translate(centerX, centerY, 0f);
        matrices.scale(scale, scale, 1f);
        matrices.translate(-centerX, -centerY, 0f);
    }

    private static void renderScaledItem(@NotNull DrawContext ctx, @NotNull ItemStack stack, float x, float y) {
        MatrixStack matrices = ctx.getMatrices();
        matrices.push();
        matrices.translate(x, y, 0f);
        matrices.scale(ITEM_SCALE, ITEM_SCALE, 1f);
        ctx.drawItem(stack, 0, 0);
        matrices.pop();
    }

    private static String formatDuration(int seconds) {
        int clamped = Math.max(0, seconds);
        int minutes = clamped / 60;
        int secs = clamped % 60;
        return minutes + ":" + String.format("%02d", secs);
    }

    private static float clamp01(float value) {
        return Math.max(0f, Math.min(1f, value));
    }

    private static boolean resolveIsLayoutMode() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) {
                return false;
            }
            return core.services().get(HudManagerService.class).map(HudManagerService::isLayoutMode).orElseGet(() -> {
                if (!layoutModeWarned) {
                    layoutModeWarned = true;
                    HoloLogger.warn("CoolDownsHudRenderer: HudManagerService is missing; layout placeholder is disabled");
                }
                return false;
            });
        } catch (Exception e) {
            if (!layoutModeWarned) {
                layoutModeWarned = true;
                HoloLogger.error("CoolDownsHudRenderer: failed to probe HudManagerService layout mode", e);
            }
            return false;
        }
    }

    private static CoolDownsHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) {
                return DEFAULT_SETTINGS;
            }
            return core.services().get(CoolDownsHudSettings.class).orElseGet(() -> {
                if (!missingSettingsWarned) {
                    missingSettingsWarned = true;
                    HoloLogger.warn("CoolDownsHudRenderer: CoolDownsHudSettings service is missing; using defaults");
                }
                return DEFAULT_SETTINGS;
            });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error("CoolDownsHudRenderer: failed to resolve CoolDownsHudSettings; using defaults", e);
            }
            return DEFAULT_SETTINGS;
        }
    }

    // F021
    private static IconsHudSettings resolveIconSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_ICONS;
            return core.services().get(IconsHudSettings.class).orElseGet(() -> {
                if (!missingIconsWarned) {
                    missingIconsWarned = true;
                    HoloLogger.warn("CoolDownsHudRenderer: IconsHudSettings missing — using TEXT_COLOR for icons");
                }
                return DEFAULT_ICONS;
            });
        } catch (Exception e) {
            if (!missingIconsWarned) {
                missingIconsWarned = true;
                HoloLogger.error("CoolDownsHudRenderer: failed to resolve IconsHudSettings", e);
            }
            return DEFAULT_ICONS;
        }
    }
}
