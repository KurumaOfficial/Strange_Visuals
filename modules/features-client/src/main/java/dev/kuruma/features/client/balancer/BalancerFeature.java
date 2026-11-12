package dev.kuruma.features.client.balancer;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;

import java.util.List;

/**
 * Soup-compatible MC Tiers Balancer feature.
 *
 * <p>Soup exposes the module through its MC Tiers category with a single fix-type setting. A source
 * audit shows Soup's own module has no network or hotbar-balance backend: it only returns the
 * selected fix type to its Discord RPC presence icon through {@code rpcIcon()}. Kuruma ports the
 * module shell, setting and lowercase IDs; it has no Discord RPC subsystem, so there is no runtime
 * action to port alongside the setting.</p>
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
