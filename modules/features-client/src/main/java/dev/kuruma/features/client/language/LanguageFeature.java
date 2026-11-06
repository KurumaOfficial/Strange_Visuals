package dev.kuruma.features.client.language;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;
import java.util.Objects;

/**
 * Client language feature.
 *
 * <p>Always active; the single setting selects the active {@link KurumaLocale}. Changes are applied
 * immediately to the localization service and persisted through the standard settings config.</p>
 */
public final class LanguageFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "language";
    /** Stable setting identifier. */
    public static final String LANGUAGE_SETTING = "language";

    private final LocalizationService localization;
    private final Setting<KurumaLocale> language;
    private final Runnable localeListener;

    /**
     * Creates the language feature.
     *
     * @param localization localization service
     */
    public LanguageFeature(LocalizationService localization) {
        this.localization = Objects.requireNonNull(localization, "localization");
        this.language = Settings.enumValue(LANGUAGE_SETTING, KurumaLocale.class, KurumaLocale.EN_US);
        this.localeListener = () -> localization.setLocale(language.value());
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public boolean isEnabledByDefault() {
        return true;
    }

    @Override
    public boolean showEnable() {
        return false;
    }

    @Override
    public List<Setting<?>> settings() {
        return List.of(language);
    }

    @Override
    public void onEnable() {
        localization.setLocale(language.value());
        language.addChangeListener(localeListener);
    }

    @Override
    public void onDisable() {
        language.removeChangeListener(localeListener);
    }
}
