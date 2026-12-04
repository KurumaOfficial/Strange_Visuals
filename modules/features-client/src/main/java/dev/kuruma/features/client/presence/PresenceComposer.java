package dev.kuruma.features.client.presence;

import java.util.Locale;
import java.util.function.UnaryOperator;

/**
 * Builds a {@link Presence} from the state, the season and the frame. The texts come from the lang
 * files through {@code texts}; the address of a server is shown only when the player allows it.
 */
public final class PresenceComposer {

    private PresenceComposer() {
    }

    /**
     * @param address the server address, or {@code null} when there is none; ignored unless {@code showAddress}
     * @param startSeconds Unix time of the start of the current state, or 0 for no elapsed counter
     */
    public static Presence compose(PresenceState state, String address, boolean showAddress, Season season,
                                   int frame, long startSeconds, UnaryOperator<String> texts) {
        String details = switch (state) {
            case MENU -> texts.apply("discordrpc.details.menu");
            case SINGLEPLAYER -> texts.apply("discordrpc.details.single");
            case SERVER -> address != null && showAddress && !address.isBlank()
                ? String.format(Locale.ROOT, texts.apply("discordrpc.details.server.address"), address.strip())
                : texts.apply("discordrpc.details.server");
        };
        String line = texts.apply("discordrpc.frame." + season.key() + '.' + (frame + 1));
        return new Presence(details, line, PresenceArt.largeImage(season, frame),
            texts.apply("discordrpc.large." + season.key()), state.imageKey(), details, startSeconds);
    }
}
