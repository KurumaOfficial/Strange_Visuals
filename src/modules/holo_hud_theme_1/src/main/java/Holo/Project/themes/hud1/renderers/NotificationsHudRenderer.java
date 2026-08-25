/**
 * Notifications HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/Notifications.java#drawDraggable):</h2>
 * <pre>
 * Font           Fonts.getSize(12, INTER_DEFAULT)        → Fonts.getSize(12, INTER_DEFAULT)
 * Center X       setX((screenW - width) / 2) per tick    → (screenW - notifWidth) / 2 per notification
 * Icon           image().setTexture("textures/bell.png") → HudTextures.BELL (8px)
 * Icon pos       startX + padding, startY + 3.5f         → 1:1
 * Text pos       startX + padding + iconSize + iconGap   → 1:1
 * Text Y         startY + 6.5f                           → 1:1
 * Alpha          MathUtil.setAlpha(anim, ...)            → applyAlpha(color, anim)
 * Blur bg        blurShape().render(round=3, 0.7f)       → ShapeRenderer.drawRoundedRect (MVP)
 * notifWidth     iconSize + iconGap + textWidth + pad*2  → 8 + 3 + textWidth + 10
 * offsetY step   (height + 3) * anim = 18 * anim         → 1:1
 * Max 12 notifs  enforced by NotificationsFeature        → N/A (renderer uses snapshot)
 * </pre>
 *
 * <h2>GAP (MVP-заглушка):</h2>
 * <ul>
 *   <li>Фон: blurShape() → ShapeRenderer.drawRoundedRect (нет Gaussian blur)</li>
 *   <li>Цвет иконки: TEXT_COLOR вместо Icons-module controlled (TODO F021)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.IconsHudSettings;
import Holo.Project.api.feature.settings.NotificationEntry;
import Holo.Project.api.feature.settings.NotificationsHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.themes.hud1.resources.HudTextures;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class NotificationsHudRenderer implements HudElementRenderer {

    // ═══════════════════════════════════════════════════════════════════════
    // Layout constants — 1:1 with original drawDraggable()
    // ═══════════════════════════════════════════════════════════════════════

    /** Font size — 1:1: Fonts.getSize(12, Fonts.Type.INTER_DEFAULT). */
    private static final int   FONT_SIZE     = 12;

    /** Bell icon size — 1:1: iconSize = 8.0F. */
    private static final float ICON_SIZE     = 8f;

    /** Gap between icon and text — 1:1: iconGap = 3.0F. */
    private static final float ICON_GAP      = 3f;

    /** Horizontal padding — 1:1: padding = 5.0F. */
    private static final float PADDING       = 5f;

    /** Notification row height — 1:1: super("Notifications", ..., 15, true). */
    private static final float ROW_HEIGHT    = 15f;

    /** Vertical gap between rows — 1:1: offsetY += (getHeight() + 3) * anim → gap = 3. */
    private static final float ROW_GAP       = 3f;

    /** Icon Y offset — 1:1: startY + 3.5F. */
    private static final float ICON_Y_OFFSET = 3.5f;

    /** Text Y offset — 1:1: startY + 6.5F. */
    private static final float TEXT_Y_OFFSET = 6.5f;

    /** Corner radius — 1:1: blurShape().render(shape.round(3.0F)). */
    private static final float CORNER_RADIUS = 3f;

    // ═══════════════════════════════════════════════════════════════════════
    // COLORS — 1:1 DarkPalette (ColorUtil.getRect/getOutline/getText)
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Цвет фона: ColorUtil.getRect(0.7F) для Dark palette.
     * DarkPalette.rectColor = 0xFF1B1B22. multAlpha(0.7) → alpha = 178 = 0xB2.
     * TODO: динамический расчёт через ThemeColorService.getPalette().
     */
    private static final int BG_COLOR = 0xB21B1B22;

    /**
     * Цвет outline: ColorUtil.getOutline() для Dark palette.
     * DarkPalette.outlineColor = 0xFF3B3B42.
     * TODO: динамический расчёт через ThemeColorService.getPalette().
     */
    private static final int OUTLINE_COLOR = 0xFF3B3B42;

    /**
     * Цвет текста: ColorUtil.getText() для Dark palette.
     * DarkPalette.textColor = 0xFFD4D4D8.
     * TODO: динамический расчёт через ThemeColorService.getPalette().
     */
    private static final int TEXT_COLOR = 0xFFD4D4D8;

    // ═══════════════════════════════════════════════════════════════════════
    // Fallback & warning state
    // ═══════════════════════════════════════════════════════════════════════

    private static final NotificationsHudSettings DEFAULT_SETTINGS = new NotificationsHudSettings() {
        @Override public void addNotification(@NotNull String t, long ms) {}
        @Override public void addNotification(@NotNull Text t, long ms) {}
        @Override public void addNotification(@NotNull Text t, long ms, SoundEvent s) {}
        @Override @NotNull public List<NotificationEntry> notifications() { return List.of(); }
    };

    private static boolean missingSettingsWarned;
    private static boolean layoutModeWarned;

    // ═══════════════════════════════════════════════════════════════════════
    // F021 Icons fallback
    // ═══════════════════════════════════════════════════════════════════════

    /** Fallback когда IconsFeature ещё не загружена — иконки в TEXT_COLOR. */
    private static final IconsHudSettings DEFAULT_ICONS = new IconsHudSettings() {
        @Override public boolean isEnabled()    { return false; }
        @Override public boolean showIcons()    { return true; }
        @Override public boolean coloredIcons() { return false; }
        @Override public boolean iconGradient() { return false; }
        @Override public int     getIconColor() { return TEXT_COLOR; }
    };

    private static volatile boolean missingIconsWarned;

    // ═══════════════════════════════════════════════════════════════════════
    // HudElementRenderer — identity
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String elementId() {
        return "notifications";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Notifications (Theme 1)";
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HudElementRenderer — render
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null) return;

        NotificationsHudSettings settings = resolveSettings();
        List<NotificationEntry> entries = settings.notifications();

        if (entries.isEmpty() && !resolveIsLayoutMode()) {
            return;
        }

        FontRenderer font = Fonts.getSize(FONT_SIZE, Fonts.Type.INTER_DEFAULT);
        MatrixStack matrices = ctx.getMatrices();

        // Auto-center on screen:
        // 1:1 with original setX((screenW - getWidth()) / 2) + startX = getX() + (getWidth() - notifWidth) / 2
        // Net effect: (screenW - notifWidth) / 2 per notification
        int screenW = mc.getWindow().getScaledWidth();

        float offsetY = 0f;

        for (NotificationEntry notif : entries) {
            float anim = notif.anim().getOutputFloat();
            if (anim <= 0.01f) {
                continue;
            }

            // 1:1: width = iconSize + iconGap + textWidth + padding * 2.0F
            // Используем findStyle() для сохранения форматирования Text (цвета предметов, стили).
            // 1:1 с оригиналом: font.drawText(matrix, notification.text, x, y) использует findStyle() внутри.
            StringBuilder fmtBuf = new StringBuilder();
            font.findStyle(fmtBuf, notif.text());
            String formattedStr = fmtBuf.toString();
            float  textWidth    = font.getStringWidth(formattedStr);
            float  notifWidth = ICON_SIZE + ICON_GAP + textWidth + PADDING * 2f;

            // Horizontally centered on screen (see above comment)
            float startX = (screenW - notifWidth) / 2f;
            float startY = y + offsetY;

            // Alpha-multiplied colors — replaces MathUtil.setAlpha(anim, ...)
            int bgColor      = applyAlpha(BG_COLOR,      anim);
            int outlineColor = applyAlpha(OUTLINE_COLOR, anim);
            int textColorA   = applyAlpha(TEXT_COLOR,    anim);
            // F021: icon color via Icons module (colored / gradient)
            int iconColor    = applyAlpha(resolveIconSettings().getIconColor(), anim);

            // Background: blurShape() → ShapeRenderer.drawRoundedRectOutline (fill + outline)
            // 1:1 оригинал: blurShape().render(round=3, outlineColor=getOutline(), color=getRect(0.7))
            // Оригинал НЕ указывает thickness/softness → используем дефолт (thickness=1, softness=0)
            ShapeRenderer.drawRoundedRectOutline(
                    matrices, startX, startY, notifWidth, ROW_HEIGHT,
                    CORNER_RADIUS, 1f, bgColor, outlineColor);

            // Bell icon — 1:1: image().setTexture("textures/bell.png")
            HudTextures.drawIcon(
                    ctx,
                    HudTextures.BELL,
                    (int) (startX + PADDING),
                    (int) (startY + ICON_Y_OFFSET),
                    (int) ICON_SIZE,
                    iconColor
            );

            // Text — 1:1: font.drawText(matrix, notification.text, startX + padding + iconSize + iconGap, startY + 6.5F)
            // Используем formattedStr (с §-кодами из findStyle) для сохранения цветов из Text.
            // textColorA используется как base/reset цвет (§R); форматированные сегменты используют свои цвета.
            font.drawString(
                    matrices,
                    formattedStr,
                    startX + PADDING + ICON_SIZE + ICON_GAP,
                    startY + TEXT_Y_OFFSET,
                    textColorA
            );

            // 1:1: offsetY += (this.getHeight() + 3) * anim → (15 + 3) * anim = 18 * anim
            offsetY += (ROW_HEIGHT + ROW_GAP) * anim;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // Helpers
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Multiplies the alpha channel of an ARGB color by {@code alpha}.
     *
     * <p>Replaces {@code MathUtil.setAlpha(anim, runnable)} from the original —
     * instead of wrapping code in a lambda, we pre-compute alpha-adjusted colors.</p>
     *
     * @param argb  base color (0xAARRGGBB)
     * @param alpha multiplier [0..1]
     * @return color with adjusted alpha
     */
    private static int applyAlpha(int argb, float alpha) {
        int baseAlpha = (argb >>> 24) & 0xFF;
        int newAlpha  = Math.round(baseAlpha * Math.max(0f, Math.min(1f, alpha)));
        return (argb & 0x00FFFFFF) | (newAlpha << 24);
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
                            HoloLogger.warn("NotificationsHudRenderer: HudManagerService missing — layout placeholder disabled");
                        }
                        return false;
                    });
        } catch (Exception e) {
            if (!layoutModeWarned) {
                layoutModeWarned = true;
                HoloLogger.error("NotificationsHudRenderer: failed to probe HudManagerService", e);
            }
            return false;
        }
    }

    private static NotificationsHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_SETTINGS;
            return core.services()
                    .get(NotificationsHudSettings.class)
                    .orElseGet(() -> {
                        if (!missingSettingsWarned) {
                            missingSettingsWarned = true;
                            HoloLogger.warn("NotificationsHudRenderer: NotificationsHudSettings service missing; using defaults");
                        }
                        return DEFAULT_SETTINGS;
                    });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error("NotificationsHudRenderer: failed to resolve settings", e);
            }
            return DEFAULT_SETTINGS;
        }
    }

    // F021
    private static IconsHudSettings resolveIconSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_ICONS;
            return core.services()
                    .get(IconsHudSettings.class)
                    .orElseGet(() -> {
                        if (!missingIconsWarned) {
                            missingIconsWarned = true;
                            HoloLogger.warn("NotificationsHudRenderer: IconsHudSettings missing — using TEXT_COLOR for icons");
                        }
                        return DEFAULT_ICONS;
                    });
        } catch (Exception e) {
            if (!missingIconsWarned) {
                missingIconsWarned = true;
                HoloLogger.error("NotificationsHudRenderer: failed to resolve IconsHudSettings", e);
            }
            return DEFAULT_ICONS;
        }
    }
}
