package dev.kuruma.features.hud.hotkeys;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.input.KeyNames;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.icons.IconStyle;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible HotKeys feature.
 *
 * <p>Soup lists modules that own a module-level keybind. This port reads the shared
 * {@link FeatureBindings} registry, skips non-bindable modules and applies the Active/All filter.
 * In All mode an enabled row is bold; Active mode hides disabled modules.</p>
 */
public final class HotKeysFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "hotkeys";

    private final FeatureCatalog catalog;
    private final FeatureBindings bindings;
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
     * @param bindings     module-level keybind registry
     * @param hud          HUD registration service
     * @param positions    persisted HUD position service
     * @param theme        active theme service
     * @param localization localization service
     * @param iconStyle    shared icon style
     */
    public HotKeysFeature(
        FeatureCatalog catalog,
        FeatureBindings bindings,
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme,
        LocalizationService localization,
        IconStyle iconStyle
    ) {
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.bindings = Objects.requireNonNull(bindings, "bindings");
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
            String featureId = feature.id();
            if (!bindings.bindable(featureId)) {
                continue;
            }
            int key = bindings.bind(featureId);
            if (key == FeatureBindings.UNBOUND) {
                continue;
            }
            boolean enabled = catalog.isEnabled(featureId);
            if (mode == HotKeysMode.ACTIVE && !enabled) {
                continue;
            }
            entries.add(new HotKeysEntry(
                localization.get(feature.nameKey()),
                KeyNames.name(key),
                enabled
            ));
        }
    }
}
