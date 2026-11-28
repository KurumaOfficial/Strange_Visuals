package dev.kuruma.features.visuals.emote;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

final class EmoteWheelTest {

    private static final EmoteLibrary.Emote A = new EmoteLibrary.Emote("a", null, null, null, List.of(), null);
    private static final EmoteLibrary.Emote B = new EmoteLibrary.Emote("b", null, null, null, List.of(), null);
    private static final EmoteLibrary.Emote C = new EmoteLibrary.Emote("c", null, null, null, List.of(), null);
    private static final EmoteLibrary.Emote D = new EmoteLibrary.Emote("d", null, null, null, List.of(), null);

    @Test
    void picksTheSectorUnderTheCursorPastFourFifthsOfItsReach() {
        EmoteWheel wheel = new EmoteWheel();
        wheel.open(List.of(A, B, C, D), List.of("A", "B", "C", "D"), "?", 0);
        wheel.turn(0, -20);
        wheel.moveCursor();
        assertEquals(-1, wheel.picked(), "28 units out is short of 32.8");
        wheel.turn(0, -10);
        wheel.moveCursor();
        assertEquals(0, wheel.picked(), "straight up is the first sector");
        wheel.turn(200, 30);
        wheel.moveCursor();
        assertEquals(1, wheel.picked(), "right, clipped to the reach, is the second of four");
        wheel.turn(-400, -30);
        wheel.moveCursor();
        assertEquals(3, wheel.picked());
        assertSame(D, wheel.close(10));
        assertNull(wheel.close(20));
    }

    @Test
    void showsAtMostSevenAndOpensWithTheBackOutCurve() {
        EmoteWheel wheel = new EmoteWheel();
        List<EmoteLibrary.Emote> nine = Collections.nCopies(9, A);
        wheel.open(nine, Collections.nCopies(9, "A"), "?", 1000);
        wheel.turn(0, 50);
        wheel.moveCursor();
        assertEquals(3, wheel.picked(), "straight down of seven sectors");
        assertEquals(dev.kuruma.features.visuals.anim.OpenCurve.backOut(0), wheel.progress(1000), 1.0e-9);
        assertEquals(dev.kuruma.features.visuals.anim.OpenCurve.backOut(0.5), wheel.progress(1125), 1.0e-9);
        assertEquals(1.0, wheel.progress(1250), 1.0e-9);
        wheel.close(2000);
        assertEquals(1.0 - 0.25, wheel.progress(2075), 1.0e-9);
        assertEquals(0.0, wheel.progress(2150), 1.0e-9);
    }
}
