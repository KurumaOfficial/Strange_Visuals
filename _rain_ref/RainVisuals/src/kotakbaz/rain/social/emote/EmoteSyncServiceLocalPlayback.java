package kotakbaz.rain.social.emote;

import java.util.UUID;

public record EmoteSyncServiceLocalPlayback(
        UUID playerUuid,
        String serverAddress,
        String eventId,
        String emoteId,
        boolean published,
        long lastMutationAt) {
    public EmoteSyncServiceLocalPlayback withMutationAt(long var1) {
        return new EmoteSyncServiceLocalPlayback(
                this.playerUuid,
                this.serverAddress,
                this.eventId,
                this.emoteId,
                this.published,
                var1);
    }

    public EmoteSyncServiceLocalPlayback withPublished(boolean var1) {
        return new EmoteSyncServiceLocalPlayback(
                this.playerUuid,
                this.serverAddress,
                this.eventId,
                this.emoteId,
                var1,
                this.lastMutationAt);
    }
}
