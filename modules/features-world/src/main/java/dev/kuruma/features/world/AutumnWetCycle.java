package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots.AutumnWet;
import dev.kuruma.api.client.OverrideSlots.WeatherLevels;
import java.util.SplittableRandom;

/**
 * The shower of an autumn (ADR-0407): the weather the shader weather's autumn shows, as the levels a tick reads. With
 * {@link AutumnWet#INTERMITTENT} dry spells of 2.5 to 5.5 minutes alternate with spells of shower of 1 to 2.5; with
 * {@code CONTINUOUS} it showers all the time; with {@code NONE} never. The shower is a moderate one ({@link #RAIN}) and comes and goes
 * over about twelve seconds. The first spell is a dry one, so that autumn is seen first. The reference's native code is not in its
 * snapshot, so the lengths are the client's own. Client thread only; nothing here allocates in a tick.
 */
final class AutumnWetCycle implements WeatherLevels {

    /** How hard it showers in a spell of shower. */
    static final float RAIN = 0.7f;
    /** The change of the level in a tick: 0 to full in 12 seconds. */
    static final float RATE = 1.0f / 240.0f;
    static final int DRY_MIN = 3_000;
    static final int DRY_SPAN = 3_600;
    static final int WET_MIN = 1_200;
    static final int WET_SPAN = 1_800;

    private final SplittableRandom random;
    private AutumnWet mode = AutumnWet.INTERMITTENT;
    private boolean showering;
    private int left;
    private float level;

    AutumnWetCycle(long seed) {
        this.random = new SplittableRandom(seed);
        restart();
    }

    /** Starts afresh: dry first, and the level at 0. */
    void restart() {
        showering = false;
        level = 0.0f;
        left = 600 + random.nextInt(DRY_MIN);
    }

    void mode(AutumnWet mode) {
        this.mode = mode;
    }

    /** One tick. */
    void tick() {
        boolean target;
        if (mode == AutumnWet.NONE) {
            target = false;
        } else if (mode == AutumnWet.CONTINUOUS) {
            target = true;
        } else {
            if (--left <= 0) {
                showering = !showering;
                left = showering ? WET_MIN + random.nextInt(WET_SPAN) : DRY_MIN + random.nextInt(DRY_SPAN);
            }
            target = showering;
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
