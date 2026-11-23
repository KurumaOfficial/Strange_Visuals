package kotakbaz.rain.social.emote;

import java.nio.file.Path;

public record EmoteCatalogRemoteEmote(
        String id,
        String name,
        String animationPath,
        String sha256,
        int size,
        int durationTicks,
        Path cachedFile) {}
