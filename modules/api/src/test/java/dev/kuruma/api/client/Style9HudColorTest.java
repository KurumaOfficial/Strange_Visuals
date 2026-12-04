package dev.kuruma.api.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.management.ManagementFactory;
import org.junit.jupiter.api.Test;

import dev.kuruma.api.client.Style9HudColor.Mode;

final class Style9HudColorTest {

    private static final int LAVENDER = 0xFFBD99FF;
    private static final int PINK = 0xFF69568F;
    private static final int RED = 0xFFFF0000;
    private static final int GREEN = 0xFF00FF00;
    private static final int BLUE = 0xFF0000FF;

    private static int[] nine(int... first) {
        int[] colors = new int[Style9HudColor.MAX_COLORS];
        java.util.Arrays.fill(colors, -1);
        System.arraycopy(first, 0, colors, 0, first.length);
        return colors;
    }

    private static Style9HudColor of(Mode mode, int steps, int speed, int amount, boolean mix) {
        return new Style9HudColor(mode, PINK, steps, speed, amount, mix, nine(RED, GREEN, BLUE));
    }

    /** Colours match when every channel is within one: the reference blends in floats and rounds. */
    private static void assertColor(int expected, int actual, String what) {
        for (int shift = 0; shift <= 24; shift += 8) {
            int want = expected >>> shift & 0xFF;
            int got = actual >>> shift & 0xFF;
            assertTrue(Math.abs(want - got) <= 1, what + ": expected " + Integer.toHexString(expected) + " but was "
                + Integer.toHexString(actual));
        }
    }

    // ---- the value ----

    @Test
    void theDefaultsAreTheReferencesOwn() {
        Style9HudColor d = Style9HudColor.DEFAULT;
        assertEquals(Mode.NONE, d.mode());
        assertEquals(0xFF69568F, d.second());
        assertEquals(5, d.steps());
        assertEquals(50, d.speed());
        assertEquals(5, d.amount());
        assertTrue(d.mix());
        for (int i = 0; i < Style9HudColor.MAX_COLORS; i++) {
            assertEquals(-1, d.colorAt(i));
        }
        assertFalse(d.moves());
    }

    @Test
    void theModesAreInTheReferencesOrder() {
        assertEquals(java.util.List.of(Mode.NONE, Mode.BREATHE, Mode.RAINBOW, Mode.RAW),
            java.util.List.of(Mode.values()));
    }

    @Test
    void everyModeButNoneMoves() {
        assertFalse(of(Mode.NONE, 5, 50, 3, true).moves());
        assertTrue(of(Mode.BREATHE, 5, 50, 3, true).moves());
        assertTrue(of(Mode.RAINBOW, 5, 50, 3, true).moves());
        assertTrue(of(Mode.RAW, 5, 50, 3, true).moves());
    }

    @Test
    void theSettingsAreClampedIntoTheirRanges() {
        Style9HudColor low = new Style9HudColor(Mode.RAW, PINK, -4, 0, 1, true, nine());
        assertEquals(1, low.steps());
        assertEquals(1, low.speed());
        assertEquals(2, low.amount());
        Style9HudColor high = new Style9HudColor(Mode.RAW, PINK, 30, 100, 40, true, nine());
        assertEquals(30, high.steps());
        assertEquals(100, high.speed());
        assertEquals(Style9HudColor.MAX_COLORS, high.amount());
    }

    @Test
    void tooFewColoursAreRefused() {
        assertThrows(IllegalArgumentException.class,
            () -> new Style9HudColor(Mode.RAW, PINK, 5, 50, 3, true, new int[Style9HudColor.MAX_COLORS - 1]));
    }

