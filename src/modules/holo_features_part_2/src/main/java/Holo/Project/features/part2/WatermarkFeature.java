/**
 * Watermark HUD feature.
 *
 * <p>Отображает информационный watermark клиента в углу экрана.
 * Поддерживает два стиля: Mono (компоненты в одной строке с разделителями)
 * и Split (каждый компонент в отдельном боксе).</p>
 *
 * <h2>Маппинг оригинала:</h2>
 * <pre>
 * modules/hud/Watermark.java (Module)  →  WatermarkFeature (Feature + HudElement)
 * draggables/Watermark.java            →  WatermarkHudRenderer (holo_hud_theme_1)
 * super("Watermark", 10, 10, 92, 16)   →  defaultX()=10, defaultY()=10
 * </pre>
 *
 * <h2>Настройки (7 → 6 в RECODE, watermarkComponents объединяется динамически):</h2>
 * <pre>
 * style              SelectSetting  Mono|Split  default=Mono
 * showBackground     Boolean        default=true
 * coloredSeparators  Boolean        default=false  visible: style==Mono
 * separatorGradient  Boolean        default=false  visible: coloredSeparators==true
 * clientInfo         MultiSelect    default=[]     варианты: Icon, Client Name, Role, User
 * systemInfo         MultiSelect    default=[FPS]  варианты: FPS, Server IP, Ping, Memory, CPU
 * </pre>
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
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiSelectSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.WatermarkHudSettings;
import Holo.Project.api.feature.settings.WatermarkStyle;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.features.part2.watermark.WatermarkClientInfo;
import Holo.Project.features.part2.watermark.WatermarkSystemInfo;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.EnumSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class WatermarkFeature implements Feature, HudElement, WatermarkHudSettings {

    // ─────────────────────────────────────────────────────── default geometry ──

    private static final int DEFAULT_X = 10;
    private static final int DEFAULT_Y = 10;
    private static final int DEFAULT_WIDTH  = 92;
    private static final int DEFAULT_HEIGHT = 16;

    // ─────────────────────────────────────────────────────────────── state ──

    private final WatermarkSettings settings = new WatermarkSettings();
    private boolean hudManagerAvailable;

    // ─────────────────────────────────────────────────────── Feature ──

    @Override
    @NotNull
    public String id() {
        return "watermark";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Watermark";
    }

    @Override
    @NotNull
    public String description() {
        return "Client info on screen";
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
        // Expose WatermarkHudSettings for the renderer (holo_hud_theme_1)
        ctx.services().register(WatermarkHudSettings.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("WatermarkFeature: HudManagerService not found; HUD element will not render");
            return;
        }

        hudManager.register(this);
        hudManagerAvailable = true;
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering is delegated to the active HUD theme.
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) {
            return HealthStatus.failed("HudManagerService not available");
        }
        return HealthStatus.ok();
    }

    // ─────────────────────────────────────────────────────── HudElement ──

    @Override
    @NotNull
    public String elementId() {
        return "watermark";
    }

    @Override
    @NotNull
    public String elementDisplayName() {
        return "Watermark";
    }

    @Override
    @NotNull
    public String hudStyleId() {
        return HudElement.styleDisplayToId(settings.hudStyle.value());
    }

    @Override
    public boolean isVisible() {
        return true;
    }

    @Override
    public int defaultX() {
        return DEFAULT_X;
    }

    @Override
    public int defaultY() {
        return DEFAULT_Y;
    }

    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        return DEFAULT_WIDTH;
    }

    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return DEFAULT_HEIGHT;
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        // Vanilla fallback — used when no themed renderer is present.
        // In normal operation WatermarkHudRenderer handles drawing.
    }

    // ─────────────────────────────────────────────────── WatermarkHudSettings ──

    @Override
    public WatermarkStyle style() {
        return settings.style.value();
    }

    @Override
    public boolean showBackground() {
        return settings.showBackground.value();
    }

    @Override
    public boolean coloredSeparators() {
        return settings.coloredSeparators.value();
    }

    @Override
    public boolean separatorGradient() {
        return settings.separatorGradient.value();
    }

    /**
     * Объединяет clientInfo и systemInfo в упорядоченный Set display-имён.
     *
     * <p>Порядок компонентов: Icon → Client Name → Role → User → FPS → Server IP → Ping → Memory → CPU.
     * Renderer фильтрует и рендерит только элементы из этого набора.</p>
     */
    @Override
    @NotNull
    public Set<String> activeComponents() {
        Set<String> result = new LinkedHashSet<>();

        // Client info группа (ordinal-порядок через WatermarkClientInfo)
        for (WatermarkClientInfo c : WatermarkClientInfo.values()) {
            if (settings.clientInfo.isSelected(c)) {
                result.add(c.toString());
            }
        }

        // System info группа
        for (WatermarkSystemInfo s : WatermarkSystemInfo.values()) {
            if (settings.systemInfo.isSelected(s)) {
                result.add(s.toString());
            }
        }

        return result;
    }

    // ═══════════════════════════════════════════════════════ SETTINGS ══════

    /**
     * Настройки Watermark (6 setting-объектов).
     *
     * <p>Группировка (аналог оригинала):</p>
     * <ul>
     *   <li>Appearance: style, showBackground</li>
     *   <li>Colors: coloredSeparators, separatorGradient (visible: Mono)</li>
     *   <li>Components: clientInfo, systemInfo</li>
     * </ul>
     */
    private static final class WatermarkSettings extends AbstractFeatureSettings {

        // ── Appearance group ──────────────────────────────────────────────────

        final SelectSettingImpl<WatermarkStyle> style = new SelectSettingImpl<>(
            "style",
            "Style",
            "Watermark layout style",
            WatermarkStyle.class,
            WatermarkStyle.MONO
        );

        final BooleanSettingImpl showBackground = new BooleanSettingImpl(
            "showBackground",
            "Show Background",
            "Display a semi-transparent background behind components",
            true
        );

        // ── Colors group ──────────────────────────────────────────────────────

        final BooleanSettingImpl coloredSeparators = (BooleanSettingImpl) new BooleanSettingImpl(
            "coloredSeparators",
            "Colored Separators",
            "Use client accent color for separators (Mono style only)",
            false
        ).visibleWhen(() -> style.value() == WatermarkStyle.MONO);

        final BooleanSettingImpl separatorGradient = (BooleanSettingImpl) new BooleanSettingImpl(
            "separatorGradient",
            "Separator Gradient",
            "Apply gradient to colored separators",
            false
        ).visibleWhen(() -> style.value() == Holo.Project.api.feature.settings.WatermarkStyle.MONO
            && coloredSeparators.value());

        // ── Components group ──────────────────────────────────────────────────

        final MultiSelectSettingImpl<WatermarkClientInfo> clientInfo =
            new MultiSelectSettingImpl<>(
                "clientInfo",
                "Client Info",
                "Client info components to display",
                WatermarkClientInfo.class,
                EnumSet.noneOf(WatermarkClientInfo.class)   // default: none selected
            );

        final MultiSelectSettingImpl<WatermarkSystemInfo> systemInfo =
            new MultiSelectSettingImpl<>(
                "systemInfo",
                "System Info",
                "System info components to display",
                WatermarkSystemInfo.class,
                EnumSet.of(WatermarkSystemInfo.FPS)         // default: FPS only
            );

        // ─────────────────────────────────────────────────────────────────────

        final SelectSettingImpl<String> hudStyle = new SelectSettingImpl<>(
            "hud_style",
            "HUD Style",
            "Default",
            List.of("Default", "Theme 1", "Theme 2", "Theme 3", "None")
        );

        WatermarkSettings() {
            register(style);
            register(showBackground);
            register(coloredSeparators);
            register(separatorGradient);
            register(clientInfo);
            register(systemInfo);
            register(hudStyle);
        }
    }
}
