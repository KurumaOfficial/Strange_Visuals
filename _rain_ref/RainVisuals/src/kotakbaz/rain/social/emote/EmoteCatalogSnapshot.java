package kotakbaz.rain.social.emote;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public record EmoteCatalogSnapshot(
        List<EmoteCatalogRemoteEmote> entries,
        Map<String, EmoteCatalogRemoteEmote> byId,
        Map<Path, EmoteCatalogRemoteEmote> byFile,
        List<Path> files) {
    public static EmoteCatalogSnapshot empty() {
        return new EmoteCatalogSnapshot(List.of(), Map.of(), Map.of(), List.of());
    }
}