    @Test
    void sameAsComparesEverySetting() {
        Style9HudColor base = of(Mode.RAW, 5, 50, 3, true);
        assertTrue(base.sameAs(of(Mode.RAW, 5, 50, 3, true)));
        assertFalse(base.sameAs(of(Mode.BREATHE, 5, 50, 3, true)));
        assertFalse(base.sameAs(of(Mode.RAW, 6, 50, 3, true)));
        assertFalse(base.sameAs(of(Mode.RAW, 5, 51, 3, true)));
        assertFalse(base.sameAs(of(Mode.RAW, 5, 50, 4, true)));
        assertFalse(base.sameAs(of(Mode.RAW, 5, 50, 3, false)));
        assertFalse(base.sameAs(new Style9HudColor(Mode.RAW, 0xFF000000, 5, 50, 3, true, nine(RED, GREEN, BLUE))));
        int[] other = nine(RED, GREEN, BLUE);
        other[Style9HudColor.MAX_COLORS - 1] = 0xFF123456;
        assertFalse(base.sameAs(new Style9HudColor(Mode.RAW, PINK, 5, 50, 3, true, other)));
    }

    // ---- NONE ----

    @Test
    void noneIsTheBaseColourAtAnyTimeAndPlace() {
        Style9HudColor none = of(Mode.NONE, 5, 50, 3, true);
        assertEquals(LAVENDER, none.at(LAVENDER, 0, 0));
        assertEquals(LAVENDER, none.at(LAVENDER, 123_456_789L, 77f));
        assertEquals(0x80123456, none.at(0x80123456, 99, -3f));
    }

    // ---- BREATHE ----

    @Test
    void breatheStartsOnTheSecondColourAndReachesTheBaseInTheMiddleOfTwoSeconds() {
        // The reference's pulse is a triangle: second colour at the start of the period, base colour in the middle.
        Style9HudColor breathe = of(Mode.BREATHE, 5, 50, 3, true);
        assertColor(PINK, breathe.at(LAVENDER, 0, 0), "start");
        assertColor(LAVENDER, breathe.at(LAVENDER, 1000, 0), "half period");
        assertColor(PINK, breathe.at(LAVENDER, 2000, 0), "full period");
        assertColor(PINK, breathe.at(LAVENDER, 2_000_000, 0), "many periods");
    }

    @Test
    void breatheIsALineNotACurve() {
        Style9HudColor breathe = new Style9HudColor(Mode.BREATHE, 0xFF000000, 5, 50, 3, true, nine());
        assertColor(0xFF404040, breathe.at(0xFFFFFFFF, 250, 0), "a quarter of the way up");
        assertColor(0xFF808080, breathe.at(0xFFFFFFFF, 500, 0), "halfway up");
        assertColor(0xFFBFBFBF, breathe.at(0xFFFFFFFF, 750, 0), "three quarters up");
        assertColor(0xFF808080, breathe.at(0xFFFFFFFF, 1500, 0), "halfway down");
    }

    @Test
    void breatheBlendsTheAlphaToo() {
        Style9HudColor breathe = new Style9HudColor(Mode.BREATHE, 0x00FFFFFF, 5, 50, 3, true, nine());
        assertColor(0x00FFFFFF, breathe.at(0xFFFFFFFF, 0, 0), "alpha of the second colour at the start");
        assertColor(0x80FFFFFF, breathe.at(0xFFFFFFFF, 500, 0), "alpha halfway");
        assertColor(0xFFFFFFFF, breathe.at(0xFFFFFFFF, 1000, 0), "alpha of the base in the middle");
    }

    @Test
    void breatheLinesLowerDownRunLaterByTheStepsTimesTenMilliseconds() {
        // A line 14 units down is ten reference units down: ten times the steps, a millisecond each.
        Style9HudColor five = of(Mode.BREATHE, 5, 50, 3, true);
        assertColor(five.at(LAVENDER, 50, 0), five.at(LAVENDER, 0, 14), "five steps");
        assertColor(five.at(LAVENDER, 550, 0), five.at(LAVENDER, 500, 14), "five steps, later");
        Style9HudColor thirty = of(Mode.BREATHE, 30, 50, 3, true);
        assertColor(thirty.at(LAVENDER, 300, 0), thirty.at(LAVENDER, 0, 14), "thirty steps");
        Style9HudColor one = of(Mode.BREATHE, 1, 50, 3, true);
        assertColor(one.at(LAVENDER, 10, 0), one.at(LAVENDER, 0, 14), "one step");
    }

