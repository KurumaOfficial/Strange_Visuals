package kotakbaz.rain.emote;

import java.nio.file.Files;
import java.nio.file.Path;

public record EmotePlayerFileStamp(long size, long modifiedAtMillis) {
    public static EmotePlayerFileStamp read(Path var0) throws Exception {
        return new EmotePlayerFileStamp(
                Files.size(var0), Files.getLastModifiedTime(var0).toMillis());
    }
}
