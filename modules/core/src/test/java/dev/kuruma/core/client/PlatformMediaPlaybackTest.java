package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.MediaPlayback;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

final class PlatformMediaPlaybackTest {

    @TempDir
    Path directory;

    @Test
    void theHelperShipsInTheCore() {
        assertTrue(PlatformMediaPlayback.class.getResource(PlatformMediaPlayback.HELPER_RESOURCE) != null);
    }

    @Test
    void anUnsupportedPlatformReportsNothingAndStartsNothing() {
        PlatformMediaPlayback media = new PlatformMediaPlayback(directory, false);
        assertFalse(media.supported());
        media.acquire();
        assertSame(MediaPlayback.Track.NONE, media.track());
        media.command(MediaPlayback.Command.TOGGLE);
        media.release();
        media.release();
        assertSame(MediaPlayback.Track.NONE, media.track());
    }

    @Test
    void theHelpersLinesBecomeTracks() {
        PlatformMediaPlayback media = new PlatformMediaPlayback(directory, false);
        media.accept("{\"t\":\"state\",\"title\":\"Song \\\"A\\\"\",\"artist\":\"Band\",\"album\":\"LP\",\"pos\":1500,"
            + "\"dur\":200000,\"playing\":true,\"app\":\"player\"}");
        MediaPlayback.Track track = media.track();
        assertTrue(track.present());
        assertEquals("Song \"A\"", track.title());
        assertEquals("Band", track.artist());
        assertEquals("LP", track.album());
        assertEquals(1500, track.position());
        assertEquals(200000, track.duration());
        assertTrue(track.playing());
        media.accept("not json");
        media.accept("[1,2]");
        media.accept("{\"t\":\"unknown\"}");
        assertSame(track, media.track());
        media.accept("{\"t\":\"none\"}");
        assertSame(MediaPlayback.Track.NONE, media.track());
    }
}
