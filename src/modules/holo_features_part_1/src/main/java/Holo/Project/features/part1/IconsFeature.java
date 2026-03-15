/**
 * Icons Feature — управление отображением и цветом иконок в HUD.
 *
 * <h2>Маппинг 1:1 с оригиналом (Icons.java):</h2>
 * <ul>
 *   <li>Категория: ModuleCategory.HUD → FeatureCategory.CLIENT</li>
 *   <li>Включён по умолчанию: false (1:1 оригинал)</li>
 *   <li>{@code showIcons}    — показывать иконки, default=true</li>
 *   <li>{@code coloredIcons} — цветные иконки, default=true</li>
 *   <li>{@code iconGradient} — fade-градиент цвета, default=true (visible: coloredIcons)</li>
 * </ul>
 *
 * <h2>Логика цвета иконок:</h2>
 * <pre>
 * !coloredIcons                  → 0xFFCCCCCC (стандартный текстовый)
 * coloredIcons &amp;&amp; iconGradient   → ThemeColorService.getClientColorFade(HUD, "theme1", 8)
 * coloredIcons &amp;&amp; !iconGradient  → ThemeColorService.getClientColor(HUD, "theme1")
 * </pre>
 *
 * <h2>Интеграция:</h2>
 * <p>Регистрирует себя как {@link IconsHudSettings} в ServiceRegistry.
 * HUD-рендереры (Notifications, Inventory, CoolDowns, PlayerInfo, Watermark)
 * получают настройки через {@code HoloCoreAccessor → services().get(IconsHudSettings.class)}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part1;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.settings.IconsHudSettings;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IconsFeature implements Feature, IconsHudSettings {

    // ─── Текстовый цвет иконок (fallback когда coloredIcons=false) ───────────────
    /** 1:1: ColorUtil.getText() = 0xFFCCCCCC */
    private static final int TEXT_COLOR = 0xFFCCCCCC;

    /** Fallback цвет акцента когда ThemeColorService недоступен. */
    private static final int ACCENT_FALLBACK = 0xFFCC55FF;

    // ─── State ────────────────────────────────────────────────────────────────────
    private final IconsFeatureSettings settings = new IconsFeatureSettings();

    /** ThemeColorService, заполняется в onRegister(). */
    @Nullable
    private ThemeColorService colorService;
    private boolean colorServiceWarned;

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "icons";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Icons";
    }

    @Override
    @NotNull
    public String description() {
        return "Control visibility and color of HUD icons";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        return FeatureCategory.CLIENT;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        // Регистрируем себя как IconsHudSettings для рендереров
        ctx.services().register(IconsHudSettings.class, this);

        // Кэшируем ThemeColorService — нужен для getIconColor()
        colorService = ctx.services().get(ThemeColorService.class).orElse(null);
        if (colorService == null) {
            HoloLogger.warn("[IconsFeature] ThemeColorService not found — icon color will use fallback " +
                    String.format("0x%08X", ACCENT_FALLBACK));
        }
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Иконки не требуют активации — рендереры проверяют isEnabled() напрямую
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // Нет ресурсов для освобождения
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // Логика иконок не требует tick
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Icons не рисует собственный HUD — управляет иконками других элементов
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ICONS HUD SETTINGS INTERFACE (для рендереров)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * {@inheritDoc}
     *
     * <p>1:1: проверяет что модуль включён.</p>
     */
    @Override
    public boolean isEnabled() {
        return settings.enabled().isEnabled();
    }

    /**
     * {@inheritDoc}
     *
     * <p>1:1: {@code showIcons.isValue()}.</p>
     */
    @Override
    public boolean showIcons() {
        return settings.showIcons().isEnabled();
    }

    /**
     * {@inheritDoc}
     *
     * <p>1:1: {@code coloredIcons.isValue()}.</p>
     */
    @Override
    public boolean coloredIcons() {
        return settings.coloredIcons().isEnabled();
    }

    /**
     * {@inheritDoc}
     *
     * <p>1:1: {@code iconGradient.isValue()}.</p>
     */
    @Override
    public boolean iconGradient() {
        return settings.iconGradient().isEnabled();
    }

    /**
     * {@inheritDoc}
     *
     * <h3>Алгоритм (1:1 с оригинальным ColorUtil.getIconColor()):</h3>
     * <ol>
     *   <li>Если {@code !coloredIcons} → 0xFFCCCCCC (текстовый цвет)</li>
     *   <li>Если {@code iconGradient} → {@code ThemeColorService.getClientColorFade(HUD, "theme1", 8)}</li>
     *   <li>Иначе → {@code ThemeColorService.getClientColor(HUD, "theme1")}</li>
     * </ol>
     */
    @Override
    public int getIconColor() {
        if (!settings.coloredIcons().isEnabled()) {
            return TEXT_COLOR;
        }
        if (colorService == null) {
            if (!colorServiceWarned) {
                colorServiceWarned = true;
                HoloLogger.warn("[IconsFeature] ThemeColorService unavailable — using fallback accent color");
            }
            return ACCENT_FALLBACK;
        }
        if (settings.iconGradient().isEnabled()) {
            // 1:1: ColorUtil.fade(8)
            return colorService.getClientColorFade(ThemeType.HUD, "theme1", 8);
        }
        // 1:1: ColorUtil.getClientColor()
        return colorService.getClientColor(ThemeType.HUD, "theme1");
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки модуля Icons (1:1 с оригиналом).
     */
    public static final class IconsFeatureSettings extends AbstractFeatureSettings {

        // ─── Defaults (из оригинала) ──────────────────────────────────────────────
        private static final boolean DEFAULT_SHOW_ICONS    = true;
        private static final boolean DEFAULT_COLORED_ICONS = true;
        private static final boolean DEFAULT_ICON_GRADIENT = true;

        // ─── Settings ─────────────────────────────────────────────────────────────
        private final BooleanSetting showIcons;
        private final BooleanSetting coloredIcons;
        private final BooleanSetting iconGradient;

        public IconsFeatureSettings() {
            super(false); // 1:1: оригинал Module по умолчанию выключен

            // showIcons — показывать иконки в HUD
            this.showIcons = register(new BooleanSettingImpl(
                "show_icons",
                "Show Icons",
                "Show icons in HUD elements",
                DEFAULT_SHOW_ICONS
            ));

            // coloredIcons — окрашивать иконки в цвет клиента
            this.coloredIcons = register(new BooleanSettingImpl(
                "colored_icons",
                "Colored Icons",
                "Colorize icons with client color",
                DEFAULT_COLORED_ICONS
            ));

            // iconGradient — использовать анимированный fade-градиент
            // 1:1: visible(this.coloredIcons::isValue) — показывается только если coloredIcons=true
            this.iconGradient = register(new BooleanSettingImpl(
                "icon_gradient",
                "Icon Gradient",
                "Use animated gradient for icon color",
                DEFAULT_ICON_GRADIENT
            ));
        }

        /**
         * Настройка видимости иконок.
         */
        @NotNull
        public BooleanSetting showIcons() {
            return showIcons;
        }

        /**
         * Настройка цветных иконок.
         */
        @NotNull
        public BooleanSetting coloredIcons() {
            return coloredIcons;
        }

        /**
         * Настройка градиента цвета иконок.
         */
        @NotNull
        public BooleanSetting iconGradient() {
            return iconGradient;
        }
    }
}
