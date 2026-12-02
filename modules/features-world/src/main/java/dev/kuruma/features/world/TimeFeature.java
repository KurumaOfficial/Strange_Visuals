package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.Sounds;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import java.util.function.Consumer;

/**
 * Time: pins the time of day.
 *
 * <p>The reference's {@code Time} module: the setting is in hours of the day clock, 0-24 (default
 * 12), and its whole part times 1000 is the day time in ticks - 0 sunrise, 6 noon, 12 sunset,
 * 18 midnight.
 *
 * <p>Style 2's named times are presets on top, with its tick values (its "midnight" is
 * 13000, as there); "By hours" keeps the slider. Style 4 can pin an exact day-time tick.
 * Style 5 shares the sunrise and day presets and adds its own sunset and night times, and its
 * falling line glyphs ({@link LineGlyphs}): a toggle group with the colour, the number of lines
 * (20-400, 120), their width (1-8, 2.5), speed (0.1-3, 1) and a halo, the reference's ranges.
 * The sixth style's Atmosphere (ADR-0100) adds its sunset (12500) and midnight (22000), thunder
 * and snow, and the smooth change of {@link DayTimeGlide}; with {@code smoothweather} its weather
 * moves between presets the same way ({@link WeatherGlide}, ADR-0168).
 *
 * <p>{@link Preset#REAL_TIME} follows the computer's clock (ADR-0209): 6:00 is the game's sunrise
 * (tick 0), noon 6000, midnight 18000, each real minute 1000/60 ticks.
 */
public final class TimeFeature extends Feature {

    /** The style 1 hours slider, style 2 and style 5's named times or style 4's tick slider. */
    public enum Preset {
        HOURS(-1), DAY(1000), SUNSET(12000), SUNRISE(23000), NIGHT(18000), MIDNIGHT(13000), NOON(6000), STYLE4(-1),
        STYLE5_SUNSET(13_000), STYLE5_NIGHT(14_000),
        /** The sixth style's sunset and midnight; its day, night and dawn are DAY, NIGHT and SUNRISE. */
        STYLE6_SUNSET(12_500), STYLE6_MIDNIGHT(22_000),
        /** Style 8's dawn, morning, sunset and dusk; its noon and midnight are NOON and NIGHT (ADR-0192). */
        STYLE8_DAWN(23_200), STYLE8_MORNING(1_500), STYLE8_SUNSET(12_200), STYLE8_DUSK(13_400),
        /**
         * Style 7's dawn and dusk (ADR-0402). Its day, noon and midnight are DAY, NOON and NIGHT, and its night is
         * MIDNIGHT: the ticks are the ones the earlier presets have, under the names of the other style.
         */
        STYLE7_DAWN(23_041), STYLE7_DUSK(12_610),
        /** The computer's clock (ADR-0209): its time of day, moved on every tick. */
        REAL_TIME(-1);

        private final long ticks;

        Preset(long ticks) {
            this.ticks = ticks;
        }
    }

    enum WeatherPreset {
        SERVER(null), CLEAR(VisualWeather.CLEAR), RAIN(VisualWeather.RAIN), THUNDER(VisualWeather.THUNDER),
        SNOW(VisualWeather.SNOW);

        private final VisualWeather weather;

        WeatherPreset(VisualWeather weather) {
            this.weather = weather;
        }
    }

    /** How rain looks (ADR-0290): vanilla's, or the eighth style's drops and wet ground, fast or fuller. */
    enum DownpourLook {
        VANILLA, FAST, QUALITY
    }

    /**
     * What the shader weather shows (ADR-0369, ADR-0407): the weather the client shows, or a fixed blizzard, Halloween or autumn.
     */
    enum ShaderMode {
        SHOWN(OverrideSlots.WeatherSpecial.NONE), BLIZZARD(OverrideSlots.WeatherSpecial.BLIZZARD),
        HALLOWEEN(OverrideSlots.WeatherSpecial.HALLOWEEN), AUTUMN(OverrideSlots.WeatherSpecial.AUTUMN);

        private final OverrideSlots.WeatherSpecial special;

        ShaderMode(OverrideSlots.WeatherSpecial special) {
            this.special = special;
        }
    }

    /** The size of the shader weather's particle buffers against the screen (ADR-0369). */
    enum ShaderDetail {
        FULL(OverrideSlots.WeatherDetail.FULL), HALF(OverrideSlots.WeatherDetail.HALF),
        QUARTER(OverrideSlots.WeatherDetail.QUARTER);

