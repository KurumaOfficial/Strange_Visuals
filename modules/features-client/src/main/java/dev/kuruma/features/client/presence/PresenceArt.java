package dev.kuruma.features.client.presence;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * The animation's frames and the keys of the pictures they use. A key is the season and the frame number
 * from 1: {@code winter_1} .. {@code autumn_4}; the three small pictures are {@link PresenceState#imageKey()}.
 * The owner uploads them under these names to the application's art assets (ADR-0420).
 *
 * <p>The New Year (ADR-0477) has one animated picture for all its frames. Pictures uploaded to the application are
 * shown still, so this one is a link: the build packs it from {@code gradle.properties} into
 * {@value #PICTURES_RESOURCE}. Without a link the uploaded still picture {@value #NEW_YEAR_KEY} is used.
 */
public final class PresenceArt {

    /** Frames per season. */
    public static final int FRAMES = 4;
    /** The chat application accepts about five updates in twenty seconds; a frame lasts at least this long. */
    public static final int MIN_INTERVAL_SECONDS = 15;
    public static final int MAX_INTERVAL_SECONDS = 120;

    /** The key of the still New Year picture uploaded to the application, used when there is no link. */
    public static final String NEW_YEAR_KEY = "newyear";
    static final String PICTURES_RESOURCE = "/assets/kuruma/presence/pictures.properties";

    private static final String NEW_YEAR_PICTURE = linkOr(PICTURES_RESOURCE, "newyear", NEW_YEAR_KEY);
    private static final String[][] LARGE = new String[Season.values().length][FRAMES];

    static {
        for (Season season : Season.values()) {
            for (int frame = 0; frame < FRAMES; frame++) {
                LARGE[season.ordinal()][frame] = season == Season.NEW_YEAR
                    ? NEW_YEAR_PICTURE : season.key() + '_' + (frame + 1);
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

    /**
     * Every picture key to upload to the application: sixteen large of the four seasons, the still New Year picture
     * and three small.
     */
    public static List<String> allImageKeys() {
        List<String> keys = new ArrayList<>();
        for (Season season : Season.values()) {
            if (season == Season.NEW_YEAR) {
                keys.add(NEW_YEAR_KEY);
                continue;
            }
            for (int frame = 0; frame < FRAMES; frame++) {
                keys.add(largeImage(season, frame));
            }
        }
        for (PresenceState state : PresenceState.values()) {
            keys.add(state.imageKey());
        }
        return keys;
    }

    /** A link in a packed properties file, when it is an https address; otherwise {@code fallback}. */
    static String linkOr(String resource, String name, String fallback) {
        try (InputStream in = PresenceArt.class.getResourceAsStream(resource)) {
            if (in == null) {
                return fallback;
            }
            Properties links = new Properties();
            try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                links.load(reader);
            }
            String link = links.getProperty(name, "").strip();
            return link.startsWith("https://") ? link : fallback;
        } catch (IOException | IllegalArgumentException unreadable) {
            return fallback;
        }
    }
}
