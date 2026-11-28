package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import dev.kuruma.api.client.OverrideSlots.WeatherLevels;

/**
 * The sixth style's smooth weather (ADR-0168): the sky's rain gradient, the thunder gradient and
 * the falling precipitation each follow the chosen preset with a {@link TickGlide} that snaps
 * within 0.004, as the reference's. They start from the level's own weather. Snow keeps falling
 * as snow while it fades out to a clear sky. Client thread; read by the render hooks in place.
 */
final class WeatherGlide implements WeatherLevels {

    /** The reference's snap gap for its weather gradients. */
    static final double SNAP = 0.0039999985229912695;

    private final TickGlide rainGlide = new TickGlide(SNAP);
    private final TickGlide thunderGlide = new TickGlide(SNAP);
    private final TickGlide precipitationGlide = new TickGlide(SNAP);
    private float rain;
    private float thunder;
    private float precipitation;
    private boolean snow;
    private boolean seeded;

    /** Starts from the shown weather: the level's rain and thunder, its rain falling. */
    void seed(float levelRain, float levelThunder) {
        rainGlide.reset();
        thunderGlide.reset();
        precipitationGlide.reset();
        rain = levelRain;
        thunder = levelThunder;
        precipitation = levelRain;
        snow = false;
        seeded = true;
    }

    boolean seeded() {
        return seeded;
    }

    /** Forgets the weather shown; the next {@link #seed} starts again. */
    void reset() {
        seeded = false;
    }

    /** One tick at {@code now} milliseconds towards {@code target}. */
    void step(VisualWeather target, long now) {
        rain = (float) rainGlide.step(target.rain(), rain, now);
        thunder = (float) thunderGlide.step(target.thunder(), thunder, now);
        precipitation = (float) precipitationGlide.step(target.precipitation(), precipitation, now);
        if (target.precipitation() > 0 || precipitation <= 0) {
            snow = target.snow();
        }
    }

    @Override
    public float rain() {
        return rain;
    }

    @Override
    public float thunder() {
        return thunder;
    }

    @Override
    public float precipitation() {
        return precipitation;
    }

    @Override
    public boolean snow() {
        return snow;
    }
}