    @Test
    void breatheHandlesALineAboveTheTopAndATimeBeforeZero() {
        Style9HudColor breathe = of(Mode.BREATHE, 30, 50, 3, true);
        // -14 units at 30 steps is 300 ms back: the same as 1700 ms.
        assertColor(breathe.at(LAVENDER, 1700, 0), breathe.at(LAVENDER, 0, -14), "above the top");
        assertColor(breathe.at(LAVENDER, 1500, 0), breathe.at(LAVENDER, -500, 0), "before the clock began");
    }

    @Test
    void breatheStaysBetweenTheTwoColours() {
        Style9HudColor breathe = of(Mode.BREATHE, 17, 50, 3, true);
        int lowR = Math.min(LAVENDER >> 16 & 0xFF, PINK >> 16 & 0xFF);
        int highR = Math.max(LAVENDER >> 16 & 0xFF, PINK >> 16 & 0xFF);
        for (long now = 0; now < 20_000; now += 37) {
            for (float down = -20; down < 120; down += 9.5f) {
                int c = breathe.at(LAVENDER, now, down);
                int red = c >> 16 & 0xFF;
                assertTrue(red >= lowR && red <= highR, "red " + red + " at " + now + "/" + down);
                assertEquals(0xFF, c >>> 24);
            }
        }
    }

    // ---- RAINBOW ----

    @Test
    void rainbowTurnsTheHueEverySixSecondsAndKeepsSaturationAndBrightness() {
        // 0xBD99FF: brightness 1, saturation 0.4, so the three primaries of the wheel are these.
        Style9HudColor rainbow = of(Mode.RAINBOW, 5, 50, 3, true);
        assertColor(0xFFFF9999, rainbow.at(LAVENDER, 0, 0), "red hue");
        assertColor(0xFF99FF99, rainbow.at(LAVENDER, 2000, 0), "green hue");
        assertColor(0xFF9999FF, rainbow.at(LAVENDER, 4000, 0), "blue hue");
        assertColor(0xFFFF9999, rainbow.at(LAVENDER, 6000, 0), "round again");
        assertColor(0xFFFF9999, rainbow.at(LAVENDER, 600_000, 0), "round many times");
    }

    @Test
    void rainbowKeepsTheAlpha() {
        Style9HudColor rainbow = of(Mode.RAINBOW, 5, 50, 3, true);
        for (long now = 0; now < 12_000; now += 700) {
            assertEquals(0x80, rainbow.at(0x80BD99FF, now, 3f) >>> 24);
        }
    }

    @Test
    void rainbowOfAGreyStaysGreyAndOfBlackStaysBlack() {
        Style9HudColor rainbow = of(Mode.RAINBOW, 5, 50, 3, true);
        for (long now = 0; now < 12_000; now += 500) {
            assertEquals(0xFF808080, rainbow.at(0xFF808080, now, 0));
            assertEquals(0xFF000000, rainbow.at(0xFF000000, now, 0));
        }
    }

    @Test
    void rainbowLinesLowerDownRunLaterByFiftyTimesTheStepsInMilliseconds() {
        // A line 14 units down is ten reference units, and the reference adds five times that many steps to the clock.
        for (int steps : new int[] {1, 4, 12, 30}) {
            Style9HudColor rainbow = of(Mode.RAINBOW, steps, 50, 3, true);
            assertColor(rainbow.at(LAVENDER, 50L * steps, 0), rainbow.at(LAVENDER, 0, 14), steps + " steps");
        }
        // Thirty steps is 1500 ms, a quarter of the turn: the hue is between green and red's far side.
        assertColor(0xFFCCFF99, of(Mode.RAINBOW, 30, 50, 3, true).at(LAVENDER, 0, 14), "a quarter turn");
    }

    @Test
    void rainbowAddsTheTimeAndTheDistanceTogether() {
        Style9HudColor thirty = of(Mode.RAINBOW, 30, 50, 3, true);
        // 1500 ms of time and 1500 ms of distance: half a turn, the opposite hue, cyan.
        assertColor(0xFF99FFFF, thirty.at(LAVENDER, 1500, 14), "half a turn");
    }

    // ---- RAW ----

