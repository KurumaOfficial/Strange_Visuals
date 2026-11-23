package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import java.util.function.Consumer;

/**
 * Time: pins the time of day.
 *
 * <p>The reference's {@code Time} module: the setting is in hours of the day clock, 0-24 (default
 * 12), and its whole part times 1000 is the day time in ticks - 0 sunrise, 6 noon, 12 sunset,
 * 18 midnight.
 *
 * <p>Strange Visuals' named times are presets on top, with its tick values (its "midnight" is
 * 13000, as there); "By hours" keeps the slider. System can pin an exact day-time tick.
 * Linken shares the sunrise and day presets and adds its own sunset and night times.
 */
public final class TimeFeature extends Feature {

    /** The SOUP hours slider, Strange and Linken's named times or System's tick slider. */
    public enum Preset {
        HOURS(-1), DAY(1000), SUNSET(12000), SUNRISE(23000), NIGHT(18000), MIDNIGHT(13000), NOON(6000), SYSTEM(-1),
        LINKEN_SUNSET(13_000), LINKEN_NIGHT(14_000);

        private final long ticks;

        Preset(long ticks) {
            this.ticks = ticks;
        }
    }

    enum WeatherPreset {
        SERVER(null), CLEAR(VisualWeather.CLEAR), RAIN(VisualWeather.RAIN);

        private final VisualWeather weather;

        WeatherPreset(VisualWeather weather) {
            this.weather = weather;
        }
    }

    /** Day-time ticks per hour of the setting. */
    static final long TICKS_PER_HOUR = 1000L;

    private final EnumSetting<Preset> preset = settings().enumValue("preset", Preset.class, Preset.HOURS);
    private final FloatSetting time = settings().when(() -> preset.value() == Preset.HOURS).floating("time", 12.0f, 0.0f, 24.0f);
    private final IntSetting ticks = settings().when(() -> preset.value() == Preset.SYSTEM).integer("systemticks", 0, 0, 24_000);
    private final EnumSetting<WeatherPreset> weather = settings().enumValue("weather", WeatherPreset.class, WeatherPreset.SERVER);
    private final Consumer<Integer> ticksListener = value -> apply();
    private final Consumer<Preset> presetListener = value -> apply();
    private final Consumer<Float> applyListener = value -> apply();
    private final Consumer<WeatherPreset> weatherListener = this::applyWeather;
    private Overrides overrides;

    public TimeFeature() {
        super("time", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        time.addListener(applyListener);
        ticks.addListener(ticksListener);
        preset.addListener(presetListener);
        weather.addListener(weatherListener);
        apply();
        applyWeather(weather.value());
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        time.removeListener(applyListener);
        ticks.removeListener(ticksListener);
        preset.removeListener(presetListener);
        weather.removeListener(weatherListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.DAY_TIME);
            overrides.clear(OverrideSlots.VISUAL_WEATHER);
        }
        overrides = null;
    }

    private void applyWeather(WeatherPreset preset) {
        if (preset.weather == null) {
            overrides.clear(OverrideSlots.VISUAL_WEATHER);
        } else {
            overrides.set(OverrideSlots.VISUAL_WEATHER, preset.weather);
        }
    }

    /** The day time the setting stands for, in ticks. */
    static long dayTime(float hours) {
        return (long) hours * TICKS_PER_HOUR;
    }

    private void apply() {
        if (overrides != null) {
            Preset chosen = preset.value();
            long dayTime = switch (chosen) {
                case HOURS -> dayTime(time.get());
                case SYSTEM -> ticks.get();
                default -> chosen.ticks;
            };
            overrides.set(OverrideSlots.DAY_TIME, dayTime);
        }
    }
}
