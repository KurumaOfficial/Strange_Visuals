package dev.kuruma.features.client.presence;

import java.util.ArrayList;
import java.util.List;

/**
 * The animation's frames and the keys of the pictures they use. A key is the season and the frame number
 * from 1: {@code winter_1} .. {@code autumn_4}; the three small pictures are {@link PresenceState#imageKey()}.
 * The owner uploads them under these names to the application's art assets (ADR-0420).
 */
public final class PresenceArt {

    /** Frames per season. */
    public static final int FRAMES = 4;
    /** The chat application accepts about five updates in twenty seconds; a frame lasts at least this long. */
    public static final int MIN_INTERVAL_SECONDS = 15;
    public static final int MAX_INTERVAL_SECONDS = 120;

    private static final String[][] LARGE = new String[Season.values().length][FRAMES];

    static {
        for (Season season : Season.values()) {
            for (int frame = 0; frame < FRAMES; frame++) {
                LARGE[season.ordinal()][frame] = season.key() + '_' + (frame + 1);
            }
        }
    }

    private PresenceArt() {
    }

    /** The key of the large picture of a frame (0-based). */
    public static String largeImage(Season season, int frame) {
        return LARGE[season.ordinal()][frame];
    }

    /**
     * The frame shown {@code elapsedMillis} after the animation began: one step every interval, round and round.
     * Without animation it is always the first frame.
     */
    public static int frameAt(long elapsedMillis, int intervalSeconds, boolean animated) {
        if (!animated || elapsedMillis <= 0) {
            return 0;
        }
        long step = elapsedMillis / (intervalSeconds * 1000L);
        return (int) (step % FRAMES);
    }

    /** Every picture key the presence can use: sixteen large and three small. */
    public static List<String> allImageKeys() {
        List<String> keys = new ArrayList<>();
        for (Season season : Season.values()) {
            for (int frame = 0; frame < FRAMES; frame++) {
                keys.add(largeImage(season, frame));
            }
        }
        for (PresenceState state : PresenceState.values()) {
            keys.add(state.imageKey());
        }
        return keys;
    }
}
