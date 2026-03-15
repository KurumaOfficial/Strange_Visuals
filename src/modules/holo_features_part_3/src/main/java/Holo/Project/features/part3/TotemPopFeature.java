/**
 * TotemPop Feature — кастомная анимация срабатывания тотема бессмертия (F025).
 *
 * <p>1:1 порт оригинального {@code TotemPop extends Module} (HUD category).
 * Управляет внешним видом анимации floating item при использовании тотема.</p>
 *
 * <h2>Как работает:</h2>
 * <ol>
 *   <li>Фича регистрирует себя как {@link TotemPopSettings} в ServiceRegistry.</li>
 *   <li>{@code MixinGameRenderer} перехватывает {@code renderFloatingItem} и применяет
 *       кастомный масштаб ({@link #getTotemSize()}) и прозрачность ({@link #getTotemAlpha()})
 *       к анимации тотема.</li>
 *   <li>Нативный MC-эффект (показ floating item + звук) срабатывает автоматически
 *       через {@code EntityStatusS2CPacket status=35}.</li>
 * </ol>
 *
 * <h2>Настройки (3 шт., 1:1 с оригиналом):</h2>
 * <ul>
 *   <li>{@code totem_size}   — масштаб анимации (default: 0.4, range: [0.1..1.0])</li>
 *   <li>{@code totem_alpha}  — прозрачность анимации (default: 0.9, range: [0.1..1.0])</li>
 *   <li>{@code totem_volume} — громкость звука для fake-теста (default: 1.0, range: [0.0..1.0])</li>
 * </ul>
 *
 * <h2>Пропущено (BLOCKED):</h2>
 * <ul>
 *   <li>{@code fakeTotemKey} — BindSetting (key=P/80) для тест-имитации тотема.
 *       Требует MX-KeyboardMixin → будет добавлен позже с S016 миксинами.</li>
 * </ul>
 *
 * <h2>1:1 с оригиналом (GameRendererMixin.java + TotemPop.java):</h2>
 * <pre>
 * afterTranslateInject → holo$applyTotemScale:
 *   matrices.scale(totemSize, totemSize, totemSize)
 *   RenderSystem.setShaderColor(1, 1, 1, totemAlpha)
 *
 * afterRenderFloatingItem → holo$resetTotemColor:
 *   RenderSystem.setShaderColor(1, 1, 1, 1)
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.ValueSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.settings.TotemPopSettings;
import org.jetbrains.annotations.NotNull;

public final class TotemPopFeature implements Feature, TotemPopSettings {

    private final TotemPopFeatureSettings settings = new TotemPopFeatureSettings();

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "totem_pop";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Totem Pop";
    }

    @Override
    @NotNull
    public String description() {
        return "Customize totem of undying animation (size and alpha)";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        return FeatureCategory.HUD;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        // Регистрируемся как TotemPopSettings для доступа из MixinGameRenderer
        ctx.services().register(TotemPopSettings.class, this);
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Логика — в MixinGameRenderer, ничего дополнительного не нужно
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // Логика — в MixinGameRenderer, ничего дополнительного не нужно
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // TotemPop не требует tick — всё делается в mixin при рендере
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // TotemPop не рисует ничего сама — модифицирует floating item через mixin
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // TOTEM POP SETTINGS INTERFACE (для MixinGameRenderer)
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    public boolean isEnabled() {
        return settings.enabled().isEnabled();
    }

    @Override
    public float getTotemSize() {
        return settings.totemSize().value();
    }

    @Override
    public float getTotemAlpha() {
        return settings.totemAlpha().value();
    }

    @Override
    public float getTotemVolume() {
        return settings.totemVolume().value();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки TotemPop (1:1 с оригиналом).
     *
     * <p>Фича выключена по умолчанию, пока пользователь не включит её сам.</p>
     */
    public static final class TotemPopFeatureSettings extends AbstractFeatureSettings {

        // ─────────────────────────────────────────────────────────────────────────
        // DEFAULTS (из оригинала TotemPop.java)
        // ─────────────────────────────────────────────────────────────────────────

        /** 1:1: {@code totemSize.setValue(0.4F)} */
        private static final float DEFAULT_TOTEM_SIZE   = 0.4f;
        /** 1:1: {@code totemAlpha.setValue(0.9F)} */
        private static final float DEFAULT_TOTEM_ALPHA  = 0.9f;
        /** 1:1: {@code totemVolume.setValue(1.0F)} */
        private static final float DEFAULT_TOTEM_VOLUME = 1.0f;

        // ─────────────────────────────────────────────────────────────────────────
        // SETTINGS
        // ─────────────────────────────────────────────────────────────────────────

        private final ValueSetting<Float> totemSize;
        private final ValueSetting<Float> totemAlpha;
        private final ValueSetting<Float> totemVolume;

        public TotemPopFeatureSettings() {
            super(false); // по умолчанию выключена

            // Totem Size — масштаб floating item анимации
            // 1:1: ValueSetting().setValue(0.4F).range(0.1F, 1.0F)
            this.totemSize = register(new FloatSettingImpl(
                "totem_size",
                "Totem Size",
                "Scale of the totem animation (smaller = less obstructive)",
                DEFAULT_TOTEM_SIZE,
                0.1f,   // min — 1:1 range(0.1F, ...)
                1.0f,   // max — 1:1 range(..., 1.0F)
                0.05f,  // step
                "",     // suffix
                2       // decimals
            ));

            // Totem Alpha — прозрачность floating item анимации
            // 1:1: ValueSetting().setValue(0.9F).range(0.1F, 1.0F)
            this.totemAlpha = register(new FloatSettingImpl(
                "totem_alpha",
                "Totem Alpha",
                "Transparency of the totem animation (lower = more transparent)",
                DEFAULT_TOTEM_ALPHA,
                0.1f,   // min — 1:1 range(0.1F, ...)
                1.0f,   // max — 1:1 range(..., 1.0F)
                0.05f,  // step
                "",     // suffix
                2       // decimals
            ));

            // Totem Volume — громкость звука для fake-теста (клавиша P, BLOCKED)
            // 1:1: ValueSetting().setValue(1.0F).range(0.0F, 1.0F)
            this.totemVolume = register(new FloatSettingImpl(
                "totem_volume",
                "Totem Volume",
                "Sound volume for test totem pop (requires fake key, coming later)",
                DEFAULT_TOTEM_VOLUME,
                0.0f,   // min — 1:1 range(0.0F, ...)
                1.0f,   // max — 1:1 range(..., 1.0F)
                0.05f,  // step
                "",     // suffix
                2       // decimals
            ));
        }

        /**
         * Настройка масштаба анимации тотема.
         *
         * <p>1:1: {@code totemSize} — scale applies in {@code renderFloatingItem}.</p>
         */
        @NotNull
        public ValueSetting<Float> totemSize() {
            return totemSize;
        }

        /**
         * Настройка прозрачности анимации тотема.
         *
         * <p>1:1: {@code totemAlpha} — alpha applies via {@code RenderSystem.setShaderColor}.</p>
         */
        @NotNull
        public ValueSetting<Float> totemAlpha() {
            return totemAlpha;
        }

        /**
         * Настройка громкости звука тест-тотема.
         *
         * <p>1:1: {@code totemVolume} — used in {@code playFakeTotemEffect}
         * (fake P-key, BLOCKED until MX-KeyboardMixin added).</p>
         */
        @NotNull
        public ValueSetting<Float> totemVolume() {
            return totemVolume;
        }
    }
}
