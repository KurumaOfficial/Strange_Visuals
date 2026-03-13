/**
 * Hot Bar Feature — кастомный хотбар с опциональными статус-барами.
 *
 * <p>Перенос из оригинала: {@code modules/hud/HotBar.java} (Module) +
 * {@code draggables/HotBar.java} (AbstractDraggable) +
 * {@code mixins/InGameHudMixin.java} (renderMainHud/renderOverlayMessage/renderExperienceLevel) +
 * {@code util/render/HotBarStatusRenderer.java}.</p>
 *
 * <h2>Архитектурное разделение (оригинал → RECODE):</h2>
 * <pre>
 * modules/hud/HotBar.java         → настройки + service           (этот класс)
 * draggables/HotBar.java          → визуал хотбара                → HotBarHudRenderer (holo_hud_theme_1)
 * InGameHudMixin.renderMainHud()  → отмена ванильного хотбара     → MixinInGameHud (holo_hooks)
 * InGameHudMixin custom bars      → статус-бары HP/броня/голод    → MixinInGameHud (holo_hooks)
 * HotBarStatusRenderer            → рендер баров                  → MixinInGameHud.holo$renderCustomStatusBars
 * </pre>
 *
 * <h2>Настройки (1:1 с оригиналом):</h2>
 * <ul>
 *   <li>{@code statusBarsMode} — SelectSetting ["Default","Bars"], default="Default"</li>
 *   <li>{@code showBinds} — BooleanSetting, default=false</li>
 *   <li>{@code barsGlow} — BooleanSetting, default=true, visible: Bars</li>
 *   <li>{@code barsText} — BooleanSetting, default=true, visible: Bars</li>
 *   <li>{@code experienceBar} — BooleanSetting, default=false, visible: Bars</li>
 * </ul>
 *
 * <h2>Дефолтная позиция:</h2>
 * <p>1:1 с оригиналом: хотбар ВСЕГДА центрируется по горизонтали и фиксируется внизу.
 * {@code setX((screenWidth - 182) / 2); setY(screenHeight - 27)} — каждый кадр.
 * canDrag() = false → HudManager не сохраняет позицию.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.hud.HotBarHudSettings;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class HotBarFeature implements Feature, HudElement, HotBarHudSettings {

    // ──────────────────────────────────────────────────────── Constants ──

    private static final String BARS_MODE_DEFAULT = "Default";
    private static final String BARS_MODE_BARS    = "Bars";

    // ──────────────────────────────────────────────────────── Settings ──

    /**
     * Настройки 1:1 с оригиналом (modules/hud/HotBar.java).
     *
     * <p>Порядок объявления = порядок в оригинале:
     * statusBarsMode, showBinds, barsGlow, barsText, experienceBar.</p>
     */
    private final HotBarSettings settings = new HotBarSettings();

    // ────────────────────────────────────────────────────── Lifecycle ──

    private HudManagerService hudManager;

    // ──────────────────────────────────────────────────── Feature API ──

    @Override @NotNull public String id()          { return "hot_bar"; }
    @Override @NotNull public String displayName() { return "Hot Bar"; }
    @Override @NotNull public String description() { return "Hotbar appearance"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.CLIENT; }
    @Override @NotNull public FeatureSettings settings() { return settings; }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        hudManager = ctx.services().get(HudManagerService.class).orElse(null);

        if (hudManager != null) {
            hudManager.register(this);
            HoloLogger.debug("HotBarFeature: registered in HudManager as 'hot_bar'");
        } else {
            HoloLogger.error("HotBarFeature: HudManagerService not found — HotBar will NOT render");
        }

        // Регистрируем себя как сервис настроек для MixinInGameHud и HotBarHudRenderer
        ctx.services().register(HotBarHudSettings.class, this);
        HoloLogger.debug("HotBarFeature: HotBarHudSettings service registered");
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // HudManager сам проверяет isVisible() — явное включение не нужно
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // HudManager проверяет isVisible() каждый кадр
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) { /* no-op */ }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Рендеринг делегирован HotBarHudRenderer (holo_hud_theme_1) через HudManager.
        // Статус-бары рендерятся в MixinInGameHud.
        // Этот метод намеренно пустой.
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (hudManager == null) {
            return HealthStatus.failed("HudManagerService not available — HotBar cannot render");
        }
        return HealthStatus.ok();
    }

    // ──────────────────────────────────────────────────────── HudElement ──

    @Override @NotNull
    public String elementId() { return "hot_bar"; }

    @Override @NotNull
    public String elementDisplayName() { return "Hot Bar"; }

    @Override
    @NotNull
    public String hudStyleId() {
        return HudElement.styleDisplayToId(settings.hudStyle.value());
    }

    @Override
    public boolean isVisible() {
        // Ванильное условие: игрок должен быть в игре
        // Реальная enable/disable проверка идёт через FeatureManager.isEnabled("hot_bar")
        return true;
    }

    /**
     * 1:1 с оригиналом: хотбар ВСЕГДА авто-центрируется по X.
     * AbstractDraggable constructor: super("HotBar", 0, 50, 182, 22, false)
     * Но в drawDraggable() позиция переопределяется каждый кадр.
     *
     * @return 0 — значение игнорируется, рендерер считает из ширины экрана
     */
    @Override
    public int defaultX() { return 0; }

    /**
     * @return 0 — значение игнорируется, рендерер считает из высоты экрана
     */
    @Override
    public int defaultY() { return 0; }

    /**
     * 1:1 с оригиналом: хотбар не перетаскивается (позиция фиксирована).
     * Original: drawDraggable() overrides X/Y each frame → пользователь не может переместить.
     *
     * @return false — position is auto-calculated from screen dimensions
     */
    @Override
    public boolean canDrag() { return false; }

    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        return 182; // 1:1: super("HotBar", 0, 50, 182, 22, false)
    }

    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return 22; // 1:1: super("HotBar", 0, 50, 182, 22, false)
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        // Рендеринг делегирован HotBarHudRenderer (holo_hud_theme_1) через HudManager.
        // HudManager проверяет HudTheme.getRenderer("hot_bar") и вызывает его render().
        // Этот метод — fallback если HudTheme не предоставил рендерер.
        // Предупреждение о missing renderer централизованно пишет HudManager.
    }

    // ──────────────────────────────────────────────────────── HotBarHudSettings ──

    /**
     * {@inheritDoc}
     *
     * <p>1:1: {@code HotBar.getStatusBarsMode().getSelected()}</p>
     */
    @Override
    public String statusBarsMode() {
        return settings.statusBarsMode.value();
    }

    /**
     * {@inheritDoc}
     *
     * <p>1:1: {@code HotBar.getShowBinds().isValue()}</p>
     */
    @Override
    public boolean showBinds() {
        return settings.showBinds.isEnabled();
    }

    /**
     * {@inheritDoc}
     *
     * <p>1:1: {@code HotBar.getBarsGlow().isValue()}</p>
     */
    @Override
    public boolean barsGlow() {
        return settings.barsGlow.isEnabled();
    }

    /**
     * {@inheritDoc}
     *
     * <p>1:1: {@code HotBar.getBarsText().isValue()}</p>
     */
    @Override
    public boolean barsText() {
        return settings.barsText.isEnabled();
    }

    /**
     * {@inheritDoc}
     *
     * <p>1:1: {@code HotBar.getExperienceBar().isValue()}</p>
     */
    @Override
    public boolean experienceBar() {
        return settings.experienceBar.isEnabled();
    }

    // ──────────────────────────────────────────────────────── Settings class ──

    /**
     * Настройки HotBar — 1:1 с {@code HotBar.java} оригинала.
     *
     * <p>5 настроек: statusBarsMode, showBinds, barsGlow, barsText, experienceBar.</p>
     */
    public static final class HotBarSettings extends AbstractFeatureSettings {

        /** Режим статус-баров: "Default" (ванильный) или "Bars" (кастомные). */
        final SelectSettingImpl<String> statusBarsMode;

        /** Показывать клавиши биндов слотов хотбара. */
        final BooleanSettingImpl showBinds;

        /**
         * Glow-эффект на заполненных частях статус-баров.
         * visible: statusBarsMode == "Bars"
         */
        final BooleanSettingImpl barsGlow;

        /**
         * Числовые значения на барах.
         * visible: statusBarsMode == "Bars"
         */
        final BooleanSettingImpl barsText;

        /**
         * Кастомная XP прогресс-полоска.
         * visible: statusBarsMode == "Bars"
         */
        final BooleanSettingImpl experienceBar;
        final SelectSettingImpl<String> hudStyle;

        public HotBarSettings() {
            super(true); // default enabled = true (1:1 с оригинальным Module)

            // 1:1: new SelectSetting(...).value("Default","Bars").selected("Default")
            statusBarsMode = register(new SelectSettingImpl<>(
                "statusBarsMode",
                "Status Bars Mode",
                "HUD display for HP/armor/hunger/air bars",
                BARS_MODE_DEFAULT,
                List.of(BARS_MODE_DEFAULT, BARS_MODE_BARS)
            ));

            // 1:1: new BooleanSetting(...).setValue(false)
            showBinds = register(new BooleanSettingImpl(
                "showBinds",
                "Show Binds",
                "Display hotbar slot key bindings",
                false
            ));

            // 1:1: new BooleanSetting(...).setValue(true).visible(() -> statusBarsMode.isSelected("Bars"))
            barsGlow = register(new BooleanSettingImpl(
                "barsGlow",
                "Bars Glow",
                "Glow effect on filled portion of status bars",
                true
            ));
            barsGlow.visibleWhen(() -> BARS_MODE_BARS.equals(statusBarsMode.value()));

            // 1:1: new BooleanSetting(...).setValue(true).visible(() -> statusBarsMode.isSelected("Bars"))
            barsText = register(new BooleanSettingImpl(
                "barsText",
                "Bars Text",
                "Show numeric values on status bars",
                true
            ));
            barsText.visibleWhen(() -> BARS_MODE_BARS.equals(statusBarsMode.value()));

            // 1:1: new BooleanSetting(...).setValue(false).visible(() -> statusBarsMode.isSelected("Bars"))
            experienceBar = register(new BooleanSettingImpl(
                "experienceBar",
                "Experience Bar",
                "Show custom XP progress bar",
                false
            ));
            experienceBar.visibleWhen(() -> BARS_MODE_BARS.equals(statusBarsMode.value()));

            hudStyle = register(new SelectSettingImpl<>(
                "hud_style",
                "HUD Style",
                "Default",
                List.of("Default", "Theme 1", "Theme 2", "Theme 3", "None")
            ));
        }
    }
}
