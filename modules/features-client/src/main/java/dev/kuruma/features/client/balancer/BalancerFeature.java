package dev.kuruma.features.client.balancer;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;

import java.util.List;

/**
 * Soup-compatible MC Tiers Balancer feature.
 *
 * <p>Soup exposes the module through its MC Tiers RPC layer and keeps only a fix-type setting in
 * the client module. Kuruma ports the module shell and the persisted setting; the MCTiers backend
 * that consumes the selected fix type is not available in this repository.</p>
 */
public final class BalancerFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "balancer";

    private final BalancerSettings settings;
    private boolean active;

    /**
     * Creates the Balancer feature.
     */
    public BalancerFeature() {
        this.settings = new BalancerSettings();
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.MCTIERS;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
    }

    /**
     * Returns whether the module is enabled.
     *
     * @return {@code true} while the module is enabled
     */
    public boolean active() {
        return active;
    }

    /**
     * Returns the selected fix type.
     *
     * @return fix type
     */
    public BalancerFixType fixType() {
        return settings.fixType();
    }
}
