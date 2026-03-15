/**
 * Balancer Feature — режим баланса MCTiers.
 *
 * <p>Реализует <b>1:1</b> функционал оригинального модуля
 * {@code modules/mctiers/Balancer.java} (McTiersModule).</p>
 *
 * <h2>Настройки (1 шт.):</h2>
 * <ul>
 *   <li>{@code fix_type} — SelectSetting&lt;String&gt;, default="Vanilla",
 *       варианты: Vanilla / UHC / Pot / NethOP / SMP / Sword / Axe / Mace</li>
 * </ul>
 *
 * <h2>Назначение:</h2>
 * <p>Определяет текущий режим боя MCTiers. Другие системы (например,
 * аналог {@code ServerLimitCfg}) получают экземпляр через
 * {@code ServiceRegistry.get(BalancerSettings.class)}
 * и проверяют текущий режим через helper-методы.</p>
 *
 * <h2>Оригинальное поведение:</h2>
 * <ul>
 *   <li>Vanilla / UHC / SMP / NethOP / Pot — ограничивают отображение HP,
 *       предметов и прогресса использования (1:1 ServerLimitCfg.notBalancerRestricted)</li>
 *   <li>Sword / Axe / Mace — разрешают расширенное отображение</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part1;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.BalancerSettings;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class BalancerFeature implements Feature, BalancerSettings {

    private static final String DEFAULT_FIX_TYPE = "Vanilla";

    private final BalancerFeatureSettings settings = new BalancerFeatureSettings();

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "balancer";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Balancer";
    }

    @Override
    @NotNull
    public String description() {
        return "MCTiers balance mode selector";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        // 1:1: ModuleCategory.MCTIERS → в GUI отображается в OTHER-вкладке
        // (оригинал: MincedCategory → Other → OTHER, MCTIERS группируются вместе)
        return FeatureCategory.OTHER;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        // Регистрируем себя как BalancerSettings для других модулей
        ctx.services().register(BalancerSettings.class, this);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // BALANCER SETTINGS INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    public boolean isEnabled() {
        return settings.enabled().value();
    }

    /** 1:1 {@code Balancer.isVanilla()} */
    @Override
    public boolean isVanilla() {
        return isEnabled() && DEFAULT_FIX_TYPE.equals(settings.fixType.value());
    }

    /** 1:1 {@code Balancer.isUHC()} */
    @Override
    public boolean isUHC() {
        return isEnabled() && "UHC".equals(settings.fixType.value());
    }

    /** 1:1 {@code Balancer.isPot()} */
    @Override
    public boolean isPot() {
        return isEnabled() && "Pot".equals(settings.fixType.value());
    }

    /** 1:1 {@code Balancer.isNethOP()} */
    @Override
    public boolean isNethOP() {
        return isEnabled() && "NethOP".equals(settings.fixType.value());
    }

    /** 1:1 {@code Balancer.isSMP()} */
    @Override
    public boolean isSMP() {
        return isEnabled() && "SMP".equals(settings.fixType.value());
    }

    /** 1:1 {@code Balancer.isSword()} */
    @Override
    public boolean isSword() {
        return isEnabled() && "Sword".equals(settings.fixType.value());
    }

    /** 1:1 {@code Balancer.isAxe()} */
    @Override
    public boolean isAxe() {
        return isEnabled() && "Axe".equals(settings.fixType.value());
    }

    /** 1:1 {@code Balancer.isMace()} */
    @Override
    public boolean isMace() {
        return isEnabled() && "Mace".equals(settings.fixType.value());
    }

    /**
     * 1:1 {@code Balancer.rpcIcon()}.
     *
     * @return lowercase имя режима если Balancer включён, иначе ""
     */
    @Override
    @NotNull
    public String getRpcIcon() {
        return isEnabled() ? settings.fixType.value().toLowerCase() : "";
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки Balancer.
     *
     * <p>1 настройка: {@code fix_type} — тип баланса
     * (Vanilla / UHC / Pot / NethOP / SMP / Sword / Axe / Mace).</p>
     */
    public static final class BalancerFeatureSettings extends AbstractFeatureSettings {

        /**
         * fix_type — режим баланса MCTiers.
         *
         * <p>1:1 с оригиналом: .value("Vanilla", "UHC", "Pot", "NethOP", "SMP", "Sword", "Axe", "Mace")
         * .selected("Vanilla")</p>
         */
        public final SelectSettingImpl<String> fixType;

        public BalancerFeatureSettings() {
            this.fixType = register(new SelectSettingImpl<>(
                "fix_type",
                "Fix Type",
                "MCTiers balance mode",
                DEFAULT_FIX_TYPE,
                List.of("Vanilla", "UHC", "Pot", "NethOP", "SMP", "Sword", "Axe", "Mace")
            ));
        }
    }
}