    @Test
    void rawWithoutMixTakesAStepWholeAndWalksTheColoursInOrder() {
        // 5 steps between colours, a step every 50 ms: a colour lasts 250 ms.
        Style9HudColor raw = of(Mode.RAW, 5, 50, 3, false);
        assertEquals(RED, raw.at(LAVENDER, 0, 0));
        assertEquals(RED, raw.at(LAVENDER, 249, 0));
        assertEquals(GREEN, raw.at(LAVENDER, 250, 0));
        assertEquals(GREEN, raw.at(LAVENDER, 499, 0));
        assertEquals(BLUE, raw.at(LAVENDER, 500, 0));
        assertEquals(BLUE, raw.at(LAVENDER, 749, 0));
        assertEquals(RED, raw.at(LAVENDER, 750, 0));
        assertEquals(GREEN, raw.at(LAVENDER, 750 * 40 + 250, 0));
    }

    @Test
    void rawStepsCountOnlyTheFirstAmountOfColours() {
        int[] colors = nine(RED, GREEN, BLUE, 0xFF111111);
        Style9HudColor two = new Style9HudColor(Mode.RAW, PINK, 5, 50, 2, false, colors);
        assertEquals(RED, two.at(LAVENDER, 0, 0));
        assertEquals(GREEN, two.at(LAVENDER, 250, 0));
        assertEquals(RED, two.at(LAVENDER, 500, 0));
        Style9HudColor four = new Style9HudColor(Mode.RAW, PINK, 5, 50, 4, false, colors);
        assertEquals(0xFF111111, four.at(LAVENDER, 750, 0));
        assertEquals(RED, four.at(LAVENDER, 1000, 0));
    }

    @Test
    void rawWithMixBlendsNeighboursStepByStep() {
        Style9HudColor raw = of(Mode.RAW, 5, 50, 3, true);
        assertEquals(RED, raw.at(LAVENDER, 0, 0));
        // Two steps of five on the way red -> green: three fifths red, two fifths green.
        assertColor(0xFF996600, raw.at(LAVENDER, 100, 0), "two fifths");
        // The last stretch runs from the last colour back to the first: four steps of five from blue to red.
        assertColor(0xFFCC0033, raw.at(LAVENDER, 700, 0), "back to red");
    }

    @Test
    void rawMixLandsOnTheNextColourAtEveryJoin() {
        Style9HudColor raw = of(Mode.RAW, 5, 50, 3, true);
        assertColor(GREEN, raw.at(LAVENDER, 250, 0), "green");
        assertColor(BLUE, raw.at(LAVENDER, 500, 0), "blue");
        assertColor(RED, raw.at(LAVENDER, 750, 0), "red again");
    }

    @Test
    void rawStepsPerColourAndSpeedSetTheRhythm() {
        Style9HudColor slow = of(Mode.RAW, 10, 100, 3, false);
        assertEquals(RED, slow.at(LAVENDER, 999, 0));
        assertEquals(GREEN, slow.at(LAVENDER, 1000, 0));
        Style9HudColor fast = of(Mode.RAW, 1, 20, 3, false);
        assertEquals(RED, fast.at(LAVENDER, 19, 0));
        assertEquals(GREEN, fast.at(LAVENDER, 20, 0));
        assertEquals(BLUE, fast.at(LAVENDER, 40, 0));
        assertEquals(RED, fast.at(LAVENDER, 60, 0));
    }

    @Test
    void rawLinesLowerDownAreAheadByTheirDistanceInSteps() {
        // Here the reference divides by its factor: 14 units down are 19.6 steps, a colour of five steps and a
        // little less than four colours, which for three colours is the first again.
        Style9HudColor raw = of(Mode.RAW, 5, 50, 3, false);
        assertEquals(RED, raw.at(LAVENDER, 0, 14));
        assertEquals(GREEN, raw.at(LAVENDER, 250, 14));
        assertEquals(BLUE, raw.at(LAVENDER, 500, 14));
        // 3.6 units down are five steps: one colour on.
        assertEquals(GREEN, raw.at(LAVENDER, 0, 3.6f));
    }

