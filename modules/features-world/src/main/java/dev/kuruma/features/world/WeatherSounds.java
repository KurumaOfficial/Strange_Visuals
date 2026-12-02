package dev.kuruma.features.world;

import dev.kuruma.api.client.Sounds;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

/**
 * The ambient loop of the weather the client shows (ADR-0317): a downpour, the storm and snow, each with its recording,
 * and the quieter downpour recording while the player stands under a roof, or the Halloween sky's. It fades in and out over
 * about a second when the weather or the roof changes, and goes in the game's weather sound category, so that category's
 * slider moves it too. The sounds themselves are the client's sound service's ({@link Sounds#loop}, {@link Sounds#playFlat};
 * ADR-0352); this keeps the policy: which recording, when the Halloween accents come. Two of these exist (the time feature's
 * weather and the Halloween sky); one {@link LoopArbiter} lets only one loop sound, and they take turns by whole cycles
 * (ADR-0357), and the accents come only over the Halloween loop. Client thread only.
 */
final class WeatherSounds {

    /** The weather this plays for. */
    enum Kind { DOWNPOUR, THUNDER, SNOW, BLIZZARD, HALLOWEEN, AUTUMN }

    /** The one-shot recordings that now and then come over the Halloween loop, and the quiet between them in ticks. */
    private static final String[] ACCENTS = {"weather/bell", "weather/moan", "weather/gust", "weather/leaves"};
    private static final int ACCENT_MIN = 160;
    private static final int ACCENT_SPAN = 400;
    private static final float ACCENT_GAIN = 0.7f;

    private final LoopArbiter.Slot slot;
    private Sounds sounds;
    private final LoopArbiter arbiter;
    private int accentIn;

    WeatherSounds() {
        this(LoopArbiter.shared());
    }

    WeatherSounds(LoopArbiter arbiter) {
        this.arbiter = arbiter;
        this.slot = arbiter.slot();
    }

    /** Gives the weather the client's sound service; until then it is silent. */
    void bind(Sounds sounds) {
        this.sounds = sounds;
        arbiter.bind(sounds);
    }

    /** The event of the recording for a weather and a place, or {@code null} for silence (snow under a roof). */
    static String event(Kind kind, boolean outside) {
        return switch (kind) {
            case DOWNPOUR -> outside ? "weather/downpour" : "weather/downpour_inside";
            case THUNDER -> outside ? "weather/storm" : "weather/downpour_inside";
            case SNOW -> outside ? "weather/snow" : null;
            case BLIZZARD -> outside ? "weather/blizzard" : "weather/blizzard_inside";
            case HALLOWEEN -> outside ? "weather/halloween" : null;
            case AUTUMN -> outside ? "weather/autumn" : null;
        };
    }

    /** Once a tick: the loop for {@code kind} at {@code volume}, or none when {@code kind} is {@code null}. */
    void tick(Minecraft minecraft, Kind kind, float volume) {
        String wanted = null;
        if (kind != null && minecraft.level != null && minecraft.player != null && volume > 0.0f) {
            BlockPos head = BlockPos.containing(minecraft.player.getEyePosition());
            wanted = event(kind, minecraft.level.canSeeSky(head));
        }
        // A recording is wanted only with a level and a player; the world's random is read only for the accents.
        boolean accents = wanted != null && kind == Kind.HALLOWEEN;
        follow(wanted, accents, volume, accents ? minecraft.level.random : null);
    }

    /**
     * The part of a tick that does not look at the game: offer the arbiter the loop of {@code wanted} (none when {@code null})
     * at {@code volume}, and with {@code accents}, while this loop is the one that sounds, now and then play one of the
     * accents ({@code random} is the world's).
     */
    void follow(String wanted, boolean accents, float volume, RandomSource random) {
        if (sounds == null) {
            return;
        }
        slot.offer(wanted, volume);
        // An accent over another weather's loop (the downpour) would sound together with it: it waits for its own loop's turn.
        if (wanted == null || !accents || !slot.sounding()) {
            return;
        }
        if (--accentIn <= 0) {
            accentIn = ACCENT_MIN + random.nextInt(ACCENT_SPAN);
            String accent = ACCENTS[random.nextInt(ACCENTS.length)];
            sounds.playFlat(accent, SoundSource.WEATHER, volume * ACCENT_GAIN, 1.0f);
        }
    }

    /** Stops what plays, at once. */
    void stop() {
        slot.release();
    }
}
