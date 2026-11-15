package dev.kuruma.features.world;

import dev.kuruma.api.client.TimeOverride;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.IntSetting;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

/**
 * Time of day, pinned to the value of the setting.
 *
 * <p>The value is published to {@code TimeOverride}; the packet hook replaces every incoming server
 * time with it. Writing the level time directly does not survive the next packet - measured in a
 * live client, not assumed.
 *
 * <p>Ranges are vanilla's: 0 sunrise, 6000 noon, 12000 sunset, 18000 midnight.
 */
public final class TimeFeature extends Feature {

    /** Noon. */
    public static final int DEFAULT_TIME = 6000;

    private final IntSetting time = settings().integer("time", DEFAULT_TIME, 0, 24000);
    private final Consumer<Integer> applyListener = value -> apply();
    private TimeOverride override;

    public TimeFeature() {
        super("time", FeatureCategory.WORLD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        override = services.require(TimeOverride.class);
        time.addListener(applyListener);
        apply();
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null) {
            level.setTimeFromServer(level.getGameTime(), time.get(), false);
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        time.removeListener(applyListener);
        if (override != null) {
            override.set(false, 0);
        }
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null) {
            level.setTimeFromServer(level.getGameTime(), level.getDayTime(), true);
        }
        override = null;
    }

    private void apply() {
        if (override != null) {
            override.set(true, time.get());
        }
    }
}