    @Test
    void rawNeverRunsBeforeTheFirstColourForAHigherLine() {
        Style9HudColor raw = of(Mode.RAW, 5, 50, 3, false);
        assertEquals(RED, raw.at(LAVENDER, 0, -50f));
        Style9HudColor mixed = of(Mode.RAW, 5, 50, 3, true);
        assertEquals(RED, mixed.at(LAVENDER, 0, -50f));
    }

    @Test
    void rawIgnoresTheBaseAndTheSecondColour() {
        Style9HudColor raw = of(Mode.RAW, 5, 50, 3, true);
        assertEquals(raw.at(LAVENDER, 123, 4f), raw.at(0xFF010203, 123, 4f));
    }

    // ---- all modes ----

    @Test
    void everyModeAnswersWithoutLookingAtAnythingButItsArguments() {
        for (Mode mode : Mode.values()) {
            Style9HudColor c = of(mode, 7, 33, 3, true);
            for (long now = 0; now < 30_000; now += 233) {
                for (float down = -2; down < 200; down += 13f) {
                    assertEquals(c.at(LAVENDER, now, down), c.at(LAVENDER, now, down), mode + " " + now + " " + down);
                }
            }
        }
    }

    @Test
    void everyModeMovesOnTheWallClock() {
        // The game passes the wall clock, about 1.7 trillion milliseconds. A float holds that only to two minutes, so
        // a colour computed in floats would stand still for minutes (seen in the game with RAINBOW).
        long base = 1_764_000_000_000L;
        assertEquals(0L, base % 6000);
        assertEquals(0L, base % 2000);
        assertEquals(0L, base / 50 % 15);
        Style9HudColor rainbow = of(Mode.RAINBOW, 5, 50, 3, true);
        assertColor(0xFFFF9999, rainbow.at(LAVENDER, base, 0), "red");
        assertColor(0xFF99FF99, rainbow.at(LAVENDER, base + 2000, 0), "green two seconds on");
        assertColor(0xFF9999FF, rainbow.at(LAVENDER, base + 4000, 0), "blue four seconds on");
        Style9HudColor breathe = of(Mode.BREATHE, 5, 50, 3, true);
        assertColor(PINK, breathe.at(LAVENDER, base, 0), "second colour at the start of the period");
        assertColor(LAVENDER, breathe.at(LAVENDER, base + 1000, 0), "base colour in the middle");
        Style9HudColor raw = of(Mode.RAW, 5, 50, 3, false);
        assertEquals(RED, raw.at(LAVENDER, base, 0));
        assertEquals(GREEN, raw.at(LAVENDER, base + 250, 0));
        assertEquals(BLUE, raw.at(LAVENDER, base + 500, 0));
    }

    @Test
    void theDefaultKeepsTheBaseColourSame() {
        assertSame(Style9HudColor.DEFAULT, Style9HudColor.DEFAULT);
        assertEquals(LAVENDER, Style9HudColor.DEFAULT.at(LAVENDER, 5_000, 20f));
    }

    @Test
    void aFrameOfColouringAllocatesNothing() {
        Style9HudColor[] all = {
            of(Mode.NONE, 5, 50, 3, true), of(Mode.BREATHE, 5, 50, 3, true), of(Mode.RAINBOW, 5, 50, 3, true),
            of(Mode.RAW, 5, 50, 3, true), of(Mode.RAW, 5, 50, 3, false)
        };
        long sink = 0;
        // Warm up, so that class loading and the switch's lookup table are not counted.
        for (int i = 0; i < 20_000; i++) {
            for (Style9HudColor c : all) {
                sink += c.at(LAVENDER, i * 17L, i % 90);
            }
        }
        com.sun.management.ThreadMXBean bean = (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();
        if (!bean.isThreadAllocatedMemorySupported()) {
            return;
        }
        bean.setThreadAllocatedMemoryEnabled(true);
        long thread = Thread.currentThread().threadId();
        long before = bean.getThreadAllocatedBytes(thread);
        for (int i = 0; i < 100_000; i++) {
            for (Style9HudColor c : all) {
                sink += c.at(LAVENDER, i * 17L, i % 90);
            }
        }
        long after = bean.getThreadAllocatedBytes(thread);
        assertTrue(after - before < 4096, "allocated " + (after - before) + " bytes (sink " + sink + ")");
    }
}