        private final OverrideSlots.WeatherDetail detail;

        ShaderDetail(OverrideSlots.WeatherDetail detail) {
            this.detail = detail;
        }
    }

    /** Day-time ticks per hour of the setting. */
    static final long TICKS_PER_HOUR = 1000L;

    private final EnumSetting<Preset> preset = settings().enumValue("preset", Preset.class, Preset.HOURS);
    private final FloatSetting time = settings().when(() -> preset.value() == Preset.HOURS).floating("time", 12.0f, 0.0f, 24.0f);
    private final IntSetting ticks = settings().when(() -> preset.value() == Preset.STYLE4).integer("style4ticks", 0, 0, 24_000);
    private final EnumSetting<WeatherPreset> weather = settings().enumValue("weather", WeatherPreset.class, WeatherPreset.SERVER);
    private final BooleanSetting smooth = settings().bool("smooth", false);
    private final BooleanSetting smoothWeather = settings().when(() -> weather.value() != WeatherPreset.SERVER)
        .bool("smoothweather", false);
    private final BooleanSetting weatherSoundsOn = settings().when(this::soundsAvailable).bool("weathersounds", false);
    private final FloatSetting weatherVolume = settings().when(() -> soundsAvailable() && weatherSoundsOn.get())
        .steppedFloat("weathervolume", 1.0f, 0.1f, 2.0f, 0.1f);
    private final WeatherSounds weatherSounds = new WeatherSounds();
    private final EnumSetting<DownpourLook> downpourLook = settings().enumValue("downpourlook", DownpourLook.class, DownpourLook.VANILLA);
    private final FloatSetting downpourStrength = settings().when(() -> downpourLook.value() != DownpourLook.VANILLA)
        .steppedFloat("downpourstrength", 1.0f, 0.2f, 2.0f, 0.05f);
    private final ColorSetting downpourColor = settings().when(() -> downpourLook.value() != DownpourLook.VANILLA)
        .color("downpourcolor", 0xFFBFD4FF);
    private final BooleanSetting shaderWeather = settings().bool("shaderweather", false);
    private final EnumSetting<ShaderMode> shaderMode = settings().when(shaderWeather::get)
        .enumValue("shaderweathermode", ShaderMode.class, ShaderMode.SHOWN);
    private final FloatSetting shaderStrength = settings().when(shaderWeather::get)
        .steppedFloat("shaderweatherstrength", 1.0f, 0.2f, 2.0f, 0.05f);
    private final FloatSetting shaderWind = settings().when(shaderWeather::get)
        .steppedFloat("shaderweatherwind", 1.0f, 0.0f, 2.0f, 0.1f);
    private final BooleanSetting shaderPuddles = settings().when(shaderWeather::get).bool("shaderweatherpuddles", true);
    private final BooleanSetting shaderReflections = settings().when(() -> shaderWeather.get() && shaderPuddles.get())
        .bool("shaderweatherreflections", true);
    private final BooleanSetting shaderLens = settings().when(shaderWeather::get).bool("shaderweatherlens", true);
    private final BooleanSetting shaderClouds = settings().when(shaderWeather::get).bool("shaderweatherclouds", true);
    private final FloatSetting shaderFog = settings().when(shaderWeather::get)
        .steppedFloat("shaderweatherfog", 1.0f, 0.0f, 2.0f, 0.1f);
    private final EnumSetting<ShaderDetail> shaderDetail = settings().when(shaderWeather::get)
        .enumValue("shaderweatherdetail", ShaderDetail.class, ShaderDetail.HALF);
    private final BooleanSetting shaderTracks = settings().when(shaderWeather::get).bool("shaderweathertracks", true);
    private final IntSetting shaderWisps = settings().when(() -> shaderWeather.get() && shaderMode.value() == ShaderMode.HALLOWEEN)
        .integer("shaderweatherwisps", 6, 0, 8);
    private final FloatSetting shaderEmbers = settings().when(() -> shaderWeather.get() && shaderMode.value() == ShaderMode.HALLOWEEN)
        .steppedFloat("shaderweatherembers", 1.0f, 0.0f, 2.0f, 0.1f);
    private final BooleanSetting shaderFoliage = settings().when(() -> shaderWeather.get() && shaderMode.value() == ShaderMode.AUTUMN)
        .bool("shaderweatherfoliage", true);
    private final BooleanSetting shaderLitter = settings().when(() -> shaderWeather.get() && shaderMode.value() == ShaderMode.AUTUMN)
        .bool("shaderweatherlitter", true);
    private final BooleanSetting shaderTone = settings().when(() -> shaderWeather.get() && shaderMode.value() == ShaderMode.AUTUMN)
        .bool("shaderweathertone", true);
    private final FloatSetting shaderLeaves = settings().when(() -> shaderWeather.get() && shaderMode.value() == ShaderMode.AUTUMN)
        .steppedFloat("shaderweatherleaves", 1.0f, 0.0f, 2.0f, 0.1f);
    private final BooleanSetting shaderShafts = settings().when(() -> shaderWeather.get() && shaderMode.value() == ShaderMode.AUTUMN)
        .bool("shaderweathershafts", true);
    private final FloatSetting shaderAutumnCover = settings()
        .when(() -> shaderWeather.get() && shaderMode.value() == ShaderMode.AUTUMN)
        .steppedFloat("shaderweatherautumncover", 0.55f, 0.0f, 1.0f, 0.05f);
    private final EnumSetting<OverrideSlots.AutumnRain> shaderAutumnRain = settings()
        .when(() -> shaderWeather.get() && shaderMode.value() == ShaderMode.AUTUMN)
        .enumValue("shaderweatherautumnrain", OverrideSlots.AutumnRain.class, OverrideSlots.AutumnRain.INTERMITTENT);
    private final AutumnRainCycle autumnRain = new AutumnRainCycle(System.nanoTime());
    private final Consumer<Object> shaderListener = value -> {
        applyDownpour();
        applyWeather(weather.value());
    };
    private final Consumer<DownpourLook> downpourLookListener = value -> applyDownpour();
    private final Consumer<Float> downpourStrengthListener = value -> applyDownpour();
    private final Consumer<Integer> downpourColorListener = value -> applyDownpour();
    private final WeatherGlide weatherGlide = new WeatherGlide();
    private net.minecraft.client.multiplayer.ClientLevel weatherLevel;
    private final DayTimeGlide glide = new DayTimeGlide();
    private final GroupSetting glyphs = settings().group("glyphs", true, false);
    private final ColorSetting glyphsColor = settings().in(glyphs).color("glyphscolor", 0xFF5FDA8B);
    private final IntSetting glyphsVolume = settings().in(glyphs).integer("glyphsvolume", 120, 20, 400);
    private final FloatSetting glyphsThickness = settings().in(glyphs).steppedFloat("glyphsthickness", 2.5f, 1, 8, 0.5f);
    private final FloatSetting glyphsSpeed = settings().in(glyphs).steppedFloat("glyphsspeed", 1, 0.1f, 3, 0.1f);
    private final BooleanSetting glyphsGlow = settings().in(glyphs).bool("glyphsglow", false);
    private final LineGlyphs lines = new LineGlyphs();
    private WorldRender world;
    private boolean drawing;
    private final Consumer<Integer> ticksListener = value -> apply();
    private final Consumer<Preset> presetListener = value -> apply();
    private final Consumer<Float> applyListener = value -> apply();
    private final Consumer<WeatherPreset> weatherListener = this::applyWeather;
    private final Consumer<Boolean> smoothWeatherListener = value -> applyWeather(weather.value());
    private final Consumer<Boolean> smoothListener = value -> {
        glide.reset();
        apply();
    };
    private Overrides overrides;

