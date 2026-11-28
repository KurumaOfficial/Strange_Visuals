package dev.kuruma.hooks;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.WeatherLevels;
import java.util.function.Consumer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.WeatherAttributes.WeatherAccess;
import net.minecraft.world.level.Level;

/** Vanilla environment layers evaluated with local weather for the camera. */
public final class VisualWeatherEnvironment implements WeatherAccess {
    private static final ThreadLocal<Build> BUILD = new ThreadLocal<>();

    private final EnvironmentAttributeSystem attributes;
    private WeatherLevels weather;
    /** The levels the cached values were worked out for; gliding weather changes them in place. */
    private float seenRain;
    private float seenThunder;

    public VisualWeatherEnvironment(WeatherLevels weather, Consumer<EnvironmentAttributeSystem.Builder> addLayers) {
        this.weather = weather;
        seenRain = weather.rain();
        seenThunder = weather.thunder();
        var builder = EnvironmentAttributeSystem.builder();
        Build previous = BUILD.get();
        BUILD.set(new Build(builder, this));
        try {
            addLayers.accept(builder);
            attributes = builder.build();
        } finally {
            if (previous == null) {
                BUILD.remove();
            } else {
                BUILD.set(previous);
            }
        }
    }

    public static WeatherLevels active(Level level) {
        WeatherLevels weather = selected();
        return weather != null && level instanceof ClientLevel && level.canHaveWeather() ? weather : null;
    }

    /** The local weather chosen: clear while weather is hidden, else the feature's, else none. */
    public static WeatherLevels selected() {
        return RuntimeBridge.hideVanillaOverlay(OverrideSlots.OverlayEffect.WEATHER)
            ? OverrideSlots.VisualWeather.CLEAR : RuntimeBridge.override(OverrideSlots.VISUAL_WEATHER);
    }

    public static WeatherAccess weatherAccess(EnvironmentAttributeSystem.Builder builder, WeatherAccess vanilla) {
        Build build = BUILD.get();
        return build != null && build.builder() == builder ? build.weather() : vanilla;
    }

    /** Only the camera's rendered sky, weather colours and lighting use the alternative system. */
    public static boolean affects(EnvironmentAttribute<?> attribute) {
        return attribute == EnvironmentAttributes.SKY_COLOR || attribute == EnvironmentAttributes.FOG_COLOR
            || attribute == EnvironmentAttributes.CLOUD_COLOR || attribute == EnvironmentAttributes.SKY_LIGHT_LEVEL
            || attribute == EnvironmentAttributes.SKY_LIGHT_COLOR || attribute == EnvironmentAttributes.SKY_LIGHT_FACTOR
            || attribute == EnvironmentAttributes.STAR_BRIGHTNESS || attribute == EnvironmentAttributes.SUNRISE_SUNSET_COLOR;
    }

    public EnvironmentAttributeSystem attributes(WeatherLevels current) {
        if (this.weather != current || seenRain != current.rain() || seenThunder != current.thunder()) {
            this.weather = current;
            seenRain = current.rain();
            seenThunder = current.thunder();
            invalidateTickCache();
        }
        return attributes;
    }

    public void invalidateTickCache() {
        attributes.invalidateTickCache();
    }

    @Override
    public float rainLevel() {
        return weather.rain();
    }

    @Override
    public float thunderLevel() {
        return weather.thunder();
    }

    public interface Provider {
        EnvironmentAttributeSystem kuruma$visualWeatherAttributes(WeatherLevels weather);
    }

    private record Build(EnvironmentAttributeSystem.Builder builder, WeatherAccess weather) {
    }
}
