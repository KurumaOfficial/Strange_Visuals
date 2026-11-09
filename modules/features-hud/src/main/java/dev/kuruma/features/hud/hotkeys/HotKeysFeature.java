package dev.kuruma.features.hud.hotkeys;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.SettingType;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.icons.IconStyle;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible HotKeys feature.
 *
 * <p>Soup lists modules that own a keybind. Kuruma features do not have module-level binds yet, so
 * this port lists the registered {@code KEYBIND} settings (currently KeyBind and TotemPop) and
 * filters them by the owning feature's enabled state in {@code Active} mode.</p>
 */
public final class HotKeysFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "hotkeys";

    private final FeatureCatalog catalog;
    private final HudRenderService hud;
    private final LocalizationService localization;
    private final HotKeysSettings settings;
    private final List<HotKeysEntry> entries = new ArrayList<>();
    private final HotKeysHudElement element;
    private boolean active;

    /**
     * Creates the HotKeys feature.
     *
     * @param catalog      live feature catalog
     * @param hud          HUD registration service
     * @param positions    persisted HUD position service
     * @param theme        active theme service
     * @param localization localization service
     * @param iconStyle    shared icon style
     */
    public HotKeysFeature(
        FeatureCatalog catalog,
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme,
        LocalizationService localization,
        IconStyle iconStyle
    ) {
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.hud = Objects.requireNonNull(hud, "hud");
        this.localization = Objects.requireNonNull(localization, "localization");
        this.settings = new HotKeysSettings();
        HotKeysRenderer renderer = new HotKeysRenderer(
            settings,
            theme,
            localization,
            Objects.requireNonNull(iconStyle, "iconStyle")
        );
        this.element = new HotKeysHudElement(
            Objects.requireNonNull(positions, "positions"),
            renderer,
            entries
        );
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.HUD;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onEnable() {
        active = true;
        element.reloadPosition();
        hud.register(element);
        rebuild();
    }

    @Override
    public void onTick() {
        if (active) {
            rebuild();
        }
    }

    @Override
    public void onDisable() {
        active = false;
        hud.unregister(element.id());
        entries.clear();
    }

    List<HotKeysEntry> entries() {
        return entries;
    }

    int x() {
        return element.x();
    }

    int y() {
        return element.y();
    }

    private void rebuild() {
        entries.clear();
        HotKeysMode mode = settings.mode();
        List<Feature> features = catalog.features();
        for (int featureIndex = 0; featureIndex < features.size(); featureIndex++) {
            Feature feature = features.get(featureIndex);
            boolean enabled = catalog.isEnabled(feature.id());
            if (mode == HotKeysMode.ACTIVE && !enabled) {
                continue;
            }
            String name = localization.get(feature.nameKey());
            List<Setting<?>> featureSettings = feature.settings();
            for (int settingIndex = 0; settingIndex < featureSettings.size(); settingIndex++) {
                Setting<?> setting = featureSettings.get(settingIndex);
                if (setting.type() != SettingType.KEYBIND) {
                    continue;
                }
                Object value = setting.value();
                if (!(value instanceof Integer key) || key < 0) {
                    continue;
                }
                entries.add(new HotKeysEntry(name, HotKeysKeyNames.name(key), enabled));
            }
        }
    }
}
