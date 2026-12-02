package dev.kuruma.api.hud;

import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.api.style.StyleService;

/**
 * The "background blur" of a style 6 HUD card (ADR-0382): on by default as in the reference, offered only
 * while the sixth layout is the HUD's (as the local scale of the same cards is), and held back by the reference's
 * global "element blur" switch ({@link Style6BlurMaster}, feature {@code elementblur}) when that is off.
 */
public final class Style6BlurSetting {

    /** The id of the feature that holds the global switch. */
    public static final String MASTER = "elementblur";

    private final BooleanSetting setting;
    private StyleService styles;
    private FeatureCatalog catalog;
    private Style6BlurMaster master;

    public Style6BlurSetting(Settings settings) {
        setting = settings.when(this::style6Active).bool("style6blur", true);
    }

    public void install(ServiceRegistry services) {
        styles = services.require(StyleService.class);
        catalog = services.get(FeatureCatalog.class).orElse(null);
    }

    /** Whether the card blurs: its own setting and the global one. */
    public boolean get() {
        if (!setting.get()) {
            return false;
        }
        if (master == null && catalog != null) {
            master = catalog.find(MASTER).filter(Style6BlurMaster.class::isInstance).map(Style6BlurMaster.class::cast)
                .orElse(null);
        }
        return master == null || master.elementBlur();
    }

    private boolean style6Active() {
        return styles != null && "style6".equals(styles.activeHudTheme());
    }
}
