/**
 * PlayerInfo HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/PlayerInfo.java):</h2>
 * <pre>
 * Vertical mode   — компоненты стэкнуты вертикально, fade при открытом чате (chatHideAnimation)
 * Horizontal Mono — все компоненты в одном боксе с разделителями
 * Horizontal Split— каждый компонент в отдельном боксе
 *
 * canDrag = false → renderer вычисляет Y = screenH - ... (bottom-pinned)
 *   Vertical:   Y = screenH - totalHeight - 5
 *   Horizontal: Y = screenH - 24
 * </pre>
 *
 * <h2>Компоненты (порядок canonically fixed):</h2>
 * <pre>
 * BPS — скорость игрока (blocks/sec), иконка bps.png
 * TPS — tick rate сервера,           иконка tps.png
 * XYZ — целочисленные координаты,    иконка xyz.png
 * </pre>
 *
 * <h2>F021 (Icons) dependency:</h2>
 * <p>TODO F021: когда IconsHudSettings появится в ServiceRegistry, подключить
 * видимость иконок из него (как в оригинале Icons module управляет показом иконок).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.IconsHudSettings;
import Holo.Project.api.feature.settings.PlayerInfoHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.themes.hud1.resources.HudTextures;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class PlayerInfoHudRenderer implements HudElementRenderer {

    // ═══════════════════════════════════════════════════════════════════════
    // LAYOUT CONSTANTS (1:1 оригинал draggables/PlayerInfo.java)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Высота строки/компонента — оригинал: lineHeight = draggable.height = 16.
     */
    private static final int LINE_HEIGHT = 16;

    /**
     * Горизонтальный паддинг внутри бокса.
     * Оригинал: padding = 5.
     */
    private static final int PADDING = 5;

    /**
     * Зазор между Split-боксами и Vertical строками.
     */
    private static final int BOX_GAP = 2;

    /**
     * Отступ снизу экрана для Horizontal режима.
     * Оригинал: setY(screenH - 24) → BOTTOM = screenH - 16 - 8 = screenH - 24.
     */
    private static final int BOTTOM_H = 8;

    /**
     * Отступ снизу экрана для Vertical режима.
     * Оригинал: setY(screenH - totalHeight - 5).
     */
    private static final int BOTTOM_V = 5;

    /** Размер иконки BPS/TPS/XYZ (px). Оригинал: image.setWidth(8). */
    private static final int ICON_SIZE = 8;

    /**
     * Отступ иконки от верха строки (центрирование 8px в 16px).
     * (LINE_HEIGHT - ICON_SIZE) / 2 = 4.
     */
    private static final int ICON_Y_OFFSET = (LINE_HEIGHT - ICON_SIZE) / 2;

    /**
     * Зазор между иконкой и текстом внутри компонента.
     */
    private static final int ICON_TEXT_GAP = 3;

    /**
     * Вертикальный отступ текста внутри строки (приблизительное центрирование).
     * Соответствует HEADER_TEXT_Y = 6.5f в CoolDownsHudRenderer для size-15 шрифта.
     */
    private static final float TEXT_Y_OFFSET = 3.5f;

    /**
     * Горизонтальное пространство, выделяемое под разделитель в Mono-режиме.
     * Включает отступы по обе стороны: визуальная линия строго по центру.
     * Оригинал: separatorSpacing = 10.
     */
    private static final int SEPARATOR_SPAN = 10;

    /** Ширина визуальной линии разделителя (px, sub-pixel). */
    private static final float SEPARATOR_LINE_W = 0.5f;

    /** Высота разделителя = LINE_HEIGHT - 8. */
    private static final float SEPARATOR_LINE_H = LINE_HEIGHT - 8f;

    /** Радиус скругления боксов. */
    private static final float CORNER_RADIUS = 4f;

    // ═══════════════════════════════════════════════════════════════════════
    // COLORS
    // ═══════════════════════════════════════════════════════════════════════

    private static final int BG_COLOR      = 0xB2000000;  // 70% чёрный
    private static final int OUTLINE_COLOR  = 0x30FFFFFF;  // мягкий белый
    private static final int TEXT_COLOR     = 0xFFCCCCCC;

    /**
     * Цвет разделителя без coloredSeparators.
     * 1:1 оригинал: colorWithAlpha(WHITE, 0.5).
     */
    private static final int SEP_DEFAULT = 0x80FFFFFF;

    /**
     * Акцентный цвет клиента для coloredSeparators.
     * TODO F017: получать из ClientColorService.
     */
    private static final int ACCENT_START = 0xFFCC55FF;
    private static final int ACCENT_END   = 0xFF55AAFF;

    // ═══════════════════════════════════════════════════════════════════════
    // FALLBACK SETTINGS
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Дефолтные настройки-заглушки.
     * Отображаются в layout-mode или пока PlayerInfoFeature не инициализирован.
     */
    private static final PlayerInfoHudSettings DEFAULT_SETTINGS = new PlayerInfoHudSettings() {
        @Override public boolean isVertical()        { return false; }
        @Override public boolean isSplitStyle()       { return true; }
        @Override public boolean showBackground()     { return true; }
        @Override public boolean coloredSeparators()  { return false; }
        @Override public boolean separatorGradient()  { return false; }
        @Override public boolean isBpsEnabled()       { return true; }
        @Override public boolean isTpsEnabled()       { return true; }
        @Override public boolean isXyzEnabled()       { return true; }
        @Override public float   smoothedBps()        { return 0.0f; }
        @Override public float   smoothedTps()        { return 20.0f; }
        @Override public int     lastX()              { return 0; }
        @Override public int     lastY()              { return 64; }
        @Override public int     lastZ()              { return 0; }
        @Override public float   chatHideAlpha()      { return 1.0f; }
        @Override public void    onWorldTimeUpdate()  {}
    };

    private static volatile boolean missingSettingsWarned;

    // F021 Icons fallback
    private static final IconsHudSettings DEFAULT_ICONS = new IconsHudSettings() {
        @Override public boolean isEnabled()    { return false; }
        @Override public boolean showIcons()    { return true; }
        @Override public boolean coloredIcons() { return false; }
        @Override public boolean iconGradient() { return false; }
        @Override public int     getIconColor() { return TEXT_COLOR; }
    };

    private static volatile boolean missingIconsWarned;

    // ═══════════════════════════════════════════════════════════════════════
    // HudElementRenderer
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String elementId() {
        return "player_info";
    }

    @Override
    @NotNull
    public String displayName() {
        return "PlayerInfo (Theme 1)";
    }

    /**
     * Dispatches to one of three layout methods.
     *
     * <p>x is taken from HudManager (defaultX=3).
     * y is IGNORED — renderer auto-pins to screen bottom each frame,
     * 1:1 with original PlayerInfo overriding setY() in drawDraggable().</p>
     */
    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) return;

        PlayerInfoHudSettings s = resolveSettings();
        FontRenderer font = Fonts.getSize(15, Fonts.Type.INTER_DEFAULT);

        List<CompEntry> components = buildComponents(s, font);
        if (components.isEmpty()) return;

        if (s.isVertical()) {
            renderVertical(ctx, x, client, components, s, font);
        } else if (s.isSplitStyle()) {
            renderSplit(ctx, x, client, components, s, font);
        } else {
            renderMono(ctx, x, client, components, s, font);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // VERTICAL LAYOUT
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Vertical: компоненты стэкнуты вертикально, каждый в своём боксе.
     *
     * <h2>1:1 оригинал:</h2>
     * <ul>
     *   <li>{@code drawVerticalStyle()} — рендеринг стэка</li>
     *   <li>{@code chatHideAnimation} — DecelerateAnimation(250ms), fade при ChatScreen</li>
     *   <li>{@code setY(screenH - totalHeight - 5)}</li>
     * </ul>
     */
    private void renderVertical(
        @NotNull DrawContext ctx,
        int x,
        @NotNull MinecraftClient client,
        @NotNull List<CompEntry> components,
        @NotNull PlayerInfoHudSettings s,
        @NotNull FontRenderer font
    ) {
        float alpha = s.chatHideAlpha();
        // 1:1 оригинал: рендерер полностью пропускается если анимация закрыта
        if (alpha < 0.01f) return;

        // F021: настройки Icons
        IconsHudSettings icons = resolveIconSettings();
        boolean showIcons = !icons.isEnabled() || icons.showIcons();
        int iconTint = icons.getIconColor();

        int screenH = client.getWindow().getScaledHeight();
        int boxH = LINE_HEIGHT;
        int totalHeight = components.size() * (boxH + BOX_GAP) - BOX_GAP;

        // 1:1 оригинал: setY(screenH - totalHeight - 5)
        int computedY = screenH - totalHeight - BOTTOM_V;

        MatrixStack matrices = ctx.getMatrices();
        int curY = computedY;

        for (CompEntry entry : components) {
            int compW = componentWidth(entry, showIcons);

            if (s.showBackground()) {
                int bg  = applyAlpha(BG_COLOR,     alpha);
                int out = applyAlpha(OUTLINE_COLOR, alpha);
                ShapeRenderer.drawRoundedRect(
                    matrices, x, curY, compW, boxH, CORNER_RADIUS, bg);
                ShapeRenderer.drawRoundedRectOutline(
                    matrices, x, curY, compW, boxH, CORNER_RADIUS, 1f, 0, out);
            }

            int textCol = applyAlpha(TEXT_COLOR, alpha);

            // F021: показываем иконку только если Icons позволяет
            int textX = x + PADDING;
            if (showIcons) {
                HudTextures.drawIcon(ctx, entry.icon(),
                    x + PADDING, curY + ICON_Y_OFFSET,
                    ICON_SIZE, applyAlpha(iconTint, alpha));
                textX = x + PADDING + ICON_SIZE + ICON_TEXT_GAP;
            }

            font.drawString(matrices, entry.text(),
                textX, curY + TEXT_Y_OFFSET, textCol);

            curY += boxH + BOX_GAP;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // SPLIT LAYOUT
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Split: каждый компонент в отдельном боксе, горизонтальный ряд.
     *
     * <h2>1:1 оригинал:</h2>
     * <ul>
     *   <li>{@code drawSplitStyle()} — рендеринг горизонтального ряда боксов</li>
     *   <li>{@code setY(screenH - 24)}</li>
     * </ul>
     */
    private void renderSplit(
        @NotNull DrawContext ctx,
        int x,
        @NotNull MinecraftClient client,
        @NotNull List<CompEntry> components,
        @NotNull PlayerInfoHudSettings s,
        @NotNull FontRenderer font
    ) {
        int screenH = client.getWindow().getScaledHeight();
        // 1:1 оригинал: setY(screenH - 24) = screenH - LINE_HEIGHT - BOTTOM_H
        int computedY = screenH - LINE_HEIGHT - BOTTOM_H;
        int boxH      = LINE_HEIGHT;

        // F021: настройки Icons
        IconsHudSettings icons = resolveIconSettings();
        boolean showIcons = !icons.isEnabled() || icons.showIcons();
        int iconColor = icons.getIconColor();

        MatrixStack matrices = ctx.getMatrices();
        int curX = x;

        for (CompEntry entry : components) {
            int compW = componentWidth(entry, showIcons);

            if (s.showBackground()) {
                ShapeRenderer.drawRoundedRect(
                    matrices, curX, computedY, compW, boxH, CORNER_RADIUS, BG_COLOR);
                ShapeRenderer.drawRoundedRectOutline(
                    matrices, curX, computedY, compW, boxH, CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);
            }

            // F021
            int textStartX = curX + PADDING;
            if (showIcons) {
                HudTextures.drawIcon(ctx, entry.icon(),
                    curX + PADDING, computedY + ICON_Y_OFFSET,
                    ICON_SIZE, iconColor);
                textStartX = curX + PADDING + ICON_SIZE + ICON_TEXT_GAP;
            }
            font.drawString(matrices, entry.text(),
                textStartX, computedY + TEXT_Y_OFFSET, TEXT_COLOR);

            curX += compW + BOX_GAP;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // MONO LAYOUT
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Mono: все компоненты в одном боксе, разделены вертикальными линиями.
     *
     * <h2>1:1 оригинал:</h2>
     * <ul>
     *   <li>{@code drawDraggable()} ветка {@code style != "Split"} горизонталь</li>
     *   <li>{@code renderLineSeparators()} — вертикальные разделители</li>
     *   <li>Цвет: coloredSeparators / separatorGradient / белый 50%</li>
     *   <li>{@code setY(screenH - 24)}</li>
     * </ul>
     */
    private void renderMono(
        @NotNull DrawContext ctx,
        int x,
        @NotNull MinecraftClient client,
        @NotNull List<CompEntry> components,
        @NotNull PlayerInfoHudSettings s,
        @NotNull FontRenderer font
    ) {
        int screenH = client.getWindow().getScaledHeight();
        // 1:1 оригинал: setY(screenH - 24)
        int computedY = screenH - LINE_HEIGHT - BOTTOM_H;
        int boxH      = LINE_HEIGHT;

        int n = components.size();

        // F021: настройки Icons
        IconsHudSettings icons = resolveIconSettings();
        boolean showIcons = !icons.isEnabled() || icons.showIcons();
        int iconColor = icons.getIconColor();

        int totalWidth = PADDING;
        for (CompEntry entry : components) {
            int iconPart = showIcons ? (ICON_SIZE + ICON_TEXT_GAP) : 0;
            totalWidth += iconPart + (int) entry.textWidth();
        }
        totalWidth += (n - 1) * SEPARATOR_SPAN + PADDING;

        MatrixStack matrices = ctx.getMatrices();

        if (s.showBackground()) {
            ShapeRenderer.drawRoundedRect(
                matrices, x, computedY, totalWidth, boxH, CORNER_RADIUS, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(
                matrices, x, computedY, totalWidth, boxH, CORNER_RADIUS, 1f, 0, OUTLINE_COLOR);
        }

        // Vertical position of separator lines (centered in row)
        float sepY = computedY + (LINE_HEIGHT - SEPARATOR_LINE_H) / 2f;

        int curX = x + PADDING;

        for (int i = 0; i < n; i++) {
            CompEntry entry = components.get(i);

            // Icon (F021)
            if (showIcons) {
                HudTextures.drawIcon(ctx, entry.icon(),
                    curX, computedY + ICON_Y_OFFSET,
                    ICON_SIZE, iconColor);
                curX += ICON_SIZE + ICON_TEXT_GAP;
            }

            // Text
            font.drawString(matrices, entry.text(),
                curX, computedY + TEXT_Y_OFFSET, TEXT_COLOR);
            curX += (int) entry.textWidth();

            // Separator between components
            if (i < n - 1) {
                // Half of gap left of separator
                curX += SEPARATOR_SPAN / 2;

                int sepColor = resolveSeparatorColor(s, i, n - 1);
                ShapeRenderer.drawRoundedRect(
                    matrices,
                    curX,
                    sepY,
                    SEPARATOR_LINE_W,
                    SEPARATOR_LINE_H,
                    0f,
                    sepColor
                );

                // Remaining half of gap right of separator
                curX += SEPARATOR_SPAN - SEPARATOR_SPAN / 2;
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // COMPONENT BUILDING
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Builds the list of active components in canonical order: BPS → TPS → XYZ.
     *
     * <p>Matches original enabledComponents() iteration order.</p>
     */
    @NotNull
    private static List<CompEntry> buildComponents(
        @NotNull PlayerInfoHudSettings s,
        @NotNull FontRenderer font
    ) {
        List<CompEntry> list = new ArrayList<>(3);

        if (s.isBpsEnabled()) {
            String text = String.format("%.1f BPS", s.smoothedBps());
            list.add(new CompEntry(HudTextures.BPS, text, font.getStringWidth(text)));
        }
        if (s.isTpsEnabled()) {
            String text = String.format("%.1f TPS", s.smoothedTps());
            list.add(new CompEntry(HudTextures.TPS, text, font.getStringWidth(text)));
        }
        if (s.isXyzEnabled()) {
            String text = s.lastX() + ", " + s.lastY() + ", " + s.lastZ();
            list.add(new CompEntry(HudTextures.XYZ, text, font.getStringWidth(text)));
        }

        return list;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Total pixel width of one component box (icon + gap + text + padding × 2).
     */
    private static int componentWidth(@NotNull CompEntry entry, boolean showIcons) {
        int iconPart = showIcons ? (ICON_SIZE + ICON_TEXT_GAP) : 0;
        return PADDING + iconPart + (int) entry.textWidth() + PADDING;
    }

    /**
     * Resolves the colour of a Mono-mode separator line.
     *
     * <h2>1:1 оригинал (renderLineSeparators):</h2>
     * <ul>
     *   <li>!coloredSeparators → {@code colorWithAlpha(WHITE, 0.5)} = 0x80FFFFFF</li>
     *   <li>coloredSeparators && !gradient → accent colour</li>
     *   <li>coloredSeparators && gradient  → cycling gradient via System.currentTimeMillis</li>
     * </ul>
     *
     * @param index 0-based index of the separator (0 = between comp 0 and comp 1)
     * @param total total number of separators
     */
    private static int resolveSeparatorColor(
        @NotNull PlayerInfoHudSettings s,
        int index,
        int total
    ) {
        if (!s.coloredSeparators()) return SEP_DEFAULT;
        if (!s.separatorGradient()) return ACCENT_START;

        // Cycling gradient: phase shifts per-separator so they're not identical
        float phase = (float)((System.currentTimeMillis() % 3000L) / 3000.0)
            + (total > 0 ? (float) index / total : 0f);
        phase = phase % 1.0f;
        float t = phase < 0.5f ? phase * 2f : (1f - phase) * 2f;
        return lerpColor(ACCENT_START, ACCENT_END, t);
    }

    /**
     * Multiplies the alpha channel of a packed ARGB color by the given factor.
     * Used in Vertical mode to implement the chatHideAlpha fade.
     *
     * @param color  packed ARGB color
     * @param alpha  [0, 1] multiplier
     * @return adjusted ARGB color
     */
    private static int applyAlpha(int color, float alpha) {
        int a = (int)(((color >>> 24) & 0xFF) * alpha);
        return (color & 0x00FFFFFF) | (a << 24);
    }

    /**
     * Linear interpolation between two packed ARGB colours.
     */
    private static int lerpColor(int a, int b, float t) {
        int ar = (a >> 16) & 0xFF;
        int ag = (a >>  8) & 0xFF;
        int ab =  a        & 0xFF;
        int aa = (a >>> 24) & 0xFF;

        int br = (b >> 16) & 0xFF;
        int bg = (b >>  8) & 0xFF;
        int bb =  b        & 0xFF;
        int ba = (b >>> 24) & 0xFF;

        int r = ar + (int)((br - ar) * t);
        int g = ag + (int)((bg - ag) * t);
        int blue  = ab + (int)((bb - ab) * t);
        int alpha = aa + (int)((ba - aa) * t);

        return (alpha << 24) | (r << 16) | (g << 8) | blue;
    }

    /**
     * Resolves {@link PlayerInfoHudSettings} from the service registry.
     * Falls back to {@link #DEFAULT_SETTINGS} on any failure (logs once).
     */
    @NotNull
    private static PlayerInfoHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_SETTINGS;
            return core.services().get(PlayerInfoHudSettings.class).orElseGet(() -> {
                if (!missingSettingsWarned) {
                    missingSettingsWarned = true;
                    HoloLogger.warn(
                        "PlayerInfoHudRenderer: PlayerInfoHudSettings service missing; using defaults");
                }
                return DEFAULT_SETTINGS;
            });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error(
                    "PlayerInfoHudRenderer: failed to resolve PlayerInfoHudSettings; using defaults", e);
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
                        HoloLogger.warn("PlayerInfoHudRenderer: IconsHudSettings missing — using TEXT_COLOR for icons");
                    }
                    return DEFAULT_ICONS;
                });
        } catch (Exception e) {
            if (!missingIconsWarned) {
                missingIconsWarned = true;
                HoloLogger.error("PlayerInfoHudRenderer: failed to resolve IconsHudSettings", e);
            }
            return DEFAULT_ICONS;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // INNER RECORD
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Immutable snapshot of one rendered component (icon + pre-formatted text + pre-measured width).
     *
     * <p>Built fresh each frame so data is always current.
     * GC pressure is negligible: max 3 instances per frame.</p>
     */
    private record CompEntry(
        @NotNull Identifier icon,
        @NotNull String text,
        float textWidth
    ) {}
}
