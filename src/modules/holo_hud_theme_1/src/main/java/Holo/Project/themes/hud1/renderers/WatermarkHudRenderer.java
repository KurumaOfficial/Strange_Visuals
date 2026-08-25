/**
 * Watermark HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/Watermark.java):</h2>
 * <pre>
 * Mono style  — все компоненты в одной горизонтальной полосе с разделителями
 * Split style — каждый компонент в отдельном боксе
 * super("Watermark", 10, 10, 92, 16)  →  defaultX=10, defaultY=10
 * </pre>
 *
 * <h2>Компоненты (порядок фиксирован):</h2>
 * <pre>
 * 0: Icon        — логотип клиента (holo.png)
 * 1: Client Name — "Holo" с анимированным градиентом
 * 2: Role        — роль игрока из RoleService
 * 3: User        — имя игрока
 * 4: FPS         — счётчик кадров с интерполяцией
 * 5: Server IP   — адрес сервера / "Singleplayer"
 * 6: Ping        — задержка игрока
 * 7: Memory      — загрузка RAM в %
 * 8: CPU         — загрузка CPU в %
 * </pre>
 *
 * <h2>F021 (Icons) dependency:</h2>
 * <p>Базовый client icon ({@code holo.png}) уже рендерится через {@link Holo.Project.themes.hud1.resources.HudTextures#HOLO}.
 * TODO F021: подключить отдельные component-specific icons / IconsHudSettings через ServiceRegistry.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.IconsHudSettings;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.feature.settings.WatermarkHudSettings;
import Holo.Project.api.feature.settings.WatermarkStyle;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.themes.hud1.resources.HudTextures;
import com.sun.management.OperatingSystemMXBean;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.util.math.MatrixStack;
import org.jetbrains.annotations.NotNull;

import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class WatermarkHudRenderer implements HudElementRenderer {

    // ─────────────────────────────────────────────────────────── dimensions ──

    /**
     * Высота строки (компонента) в пикселях.
     * Оригинал: lineHeight = draggable.height = 16
     */
    private static final int LINE_HEIGHT     = 16;

    /**
     * Размер иконки клиента (holo.png) в пикселях — 1:1 оригинал: 10x10.
     */
    private static final int ICON_SIZE        = 10;

    /**
     * Горизонтальный/вертикальный паддинг внутри бокса.
     * Оригинал: padding = 5
     */
    private static final int PADDING         = 5;

    /**
     * Ширина разделителя между компонентами в Mono-режиме.
     * Оригинал: separatorSpacing = 10
     */
    private static final int SEPARATOR_WIDTH = 10;

    /** Радиус скругления боксов. Оригинал: {@code round(3.0F)}. */
    private static final int CORNER_RADIUS   = 3;

    /** Максимальная ширина watermark в пикселях. */
    private static final int MAX_WIDTH       = 300;

    // ──────────────────────────────────────────────────────────────── colors ──

    /** {@code ColorUtil.getRect(0.7F)} in DarkPalette. */
    private static final int   BG_COLOR         = 0xB21B1B22;
    /** {@code ColorUtil.getOutline()} in DarkPalette. */
    private static final int   OUTLINE_COLOR    = 0xFF3B3B42;
    /** {@code ColorUtil.getText()} in DarkPalette. */
    private static final int   TEXT_COLOR       = 0xFFD4D4D8;
    /** {@code ColorUtil.getOutline(0.75F, 0.5F)} — semi-transparent outline for separators. */
    private static final int   SEPARATOR_DEFAULT = 0x803B3B42;
    /** Fallback accent when ThemeColorService unavailable. {@code ColorUtil.getClientColor()}. */
    private static final int   ACCENT_FALLBACK   = 0xFFCC55FF;
    private static final float OUTLINE_THICKNESS = 2f;
    private static final float EDGE_SOFTNESS     = 1f;

    /** Дефолтные настройки (fallback когда WatermarkFeature ещё не загружен). */
    private static final WatermarkHudSettings DEFAULT_SETTINGS = new WatermarkHudSettings() {
        @Override public WatermarkStyle style() { return WatermarkStyle.MONO; }
        @Override public boolean showBackground() { return true; }
        @Override public boolean coloredSeparators() { return false; }
        @Override public boolean separatorGradient() { return false; }
        @Override public Set<String> activeComponents() { return Set.of("FPS"); }
    };

    private static boolean missingSettingsWarned;

    // F021 Icons fallback
    private static final IconsHudSettings DEFAULT_ICONS = new IconsHudSettings() {
        @Override public boolean isEnabled()    { return false; }
        @Override public boolean showIcons()    { return true; }
        @Override public boolean coloredIcons() { return false; }
        @Override public boolean iconGradient() { return false; }
        @Override public int     getIconColor() { return 0xFFFFFFFF; } // holo.png default = white
    };

    private static volatile boolean missingIconsWarned;

    // ─────────────────────────────────────────────────── HudElementRenderer ──

    @Override
    @NotNull
    public String elementId() {
        return "watermark";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Watermark (Theme 1)";
    }

    // ──────────────────────────────────────────────────────────────── render ──

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;

        WatermarkHudSettings settings = resolveSettings();
        List<ComponentEntry> components = buildActiveComponents(client, settings.activeComponents());
        if (components.isEmpty()) return;

        if (settings.style() == WatermarkStyle.MONO) {
            renderMono(ctx, x, y, components, settings);
        } else {
            renderSplit(ctx, x, y, components, settings);
        }
    }

    // ─────────────────────────────────────────────────────────── Mono style ──

    /**
     * Mono: один горизонтальный бокс, компоненты с разделителями.
     *
     * <p>Маппинг оригинала: {@code drawDraggable()} ветка {@code style != "Split"}</p>
     */
    private void renderMono(
        @NotNull DrawContext ctx,
        int x, int y,
        @NotNull List<ComponentEntry> components,
        @NotNull WatermarkHudSettings settings
    ) {
        FontRenderer font = Fonts.getSize(15, Fonts.Type.INTER_DEFAULT);
        int separatorCount = components.size() - 1;

        // Суммарная ширина: паддинг + компоненты + разделители
        int totalWidth = PADDING;
        for (ComponentEntry e : components) {
            totalWidth += measureWidth(font, e);
        }
        totalWidth += separatorCount * SEPARATOR_WIDTH + PADDING;
        totalWidth = Math.min(totalWidth, MAX_WIDTH);

        int bgH = LINE_HEIGHT + PADDING * 2;

        // Фон
        if (settings.showBackground()) {
            ShapeRenderer.drawRoundedRect(ctx.getMatrices(), x, y, totalWidth, bgH, CORNER_RADIUS, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(ctx.getMatrices(), x, y, totalWidth, bgH, CORNER_RADIUS, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);
        }

        // Рисуем компоненты
        int curX = x + PADDING;
        int textY = y + PADDING;
        MatrixStack matrices = ctx.getMatrices();
        // F021: цвет иконки через Icons module
        int iconColor = resolveIconSettings().getIconColor();

        for (int i = 0; i < components.size(); i++) {
            ComponentEntry entry = components.get(i);

            // Рисуем текст компонента
            drawComponentText(ctx, font, matrices, entry, curX, textY, iconColor);
            curX += measureWidth(font, entry);

            // Разделитель между компонентами
            if (i < separatorCount) {
                int sepX = curX + (SEPARATOR_WIDTH / 2);
                int sepColor = resolveSeparatorColor(settings, i, separatorCount);
                drawVerticalSeparator(ctx, sepX, y + 3, bgH - 6, sepColor);
                curX += SEPARATOR_WIDTH;
            }
        }
    }

    // ────────────────────────────────────────────────────────── Split style ──

    /**
     * Split: каждый компонент в собственном боксе.
     *
     * <p>Маппинг оригинала: {@code drawDraggable()} ветка {@code style == "Split"}</p>
     */
    private void renderSplit(
        @NotNull DrawContext ctx,
        int x, int y,
        @NotNull List<ComponentEntry> components,
        @NotNull WatermarkHudSettings settings
    ) {
        FontRenderer font = Fonts.getSize(15, Fonts.Type.INTER_DEFAULT);
        int curX = x;
        int boxH = LINE_HEIGHT + PADDING * 2;
        MatrixStack matrices = ctx.getMatrices();
        // F021
        int iconColor = resolveIconSettings().getIconColor();

        for (ComponentEntry entry : components) {
            int compW = measureWidth(font, entry) + PADDING * 2;

            if (settings.showBackground()) {
                ShapeRenderer.drawRoundedRect(ctx.getMatrices(), curX, y, compW, boxH, CORNER_RADIUS, BG_COLOR);
                ShapeRenderer.drawRoundedRectOutline(ctx.getMatrices(), curX, y, compW, boxH, CORNER_RADIUS, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);
            }

            drawComponentText(ctx, font, matrices, entry, curX + PADDING, y + PADDING, iconColor);
            curX += compW + 2;
        }
    }

    // ─────────────────────────────────────────────────────────── components ──

    /**
     * Строит список активных компонентов с их текущими значениями.
     * Порядок канонический: Icon → Client Name → Role → User → FPS → Server IP → Ping → Memory → CPU
     */
    @NotNull
    private List<ComponentEntry> buildActiveComponents(
        @NotNull MinecraftClient client,
        @NotNull Set<String> active
    ) {
        List<ComponentEntry> result = new ArrayList<>(9);

        // ── Client block ─────────────────────────────────────────────────────
        if (active.contains("Icon")) {
            // Иконка клиента — holo.png (ICON тип рисуется через HudTextures.drawIcon)
            result.add(new ComponentEntry("Icon", "Holo", ComponentType.ICON));
        }
        if (active.contains("Client Name")) {
            result.add(new ComponentEntry("Client Name", "Holo", ComponentType.GRADIENT));
        }
        if (active.contains("Role")) {
            String role = resolveRole(client);
            result.add(new ComponentEntry("Role", role, ComponentType.TEXT));
        }
        if (active.contains("User")) {
            String name = client.player != null ? client.player.getName().getString() : "Player";
            result.add(new ComponentEntry("User", name, ComponentType.TEXT));
        }

        // ── System block ─────────────────────────────────────────────────────
        if (active.contains("FPS")) {
            result.add(new ComponentEntry("FPS", getFps(client) + " FPS", ComponentType.TEXT));
        }
        if (active.contains("Server IP")) {
            result.add(new ComponentEntry("Server IP", getServerAddress(client), ComponentType.TEXT));
        }
        if (active.contains("Ping")) {
            result.add(new ComponentEntry("Ping", getPing(client) + "ms", ComponentType.TEXT));
        }
        if (active.contains("Memory")) {
            result.add(new ComponentEntry("Memory", getMemoryPercent() + "% RAM", ComponentType.TEXT));
        }
        if (active.contains("CPU")) {
            result.add(new ComponentEntry("CPU", getCpuPercent() + "% CPU", ComponentType.TEXT));
        }

        return result;
    }

    /** Рисует текстовую часть компонента. */
    private void drawComponentText(
        @NotNull DrawContext ctx,
        @NotNull FontRenderer font,
        @NotNull MatrixStack matrices,
        @NotNull ComponentEntry entry,
        int x, int y,
        int iconColor
    ) {
        if (entry.type() == ComponentType.ICON) {
            // Рисуем holo.png — центрировано по вертикали относительно LINE_HEIGHT
            // F021: цвет из Icons module (getIconColor())
            int iconY = y + (LINE_HEIGHT - ICON_SIZE) / 2;
            HudTextures.drawIcon(ctx, HudTextures.HOLO, x, iconY, ICON_SIZE, iconColor);
        } else if (entry.type() == ComponentType.GRADIENT) {
            // 1:1: darker(getClientColor()) → lighter(getClientColor()) (см. ClientNameComponent)
            int base = resolveAccentSolid();
            font.drawAnimatedGradientString(matrices, entry.text(), x, y, darkerColor(base), lighterColor(base));
        } else {
            font.drawString(matrices, entry.text(), x, y, TEXT_COLOR);
        }
    }

    // ─────────────────────────────────────────────────────────── separators ──

    /** Вертикальная линия-разделитель. */
    private static void drawVerticalSeparator(
        @NotNull DrawContext ctx, int x, int y, int height, int color
    ) {
        ctx.fill(x, y, x + 1, y + height, color);
    }

    /** Цвет разделителя в зависимости от настроек. 1:1 с {@code Watermark.renderLineSeparators()}. */
    private static int resolveSeparatorColor(
        @NotNull WatermarkHudSettings settings, int index, int total
    ) {
        if (!settings.coloredSeparators()) {
            // 1:1: ColorUtil.getOutline(0.75F, 0.5F)
            return SEPARATOR_DEFAULT;
        }
        if (!settings.separatorGradient()) {
            // 1:1: ColorUtil.getClientColor()
            return resolveAccentSolid();
        }
        // 1:1: ColorUtil.fade(8) — все разделители одного анимированного цвета
        return resolveAccentFade();
    }

    // ────────────────────────────────────────────────────────── measurement ──

    /** Ширина компонента в пикселях (только контент, без паддинга). */
    private static int measureWidth(@NotNull FontRenderer font, @NotNull ComponentEntry entry) {
        if (entry.type() == ComponentType.ICON) {
            return ICON_SIZE;
        }
        return (int) font.getStringWidth(entry.text());
    }

    // ───────────────────────────────────────────────────── data resolution ──

    private static String resolveRole(@NotNull MinecraftClient client) {
        // TODO: подключить RoleService когда будет реализован
        return "User";
    }

    private static int getFps(@NotNull MinecraftClient client) {
        return client.getCurrentFps();
    }

    private static String getServerAddress(@NotNull MinecraftClient client) {
        ServerInfo info = client.getCurrentServerEntry();
        if (info != null) {
            String addr = info.address;
            // Убираем порт :25565 если дефолтный
            int colonIdx = addr.lastIndexOf(':');
            if (colonIdx > 0 && addr.substring(colonIdx + 1).equals("25565")) {
                return addr.substring(0, colonIdx);
            }
            return addr;
        }
        return "Singleplayer";
    }

    private static int getPing(@NotNull MinecraftClient client) {
        if (client.player == null) return 0;
        ClientPlayNetworkHandler handler = client.getNetworkHandler();
        if (handler == null) return 0;
        PlayerListEntry entry = handler.getPlayerListEntry(client.player.getUuid());
        return entry != null ? entry.getLatency() : 0;
    }

    private static int getMemoryPercent() {
        Runtime rt = Runtime.getRuntime();
        long total = rt.totalMemory();
        long free  = rt.freeMemory();
        if (total == 0) return 0;
        return (int) ((total - free) * 100L / total);
    }

    /**
     * CPU-кэш — обновляется не чаще раза в секунду.
     *
     * <p><b>⚠️ Баг-фикс:</b> {@code getProcessCpuLoad()} — синхронный системный вызов JMX,
     * занимает несколько мс. При вызове каждый рендер-фрейм (~600/с) это роняло FPS
     * с 700 до 25. Кэш с TTL 1000 мс полностью устраняет просадку.</p>
     * TODO: в будущем вернутся к этой проблеме и сравнить с оригиналом
     */
    private static volatile int  cpuCachedPercent = 0;
    private static volatile long cpuLastSampleMs  = 0L;
    private static volatile boolean cpuMetricWarned = false;

    /** Загрузка CPU процесса (0-100%). Кэшируется на 1000 мс. */
    private static int getCpuPercent() {
        long now = System.currentTimeMillis();
        if (now - cpuLastSampleMs < 1_000L) return cpuCachedPercent;
        try {
            OperatingSystemMXBean osBean = (OperatingSystemMXBean)
                ManagementFactory.getOperatingSystemMXBean();
            double load = osBean.getProcessCpuLoad();
            cpuCachedPercent = load < 0 ? 0 : Math.min(100, (int) (load * 100));
        } catch (Exception e) {
            if (!cpuMetricWarned) {
                cpuMetricWarned = true;
                HoloLogger.warn("WatermarkHudRenderer: CPU metric unavailable, using 0%: {}", e.getMessage());
            }
            cpuCachedPercent = 0;
        }
        cpuLastSampleMs = now;
        return cpuCachedPercent;
    }

    // ─────────────────────────────────────────────────── settings resolution ──

    // F021
    private static IconsHudSettings resolveIconSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_ICONS;
            return core.services().get(IconsHudSettings.class).orElseGet(() -> {
                if (!missingIconsWarned) {
                    missingIconsWarned = true;
                    HoloLogger.warn("WatermarkHudRenderer: IconsHudSettings missing — using white for holo icon");
                }
                return DEFAULT_ICONS;
            });
        } catch (Exception e) {
            if (!missingIconsWarned) {
                missingIconsWarned = true;
                HoloLogger.error("WatermarkHudRenderer: failed to resolve IconsHudSettings", e);
            }
            return DEFAULT_ICONS;
        }
    }

    @NotNull
    private static WatermarkHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_SETTINGS;
            return core.services().get(WatermarkHudSettings.class).orElseGet(() -> {
                if (!missingSettingsWarned) {
                    missingSettingsWarned = true;
                    HoloLogger.warn("WatermarkHudRenderer: WatermarkHudSettings service is missing; using defaults");
                }
                return DEFAULT_SETTINGS;
            });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error("WatermarkHudRenderer: failed to resolve WatermarkHudSettings; using defaults", e);
            }
            return DEFAULT_SETTINGS;
        }
    }

    // ──────────────────────────────────────────────────────────── utilities ──

    // ─────────────────────────── theme colour service helpers ──────────────────

    /**
     * Resolves ThemeColorService via HoloCoreAccessor.
     */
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
     * 1:1: {@code ColorUtil.getClientColor()} — current accent colour.
     */
    private static int resolveAccentSolid() {
        ThemeColorService svc = resolveThemeColorService();
        return svc != null ? svc.getClientColor(ThemeType.HUD, "theme1") : ACCENT_FALLBACK;
    }

    /**
     * 1:1: {@code ColorUtil.fade(8)} — animated accent at offset 8.
     */
    private static int resolveAccentFade() {
        ThemeColorService svc = resolveThemeColorService();
        return svc != null ? svc.getClientColorFade(ThemeType.HUD, "theme1", 8) : ACCENT_FALLBACK;
    }

    /**
     * Darkens ARGB color by ~10%. 1:1: {@code ColorUtil.darker(hex, 1)}.
     */
    private static int darkerColor(int c) {
        int r = (c >> 16) & 0xFF, g = (c >> 8) & 0xFF, b = c & 0xFF;
        return (c & 0xFF000000) | ((r - r / 10) << 16) | ((g - g / 10) << 8) | (b - b / 10);
    }

    /**
     * Lightens ARGB color by ~10% towards white. 1:1: {@code ColorUtil.lighter(hex, 1)}.
     */
    private static int lighterColor(int c) {
        int r = (c >> 16) & 0xFF, g = (c >> 8) & 0xFF, b = c & 0xFF;
        return (c & 0xFF000000) | ((r + (255 - r) / 10) << 16) | ((g + (255 - g) / 10) << 8) | (b + (255 - b) / 10);
    }

    // ─────────────────────────────────────────────────── inner record types ──

    private enum ComponentType { TEXT, GRADIENT, ICON }

    private record ComponentEntry(String id, String text, ComponentType type) {}
}
