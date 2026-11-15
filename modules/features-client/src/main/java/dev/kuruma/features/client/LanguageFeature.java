package dev.kuruma.features.client;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import java.util.function.Consumer;

/**
 * Language of the client's own interface.
 *
 * <p>Always on and not bindable: switching it off would leave the interface in a language the user
 * cannot read, and there is no key to bind it to - the setting is the feature. The value is stored
 * with the rest of the settings, so the choice survives a restart.
 */
public final class LanguageFeature extends Feature {

    /** Stable id; it is also the config key. */
    public static final String ID = "language";

    private final EnumSetting<Language> language =
        settings().enumValue("language", Language.class, Language.EN_US);
    private final Consumer<Language> applyListener = value -> apply();
    private LocalizationService localization;

    public LanguageFeature() {
        super(ID, FeatureCategory.CLIENT);
    }

    @Override
    public boolean enabledByDefault() {
        return true;
    }

    @Override
    public boolean alwaysEnabled() {
        return true;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        localization = services.require(LocalizationService.class);
        language.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        language.removeListener(applyListener);
        if (localization != null) {
            localization.setLanguage(Language.EN_US.code());
        }
        localization = null;
    }

    private void apply() {
        if (localization != null) {
            localization.setLanguage(language.value().code());
        }
    }

    /** The language of the interface. */
    public EnumSetting<Language> language() {
        return language;
    }
}
