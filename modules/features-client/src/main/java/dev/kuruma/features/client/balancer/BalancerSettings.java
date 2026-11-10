package dev.kuruma.features.client.balancer;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Balancer feature.
 */
final class BalancerSettings {
    private final Setting<BalancerFixType> fixType;
    private final List<Setting<?>> all;

    BalancerSettings() {
        this.fixType = Settings.enumValue(
            "fixtype",
            BalancerFixType.class,
            BalancerFixType.VANILLA
        );
        this.all = List.of(fixType);
    }

    List<Setting<?>> all() {
        return all;
    }

    BalancerFixType fixType() {
        return fixType.value();
    }
}
