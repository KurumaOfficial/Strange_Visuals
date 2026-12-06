package dev.kuruma.core.config;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.core.feature.QuietToggles;
import java.util.Objects;

/**
 * Puts every feature back as a fresh install has it: each stored setting at its default and each
 * feature on or off as it starts. Toggle keys stay, as do the blocks other services keep (HUD
 * places, friends, waypoints, profiles). Turning features on or off this way is quiet: one reset
 * is one change, not a notice per feature. The config hears every change and saves. Client thread.
 */
public final class FeatureDefaults {

    private final FeatureCatalog features;

    public FeatureDefaults(FeatureCatalog features) {
        this.features = Objects.requireNonNull(features, "features");
    }

    /** How many features differ from their defaults now. */
    public int changed() {
        int count = 0;
        for (Feature feature : features.all()) {
            if (differs(feature)) {
                count++;
            }
        }
        return count;
    }

    /** @return how many features differed from their defaults before */
    public int reset() {
        int[] count = {0};
        QuietToggles.run(() -> {
            for (Feature feature : features.all()) {
                if (!differs(feature)) {
                    continue;
                }
                count[0]++;
                for (Setting<?> setting : feature.settingList()) {
                    if (stored(setting)) {
                        setting.reset();
                    }
                }
                if (!feature.alwaysEnabled()) {
                    features.setEnabled(feature.id(), feature.enabledByDefault());
                }
            }
        });
        return count[0];
    }

    private boolean differs(Feature feature) {
        if (!feature.alwaysEnabled()
            && (features.isEnabled(feature.id()) || features.isSuspended(feature.id())) != feature.enabledByDefault()) {
            return true;
        }
        for (Setting<?> setting : feature.settingList()) {
            if (stored(setting) && !setting.isDefault()) {
                return true;
            }
        }
        return false;
    }

    /** Settings the config keeps; a button has no value and views over other state are not the feature's. */
    private static boolean stored(Setting<?> setting) {
        return setting.isPersistent() && !(setting instanceof ActionSetting);
    }
}
