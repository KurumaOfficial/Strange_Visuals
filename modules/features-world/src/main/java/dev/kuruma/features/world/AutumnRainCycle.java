package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots.AutumnRain;
import dev.kuruma.api.client.OverrideSlots.WeatherLevels;
import java.util.SplittableRandom;

/**
 * The rain of an autumn (ADR-0407): the weather the shader weather's autumn shows, as the levels a tick reads. With
 * {@link AutumnRain#INTERMITTENT} dry spells of 2.5 to 5.5 minutes alternate with spells of rain of 1 to 2.5; with
 * {@code CONTINUOUS} it rains all the time; with {@code NONE} never. The rain is a moderate one ({@link #RAIN}) and comes and goes
 * over about twelve seconds. The first spell is a dry one, so that autumn is seen first. The reference's native code is not in its
 * snapshot, so the lengths are the client's own. Client thread only; nothing here allocates in a tick.
 */
final class AutumnRainCycle implements WeatherLevels {

    /** How hard it rains in a spell of rain. */
    static final float RAIN = 0.7f;
    /** The change of the level in a tick: 0 to full in 12 seconds. */
    static final float RATE = 1.0f / 240.0f;
    static final int DRY_MIN = 3_000;
    static final int DRY_SPAN = 3_600;
    static final int WET_MIN = 1_200;
    static final int WET_SPAN = 1_800;

    private final SplittableRandom random;
    private AutumnRain mode = AutumnRain.INTERMITTENT;
    private boolean raining;
    private int left;
    private float level;

    AutumnRainCycle(long seed) {
        this.random = new SplittableRandom(seed);
        restart();
    }

    /** Starts afresh: dry first, and the level at 0. */
    void restart() {
        raining = false;
        level = 0.0f;
        left = 600 + random.nextInt(DRY_MIN);
    }

    void mode(AutumnRain mode) {
        this.mode = mode;
    }

    /** One tick. */
    void tick() {
        boolean target;
        if (mode == AutumnRain.NONE) {
            target = false;
        } else if (mode == AutumnRain.CONTINUOUS) {
            target = true;
        } else {
            if (--left <= 0) {
                raining = !raining;
                left = raining ? WET_MIN + random.nextInt(WET_SPAN) : DRY_MIN + random.nextInt(DRY_SPAN);
            }
            target = raining;
        }
        float aim = target ? RAIN : 0.0f;
        if (level < aim) {
            level = Math.min(aim, level + RATE * RAIN);
        } else if (level > aim) {
            level = Math.max(aim, level - RATE * RAIN);
        }
    }

    @Override
    public float rain() {
        return level;
    }

    @Override
    public float thunder() {
        return 0.0f;
    }

    @Override
    public float precipitation() {
        return level;
    }

    @Override
    public boolean snow() {
        return false;
    }
}