    public TimeFeature() {
        super("time", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        world = services.get(WorldRender.class).orElse(null);
        weatherSounds.bind(services.get(Sounds.class).orElse(null));
        time.addListener(applyListener);
        ticks.addListener(ticksListener);
        preset.addListener(presetListener);
        weather.addListener(weatherListener);
        smooth.addListener(smoothListener);
        smoothWeather.addListener(smoothWeatherListener);
        downpourLook.addListener(downpourLookListener);
        downpourStrength.addListener(downpourStrengthListener);
        downpourColor.addListener(downpourColorListener);
        shaderWeather.addListener(shaderListener);
        shaderMode.addListener(shaderListener);
        shaderStrength.addListener(shaderListener);
        shaderWind.addListener(shaderListener);
        shaderPuddles.addListener(shaderListener);
        shaderReflections.addListener(shaderListener);
        shaderLens.addListener(shaderListener);
        shaderClouds.addListener(shaderListener);
        shaderFog.addListener(shaderListener);
        shaderDetail.addListener(shaderListener);
        shaderTracks.addListener(shaderListener);
        shaderWisps.addListener(shaderListener);
        shaderEmbers.addListener(shaderListener);
        shaderFoliage.addListener(shaderListener);
        shaderLitter.addListener(shaderListener);
        shaderTone.addListener(shaderListener);
        shaderLeaves.addListener(shaderListener);
        shaderShafts.addListener(shaderListener);
        shaderAutumnCover.addListener(shaderListener);
        shaderAutumnRain.addListener(shaderListener);
        glide.reset();
        weatherGlide.reset();
        autumnRain.restart();
        apply();
        applyWeather(weather.value());
        applyDownpour();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        time.removeListener(applyListener);
        ticks.removeListener(ticksListener);
        preset.removeListener(presetListener);
        weather.removeListener(weatherListener);
        smooth.removeListener(smoothListener);
        smoothWeather.removeListener(smoothWeatherListener);
        downpourLook.removeListener(downpourLookListener);
        downpourStrength.removeListener(downpourStrengthListener);
        downpourColor.removeListener(downpourColorListener);
        shaderWeather.removeListener(shaderListener);
        shaderMode.removeListener(shaderListener);
        shaderStrength.removeListener(shaderListener);
        shaderWind.removeListener(shaderListener);
        shaderPuddles.removeListener(shaderListener);
        shaderReflections.removeListener(shaderListener);
        shaderLens.removeListener(shaderListener);
        shaderClouds.removeListener(shaderListener);
        shaderFog.removeListener(shaderListener);
        shaderDetail.removeListener(shaderListener);
        shaderTracks.removeListener(shaderListener);
        shaderWisps.removeListener(shaderListener);
        shaderEmbers.removeListener(shaderListener);
        shaderFoliage.removeListener(shaderListener);
        shaderLitter.removeListener(shaderListener);
        shaderTone.removeListener(shaderListener);
        shaderLeaves.removeListener(shaderListener);
        shaderShafts.removeListener(shaderListener);
        shaderAutumnCover.removeListener(shaderListener);
        shaderAutumnRain.removeListener(shaderListener);
        glide.reset();
        weatherGlide.reset();
        weatherLevel = null;
        weatherSounds.stop();
        draw(false);
        world = null;
        lines.clear();
        if (overrides != null) {
            overrides.clear(OverrideSlots.DAY_TIME);
            overrides.clear(OverrideSlots.VISUAL_WEATHER);
            overrides.clear(OverrideSlots.DOWNPOUR_LOOK);
            overrides.clear(OverrideSlots.SHADER_WEATHER);
        }
        overrides = null;
    }

    /**
     * Dev only, {@code -Dkuruma.weathermodefile=PATH}: the first word of the file (SHOWN, BLIZZARD, HALLOWEEN or AUTUMN) sets the
     * shader weather's mode, an optional second (INTERMITTENT, CONTINUOUS, NONE) the autumn's rain, looked at once a second, so that one run of the game can show every mode (ADR-0410). Without the
     * property nothing is read.
     */
    private static final java.nio.file.Path MODE_FILE = System.getProperty("kuruma.weathermodefile") == null ? null
        : java.nio.file.Path.of(System.getProperty("kuruma.weathermodefile"));
    private int modeFileIn;

    private void readModeFile() {
        if (MODE_FILE == null || --modeFileIn > 0) {
            return;
        }
        modeFileIn = 20;
        try {
            String[] words = java.nio.file.Files.readString(MODE_FILE).trim().split("\\s+");
            ShaderMode wanted = ShaderMode.valueOf(words[0]);
            if (wanted != shaderMode.value()) {
                shaderMode.set(wanted);
            }
            if (words.length > 1) {
                OverrideSlots.AutumnRain rain = OverrideSlots.AutumnRain.valueOf(words[1]);
                if (rain != shaderAutumnRain.value()) {
                    shaderAutumnRain.set(rain);
                }
            }
        } catch (java.io.IOException | IllegalArgumentException ignored) {
            // No file yet, or a word that is no mode: leave things as they are.
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        readModeFile();
        if (preset.value() == Preset.REAL_TIME) {
            apply();
        }
        if (smooth.get() && overrides != null) {
            var level = net.minecraft.client.Minecraft.getInstance().level;
            if (level != null) {
                overrides.set(OverrideSlots.DAY_TIME, glide.step(target(), level.getDayTime(), System.currentTimeMillis()));
            }
        } else {
            glide.reset();
        }
        if (seasonWeather() == autumnRain) {
            autumnRain.mode(shaderAutumnRain.value());
            autumnRain.tick();
        }
        stepWeather();
        soundWeather();
        draw(glyphs.get());
        if (!glyphs.get()) {
            lines.clear();
            return;
        }
        lines.configure(glyphsColor.get(), glyphsThickness.get(), glyphsGlow.get());
        lines.tick(glyphsVolume.get(), glyphsSpeed.get());
    }

    /** Listens to the world pass only while the glyphs are on. */
    private void draw(boolean on) {
        if (world != null && on != drawing) {
            if (on) {
                world.addListener(lines);
            } else {
                world.removeListener(lines);
            }
            drawing = on;
        }
    }

    /**
     * The loop of the shown weather's recording (ADR-0317): rain, the storm or snow by the preset, as loud as what falls
     * on screen, so the smooth weather brings it in and out.
     */
    private void soundWeather() {
        net.minecraft.client.Minecraft minecraft = net.minecraft.client.Minecraft.getInstance();
        if (weatherSoundsOn.get() && overrides != null && shaderWeather.get() && shaderMode.value() != ShaderMode.SHOWN) {
            // The shader weather's fixed weathers (ADR-0407): each has its own loop; an autumn in rain has the downpour's.
            WeatherSounds.Kind fixed = switch (shaderMode.value()) {
                case BLIZZARD -> WeatherSounds.Kind.BLIZZARD;
                case HALLOWEEN -> WeatherSounds.Kind.HALLOWEEN;
                default -> autumnRain.precipitation() > AUTUMN_RAIN_SOUND ? WeatherSounds.Kind.DOWNPOUR : WeatherSounds.Kind.AUTUMN;
            };
            weatherSounds.tick(minecraft, fixed, weatherVolume.get());
            return;
        }
        WeatherPreset preset = weather.value();
        WeatherSounds.Kind kind = !weatherSoundsOn.get() || overrides == null ? null : switch (preset) {
            case RAIN -> WeatherSounds.Kind.DOWNPOUR;
            case THUNDER -> WeatherSounds.Kind.THUNDER;
            case SNOW -> WeatherSounds.Kind.SNOW;
            default -> null;
        };
        OverrideSlots.WeatherLevels shown = kind == null ? null : overrides.get(OverrideSlots.VISUAL_WEATHER);
        float falling = shown == null ? 0.0f : Math.clamp(shown.precipitation(), 0.0f, 1.0f);
        weatherSounds.tick(minecraft, falling > 0.0f ? kind : null, weatherVolume.get() * falling);
    }

    /** How hard it must rain in an autumn for the downpour's recording to replace the autumn's. */
    private static final float AUTUMN_RAIN_SOUND = 0.15f;

    /** Whether the weather sounds can be asked for: a weather preset, or one of the shader weather's fixed weathers. */
    private boolean soundsAvailable() {
        return weather.value() != WeatherPreset.SERVER || shaderWeather.get() && shaderMode.value() != ShaderMode.SHOWN;
    }

    /**
     * The weather that Halloween and autumn fix (ADR-0407): Halloween is dry; autumn rains by its schedule or not at all. Null
     * for the other modes, and when the shader weather is off.
     */
    private OverrideSlots.WeatherLevels seasonWeather() {
        if (!shaderWeather.get()) {
            return null;
        }
        return switch (shaderMode.value()) {
            case HALLOWEEN -> VisualWeather.CLEAR;
            case AUTUMN -> shaderAutumnRain.value() == OverrideSlots.AutumnRain.NONE ? VisualWeather.CLEAR : autumnRain;
            default -> null;
        };
    }

    private void applyWeather(WeatherPreset preset) {
        if (overrides == null) {
            return;
        }
        OverrideSlots.WeatherLevels fixed = seasonWeather();
        if (fixed != null) {
            weatherGlide.reset();
            overrides.set(OverrideSlots.VISUAL_WEATHER, fixed);
        } else if (preset.weather == null) {
            weatherGlide.reset();
            overrides.clear(OverrideSlots.VISUAL_WEATHER);
        } else if (smoothWeather.get()) {
            seedWeather(clientLevel());
            overrides.set(OverrideSlots.VISUAL_WEATHER, weatherGlide);
        } else {
            weatherGlide.reset();
            overrides.set(OverrideSlots.VISUAL_WEATHER, preset.weather);
        }
    }

    /**
     * Publishes the shader weather (ADR-0369) or, without it, the eighth style's rain, or takes both back when vanilla's
     * is chosen (ADR-0290). The shader weather draws rain and snow itself, so it stands in for the eighth style's rain.
     */
    private void applyDownpour() {
        if (overrides == null) {
            return;
        }
        if (shaderWeather.get()) {
            overrides.clear(OverrideSlots.DOWNPOUR_LOOK);
            overrides.set(OverrideSlots.SHADER_WEATHER, new OverrideSlots.ShaderWeatherLook(shaderMode.value().special,
                shaderStrength.get(), shaderWind.get(), shaderPuddles.get(), shaderReflections.get() && shaderPuddles.get(),
                shaderLens.get(), shaderClouds.get(), shaderFog.get(), shaderDetail.value().detail,
                new OverrideSlots.SeasonLook(shaderTracks.get(), shaderWisps.get(), shaderEmbers.get(), shaderFoliage.get(),
                    shaderLitter.get(), shaderTone.get(), shaderLeaves.get(), shaderShafts.get(), shaderAutumnCover.get(),
                    shaderAutumnRain.value())));
            return;
        }
        overrides.clear(OverrideSlots.SHADER_WEATHER);
        if (downpourLook.value() == DownpourLook.VANILLA) {
            overrides.clear(OverrideSlots.DOWNPOUR_LOOK);
        } else {
            overrides.set(OverrideSlots.DOWNPOUR_LOOK, new OverrideSlots.DownpourLook(downpourLook.value() == DownpourLook.QUALITY,
                downpourStrength.get(), downpourColor.get() & 0xFFFFFF));
        }
    }

    private static net.minecraft.client.multiplayer.ClientLevel clientLevel() {
        var minecraft = net.minecraft.client.Minecraft.getInstance();
        return minecraft == null ? null : minecraft.level;
    }

    /** Starts the smooth weather from what is shown: the preset in use, else the level's own. */
    private void seedWeather(net.minecraft.client.multiplayer.ClientLevel level) {
        if (weatherGlide.seeded() && level == weatherLevel) {
            return;
        }
        weatherLevel = level;
        OverrideSlots.WeatherLevels shown = overrides.get(OverrideSlots.VISUAL_WEATHER);
        if (shown != null && shown != weatherGlide) {
            weatherGlide.seed(shown.rain(), shown.thunder());
        } else if (level != null) {
            weatherGlide.seed(level.getRainLevel(1.0f), level.getThunderLevel(1.0f));
        } else {
            weatherGlide.reset();
        }
    }

    /** Once a tick the smooth weather moves towards the preset, from the new level's after a change. */
    private void stepWeather() {
        WeatherPreset preset = weather.value();
        if (overrides == null || preset.weather == null || !smoothWeather.get() || seasonWeather() != null) {
            return;
        }
        var level = clientLevel();
        if (level == null) {
            weatherGlide.reset();
            weatherLevel = null;
            return;
        }
        seedWeather(level);
        weatherGlide.step(preset.weather, System.currentTimeMillis());
    }

    /** The day time the setting stands for, in ticks. */
    static long dayTime(float hours) {
        return (long) hours * TICKS_PER_HOUR;
    }

    /**
     * The day time a clock time stands for, in ticks: 6:00 is tick 0 (sunrise), and the day's
     * 24 000 ticks run evenly through the 86 400 seconds.
     */
    static long realDayTime(int secondOfDay) {
        int fromSunrise = Math.floorMod(secondOfDay - 6 * 3600, 86_400);
        return fromSunrise * 24_000L / 86_400L;
    }

    private long target() {
        Preset chosen = preset.value();
        return switch (chosen) {
            case HOURS -> dayTime(time.get());
            case STYLE4 -> ticks.get();
            case REAL_TIME -> realDayTime(java.time.LocalTime.now().toSecondOfDay());
            default -> chosen.ticks;
        };
    }

    private void apply() {
        if (overrides != null && !smooth.get()) {
            overrides.set(OverrideSlots.DAY_TIME, target());
        }
    }
}
