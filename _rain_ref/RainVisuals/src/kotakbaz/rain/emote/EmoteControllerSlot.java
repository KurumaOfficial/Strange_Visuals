package kotakbaz.rain.emote;

import java.nio.file.Path;

public record EmoteControllerSlot(
        String id,
        String remoteEmoteId,
        Path jsonFile,
        EmoteControllerPreviewPose pose,
        String displayName) {}
