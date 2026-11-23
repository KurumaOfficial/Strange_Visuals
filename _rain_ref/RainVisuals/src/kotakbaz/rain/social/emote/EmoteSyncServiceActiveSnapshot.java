package kotakbaz.rain.social.emote;

import java.util.Map;
import java.util.UUID;

public record EmoteSyncServiceActiveSnapshot(
        long serverTime, Map<UUID, EmoteSyncServiceRemoteState> states) {}
