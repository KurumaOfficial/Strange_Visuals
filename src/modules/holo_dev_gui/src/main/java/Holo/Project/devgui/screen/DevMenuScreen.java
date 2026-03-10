/**
 * Dev Menu Screen — улучшенный экран для разработчиков.
 *
 * <p>Функционал:</p>
 * <ul>
 *   <li>Список фич с toggle и цветными кнопками ON/OFF</li>
 *   <li>Статусы фич (OK/DEGRADED/FAILED) с иконками</li>
 *   <li>Диагностика модулей</li>
 *   <li>Полоса статуса внизу (кол-во модулей, фич, время обновления)</li>
 *   <li>Скролл с границами и визуальным индикатором</li>
 *   <li>Панель настроек фичи (ПКМ по фиче)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.screen;

import Holo.Project.api.HoloApiVersion;
import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.devgui.widget.FeatureSettingsPanel;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class DevMenuScreen extends Screen {

    // ═══════════════════════════════════════════════════════════════════════════════
    // LAYOUT CONSTANTS
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final int PADDING = 12;
    private static final int LINE_HEIGHT = 14;
    private static final int SECTION_GAP = 8;          // Отступ между заголовком секции и контентом
    private static final int ITEM_GAP = 4;             // Отступ между элементами списка
    private static final int PANEL_RADIUS = 4;         // Скругление углов панелей
    private static final int TOP_BAR_HEIGHT = 28;      // Высота верхней панели с кнопками
    private static final int STATUS_BAR_HEIGHT = 18;   // Высота нижней статус-полосы
    private static final int CONTENT_TOP = TOP_BAR_HEIGHT + PADDING; // Y начала контента

    // ═══════════════════════════════════════════════════════════════════════════════
    // COLORS — палитра
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final int BG_OVERLAY      = 0xD0080A0E;   // Фон экрана (полупрозрачный тёмный)
    private static final int PANEL_BG        = 0xB8111318;   // Фон панелей
    private static final int PANEL_BORDER    = 0x40303840;   // Граница панелей
    private static final int HEADER_TEXT     = 0xFFFFFFFF;   // Заголовки секций
    private static final int SECTION_TITLE   = 0xFFCCCCCC;   // Подзаголовки
    private static final int DIM_TEXT        = 0xFF606878;   // Тёмный текст (версии, etc.)
    private static final int TITLE_ACCENT    = 0xFF4FC3F7;   // Акцент заголовка (голубой)
    private static final int TITLE_DIM       = 0xFF5A6A7A;   // Приглушённая часть заголовка

    private static final int STATUS_OK       = 0xFF4CAF50;   // Зелёный
    private static final int STATUS_WARN     = 0xFFFFB74D;   // Жёлтый-оранж
    private static final int STATUS_FAIL     = 0xFFF44336;   // Красный

    private static final int BTN_ON_BG       = 0xFF2E7D32;   // Фон кнопки ON
    private static final int BTN_ON_HOVER    = 0xFF388E3C;   // Фон кнопки ON (hover)
    private static final int BTN_OFF_BG      = 0xFF424242;   // Фон кнопки OFF
    private static final int BTN_OFF_HOVER   = 0xFF616161;   // Фон кнопки OFF (hover)
    private static final int BTN_TEXT        = 0xFFFFFFFF;   // Текст кнопок

    private static final int SCROLLBAR_BG    = 0x30303840;   // Фон полосы скролла
    private static final int SCROLLBAR_THUMB = 0x804FC3F7;   // Бегунок скролла

    private static final int SELECTED_BG     = 0x30FFFFFF;   // Фон выбранной фичи

    // ═══════════════════════════════════════════════════════════════════════════════
    // STATE
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Кэш данных для отображения */
    private List<FeatureDisplayData> featureData = new ArrayList<>();
    private List<ModuleDisplayData> moduleData = new ArrayList<>();

    /** Scroll offset для правой панели (Features) */
    private int scrollOffset = 0;
    /** Максимально допустимый scroll (вычисляется при рендере) */
    private int maxScrollOffset = 0;

    /** Время последнего обновления данных (для статус-полосы) */
    private long lastRefreshTime = 0;

    /** Текущая мышь (для hover кнопок) */
    private int currentMouseX = 0;
    private int currentMouseY = 0;

    /** Панель настроек фичи */
    private final FeatureSettingsPanel settingsPanel = new FeatureSettingsPanel();

    /** Индекс выбранной фичи (-1 если ничего не выбрано) */
    private int selectedFeatureIndex = -1;

    @Nullable
    private ServiceRegistry services;

    /** Сервис для управления фичами (через API) */
    @Nullable
    private FeatureManagerService featureManagerService;

    public DevMenuScreen() {
        super(Text.literal("Holo Dev Menu"));
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INIT
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    protected void init() {
        super.init();

        refreshData();
        addRefreshButton();
        addCloseButton();
    }

    private void addRefreshButton() {
        addDrawableChild(ButtonWidget.builder(Text.literal("↻ Refresh"), button -> {
            refreshData();
            clearAndInit();
        })
            .dimensions(PADDING + 220, 4, 70, 20)
            .build());
    }

    private void addCloseButton() {
        addDrawableChild(ButtonWidget.builder(Text.literal("✕ Close"), button -> close())
            .dimensions(width - PADDING - 70, 4, 70, 20)
            .build());
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // DATA REFRESH
    // ═══════════════════════════════════════════════════════════════════════════════

    private void refreshData() {
        featureData.clear();
        moduleData.clear();
        scrollOffset = 0;
        lastRefreshTime = System.currentTimeMillis();

        // Собираем данные о модулях
        FabricLoader.getInstance().getAllMods().stream()
            .filter(mod -> mod.getMetadata().getId().startsWith("holo_"))
            .sorted(Comparator.comparing(mod -> mod.getMetadata().getId()))
            .forEach(mod -> {
                moduleData.add(new ModuleDisplayData(
                    mod.getMetadata().getId(),
                    mod.getMetadata().getVersion().getFriendlyString(),
                    HealthStatus.ok()
                ));
            });

        // Собираем данные о фичах
        try {
            collectFeaturesViaService();
        } catch (Exception e) {
            featureData.add(new FeatureDisplayData(
                "no_features",
                "No features loaded",
                false,
                HealthStatus.degraded("FeatureManagerService not accessible"),
                null
            ));
        }

        // Сбрасываем выбор и панель
        selectedFeatureIndex = -1;
        settingsPanel.close();
    }

    /**
     * Собирает данные о фичах через FeatureManagerService (API).
     *
     * <p>Использует типобезопасный доступ через интерфейс из holo_api
     * вместо reflection на конкретную реализацию из holo_core.</p>
     */
    private void collectFeaturesViaService() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null) {
            featureData.add(new FeatureDisplayData(
                "error",
                "HoloCoreAccessor is null",
                false,
                HealthStatus.failed("Accessor not set"),
                null
            ));
            return;
        }

        if (!core.isInitialized()) {
            featureData.add(new FeatureDisplayData(
                "error",
                "Holo Core not initialized",
                false,
                HealthStatus.failed("Core not ready"),
                null
            ));
            return;
        }

        ServiceRegistry registry = core.services();
        if (registry == null) {
            featureData.add(new FeatureDisplayData(
                "error",
                "ServiceRegistry is null",
                false,
                HealthStatus.failed("No registry"),
                null
            ));
            return;
        }

        // Используем типобезопасный интерфейс из holo_api
        Optional<FeatureManagerService> fmOpt = registry.get(FeatureManagerService.class);

        if (fmOpt.isEmpty()) {
            featureData.add(new FeatureDisplayData(
                "error",
                "FeatureManagerService not available",
                false,
                HealthStatus.failed("Service not registered"),
                null
            ));
            return;
        }

        featureManagerService = fmOpt.get();

        Collection<Feature> features = featureManagerService.getAllFeatures();

        for (Feature feature : features) {
            HealthStatus status = featureManagerService.getFeatureStatus(feature.id());

            featureData.add(new FeatureDisplayData(
                feature.id(),
                feature.displayName(),
                feature.settings().enabled().isEnabled(),
                status != null ? status : HealthStatus.ok(),
                feature
            ));
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDER
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderOverview(context, mouseX, mouseY, delta);
    }

    private void renderOverview(DrawContext context, int mouseX, int mouseY, float delta) {
        currentMouseX = mouseX;
        currentMouseY = mouseY;

        // ── Глухой тёмный фон (blur отключён через пустой renderBackground) ──
        context.fill(0, 0, width, height, BG_OVERLAY);

        // ── Верхняя полоса фона ────────────────────────────────────────────────
        context.fill(0, 0, width, TOP_BAR_HEIGHT, 0xC0101318);
        context.fill(0, TOP_BAR_HEIGHT - 1, width, TOP_BAR_HEIGHT, PANEL_BORDER);

        // ── Заголовок по центру верхней полосы ─────────────────────────────────
        renderTitle(context);

        // ── Левая панель: Модули ───────────────────────────────────────────────
        int leftPanelWidth = width / 2 - PADDING - PADDING / 2;
        int leftPanelX = PADDING;
        renderPanel(context, leftPanelX, CONTENT_TOP, leftPanelWidth, height - CONTENT_TOP - STATUS_BAR_HEIGHT - PADDING);
        renderModules(context, leftPanelX + PADDING, CONTENT_TOP + PADDING);

        // ── Правая панель: Features ────────────────────────────────────────────
        // Если панель настроек открыта, сужаем панель фич
        int settingsPanelWidth = settingsPanel.isVisible() ? Math.min(280, width / 3) : 0;
        int rightPanelX = width / 2 + PADDING / 2;
        int rightPanelWidth = width - rightPanelX - PADDING - (settingsPanelWidth > 0 ? settingsPanelWidth + PADDING : 0);
        int panelContentHeight = height - CONTENT_TOP - STATUS_BAR_HEIGHT - PADDING;
        renderPanel(context, rightPanelX, CONTENT_TOP, rightPanelWidth, panelContentHeight);

        // Вычисляем maxScrollOffset перед рендером фич
        computeMaxScroll(panelContentHeight - PADDING * 2 - LINE_HEIGHT - SECTION_GAP);
        // Клэмп scroll
        scrollOffset = Math.max(0, Math.min(scrollOffset, maxScrollOffset));

        // Рендер фич с clip (чтобы не выходили за панель)
        int clipTop = CONTENT_TOP + PADDING + LINE_HEIGHT + SECTION_GAP;
        int clipBottom = CONTENT_TOP + panelContentHeight - PADDING;
        context.enableScissor(rightPanelX + PADDING, clipTop, rightPanelX + rightPanelWidth - PADDING, clipBottom);
        renderFeatures(context, rightPanelX + PADDING, CONTENT_TOP + PADDING);
        context.disableScissor();

        // Полоса скролла (если есть что скроллить)
        if (maxScrollOffset > 0) {
            renderScrollBar(context, rightPanelX + rightPanelWidth - 6, clipTop, clipBottom, panelContentHeight - PADDING * 2 - LINE_HEIGHT - SECTION_GAP);
        }

        // ── Панель настроек фичи ──────────────────────────────────────────────
        if (settingsPanel.isVisible()) {
            settingsPanel.render(context, mouseX, mouseY);
        }

        // ── Нижняя статус-полоса ──────────────────────────────────────────────
        renderStatusBar(context);

        // ── Стандартный рендер (кнопки и т.д.) ────────────────────────────────
        super.render(context, mouseX, mouseY, delta);
    }

    private boolean resolveCoreServices() {
        if (services != null) {
            return true;
        }

        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return false;
        }

        try {
            services = core.services();
            return true;
        } catch (Exception e) {
            HoloLogger.debug("Failed to resolve core services in DevMenuScreen: {}", e.getMessage());
            return false;
        }
    }

    // ─── Заголовок ─────────────────────────────────────────────────────────────

    private void renderTitle(DrawContext context) {
        // "HOLO" — акцент, "DEV MENU" — приглушённо
        String accent = "HOLO";
        String rest = " DEV MENU";
        int accentWidth = textRenderer.getWidth(accent);
        int totalWidth = textRenderer.getWidth(accent + rest);
        int startX = (width - totalWidth) / 2;
        int y = (TOP_BAR_HEIGHT - LINE_HEIGHT) / 2;

        context.drawTextWithShadow(textRenderer, accent, startX, y, TITLE_ACCENT);
        context.drawTextWithShadow(textRenderer, rest, startX + accentWidth, y, TITLE_DIM);

        // Версия справа от центра-заголовка
        String version = "v" + HoloApiVersion.VERSION;
        context.drawTextWithShadow(textRenderer, version, startX + totalWidth + 8, y, DIM_TEXT);
    }

    // ─── Панель (фон + border) ─────────────────────────────────────────────────

    private void renderPanel(DrawContext context, int x, int y, int w, int h) {
        // Фон панели
        context.fill(x, y, x + w, y + h, PANEL_BG);
        // Border — 1px по периметру
        context.fill(x, y, x + w, y + 1, PANEL_BORDER);                 // top
        context.fill(x, y + h - 1, x + w, y + h, PANEL_BORDER);         // bottom
        context.fill(x, y, x + 1, y + h, PANEL_BORDER);                 // left
        context.fill(x + w - 1, y, x + w, y + h, PANEL_BORDER);         // right
    }

    // ─── Модули ────────────────────────────────────────────────────────────────

    private void renderModules(DrawContext context, int x, int y) {
        // Заголовок секции
        context.drawTextWithShadow(textRenderer, "MODULES", x, y, SECTION_TITLE);
        y += LINE_HEIGHT + SECTION_GAP;

        if (moduleData.isEmpty()) {
            context.drawTextWithShadow(textRenderer, "No modules found", x + 4, y, DIM_TEXT);
            return;
        }

        for (ModuleDisplayData module : moduleData) {
            // Иконка статуса
            String icon = getStatusIcon(module.status);
            int iconColor = getStatusColor(module.status);
            context.drawTextWithShadow(textRenderer, icon, x, y, iconColor);

            // ID модуля
            int idX = x + textRenderer.getWidth(icon) + 5;
            context.drawTextWithShadow(textRenderer, module.id, idX, y, HEADER_TEXT);

            // Версия (приглушённо, правее)
            int versionX = idX + textRenderer.getWidth(module.id) + 6;
            context.drawTextWithShadow(textRenderer, "v" + module.version, versionX, y, DIM_TEXT);

            y += LINE_HEIGHT + ITEM_GAP;
        }
    }

    // ─── Features ──────────────────────────────────────────────────────────────

    private void renderFeatures(DrawContext context, int x, int y) {
        // Заголовок секции
        context.drawTextWithShadow(textRenderer, "FEATURES (RMB for settings)", x, y, SECTION_TITLE);
        y += LINE_HEIGHT + SECTION_GAP;

        // Сдвиг по скролл
        y -= scrollOffset;

        int settingsPanelWidth = settingsPanel.isVisible() ? Math.min(280, width / 3) : 0;
        int rightPanelX = width / 2 + PADDING / 2;
        int rightPanelWidth = width - rightPanelX - PADDING - (settingsPanelWidth > 0 ? settingsPanelWidth + PADDING : 0);

        for (int i = 0; i < featureData.size(); i++) {
            FeatureDisplayData feature = featureData.get(i);

            // Подсветка выбранной фичи
            if (i == selectedFeatureIndex) {
                context.fill(x - 4, y - 2, x + rightPanelWidth - PADDING * 2 + 4, y + LINE_HEIGHT + ITEM_GAP + 2, SELECTED_BG);
            }

            // Иконка статуса
            String icon = getStatusIcon(feature.status);
            int iconColor = getStatusColor(feature.status);
            context.drawTextWithShadow(textRenderer, icon, x, y, iconColor);

            // Имя фичи
            int nameX = x + textRenderer.getWidth(icon) + 5;
            context.drawTextWithShadow(textRenderer, feature.displayName, nameX, y, HEADER_TEXT);

            // Кнопка ON/OFF (рисуем вручную для цветного различия)
            int btnX = nameX + textRenderer.getWidth(feature.displayName) + 10;
            renderToggleButton(context, btnX, y - 2, feature, i);

            y += LINE_HEIGHT + ITEM_GAP + 4; // Чуть больше промежуток для кнопок
        }
    }

    // ─── Toggle-кнопка (ручной рендер для цвета) ──────────────────────────────

    private static final int TOGGLE_W = 46;
    private static final int TOGGLE_H = 18;

    private void renderToggleButton(DrawContext context, int x, int y, FeatureDisplayData feature, int index) {
        // Рендерим кнопку даже если featureManagerService == null — просто будет неактивной
        boolean canToggle = featureManagerService != null;

        boolean hovered = currentMouseX >= x && currentMouseX < x + TOGGLE_W
                       && currentMouseY >= y && currentMouseY < y + TOGGLE_H;

        int bgColor;
        if (feature.enabled) {
            bgColor = hovered && canToggle ? BTN_ON_HOVER : BTN_ON_BG;
        } else {
            bgColor = hovered && canToggle ? BTN_OFF_HOVER : BTN_OFF_BG;
        }

        // Фон кнопки
        context.fill(x, y, x + TOGGLE_W, y + TOGGLE_H, bgColor);
        // Border кнопки
        int borderColor = hovered ? 0x60505060 : 0x40303840;
        context.fill(x, y, x + TOGGLE_W, y + 1, borderColor);
        context.fill(x, y + TOGGLE_H - 1, x + TOGGLE_W, y + TOGGLE_H, borderColor);
        context.fill(x, y, x + 1, y + TOGGLE_H, borderColor);
        context.fill(x + TOGGLE_W - 1, y, x + TOGGLE_W, y + TOGGLE_H, borderColor);

        // Текст центрированно
        String label = feature.enabled ? "ON" : "OFF";
        int labelW = textRenderer.getWidth(label);
        int labelX = x + (TOGGLE_W - labelW) / 2;
        int labelY = y + (TOGGLE_H - LINE_HEIGHT) / 2;
        context.drawTextWithShadow(textRenderer, label, labelX, labelY, BTN_TEXT);
    }

    // ─── Scroll Bar ────────────────────────────────────────────────────────────

    private void renderScrollBar(DrawContext context, int x, int trackTop, int trackBottom, int contentHeight) {
        int trackHeight = trackBottom - trackTop;
        if (trackHeight <= 0) return;

        // Фон трека
        context.fill(x, trackTop, x + 4, trackBottom, SCROLLBAR_BG);

        // Размер и позиция бегунка
        float ratio = (float) trackHeight / (contentHeight + maxScrollOffset);
        int thumbHeight = Math.max(16, (int) (trackHeight * ratio));
        int thumbMaxY = trackHeight - thumbHeight;
        int thumbY = maxScrollOffset > 0
            ? trackTop + (int) ((float) scrollOffset / maxScrollOffset * thumbMaxY)
            : trackTop;

        // Бегунок
        context.fill(x, thumbY, x + 4, thumbY + thumbHeight, SCROLLBAR_THUMB);
    }

    // ─── Status Bar ────────────────────────────────────────────────────────────

    private void renderStatusBar(DrawContext context) {
        int y = height - STATUS_BAR_HEIGHT;

        // Фон полосы
        context.fill(0, y, width, height, 0xC0101318);
        // Верхняя граница
        context.fill(0, y, width, y + 1, PANEL_BORDER);

        int textY = y + (STATUS_BAR_HEIGHT - LINE_HEIGHT) / 2;

        // Левая часть: количества
        int okCount = (int) featureData.stream().filter(f -> f.status().status() == HealthStatus.Status.OK).count();
        int warnCount = (int) featureData.stream().filter(f -> f.status().status() == HealthStatus.Status.DEGRADED).count();
        int failCount = (int) featureData.stream().filter(f -> f.status().status() == HealthStatus.Status.FAILED).count();

        String left = "Modules: " + moduleData.size() + "  |  Features: " + featureData.size();
        context.drawTextWithShadow(textRenderer, left, PADDING, textY, DIM_TEXT);

        // Статус-пилюли (OK / WARN / FAIL)
        int pillX = PADDING + textRenderer.getWidth(left) + 16;

        if (okCount > 0) {
            pillX = renderStatusPill(context, pillX, textY, "OK " + okCount, STATUS_OK);
        }
        if (warnCount > 0) {
            pillX = renderStatusPill(context, pillX, textY, "WARN " + warnCount, STATUS_WARN);
        }
        if (failCount > 0) {
            pillX = renderStatusPill(context, pillX, textY, "FAIL " + failCount, STATUS_FAIL);
        }

        // Правая часть: время обновления
        long elapsed = (System.currentTimeMillis() - lastRefreshTime) / 1000;
        String updated = "Updated " + elapsed + "s ago";

        String themeInfo = buildThemeInfo();
        if (themeInfo != null && !themeInfo.isBlank()) {
            int themeX = width - PADDING - textRenderer.getWidth(themeInfo);
            context.drawTextWithShadow(textRenderer, themeInfo, themeX, textY, DIM_TEXT);

            int updatedX = themeX - 12 - textRenderer.getWidth(updated);
            if (updatedX > PADDING + textRenderer.getWidth(left) + 12) {
                context.drawTextWithShadow(textRenderer, updated, updatedX, textY, DIM_TEXT);
            }
        } else {
            int rightX = width - PADDING - textRenderer.getWidth(updated);
            context.drawTextWithShadow(textRenderer, updated, rightX, textY, DIM_TEXT);
        }
    }

    /**
     * Рендерит пилюлю-тег с цветным фоном.
     * @return X после пилюли (для следующей)
     */
    private int renderStatusPill(DrawContext context, int x, int textY, String label, int color) {
        int pillPad = 4;
        int labelW = textRenderer.getWidth(label);
        int pillW = labelW + pillPad * 2;
        int pillH = LINE_HEIGHT + 2;
        int pillY = textY - 1;

        // Полупрозрачный фон цвета
        int bgColor = (color & 0x00FFFFFF) | 0x30000000;
        context.fill(x, pillY, x + pillW, pillY + pillH, bgColor);

        // Текст
        context.drawTextWithShadow(textRenderer, label, x + pillPad, textY, color);

        return x + pillW + 6; // 6 — зазор между пилюлями
    }

    @Nullable
    private String buildThemeInfo() {
        if (!resolveCoreServices()) {
            return null;
        }

        ThemeManagerService themeManager = services.get(ThemeManagerService.class).orElse(null);
        if (themeManager == null) {
            return null;
        }

        String guiId = themeManager.getActiveGuiThemeId();
        String hudId = themeManager.getActiveHudThemeId();

        String guiLabel = guiId;
        if (guiId != null) {
            guiLabel = themeManager.getGuiTheme(guiId)
                .map(theme -> theme.displayName() + " (" + theme.id() + ")")
                .orElse(guiId);
        }

        String hudLabel = hudId;
        if (hudId != null) {
            hudLabel = themeManager.getHudTheme(hudId)
                .map(theme -> theme.displayName() + " (" + theme.id() + ")")
                .orElse(hudId);
        }

        if (guiLabel == null && hudLabel == null) {
            return null;
        }

        if (guiLabel == null) {
            guiLabel = "<none>";
        }
        if (hudLabel == null) {
            hudLabel = "<none>";
        }

        return "GUI: " + guiLabel + " | HUD: " + hudLabel;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SCROLL & INTERACTIONS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Вычисляет maxScrollOffset на основе количества фич и доступной высоты.
     */
    private void computeMaxScroll(int availableHeight) {
        int totalFeatureHeight = featureData.size() * (LINE_HEIGHT + ITEM_GAP + 4);
        maxScrollOffset = Math.max(0, totalFeatureHeight - availableHeight);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        // Сначала проверяем панель настроек
        if (settingsPanel.isVisible() && settingsPanel.mouseScrolled(mouseX, mouseY, verticalAmount)) {
            return true;
        }

        // Скролл только если мышь над правой панелью
        int rightPanelX = width / 2 + PADDING / 2;
        if (mouseX >= rightPanelX) {
            scrollOffset -= (int) (verticalAmount * 12);
            scrollOffset = Math.max(0, Math.min(scrollOffset, maxScrollOffset));
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Сначала проверяем панель настроек
        if (settingsPanel.isVisible()) {
            if (settingsPanel.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }

        int rightPanelX = width / 2 + PADDING / 2;
        int x = rightPanelX + PADDING;
        int y = CONTENT_TOP + PADDING + LINE_HEIGHT + SECTION_GAP - scrollOffset;

        // ЛКМ — toggle фичи
        if (button == 0 && featureManagerService != null) {
            for (int i = 0; i < featureData.size(); i++) {
                FeatureDisplayData feature = featureData.get(i);
                String icon = getStatusIcon(feature.status);
                int nameX = x + textRenderer.getWidth(icon) + 5;
                int btnX = nameX + textRenderer.getWidth(feature.displayName) + 10;

                if (mouseX >= btnX && mouseX < btnX + TOGGLE_W
                 && mouseY >= y - 2 && mouseY < y - 2 + TOGGLE_H) {
                    toggleFeature(i);
                    return true;
                }
                y += LINE_HEIGHT + ITEM_GAP + 4;
            }
        }

        // ПКМ — открыть настройки фичи
        if (button == 1) {
            y = CONTENT_TOP + PADDING + LINE_HEIGHT + SECTION_GAP - scrollOffset;
            int featureRowHeight = LINE_HEIGHT + ITEM_GAP + 4;

            for (int i = 0; i < featureData.size(); i++) {
                FeatureDisplayData feature = featureData.get(i);
                if (feature.feature != null) {
                    // Проверяем клик по всей строке фичи
                    if (mouseX >= rightPanelX && mouseX < width - PADDING &&
                        mouseY >= y - 2 && mouseY < y + featureRowHeight - 4) {
                        openFeatureSettings(i);
                        return true;
                    }
                }
                y += featureRowHeight;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (settingsPanel.mouseReleased(mouseX, mouseY, button)) {
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (settingsPanel.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    /**
     * Переключает состояние фичи через FeatureManagerService.
     */
    private void toggleFeature(int index) {
        if (index < 0 || index >= featureData.size()) return;

        FeatureDisplayData data = featureData.get(index);
        if (data == null || data.id == null) return;

        if (featureManagerService == null) return;

        boolean newState = featureManagerService.toggle(data.id);

        featureData.set(index, new FeatureDisplayData(
            data.id,
            data.displayName,
            newState,
            data.status,
            data.feature
        ));
    }

    /**
     * Открывает панель настроек для фичи.
     */
    private void openFeatureSettings(int index) {
        if (index < 0 || index >= featureData.size()) return;

        FeatureDisplayData data = featureData.get(index);
        if (data == null || data.feature == null) return;

        selectedFeatureIndex = index;

        // Панель настроек справа от списка фич
        int panelWidth = Math.min(280, width / 3);
        int panelX = width - PADDING - panelWidth;
        int panelY = CONTENT_TOP;
        int panelHeight = height - CONTENT_TOP - STATUS_BAR_HEIGHT - PADDING;

        settingsPanel.setBounds(panelX, panelY, panelWidth, panelHeight);
        settingsPanel.setFeature(data.feature);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    private String getStatusIcon(HealthStatus status) {
        return switch (status.status()) {
            case OK      -> "✓";
            case DEGRADED -> "⚠";
            case FAILED   -> "✗";
        };
    }

    private int getStatusColor(HealthStatus status) {
        return switch (status.status()) {
            case OK       -> STATUS_OK;
            case DEGRADED -> STATUS_WARN;
            case FAILED   -> STATUS_FAIL;
        };
    }


    /**
     * Переопределяем пустым — иначе super.render() вызывает стандартный blur
     * поверх всего что мы уже нарисовали. Наш фон рисуется руками в render().
     */
    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        // Пусто — фон рисуется в render() до super.render()
    }

    @Override
    public boolean shouldPause() {
        return true;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // DATA CLASSES
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Данные фичи для отображения.
     *
     * <p>Не хранит ссылку на FeatureManager — все операции выполняются
     * через FeatureManagerService (API).</p>
     */
    private record FeatureDisplayData(
        String id,
        String displayName,
        boolean enabled,
        HealthStatus status,
        Feature feature
    ) {}

    private record ModuleDisplayData(
        String id,
        String version,
        HealthStatus status
    ) {}
}
