package dev.kuruma.features.client.intro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/** The start-up intro's timeline and the files it is played from (ADR-0475). */
final class IntroClockTest {

    private static final String FOLDER = "/assets/kuruma/intro/";

    @Test
    void framesFollowTheClockAndTheLastOneIsHeldToTheEnd() {
        IntroClock clock = new IntroClock(50, 354, 960, 540, 8000);
        assertEquals(0, clock.frameAt(-5));
        assertEquals(0, clock.frameAt(0));
        assertEquals(0, clock.frameAt(19));
        assertEquals(1, clock.frameAt(20));
        assertEquals(175, clock.frameAt(3500));
        assertEquals(353, clock.frameAt(7060));
        assertEquals(353, clock.frameAt(7999), "the last frame is held");
        assertFalse(clock.finished(7999));
        assertTrue(clock.finished(8000));
    }

    @Test
    void aTimelineWithNothingInItIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> new IntroClock(50, 0, 960, 540, 8000));
        assertThrows(IllegalArgumentException.class, () -> new IntroClock(0, 10, 960, 540, 8000));
    }

    @Test
    void theBundledTimelineNamesFramesThatAreAllThere() throws IOException {
        IntroClock clock;
        try (InputStream in = IntroClockTest.class.getResourceAsStream(FOLDER + "intro.json")) {
            assertNotNull(in, "intro.json is bundled");
            clock = IntroClock.parse(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        }
        assertEquals(960, clock.width());
        assertEquals(540, clock.height());
        assertTrue(clock.frames() * 1000L / clock.fps() <= clock.length(), "the frames fit in the intro's length");
        for (int i = 0; i < clock.frames(); i++) {
            assertNotNull(IntroClockTest.class.getResource(FOLDER + "frames/" + String.format("%03d.png", i)), "frame " + i);
        }
        assertNull(IntroClockTest.class.getResource(FOLDER + "frames/" + String.format("%03d.png", clock.frames())),
            "no frame past the count");
        assertNotNull(IntroClockTest.class.getResource(FOLDER + "intro.ogg"), "the sound is bundled");
    }
}
