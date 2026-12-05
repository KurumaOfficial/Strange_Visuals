package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.MediaPlayback;
import org.junit.jupiter.api.Test;

final class MusicFeatureTest {

    @Test
    void theClockShowsMinutesAndSecondsAndHoursFromAnHour() {
        assertEquals("0:00", MusicFeature.clock(0));
        assertEquals("0:09", MusicFeature.clock(9_999));
        assertEquals("3:05", MusicFeature.clock(185_000));
        assertEquals("1:02:03", MusicFeature.clock(3_723_000));
        assertEquals("0:00", MusicFeature.clock(-5));
    }

    @Test
    void longTextIsCutWithAnEllipsis() {
        assertEquals("Short", MusicFeature.clip("  Short ", 32));
        assertEquals("abcd…", MusicFeature.clip("abcdefgh", 5));
        assertEquals("🎵🎵…", MusicFeature.clip("🎵🎵🎵🎵", 3));
    }

    @Test
    void thePositionRunsOnlyWhilePlayingAndStopsAtTheEnd() {
        long at = 1_000_000_000L;
        MediaPlayback.Track playing = new MediaPlayback.Track(true, "t", "a", "", 10_000, 12_000, true, at);
        assertEquals(11_000, playing.positionAt(at + 1_000_000_000L));
        assertEquals(12_000, playing.positionAt(at + 9_000_000_000L));
        MediaPlayback.Track paused = new MediaPlayback.Track(true, "t", "a", "", 10_000, 12_000, false, at);
        assertEquals(10_000, paused.positionAt(at + 5_000_000_000L));
        MediaPlayback.Track stream = new MediaPlayback.Track(true, "t", "a", "", 10_000, 0, true, at);
        assertEquals(15_000, stream.positionAt(at + 5_000_000_000L));
    }
}
