package kotakbaz.rain.integration.media;

import java.io.IOException;
import java.util.List;

interface MediaSource extends AutoCloseable {
    List<MediaSession> read() throws IOException;

    @Override
    void close();
}
